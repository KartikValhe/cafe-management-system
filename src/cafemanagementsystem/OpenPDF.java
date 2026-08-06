package cafemanagementsystem;

import java.io.File;
import javax.swing.JOptionPane;

public class OpenPDF {
    
    public static void openById(String id){
        
        try{
            if((new File("D:\\Cafe Bills\\" + id + ".pdf")).exists()){
                Process p = Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler D:\\Cafe Bills\\" + id + ".pdf");
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
        
    }
    
}
