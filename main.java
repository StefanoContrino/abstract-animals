public class main {

    public static void makeSwim(ISwimming animal) {
        animal.swim();
    }

    public static void makeFly(IFlying animal) {
        animal.fly();
    }

    public static void main(String[] args) {

        Dog dog = new Dog();
        Dolphin dolphin = new Dolphin();
        Eagle eagle = new Eagle();
        Sparrow sparrow = new Sparrow();

        dog.sleep();
        dog.sound();
        dog.eat();

        dolphin.sleep();
        dolphin.sound();
        dolphin.eat();
        makeSwim(dolphin);

        eagle.sleep();
        eagle.sound();
        eagle.eat();
        makeFly(eagle);

        sparrow.sleep();
        sparrow.sound();
        sparrow.eat();
        makeFly(sparrow);
    }

}
