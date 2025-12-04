package com.rapidexpress.database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {
  private static final String URL = "jdbc:mysql://localhost:3306/rapidexpress";
  private static final String USER = "campus2023";
  private static final String PASS = "campus2023";
  
  public static Connection conectar(){
      try {
          return DriverManager.getConnection(URL, USER, PASS);
      } catch (SQLException e) {
          System.out.println("ConexionBD - Error al conectar a la BD: " + e.getMessage());
      }
      return null;
  }
} 

