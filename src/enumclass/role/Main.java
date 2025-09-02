package enumclass.role;

public class Main {
    public static void main(String[] args) {
        User adminUser = new User(Role.ADMIN);
        //User adminUser = new User(ADMIN);
        System.out.println("This is my role " + adminUser.getRole().toString().toLowerCase());

        // User princessUser = new User(Role.PRINCESS); <-- this will not work as it doesn't exist

    }
}
