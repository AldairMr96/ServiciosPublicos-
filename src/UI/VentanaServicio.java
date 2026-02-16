package UI;

import Model.*;

import javax.swing.*;
import java.awt.*;

public class VentanaServicio extends JFrame {

    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextField txtConsumo;
    private JLabel lblResultado;

    private String tipo;
    private JFrame menu;

    public VentanaServicio(String tipo, JFrame menu) {

        this.tipo = tipo;
        this.menu = menu;

        setTitle("Servicio de " + tipo);
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Ahora usamos más filas porque hay más campos
        setLayout(new GridLayout(8, 2, 10, 10));

        // ===== TÍTULO =====
        JLabel titulo = new JLabel("Servicio: " + tipo, JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        // ===== DATOS DEL USUARIO =====
        JLabel lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField();

        JLabel lblCedula = new JLabel("Cédula:");
        txtCedula = new JTextField();

        JLabel lblConsumo = new JLabel("Consumo:");
        txtConsumo = new JTextField();

        // ===== BOTONES =====
        JButton btnCalcular = new JButton("✅ Calcular");
        JButton btnLimpiar = new JButton("🧹 Limpiar");
        JButton btnVolver = new JButton("⬅ Volver");

        lblResultado = new JLabel("Total: $0", JLabel.CENTER);
        lblResultado.setFont(new Font("Arial", Font.BOLD, 14));

        // ===== AGREGAR COMPONENTES =====

        // Título ocupa 2 columnas
        add(titulo);
        add(new JLabel("")); // espacio

        add(lblNombre);
        add(txtNombre);

        add(lblCedula);
        add(txtCedula);

        add(lblConsumo);
        add(txtConsumo);

        add(btnCalcular);
        add(btnLimpiar);

        add(lblResultado);
        add(btnVolver);

        // ===== EVENTOS =====
        btnCalcular.addActionListener(e -> calcular());
        btnLimpiar.addActionListener(e -> limpiar());
        btnVolver.addActionListener(e -> volver());
    }

    // =============================
    // MÉTODOS
    // =============================
    private void calcular() {

        try {

            String nombre = txtNombre.getText().trim();
            String cedula = txtCedula.getText().trim();
            String texto = txtConsumo.getText().trim();

            // Validaciones
            if (nombre.isEmpty() || cedula.isEmpty() || texto.isEmpty()) {
                throw new Exception("Campos vacíos");
            }

            if (!cedula.matches("\\d+")) {
                throw new Exception("Cédula inválida");
            }

            double consumo = Double.parseDouble(texto);

            if (consumo <= 0) {
                throw new Exception("Consumo inválido");
            }

            // Crear servicio según tipo
            Servicio servicio = null;

            switch (tipo) {

                case "Agua":
                    servicio = new Agua(consumo);
                    break;

                case "Energia":
                    servicio = new Energia(consumo);
                    break;

                case "Gas":
                    servicio = new Gas(consumo);
                    break;
            }

            if (servicio == null) {
                throw new Exception("Servicio no válido");
            }

            double total = servicio.calcularTotal();

            // Guardar Excel
            ExcelManager.guardarRegistro(
                    nombre,
                    cedula,
                    tipo,
                    consumo,
                    total
            );

            lblResultado.setText("Total: $" + total);

            JOptionPane.showMessageDialog(this,
                    "✅ Guardado correctamente");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "❌ El consumo debe ser numérico");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "❌ " + e.getMessage());
        }
    }

    private void limpiar() {

        txtNombre.setText("");
        txtCedula.setText("");
        txtConsumo.setText("");
        lblResultado.setText("Total: $0");
    }

    private void volver() {

        this.dispose();
        menu.setVisible(true);
    }
}