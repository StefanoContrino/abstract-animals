public class main {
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
        dolphin.swim();

        eagle.sleep();
        eagle.sound();
        eagle.eat();
        eagle.fly();

        sparrow.sleep();
        sparrow.sound();
        sparrow.eat();
        sparrow.fly();
    }

}
