

package proyecto_2015;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author JoelKelvin
 */
public class PROYECTO_2015 {

  public static Connection con;
    public static void main(String[] args) {
       try{
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            con=DriverManager.getConnection("jdbc:odbc:EJERCICIO");
            JOptionPane.showMessageDialog(null, "CONEXION EXISTOSA");
          REDUCION_STOCK r =  new REDUCION_STOCK();
          r.show();
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
}
