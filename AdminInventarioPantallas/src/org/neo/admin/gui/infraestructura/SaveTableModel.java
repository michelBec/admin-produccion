package org.neo.admin.gui.infraestructura;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

public class SaveTableModel
{
    private static SaveTableModel singl = new SaveTableModel();

    private ArrayList<TableModel> modelos = new ArrayList<TableModel>();

    private LinkedHashMap<String, String> params = null;

    private boolean temporal = false;
    
    private static String newLine = System.getProperties().getProperty("line.separator");

    private SaveTableModel()
    {
    }

    public static SaveTableModel getInstance()
    {
        if (singl == null)
        {
            singl = new SaveTableModel();
        }
        return singl;
    }

    public void sendTableToFile(TableModel modl) throws IOException
    {
        modelos = new ArrayList<TableModel>();
        params = null;
        modelos.add(modl);

        if (modl == null)
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        saveToCSV();
    }
    
    public void sendTableToFile(TableModel modl, boolean saltoLinea) throws IOException
    {

        modelos = new ArrayList<TableModel>();
        params = null;
        modelos.add(modl);

        if (modl == null)
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        
        if(!saltoLinea)
        	newLine = "";
        
        saveToCSV();
        
        if(!saltoLinea)
        	newLine = System.getProperties().getProperty("line.separator");
    
	}

    public void sendTableToFile(ArrayList<TableModel> listModelos) throws IOException
    {
        params = null;
        modelos = listModelos;
        temporal = true;

        if ((listModelos == null) || listModelos.isEmpty())
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        saveToCSV();
    }


    public void sendTableToFile(TableModel modl, LinkedHashMap<String, String> parametros) throws IOException
    {
        modelos = new ArrayList<TableModel>();
        modelos.add(modl);
        params = parametros;
        if (modl == null)
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        saveToCSV();

    }

    public void sendTableToFile_con_plantilla_cpt(TableModel modl, LinkedHashMap<String, String> parametros, int constante_tipo_pantalla) throws IOException
    {
        modelos = new ArrayList<TableModel>();
        modelos.add(modl);
        params = parametros;
       
        if (modl == null)
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        saveToCSV();
    }
    
    public void sendTableToFile(ArrayList<TableModel> listModelos, LinkedHashMap<String, String> parametros) throws IOException
    {
        modelos = listModelos;
        params = parametros;
        temporal = true;
        if ((listModelos == null) || listModelos.isEmpty())
        {
            throw new NullPointerException("Modelo de tabla null");
        }
        saveToCSV();

    }

    private void saveToCSV() throws IOException
    {

        File f = File.createTempFile("Reporte", ".csv");
        try
        {
            createFile(f);
        }
        catch (IOException ex)
        {
            throw ex;
        }
        f.deleteOnExit();
        ExportToExcel exp = ExportToExcel.getInstance();
        
        if ((params != null) ||  temporal)
        {
            exp.setNombPlantilla("default.xlt");
        }
        
        int totalRengs = 0;
        Iterator<TableModel> it = modelos.iterator();
        while(it.hasNext())
        {
            totalRengs += ((TableModel) it.next()).getRowCount();
        }
        if(totalRengs>=65536)
        {
            exp.setNombPlantilla("RepGeneraHojas.xlt");
        }
        
        exp.export(f);
        
    }
    
    public void sendTableToFileXls(TableModel modl) throws IOException 
    {
    	if (modl == null) throw new NullPointerException("Modelo de tabla null");
    	params = null;
        modelos = new ArrayList<TableModel>();
        modelos.add(modl);
        saveToXls();
    }
    
    public void sendTableToFileXls(TableModel modl, LinkedHashMap<String, String> parametros) throws IOException 
    {
    	if (modl == null) throw new NullPointerException("Modelo de tabla null");
    	params = parametros;
        modelos = new ArrayList<TableModel>();
        modelos.add(modl);
        saveToXls();
    }
    
	private void saveToXls() throws IOException 
	{
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Guardar archivo");
        chooser.setAcceptAllFileFilterUsed(true);

        if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) 
        {
            String ruta = chooser.getSelectedFile().toString().concat(".xls");

            File file = new File(ruta);
            if (file.exists()) 
            {
            	int respuesta = JOptionPane.showConfirmDialog(null,"Ya existe un archivo con ese nombre ¿Desea reemplazarlo?",
        			    "Confirmacion",       
        			    JOptionPane.YES_NO_OPTION,     
        			    JOptionPane.WARNING_MESSAGE    
        			);
            	
            	if (respuesta == 1)
					file.delete();
				else
					return;
            }

            try 
            {
                createExcelFile(file);
                JOptionPane.showMessageDialog(null,"Se exporto correctamente.", "Confirmacion",       
        			    JOptionPane.INFORMATION_MESSAGE    
        			);
            } 
            catch (IOException ex) 
            {
                throw ex;
            }
        }
    }
	
    private void createExcelFile(File file) throws IOException 
    {
        Workbook workbook = new HSSFWorkbook();
        Sheet sheet = workbook.createSheet("Hoja");

        FileOutputStream fos = new FileOutputStream(file);
        try 
        {
            writeDataToExcel(sheet);
            workbook.write(fos);
        } 
        finally 
        {
            fos.close();
            workbook.close();
        }
    }
    
    private void writeDataToExcel(Sheet sheet) 
    {
        int rowIndex = 0;
        
        if (params != null) {
            writeFromHashToExcel(params, sheet, rowIndex);
            rowIndex = params.size() + 1;
        }
        
        for (TableModel modelo : modelos) 
        {
            Row headerRow = sheet.createRow(rowIndex++);
            for (int col = 0; col < modelo.getColumnCount(); col++) 
            {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(modelo.getColumnName(col));
            }

            for (int row = 0; row < modelo.getRowCount(); row++) 
            {
                Row dataRow = sheet.createRow(rowIndex++);
                for (int col = 0; col < modelo.getColumnCount(); col++) {
                    Cell cell = dataRow.createCell(col);
                    Object value = modelo.getValueAt(row, col);
                    if (value != null) {
                        cell.setCellValue(value.toString());
                    }
                }
            }
        }
    }
	
    private void writeFromHashToExcel(LinkedHashMap<?, ?> ht, Sheet sheet, int rowIndex) {
        Iterator<?> it = ht.keySet().iterator();
        while (it.hasNext()) {
            String cve = it.next().toString().replaceAll("\n", "").replaceAll("\r", "").trim();

            Object val = ht.get(cve);
            String valStr = (val == null) ? "" : val.toString().replaceAll("\n", "").replaceAll("\r", "").trim();

            Row row = sheet.createRow(rowIndex++);
            Cell keyCell = row.createCell(0);
            Cell valueCell = row.createCell(1);

            keyCell.setCellValue(cve);
            valueCell.setCellValue(valStr);
        }
    }

    private void createFile(File f) throws IOException
    {
        FileWriter fw = null;
        try
        {
            try
            {
                fw = new FileWriter(f);
            }
            catch (IOException ex)
            {
            	JOptionPane.showMessageDialog(null,"El archivo está en uso, o el disco está lleno",
        			    "Confirmacion",       
        			    JOptionPane.INFORMATION_MESSAGE    
        			);
                throw ex;
            }
            try
            {
                writeFile(fw);
            }
            catch (IOException ex2)
            {
            	JOptionPane.showMessageDialog(null,"Error al guardar el archivo",
        			    "Confirmacion",       
        			    JOptionPane.INFORMATION_MESSAGE    
        			);
                throw ex2;
            }
        }
        finally
        {
            if (fw != null)
            {
                try
                {
                    fw.close();
                }
                catch (IOException ex1)
                {
                    ex1.printStackTrace();
                }
            }
        }

    }

    private void writeFile(FileWriter fw) throws IOException
    {

        if (params != null)
        {
            writeFromHash(params, fw);
            fw.write(newLine);
        }
        Iterator<TableModel> it = modelos.iterator();
        while (it.hasNext())
        {
            writeModels((TableModel) it.next(), fw);
            fw.write(newLine);
            fw.write(newLine);
        }
    }

    private void writeModels(TableModel mdl, FileWriter fw) throws IOException
    {
        int cols = mdl.getColumnCount();
        int rows = mdl.getRowCount();
        
        String line = ""; 
        line += newLine;
        for (int j = 0; j < cols; j++)
        {

            Object val = mdl.getColumnName(j);
            if (val == null)
            {
                val = "";
            }

            String valor = val.toString().replaceAll("\n", "").replaceAll("\r", "").trim();
            
            valor = valor.replaceAll("\"","\\\"" );
            valor = valor.equals("") ? valor : "\"" + valor + "\"";
            line += valor;

            if (j < (cols - 1))
            {
                line += ",";
            }
        }

        if (line.length() > 0)
        {
            fw.write(line);
        }

        for (int i = 0; i < rows; i++)
        {
            line = newLine;
            for (int j = 0; j < cols; j++)
            {
                Object val = mdl.getValueAt(i, j);
                if (val == null)
                {
                    val = "";
                }
                String valor = val.toString().replaceAll("\n", "").replaceAll("\r", "").trim();
                valor = valor.replaceAll("\"","'" );
                valor = valor.equals("") ? valor : "\"" + valor + "\"";
                line += valor;

                if (j < (cols - 1))
                {
                    line += ",";
                }
            }
            fw.write(line);
        }

    }

    private void writeFromHash(LinkedHashMap<String, String> ht, FileWriter fw) throws IOException
    {
        Iterator<String> it = ht.keySet().iterator();
        while (it.hasNext())
        {
            String cve = (String) it.next();

            Object val = ht.get(cve);
            if (val == null)
            {
                val = "";
            }

            fw.write(
                "\""
                    + cve.replaceAll("\n", "").replaceAll("\r", "").trim()
                    + "\",\""
                    + val.toString().replaceAll("\n", "").replaceAll("\r", "").trim()
                    + "\""+newLine);
        }
    }
}