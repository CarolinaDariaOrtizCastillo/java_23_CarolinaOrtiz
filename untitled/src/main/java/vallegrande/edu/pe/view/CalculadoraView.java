package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class CalculadoraView extends JFrame {
    public JTextField txtNum1, txtNum2;
    public JButton btnSumar, btnRestar, btnMultiplicar, btnDividir;
    public JLabel lblResultado;

    public CalculadoraView() {
        setTitle("Calculadora Valle Grande");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null); // Centrar ventana en pantalla

        // 🎨 Colores de la paleta
        Color fondo = Color.decode("#FEF9E1");
        Color panelColor = Color.decode("#E5D0AC");
        Color btnColor = Color.decode("#A31D1D");
        Color btnHover = Color.decode("#6D2323");

        // Panel principal con márgenes grandes
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(fondo);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); // espacio alrededor

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // espacio entre componentes
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        // Título
        JLabel titulo = new JLabel("Calculadora Interactiva", JLabel.CENTER);
        titulo.setFont(new Font("Verdana", Font.BOLD, 22));
        titulo.setForeground(btnColor);
        mainPanel.add(titulo, gbc);

        // Campo número 1
        gbc.gridy++;
        txtNum1 = new JTextField();
        txtNum1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtNum1.setHorizontalAlignment(JTextField.CENTER);
        mainPanel.add(txtNum1, gbc);

        // Campo número 2
        gbc.gridy++;
        txtNum2 = new JTextField();
        txtNum2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        txtNum2.setHorizontalAlignment(JTextField.CENTER);
        mainPanel.add(txtNum2, gbc);

        // Panel botones
        gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 15, 15));
        panelBotones.setBackground(panelColor);

        btnSumar = crearBoton("Sumar", btnColor, btnHover);
        btnRestar = crearBoton("Restar", btnColor, btnHover);
        btnMultiplicar = crearBoton("Multiplicar", btnColor, btnHover);
        btnDividir = crearBoton("Dividir", btnColor, btnHover);

        panelBotones.add(btnSumar);
        panelBotones.add(btnRestar);
        panelBotones.add(btnMultiplicar);
        panelBotones.add(btnDividir);

        mainPanel.add(panelBotones, gbc);

        // Resultado
        gbc.gridy++;
        lblResultado = new JLabel("Resultado: ", JLabel.CENTER);
        lblResultado.setFont(new Font("Georgia", Font.BOLD, 20));
        lblResultado.setForeground(Color.BLACK);
        mainPanel.add(lblResultado, gbc);

        add(mainPanel);
    }

    // 🔹 Método para crear botones bonitos
    private JButton crearBoton(String texto, Color base, Color hover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Tahoma", Font.BOLD, 16));
        boton.setBackground(base);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(hover);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(base);
            }
        });

        return boton;
    }
}



