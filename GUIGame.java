import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.*;  
import javax.swing.*;  
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
public class GUIGame extends JFrame{
  
  //variables globales
  private int size=5;
  private int check =0;
  private int sw=0;
  //Variables de matriz
  private JButton matrixZero[][]= new JButton [size][size];//matriz
  private JButton matrix[][]= new JButton [size+1][size+1];//matriz
  private JButton btnMatButtonZero[][] = getMatrixR(sw,0,0,size,size,matrixZero);//matriz recursiva
  private JButton btnMatButton[][] = getMatrixR(sw,0,0,size+1,size+1,matrix);//matriz recursiva
  private String address;
  
  //etiquetas
  private JLabel lS;//label tamaño
  private JLabel nG;
  private JLabel lNH;
  private JLabel lNameP; //variable label
  //campos de texto
  private JTextField tfPlayers;//Campo de texto de ayuda
  private JTextField tfName; // campos de texto
  private JTextField tfSize; // campos de texto
  
//Area de Texto
  private JTextArea taPeople;
  private JPanel pMatrix;//panel de matriz
   private JTextArea taPlayer;//campo de texto
  //Botones
  private JButton gMatriz;//boton matriz
  private JButton gMatriz2;//boton matriz
  private JButton bGenerator; //boton moverse 
  private JButton bExit; //boton moverse 
  private JButton bHelp; //boton ayuda
  private JButton bAvance; //boton avance
  
  //intancias
  private MatrixOne mOne;
  private MatrixTwo mTwo;
  
  public GUIGame(){
    
    //Componentes del Jframe
    
    //panel para mostrar matriz
    setPMatrix(btnMatButtonZero);
    add(pMatrix);
    //labels
    setLNameP("¡Se perdió "); //Llamar a los sets
    add(lNameP); 
    
    setLNH("Ayuda 0<5"); //Llamar a los sets
    add(lNH); //Agregas los componetes al Frame (Ventana)
    
    setLS("Tamaño (Opcional)"); //Llamar a los sets
    add(lS); //Agregas los componetes al Frame (Ventana)
    
    //AGregar los componentes a la ventana
    
    
    //enseña bloque de txt de cedula
    
    setTfPlayers();
    add(tfPlayers);
    
    setTfSize();
    add(tfSize);
    
    //botones
    setGMatriz("Con Borde");
    add(gMatriz);
    
    setGMatriz2("Sin Borde");
    add(gMatriz2);
    
    setBAvance("Avanzar");
    add(bAvance);
    //Areas de Texto
    setTaPlayer();
    add(taPlayer);
    
    
    setTaPeople();
    add(taPeople);
    //boton para ayuda
    
    setBHelp("Ayuda");
    add(bHelp);
    
    setBGenerator("Generar");
    add(bGenerator);
    
    setBExit("Salir");
    add(bExit);
    
    
    initializer();
    
  }
  
  
  public void initializer(){
    
    setTitle("Panel de Control");//titulo de la ventana (Jframe)
    setLayout(null);//ORDENAR COMPONENTE(NULL PORQUE LO ESTAMOS ACOMODANDO MANUAL)
    setSize(600,235);//TAMAÑO DE VENTANA
    setVisible(true);//VISIBILIDAD DE VENTANA
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//CERRAR PROCESO SIN PROBLEMAS (OBLIGATORIO)
   //pruebas
     

        
    
  }
  
//label del nombre
  public void setLNameP(String text){
    
    lNameP = new JLabel();
    lNameP.setText(text); //Fijar texto
    lNameP.setBounds(1,1,80,20); //X , Y  Coordenas y tamaño del componente
    
  }
  
  public JLabel getlNameP(){
    
    return this.lNameP;
  }
  
  //label del ayuda
  public void setLNH(String text){
    
    lNH = new JLabel();
    lNH.setText(text); //Fijar texto
    lNH.setBounds(215,1,80,20); //X , Y  Coordenas y tamaño del componente
  }
  
  public JLabel getlNH(){
    
    return this.lNH;
  }
  
  
  //label del tamaño
  public void setLS(String text){
    
    lS = new JLabel();
    lS.setText(text); //Fijar texto
    lS.setBounds(400,20,200,20); //X , Y  Coordenas y tamaño del componente
  }
  
  public JLabel getlS(){
    
    return this.lS;
  }
  
  
  //campo de texto de ayuda players
  public void setTfPlayers(){
    
    tfPlayers = new JTextField();
    
    tfPlayers.setBounds(200,25,100,20); //Coordenas y tamaño del componente
  }
  
  public JTextField getTfPlayers(){
    
    return this.tfPlayers;
  }
  
  
  //campo de texto de Tamaño(Opcional)
  public void setTfSize(){
    
    tfSize = new JTextField();
    
    tfSize.setBounds(410,38,50,20); //Coordenas y tamaño del componente
  }
  
  public JTextField getTfSize(){
    
    return this.tfSize;
  }
  
  
  
  //boton para generar la matriz
  
  public void setGMatriz(String number){
    
    gMatriz = new JButton(number);
    gMatriz.setBounds(350,60,100,100);
  }
  
  public JButton getGMatriz(){
    
    return gMatriz;
  }
  
  //boton para generar la matriz sin borde
  
  public void setGMatriz2(String number){
    
    gMatriz2 = new JButton(number);
    gMatriz2.setBounds(450,60,100,100);
  }
  
  public JButton getGMatriz2(){
    
    return gMatriz2;
  }
  //boton ayuda
  public void setBHelp(String text){
    bHelp = new JButton();
    bHelp.setText(text); //Fijar texto
    bHelp.setBounds(200,50,100,50); //Coordenas y tamaño del componente
    
  }
  
  public JButton getBHelp(){
    return this.bHelp;
  }
  
  //boton para generar
  public void setBGenerator(String text){
    bGenerator = new JButton();
    bGenerator.setText(text); //Fijar texto
    bGenerator.setBounds(200,110,100,50); //Coordenas y tamaño del componente
    
  }
  
  public JButton getBGenerator(){
    return this.bGenerator;
  }
  
   //boton para avanzar
  public void setBAvance(String text){
    bAvance = new JButton();
    bAvance.setText(text); //Fijar texto
    bAvance.setBounds(200,200,100,50); //Coordenas y tamaño del componente
    
  }
  
  public JButton getBAvance(){
    return this.bAvance;
  }
  
  //boton para salir
  public void setBExit(String text){
    bExit = new JButton();
    bExit.setText(text); //Fijar texto
    bExit.setBounds(450,165,100,30); //Coordenas y tamaño del componente
    
  }
  
  public JButton getBExit(){
    return this.bExit;
  }
  //Area de Texto donde se visibilizan los nombres//
  
  public void setTaPeople(){
    
    taPeople = new JTextArea();
    taPeople.setEditable(false);
    taPeople.setBounds(1,30,160,160); //Coordenas y tamaño del componente
  }
  
  public JTextArea getTaPeople(){
    
    return this.taPeople;
  }
  public void showMessage(String message){  
    JOptionPane.showMessageDialog(null, message);  
  }
  
  //Area de Texto donde se visibilizan el nombre del personaje que se perdio//
  
  public void setTaPlayer(){
    taPlayer = new JTextArea();
    taPlayer.setBounds(70,1,80,20); //Coordenas y tamaño del componente
    taPlayer.setEditable(false);
  }
  
  public JTextArea getTaPlayer(){
    
    return this.taPlayer;
  }
//obtener datos
  public int  getSize(int size){
    this.size=size;
    return this.size;
  }
  
  //Gui matrizes
  
  public void pMatrix(JButton [][] matButton,int side){
//actualizar panel
    switch (matButton.length) 
    {
      case 5: 
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,500,300); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
      case 6:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
         pMatrix.setBounds(600,10,600,350); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 7:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,700,400); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 8:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,800,450); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 9:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
         pMatrix.setBounds(600,10,900,500); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 10:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,1000,550); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 11:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,1050,600); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
        
      case 12:
        pMatrix.removeAll();
        setPMatrix(matButton);//hacer instacias de matrices
        pMatrix.setBounds(600,10,1050,700); 
        add(pMatrix); 
        pMatrix.revalidate();
        pMatrix.repaint();
        break;
  
    }
  
    
  }
  
  //obtener el check
  public int  getCheck(int check){
    this.check=check;
    return this.check;
  }
  
  //obtener el tamaño
  public int  getSize(int size,int check){
    this.size=size;
    return this.size;
  }
  
  
  //obtener la matriz
  
  //matrix recursiva
  public JButton[][] getMatrixR(int sw,int i, int j, int filas, int columnas,JButton btnMatButtonZero[][]) {
    
    if (sw == 0) {
      if (i < filas) {
        if (j < columnas) {
          int lab = (int) (Math.random() * 3) + 1;   
          
          if (lab != 1) {
            //camino del laberinto
            btnMatButtonZero[i][j] = new JButton("L");
          }else{
            //Pared
            btnMatButtonZero[i][j] = new JButton("P");
            btnMatButtonZero[i][j].setBackground(Color.blue);
          }
          //personaje principal
          if( btnMatButtonZero[i][j] ==  btnMatButtonZero[size/2][size/2]){
            btnMatButtonZero[i][j]= new JButton("***");
            btnMatButtonZero[i][j].setBackground(Color.red);
          }
          return getMatrixR(sw,i, j + 1, filas, columnas,btnMatButtonZero);
        }
        if (j == columnas) {
          return getMatrixR(sw,i + 1, 0, filas, columnas,btnMatButtonZero);
        }
      } else {
        System.out.println("matriz llenada satisfactoriamente");
        sw = 1;
      }
    }
    return btnMatButtonZero;
  }
  
  public void getMatrixNP(String address){
    for (int i=0; i<btnMatButton.length;i++){
      for(int j = 0; j<btnMatButton.length;j++){
        //personaje principal
        if( btnMatButton[i][j] ==  btnMatButton[size/2][size/2]){
          btnMatButton[i][j].setText(address);
          btnMatButton[i][j].setBackground(Color.red);
        }      
        repaint();
      }
      repaint();
    }
    repaint();
  }
  
  
  
  //nombre principal/ 
  
  public String getPlayers(String address ) {
    this.address=address;
    return this.address; 
  }
  
  
  //panel
  private void setPMatrix(JButton btnMatButton[][]){
    
    pMatrix=new JPanel(new GridLayout(btnMatButton.length,btnMatButton.length));
    pMatrix.setBounds(600,10,400,250);  
    
    for (int i=0; i<btnMatButton.length;i++){
      for(int j = 0; j<btnMatButton.length;j++){
        pMatrix.add(btnMatButton[i][j]);
      }
      
    }
    
    pMatrix.repaint();
    pMatrix.revalidate();
    repaint();
  }
  
  public JPanel getPMatrix(){
    return this.pMatrix;
  } 
  
}


