/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control_Modulo;
    import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import ConexionDB.ConexionSQL; // Tu clase de conexión
/**
 *
 * @author Alex Magallanes
 */
public class Control_Modulo {


public class AsistenteCombobox {

    // Ponemos el método como "static" para poder usarlo sin necesidad de instanciar la clase con 'new'
    public static void rellenar(JComboBox<String> comboBox, String tabla, String columnaMostrar) {
        ConexionSQL conexionSQL = new ConexionSQL();
        Connection con = conexionSQL.obtenerConexion();
        
        // Consulta SQL ordenada alfabéticamente
        String sql = "SELECT " + columnaMostrar + " FROM " + tabla + " ORDER BY " + columnaMostrar + " ASC";
        
        try {
            comboBox.removeAllItems();
            comboBox.addItem("Seleccione");
            
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                comboBox.addItem(rs.getString(columnaMostrar));
            }
            
            rs.close();
            st.close();
            con.close();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al cargar " + tabla + ": " + e.getMessage());
        }
    }
}
}
