public class Pet {

    // 1. Declare INSTANCE VARIABLES
    private String type;
    private String name;
    private int age;
    private double weight;
    private boolean sterile;

    // 2. Define CONSTRUCTOR
    public Pet() {
        this.type = "ferret"; 
        this.name = "petey";
        this.age = 6;
        this.weight = 3.08;
        this.sterile = true;
    }

    public Pet(String t, String n, int a, double w, boolean T) {
        this.type = t;
        this.name = n;
        this.age = a;
        this.weight = w;
        this.sterile = T;
    }

    // 3. Define METHODS (getters, toString, setters)
    public String getType() {
        return type;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public double getWeight() {
        return weight;
    }
    public boolean getSterile() {
        return sterile;
    }

    public String toString() {
        String state = "Pet[" + type + "," + name + "," + age + "," + weight + "," + sterile + "]" ; 
        return state;
    }

    public void setName(String n) {
        this.name = n;
    }

    public void setType(String t) {
        this.type = t;
    }

    public void setAge(int a) {
        this.age = a;
    }

    public void setWeight(double w) {
        this.weight = w;
    }

    public void setSterile(boolean T) {
        this.sterile = T;
    }




}