package vetclinic;

public class Dog extends Animal implements Treatable {
    private String breed;
    private boolean isTrained;


    public Dog(int id, String name, int age, String owner, String breed, boolean trained) {
        super(id, name, age, owner);
        setBreed(breed);
        this.isTrained = trained;
    }

    public Dog() {
        super();
        this.breed = "Unknown";
        this.isTrained = false;
    }

    @Override
    public String getAnimalType(){
        return "Dog";
    }

    public String getBreed() { return breed; }
    public boolean getIsTrained() { return isTrained; }

    public void setBreed(String breed) {
        if (breed == null || breed.trim().isEmpty()) {
            throw new IllegalArgumentException("Breed cannot be empty!");
        }
        this.breed = breed;
    }
    public void setIsTrained(boolean trained) { this.isTrained = trained; }

    @Override
    public String makeSound() {
        return "Woof! Woof!";
    }

    @Override
    public void administerMedication(String medication){
        System.out.println(getAnimalName() + "got" + medication);
    }

    @Override
    public void scheduleCheckup (String date){
        System.out.println("Checkup on" + date);
    }


    @Override
    public String getMedicalHistory(){
        return getAnimalName() + "'s medical record";
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Breed: " + breed +
                ", Trained: " + (isTrained ? "Yes" : "No");
    }


    public void fetchBall() {
        System.out.println(animalName + " is fetching the ball!");
    }


    @Override
    public String toString() {
        return "Dog[" + getInfo() + "]";
    }
}