package org.neo.admin.gui.infraestructura;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * @author Ing. Gabriel Dolores Garc&iacute;a.
 * @version 1.0
 * @serial
 */
public class ExportToExcel
{
    private static ExportToExcel singl = null;
    private static String procName = "cmd /c start EXCEL.EXE";
//    private final Dialogos dlg = new Dialogos((JFrame)null);
    private final String defaultPlantilla = "RepGenerico.xlt";
    private String nombPlantilla = defaultPlantilla;
    private static boolean isWin9x = false; 

    private ExportToExcel()
    {
    }

    public static ExportToExcel getInstance()
    {
        if (singl == null)
        {
            singl = new ExportToExcel();
        }
        
        Properties prop = System.getProperties();
        String soName = prop.getProperty("os.name");
        System.out.println("SO name:"+soName);
        if(soName.indexOf("Windows 9")<0)
        {
            procName = "cmd /c start EXCEL.EXE";
        }
        else 
        {
            isWin9x = true;
        }

        return singl;

    }

    /**
     * @param f
     * @return
     */
    public Process export(File f)
    {
        if (f == null)
        {
            throw new NullPointerException("File null");
        }

        Process proc = null;

        String fName = f.getAbsolutePath();        

        String param;
        try
        {
            param = getPlantilla(f.getParent()).getAbsolutePath();
        }
        catch (IOException e)
        {
            e.printStackTrace();
            return null;
        }

        if (param == null)
        {
            return null;
        }

        try
        {
        	String lineaEj = null;           
            if(isWin9x)
            {
                 System.out.println("ES WIN 9X");                 
                 lineaEj = "excel " + fName+ " "+param;
                 System.out.println("linea "+lineaEj);
                 proc = Runtime.getRuntime().exec(lineaEj);
                 proc.waitFor();
                 System.out.println("salio");
            }
            else
            {
            	lineaEj = procName + " " + "\"" + fName;
//            			+ "\"" + " \"" + param+"\"";
                proc = Runtime.getRuntime().exec(lineaEj);
            }            
        }
        catch (Exception ex)
        {
//            dlg.dialogoMensaje("No se encontró la aplicación para abrir el archivo: " + fName);
            ex.printStackTrace();
            return null;
        }

        return proc;
    }
    protected String getNombPlantilla()
    {
        return (nombPlantilla == null)
            ? defaultPlantilla
            : (nombPlantilla.equals("") ? defaultPlantilla : nombPlantilla);
    }

    private File getPlantilla(String path) throws IOException
    {
        InputStream is = null;
        FileOutputStream os = null;
        BufferedInputStream br = null;
        File salida = null;

        try
        {
            is = getClass().getResourceAsStream("/" + getNombPlantilla());

            if (is == null)
            {
                System.out.println("Error no se encontro el archivo:");
                return null;
            }

            salida = new File(path + "\\" + getNombPlantilla());
            if (salida.exists())
            {
                salida.delete();
            }

            try
            {
                os = new FileOutputStream(salida);
            }
            catch (FileNotFoundException e)
            {
                e.printStackTrace();
                return null;
            }

            br = new BufferedInputStream(is);
            byte[] buffer = null;
            int disponibles = br.available();

            while (disponibles > 0)
            {

                buffer = new byte[disponibles];
                if (br.read(buffer, 0, disponibles) < 0)
                    break;

                os.write(buffer);
                disponibles = br.available();
            }

        }
        finally
        {
            try
            {
                if (br != null)
                {
                    br.close();
                }
                if (is != null)
                {
                    is.close();
                }
                if (os != null)
                {
                    os.close();
                }
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }

        }

        return salida;
    }

    /**
     * @param string
     */
    public void setNombPlantilla(String string)
    {
        nombPlantilla = string;
    }

}
