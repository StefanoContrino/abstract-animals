public class Dog extends AbstractAnimal {

    @Override
    public void sound() {
        System.out.println("The dog bark");
    }

    @Override
    public void eat() {
        System.out.println("The dog eat the meat");
    }
}
