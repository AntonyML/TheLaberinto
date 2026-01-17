//librerias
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
public class MovementControl{
//instancias
  //variables globales
  private boolean back;
  private String move= "";
  public MovementControl(){}
  
  public String getMove(String move){
    return this.move;
  }
  
  public boolean getBack(boolean back){
    return this.back;
  }
  
  
  //movimientos en la matriz
  public JButton[][]  mMovents (JButton[][] btnMatButton,String data,int size,String playerP){
    back = false;
    int nAleatorio = 1;//(int)(Math.random()*4+1);
    
    //variable de movimiento 
    
    
    //variable de nombres de personajes secundarios [] es un vector.
    String nplayer [] = data.split("\n");
    //temporal que llevara los numeros de movimientos realizados
    int  temp=0; 
    
    for(int i = 0; i<btnMatButton.length; i++) {  
      for(int j = 0; j<btnMatButton.length;j++) { 
        for(int d=0; d<data.length();d++){
          
          System.out.println(d+" d ");
          int temDate=d;
          int player = temDate;
          // if (btnMatButton[i][j].getText().equalsIgnoreCase(nd[0]) ){
          switch (nAleatorio) //temporal de los mivimientos aleatorios
          {
            case 1: //case nA
              
              switch (temp) //temporal de los movimientos
            {
              case 0://case temp
                switch (temDate) //temporal de los nombres
              {
                case 0://case tempDate
                
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 0  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
                case 1://case tempDate
                  
                  
                    //jugador por hacer 1 movimiento con 0 movimientos y jugador 1  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 2://case tempDate
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 2  
                  //movimientos hacia abajo
                  
                  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 3://case tempDate
                 //jugador por hacer 1 movimiento con 0 movimientos y jugador 3  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
              }
                break;
              case 1://case temp
                 switch (temDate) //temporal de los nombres
              {
                case 0://case tempDate
                
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 0  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
                case 1://case tempDate
                  
                  
                    //jugador por hacer 1 movimiento con 0 movimientos y jugador 1  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 2://case tempDate
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 2  
                  //movimientos hacia abajo
                  
                  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 3://case tempDate
                 //jugador por hacer 1 movimiento con 0 movimientos y jugador 3  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
              }
                break;//case temp
              case 2:
                 switch (temDate) //temporal de los nombres
              {
                case 0://case tempDate
                
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 0  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
                case 1://case tempDate
                  
                  
                    //jugador por hacer 1 movimiento con 0 movimientos y jugador 1  
                  //movimientos hacia abajo
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 2://case tempDate
                  //jugador por hacer 1 movimiento con 0 movimientos y jugador 2  
                  //movimientos hacia abajo
                  
                  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  break;
                case 3://case tempDate
                 //jugador por hacer 1 movimiento con 0 movimientos y jugador 3  
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " Abajo "+" Masacre "+"\n";
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Teletrasportacion "+"\n";
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Trampa "+"\n";
                    }
                  }
                  
                  if(size >i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if(btnMatButton[i+1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " abajo "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > i && temp == 0){//solo condicion para sumar i y ver si temp es 0.
                    if (btnMatButton[i+1][j].getText().equals("L")){
                      btnMatButton[i+1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i+1][j].setText(nplayer[0]);
                      btnMatButton[i+1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " abajo "+" moverse "+"\n";
                    }
                  }
                  
                  
                  //fin movimientos hacia abajo
                  
                  
                  //movimientos para ir a la derecha
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      back = true;
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " derecha "+" Gano"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Masacre"+"\n";
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      temp++;
                      
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Teletrasportacion"+"\n";
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][1+j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if(btnMatButton[i][j+1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "derecha "+" Trampa"+"\n";
                      temp++;
                    }
                  }
                  
                  if(size > j && temp == 0){//solo condicion para sumar j y ver si temp es 0.
                    if (btnMatButton[i][j+1].getText().equals("L")){
                      btnMatButton[i][j+1].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i][j+1].setText(nplayer[0]);
                      btnMatButton[i][j+1].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "derecha "+" moverse"+"\n";
                    }
                  }
                  
                  //fin movimientos hacia la derecha
                  
                  
                  //Movimientos para ir hacia arriba
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Gano"+"\n";
                    }
                  }
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move += "Nombre: "+ nplayer[player] + " arriba "+" Masacre"+"\n";
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      
                      temp++;
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Teletrasportacion"+"\n";
                    }
                  }
                  
                  
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " arriba "+" Suerte"+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if(btnMatButton[i-1][j].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                      move +=  "Nombre: "+ nplayer[player] + "arriba "+" Trampa"+"\n";
                    }
                  }
                  
                  if( size < i && temp == 0){//solo condicion para restar i y ver si temp es 0.
                    if (btnMatButton[i-1][j].getText().equals("L")){
                      btnMatButton[i-1][j].setText(nplayer[0]);
                      btnMatButton[i-1][j].setIcon(new ImageIcon("piccolo.png"));
                      btnMatButton[i-1][j].setBackground(Color.white); 
                      temp++;
                      move += "Nombre: "+ nplayer[player] + "arriba "+" moverse"+"\n";
                    }
                  }
                  //fin movimientos hacia arriba
                  
                  
                  //movimientos para ir hacia la izquierda
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals(playerP)){
                      JOptionPane.showMessageDialog(null, "Fin del Juego\n"+
                                                    "!!!Felicitaciones por Ganar!!!");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Gano"+"\n";
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("M")){
                      JOptionPane.showMessageDialog(null, "Game Over Masacre");
                      temp++;
                      back = true;
                      move +=  "Nombre: "+ nplayer[player] + "izquierda "+" Masacre"+"\n";
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("TR")){
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[(btnMatButton.length/2)+3][(btnMatButton.length/2)+3].setIcon(new ImageIcon("abuelo.png"));
                      }
                      JOptionPane.showMessageDialog(null, "Teletrasportacion");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Teletrasportacion"+"\n";
                      
                      temp++;
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][1-j].getText().equals("LU")){
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Suerte "+"\n";
                      JOptionPane.showMessageDialog(null, "Suerte");
                      
                    }
                  }
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if(btnMatButton[i][j-1].getText().equals("T")){
                      JOptionPane.showMessageDialog(null, "Trampa");
                      move +=  "Nombre: "+ nplayer[player] + " izquierda "+" Trampa "+"\n";
                      temp++;
                      if(nplayer[player].equals(nplayer[0])){
                        btnMatButton[0][btnMatButton.length/2].setIcon(new ImageIcon("piccolo.png"));
                      }
                      if(nplayer[player].equals(nplayer[1])){
                        btnMatButton[btnMatButton.length/2][0].setIcon(new ImageIcon("chichi.png"));
                      }
                      if(nplayer[player].equals(nplayer[2])){
                        btnMatButton[btnMatButton.length/2][btnMatButton.length-1].setIcon(new ImageIcon("goku.png"));
                      }
                      if(nplayer[player].equals(nplayer[3])){
                        btnMatButton[btnMatButton.length-1][btnMatButton.length/2].setIcon(new ImageIcon("abuelo.png"));
                      }
                    }
                  }
                  
                  if( size < j && temp == 0){//solo condicion para restar j y ver si temp es 0.
                    if (btnMatButton[i][j-1].getText().equals("L")){
                      btnMatButton[i][j-1].setText(nplayer[0]);
                      btnMatButton[i][j-1].setBackground(Color.white); 
                      btnMatButton[i][j-1].setIcon(new ImageIcon("piccolo.png"));
                      temp++;
                      move += "Nombre: "+ nplayer[player] + " izquierda "+" moverse "+"\n";
                    }
                  }
                  
                  //fin movimientos izquierda
                  System.out.println("Suena cancion de la champions");
                  
                  
                  break;
              }
                break;//case temp
              case 3:
                
                break;
                
            }
              break;
            case 2: //case nA
              switch (temp) 
            {
              case 1://case temp
                switch (temDate) 
              {
                case 0:
                  
                  
                  break;
                case 1:
                  break;
                case 2:
                  break;
                case 3:
                  break;
              }
                break;
              case 2:
                
                break;
              case 3:
                
                break;
              case 4:
                
                break;
                
            }
              break;
            case 3: //case nA
              switch (temp) 
            {
              case 1:
                switch (temDate) 
              {
                case 0:
                  break;
                case 1:
                  break;
                case 2:
                  break;
                case 3:
                  break;
              }
                break;
              case 2:
                
                break;
              case 3:
                
                break;
              case 4:
                
                break;
                
            }
              break;
            case 4: //case nA
              switch (temp) 
            {
              case 1:
                switch (temDate) 
              {
                case 0:
                  break;
                case 1:
                  break;
                case 2:
                  break;
                case 3:
                  break;
              }
                break;
              case 2:
                
                break;
              case 3:
                
                break;
              case 4:
                
                break;
                
            }
              break;
          }
          //  }  //final de la comparacion      
          
        }//funal de la condicion de L 
      }//fin del boton
    }
    temp=0;//RESEAR CONTADOR
    return btnMatButton;
  }//final de metodo
}//fianl de clase