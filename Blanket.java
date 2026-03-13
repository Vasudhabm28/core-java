class Blanket{

    String brand;
    String color;
    int size;
    String material;
    int price;
    int weight;

    Blanket(){
        System.out.println("Default constructor called");
    }

    Blanket(String brand,String color,int size,String material,int price,int weight){
        this.brand=brand;
        this.color=color;
        this.size=size;
        this.material=material;
        this.price=price;
        this.weight=weight;
    }
}