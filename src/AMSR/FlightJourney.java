package AMSR;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class FlightJourney extends JFrame { 

    private JPanel contentPane;
    private JTable table;
    private JComboBox<String> sourceComboBox;
    private JComboBox<String> destinationComboBox;
    private JButton showButton;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                FlightJourney frame = new FlightJourney();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FlightJourney() {
        setTitle("JOURNEY_DETAILS");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 600);
        setLocationRelativeTo(null); // Center the frame on the screen

        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel sourceLabel = new JLabel("SOURCE");
        sourceLabel.setFont(new Font("Tahoma", Font.PLAIN, 19));
        sourceLabel.setBounds(60, 100, 150, 27);
        contentPane.add(sourceLabel);

        JLabel destinationLabel = new JLabel("DESTINATION");
        destinationLabel.setFont(new Font("Tahoma", Font.PLAIN, 19));
        destinationLabel.setBounds(350, 100, 150, 27);
        contentPane.add(destinationLabel);

        sourceComboBox = new JComboBox<>();
        sourceComboBox.setModel(new DefaultComboBoxModel<>(new String[]{"JAIPUR", "MUMBAI", "KOLKATA", "GOA", "DELHI", "HYDERABAD"}));
        sourceComboBox.setBounds(150, 100, 150, 27);
        contentPane.add(sourceComboBox);

        destinationComboBox = new JComboBox<>();
        destinationComboBox.setModel(new DefaultComboBoxModel<>(new String[]{"KOLKATA", "MUMBAI", "CHENNAI", "JAIPUR", "DELHI", "HYDERABAD"}));
        destinationComboBox.setBounds(500, 100, 150, 27);
        contentPane.add(destinationComboBox);

        showButton = new JButton("SHOW");
        showButton.setBackground(Color.BLACK);
        showButton.setForeground(Color.WHITE);
        showButton.setBounds(680, 100, 100, 30);
        contentPane.add(showButton);

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(23, 150, 800, 400);
        contentPane.add(scrollPane);

        JLabel reservationDetailsLabel = new JLabel("JOURNEY DETAILS");
        reservationDetailsLabel.setForeground(Color.BLUE);
        reservationDetailsLabel.setFont(new Font("Tahoma", Font.PLAIN, 31));
        reservationDetailsLabel.setBounds(280, 27, 359, 31);
        contentPane.add(reservationDetailsLabel);

        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                showFlightDetails();
            }
        });
    }

    private void showFlightDetails() {
        try {
            String src = (String) sourceComboBox.getSelectedItem();
            String dst = (String) destinationComboBox.getSelectedItem();

            ConnectionClass conn = new ConnectionClass(); // Replace with your custom connection class
            String query = "SELECT * FROM bookedflight WHERE source = ? AND destination = ?";
            PreparedStatement pst = conn.con.prepareStatement(query);
            pst.setString(1, src);
            pst.setString(2, dst);
            ResultSet rs = pst.executeQuery();

            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
