package Model;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class ExcelManager {

    public static void guardarRegistro(
            String nombre,
            String cedula,
            String servicio,
            double consumo,
            double total) {

        try {

            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Registros");

            // Encabezados
            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Nombre");
            header.createCell(1).setCellValue("Cedula");
            header.createCell(2).setCellValue("Servicio");
            header.createCell(3).setCellValue("Consumo");
            header.createCell(4).setCellValue("Total");

            // Datos
            Row row = sheet.createRow(1);

            row.createCell(0).setCellValue(nombre);
            row.createCell(1).setCellValue(cedula);
            row.createCell(2).setCellValue(servicio);
            row.createCell(3).setCellValue(consumo);
            row.createCell(4).setCellValue(total);

            // Guardar archivo
            FileOutputStream file =
                    new FileOutputStream("servicios.xlsx");

            workbook.write(file);

            file.close();
            workbook.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}