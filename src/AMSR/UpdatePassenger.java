package AMSR;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Random;
import AMSR.ConnectionClass;



public class UpdatePassenger extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12;
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9;
    Font f, f1;
    Choice ch;

    UpdatePassenger() {
        super("Update Passenger");
        setLocation(450, 10);
        setSize(740, 600);
        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);

        ch = new Choice();
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "Select username from passenger";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                ch.add(rest.getString("username"));
            }
            rest.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        l1 = new JLabel("Update Passenger Details");
        l2 = new JLabel("Username");
        l3 = new JLabel("Name");
        l4 = new JLabel("Age");
        l5 = new JLabel("Date of Birth");
        l6 = new JLabel("Address");
        l7 = new JLabel("Phone");
        l8 = new JLabel("Email");
        l9 = new JLabel("Nationality");
        l10 = new JLabel("Gender");
        l11 = new JLabel("Passport");

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf8 = new JTextField();
        tf9 = new JTextField();

        bt1 = new JButton("Update Passenger");
        bt2 = new JButton("Back");

        l1.setHorizontalAlignment(JLabel.CENTER);

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(11, 2, 10, 10));

        p2.add(l2);
        p2.add(ch);
        p2.add(l3);
        p2.add(tf1);
        p2.add(l4);
        p2.add(tf2);
        p2.add(l5);
        p2.add(tf3);
        p2.add(l6);
        p2.add(tf4);
        p2.add(l7);
        p2.add(tf5);
        p2.add(l8);
        p2.add(tf6);
        p2.add(l9);
        p2.add(tf7);
        p2.add(l10);
        p2.add(tf8);
        p2.add(l11);
        p2.add(tf9);
        p2.add(bt1);
        p2.add(bt2);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("AMSR/Image Icon/F01.jpg"));
        Image originalImage = img.getImage();
        Image scaledImage = originalImage.getScaledInstance(620, 470, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        l12 = new JLabel(scaledIcon);
        p3.add(l12);
        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.WEST);

        ch.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    try {
                        ConnectionClass obj2 = new ConnectionClass();
                        String username = ch.getSelectedItem();
                        String q1 = "Select * from passenger where username='" + username + "'";
                        ResultSet rest1 = obj2.stm.executeQuery(q1);
                        if (rest1.next()) {
                            tf1.setText(rest1.getString("name"));
                            tf2.setText(rest1.getString("age"));
                            tf3.setText(rest1.getString("dob"));
                            tf4.setText(rest1.getString("address"));
                            tf5.setText(rest1.getString("phone"));
                            tf6.setText(rest1.getString("email"));
                            tf7.setText(rest1.getString("nationality"));
                            tf8.setText(rest1.getString("gender"));
                            tf9.setText(rest1.getString("passport"));
                        }
                        rest1.close();
                    } catch (Exception exx) {
                        exx.printStackTrace();
                    }
                }
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bt1) {
            String username = ch.getSelectedItem();
            String name = tf1.getText();
            String age = tf2.getText();
            String dob = tf3.getText();
            String address = tf4.getText();
            String phone = tf5.getText();
            String email = tf6.getText();
            String nationality = tf7.getText();
            String gender = tf8.getText();
            String passport = tf9.getText();

            try {
                ConnectionClass obj3 = new ConnectionClass();
                String q1 = "update passenger set name = '" + name + "', age = '" + age + "', dob = '" + dob +
                            "', address = '" + address + "', phone = '" + phone + "', email = '" + email +
                            "', nationality = '" + nationality + "', gender = '" + gender + "', passport = '" + passport +
                            "' where username = '" + username + "'";
                int aa = obj3.stm.executeUpdate(q1);
                if (aa == 1) {
                    JOptionPane.showMessageDialog(null, "Passenger data successfully updated");
                    this.setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update passenger data");
                }
            } catch (Exception ee) {
                ee.printStackTrace();
            }
        } else if (e.getSource() == bt2) {
            int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                this.setVisible(false);
            }
        }
    }

    public static void main(String[] args) {
        new UpdatePassenger().setVisible(true);
    }
}
