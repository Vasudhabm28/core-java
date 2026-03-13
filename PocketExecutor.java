class PocketExecutor{

    public static void main(String[] args){

        System.out.println("Default Constructor Objects");

        Pocket ref1=new Pocket();
        ref1.color="Black"; ref1.type="Jeans"; ref1.size=5;
        System.out.println(ref1.color+" "+ref1.type+" "+ref1.size);

        Pocket ref2=new Pocket();
        ref2.color="Blue"; ref2.type="Shirt"; ref2.size=4;
        System.out.println(ref2.color+" "+ref2.type+" "+ref2.size);

        Pocket ref3=new Pocket();
        ref3.color="Brown"; ref3.type="Jacket"; ref3.size=6;
        System.out.println(ref3.color+" "+ref3.type+" "+ref3.size);

        System.out.println("Parameterized Constructor Objects");

        Pocket p1=new Pocket("Black","Jeans",5);
        Pocket p2=new Pocket("Blue","Shirt",4);
        Pocket p3=new Pocket("Brown","Jacket",6);

        System.out.println(p1.color+" "+p1.type+" "+p1.size);
        System.out.println(p2.color+" "+p2.type+" "+p2.size);
        System.out.println(p3.color+" "+p3.type+" "+p3.size);
    }
}