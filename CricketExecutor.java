class CricketExecutor {

    public static void main(String[] args) {

        System.out.println("Default Constructor Objects");

        Cricket ref1 = new Cricket();
        ref1.player="Virat"; ref1.runs=12000; ref1.wickets=4; ref1.team="India"; ref1.matches=260;
        System.out.println(ref1.player+" "+ref1.runs+" "+ref1.wickets+" "+ref1.team+" "+ref1.matches);

        Cricket ref2 = new Cricket();
        ref2.player="Rohit"; ref2.runs=10000; ref2.wickets=8; ref2.team="India"; ref2.matches=240;
        System.out.println(ref2.player+" "+ref2.runs+" "+ref2.wickets+" "+ref2.team+" "+ref2.matches);

        Cricket ref3 = new Cricket();
        ref3.player="Dhoni"; ref3.runs=10500; ref3.wickets=1; ref3.team="India"; ref3.matches=350;
        System.out.println(ref3.player+" "+ref3.runs+" "+ref3.wickets+" "+ref3.team+" "+ref3.matches);

        Cricket ref4 = new Cricket();
        ref4.player="Gill"; ref4.runs=3000; ref4.wickets=0; ref4.team="India"; ref4.matches=60;
        System.out.println(ref4.player+" "+ref4.runs+" "+ref4.wickets+" "+ref4.team+" "+ref4.matches);

        Cricket ref5 = new Cricket();
        ref5.player="KL Rahul"; ref5.runs=4000; ref5.wickets=0; ref5.team="India"; ref5.matches=90;
        System.out.println(ref5.player+" "+ref5.runs+" "+ref5.wickets+" "+ref5.team+" "+ref5.matches);

        System.out.println("Parameterized Constructor Objects");

        Cricket p1 = new Cricket("Virat",12000,4,"India",260,0,0,0,0,0,0,0,0,0,0,0,18,35,"India",2008);
        System.out.println(p1.player+" "+p1.runs+" "+p1.wickets+" "+p1.team+" "+p1.matches);

        Cricket p2 = new Cricket("Rohit",10000,8,"India",240,0,0,0,0,0,0,0,0,0,0,0,45,36,"India",2007);
        System.out.println(p2.player+" "+p2.runs+" "+p2.wickets+" "+p2.team+" "+p2.matches);

        Cricket p3 = new Cricket("Dhoni",10500,1,"India",350,0,0,0,0,0,0,0,0,0,0,0,7,42,"India",2004);
        System.out.println(p3.player+" "+p3.runs+" "+p3.wickets+" "+p3.team+" "+p3.matches);

        Cricket p4 = new Cricket("Gill",3000,0,"India",60,0,0,0,0,0,0,0,0,0,0,0,77,25,"India",2019);
        System.out.println(p4.player+" "+p4.runs+" "+p4.wickets+" "+p4.team+" "+p4.matches);

        Cricket p5 = new Cricket("KL Rahul",4000,0,"India",90,0,0,0,0,0,0,0,0,0,0,0,1,31,"India",2014);
        System.out.println(p5.player+" "+p5.runs+" "+p5.wickets+" "+p5.team+" "+p5.matches);

    }
}