package groupproject;

public class RAM 
{

    private final double totalCapacity;
    private double usedMemory;

    public RAM(double totalCapacity) 
    {
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;

        usedMemory = 0;
    }

    public void displayMemory() 
    {
        System.out.println("RAM Specifications : ");
        System.out.println("Total Capacity = " + totalCapacity);
        System.out.println("Used Memory = " + usedMemory);
        System.out.println("Available Memory = " + getAvailableMemory());
    }

    public double getAvailableMemory() 
    {
        return totalCapacity - usedMemory;
    }

    public boolean allocateMemory(double amount)
    {
        if (amount > 0 && amount <= getAvailableMemory()) 
        {
            usedMemory += amount;
            return true;
        }
        return false;
    }

    public boolean releaseMemory(double amount)
    {
        if (amount > 0 && amount <= usedMemory) 
        {
            usedMemory -= amount;
            return true;
        }
        return false;
    }
}
