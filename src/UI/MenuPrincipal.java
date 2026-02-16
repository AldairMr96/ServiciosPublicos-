package UI;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {

        setTitle("Sistema de Servicios Públicos");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(5, 1, 10, 10));

        JLabel titulo = new JLabel("Seleccione el servicio", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnAgua = new JButton("💧 Agua");
        JButton btnEnergia = new JButton("⚡ Energía");
        JButton btnGas = new JButton("🔥 Gas");
        JButton btnSalir = new JButton("❌ Salir");

        add(titulo);
        add(btnAgua);
        add(btnEnergia);
        add(btnGas);
        add(btnSalir);

        // Acciones
        btnAgua.addActionListener(e -> abrirVentana("Agua"));
        btnEnergia.addActionListener(e -> abrirVentana("Energia"));
        btnGas.addActionListener(e -> abrirVentana("Gas"));

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void abrirVentana(String tipo) {

        new VentanaServicio(tipo, this).setVisible(true);
        this.setVisible(false);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MenuPrincipal().setVisible(true);
        });
    }
}
