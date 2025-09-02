package enumclass.role;

public class User {
    // name, age, email...
    private Role role;

    User(Role role){
        this.role= role;
    }

    public Role getRole(){
        return role;
    }

    public void setRole(Role role){
        this.role = role;
    }
}

