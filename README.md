# Laboratorio 4

Aplicación de consola en Java y Maven que lee un Excel de estudiantes con Apache POI, convierte cada fila en un objeto `Alumno`, los guarda en un `ArrayList<Alumno>` y los ordena con Selection Sort usando `Comparator`.

| Integrante | Parte |
| --- | --- |
| Alfaro (líder) | Repo y tablero, menú, GestionAlumnos y entrega |
| Celis | Clase Alumno y Excel de pruebas |
| Rene | Lectura del Excel con Apache POI |
| Fran | Comparadores y Selection Sort |
| Danny | Pruebas, revisión y capturas de los ordenamientos |

## Requisitos

- JDK 17 o superior
- Apache NetBeans (trae Maven) o Maven instalado

## Cómo correrlo

**NetBeans**
1. File > Open Project y elegir la carpeta del proyecto.
2. Clean and Build. La primera vez descarga Apache POI.
3. Run.

**Consola**

```
mvn compile exec:java
```

Para correr las pruebas: `mvn test`

## Uso

```
1. Importar estudiantes desde Excel
2. Mostrar estudiantes importados
3. Ordenar por carnet (ascendente)
4. Ordenar por apellido (ascendente)
5. Ordenar por promedio (descendente)
6. Salir
```

En la opción 1 se puede dar Enter para usar `datos/alumnos.xlsx` o escribir la ruta de otro archivo. Las opciones 2 a 5 piden importar primero.
