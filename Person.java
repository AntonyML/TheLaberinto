public class Person{
  public Person(){}
  private String name;

  public Person(String name){
    this.name = name;
  }
  // Name
  public void setName(String name){
    this.name = name; 
  } 
  public String getName(){
    return this.name;
  } 
  
  
  public String toString(){
    return this.name ;
  }
  
}






