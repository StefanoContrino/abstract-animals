public class Sparrow extends AbstractAnimal implements IFlying {

    @Override
    public void sound() {
        System.out.println("The sparrow sing to the sky");
    }

    @Override
    public void eat() {
        System.out.println("The sparrow eat the worm");
    }

    @Override
    public void fly() {
        System.out.println("The sparrow is flying");
    }
}
