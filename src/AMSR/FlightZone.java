package AMSR;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class FlightZone extends JFrame {
    private JTable table;
    Choice ch1;

    public static void main(String[] args) {
        new FlightZone().setVisible(true);
    }

    FlightZone() {
        getContentPane().setBackground(new java.awt.Color(77,157,227));
        getContentPane().setFont(new Font("Arial",Font.BOLD,10));
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860,523);
        setLayout(null);
        setVisible(true);
        
        JLabel flightCode=new JLabel("Flight Code");
        flightCode.setFont(new Font("Arial",Font.BOLD,18));
        flightCode.setBounds(100,100,150,30);
        flightCode.setForeground(new Color(15,11,1));
        add(flightCode);
        
        JLabel flightDetailsLabel=new JLabel("Flight Details");
        flightDetailsLabel.setFont(new Font("Arial",Font.BOLD,18));
        flightDetailsLabel.setBounds(250,20,570,35);
        flightDetailsLabel.setForeground(new Color(15,11,1));
        add(flightDetailsLabel);
        
        JButton bt=new JButton("Show Details");
        bt.setFont(new Font("Arial",Font.BOLD,20));
        bt.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent ae) {
                try {
                    String code = ch1.getSelectedItem();
                    ConnectionClass c = new ConnectionClass();
                    String str = "SELECT * FROM flight WHERE f_code='" + code + "'";
                    ResultSet rs = c.stm.executeQuery(str);  
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                    // Refresh table display
                    table.revalidate();
                    table.repaint();
                } catch (Exception ee) {
                    ee.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: Failed to fetch flight details.");
                }
            }
        });
        bt.setBounds(560,100,220,30);
        add(bt);
        
        table = new JTable();
        table.setBackground(Color.WHITE);
        table.setFont(new Font("Arial", Font.BOLD, 18));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(23, 250, 800, 200); // Adjust the size and position as needed
        add(scrollPane);
       
        ch1 = new Choice();
        ch1.setBounds(290, 103, 200, 35);
        ch1.setFont(new Font("Arial", Font.BOLD, 18));
        add(ch1);
        
        try {
            ConnectionClass con = new ConnectionClass();
            String str = "SELECT DISTINCT f_code FROM flight";
            ResultSet rs = con.stm.executeQuery(str);
            while(rs.next()) {
               ch1.add(rs.getString("f_code"));
            }
        } catch(Exception ee) {
            ee.printStackTrace();
        }     
        
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setSize(900, 650);
        setVisible(true);
        setLocation(100, 50);
    }
}
