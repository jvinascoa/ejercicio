# ejercicio

Sistema de puntuación y clasificación de jugadores escrito en Java. Calcula el puntaje
final de un jugador a partir de sus victorias, empates y penalizaciones, y a partir de ese
puntaje le asigna un nivel (Principiante → Experto).

Repositorio: <https://github.com/jvinascoa/ejercicio>

---

## Integrantes

| Nombre completo | Usuario de GitHub | Correo |
| --- | --- | --- |
| Jordano Vinasco Aparicio | [@jvinascoa](https://github.com/jvinascoa) | jvinascoa@unicartagena.edu.co |
| Adrián Zabaleta Plata | [@PistachioPlum](https://github.com/PistachioPlum) | azabaletap1@unicartagena.edu.co |

---

## Roles

Los roles están definidos por los comentarios del propio código (`// dev 1` … `// dev 4`)
y por los commits que cada integrante hizo en las ramas del repositorio.

| Rol | Responsable | Responsabilidad en el código | Commits de referencia |
| --- | --- | --- | --- |
| **Dev 1 — Puntos por victoria** | Jordano Vinasco Aparicio | `sumarPuntosVictoria(int, int)` → suma **+3 puntos** por cada victoria | `a260489` *feat: agregar puntos por victoria y empate* |
| **Dev 2 — Puntos por empate** | Jordano Vinasco Aparicio | `sumarPuntosEmpate(int, int)` → suma **+1 punto** por cada empate | `1612ea1` *feat: codigo de puntuacion en rama jordano* |
| **Dev 3 — Penalizaciones** | Adrián Zabaleta Plata | `restarPenalizacion(int, int)` → resta **-2 puntos** por cada penalización | `c6a9764` *feat: agregar penalizacion y clasificacion de nivel (dev 3 y dev 4)* |
| **Dev 4 — Clasificación de nivel** | Adrián Zabaleta Plata | `clasificarNivel(int)` → asigna el nivel según el puntaje final | `e3ad731` *Agrego penalizacion, nivel de jugador y menu CLI* |
| **Integración y ramas** | Adrián Zabaleta Plata | Merge de ramas y mantenimiento de `main` | `a5ba1ec` *merge: integrar cambios remotos de adrian* |
| **Owner del repositorio** | Jordano Vinasco Aparicio | Creación del repo, `main`, rama `jordano` | `52b257e` *Initial commit* |

---

## Funcionalidades

| # | Funcionalidad | Método | Regla |
| --- | --- | --- | --- |
| 1 | Sumar puntos por victoria | `sumarPuntosVictoria(puntosActuales, victorias)` | `puntos + victorias * 3` |
| 2 | Sumar puntos por empate | `sumarPuntosEmpate(puntosActuales, empates)` | `puntos + empates * 1` |
| 3 | Restar puntos por penalización | `restarPenalizacion(puntosActuales, penalizaciones)` | `puntos - penalizaciones * 2` |
| 4 | Clasificar el nivel del jugador | `clasificarNivel(puntos)` | `≥ 15` → **Experto** · `≥ 8` → **Avanzado** · `≥ 3` → **Intermedio** · `< 3` → **Principiante** |

Comportamiento adicional del programa principal (`main`):

- Lee por consola las cantidades de victorias, empates y penalizaciones con `Scanner`.
- Aplica las tres operaciones de puntos en orden (Dev 1 → Dev 2 → Dev 3).
- Imprime un **RESUMEN DEL JUGADOR** con el puntaje total y el nivel clasificado (Dev 4).

### Estructura del repositorio

```
ejercicio/
├── PuntosPositivos.java   # Programa principal (las 4 funcionalidades + menú CLI)
├── prueba.java            # Prototipo inicial con los puntos 1 y 2
├── ejercicio.java         # Archivo placeholder (vacío)
├── evidencias.zip         # Capturas del flujo colaborativo (ver sección de evidencias)
├── .gitignore
└── README.md
```

---

## Instrucciones de ejecución

### Requisitos

- **JDK 8 o superior** (necesario para `javac` y `java`).

```bash
java -version
javac -version
```

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/jvinascoa/ejercicio.git
cd ejercicio

# 2. Compilar
javac PuntosPositivos.java

# 3. Ejecutar
java PuntosPositivos
```

> **Nota:** `PuntosPositivos.java` no declara `package`, así que se compila y se ejecuta
> desde la raíz del proyecto. No hace falta crear carpetas ni pasar rutas.

### Ejemplo de ejecución

```text
Cantidad de victorias (dev 1): 2
Cantidad de empates (dev 2): 3
Cantidad de penalizaciones (dev 3): 1

--- RESUMEN DEL JUGADOR ---
Puntaje total: 7
Nivel clasificado (dev 4): Intermedio
```

Cálculo: `(2 × 3) + (3 × 1) − (1 × 2) = 6 + 3 − 2 = 7` → `7 ≥ 3` → **Intermedio**.

---

## Flujo colaborativo

### Ramas

| Rama | Último commit | Descripción |
| --- | --- | --- |
| `main` (default) | `5892bac` | Línea principal con todo integrado |
| `adrian` | `a5ba1ec` | Trabajo de Adrián (Dev 3 y Dev 4) + merge |
| `jordano` | `1612ea1` | Trabajo de Jordano (Dev 1 y Dev 2) |

### Historial de integración

```text
* 5892bac (HEAD -> main, origin/main) Actualizar PuntosPositivos
*   a5ba1ec (origin/adrian) merge: integrar cambios remotos de adrian
|\
| *   e3ad731 Agrego penalizacion, nivel de jugador y menu CLI
| |\
| | * a260489 feat: agregar puntos por victoria y empate
| | * c51aad6 feat: agregar calculo de puntos por victoria y empate
| * | 1612ea1 (origin/jordano) feat: codigo de puntuacion en rama jordano
| |/
* / c6a9764 feat: agregar penalizacion y clasificacion de nivel (dev 3 y dev 4)
|/
* 52b257e Initial commit
```

**Secuencia de colaboración:**

1. `52b257e` — Jordano crea el repositorio con `main` (`Initial commit`).
2. `1612ea1` — Jordano trabaja en la rama `jordano` (Dev 1 y Dev 2).
3. `c6a9764` — Adrián desarrolla Dev 3 y Dev 4 en su rama.
4. `e3ad731` / `a260489` — ambos integrantes aportan sus funcionalidades.
5. `a5ba1ec` — **merge** que integra los cambios de `adrian` en `main`.
6. `5892bac` — commit final de actualización en `main`.

---

## Evidencias del flujo colaborativo

Las capturas están comprimidas en **`evidencias.zip`** (4 archivos PNG, ~620 KB).
Para verlas:

```bash
unzip evidencias.zip
```

| Archivo dentro del ZIP | Qué demuestra |
| --- | --- |
| `image.png` | **Ejecución del programa**: las 3 entradas de consola (dev 1, dev 2, dev 3) y el resumen con `Puntaje total: 7` y `Nivel clasificado (dev 4): Intermedio`. |
| `image copy.png` | **Historial colaborativo**: salida de `git log --oneline --graph --decorate --all`, con las ramas `main`, `origin/adrian` y `origin/jordano`, el commit de merge `a5ba1ec` y los 8 commits del equipo. |
| `image copy 2.png` | **Repositorio en GitHub**: los 8 commits, los archivos versionados (`PuntosPositivos.java`, `prueba.java`, `ejercicio.java`, `README.md`, `.gitignore`) y los colaboradores con sus contribuciones. |
| `image copy 3.png` | **Ramificación en GitHub**: el selector de ramas con `main` (default), `adrian` y `jordano`, confirmando el trabajo en paralelo por ramas. |

### Verificación desde la terminal

Toda la evidencia también se puede regenerar localmente:

```bash
# Historial completo con ramas y merges
git log --oneline --graph --decorate --all

# Contribuyentes y número de commits por persona
git shortlog -sn --all

# Commits de cada integrante
git log --author="jvinascoa"          --oneline
git log --author="azabaletap1"        --oneline

# Ramas remotas
git branch -r
```
