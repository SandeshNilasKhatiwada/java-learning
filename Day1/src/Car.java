public class Car {

    public void carBreak() {
        System.out.println("Break is paddled");
    }

    public void acclerator() {
        System.out.println("Break is pressed");
    }

    public static void main(String[] args) {
        Car maruti = new Car();
        Car BMW = new Car();

        maruti.carBreak();
        BMW.acclerator();

    }

}
