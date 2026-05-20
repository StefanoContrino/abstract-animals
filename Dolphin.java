public class Dolphin extends AbstractAnimal implements ISwimming {

    @Override
    public void sound() {
        System.out.println("The dolphin sing into the ocean");
    }

    @Override
    public void eat() {
        System.out.println("The dolphin eat the fish");
    }

    @Override
    public void swim() {
        System.out.println("The dolphin is swimming");
    }
}
