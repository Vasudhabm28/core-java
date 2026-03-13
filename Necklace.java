class Necklace{

    String brand;
    String material;
    int price;
    String color;
    int weight;
    int length;
    int stones;
    String design;
    int rating;
    int stock;
    int discount;
    String origin;
    int warranty;
    int popularity;
    int width;
    int height;
    int shine;
    int durability;
    int style;
    int demand;

    Necklace(){
        System.out.println("Default constructor called");
    }

    Necklace(String brand,String material,int price,String color,int weight,int length,int stones,String design,int rating,int stock,int discount,String origin,int warranty,int popularity,int width,int height,int shine,int durability,int style,int demand){

        this.brand=brand;
        this.material=material;
        this.price=price;
        this.color=color;
        this.weight=weight;
        this.length=length;
        this.stones=stones;
        this.design=design;
        this.rating=rating;
        this.stock=stock;
        this.discount=discount;
        this.origin=origin;
        this.warranty=warranty;
        this.popularity=popularity;
        this.width=width;
        this.height=height;
        this.shine=shine;
        this.durability=durability;
        this.style=style;
        this.demand=demand;
    }
}