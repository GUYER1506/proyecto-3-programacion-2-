/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import javax.swing.ComboBoxModel;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;
/**
 *
 * @author etzan
 */
public class genero {
      Conexion cn;
    private String genero;
    private int id,id_genero;

    public genero() {
    }

    public genero(String genero, int id, int id_genero) {
        this.genero = genero;
        this.id = id;
        this.id_genero = id_genero; 
    }

    public String getPuesto() {
        return genero;
    }

    public void setPuesto(String genero) {
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_genero() {
        return id_genero;
    }

    public void setId_genero(int id_genero) {
        this.id_genero = id_genero;
    }
    
    public DefaultComboBoxModel leer(){
     DefaultComboBoxModel combo = new DefaultComboBoxModel();
     try{
         cn  = new Conexion();
         cn.abrir_conexion();
         String query = "select id_genero,genero from genero;";
         ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
                combo.addElement("0) Elija genero");
            while(consulta.next()){
                combo.addElement(consulta.getString("id_genero") +") " + consulta.getString("genero"));
            }
         cn.cerrar_conexion();
     }catch(SQLException ex){
       System.out.println("Error: " + ex.getMessage());
     }
     return combo;
     
    }
}


