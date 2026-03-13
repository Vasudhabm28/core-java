class Bucket {

    String color;
    int capacity;
    String material;
    double price;
    String brand;

    Bucket(){
        System.out.println("Default constructor called");
    }

    Bucket(String color,int capacity,String material,double price,String brand){
        this.color = color;
        this.capacity = capacity;
        this.material = material;
        this.price = price;
        this.brand = brand;
        System.out.println("Parameterized constructor called");
    }
}