package libary;

public class Member {
    private String name;
    private int id;
    private String email;

    public Member(String name,String email){
        this.name = name;
        this.email = email;
    }

    public Member(String name,String email,int id){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId(){
        return  id;
    }
    public String getName(){
        return  name;
    }
    public String getEmail(){
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
