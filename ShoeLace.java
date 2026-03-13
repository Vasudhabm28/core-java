class ShoeLace{

    String brand;
    String color;
    int length;
    String material;
    int price;
    int width;
    int durability;
    int rating;
    int stock;
    int demand;

    ShoeLace(){
        System.out.println("Default constructor called");
    }

    ShoeLace(String brand,String color,int length,String material,int price,int width,int durability,int rating,int stock,int demand){

        this.brand=brand;
        this.color=color;
        this.length=length;
        this.material=material;
        this.price=price;
        this.width=width;
        this.durability=durability;
        this.rating=rating;
        this.stock=stock;
        this.demand=demand;
    }
}