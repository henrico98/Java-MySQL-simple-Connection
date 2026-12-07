package com.example;

import java.util.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class menu {

    show show_data = new show();
        
        private static final String URL     = "jdbc:mysql://localhost:xxxx/xxxx?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        private static final String USUARIO = "xxxxxx";
        private static final String SENHA   = "xxxxxx";

        public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);

    }
    
    public void manu(Scanner scan) throws InterruptedException {

    boolean stay = true;

    while(stay) {

        System.out.println("-->     <ADDEM>       -->       To add an employer to database.");
        System.out.println("-->     <REMEM>       -->       To remove an employer from database.");
        System.out.println("-->     <SHOEM>       -->       To Show an employer's table.");
        System.out.println("-->     <EXIT>        -->        To exit");

        try {

        System.out.print("\nTRANSACTION --> ");

        String transa = scan.nextLine().toUpperCase();

        switch(transa) {

            case "<ADDEM>":

                System.out.print("Enter the employer's name > ");     String name = scan.nextLine().toUpperCase();
                System.out.print("Enter " + name + "'s last name > ");  String last = scan.nextLine().toUpperCase();
                System.out.print("Enter " + name + "'s gender > ");     String gender = scan.nextLine().toUpperCase();
                System.out.print("Enter " + name + "'s age > ");        int age = scan.nextInt();
                System.out.print("Enter " + name + "'s salary > ");     double salary = scan.nextDouble();

                Thread.sleep(1000);

                String employees  = "INSERT INTO employees (NAME, LAST_NAME, GENDER, AGE, SALARY) VALUES (?, ?, ?, ?, ?)";
                String payroll    = "INSERT INTO payroll (NAME, LAST_NAME, SALARY, COMMISSIONS, TOTAL) VALUES (?, ?, ?, ?, ?)" ;

                try (Connection CONNECTION = getConexao(); 
                    PreparedStatement insert = CONNECTION.prepareStatement(employees); 
                    PreparedStatement insert_2 = CONNECTION.prepareStatement(payroll)   )  
                {
                    
                // Employees insertation ↓ ↓ ↓
                    insert.setString(1,   name);
                    insert.setString(2,   last);
                    insert.setString(3, gender);
                    insert.setInt(4,       age);
                    insert.setDouble(5, salary);
                    insert.executeUpdate(); 

                // Payroll insertation ↓ ↓ ↓
                    insert_2.setString(1, name);  
                    insert_2.setString(2, last);                      
                    insert_2.setDouble(3, salary);   
                    insert_2.setInt(4, 0);     
                    insert_2.setDouble(5, 0);  
                    insert_2.executeUpdate(); 

                    System.out.println("Sucessfully!");

              
                } catch (Exception error) {
                        error.printStackTrace();
                    }

                break;

            case "<REMEM>":

                String employees_del =  "DELETE FROM employees WHERE NAME = ? AND LAST_NAME = ?";
                String payroll_del   =  "DELETE FROM payroll WHERE NAME = ? AND LAST_NAME = ?";
                String show_table    =  "SELECT * FROM employees";

                try(Connection CONNECTION = getConexao(); 
                    PreparedStatement delete_1 = CONNECTION.prepareStatement(employees_del);
                    PreparedStatement delete_2 = CONNECTION.prepareStatement(payroll_del);
                    PreparedStatement show     = CONNECTION.prepareStatement(show_table);
                ) {

                    ResultSet results = show.executeQuery();
                    show_data.show_emp(results);

                    System.out.println("\nTo delete an user from database, folow the structure below:");

                    System.out.print("Enter the employer's name > ");       String name_del = scan.nextLine().toUpperCase();
                    System.out.print("Enter " + name_del + "'s last name >");  String last_del = scan.nextLine().toUpperCase();

                // Employees data remove ↓ ↓ ↓
                    delete_1.setString(1, name_del);
                    delete_1.setString(2, last_del);
                    delete_1.executeUpdate();
                
                // Payroll data remove ↓ ↓ ↓
                    delete_2.setString(1, name_del);
                    delete_2.setString(2, last_del);
                    delete_2.executeUpdate();

                    System.out.println(name_del + " " + last_del + " was removed!");
                
                } catch(Exception delete_error) {
                    delete_error.printStackTrace();
                }

                break;

            case "<SHOEM>":
            
            boolean stay_2 = true;

            while(stay_2) {

                System.out.println("\n-->     <EMPLO>     -->     To show all employees.");
                System.out.println("-->     <PAYRL>     -->     To show payroll.");

                System.out.print("> "); String chose = scan.nextLine().toUpperCase();

                if( chose.equals("<EMPLO>") ) {

                    String employees_show  =  "SELECT * FROM employees";

                    try(Connection CONNECTION = getConexao(); PreparedStatement employees_table = CONNECTION.prepareStatement(employees_show)) {
                        ResultSet employees_result = employees_table.executeQuery();
                        show_data.show_emp(employees_result);
                    } 
                    stay_2 = false;

                } 
                else if( chose.equals("<PAYRL>") ) {

                    String payroll_show   =  "SELECT * FROM payroll";

                    try(Connection CONNECTION = getConexao(); PreparedStatement payroll_table = CONNECTION.prepareStatement(payroll_show)) {
                        ResultSet payroll_result = payroll_table.executeQuery();
                        show_data.show_pay(payroll_result);
                    }
                    stay_2 = false;
                    
                } else {
                    System.out.println("Error, '" + chose + "' wasnt found.");
                }
            }
                break;  
            
            case "<EXIT>":
                stay = false;
                break;
            default:
                break;
        }

            } catch(Exception r) {
                r.printStackTrace();
            }
        }
    }
}
