package abstractclass.animal;

public class Oyster extends Animal {
    Oyster(String sound, int age) {
        super(sound, age);
    }

    Oyster(int age) {
        super("🦪", age);
    }

    @Override
    public String makeSound() {
        return "I'm an oyster, I don't really make sounds I do this: " + getSound();
    }
}
