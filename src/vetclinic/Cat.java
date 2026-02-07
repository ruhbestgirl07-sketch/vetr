package vetclinic;

public class Cat extends Animal {


    private String furColor;
    private boolean isIndoorCat;


    public Cat(int id, String name, int age, String owner, String color, boolean indoor) {
        super(id, name, age, owner);
        this.furColor = color;
        this.isIndoorCat = indoor;
    }


    public Cat() {
        super();
        this.furColor = "Unknown";
        this.isIndoorCat = true;
    }
    @Override
    public String getAnimalType(){
        return "Cat";
    }

    public String getFurColor() { return furColor; }
    public boolean getIsIndoorCat() { return isIndoorCat; }

    public void setFurColor(String color) {
        if (color == null || color.trim().isEmpty()){
            throw new IllegalArgumentException("Fur color cannot be empty!");
        }
        this.furColor = color;
    }
    public void setIsIndoorCat(boolean indoor) { this.isIndoorCat = indoor; }


    @Override
    public String makeSound() {
        return "Meow! Meow!";
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Color: " + furColor +
                ", Indoor: " + (isIndoorCat ? "Yes" : "No");
    }


    public void climbTree() {
        System.out.println(animalName + " is climbing a tree!");
    }

    @Override
    public String toString() {
        return "Cat[" + getInfo() + "]";
    }
}