public class Eagle extends AbstractAnimal implements IFlying {

    @Override
    public void sound() {
        System.out.println("The dog scream");
    }

    @Override
    public void eat() {
        System.out.println("The eagle eat the mouse");
    }

    @Override
    public void fly() {
        System.out.println("The eagle is flying");
    }
}
