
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
public class MatrixOne{
  public MatrixOne(){}
  
 

 //matrizes
//matrix recursiva
  public JButton[][] getMatrixR(int sw,int i, int j, int filas, int columnas,JButton btnMatButtonZero[][],String nPlayer) {
    
    if (sw == 0) {
      if (i < filas) {
        if (j < columnas) {
          int lab = (int) (Math.random() * 2) + 1;   
          
          if (lab != 1) {
            //camino del laberinto
            btnMatButtonZero[i][j] = new JButton(("L"), new ImageIcon("pasos.png"));
            btnMatButtonZero[i][j].setBackground(Color.white);
         
          }else{
            //Pared
            btnMatButtonZero[i][j] = new JButton("P",new ImageIcon("pared.gif"));
            btnMatButtonZero[i][j].setBackground(Color.white);
            
          }
          //personaje principal
          if( btnMatButtonZero[i][j] ==  btnMatButtonZero[btnMatButtonZero.length/2][btnMatButtonZero.length/2]){
            btnMatButtonZero[i][j]= new JButton(nPlayer,new ImageIcon("gohan.png"));
            btnMatButtonZero[i][j].setBackground(Color.white);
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
  
   //logica del set
  
  //numero de ayudantes
  public  JButton[][] nPlayers(String data, int number,JButton btnMatButton[][]){
    
    String nplayer [] = data.split("\n");
    
    switch (number) 
    {
      case 1:
        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
        btnMatButton[0][btnMatButton.length/2].setText(nplayer[0]);//NOMBRE ARRIBA
        btnMatButton[0][btnMatButton.length/2].setBackground(Color.white); 
        break;
      case 2:  
        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
        btnMatButton[0][btnMatButton.length/2].setText(nplayer[0]);//NOMBRE ARRIBA
        btnMatButton[0][btnMatButton.length/2].setBackground(Color.white); 
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setText(nplayer[1]);//N ABAJO
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setBackground(Color.white); 
        
        break;
      case 3:   
        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
        btnMatButton[0][btnMatButton.length/2].setText(nplayer[0]);//NOMBRE ARRIBA
        btnMatButton[0][btnMatButton.length/2].setBackground(Color.white); 
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setText(nplayer[1]);//N ABAJO
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setBackground(Color.white); 
        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
        btnMatButton[btnMatButton.length/2][0].setText(nplayer[2]);//NIZQUIERDA
        btnMatButton[btnMatButton.length/2][0].setBackground(Color.white); 
        break;
      case 4:  
        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
        btnMatButton[0][btnMatButton.length/2].setText(nplayer[0]);//NOMBRE ARRIBA
        btnMatButton[0][btnMatButton.length/2].setBackground(Color.white); 
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setText(nplayer[1]);//N ABAJO
        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setBackground(Color.white); 
        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
        btnMatButton[btnMatButton.length/2][0].setText(nplayer[2]);//NIZQUIERDA
        btnMatButton[btnMatButton.length/2][0].setBackground(Color.white); 
        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setText(nplayer[3]);//N DERECHA
        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setBackground(Color.white); 
        break;
        
        
    }
return btnMatButton;
}
}