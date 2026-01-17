public class LogicFilesTxt{
private String address;
  public LogicFilesTxt (){
  
  }
  public String [] getInformation(String data){
  return data.split("\n");
      
  }
  
  public String getPersonInformation(String data[], String address){
 String personInformation="";
 
 for(int i=0; i<data.length;i++){
  System.out.println("no entra");
  System.out.println(data[i]+"\n =data"+address+" =direccion");
   if(data[i].contains(address)){
   personInformation+=data[i]+"\n";
   
//i=data.length;
    System.out.println("entra pero f");
   }
 }
  return personInformation;
  
  }
  
  //obtener el numero de veces jugadas
    public int getPersonInformation(String data[]){
 int personInformation=0;
 
 for(int i=0; i<data.length;i++){

   if(data[i].contains("juego"+"#"+i)){
   
   personInformation++;
   System.out.println(personInformation);
   }
 }
  return personInformation;
  
  }
  
  //obtener el numero de jugadores
 public int getPersonInformationPerson(String data[]){
 int personInformation= 0;
 
 for(int i=0; i<data.length;i++){
  personInformation++; 
 }
  return personInformation;
  }
   
 //metodo para obtener el jugadoes aleatorios
 public String getPlayer(String data[]){
   
   int number = (int)(Math.random()*4+1);
   String personInformation= "";
   
   for(int i=0; i<data.length;i++){
     if(data[number].contains(data[i])){
       personInformation+=data[i];    
     }
   }
   return personInformation;
 }
 
  //metodo para obtener Numero aleatorio
 public int numberA(){
   int number = (int)(Math.random()*4+1);
   return number;
  }
 
  //obtener las direcciones de los personajes
   public String getAddress(String address){
    return address;
  }
  public String getData(String data){
    return data;
  }
  
   //nombre principal
  public String getPlayers(String address ) {
    this.address=address;
    return this.address; 
  }
 
}