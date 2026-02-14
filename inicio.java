import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class inicio {

    public static void main(String[] args) {
 // ================================
        // 1️⃣ CREACIÓN DE LA VENTANA
        // ================================
        JFrame ventana = new JFrame("Presentación Personal - SENA");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Maximiza la ventana
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);

        ventana.setLayout(null);

        // ================================
        // 2️⃣ OBTENER TAMAÑO REAL DE LA PANTALLA
        // ================================
        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();

        int ancho = pantalla.width;
        int alto = pantalla.height;

        // ================================
        // 3️⃣ FONDO GENERAL
        // ================================
        JPanel fondo = new JPanel();
        fondo.setBounds(0, 0, ancho, alto); // Ahora sí ocupa toda la pantalla
        fondo.setBackground(new Color(220, 240, 255));
        fondo.setLayout(null);
        ventana.add(fondo);


        // ================================
        // 4️⃣ IMAGEN
        // ================================
        ImageIcon imagen = new ImageIcon("img/cristian.jpg");
        Image imagenEscalada = imagen.getImage()
                .getScaledInstance(250, 350, Image.SCALE_SMOOTH);

        JLabel foto = new JLabel(new ImageIcon(imagenEscalada));
        foto.setBounds(80, 150, 250, 350);
        foto.setBorder(new LineBorder(Color.WHITE, 4));
        fondo.add(foto);

        // ================================
        // 4️⃣ PANEL BLANCO PARA TEXTO
        // ================================
         JPanel panelTexto = new JPanel();
        panelTexto.setBounds(ancho/3, 150, 700, 450); // Se adapta mejor
        panelTexto.setBackground(Color.WHITE);
        panelTexto.setLayout(new BorderLayout());
        fondo.add(panelTexto);

        panelTexto.setBorder(new CompoundBorder(
                new LineBorder(new Color(180, 180, 180), 2),
                new EmptyBorder(15, 15, 15, 15)
        ));

        // Borde con sombra simulada
        panelTexto.setBorder(new CompoundBorder(
                new LineBorder(new Color(180, 180, 180), 2),
                new EmptyBorder(15, 15, 15, 15)
        ));

        fondo.add(panelTexto);

        // ================================
        // 5️⃣ TÍTULO
        // ================================
        JLabel titulo = new JLabel("TRABAJO PARA EL SENA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(new Color(0, 102, 153));
        titulo.setBorder(new EmptyBorder(10, 10, 10, 10));
        panelTexto.add(titulo, BorderLayout.NORTH);

        // ================================
        // 6️⃣ TEXTO CON HTML
        // ================================
        JLabel texto = new JLabel(
                "<html>" +
                        "<div style='font-family:Arial; font-size:14px; color:#333;'>" +

                        "<h3>1. Nombre completo</h3>" +
                        "<p>Mi nombre completo es Cristian David Carvajal Contreras.</p>" +

                        "<h3>2. Colegio</h3>" +
                        "<p>Soy egresado del Instituto Tebaida.</p>" +

                        "<h3>3. ¿Quién soy?</h3>" +
                        "<p>Soy aprendiz ADSO, apasionado por la tecnología.</p>" +

                        "<h3>4. ¿Por qué estoy aquí?</h3>" +
                        "<p>Estoy en el SENA para mejorar mis conocimientos y crecer profesionalmente.</p>" +

                        "<h3>5. Proyección</h3>" +
                        "<p><b>Personal:</b> Crecer con valores.</p>" +
                        "<p><b>Académico:</b> Fortalecer conocimientos.</p>" +
                        "<p><b>Laboral:</b> Conseguir empleo en desarrollo de software.</p>" +

                        "<h3>6. Emprendimiento</h3>" +
                        "<p>Es crear y desarrollar un proyecto o negocio a partir de una idea.</p>" +

                        "</div>" +
                        "</html>"
        );

        // ================================
        // 7️⃣ SCROLL
        // ================================
        JScrollPane scroll = new JScrollPane(texto);
        scroll.setBorder(null); // Quita borde feo del scroll
        scroll.getVerticalScrollBar().setUnitIncrement(16); // Hace que el scroll sea más suave

        panelTexto.add(scroll, BorderLayout.CENTER);

        // ================================
        // 8️⃣ MOSTRAR VENTANA
        // ================================
        ventana.setVisible(true);
    }
}
