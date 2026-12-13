#!/usr/bin/env python3
"""
Espejo bidireccional GitHub <-> GitLab (programado, GitHub Actions).

Por qué existe este script: el push mirror nativo de GitLab no se disparó
para ramas nuevas en este proyecto (verificado el 2026-12-13) y la CI de
GitLab puede quedarse sin cuota (`ci_quota_exceeded`). Este trabajo
programado (cada 10 minutos) sincroniza ambas direcciones desde GitHub.

Algoritmo (seguro frente a borrados):
  - Lee las refs (ramas + etiquetas) de ambos repos y una «foto» de las
    refs tras la última sincronización (rama `mirror-state` de GitHub,
    fichero `refs.json`; esa rama nunca se espeja al otro lado).
  - Borrados: una ref que estaba en la foto y ya no está en un lado se
    borra en el otro lado.
  - Creaciones/actualizaciones: se empujan todas las ramas y etiquetas
    en ambas direcciones (refspecs explícitas, sin `--mirror`, para no
    borrar nunca una rama del otro lado que simplemente aún no ha
    llegado aquí).
  - Guarda la nueva foto (unión de refs tras aplicar borrados).

Variables de entorno:
  GITLAB_TOKEN   token de proyecto de GitLab (read/write_repository)
  GH_TOKEN_SYNC  PAT de GitHub para empujar a GitHub (si falta, GITHUB_TOKEN)
  GITHUB_TOKEN   token automático de Actions (respaldo)
"""
import json, os, subprocess, sys, tempfile, shutil

GH_REPO = "BENDER35/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias"
GL_REPO = "BENDER_5000/paginas-amarillas-empresas-publicas-madrid-extremadura-asturias"
ESTADO = "refs/heads/mirror-state"

def run(cmd, cwd=None, env_extra=None, check=True, inp=None):
    env = dict(os.environ)
    if env_extra:
        env.update(env_extra)
    r = subprocess.run(cmd, cwd=cwd, env=env, capture_output=True, text=True, input=inp)
    if check and r.returncode != 0:
        print("FALLO:", " ".join(cmd[:3]), "...\n", (r.stderr or r.stdout)[-1500:])
        sys.exit(1)
    return r

def listar_refs(bare):
    out = run(["git", f"--git-dir={bare}", "for-each-ref",
               "--format=%(refname) %(objectname)", "refs/heads", "refs/tags"]).stdout
    refs = {}
    for line in out.splitlines():
        if not line.strip():
            continue
        nombre, sha = line.split()
        if nombre == ESTADO:
            continue
        refs[nombre] = sha
    return refs

def main():
    gl_token = os.environ.get("GITLAB_TOKEN", "")
    gh_token = os.environ.get("GH_TOKEN_SYNC") or os.environ.get("GITHUB_TOKEN", "")
    if not gl_token or not gh_token:
        print("Faltan GITLAB_TOKEN y/o token de GitHub: se omite el espejo programado.")
        return 0
    gh_url = f"https://x-access-token:{gh_token}@github.com/{GH_REPO}.git"
    gl_url = f"https://oauth2:{gl_token}@gitlab.com/{GL_REPO}.git"

    tmp = tempfile.mkdtemp(prefix="espejo-")
    gl_bare = os.path.join(tmp, "gl.git")
    gh_bare = os.path.join(tmp, "gh.git")
    try:
        run(["git", "clone", "--mirror", "-q", gl_url, gl_bare])
        run(["git", "clone", "--mirror", "-q", gh_url, gh_bare])

        gl_refs = listar_refs(gl_bare)
        gh_refs = listar_refs(gh_bare)
        print(f"GitLab: {len(gl_refs)} refs | GitHub: {len(gh_refs)} refs")

        # Foto anterior (rama mirror-state en GitHub)
        foto = {}
        padre_estado = run(["git", f"--git-dir={gh_bare}", "rev-parse", "-q", "--verify", ESTADO],
                           check=False).stdout.strip()
        tiene_estado = bool(padre_estado)
        if tiene_estado:
            contenido = run(["git", f"--git-dir={gh_bare}", "show", f"{ESTADO}:refs.json"],
                            check=False).stdout
            try:
                foto = json.loads(contenido)
            except Exception:
                foto = {}
        print(f"Foto anterior: {len(foto)} refs")

        # 1) Borrados según la foto
        borrados = []
        for ref in sorted(foto):
            en_gl, en_gh = ref in gl_refs, ref in gh_refs
            if en_gl and not en_gh:
                print(f"Borrado en GitHub -> borrar en GitLab: {ref}")
                run(["git", f"--git-dir={gl_bare}", "push", "-q", gl_url, f":{ref}"])
                borrados.append(ref)
            elif en_gh and not en_gl:
                print(f"Borrado en GitLab -> borrar en GitHub: {ref}")
                run(["git", f"--git-dir={gh_bare}", "push", "-q", gh_url, f":{ref}"])
                borrados.append(ref)

        # 2) Creaciones/actualizaciones en ambas direcciones (sin --mirror)
        run(["git", f"--git-dir={gl_bare}", "push", "-q", gh_url,
             "refs/heads/*:refs/heads/*", "refs/tags/*:refs/tags/*"])
        # La rama de estado no debe ir nunca a GitLab
        run(["git", f"--git-dir={gh_bare}", "update-ref", "-d", ESTADO], check=False)
        run(["git", f"--git-dir={gh_bare}", "push", "-q", gl_url,
             "refs/heads/*:refs/heads/*", "refs/tags/*:refs/tags/*"])
        print("Refs empujadas en ambas direcciones.")

        # 3) Nueva foto = unión actual menos lo borrado en este run
        nuevas = dict(gl_refs)
        nuevas.update(gh_refs)
        for ref in borrados:
            nuevas.pop(ref, None)
        contenido = json.dumps(nuevas, indent=1, sort_keys=True) + "\n"
        env = {"GIT_AUTHOR_NAME": "espejo-bot", "GIT_AUTHOR_EMAIL": "espejo@localhost",
               "GIT_COMMITTER_NAME": "espejo-bot", "GIT_COMMITTER_EMAIL": "espejo@localhost"}
        blob = run(["git", f"--git-dir={gh_bare}", "hash-object", "-w", "--stdin"],
                   env_extra=env, inp=contenido).stdout.strip()
        arbol_in = f"100644 blob {blob}\trefs.json\n"
        arbol = run(["git", f"--git-dir={gh_bare}", "mktree"], env_extra=env, inp=arbol_in).stdout.strip()
        # OJO: en el paso 2 se borra la ref local mirror-state en gh_bare,
        # por eso el padre se capturó antes (padre_estado).
        args_commit = ["git", f"--git-dir={gh_bare}", "commit-tree", arbol]
        if tiene_estado:
            args_commit += ["-p", padre_estado]
        args_commit += ["-m", "Estado del espejo bidireccional (automatico)"]
        commit = run(args_commit, env_extra=env).stdout.strip()
        run(["git", f"--git-dir={gh_bare}", "update-ref", ESTADO, commit])
        run(["git", f"--git-dir={gh_bare}", "push", "-q", gh_url, f"{ESTADO}:{ESTADO}"])
        print(f"ESPEJO OK: {len(nuevas)} refs en la nueva foto.")
        return 0
    finally:
        shutil.rmtree(tmp, ignore_errors=True)

if __name__ == "__main__":
    sys.exit(main())
