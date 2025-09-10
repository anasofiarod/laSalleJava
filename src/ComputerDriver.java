import java.awt.*;
import java.util.Scanner;

public class ComputerDriver {
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        int compCount = Computer.findNumberOfCreatedComputers();
        Scanner kb = new Scanner(System.in);

        // 1. Display a welcome message
        System.out.println("WELCOME TO THE COMPUTER STORE!");

        // 2. Prompt the owner for the maximum number of computers and create array
        int maxComputers;
        do {
            System.out.print("Enter the maximum capacity of computers: ");
            maxComputers = kb.nextInt();
        } while (maxComputers < 0);
        Computer[] inventory = new Computer[maxComputers];

        // 3. Display main menu with the following choices
        int choice;
        do {
            System.out.println("\nComputer Store - Main Menu");
            System.out.println("1. Enter new computers (password required) ");
            System.out.println("2. Change information of a computer (password required) ");
            System.out.println("3. Search for a computer of a specific brand");
            System.out.println("4. Find computers cheaper than price");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = kb.nextInt();


            // Displaying Menu Options
            switch (choice) {
                case 1:
                    if (validatePassword(kb)) {
                        addComputers(kb, compCount, maxComputers, inventory);
                    }
                    break;

                case 2:
                    if (validatePassword(kb)) {
                        updateComputer(kb, maxComputers, inventory);

                    }

                case 3:
                    kb.nextLine();
                    System.out.print("Enter a brand to search: ");
                    String brand = kb.nextLine();
                    findComputersBy(kb,brand,inventory);

                case 4:
                    kb.nextLine();
                    System.out.print("Enter a price of a computer:  ");
                    Double price = kb.nextDouble();
                    findCheaperThan(kb,price,inventory);


                case 5:
                    System.out.println("Exiting program!");
                    break;


                default:
                    System.out.println("not good");

            }

        } while (choice != 5);
    }

    private static boolean validatePassword(Scanner scan) {
        scan.nextLine();
        for (int i = 0; i < 3; i++) {
            String pass;
            if (i == 0) {
                System.out.print("Enter your password: ");
                pass = scan.next();
            } else {
                System.out.print("Wrong password! Enter your password: ");
                pass = scan.next();
            }
            if (pass.equals(PASSWORD)) {
                return true;
            }
        }
        return false;
    }

    public static void addComputers(Scanner scan, int count, int max, Computer[] computers) {
        int space = max - count;

        if (space <= 0) {
            System.out.println("Unavailable to add computers, space is full!");
            return;
        }

        System.out.print("Enter the computers to add: ");
        int amount = scan.nextInt();


        if (amount > space) {
            System.out.println("Not enough space, only " + space + " spaces left.");
            amount = space;
        }


        for (int i = 1; i <= amount; i++) {
            System.out.println("\nADDING COMPUTER #" + (i));
            System.out.print("Enter a brand: ");
            String brand = scan.nextLine();
            scan.nextLine();
            System.out.print("Enter a model: ");
            String model = scan.nextLine();
            System.out.print("Enter a serial number: ");
            long SN = scan.nextLong();
            System.out.print("Enter a price: ");
            double price = scan.nextDouble();

            computers[count++] = new Computer(brand, model, SN, price);
        }
        System.out.println("Computers added successfully!");

    }


    public static void updateComputer(Scanner scan, int max, Computer[] computers) {
        int index;

        // Change the following do-while for an if
        do {
            System.out.print("Enter the computer number you wish to update: ");
            index = scan.nextInt();
        } while (index < 0 || computers[index] == null || index >= max);

        Computer updatingComp = computers[index - 1];
        System.out.println("Current computer information" + updatingComp);

        scan.nextLine();
        // Change the following fora do while
        int choice = scan.nextInt();
        System.out.println("Which attribute do you wish to update: ");
        System.out.println("1. Brand ");
        System.out.println("2. Model");
        System.out.println("3. Serial Number (SN)");
        System.out.println("4. Price ");
        System.out.print("Your choice (1-4): ");

        while (choice < 1 || choice > 4) {
            System.out.println("1. Brand ");
            System.out.println("2. Model");
            System.out.println("3. Serial Number (SN)");
            System.out.println("4. Price ");
            System.out.print("Wrong entry. Pick an attribute from 1-4: ");
            choice = scan.nextInt();
        }


        switch (choice) {
            case 1:
                scan.nextLine();
                System.out.print("Enter new brand: ");
                String brand = scan.next();
                updatingComp.setBrand(brand);
                break;
            case 2:
                scan.nextLine();
                System.out.print("Enter a new model: ");
                String model = scan.next();
                updatingComp.setModel(model);
                break;
            case 3:
                System.out.print("Enter a SN: ");
                long SN = scan.nextLong();
                updatingComp.setSN(SN);
                break;
            case 4:
                System.out.print("Enter a price: ");
                double price = scan.nextDouble();
                updatingComp.setPrice(price);
                break;
            default:
                System.out.println("Invalid choice");
                break;

        }

        System.out.println("Updated computer information\n" + updatingComp);







    }

    public static void findComputersBy(Scanner scan, String brand, Computer [] computers){
        int totalComps = computers.length;
        // can create a boolean and do not check for null and just do at the end (!found) also
        int count = 0;
        for(int i = 0; i < totalComps; i++){
            if(computers[i] != null){
                if(brand.equalsIgnoreCase(computers[i].getBrand())){
                    System.out.println("COMPUTER #" + (i + 1));
                    System.out.println(computers[i] + "\n");
                    count++;
                }
            }

        }
        System.out.println("Total computers found: " + count);


    }
public static void findCheaperThan(Scanner scan, Double price, Computer [] computers){
        int totalComps = computers.length;

        int count = 0;
        for(int i = 0; i < totalComps; i++){
            if(computers[i] != null){
                if(price > computers[i].getPrice()){
                    System.out.println("COMPUTER #" + (i + 1));
                    System.out.println(computers[i].toString() + "\n");
                    count++;
                }
            }

        }
        System.out.println("Total computers found: " + count);


    }



}