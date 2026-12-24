package org.neo.admin.gui.infraestructura;

import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;

import sesion.infraestructura.utilerias.ImprimeConsola;

public class EjecutaProceso
{
    private static EjecutaProceso singleton = null;
    private Object lockLinkedFrms = new Object();
    
    private EjecutaProceso()
    {
    }
    
    public static void ejecutaAccion(EjecutaAccion iEjecAcc, CommonIFrame miComonFrame)
    {
        if (singleton == null)
        {
            singleton = new EjecutaProceso();
        }
       
        Hilo h  = null;
        
        synchronized (singleton.lockLinkedFrms)
        {
            h = singleton.new Hilo(iEjecAcc, miComonFrame);
        }
        
        h.start();
    }
    
    public static void ejecutaAccion(EjecutaAccion iEjecAcc, CommonDialog miComonDialog)
    {
        if (singleton == null)
        {
            singleton = new EjecutaProceso();
        }
       
        Hilo h  = null;
        
        synchronized (singleton.lockLinkedFrms)
        {
            h = singleton.new Hilo(iEjecAcc, miComonDialog);
        }
        
        h.start();
    }
    
    private class Hilo extends Thread
    {
        private CommonIFrame commonFrame = null;
        private CommonDialog commonDialog = null;
        private EjecutaAccion iEjecuta = null;
        
        public Hilo(EjecutaAccion pEjecuta, CommonIFrame pCommonFrame)
        {
            commonFrame = pCommonFrame;
            commonDialog = null;
            iEjecuta = pEjecuta;
        }
        
        public Hilo(EjecutaAccion pEjecuta, CommonDialog pCommonDialog)
        {
        	commonDialog = pCommonDialog;
        	commonFrame = null;
            iEjecuta = pEjecuta;
        }

        public void run()
        {
        	if(commonFrame != null)
        	{
        		commonFrame.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                setEnabled(commonFrame, false);
                commonFrame.getMenu().getBarraProgreso().setVisible(true);
                commonFrame.getMenu().getBarraProgreso().setEnabled(true);
        	}
        	
        	if(commonDialog != null)
        	{
        		commonDialog.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                setEnabled(commonDialog, false);
                commonDialog.getMenu().getBarraProgreso().setVisible(true);
                commonDialog.getMenu().getBarraProgreso().setEnabled(true);
        	}
            
            try
            {
                iEjecuta.metodoAEjecutar();
            }
            catch(Exception e)
            {
                ImprimeConsola.imprimeMensaje(e);
            }
            finally
            {
            	if(commonFrame != null)
            	{
            		setEnabled(commonFrame, true);
                	commonFrame.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
                	commonFrame.getMenu().getBarraProgreso().setVisible(false);
            	}
            	
            	if(commonDialog != null)
            	{
            		setEnabled(commonDialog, true);
            		commonDialog.setCursor(Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR));
            		commonDialog.getMenu().getBarraProgreso().setVisible(false);
            	}
            }
            
            iEjecuta.finalizar();
        }
        
        private void setEnabled(CommonIFrame commFrame, boolean flag)
        {
            Container contentPane = commFrame.getContentPane();
            Component  it[] = contentPane.getComponents();
            
            for (Component c : it) 
            {
            	enableComp(c, flag);
            }
        }
        
        private void setEnabled(CommonDialog commDialog, boolean flag)
        {
            Container contentPane = commDialog.getContentPane();
            Component  it[] = contentPane.getComponents();
            
            for (Component c : it) 
            {
            	enableComp(c, flag);
            }
        }
        
        private void enableComp(Component cmp, boolean flag)
        {
            if (!(cmp instanceof Container))
            {
                return;
            }
            Container cnt = (Container) cmp;
            Component[] cmps = cnt.getComponents();
            for (int i = 0; i < cmps.length; i++)
            {
                Component c = cmps[i];
                enableComp(c, flag);
                c.setEnabled(flag);
            }
        }
    }
}
