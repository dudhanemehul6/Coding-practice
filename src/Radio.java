public class Radio implements Tv, Samsung {
    @Override
    public void m1() {
        System.out.println("Mehul Dudhane");
    }

    public static void main(String[] args) {
        Radio radio = new Radio();
        radio.m1();
    }
}
