package AMSR;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4;
    JButton bt1, bt2;
    JPasswordField pf;
    JTextField tf;
    JFrame f;

    Login() {
        f = new JFrame("Login Account");
        f.setBackground(Color.WHITE);
        f.setLayout(null);

        l1 = new JLabel();
        l1.setBounds(0, 0, 580, 350);
        l1.setLayout(null);

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("AMSR/Image Icon/ARM2.jpg"));
        Image i1 = img.getImage().getScaledInstance(580, 350, Image.SCALE_SMOOTH);
        ImageIcon img2 = new ImageIcon(i1);
        l1.setIcon(img2);

        l2 = new JLabel("username");
        l2.setBounds(120, 120, 150, 30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l1.add(l2);
        f.add(l1);

        l3 = new JLabel("Login Account");
        l3.setBounds(190, 30, 500, 50);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Arial", Font.BOLD, 30));
        l1.add(l3);

        l4 = new JLabel("Password");
        l4.setBounds(120, 170, 150, 30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l1.add(l4);

        tf = new JTextField();
        tf.setBounds(320, 120, 150, 30);
        l1.add(tf);

        pf = new JPasswordField();
        pf.setBounds(320, 170, 150, 30);
        l1.add(pf);

        bt1 = new JButton("Login");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.WHITE);
        bt1.setBounds(120, 220, 150, 40);
        l1.add(bt1);

        bt2 = new JButton("SignUp");
        bt2.setBackground(Color.BLACK);
        bt2.setForeground(Color.WHITE);
        bt2.setBounds(330, 220, 150, 40);
        l1.add(bt2);

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        f.setVisible(true);
        f.setSize(580, 350);
        f.setLocation(300, 100);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            String username = tf.getText();
            String pass = new String(pf.getPassword());
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "SELECT * FROM signup WHERE username=? AND password=?";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, username);
                pst.setString(2, pass);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    new HomePage().setVisible(true);
                    f.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "You have entered Wrong Username and Password !");
                }
                pst.close(); 
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        if (e.getSource() == bt2) {
            f.dispose();
            // Open the signup form
            new Signup().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

class Signup extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4;
    JButton bt1;
    JPasswordField pf;
    JTextField tf;
    JFrame f;

    Signup() {
        f = new JFrame("Sign Up");
        f.setBackground(Color.WHITE);
        f.setLayout(null);

        l1 = new JLabel();
        l1.setBounds(0, 0, 580, 350);
        l1.setLayout(null);

        l2 = new JLabel("username");
        l2.setBounds(120, 120, 150, 30);
        l2.setForeground(Color.BLACK);
        l2.setFont(new Font("Arial", Font.BOLD, 20));
        l1.add(l2);
        f.add(l1);

        l3 = new JLabel("Sign Up Form");
        l3.setBounds(190, 30, 500, 50);
        l3.setForeground(Color.BLACK);
        l3.setFont(new Font("Arial", Font.BOLD, 30));
        l1.add(l3);

        l4 = new JLabel("Password");
        l4.setBounds(120, 170, 150, 30);
        l4.setForeground(Color.BLACK);
        l4.setFont(new Font("Arial", Font.BOLD, 20));
        l1.add(l4);

        tf = new JTextField();
        tf.setBounds(320, 120, 150, 30);
        l1.add(tf);

        pf = new JPasswordField();
        pf.setBounds(320, 170, 150, 30);
        l1.add(pf);

        bt1 = new JButton("Sign Up");
        bt1.setBackground(Color.BLACK);
        bt1.setForeground(Color.WHITE);
        bt1.setBounds(220, 220, 150, 40);
        l1.add(bt1);

        bt1.addActionListener(this);

        f.setVisible(true);
        f.setSize(580, 350);
        f.setLocation(300, 100);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            String username = tf.getText();
            String pass = new String(pf.getPassword());
            try {
                ConnectionClass obj = new ConnectionClass();
                String q = "INSERT INTO signup (username, password) VALUES (?, ?)";
                PreparedStatement pst = obj.con.prepareStatement(q);
                pst.setString(1, username);
                pst.setString(2, pass);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Signup successful!");
                pst.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error in signup: " + ex.getMessage());
            }
        }
    }
}
