
class pizza{

    int count;
    String PizzaName;
    int size;
    String base;

    pizza(){
        System.out.println("This is pizza class or default constructor");
    }
    
    pizza(int size){

        this.size = size;
        System.out.println("This is parameterized constructor with size as parameter");
        System.out.println("The size of pizza is: " + size + " inch");
    }
    



    int addition(int a , int b, int c){

        return a + b + c;

    }


    void placed_orders(){

        System.out.println("Madhumita ordered "  + count + " " + PizzaName + " with a " + size + " inch size having " + base +" base");

    }

}


public class Order {

    public static void main(String[] args) {


        pizza my_pizza1 = new pizza(12);
        // pizza my_Pizza2 = new pizza(12);

        // my_Pizza2.count = 2;
        // my_Pizza2.PizzaName = "Margherita";
        // my_Pizza2.base = "Thin";

        // my_Pizza2.placed_orders();


    }


}
