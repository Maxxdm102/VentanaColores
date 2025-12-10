import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaColores {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana con colores");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.LIGHT_GRAY);

        JButton btnRojo = new JButton("Rojo");
        JButton btnVerde = new JButton("Verde");
        JButton btnAzul = new JButton("Azul");

        btnRojo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.RED);
            }
        });

        btnVerde.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.GREEN);
            }
        });

        btnAzul.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                panel.setBackground(Color.BLUE);
            }
        });

        panel.add(btnRojo);
        panel.add(btnVerde);
        panel.add(btnAzul);

        frame.add(panel);
        frame.setVisible(true);
    }
}
