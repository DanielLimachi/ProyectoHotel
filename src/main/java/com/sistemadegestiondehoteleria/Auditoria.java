
package com.sistemadegestiondehoteleria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Auditoria {
    Connection cn;

    ConexionSQL cc = new ConexionSQL();
    /*
    Esta clase se encarga de registrar automáticamente
    los movimientos importantes del sistema
    en la tabla AUDITORIA de SQL Server.

    Se utiliza para guardar acciones como:
    - inicio de sesión
    - cierre de sesión
    - modificación de tarifas
    - registro de huéspedes
    - check-out

    De esta forma el sistema mantiene
    un historial de actividades realizadas
    por los usuarios.*/
    
    public Auditoria(){

        cn = cc.conectar();
        
    }

    public void registrar(
            String accion){

        try{

            PreparedStatement ps =
                    cn.prepareStatement(

                "INSERT INTO auditoria "

              + "(usuario, accion, fecha) "

              + "VALUES (?, ?, GETDATE())"

            );

            ps.setString(
                    1,
                    Sesion.usuarioActual);

            ps.setString(
                    2,
                    accion);

            ps.executeUpdate();

        } catch(SQLException e){

            System.out.println(
                    e.getMessage());
        }
    }
    
    
}
