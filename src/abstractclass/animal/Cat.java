package abstractclass.animal;

public class Cat extends Animal {
    public String petName;

    Cat(String sound, int age, String petName) {
        super(sound, age);
        this.petName = petName;
    }

    Cat(int age, String petName) {
        super("MIAU", age);
        this.petName = petName;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    @Override
    public String makeSound() {
        return "Making sound: " + getSound();
    }
}
