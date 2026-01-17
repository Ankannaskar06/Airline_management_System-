package AMSR;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CancelFlight extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13;
    JButton bt1, bt2;
    JPanel p1, p2, p3;
    JTextField tf1, tf2, tf3, tf4, tf5, tf6, tf7, tf8, tf9, tf10, tf11;
    Font f, f1;
    Choice ch1;

    CancelFlight() {
        super("Cancel Flight");
        setLocation(50, 10);
        setSize(1100, 650);
        f = new Font("Arial", Font.BOLD, 25);
        f1 = new Font("Arial", Font.BOLD, 18);
        ch1 = new Choice();
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "Select distinct tid from bookedflight";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                ch1.add(rest.getString("tid"));
            }
            rest.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        l1 = new JLabel("Cancel your flight ticket");
        l2 = new JLabel("Ticket Id");
        l3 = new JLabel("Source");
        l4 = new JLabel("Destination");
        l5 = new JLabel("Class");
        l6 = new JLabel("Price");
        l7 = new JLabel("Flight Code");
        l8 = new JLabel("Flight Name");
        l9 = new JLabel("Journey Date");
        l10 = new JLabel("Journey Time");
        l11 = new JLabel("Username");
        l13 = new JLabel("Name");

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf6 = new JTextField();
        tf7 = new JTextField();
        tf8 = new JTextField();
        tf9 = new JTextField();
        tf10 = new JTextField();
        tf11 = new JTextField(); // Added JTextField for reason

        bt1 = new JButton("Cancel Flight");
        bt2 = new JButton("Back");

        bt1.addActionListener(this);
        bt2.addActionListener(this);

        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setForeground(new java.awt.Color(232, 2, 125));

        l1.setFont(f);
        l2.setFont(f1);
        l3.setFont(f1);
        l4.setFont(f1);
        l5.setFont(f1);
        l6.setFont(f1);
        l7.setFont(f1);
        l8.setFont(f1);
        l9.setFont(f1);
        l10.setFont(f1);
        l11.setFont(f1);
        l13.setFont(f1);
        ch1.setFont(f1);

        tf1.setFont(f1);
        tf2.setFont(f1);
        tf3.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);
        tf6.setFont(f1);
        tf7.setFont(f1);
        tf8.setFont(f1);
        tf9.setFont(f1);
        tf10.setFont(f1);
        tf11.setFont(f1);

        bt1.setFont(f1);
        bt2.setFont(f1);

        l2.setForeground(new java.awt.Color(20, 2, 117));
        l3.setForeground(new java.awt.Color(20, 2, 117));
        l4.setForeground(new java.awt.Color(20, 2, 117));
        l5.setForeground(new java.awt.Color(20, 2, 117));
        l6.setForeground(new java.awt.Color(20, 2, 117));
        l7.setForeground(new java.awt.Color(20, 2, 117));
        l8.setForeground(new java.awt.Color(20, 2, 117));
        l9.setForeground(new java.awt.Color(20, 2, 117));
        l10.setForeground(new java.awt.Color(20, 2, 117));
        l11.setForeground(new java.awt.Color(20, 2, 117));
        l13.setForeground(new java.awt.Color(20, 2, 117));

        bt1.setBackground(new java.awt.Color(176, 4, 21));
        bt2.setBackground(Color.BLACK);

        bt1.setForeground(Color.WHITE);
        bt2.setForeground(new java.awt.Color(230, 225, 225));

        p1 = new JPanel();
        p1.setLayout(new GridLayout(1, 1, 10, 10));
        p1.add(l1);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(12, 2, 10, 10));

        p2.add(l2);
        p2.add(ch1);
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
        p2.add(l13);
        p2.add(tf10);
        p2.add(bt1);
        p2.add(bt2);

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 1, 10, 10));

        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("AMSR/Image Icon/F20.jpg"));
        Image img1 = img.getImage().getScaledInstance(600, 350, Image.SCALE_SMOOTH);
        ImageIcon ic1 = new ImageIcon(img1);
        l12 = new JLabel(ic1);
        p3.add(l12);

        setLayout(new BorderLayout(10, 10));
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.CENTER);
        add(p3, BorderLayout.WEST);

        ch1.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    try {
                        ConnectionClass obj = new ConnectionClass();
                        String tid = ch1.getSelectedItem();
                        String q1 = "Select * from bookedflight where tid='" + tid + "'";
                        ResultSet rest1 = obj.stm.executeQuery(q1);
                        while (rest1.next()) {
                            tf1.setText(rest1.getString("source"));
                            tf2.setText(rest1.getString("destination"));
                            tf3.setText(rest1.getString("class_name"));
                            tf4.setText(rest1.getString("price"));
                            tf5.setText(rest1.getString("fcode"));
                            tf6.setText(rest1.getString("fname"));
                            tf7.setText(rest1.getString("journey_date"));
                            tf8.setText(rest1.getString("journey_time"));
                            tf9.setText(rest1.getString("username"));
                            tf10.setText(rest1.getString("name"));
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
            String tid = ch1.getSelectedItem();
            String reason = tf11.getText(); // Reason for cancellation
            String status = "cancel";

            try {
                ConnectionClass obj3 = new ConnectionClass();
                String q1 = "INSERT INTO cancelFlight (tid, reason, status) VALUES (?, ?, ?)";
                PreparedStatement pst = obj3.con.prepareStatement(q1);
                pst.setString(1, tid);
                pst.setString(2, reason);
                pst.setString(3, status);
                int aa = pst.executeUpdate();
                if (aa == 1) {
                    JOptionPane.showMessageDialog(null, "Your flight is successfully cancelled");
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to cancel flight. Please try again.");
                }
                pst.close();
            } catch (Exception ee) {
                ee.printStackTrace();
            }
        } else if (e.getSource() == bt2) {
            int option = JOptionPane.showConfirmDialog(null, "Are you sure you want to go back?");
            if (option == JOptionPane.YES_OPTION) {
                this.setVisible(false);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CancelFlight().setVisible(true));
    }
}
