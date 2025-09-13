/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinal;

import conexion.CreateConection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;


/**
 *
 * @author NOTEBOOK
 */
public class Proyectofinal {

    /**
     * @param args the command line arguments
     * @throws java.sql.SQLException
     */
    public static void main(String[] args) throws SQLException{
     
        // TODO code application logic here
        CreateConection conexionPostgres = new CreateConection();
        Connection con = conexionPostgres.getConection();
        
        try{
            Statement smt = con.createStatement();
        String qry = "insert into public.cliente (nombre,apellido,limite_credito)" + "values ('Pedro', 'Pedrito', 1000)";
            int filasInsertadas=smt.executeUpdate(qry);
            System.out.println("Total registros insertados"+filasInsertadas);
            smt.close();
            } catch (SQLException e){
                e.getMessage(); 
    
    }
    }
    
}
