package finalproject;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Pruebas {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClientesVista vista = new ClientesVista();
            new ClienteControl(vista);

            JFrame frame = new JFrame("Prueba Fase 2 - Punto 9 (Clientes)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1100, 620);
            frame.setLocationRelativeTo(null);
            frame.add(vista);
            frame.setVisible(true);
        });
    }
}