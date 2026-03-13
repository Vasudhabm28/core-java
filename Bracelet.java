class Bracelet{

    String brand;
    String color;
    String material;
    int price;
    int weight;
    int size;
    int stones;
    String type;
    String design;
    int rating;
    int stock;
    int discount;
    String origin;
    int warranty;
    int popularity;
    int length;
    int width;
    int height;
    int shine;
    int durability;

    Bracelet(){
        System.out.println("Default constructor called");
    }

    Bracelet(String brand,String color,String material,int price,int weight,int size,int stones,String type,String design,int rating,int stock,int discount,String origin,int warranty,int popularity,int length,int width,int height,int shine,int durability){

        this.brand=brand;
        this.color=color;
        this.material=material;
        this.price=price;
        this.weight=weight;
        this.size=size;
        this.stones=stones;
        this.type=type;
        this.design=design;
        this.rating=rating;
        this.stock=stock;
        this.discount=discount;
        this.origin=origin;
        this.warranty=warranty;
        this.popularity=popularity;
        this.length=length;
        this.width=width;
        this.height=height;
        this.shine=shine;
        this.durability=durability;
    }
}