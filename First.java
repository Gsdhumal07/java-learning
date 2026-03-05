
class Car {
    String name;
    String model;
    int year;
    String color;

    public void displayInfo() {
        System.out.println("Madhumitha's Car Details: " +" She like " + name + " Car with having model " + model + " Manifactured in year " + year + " of color " + color);
    }
    
}

class Bike {
    String name;
    String model;
    int year;
    String color; 

    public void displayInfo() {
        System.out.println("Madhumitha's Bike Details: " +" She like " + name + " Bike with having model " + model + " Manifactured in year " + year + " of color " + color);
    }

    public void tyers(){
        System.out.println(" Bike have 2 tyers");
    }
}

class Bus {
    String name;
    String model;
    int year;
    String color; 

    public void displayInfo() {
        System.out.println("Madhumitha's Bus Details: " +" She like " + name + " Bus with having model " + model + " Manifactured in year " + year + " of color " + color);
    }
}   




class Train {
    String name;
    String model;
    int year;
    String color; 

    public void displayInfo() {
        System.out.println("Madhumitha's Train Details: " +" She like " + name + " Train with having model " + model + " Manifactured in year " + year + " of color " + color);
    }
}   



public class First {

    public static void main(String[] args) {

     System.out.println("This is First class");

     Bike my_bike = new Bike(); //-> object creation for bike class
     Car my_car = new Car();
     Bus my_bus = new Bus();
     Train my_train = new Train();

     my_car.name = "BMW";
     my_car.model = "X5";
     my_car.year = 2020;
     my_car.color = "Black";

     my_bus.name = "Volvo";
     my_bus.model = "B9R";
     my_bus.year = 2018;
     my_bus.color = "White";

     my_train.name = "Shatabdi Express";
     my_train.model = "Rajdhani";
     my_train.year = 2015;
     my_train.color = "Blue";

     my_car.displayInfo();


     
     my_bus.displayInfo();
     my_train.displayInfo();
     my_bike.tyers();

    }

}

