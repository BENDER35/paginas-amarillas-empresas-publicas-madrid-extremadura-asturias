#!/usr/bin/env python3
"""
Valida las carpetas por zona de `data/` y regenera el consolidado.

Estructura de datos (una carpeta por zona, nombrada con el código de
3 letras que se teclea en el buscador, p. ej. `mad` = Madrid):

    data/zonas.csv                     catálogo código -> zona -> carpeta
    data/mad/mad.csv  data/mad/mad.json
    data/ext/ext.csv  data/ext/ext.json
    data/ast/ast.csv  data/ast/ast.json
    data/empresas_publicas_madrid_extremadura_asturias.csv  consolidado (generado, no editar a mano)
    data/empresas_publicas_madrid_extremadura_asturias.json consolidado (generado, no editar a mano)

Uso:
    python3 tools/clasificar_por_zona.py            # valida y regenera
    python3 tools/clasificar_por_zona.py --check    # solo valida (CI)

Para añadir una entidad: edítala en el CSV de su zona (data/<cod>/<cod>.csv),
respeta el `codigo_zona` de la carpeta y ejecuta este script.
"""
import argparse, csv, json, sys
from pathlib import Path

RAIZ = Path(__file__).resolve().parent.parent
DATA = RAIZ / "data"
CAMPOS = ["id", "codigo_zona", "nombre", "tipo", "ambito", "sector_actividad",
          "organismo_adscripcion", "direccion", "telefono", "email", "web",
          "persona_referencia", "estado", "fuente_url", "fecha_verificacion"]

def leer_catalogo():
    f = DATA / "zonas.csv"
    if not f.exists():
        sys.exit(f"Falta el catálogo {f}")
    with open(f, encoding="utf-8") as fh:
        return [(r["codigo_zona"].strip(), r["zona"].strip()) for r in csv.DictReader(fh)]

def cargar_por_zona(catalogo):
    errores, todas = [], []
    vistos = {}
    for cod, nombre in catalogo:
        carpeta = DATA / cod
        fichero = carpeta / f"{cod}.csv"
        if not carpeta.is_dir():
            errores.append(f"[{cod}] falta la carpeta {carpeta}"); continue
        if not fichero.exists():
            errores.append(f"[{cod}] falta {fichero}"); continue
        with open(fichero, encoding="utf-8") as fh:
            filas = list(csv.DictReader(fh))
        if not filas:
            errores.append(f"[{cod}] la zona {nombre} está vacía")
        for r in filas:
            if r["codigo_zona"].strip() != cod:
                errores.append(f"[{cod}] id {r.get('id')}: codigo_zona={r['codigo_zona']!r} no coincide con la carpeta")
            if not r["nombre"].strip() or not r["fuente_url"].strip():
                errores.append(f"[{cod}] id {r.get('id')}: faltan nombre o fuente_url")
            i = r["id"].strip()
            if i in vistos:
                errores.append(f"id {i} duplicado en {vistos[i]} y en data/{cod}/")
            vistos[i] = f"data/{cod}/{cod}.csv"
            todas.append(r)
    return todas, errores

def main():
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--check", action="store_true", help="solo validar, sin regenerar")
    args = ap.parse_args()

    catalogo = leer_catalogo()
    todas, errores = cargar_por_zona(catalogo)
    if errores:
        for e in errores: print(f"ERROR: {e}")
        sys.exit(1)
    todas.sort(key=lambda r: int(r["id"]))
    conteo = {}
    for r in todas: conteo[r["codigo_zona"]] = conteo.get(r["codigo_zona"], 0) + 1
    print(f"OK: {len(todas)} empresas/entidades en {len(catalogo)} zonas")
    for cod, nombre in catalogo:
        print(f"  {cod}  {conteo.get(cod,0):3d}  {nombre}")
    if args.check:
        return
    with open(DATA / "empresas_publicas_madrid_extremadura_asturias.csv", "w", newline="", encoding="utf-8") as fh:
        w = csv.DictWriter(fh, fieldnames=CAMPOS); w.writeheader()
        for r in todas: w.writerow({k: r.get(k, "") for k in CAMPOS})
    with open(DATA / "empresas_publicas_madrid_extremadura_asturias.json", "w", encoding="utf-8") as fh:
        json.dump([{k: (int(r[k]) if k == "id" else r.get(k, "")) for k in CAMPOS} for r in todas],
                  fh, ensure_ascii=False, indent=2)
    with open(DATA / "zonas.csv", "w", newline="", encoding="utf-8") as fh:
        w = csv.writer(fh); w.writerow(["codigo_zona", "zona", "carpeta", "fichero_csv", "num_entidades"])
        for cod, nombre in catalogo:
            w.writerow([cod, nombre, f"data/{cod}/", f"data/{cod}/{cod}.csv", conteo.get(cod, 0)])
    with open(DATA / "zonas.json", "w", encoding="utf-8") as fh:
        json.dump([{"codigo_zona": c, "zona": n, "carpeta": f"data/{c}/",
                    "fichero_csv": f"data/{c}/{c}.csv", "num_entidades": conteo.get(c, 0)}
                   for c, n in catalogo], fh, ensure_ascii=False, indent=2)
    print("Regenerado: data/empresas_publicas_madrid_extremadura_asturias.csv/.json y data/zonas.csv/.json")

if __name__ == "__main__":
    main()
