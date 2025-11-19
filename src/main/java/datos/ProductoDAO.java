package datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Producto;


public class ProductoDAO {
    
    //CRUD - Create - Read - Update - Delete 
    private static final String SQL_SELECT = 
            "SELECT id, nombre, cantidad FROM productos";
    
    public List<Producto> listar(){
        List<Producto> Productos = new ArrayList<>();
        try(Connection conn = Conexion.getConnection();
                PreparedStatement stmt = conn.prepareStatement(SQL_SELECT);
                ResultSet rs = stmt.executeQuery()){
            // Iteramos los clientes de bd
            while(rs.next()){
                Producto producto = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("cantidad"),
                        rs.getString("tipo")
                      
                );
                Productos.add(producto);
            }
        } catch (SQLException ex) {
           ex.printStackTrace(System.out);
        }
        return Productos;
        
    }
    
}
