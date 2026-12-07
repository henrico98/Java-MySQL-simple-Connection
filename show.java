package com.example;

import java.sql.ResultSet;
import java.sql.SQLException;

public class show {

// EMPLOYEES ↓ ↓ ↓
    public void show_emp(ResultSet result) throws SQLException {
        
        System.out.printf("%n%-15s %-15s %-10s %-10s%n","NAME", "LAST NAME", "AGE", "SALARY");
        System.out.println("___________________________________________________________");

        while(result.next()) {
            System.out.printf("%-15s %-15s %-10d R$ %-10.2f %n", 
            result.getString("NAME"), result.getString("LAST_NAME"), 
            result.getInt("AGE"), result.getDouble("SALARY"));
        }
        System.out.println();
    }

// PAYROLL ↓ ↓ ↓
    public void show_pay(ResultSet result) throws SQLException {
        System.out.printf("%n%-15s %-15s %15s %15s %15s%n","NAME", "LAST NAME", "SALARY", "COMMISSIONS", "TOTAL");
        System.out.println("______________________________________________________________________________________________________________________");

        while(result.next()) {
            System.out.printf("%-15s %-15s R$ %12.2f %12d R$ %12.2f%n", 
            result.getString("NAME"), result.getString("LAST_NAME"), 
            result.getDouble("SALARY"), result.getInt("COMMISSIONS"),
            result.getDouble("TOTAL")); 
        }
        System.out.println();
    }

}
