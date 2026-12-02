package pertemuan8;
class Fruits {
    String color = "Merah";
    int price = 10000;

    void info() {
        System.out.println("Ini adalah buah");
    }
}

class Apple extends Fruits {
    String taste = "Manis";
}

class Banana extends Fruits {
    String taste = "Manis legit";
}

class Orange extends Fruits {
    String taste = "Asam manis";
}
class mainFruits {
    public static void main(String[] args) {
        Apple f1 = new Apple();
        System.out.println("Buah : Apple");
        f1.info();
        System.out.println("Warna : " + f1.color);
        System.out.println("Harga : " + f1.price);
        System.out.println("Rasa : " + f1.taste);

        System.out.println();

        Banana f2 = new Banana();
        f2.color = "Kuning";
        f2.price = 15000;
        System.out.println("Buah : Banana");
        f2.info();
        System.out.println("Warna : " + f2.color);
        System.out.println("Harga : " + f2.price);
        System.out.println("Rasa : " + f2.taste);

        System.out.println();

        Orange f3 = new Orange();
        f3.color = "Oranye";
        f3.price = 12000;
        System.out.println("Buah : Orange");
        f3.info();
        System.out.println("Warna : " + f3.color);
        System.out.println("Harga : " + f3.price);
        System.out.println("Rasa : " + f3.taste);
    }
}