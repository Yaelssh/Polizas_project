package finalproject;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("Sistema de Gestión de Pólizas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        ClientesVista clientesVista = new ClientesVista();
        new ClienteControl(clientesVista);

        TrabajadoresVista trabajadoresVista = new TrabajadoresVista();
        new TrabajadorControl(trabajadoresVista);

        VehiculosVista vehiculosVista = new VehiculosVista();
        new VehiculoControl(vehiculosVista);

        CoberturaVista coberturaVista = new CoberturaVista();
        new CoberturaControl(coberturaVista);

        PolizasVista polizasVista = new PolizasVista();
        PolizaControl polizaControl = new PolizaControl(polizasVista);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("1. Clientes", clientesVista);
        tabs.addTab("2. Trabajadores / Agentes", trabajadoresVista);
        tabs.addTab("3. Vehículos", vehiculosVista);
        tabs.addTab("4. Coberturas", coberturaVista);
        tabs.addTab("5. Pólizas", polizasVista);

        tabs.addChangeListener(e -> {
            if (tabs.getSelectedComponent() == polizasVista) {
                polizaControl.cargarCatalogos();
            }
        });

        add(tabs, BorderLayout.CENTER);
    }
}