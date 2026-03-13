class Pocket {

    String color;
    String type;
    int size;

    Pocket(){
        System.out.println("Default constructor called");
    }

    Pocket(String color,String type,int size){
        this.color=color;
        this.type=type;
        this.size=size;
        System.out.println("Parameterized constructor called");
    }
}