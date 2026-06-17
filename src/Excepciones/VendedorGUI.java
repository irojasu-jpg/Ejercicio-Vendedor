package Excepciones;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Interfaz gráfica de usuario (Swing) que reutiliza la clase {@link Vendedor}
 * para registrar un vendedor y mostrar sus datos en pantalla, gestionando
 * mediante un cuadro de diálogo los errores de validación de la edad.
 *
 * Esta clase no duplica la lógica de negocio: se limita a invocar el
 * constructor, el método verificarEdad(int) y el método imprimir() (de forma
 * equivalente) de la clase Vendedor, capturando la IllegalArgumentException
 * que esta pueda lanzar.
 *
 * @version 1.0/2026
 */
public class VendedorGUI extends JFrame {

    private final JTextField campoNombre = new JTextField(15);
    private final JTextField campoApellidos = new JTextField(15);
    private final JTextField campoEdad = new JTextField(15);
    private final JTextArea areaResultado = new JTextArea(6, 25);

    public VendedorGUI() {
        super("Registro de Vendedor");
        construirInterfaz();
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(campoNombre);
        panelFormulario.add(new JLabel("Apellidos:"));
        panelFormulario.add(campoApellidos);
        panelFormulario.add(new JLabel("Edad:"));
        panelFormulario.add(campoEdad);

        JButton botonRegistrar = new JButton("Registrar vendedor");
        botonRegistrar.addActionListener(this::registrarVendedor);

        JPanel panelBoton = new JPanel();
        panelBoton.add(botonRegistrar);

        areaResultado.setEditable(false);
        areaResultado.setBorder(BorderFactory.createTitledBorder("Datos del vendedor"));
        JScrollPane scrollResultado = new JScrollPane(areaResultado);

        add(panelFormulario, BorderLayout.NORTH);
        add(panelBoton, BorderLayout.CENTER);
        add(scrollResultado, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Acción asociada al botón "Registrar vendedor". Crea un objeto Vendedor
     * con los datos introducidos, verifica la edad mediante
     * Vendedor.verificarEdad(int) dentro de un bloque try/catch y, si la
     * verificación es correcta, muestra los datos del vendedor reutilizando
     * el mismo formato que el método imprimir() de la clase Vendedor.
     */
    private void registrarVendedor(ActionEvent evento) {
        String nombre = campoNombre.getText().trim();
        String apellidos = campoApellidos.getText().trim();

        if (nombre.isEmpty() || apellidos.isEmpty() || campoEdad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe rellenar el nombre, los apellidos y la edad.",
                    "Datos incompletos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(campoEdad.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La edad debe ser un número entero.",
                    "Edad no válida",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Vendedor vendedor = new Vendedor(nombre, apellidos);
        try {
            vendedor.verificarEdad(edad);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error al verificar la edad",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Reutiliza el mismo formato de salida que Vendedor.imprimir()
        String resultado = "Nombre del vendedor = " + vendedor.nombre + "\n"
                + "Apellidos del vendedor = " + vendedor.apellidos + "\n"
                + "Edad del vendedor = " + vendedor.edad;
        areaResultado.setText(resultado);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VendedorGUI ventana = new VendedorGUI();
            ventana.setVisible(true);
        });
    }
}
