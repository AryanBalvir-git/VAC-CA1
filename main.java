class Car{
private String brand;
private String model;
private double price;

// setter methods
public void setBrand(String b){
    this.brand =b;
}

 

 public void setModel(String m){
    this.model =m;

 }
   public void setPrice(double p){
    this.price =p;
   }

   //Getter Method
    public String getBrand() {
       return (this.brand);
    }
    public String getModel(){
        return(this.model);
    }

    public double getPrice(){
        return(this.price);
    }

    public void displayDetail(){
        System.out.println("CAR DETAIL");
        System.out.println("Band :"+brand);
        System.out.println("Model :"+model);
        System.out.println("Price :"+price);
    }
    }

   //main class
   public class main {
   
    public static void main(String[] args){
        Car c1 = new Car();
        c1.setBrand("Bmw");
        c1.setModel("M5 power");
        c1.setPrice(5000000);
       
        //Second object

        Car c2 = new Car();
        c2.setBrand("Tata");
        c2.setModel("Harrier");
        c2.setPrice(2500000);

       c1.displayDetail();
       c2.displayDetail();

      //Method second

      String x = c1.getBrand();
      String y = c1.getModel();
      double z = c1.getPrice();

      System.out.println("Brand"+x);
      System.out.println("Model"+y);
      System.out.println("Price"+z); 
    }
    
   }
   
   


 
 

        
    
