public class Ecpsu {

    private String name;  // private field: this is the "encapsulated" data

    // Setter: stores the value
    public void setName(String name) {
        this.name = name;
    }

    // Getter: returns the value
    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        Ecpsu myon = new Ecpsu();

        myon.setName("Andi");
        System.out.println(myon.getName());  // prints: Andi
    }
}