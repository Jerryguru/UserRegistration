package org.example;

import org.example.util.DBUtil;

import java.sql.Connection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Connection con = DBUtil.getConnection();

        if(con != null){
            System.out.println("Connection Success");
        } else {
            System.out.println("Connection Failed");
        }
    }
}