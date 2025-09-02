package abstractclass.animal;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Cat("PRRRR",12, "Toby"));
        animals.add(new Cat(12, "Toby"));
        animals.add(new Oyster("blublublu",12));
        animals.add(new Oyster(12));

        for (Animal animal : animals){
            String sound = animal.makeSound();
            System.out.println(sound);
        }
    }
}
