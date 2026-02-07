package menu;

import vetclinic.Animal;
import vetclinic.Dog;
import vetclinic.Cat;
import database.AnimalDAO;
import java.util.Scanner;
import java.util.List;

public class ClinicMenu implements Menu {
    private final Scanner scanner;
    private final AnimalDAO animalDAO;

    public ClinicMenu() {
        this.scanner = new Scanner(System.in);
        this.animalDAO = new AnimalDAO();
    }

    @Override
    public void displayMenu() {
        System.out.println("\nVET CLINIC MENU");
        System.out.println("1. Add a Dog");
        System.out.println("2. Add a Cat");
        System.out.println("3. View All Animals");
        System.out.println("4. View Dogs Only");
        System.out.println("5. View Cats Only");
        System.out.println("6. Update Animal Info");
        System.out.println("7. Delete Animal");
        System.out.println("8. SEARCH & FILTER");
        System.out.println("9. Search by Name");
        System.out.println("10. Search by Age Range");
        System.out.println("11. Search by Minimum Age");  // NEW
        System.out.println("12. Demonstrate Polymorphism");
        System.out.println("0. Exit Program");
        System.out.println("====================================");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Enter your choice (0-11): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1: addNewDog(); break;
                    case 2: addNewCat(); break;
                    case 3: viewAllAnimals(); break;
                    case 4: viewDogsOnly(); break;
                    case 5: viewCatsOnly(); break;
                    case 6: updateAnimal(); break;
                    case 7: deleteAnimal(); break;
                    case 8: searchAndFilterMenu(); break;
                    case 9: searchByName(); break;
                    case 10: searchByAgeRange(); break;
                    case 11: searchByMinAge(); break;  // NEW
                    case 12: demonstratePolymorphism(); break;
                    case 0:
                        System.out.println("\nThank you for using Veterinary Clinic System!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 0-12.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private void addNewDog() {
        System.out.println("\n--- ADD NEW DOG ---");

        try {
            System.out.print("Enter dog's name: ");
            String name = scanner.nextLine();

            System.out.print("Enter dog's age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter owner's name: ");
            String owner = scanner.nextLine();

            System.out.print("Enter breed: ");
            String breed = scanner.nextLine();

            System.out.print("Is the dog trained? (true/false): ");
            boolean trained = Boolean.parseBoolean(scanner.nextLine());

            boolean success = animalDAO.insertDog(name, age, owner, breed, trained);

            if (success) {
                System.out.println("Dog added to database successfully!");
            } else {
                System.out.println("Failed to add dog to database.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers for age!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addNewCat() {
        System.out.println("\n--- ADD NEW CAT ---");

        try {
            System.out.print("Enter cat's name: ");
            String name = scanner.nextLine();

            System.out.print("Enter cat's age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter owner's name: ");
            String owner = scanner.nextLine();

            System.out.print("Enter fur color: ");
            String color = scanner.nextLine();

            System.out.print("Is this an indoor cat? (true/false): ");
            boolean indoor = Boolean.parseBoolean(scanner.nextLine());

            boolean success = animalDAO.insertCat(name, age, owner, color, indoor);

            if (success) {
                System.out.println("Cat added to database successfully!");
            } else {
                System.out.println("Failed to add cat to database.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers for age!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewAllAnimals() {
        animalDAO.displayAllAnimals();
    }

    private void viewDogsOnly() {
        System.out.println("\n--- ALL DOGS ---");
        List<Animal> animals = animalDAO.getAllAnimals();

        if (animals.isEmpty()) {
            System.out.println("No animals in database.");
            return;
        }

        int dogCount = 0;
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                dogCount++;
                System.out.println(dogCount + ". " + animal.getInfo());
            }
        }

        if (dogCount == 0) {
            System.out.println("No dogs found.");
        } else {
            System.out.println("Total dogs: " + dogCount);
        }
    }

    private void viewCatsOnly() {
        System.out.println("\n--- ALL CATS ---");
        List<Animal> animals = animalDAO.getAllAnimals();

        if (animals.isEmpty()) {
            System.out.println("No animals in database.");
            return;
        }

        int catCount = 0;
        for (Animal animal : animals) {
            if (animal instanceof Cat) {
                catCount++;
                System.out.println(catCount + ". " + animal.getInfo());
            }
        }

        if (catCount == 0) {
            System.out.println("No cats found.");
        } else {
            System.out.println("Total cats: " + catCount);
        }
    }


    private void updateAnimal() {
        System.out.println("\n--- UPDATE ANIMAL INFORMATION ---");
        animalDAO.displayAllAnimals();
        System.out.print("Enter Animal ID to update: ");
        try {
            int animalId = Integer.parseInt(scanner.nextLine());
            Animal existingAnimal = animalDAO.getAnimalById(animalId);
            if (existingAnimal == null) {
                System.out.println("No animal found with ID: " + animalId);
                return;
            }

            System.out.println("\nCURRENT INFORMATION:");
            System.out.println(existingAnimal.getInfo());

            System.out.println("\nEnter new values (press Enter to keep current):");

            System.out.print("New Name [" + existingAnimal.getAnimalName() + "]: ");
            String newName = scanner.nextLine();
            if (newName.trim().isEmpty()) {
                newName = existingAnimal.getAnimalName();
            }

            System.out.print("New Age [" + existingAnimal.getAnimalAge() + "]: ");
            String ageInput = scanner.nextLine();
            int newAge = ageInput.trim().isEmpty() ?
                    existingAnimal.getAnimalAge() :
                    Integer.parseInt(ageInput);

            System.out.print("New Owner [" + existingAnimal.getOwnerName() + "]: ");
            String newOwner = scanner.nextLine();
            if (newOwner.trim().isEmpty()) {
                newOwner = existingAnimal.getOwnerName();
            }

            boolean success = false;

            if (existingAnimal instanceof Dog) {
                Dog dog = (Dog) existingAnimal;

                System.out.print("New Breed [" + dog.getBreed() + "]: ");
                String newBreed = scanner.nextLine();
                if (newBreed.trim().isEmpty()) {
                    newBreed = dog.getBreed();
                }

                System.out.print("New Trained status [" + dog.getIsTrained() + "]: ");
                String trainedInput = scanner.nextLine();
                boolean newTrained = trainedInput.trim().isEmpty() ?
                        dog.getIsTrained() :
                        Boolean.parseBoolean(trainedInput);

                Dog updatedDog = new Dog(animalId, newName, newAge, newOwner, newBreed, newTrained);
                success = animalDAO.updateDog(updatedDog);

            } else if (existingAnimal instanceof Cat) {
                Cat cat = (Cat) existingAnimal;

                System.out.print("New Color [" + cat.getFurColor() + "]: ");
                String newColor = scanner.nextLine();
                if (newColor.trim().isEmpty()) {
                    newColor = cat.getFurColor();
                }

                System.out.print("New Indoor status [" + cat.getIsIndoorCat() + "]: ");
                String indoorInput = scanner.nextLine();
                boolean newIndoor = indoorInput.trim().isEmpty() ?
                        cat.getIsIndoorCat() :
                        Boolean.parseBoolean(indoorInput);

                Cat updatedCat = new Cat(animalId, newName, newAge, newOwner, newColor, newIndoor);
                success = animalDAO.updateCat(updatedCat);
            }

            if (success) {
                System.out.println("Animal information updated successfully!");
            } else {
                System.out.println("Update failed. Please check the ID and try again.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID!");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private void deleteAnimal() {
        System.out.println("\n--- DELETE ANIMAL ---");

        animalDAO.displayAllAnimals();

        System.out.print("Enter Animal ID to delete: ");

        try {
            int animalId = Integer.parseInt(scanner.nextLine());

            Animal animalToDelete = animalDAO.getAnimalById(animalId);

            if (animalToDelete == null) {
                System.out.println("No animal found with ID: " + animalId);
                return;
            }

            System.out.println("\nANIMAL TO DELETE:");
            System.out.println(animalToDelete.getInfo());

            System.out.print("\nAre you sure you want to delete this animal? (yes/no): ");
            String confirmation = scanner.nextLine();

            if (confirmation.equalsIgnoreCase("yes")) {
                boolean success = animalDAO.deleteAnimal(animalId);

                if (success) {
                    System.out.println("Animal deleted successfully!");
                } else {
                    System.out.println("Delete failed. Please check the ID and try again.");
                }
            } else {
                System.out.println("Delete cancelled.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID!");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private void searchAndFilterMenu() {
        System.out.println("\n=== SEARCH & FILTER MENU ===");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Age Range");
        System.out.println("3. Search by Minimum Age");  // NEW
        System.out.println("4. Back to Main Menu");
        System.out.print("Enter choice: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: searchByName(); break;
                case 2: searchByAgeRange(); break;
                case 3: searchByMinAge(); break;  // NEW
                case 4: return;
                default: System.out.println("Invalid choice!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number!");
        }
    }

    private void searchByName() {
        System.out.println("\n--- SEARCH BY NAME ---");
        System.out.print("Enter animal name (partial names work): ");
        String name = scanner.nextLine();

        List<Animal> results = animalDAO.searchByName(name);

        if (results.isEmpty()) {
            System.out.println("No animals found matching '" + name + "'");
        } else {
            System.out.println("\nSEARCH RESULTS (" + results.size() + " animals):");
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i).getInfo());
            }
        }
    }

    private void searchByAgeRange() {
        System.out.println("\n--- SEARCH BY AGE RANGE ---");

        try {
            System.out.print("Enter minimum age: ");
            int minAge = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter maximum age: ");
            int maxAge = Integer.parseInt(scanner.nextLine());

            List<Animal> results = animalDAO.searchByAgeRange(minAge, maxAge);

            if (results.isEmpty()) {
                System.out.println("No animals found aged " + minAge + "-" + maxAge + " years");
            } else {
                System.out.println("\nSEARCH RESULTS (" + results.size() + " animals):");
                for (int i = 0; i < results.size(); i++) {
                    Animal animal = results.get(i);
                    System.out.println((i + 1) + ". " + animal.getAnimalName() +
                            " (" + animal.getAnimalAge() + " years) - " +
                            animal.getAnimalType());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers for age!");
        }
    }

    private void searchByMinAge() {
        System.out.println("\n--- SEARCH BY MINIMUM AGE ---");

        try {
            System.out.print("Enter minimum age: ");
            int minAge = Integer.parseInt(scanner.nextLine());

            List<Animal> results = animalDAO.searchByMinAge(minAge);

            if (results.isEmpty()) {
                System.out.println("No animals found aged " + minAge + "+ years");
            } else {
                System.out.println("\nANIMALS AGED " + minAge + "+ YEARS (" + results.size() + " animals):");
                for (int i = 0; i < results.size(); i++) {
                    Animal animal = results.get(i);
                    System.out.println((i + 1) + ". " + animal.getAnimalName() +
                            " (" + animal.getAnimalAge() + " years) - " +
                            animal.getAnimalType() + " - Owner: " + animal.getOwnerName());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for age!");
        }
    }

    private void demonstratePolymorphism() {
        System.out.println("\n=== POLYMORPHISM DEMONSTRATION ===");
        List<Animal> animals = animalDAO.getAllAnimals();

        if (animals.isEmpty()) {
            System.out.println("No animals in database to demonstrate.");
            return;
        }

        System.out.println("All animals make different sounds:");
        for (Animal animal : animals) {
            System.out.println(animal.getAnimalName() + " the " +
                    animal.getAnimalType() + " says: " +
                    animal.makeSound());
        }
    }
}