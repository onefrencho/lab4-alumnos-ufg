package edu.ufg.alumnos.datos;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import edu.ufg.alumnos.modelo.Alumno;

public class ExcelReader {

    private int filasOmitidas;
    private final DataFormatter formateador = new DataFormatter();

    public ArrayList<Alumno> leer(String ruta) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        filasOmitidas = 0;

        try (FileInputStream fis = new FileInputStream(ruta);
             Workbook libro = new XSSFWorkbook(fis)) {

            Sheet hoja = libro.getSheetAt(0);

            // i = 1 salta la fila de encabezados
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                // Las filas vacias tambien cuentan como omitidas
                if (fila == null || filaVacia(fila)) {
                    filasOmitidas++;
                    continue;
                }

                try {
                    String carnet = formateador.formatCellValue(fila.getCell(0)).trim();
                    String nombre = formateador.formatCellValue(fila.getCell(1)).trim();
                    String apellido = formateador.formatCellValue(fila.getCell(2)).trim();
                    int edad = Integer.parseInt(formateador.formatCellValue(fila.getCell(3)).trim());
                    String carrera = formateador.formatCellValue(fila.getCell(4)).trim();
                    double promedio = Double.parseDouble(formateador.formatCellValue(fila.getCell(5)).trim());
                    int anio = Integer.parseInt(formateador.formatCellValue(fila.getCell(6)).trim());
                    if (carnet.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || carrera.isEmpty()) {
                        filasOmitidas++;
                        continue;
                    }
                    if (edad <= 0 || anio <= 0 || !Double.isFinite(promedio) || promedio < 0 || promedio > 10) {
                        filasOmitidas++;
                        continue;
                    }

                    alumnos.add(new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anio));
                } catch (NumberFormatException e) {
                    filasOmitidas++;
                }
            }
        }

        return alumnos;
    }

    private boolean filaVacia(Row fila) {
        for (int c = 0; c < 7; c++) {
            if (!formateador.formatCellValue(fila.getCell(c)).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }


    public int getFilasOmitidas() {
        return filasOmitidas;
    }
}