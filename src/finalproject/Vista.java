package finalproject;

import finalproject.Conexion;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Vista extends JFrame {

    JLabel lbl;
    JButton btn;

    Vista() {
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setBounds(150, 50, 800, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLayout(null);

        this.lbl = new JLabel("Press to connect");
        this.lbl.setBounds(150, 150, 150, 150);

        this.btn = new JButton("connect");
        this.btn.setBounds(300, 150, 150, 150);
        this.btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Conexion objConexion = new Conexion();
            }
        });

        this.add(btn);
        this.add(lbl);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new Vista();
    }
}
