package abstractclass.animal;

// never will be instantiated
public abstract class Animal {
    private String sound;
    private int age;

    Animal(String sound, int age){
        this.sound = sound;
        this.age = age;
    }

    public String getSound(){
        return sound;
    }

    public void setSound(String sound){
        this.sound = sound;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public abstract String makeSound();
}
