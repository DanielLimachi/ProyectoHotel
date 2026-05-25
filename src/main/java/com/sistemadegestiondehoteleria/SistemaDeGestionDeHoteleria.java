
package com.sistemadegestiondehoteleria;

import java.sql.Connection;

public class SistemaDeGestionDeHoteleria {

    public static void main(String[] args) {
        ConexionSQL cc = new ConexionSQL();

        Connection cn = cc.conectar();
    }
}
