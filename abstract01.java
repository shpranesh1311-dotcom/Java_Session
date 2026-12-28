abstract class vehicle{
   abstract void start();
       
}

class Car extends vehicle{
    @Override
    void start(){
        System.out.println("Car starts");
    }
}

class Bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike starts");
    }
}

class Bus extends vehicle{
    @Override
    void start(){
        System.out.println("Bus starts");
    }
}
class abstract01{
    public static void main(String[] args){
        vehicle v1 = new Car();
        v1.start();
        v1 = new Bike();
        v1.start();
        
    }
}