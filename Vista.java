import javax.swing.*;

public class Vista {
    public static void main(String[] args) {

        // Creacion de nueva ventana
        JFrame frame = new JFrame("Calculadora");

        // Comando para que la ventana se cierre al darle click a la X
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Configurar tamaño de la ventana
        frame.setSize(400, 600);
        
        // Hacer visible la ventana
        frame.setVisible(true);

        // Centrar la ventana en la pantalla
        frame.setLocationRelativeTo(null);

        // Remover configuracion de layout por default
        frame.setLayout(null);

        // Crear un boton
        JButton botonNumero = new JButton("1");

        // Configurar tamaño y posicion del boton
        botonNumero.setBounds(10, 350, 50, 50);

        // Agregar boton a la ventana
        frame.add(botonNumero);

        

        
    }
}