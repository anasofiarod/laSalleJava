import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Computer c1 = new Computer("Dell","Latitud 5400",46246,250.00);
        Computer c2 = new Computer("Apple","Macbook Pro",4324234,1200.00);
        Computer c3 = new Computer("Apple","Macbook Air",432435,1500.00);
        Computer c4 = new Computer("Lenovo","Thinkpad",432222,670.00);

        System.out.println("Created computers: " + Computer.findNumberOfCreatedComputers());

        Scanner kb = new Scanner(System.in);
        System.out.println("Please give me your name: ");
        String name = kb.nextLine();
        System.out.println("Welcome " + name + "to your computer store");

        System.out.println("Give me a brand: ");
        String compBrand = kb.nextLine();

        System.out.println("Give me a model: ");
        String compModel = kb.nextLine();

        System.out.println("Give me a serial number: ");
        long compSerial = kb.nextLong();

        System.out.println("Give me a price: ");
        double compPrice = kb.nextDouble();

        Computer myComputer = new Computer(compBrand,compModel,compSerial,compPrice);

        System.out.println((myComputer));
    }
}