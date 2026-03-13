class CoffeeExecutor{

    public static void main(String[] args){

        System.out.println(" Default Constructor Objects");

        Coffee ref1=new Coffee();
        ref1.brand="Bru";
        ref1.price=100;
        System.out.println(ref1.brand+" "+ref1.price);

        Coffee ref2=new Coffee();
        ref2.brand="Nescafe";
        ref2.price=120;
        System.out.println(ref2.brand+" "+ref2.price);

        Coffee ref3=new Coffee();
        ref3.brand="Starbucks";
        ref3.price=300;
        System.out.println(ref3.brand+" "+ref3.price);

        Coffee ref4=new Coffee();
        ref4.brand="CCD";
        ref4.price=250;
        System.out.println(ref4.brand+" "+ref4.price);

        Coffee ref5=new Coffee();
        ref5.brand="Lavazza";
        ref5.price=280;
        System.out.println(ref5.brand+" "+ref5.price);

        Coffee ref6=new Coffee();
        ref6.brand="Costa";
        ref6.price=260;
        System.out.println(ref6.brand+" "+ref6.price);

        Coffee ref7=new Coffee();
        ref7.brand="Barista";
        ref7.price=240;
        System.out.println(ref7.brand+" "+ref7.price);

        Coffee ref8=new Coffee();
        ref8.brand="Rage";
        ref8.price=220;
        System.out.println(ref8.brand+" "+ref8.price);

        Coffee ref9=new Coffee();
        ref9.brand="Beanly";
        ref9.price=210;
        System.out.println(ref9.brand+" "+ref9.price);

        Coffee ref10=new Coffee();
        ref10.brand="Leo";
        ref10.price=190;
        System.out.println(ref10.brand+" "+ref10.price);

        Coffee ref11=new Coffee();
        ref11.brand="Continental";
        ref11.price=180;
        System.out.println(ref11.brand+" "+ref11.price);

        Coffee ref12=new Coffee();
        ref12.brand="BlueTokai";
        ref12.price=320;
        System.out.println(ref12.brand+" "+ref12.price);

        Coffee ref13=new Coffee();
        ref13.brand="SleepyOwl";
        ref13.price=310;
        System.out.println(ref13.brand+" "+ref13.price);

        Coffee ref14=new Coffee();
        ref14.brand="FilterCoffee";
        ref14.price=150;
        System.out.println(ref14.brand+" "+ref14.price);

        Coffee ref15=new Coffee();
        ref15.brand="HouseBlend";
        ref15.price=270;
        System.out.println(ref15.brand+" "+ref15.price);

        Coffee ref16=new Coffee();
        ref16.brand="GoldBlend";
        ref16.price=350;
        System.out.println(ref16.brand+" "+ref16.price);

        Coffee ref17=new Coffee();
        ref17.brand="Classic";
        ref17.price=200;
        System.out.println(ref17.brand+" "+ref17.price);

        Coffee ref18=new Coffee();
        ref18.brand="Premium";
        ref18.price=360;
        System.out.println(ref18.brand+" "+ref18.price);

        Coffee ref19=new Coffee();
        ref19.brand="Strong";
        ref19.price=230;
        System.out.println(ref19.brand+" "+ref19.price);

        Coffee ref20=new Coffee();
        ref20.brand="Arabica";
        ref20.price=340;
        System.out.println(ref20.brand+" "+ref20.price);

        Coffee ref21=new Coffee();
        ref21.brand="Robusta";
        ref21.price=330;
        System.out.println(ref21.brand+" "+ref21.price);

        Coffee ref22=new Coffee();
        ref22.brand="Black";
        ref22.price=170;
        System.out.println(ref22.brand+" "+ref22.price);

        Coffee ref23=new Coffee();
        ref23.brand="ColdBrew";
        ref23.price=290;
        System.out.println(ref23.brand+" "+ref23.price);

        Coffee ref24=new Coffee();
        ref24.brand="CafeCoffee";
        ref24.price=260;
        System.out.println(ref24.brand+" "+ref24.price);

        Coffee ref25=new Coffee();
        ref25.brand="MorningBlend";
        ref25.price=210;
        System.out.println(ref25.brand+" "+ref25.price);


        System.out.println(" Parameterized Constructor Objects ");

        Coffee p1=new Coffee("Bru",100); System.out.println(p1.brand+" "+p1.price);
        Coffee p2=new Coffee("Nescafe",120); System.out.println(p2.brand+" "+p2.price);
        Coffee p3=new Coffee("Starbucks",300); System.out.println(p3.brand+" "+p3.price);
        Coffee p4=new Coffee("CCD",250); System.out.println(p4.brand+" "+p4.price);
        Coffee p5=new Coffee("Lavazza",280); System.out.println(p5.brand+" "+p5.price);
        Coffee p6=new Coffee("Costa",260); System.out.println(p6.brand+" "+p6.price);
        Coffee p7=new Coffee("Barista",240); System.out.println(p7.brand+" "+p7.price);
        Coffee p8=new Coffee("Rage",220); System.out.println(p8.brand+" "+p8.price);
        Coffee p9=new Coffee("Beanly",210); System.out.println(p9.brand+" "+p9.price);
        Coffee p10=new Coffee("Leo",190); System.out.println(p10.brand+" "+p10.price);
        Coffee p11=new Coffee("Continental",180); System.out.println(p11.brand+" "+p11.price);
        Coffee p12=new Coffee("BlueTokai",320); System.out.println(p12.brand+" "+p12.price);
        Coffee p13=new Coffee("SleepyOwl",310); System.out.println(p13.brand+" "+p13.price);
        Coffee p14=new Coffee("FilterCoffee",150); System.out.println(p14.brand+" "+p14.price);
        Coffee p15=new Coffee("HouseBlend",270); System.out.println(p15.brand+" "+p15.price);
        Coffee p16=new Coffee("GoldBlend",350); System.out.println(p16.brand+" "+p16.price);
        Coffee p17=new Coffee("Classic",200); System.out.println(p17.brand+" "+p17.price);
        Coffee p18=new Coffee("Premium",360); System.out.println(p18.brand+" "+p18.price);
        Coffee p19=new Coffee("Strong",230); System.out.println(p19.brand+" "+p19.price);
        Coffee p20=new Coffee("Arabica",340); System.out.println(p20.brand+" "+p20.price);
        Coffee p21=new Coffee("Robusta",330); System.out.println(p21.brand+" "+p21.price);
        Coffee p22=new Coffee("Black",170); System.out.println(p22.brand+" "+p22.price);
        Coffee p23=new Coffee("ColdBrew",290); System.out.println(p23.brand+" "+p23.price);
        Coffee p24=new Coffee("CafeCoffee",260); System.out.println(p24.brand+" "+p24.price);
        Coffee p25=new Coffee("MorningBlend",210); System.out.println(p25.brand+" "+p25.price);

    }
}