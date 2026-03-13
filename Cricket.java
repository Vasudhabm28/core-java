class Cricket{

    String player;
    int runs;
    int wickets;
    String team;
    int matches;
    int fours;
    int sixes;
    int balls;
    int strikeRate;
    int average;
    int catches;
    int stumpings;
    int overs;
    int maidens;
    int economy;
    int rank;
    int jersey;
    int age;
    String country;
    int debutYear;

    Cricket(){
        System.out.println("Default constructor called");
    }

    Cricket(String player,int runs,int wickets,String team,int matches,int fours,int sixes,int balls,int strikeRate,int average,int catches,int stumpings,int overs,int maidens,int economy,int rank,int jersey,int age,String country,int debutYear){

        this.player=player;
        this.runs=runs;
        this.wickets=wickets;
        this.team=team;
        this.matches=matches;
        this.fours=fours;
        this.sixes=sixes;
        this.balls=balls;
        this.strikeRate=strikeRate;
        this.average=average;
        this.catches=catches;
        this.stumpings=stumpings;
        this.overs=overs;
        this.maidens=maidens;
        this.economy=economy;
        this.rank=rank;
        this.jersey=jersey;
        this.age=age;
        this.country=country;
        this.debutYear=debutYear;
    }
}