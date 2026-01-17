package AMSR;

import net.proteanit.sql.DbUtils;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;





public class CheckPaymentDetails extends JFrame
{
    JTextField textField;
    JTable table;
    JLabel Sector,FlightCode,Capacity,Classcode,Classname,label;
    
    
    
   public static void main(String[] args) 
   {
       new CheckPaymentDetails();
   }
    CheckPaymentDetails()
    {
        initializa();
    }
    private void initializa()
{
   setTitle("Payment Details");
   getContentPane().setBackground(Color.WHITE);
   setSize(860,486);
   setLayout(null);
   
   JLabel Fcode=new JLabel("Username");
   Fcode.setFont(new Font("Arial",Font.BOLD,16));
   Fcode.setBounds(190,160,150,26);
   add(Fcode);
   
   textField=new JTextField();
   textField.setBounds(300,160,150,26);
   textField.setFont(new Font("Arial",Font.BOLD,14));
   add(textField);
   
   table=new JTable();
   table.setBounds(93,297,766,87);
   add(table);
   
   JButton Show=new JButton("Show");
   Show.setFont(new Font("Arial",Font.BOLD,14));
   Show.setBackground(Color.BLACK);
   Show.setBackground(Color.WHITE);
   Show.setBounds(500,160,150,26);
   add(Show);
   
   Sector=new JLabel("Check Payment Details");
   Sector.setForeground(Color.BLUE);
   Sector.setFont(new Font("Arial",Font.BOLD,33));
   Sector.setBounds(291,17,800,39);
   add(Sector);
   
   FlightCode=new JLabel("Ticket Id");
   FlightCode.setFont(new Font("Arial",Font.BOLD,14));
   FlightCode.setBounds(117,262,108,26);
   add(FlightCode);
   
   Capacity=new JLabel("Price");
   Capacity.setBounds(237,268,38,14);
   Capacity.setFont(new Font("Arial",Font.BOLD,14));
   add(Capacity);
   
   Classcode=new JLabel("Journey Date");
   Classcode.setFont(new Font("Arial",Font.BOLD,14));
   Classcode.setBounds(362,264,101,24);
   add(Classcode);
   
   Classname=new JLabel("Journey Time");
   Classname.setFont(new Font("Arial",Font.BOLD,14));
   Classname.setBounds(485,268,114,14);
   add(Classname);
   
   JLabel Cardno=new JLabel("Username");
   Cardno.setFont(new Font("Arial",Font.BOLD,14));
   Cardno.setBounds(620,269,101,19);
   add(Cardno);
   
   JLabel Phoneno=new JLabel("Status");
   Phoneno.setFont(new Font("Arial",Font.BOLD,14));
   Phoneno.setBounds(752,264,86,24);
   add(Phoneno);
   
   label=new JLabel("");
   ImageIcon ic=new ImageIcon(ClassLoader.getSystemResource("AMSR/Image Icon/ARM2.jpg"));
   Image img=ic.getImage().getScaledInstance(1500,800,Image.SCALE_SMOOTH);
   ImageIcon ic1=new ImageIcon(img);
   label.setIcon(ic1);
   label.setBounds(0,0,960,590);
   add(label);
   setVisible(true);
   
   Show.addActionListener(new ActionListener()
   {
       public void actionPerformed(ActionEvent ae)
       {
           try
           {
               String usn =textField.getText();
               ConnectionClass obj=new ConnectionClass();
               String str ="select tid,price,journey_date,jouneytime,username,status from bookedflight where username='"+usn+"'and status='success'";
               ResultSet rs=obj.stm.executeQuery(str);
               table.setModel(DbUtils.resultSetToTableModel(rs));
               table.setFont(new Font("Arial",Font.BOLD,14));
           }
           catch(SQLException e)    
           {
               e.printStackTrace();
           }
       }
   });
}
}
