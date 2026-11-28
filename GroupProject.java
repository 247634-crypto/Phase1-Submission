package groupproject;
import java.util.Scanner;

public class GroupProject 
{
 
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        CPU cpu = new CPU("Intel Core i7", 8, 3.5, 0, 0);
        RAM ram = new RAM(16);
        Storage storage = new Storage("Samsung SSD", 512);
        Computer computer = new Computer("HP Pavilion", cpu, ram, storage);

        int choice;

        do 
        {
            System.out.println("\n===== Mini Computer Simulator =====");
            System.out.println("1. Power On Computer");
            System.out.println("2. Shut Down Computer");
            System.out.println("3. Display Computer Specifications");
            System.out.println("4. Display Power Status");
            System.out.println("5. Display CPU Information");
            System.out.println("6. Reset CPU Registers");
            System.out.println("7. Display RAM Information");
            System.out.println("8. Allocate RAM");
            System.out.println("9. Release RAM");
            System.out.println("10. Display Storage Information");
            System.out.println("11. Store Data");
            System.out.println("12. Remove Data");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            while (!input.hasNextInt()) 
            {
                System.out.println("Invalid input! Enter a number.");
                input.next();
                System.out.print("Enter your choice: ");
            }

            choice = input.nextInt();

            switch (choice) 
            {
                case 1:
                    computer.powerOn();
                    System.out.println("Computer powered ON successfully.");
                    break;

                case 2:
                    computer.shutDown();
                    System.out.println("Computer shut down successfully.");
                    break;

                case 3:
                    computer.displaySpecifications();
                    break;

                case 4:
                    computer.displayCurrentPowerStatus();
                    break;

                case 5:
                    computer.getCpu().displayCPUSpecifications();
                    break;

                case 6:
                    computer.getCpu().resetCPURegisters();
                    System.out.println("CPU registers reset successfully.");
                    break;

                case 7:
                    computer.getRam().displayMemory();
                    break;

                case 8:
                    System.out.print("Enter amount of RAM to allocate (GB): ");
                    double allocateAmount = readAmount(input);

                    if (computer.getRam().allocateMemory(allocateAmount))
                        System.out.println("Memory allocated successfully.");
                    else
                        System.out.println("Invalid operation! Cannot allocate memory.");

                    break;

                case 9:
                    System.out.print("Enter amount of RAM to release (GB): ");
                    double releaseAmount = readAmount(input);

                    if (computer.getRam().releaseMemory(releaseAmount))
                        System.out.println("Memory released successfully.");
                    else
                        System.out.println("Invalid operation! Cannot release memory.");

                    break;

                case 10:
                    computer.getStorage().displaySpecifications();
                    break;

                case 11:
                    System.out.print("Enter amount of data to store (GB): ");
                    double storeAmount = readAmount(input);

                    if (computer.getStorage().storeData(storeAmount))
                        System.out.println("Data stored successfully.");
                    else
                        System.out.println("Invalid operation! Cannot store data.");

                    break;

                case 12:
                    System.out.print("Enter amount of data to remove (GB): ");
                    double removeAmount = readAmount(input);

                    if (computer.getStorage().removeData(removeAmount))
                        System.out.println("Data removed successfully.");
                    else
                        System.out.println("Invalid operation! Cannot remove data.");

                    break;

                case 0:
                    System.out.println("Exiting Mini Computer Simulator...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
    
    public static double readAmount(Scanner input) 
    {
        while (!input.hasNextDouble()) 
        {
            System.out.println("Invalid input! Enter a numeric value.");
            input.next();
            System.out.print("Enter amount again: ");
        }

        return input.nextDouble();
    }
}
