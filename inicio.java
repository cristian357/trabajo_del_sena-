import javax.swing.* ;
import java.awt.*;

public class inicio{
    public static void main(String[] args){
        JFrame ventana =new JFrame("mi aplicasion");
        ventana.setSize(1280,720);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null); 

      // Creamos un JLayeredPane (panel con capas)
      // Sirve para poner componentes uno encima de otro
      JLayeredPane capas = new JLayeredPane();

      // Definimos el tamaño del panel de capas
      // Debe cubrir toda la ventana
      capas.setBounds(0, 0, 1280, 720);

      // Creamos un JLabel que usaremos como fondo
      JLabel fondo = new JLabel();

      // Posición y tamaño del fondo (ocupa toda la ventana)
      fondo.setBounds(0, 0, 1280, 720);

      // Le ponemos un color de fondo (celeste)
      fondo.setBackground(new Color(0, 240, 255));

      // Hacemos que el JLabel sea opaco para que se vea el color
      fondo.setOpaque(true);

      // Creamos un JLabel con una imagen
      // ImageIcon carga la imagen desde la carpeta img
      ImageIcon imagen = new ImageIcon("img/cristian.jpg");
      Image imagen2=imagen.getImage();
      Image imagenes=imagen2.getScaledInstance(250,500,Image.SCALE_SMOOTH);

       JLabel yo = new JLabel(new ImageIcon(imagenes));
       // Posición y tamaño de la imagen dentro de la ventana
       yo.setBounds(100, 100, 250, 500);
       
       // un fondo para el texto
       JLabel fondo_text=new JLabel();
       //posición del fondo text
       fondo_text.setBounds(450,100,700,500);
       //color
       fondo_text.setBackground(Color.WHITE);
       //ver color
       fondo_text.setOpaque(true);
      
       //titulo
       JLabel titulo=new JLabel("trabajo para el sena");
       titulo.setBounds(480,130,400,40);
       titulo.setFont(new Font("Arial",Font.BOLD,28));
       titulo.setForeground(new Color(0,102,153));


       // Se crea un JLabel que contendrá todo el texto con formato HTML
       JLabel text = new JLabel(
  
       "<html>"

       + "<div style='font-family:Arial; font-size:14px; color:#444;'>"

 
       + "<h2>1. Nombre completo</h2>"
       + "<p>Mi nombre completo es Cristian David Carvajal Contreras.</p>"

 
       + "<h2>2. ¿De qué colegio soy egresado?</h2>"
       + "<p>Soy egresado del Instituto Tebaida.</p>"

 
       + "<h2>3. ¿Quién soy yo?</h2>"
       + "<p>Soy un aprendiz de ADSO, apasionado por la tecnología y con ganas de seguir aprendiendo.</p>"


       + "<h2>4. ¿Por qué estoy aquí?</h2>"
       + "<p>Estoy en el SENA, en el programa ADSO, con el objetivo de mejorar mis conocimientos y mi proyección laboral.</p>"


       + "<h2>5. ¿Cuál es mi proyección en los aspectos personal, académico y laboral?</h2>"
       + "<p><b>Personal:</b> crecer como persona y fortalecer valores como la responsabilidad y el respeto.</p>"
       + "<p><b>Académico:</b> aprender y adquirir conocimientos en el programa ADSO del SENA.</p>"
       + "<p><b>Laboral:</b> aplicar lo aprendido para obtener empleo y crecer profesionalmente.</p>"

 
       + "<h2>6. ¿Qué entiendo por proyecto de emprendimiento?</h2>"
       + "<p>Es el proceso de crear, desarrollar y gestionar un nuevo proyecto o negocio a partir de una idea.</p>"


       + "</div>"
       + "</html>"
);
       
 

       // Se crea el JScrollPane y se le pasa el JLabel como contenido
       JScrollPane scroll = new JScrollPane(text);

       // Configuración del scroll
       scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
       scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);


       scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
       scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

       // Posición y tamaño del JScrollPane
       scroll.setBounds(480, 190, 600, 400);

        ventana.setLayout(null);
        ventana.add(scroll);
      // Agregamos el fondo a la capa más baja (0)
      // Esto hace que quede atrás
      capas.add(fondo, Integer.valueOf(0));

      // Agregamos la imagen a una capa superior (1)
      // Esto hace que quede encima del fondo
      capas.add(fondo_text,Integer.valueOf(1));
      capas.add(yo, Integer.valueOf(1));

      //capa (2)
      capas.add(titulo, Integer.valueOf(2));
      capas.add(scroll,Integer.valueOf(2));

      // Finalmente agregamos el panel de capas a la ventana
      ventana.add(capas);
      

        ventana.setVisible(true);
    }
}