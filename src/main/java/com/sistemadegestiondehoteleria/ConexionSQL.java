
package com.sistemadegestiondehoteleria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSQL {
    
    //creamos la clase connection
    Connection cn;
    public Connection conectar(){
        try{
            String url ="jdbc:sqlserver://localhost:1433;"
            + "databaseName=HoteleriaBD;"
            + "user=adminhotel;"
            + "password=123456;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";
            
            cn = DriverManager.getConnection(url);
            System.out.println("CONEXION EXITOSA");
            
        } catch(SQLException e){
            System.out.println("ERROR DE CONEXION");
            System.out.println(e.getMessage());
        }
        return cn;
        
    }
    
    
}
