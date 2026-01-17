package AMSR;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class ViewPassenger extends JFrame 
{
    JTable t;
    String x[]={"Username","name","age","dob","address","phone","email","nationality","gender","passport"};
    String y[][]=new String[20][10];
    int i=0,j=0;
    Font f;
     
     ViewPassenger()
    {
        super ("All Passenger Details");
        setSize(1300,400);
        setLocation(0,10);
        f=new Font("Arial",Font.BOLD,16);
        
        try
        {
            ConnectionClass obj=new ConnectionClass();
            String q="select *from passenger";
            ResultSet rest=obj.stm.executeQuery(q);
            while(rest.next())
            {
                y[i][j++]=rest.getString("Username");
                y[i][j++]=rest.getNString("name");
                y[i][j++]=rest.getNString("age");
                y[i][j++]=rest.getNString("dob");
                y[i][j++]=rest.getNString("address");
                y[i][j++]=rest.getNString("phone");
                y[i][j++]=rest.getNString("Email");
                y[i][j++]=rest.getNString("nationality");
                y[i][j++]=rest.getNString("gender");
                y[i][j++]=rest.getNString("passport");
                i++;
                j=0;
            }
            t=new JTable(y,x);
            
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
        t.setFont(f);
        t.setBackground(Color.BLACK);
        t.setForeground(Color.WHITE);
        JScrollPane js=new JScrollPane(t);
        add(js);
    }
    public static void main(String[] args)
    {
        new ViewPassenger().setVisible(true);
    }
}

