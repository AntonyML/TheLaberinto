
//librerias
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.*;  
import javax.swing.*; 
public class MatrixTwo{
  public MatrixTwo(){}
  
  
  
  
  
  //matrizes
//matrix recursiva
  public JButton[][] getMatrixR(int sw,int i, int j, int filas, int columnas,JButton btnMatButtonZero[][],String nPlayer) {
    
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
          if( btnMatButtonZero[i][j] ==  btnMatButtonZero[btnMatButtonZero.length/2][btnMatButtonZero.length/2]){
            btnMatButtonZero[i][j]= new JButton(nPlayer);
            btnMatButtonZero[i][j].setBackground(Color.red);
          }
          return getMatrixR(sw,i, j + 1, filas, columnas,btnMatButtonZero,nPlayer);
        }
        if (j == columnas) {
          return getMatrixR(sw,i + 1, 0, filas, columnas,btnMatButtonZero,nPlayer);
        }
      } else {
        System.out.println("matriz llenada satisfactoriamente");
        sw = 1;
      }
    }
    return btnMatButtonZero;
  }
  
  
  //agregar bordes 
  public JButton[][] getMatrixBorder(JButton[][] btnMatButton){
    
    //Linea superior
    for(int i = 0; i < btnMatButton.length; i++) {
      btnMatButton[i][0].setBorder(null);
      btnMatButton[i][0].setBackground(Color.black);
      btnMatButton[i][btnMatButton.length-1].setText("B");
      btnMatButton[i][0].setIcon(new ImageIcon("borde.gif"));
      btnMatButton[i][0].setHorizontalTextPosition( SwingConstants.CENTER );
      btnMatButton[i][0].setVerticalTextPosition( SwingConstants.BOTTOM );
    }
    
    //Linea inferior
    for(int i = 0; i < btnMatButton.length; i++) {
      btnMatButton[i][btnMatButton.length-1].setBorder(null);
      btnMatButton[i][btnMatButton.length-1].setBackground(Color.black);
      btnMatButton[i][btnMatButton.length-1].setText("B");
      btnMatButton[i][btnMatButton.length-1].setIcon(new ImageIcon("borde.gif"));
      btnMatButton[i][btnMatButton.length-1].setHorizontalTextPosition( SwingConstants.CENTER );
      btnMatButton[i][btnMatButton.length-1].setVerticalTextPosition( SwingConstants.BOTTOM );
    }
    
    for(int i = 0; i < btnMatButton.length; i++) {
      //centro/arriba
      btnMatButton[btnMatButton.length-1][i].setBorder(null);
      btnMatButton[btnMatButton.length-1][i].setBackground(Color.black);
      btnMatButton[btnMatButton.length-1][i].setText("B");
      btnMatButton[btnMatButton.length-1][i].setIcon(new ImageIcon("borde.gif"));
      btnMatButton[btnMatButton.length-1][i].setHorizontalTextPosition( SwingConstants.CENTER );
      btnMatButton[btnMatButton.length-1][i].setVerticalTextPosition( SwingConstants.BOTTOM );
//centro/abajo
      btnMatButton[0][i].setBorder(null);
      btnMatButton[0][i].setBackground(Color.black);
      btnMatButton[0][i].setText("B");
      btnMatButton[0][i].setIcon(new ImageIcon("borde.gif"));
      btnMatButton[0][i].setHorizontalTextPosition( SwingConstants.CENTER );
      btnMatButton[0][i].setVerticalTextPosition( SwingConstants.BOTTOM );
    }
    return btnMatButton;
  }
  
  
  
  
  //trampas
  
  public JButton[][] getMatrixTramp(JButton[][] btnMatButton,String nPlayer){
    int tem = 0;
    for(int i = 1; i<btnMatButton.length; i++) {  
      for(int j = 1; j<btnMatButton[1].length;j++) { 
        if (tem<4){
          int numAle = (int) (Math.random() * (btnMatButton.length-2)+1) ;
          int numAle1 = (int) (Math.random() * (btnMatButton.length-2)+1) ;
          int numAle2 = (int) (Math.random() * (btnMatButton.length-2)+1) ;
          int numAle3 = (int) (Math.random() * (btnMatButton.length-2)+1) ;
          int numAle4 = (int) (Math.random() * (btnMatButton.length-2)+1) ;
          //if (matrix[i][j].getText().equals(variableAComparar))
          //trampa masacre
          if (btnMatButton[numAle][numAle].getText().equals("L") ){
            //if(numAle==){}
            btnMatButton[numAle1][numAle3].setText("M");
            btnMatButton[numAle2][numAle4].setText("TR");
            btnMatButton[numAle2][numAle3].setText("L");
            btnMatButton[numAle3][numAle4].setText("T");
            btnMatButton[numAle1][numAle3].setBackground(Color.black);
            btnMatButton[numAle2][numAle4].setBackground(Color.white);
            btnMatButton[numAle2][numAle3].setBackground(Color.white);
            btnMatButton[numAle3][numAle4].setBackground(Color.black);
            btnMatButton[numAle1][numAle3].setIcon(new ImageIcon("m.gif"));
            btnMatButton[numAle2][numAle4].setIcon(new ImageIcon("tr.gif"));
            btnMatButton[numAle2][numAle3].setIcon(new ImageIcon("l.gif"));
            btnMatButton[numAle3][numAle4].setIcon(new ImageIcon("t.gif"));
            tem++;
          }
        }
      } 
    }
    
    for(int i = 1; i<btnMatButton.length; i++) {  
      for( int j = 1; j<btnMatButton[1].length;j++) { 
        if( btnMatButton[i][j] ==  btnMatButton[btnMatButton.length/2][btnMatButton.length/2]){
          btnMatButton[i][j]= new JButton(nPlayer,new ImageIcon("gohan.png"));
          btnMatButton[i][j].setBackground(Color.white);
        }
      }
    }
    return btnMatButton;
  } 
}//final



