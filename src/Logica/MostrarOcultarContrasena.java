/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author Asus
 */

public class MostrarOcultarContrasena extends JFrame {
    private JPasswordField jPasswordField1;
    private JButton btnOjo;
    private char echoCharOriginal;

    public MostrarOcultarContrasena() {
        super("Demo: ojo para contraseña");
        initComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360,120);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        jPasswordField1 = new JPasswordField(20);
        // Guardamos el echo char que usa por defecto para restaurarlo después
        echoCharOriginal = jPasswordField1.getEchoChar();

        // Botón que actúa como "ojo"
        btnOjo = new JButton("\uD83D\uDC41"); // emoji ojo; puedes usar icono con setIcon(...)
        btnOjo.setFocusable(false);
        btnOjo.setToolTipText("Mostrar / Ocultar contraseña");

        // Alternativa: usar JToggleButton si quieres estado presionado/normal
        // JToggleButton btnOjo = new JToggleButton(new ImageIcon("ojo.png"));

        // Listener para alternar visibilidad
        btnOjo.addActionListener(new ActionListener() {
            private boolean mostrando = false;
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrando = !mostrando;
                if (mostrando) {
                    // mostrar: quitar el echo char (char 0)
                    jPasswordField1.setEchoChar((char) 0);
                    btnOjo.setText("\uD83D\uDC41\u200D\uD83D\uDD2A"); // opcional: cambiar símbolo
                } else {
                    // ocultar: restaurar el echo char original
                    jPasswordField1.setEchoChar(echoCharOriginal);
                    btnOjo.setText("\uD83D\uDC41");
                }
                // mantener caret al final
                jPasswordField1.setCaretPosition(jPasswordField1.getPassword().length);
            }
        });

        // Layout sencillo
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 12));
        p.add(new JLabel("Contraseña:"));
        p.add(jPasswordField1);
        p.add(btnOjo);
        getContentPane().add(p);
    }

    public static void main(String[] args) {
        // Opcional: usar el look and feel del sistema
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored){}
        SwingUtilities.invokeLater(() -> new MostrarOcultarContrasena().setVisible(true));
    }
}


