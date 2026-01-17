package AMSR;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class ViewCanceledTicket extends JFrame {
    JTable t;
    String x[] = {"Ticket ID", "Source", "Destination", "Class", "Price", "Flight Code", "Flight Name", "Journey Date", "Journey Time", "Username", "Name", "Reason"};
    String y[][] = new String[20][12];
    int i = 0, j = 0;
    Font f;

    ViewCanceledTicket() {
        super("All Passenger Details");
        setSize(1300, 400);
        setLocation(0, 10);
        f = new Font("Arial", Font.BOLD, 16);
        try {
            ConnectionClass obj = new ConnectionClass();
            String q = "select * from CancelFlight";
            ResultSet rest = obj.stm.executeQuery(q);
            while (rest.next()) {
                y[i][j++] = rest.getString("Tkid");
                y[i][j++] = rest.getNString("source");
                y[i][j++] = rest.getNString("Destination");
                y[i][j++] = rest.getNString("Class_name");
                y[i][j++] = rest.getNString("price");
                y[i][j++] = rest.getNString("fcode");
                y[i][j++] = rest.getNString("fname");
                y[i][j++] = rest.getNString("journey_date");
                y[i][j++] = rest.getNString("journey_time");
                y[i][j++] = rest.getNString("username");
                y[i][j++] = rest.getNString("name");
                y[i][j++] = rest.getNString("reason");
                i++;
                j = 0;
            }
            t = new JTable(y, x);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        t.setFont(f);
        t.setBackground(Color.BLACK);
        t.setForeground(Color.WHITE);
        JScrollPane js = new JScrollPane(t);
        add(js);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewCanceledTicket().setVisible(true);
        });
    }
}
