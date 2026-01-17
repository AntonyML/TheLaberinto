import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.*;  
import javax.swing.*;  
import javax.swing.JCheckBox;  

public class GUI extends JFrame{
  //variables
    private int size;
  //etiquetas
  
  private JLabel lSize;
  private JLabel lN;
   private JLabel lIco;
  //campos de texto
  

  private JTextField tfName; // campos de texto
  private JTextField tfSize; // campos de texto
  //Area de Texto
  
  private JTextArea taPeople;
  
  //Botones
  
  private JButton bSave;
  private JButton bRead;
  private JButton bStart;
  private JButton bico;
//variable de icono
  private Icon icono;
private JPanel pIco;
  private JButton bHelp; //boton ayuda
  

  public GUI(){

   
//labels
    
    setLN("Nombres: "); //Llamar a los sets
    add(lN); //Agregas los componetes al Frame (Ventana)

    setLSize("Tamaño"); //Llamar a los sets
    add(lSize); //Agregas los componetes al Frame (Ventana)
    
  //enseña bloque de txt de cedula
    
    
    setTfName();
    add(tfName);
  
    setTfSize();
    add(tfSize);
    
    setPIco();
    add(pIco);
    //botones
 
    setBSave("Guardar");
    add(bSave);
    
    setBRead("Mostrar");
    add(bRead);
    
    setBStart("Comenzar");
    add(bStart);
    
    setTaPeople();
    add(taPeople);
   //boton para ayuda
    
   
   
    initializer();
    
  }
  
  
  public void initializer(){
    
    setTitle("Menu de inicio");//titulo de la ventana (Jframe)
    setLayout(null);//ORDENAR COMPONENTE(NULL PORQUE LO ESTAMOS ACOMODANDO MANUAL)
    setSize(400,250);//TAMAÑO DE VENTANA
    setVisible(true);//VISIBILIDAD DE VENTANA
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//CERRAR PROCESO SIN PROBLEMAS (OBLIGATORIO)
    setBackground(Color.red);
        
    
  }
 
   
  //panel
  private void setPIco(){
    
    pIco=new JPanel(new GridLayout(400,250));
    pIco.setBounds(600,10,400,250);  
    bico = new JButton();
    bico.setBounds(1,1,400,250);
    bico.setIcon(new ImageIcon("start.jpg"));
    pIco.add(bico);
    
    
    pIco.repaint();
    pIco.revalidate();
    repaint();
  }
     public JPanel getPIco(){
    return this.pIco;
  } 
  //label del nombre
  public void setLN(String text){
  
    lN = new JLabel();
    lN.setText(text); //Fijar texto
    lN.setBounds(1,1,80,20); //X , Y  Coordenas y tamaño del componente
  }

  public JLabel getlN(){
  
    return this.lN;
  }
  
   //label del tamaño
  public void setLSize(String text){
  
    lSize = new JLabel();
    lSize.setText(text); //Fijar texto
    lSize.setBounds(245,5,80,20); //X , Y  Coordenas y tamaño del componente
  }

  public JLabel getlSize(){
  
    return this.lSize;
  }

    //campo de texto del nombre del personaje
  public void setTfName(){
    
    tfName = new JTextField();
    
    tfName.setBounds(60,3,80,20); //Coordenas y tamaño del componente
  }
  
  public JTextField getTfName(){
    
    return this.tfName;
  }

   //campo de texto del tamaño
  public void setTfSize(){
    
    tfSize = new JTextField();
    
    tfSize.setBounds(220,25,100,20); //Coordenas y tamaño del componente
  }
  
  public JTextField getTfSize(){
    
    return this.tfSize;
  }
  
//boton de guardar
  
  public void setBSave(String text){
    bSave = new JButton();
    bSave.setText(text); //Fijar texto
    bSave.setBounds(5,25,50,20); //Coordenas y tamaño del componente
    bSave.setBorder(null);

  }
  
  public JButton getBSave(){
    return this.bSave;
  }
  //boton de mostrar
  public void setBRead(String text){
    
    bRead = new JButton();
    bRead.setText(text); //Fijar texto
    bRead.setBounds(60,25,80,20); //Coordenas y tamaño del componente
  }
  
  public JButton getBRead(){
    
    return this.bRead;
  }
  
    //boton de Comenzar
  public void setBStart(String text){
    
    bStart = new JButton();
   // bStart.setText(text); //Fijar texto
    bStart.setBorder(null);
    bStart.setIcon(new ImageIcon("start.jpg"));
    bStart.setBackground(Color.white);
   
    bStart.setBounds(170,70,200,50); //Coordenas y tamaño del componente
  }
  
  public JButton getBStart(){
    
    return this.bStart;
  }
  
  
  //Area de Texto donde se visibilizan los nombres//
  
  public void setTaPeople(){
    
    taPeople = new JTextArea();
    taPeople.setEditable(false);
    taPeople.setBounds(5,50,140,155); //Coordenas y tamaño del componente
  }
  
  public JTextArea getTaPeople(){
    
    return this.taPeople;
  }
  public void showMessage(String message){  
    JOptionPane.showMessageDialog(null, message);  
  }
//obtener datos
  
   public int  getSize(int size){
    this.size=size;
    return this.size;
  }
}
  
