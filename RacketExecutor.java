class RacketExecutor {

    public static void main(String[] args) {

        System.out.println("Default Constructor Objects");

        Racket ref1 = new Racket();
        ref1.brand="Yonex"; ref1.sport="Badminton"; ref1.weight=85; ref1.material="Carbon"; ref1.price=4500;
        ref1.length=67; ref1.gripSize=4; ref1.tension=28; ref1.color="Black"; ref1.rating=5;
        System.out.println(ref1.brand+" "+ref1.sport+" "+ref1.weight+" "+ref1.material+" "+ref1.price);

        Racket ref2 = new Racket();
        ref2.brand="Wilson"; ref2.sport="Tennis"; ref2.weight=300; ref2.material="Graphite"; ref2.price=7000;
        ref2.length=68; ref2.gripSize=3; ref2.tension=27; ref2.color="Red"; ref2.rating=4;
        System.out.println(ref2.brand+" "+ref2.sport+" "+ref2.weight+" "+ref2.material+" "+ref2.price);

        Racket ref3 = new Racket();
        ref3.brand="LiNing"; ref3.sport="Badminton"; ref3.weight=88; ref3.material="Carbon"; ref3.price=5000;
        ref3.length=67; ref3.gripSize=4; ref3.tension=30; ref3.color="Blue"; ref3.rating=5;
        System.out.println(ref3.brand+" "+ref3.sport+" "+ref3.weight+" "+ref3.material+" "+ref3.price);

        Racket ref4 = new Racket();
        ref4.brand="Head"; ref4.sport="Tennis"; ref4.weight=305; ref4.material="Graphite"; ref4.price=6500;
        ref4.length=68; ref4.gripSize=3; ref4.tension=26; ref4.color="Black"; ref4.rating=4;
        System.out.println(ref4.brand+" "+ref4.sport+" "+ref4.weight+" "+ref4.material+" "+ref4.price);

        Racket ref5 = new Racket();
        ref5.brand="Babolat"; ref5.sport="Tennis"; ref5.weight=295; ref5.material="Graphite"; ref5.price=7200;
        ref5.length=68; ref5.gripSize=4; ref5.tension=27; ref5.color="Yellow"; ref5.rating=5;
        System.out.println(ref5.brand+" "+ref5.sport+" "+ref5.weight+" "+ref5.material+" "+ref5.price);

        System.out.println("Parameterized Constructor Objects");

        Racket p1 = new Racket("Yonex","Badminton",85,"Carbon",4500,67,4,28,"Black",5);
        System.out.println(p1.brand+" "+p1.sport+" "+p1.weight+" "+p1.material+" "+p1.price);

        Racket p2 = new Racket("Wilson","Tennis",300,"Graphite",7000,68,3,27,"Red",4);
        System.out.println(p2.brand+" "+p2.sport+" "+p2.weight+" "+p2.material+" "+p2.price);

        Racket p3 = new Racket("LiNing","Badminton",88,"Carbon",5000,67,4,30,"Blue",5);
        System.out.println(p3.brand+" "+p3.sport+" "+p3.weight+" "+p3.material+" "+p3.price);

        Racket p4 = new Racket("Head","Tennis",305,"Graphite",6500,68,3,26,"Black",4);
        System.out.println(p4.brand+" "+p4.sport+" "+p4.weight+" "+p4.material+" "+p4.price);

        Racket p5 = new Racket("Babolat","Tennis",295,"Graphite",7200,68,4,27,"Yellow",5);
        System.out.println(p5.brand+" "+p5.sport+" "+p5.weight+" "+p5.material+" "+p5.price);

    }
}