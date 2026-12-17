package id.ac.polinema.ui;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

/**
 * Contoh terpandu Langkah 3: panel yang disusun lewat kode (tanpa Matisse).
 */
public class LayoutByCodeExample extends JFrame {

    public LayoutByCodeExample() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Customer"));
        panel.add(new JLabel("Owner:"));
        panel.add(new JTextField(10));
        panel.add(new JLabel("Phone:"));
        panel.add(new JTextField(10));
        add(panel);
        pack();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new LayoutByCodeExample().setVisible(true));
    }
}
