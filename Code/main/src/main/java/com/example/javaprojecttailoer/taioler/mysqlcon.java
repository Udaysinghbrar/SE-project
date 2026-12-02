package com.example.javaprojecttailoer.taioler;

import java.sql.Connection;
import java.sql.DriverManager;

public class mysqlcon {
    public static Connection doConnect()
    {
        Connection con =null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/tailor","root","Udaysingh09");
        }
        catch (Exception exp)
        {
         exp.printStackTrace();
        }
        return con;
    }
    public static void main(String args[])
    {
        if(doConnect()==null)
            System.out.println("Sorry");
        else System.out.println("Sucessfully Connected");

    }
}
