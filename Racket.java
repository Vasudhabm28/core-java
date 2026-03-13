class Racket{

    String brand;
    String sport;
    int weight;
    String material;
    int price;
    int length;
    int gripSize;
    int tension;
    String color;
    int rating;

    Racket(){
        System.out.println("Default constructor called");
    }

    Racket(String brand,String sport,int weight,String material,int price,int length,int gripSize,int tension,String color,int rating){
        this.brand=brand;
        this.sport=sport;
        this.weight=weight;
        this.material=material;
        this.price=price;
        this.length=length;
        this.gripSize=gripSize;
        this.tension=tension;
        this.color=color;
        this.rating=rating;
    }
}