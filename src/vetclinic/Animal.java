package vetclinic;

public abstract class Animal {

    protected int animalId;
    protected String animalName;
    protected int animalAge;
    protected String ownerName;


    public Animal(int id, String name, int age, String owner) {
        this.animalId = id;
        setAnimalName(name);
        setAnimalAge(age);
        this.ownerName = owner;
    }


    public Animal() {
        this.animalId = 0;
        this.animalName = "Unknown";
        this.animalAge = 0;
        this.ownerName = "Unknown";
    }

    public abstract String getAnimalType();
    public int getAnimalId() { return animalId; }
    public String getAnimalName() { return animalName; }
    public int getAnimalAge() { return animalAge; }
    public String getOwnerName() { return ownerName; }


    public void setAnimalName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }
        this.animalName = name;
    }

    public void setAnimalAge(int age) {
        if (age < 0 || age > 30) {
            throw new IllegalArgumentException("Age must be 0-30!");
        }
        this.animalAge = age;
    }

    public void setAnimalId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive!");
        }
        this.animalId = id;
    }


    public void setOwnerName(String owner) {
        if (owner == null || owner.trim().isEmpty()) {  // Add validation!
            throw new IllegalArgumentException("Owner name cannot be empty!");
        }
        this.ownerName = owner;
    }


    public String makeSound() {
        return "Animal makes a sound";
    }


    public String getInfo() {
        return "ID: " + animalId +
                ", Name: " + animalName +
                ", Age: " + animalAge +
                ", Owner: " + ownerName;
    }


    @Override
    public String toString() {
        return "Animal[ID=" + animalId +
                ", Name=" + animalName +
                ", Age=" + animalAge +
                ", Owner=" + ownerName + "]";
    }
}