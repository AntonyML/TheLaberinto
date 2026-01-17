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
public class Controller implements ActionListener{
  
  // instancias
  private File fileAddres;
  private GUI g;
  private Person p;
  private FilesTxt fileT;
  private LogicFilesTxt lFilesT;
  private ControllerGame cGame;
  private GUIGame gGame;
  //Variables Globales
  private JButton[][] btnMatButton;
  private String addressFile;
  private String addressFileRegister;
  private String player = "";
  private int size;
  private String address = "";
  private String addressR = "";
  public Controller() {
    
    // inicializacion
    
    g = new GUI();
    fileT = new FilesTxt();
    lFilesT = new LogicFilesTxt();
 
    
    
    //pruebas
    
    fileAddres = new File();
    
  
    //variables
    address = "Personaje.txt";
    addressR=fileAddres.fileAddress();
    addressFile = ""+addressR+"\\"+address;
    //addressFileRegister =""+fileAddres.fileAddress()+"\\"+"Registro.txt";
    
    String getId;

    System.out.println(addressFile);
    
  }
  //inicializar botones de la gui
  public void initilizerAction(){
    g.getBSave().addActionListener(this);
    g.getBRead().addActionListener(this);
    g.getBStart().addActionListener(this);   
  }
  
 
  
  public void actionPerformed(ActionEvent e){//condicional para los botones hagan acciones
    
    String information =  fileT.readFile(addressFile);
    String data[] = lFilesT.getInformation(information);
    player = lFilesT.getPlayer(lFilesT.getInformation(information));
    
    
    //boton guardar
    if (e.getSource()== g.getBSave()){//guarda la informacion en el txt
      p= new Person (g.getTfName().getText());
      
      fileT.writeFile(addressFile,p.toString());
      g.showMessage("Registro exitoso");
      
      g.getTfName().setText("");
    }  
    
    //boton leer
    if(e.getSource()==g.getBRead()){
      g.getTaPeople().setText(fileT.readFile(addressFile));//Mostrar la informacion en el txt

    }
    
    //boton Comenzar
    if(e.getSource()==g.getBStart()){
      if (lFilesT.getPersonInformationPerson(lFilesT.getInformation(information))>4){
       
        if( Integer.parseInt((g.getTfSize().getText())) >= 5 && Integer.parseInt((g.getTfSize().getText())) <= 10 ){
         g.dispose();
         cGame= new ControllerGame();
        size = Integer.parseInt((g.getTfSize().getText()));
        cGame.getSize(size);
        cGame.getInformation(information);
        cGame.getData(data);
        cGame.getAddress(addressR);//mandar direccion
        cGame.getPlayers(player);//Mostrar la informacion en el txt
        }else{
        g.showMessage("No cumple con el tamaño");
        }   
      }else{
        g.showMessage("No cumple con el tamaño minimo de jugadores\n"+
                      "Debe ser mayor a 4 ");
      }
      
      
    }
  }
  
  //obtener datos del tamaño de la matriz0
  
  public int  getSize(int size){
    this.size=size;
    return this.size;
  }
  
 
}//final







