/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.demo;

import static com.mycompany.demo.DBConnection.getConnection;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.SwingUtilities;

/**
 *
 * @author Administrator
 */
public class Demo {

     public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                new Login().setVisible(true);
            }
        });
    }
}
