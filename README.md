# Ordenamiento de Predios – Lógica de Programación 2

Aplicación en **Java (Swing)** para procesar el listado de predios de la entidad catastral
de Antioquia (50.000 filas en `data/predios.csv`).

## Qué hace

1. Carga el archivo plano con **NPN, Municipio, Dirección y Ficha**.
2. El usuario elige **la columna** por la que quiere buscar y escribe el criterio
   (puede ser **parcial**: se buscan los valores que *empiezan* por lo digitado).
3. Al presionar **Buscar** (o Enter):
   - primero **ordena la lista por esa columna** con **Quicksort** (recursivo);
   - luego busca con **búsqueda binaria** (recursiva) la primera y la última coincidencia.
     Como la lista está ordenada, todas las filas que cumplen quedan seguidas;
   - **selecciona todas esas filas** en la tabla y se posiciona en la primera;
   - muestra el **tiempo total** (ordenar + buscar) con formato `HH:mm:ss.SSS`.

## Arquitectura MVC

| Capa | Clase | Responsabilidad |
|------|-------|-----------------|
| Modelo | `Predio`, `Columna` | Datos del predio y columnas disponibles |
| Modelo | `CargadorPredios` | Lee el CSV |
| Modelo | `Quicksort` | Ordenamiento rápido (partición en 3 zonas + mediana de tres) |
| Modelo | `BusquedaBinaria` | Primera y última coincidencia por prefijo |
| Modelo | `CatalogoPredios`, `ResultadoBusqueda` | Orquesta ordenar + buscar y mide el tiempo |
| Vista | `VentanaPrincipal`, `PrediosTableModel` | Interfaz gráfica (sin lógica de negocio) |
| Controlador | `ControladorPredios` | Conecta la vista con el modelo |

## Cómo ejecutarlo en Visual Studio Code

1. Instalar el **JDK 11 o superior** y la extensión **Extension Pack for Java**.
2. `Archivo > Abrir carpeta…` y elegir la carpeta `OrdenamientoPredios`.
3. Abrir `src/Main.java` y dar clic en **Run** (o F5).

También se puede desde la terminal: `ejecutar.bat` (Windows) o `./ejecutar.sh` (Linux/Mac).
Opcionalmente se puede pasar otra ruta: `java -cp bin Main ruta/predios.csv`.

## Notas de diseño

- **Por qué Quicksort con 3 zonas:** el archivo tiene muchos valores repetidos
  (solo hay 5 municipios en 50.000 filas); el Quicksort clásico se vuelve muy lento con
  tantos repetidos, esta versión no.
- La comparación **no distingue mayúsculas/minúsculas**.
- Algunas direcciones del archivo traen comas sin comillas; el lector lo maneja
  (NPN y municipio al inicio, ficha al final, lo del medio es la dirección).
- Los valores como `NULL` o vacío se tratan como texto normal y también se pueden buscar.
