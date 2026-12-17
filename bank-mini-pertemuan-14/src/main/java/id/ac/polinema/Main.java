package id.ac.polinema;

import id.ac.polinema.ui.BankMiniFrame;
import id.ac.polinema.ui.BookingFrame;
import id.ac.polinema.ui.CustomerPracticeForm;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new BankMiniFrame().setVisible(true));
        java.awt.EventQueue.invokeLater(() -> {
            BookingFrame booking = new BookingFrame();
            booking.setLocation(booking.getX() + 40, booking.getY() + 40);
            booking.setVisible(true);
        });
        java.awt.EventQueue.invokeLater(() -> {
            CustomerPracticeForm practice = new CustomerPracticeForm();
            practice.setLocation(practice.getX() + 80, practice.getY() + 80);
            practice.setVisible(true);
        });
    }
}
