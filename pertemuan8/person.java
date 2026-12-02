package pertemuan8;
class Person {
    String name = "Andi";
    int age = 25;
    String address = "Jakarta";

    public void showPerson() {
        System.out.println("Name    : " + name);
        System.out.println("Age     : " + age);
        System.out.println("Address : " + address);
    }
}
class Athlete extends Person {
    String sport = "Football";
    int trainingHours = 6;

    public void train() {
        System.out.println(name + " is training " + sport + " for " + trainingHours + " hours a day");
    }
}
class FootballPlayer extends Athlete {
    String club = "Garuda FC";
    int jerseyNumber = 9;
    String position = "Striker";

    public void playMatch() {
        System.out.println(name + " (#" + jerseyNumber + ") plays as " + position + " for " + club);
    }
}
class Main {
    public static void main(String[] args) {
        FootballPlayer f1 = new FootballPlayer();

        System.out.println("=== FOOTBALL PLAYER ===");
        f1.showPerson();     
        f1.train();          
        f1.playMatch();      
    }
}