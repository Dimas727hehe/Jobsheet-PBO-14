package id.ac.polinema.ui;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

/**
 * Langkah 3 (Giliranmu): panel kecil studi kasus Booking yang disusun lewat kode.
 * Versi Matisse-nya adalah BookingLayoutByMatisse.
 */
public class BookingLayoutByCode extends JFrame {

    public BookingLayoutByCode() {
        setTitle("Booking (by code)");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Booking"));
        panel.add(new JLabel("Owner:"));
        panel.add(new JTextField(10));
        panel.add(new JLabel("Account:"));
        panel.add(new JTextField(10));
        panel.add(new JLabel("Service:"));
        panel.add(new JComboBox<>(new String[]{"Deposit", "Withdrawal", "Customer Service", "Account Opening"}));
        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new BookingLayoutByCode().setVisible(true));
    }
}
