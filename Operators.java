public class Operators {
    static void main(){
//        int solvethisweek=25;
//        int solvelastweek=15;
//
//        int total=solvethisweek+solvelastweek;
//        int difference=solvethisweek-solvelastweek;
//        int projected=solvethisweek*4;
//        int average=solvethisweek/7;
//        int remainder=solvethisweek%7;
//
//        System.out.println(total);
//        System.out.println(difference);
//        System.out.println(projected);
//        System.out.println(average);
//        System.out.println(remainder);

//        int currentstreak=45;
//        int targetstreak=50;
//
//        System.out.println(currentstreak==targetstreak);
//        System.out.println(currentstreak!=targetstreak);
//        System.out.println(currentstreak>targetstreak);
//        System.out.println(currentstreak<targetstreak);
//        System.out.println(currentstreak>=targetstreak);
//        System.out.println(currentstreak<=targetstreak);

//        boolean completeDSA=true;
//        boolean completedCore=false;
//
//        System.out.println(completeDSA&&completedCore);
//        System.out.println(completeDSA||completedCore);
//        System.out.println(!completedCore);

//          int ratingpoints=100;
//
//          ratingpoints+=20; // ratingpoints=ratingpoints+20
//          System.out.println(ratingpoints); // 100+20
//
//          ratingpoints-=10; //ratingpoints=ratingpoints-10
//        System.out.println(ratingpoints); // 120-10
//
//          ratingpoints*=2; // ratingpoints=ratingpoints*2
//        System.out.println(ratingpoints);  // 110*2
//
//          ratingpoints/=4;// ratingpoints=ratingpoints/4
//        System.out.println(ratingpoints); // 220/4
//
//          ratingpoints%=30; // ratingpoints=ratingpoints%30System.out.println(ratingpoints);
//        System.out.println(ratingpoints); //55%30
//
//

        int activeUsers=100;

        int prefix= ++activeUsers;
        // pahle activeuser increament hua fir ban gya -->100
        // fir prefix me copy hua and prefix ki value -->101
        int postfix=activeUsers++;
        // activesuer user 100
        // pahle use karte hai ,postfix me copy hoke, postfix-->101
        // uskebaad increament kar diya ,activeuser 102

        System.out.println(prefix);
        // 101
        System.out.println(prefix);
        // 101
        System.out.println(activeUsers);
        // 102
       }

}
