/*esta clase contiene los metodos e instacias del laberinto    
 * 
 *este es un proyecto del curso de programacion I de la UCR    programador: Antony Monge Lopez C14887*/ 


//variables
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
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

//Inicio de la clase
public class ControllerGame implements ActionListener{
  
  // instancias
  
  private GUIGame gGame;
  private Person p;
  private FilesTxt fileT;
  private LogicFilesTxt lFilesT;
  private MatrixOne mOne;
  private MatrixTwo mTwo;
  private Controller c;
  private MovementControl mM;
  private File fileAddres;
  //variables
  private String information;
  private String data[];
  private String address;
  private String addressFileG="Ganadores.txt";
  private String addressFileRegister="Registro.txt";
  private int temp;
  private String tem="";
  private String player= "";
  private String playerP="";
  private int check = 0;
  private int sw=0;
  private int size;
  private String move;
  private JButton bMatrix[][]= new JButton [0][0];//matriz;
  private JButton bMatrixB[][]= new JButton [0][0];//matriz;
  private JButton bMatrixM[][];//matriz;
  private boolean back;//variable de comprobacion final.
  public ControllerGame() {
    gGame = new GUIGame();
    fileT = new FilesTxt();
    lFilesT = new LogicFilesTxt();
    mOne =new MatrixOne();
    mTwo =new MatrixTwo();
    mM =new MovementControl();
    
    initilizerAction();
  }
  //inicializar botones de la gui
  public void initilizerAction(){
    
    gGame.getBHelp().addActionListener(this);
    gGame.getGMatriz().addActionListener(this);
    gGame.getGMatriz2().addActionListener(this);
    gGame.getBGenerator().addActionListener(this);
    gGame.getBExit().addActionListener(this);
    gGame.getBAvance().addActionListener(this);
  }
  
  public void actionPerformed(ActionEvent e){//condicional para los botones hagan acciones
    
    
    if(e.getSource()==gGame.getBAvance()){
      
      
      switch (check) 
      {
        case 1: 
          switch (size) 
        {
          case 5:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,5,playerP),5);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
          case 6:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,6,playerP),6);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break; 
          case 7:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,7,playerP),7);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
          case 8:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,8,playerP),8);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
          case 9:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,9,playerP),9);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
          case 10:   
            gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,10,playerP),10);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
            
          default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
        }
          break;
        case 2:
          switch (size) 
        {
          case 5:   
              gGame.getMatrixNP(player);//jugador principal
            
            
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mM.mMovents(bMatrixM,tem,7,playerP),7);
            
            
            //condicion para la ventana 
            if (mM.getBack(back)==true){
              gGame.setSize(600,235);
              //registro
              fileT.writeFile(""+address+"\\"+addressFileG,move);
              //ganadores
              move =mM.getMove(move)+"\n juego"+"#"+lFilesT.getPersonInformation(lFilesT.getInformation(information)); 
              fileT.writeFile(""+address+"\\"+addressFileRegister,move);
              
              
              gGame.showMessage("Registro exitoso");
              
            }
            break;
          case 6:   
            gGame.getMatrixNP(player);//jugador principal
            
            gGame.getPlayers(playerP);
            gGame.getCheck(check);
            gGame.getCheck(2);
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                            Integer.parseInt((gGame.getTfPlayers().getText())),
                                                            (mTwo.getMatrixBorder((
                                                                                   mOne.getMatrixR(0,0,0,8,8,bMatrix= new JButton [8][8],playerP))))),playerP),8);
            
            gGame.setSize(1200,300);
            gGame.repaint();
            gGame.setVisible(false);
            gGame.setVisible(true);
            break; 
          case 7:   
            gGame.getMatrixNP(player);//jugador principal
            
            gGame.getPlayers(playerP);
            gGame.getCheck(check);
            gGame.getCheck(2);
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                            Integer.parseInt((gGame.getTfPlayers().getText())),
                                                            (mTwo.getMatrixBorder((
                                                                                   mOne.getMatrixR(0,0,0,9,9,bMatrix= new JButton [9][9],playerP))))),playerP),9);
            
            gGame.setSize(1300,300);
            gGame.repaint();
            gGame.setVisible(false);
            gGame.setVisible(true);
            break;
          case 8:   
            gGame.getMatrixNP(player);//jugador principal
            gGame.getSize(size);
            gGame.getPlayers(playerP);
            gGame.getCheck(check);
            gGame.getCheck(2);
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                            Integer.parseInt((gGame.getTfPlayers().getText())),
                                                            (mTwo.getMatrixBorder((
                                                                                   mOne.getMatrixR(0,0,0,10,10,bMatrix= new JButton [10][10],playerP))))),playerP),10);
            
            gGame.setSize(1400,400);
            gGame.repaint();
            gGame.setVisible(false);
            gGame.setVisible(true);
            break;
          case 9:   
            gGame.getMatrixNP(player);//jugador principal
            gGame.getSize(size);
            gGame.getPlayers(playerP);
            gGame.getCheck(check);
            gGame.getCheck(2);
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                            Integer.parseInt((gGame.getTfPlayers().getText())),
                                                            (mTwo.getMatrixBorder((
                                                                                   mOne.getMatrixR(0,0,0,11,11,bMatrix= new JButton [11][11],playerP))))),playerP),11);
            
            gGame.setSize(1500,500);
            gGame.repaint();
            gGame.setVisible(false);
            gGame.setVisible(true);
            break;
          case 10:   
            gGame.getMatrixNP(player);//jugador principal
            gGame.getSize(size);
            gGame.getPlayers(playerP);
            gGame.getCheck(check);
            gGame.getCheck(2);
            //aqui mismo puedo modificar el tamaño del size y todo los parametros
            
            gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                            Integer.parseInt((gGame.getTfPlayers().getText())),
                                                            (mTwo.getMatrixBorder((
                                                                                   mOne.getMatrixR(0,0,0,12,12,bMatrix= new JButton [12][12],playerP))))),playerP),11);
            
            gGame.setSize(1600,600);
            gGame.repaint();
            gGame.setVisible(false);
            gGame.setVisible(true);
            break;
            
          default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
        }
          break;
        default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
      }
    }
    
    
    //boton de salir
    if(e.getSource()==gGame.getBExit()){
      System.exit(0);
      
    }
    
    //boton de matrix 1
    if(e.getSource()==gGame.getGMatriz()){
      check = 1;
      
//sugerir el tamaño (Opcional)
      gGame.showMessage("Generando matriz...");
      playerP =player;
      if(11>Integer.parseInt((gGame.getTfSize().getText())) && 5<=Integer.parseInt((gGame.getTfSize().getText()))) {
        size=Integer.parseInt((gGame.getTfSize().getText()));
        
      }else{
        gGame.showMessage("Tamaño "+Integer.parseInt((gGame.getTfSize().getText()))+" incorrecto");
      }
      
    }
    
    //boton de matrix 2
    if(e.getSource()==gGame.getGMatriz2()){
      check = 2;
      gGame.showMessage("Generando Matriz...");
      playerP =player;
      if(11>Integer.parseInt((gGame.getTfSize().getText())) && 5<=Integer.parseInt((gGame.getTfSize().getText()))) {
        size=Integer.parseInt((gGame.getTfSize().getText()));
        
      }else{
        gGame.showMessage("Tamaño "+Integer.parseInt((gGame.getTfSize().getText()))+" incorrecto");
      }
    }
    
    //boton de generar
    if(e.getSource()==gGame.getBGenerator()){
      gGame.getTaPeople().setText("");
      gGame.showMessage("Cargando...");
      if(temp<0 || temp>4){
        gGame.showMessage("Coloca correctamente los datos");
      }else{
        switch (check) 
        {
          case 1: 
            switch (size) 
          {
            case 5:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              bMatrixM =mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                          Integer.parseInt((gGame.getTfPlayers().getText())),
                                                          ((
                                                            mOne.getMatrixR(0,0,0,5,5,bMatrix= new JButton [5][5],playerP)))),playerP);
              gGame.pMatrix(bMatrixM,5);
              
              gGame.setSize(1100,300);
              
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              
              break;
            case 6:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              ((
                                                                mOne.getMatrixR(0,0,0,6,6,bMatrix= new JButton [6][6],playerP)))),playerP),6);
              
              gGame.setSize(1200,300);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break; 
            case 7:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              ((
                                                                mOne.getMatrixR(0,0,0,7,7,bMatrix= new JButton [7][7],playerP)))),playerP),7);
              
              gGame.setSize(1300,300);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 8:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              ((
                                                                mOne.getMatrixR(0,0,0,8,8,bMatrix= new JButton [8][8],playerP)))),playerP),8);
              
              gGame.setSize(1400,400);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 9:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              ((
                                                                mOne.getMatrixR(0,0,0,9,9,bMatrix= new JButton [9][9],playerP)))),playerP),9);
              
              gGame.setSize(1500,500);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 10:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              ((
                                                                mOne.getMatrixR(0,0,0,10,10,bMatrix= new JButton [10][10],playerP)))),playerP),10);
              
              gGame.setSize(1600,600);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
              
            default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
          }
            break;
          case 2:
            switch (size) 
          {
            case 5:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,7,7,bMatrix= new JButton [7][7],playerP))))),playerP),7);
              
              gGame.setSize(1100,300);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 6:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,8,8,bMatrix= new JButton [8][8],playerP))))),playerP),8);
              
              gGame.setSize(1200,300);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break; 
            case 7:   
              gGame.getMatrixNP(player);//jugador principal
              
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,9,9,bMatrix= new JButton [9][9],playerP))))),playerP),9);
              
              gGame.setSize(1300,300);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 8:   
              gGame.getMatrixNP(player);//jugador principal
              gGame.getSize(size);
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,10,10,bMatrix= new JButton [10][10],playerP))))),playerP),10);
              
              gGame.setSize(1400,400);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 9:   
              gGame.getMatrixNP(player);//jugador principal
              gGame.getSize(size);
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,11,11,bMatrix= new JButton [11][11],playerP))))),playerP),11);
              
              gGame.setSize(1500,500);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
            case 10:   
              gGame.getMatrixNP(player);//jugador principal
              gGame.getSize(size);
              gGame.getPlayers(playerP);
              gGame.getCheck(check);
              gGame.getCheck(2);
              //aqui mismo puedo modificar el tamaño del size y todo los parametros
              
              gGame.pMatrix(mTwo.getMatrixTramp(mOne.nPlayers(tem,
                                                              Integer.parseInt((gGame.getTfPlayers().getText())),
                                                              (mTwo.getMatrixBorder((
                                                                                     mOne.getMatrixR(0,0,0,12,12,bMatrix= new JButton [12][12],playerP))))),playerP),11);
              
              gGame.setSize(1600,600);
              gGame.repaint();
              gGame.setVisible(false);
              gGame.setVisible(true);
              break;
              
            default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
          }
            break;
          default:  gGame.showMessage("Por favor, seleccionar un laberinto y ayuda primero");;
        }
        
      }
      
      
    }
    //boton de ayuda
    if(e.getSource()==gGame.getBHelp()){
      player = lFilesT.getPlayer(lFilesT.getInformation(information));
      temp = 0;
      if(Integer.parseInt((gGame.getTfPlayers().getText()))<=4){
        //un switch para ver que matriz tiene seleccionada
        switch (check) 
        {
          case 1:   
            //ayuda de 4
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 4){
            for(int i=0; i<data.length;i++){
              if (temp <4){                  
                if(data[i].equals(getPlayers(playerP))){
                }else {  
                  tem += data[i]+"\n";
                  temp++;                    
                }                  
              } 
            }
            
            gGame.getTaPeople().setText(tem);
            gGame.showMessage("Listo para ayudar");
          }
            
            //ayuda de 3
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 3){
              for(int i=0; i<data.length;i++){
                if (temp <3){                  
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }                  
                } 
              }
              
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            
            //ayuda de 2
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 2){
              for(int i=0; i<data.length;i++){
                if (temp <2){                  
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }                  
                } 
              }
              
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            
            //ayuda de 1
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 1){
              for(int i=0; i<data.length;i++){
                if (temp <1){
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }
                } 
              }
              
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            gGame.showMessage("Ya puedes Iniciar");;
            break;
            
          case 2: 
            
            //ayuda de 4
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 4){
            for(int i=0; i<data.length;i++){
              if (temp <4){                  
                if(data[i].equals(getPlayers(playerP))){
                }else {  
                  tem += data[i]+"\n";
                  temp++;                    
                }                  
              } 
            }
            
            gGame.getTaPeople().setText(tem);
            gGame.showMessage("Listo para ayudar");
          }
            
            //ayuda de 3
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 3){
              for(int i=0; i<data.length;i++){
                if (temp <3){                  
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }                  
                } 
              }
              // mTwo.nPlayersFour(tem);
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            
            //ayuda de 2
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 2){
              for(int i=0; i<data.length;i++){
                if (temp <2){                  
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }                  
                } 
              }
              
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            
            //ayuda de 1
            if(Integer.parseInt((gGame.getTfPlayers().getText())) == 1){
              for(int i=0; i<data.length;i++){
                if (temp <1){
                  if(data[i].equals(getPlayers(playerP))){
                  }else {  
                    tem += data[i]+"\n";
                    temp++;                    
                  }
                } 
              }
              
              gGame.getTaPeople().setText(tem);
              gGame.showMessage("Listo para ayudar");
            }
            gGame.showMessage("Ya puedes Iniciar");;
            break;
            
          default:  gGame.showMessage("Por favor,  coloca los datos correctamente");;
        }
      }else{
        gGame.showMessage("Por favor, coloca los datos correctamente");;
      }
      
      
      
    }
    
    
    
  }//fin
  
  
  //obtener las informacion de los personajes
  public String getInformation(String information){
    this.information = information;
    return this.information;
  }
  public String [] getData(String[] data){
    this.data = data;
    return this.data;
  }
  //obtener datos del tamaño de la matrix y  get tf del tamaño y jugadores
  public int  getSize(int size){
    gGame.getTfSize().setText(""+size);
    gGame.getTfPlayers().setText("0");
    this.size=size;
    return this.size;
  }
  
  //nombre principal
  public String getPlayers(String player ) {
    this.player=player;
    gGame.getTaPlayer().setText(player);
    return this.player; 
  }
  
  
  public String getAddress(String address){
    this.address=address;
    return this.address;
  }
  
}