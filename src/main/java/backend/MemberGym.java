package backend;

public class MemberGym {

    private String name;
    private int age;
    private String packageGym;

    public MemberGym(String name, int age, String packageGym) {
        this.name = name;
        this.age = age;
        this.packageGym = packageGym;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPackage() {
        return packageGym;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPackage(String packageGym) {
        this.packageGym = packageGym;
    }
}