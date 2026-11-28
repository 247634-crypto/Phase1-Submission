package groupproject;

public class Storage 
{

    private String deviceName;
    private final double totalCapacity;
    private double usedCapacity;

    public Storage(String deviceName, double totalCapacity) 
    {
        this.deviceName = deviceName;
        if (totalCapacity > 0)
            this.totalCapacity = totalCapacity;
        else
            this.totalCapacity = 1;
        usedCapacity = 0;
    }

    public void displaySpecifications() 
    {
        System.out.println("Storage Specifications : ");
        System.out.println("Device Name: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity);
        System.out.println("Used Capacity: " + usedCapacity);
        System.out.println("Available Space: " + getAvailableSpace());
    }

    public double getAvailableSpace() 
    {
        return totalCapacity - usedCapacity;
    }

    public boolean storeData(double amount) 
    {
        if (amount > 0 && amount <= getAvailableSpace()) 
        {
            usedCapacity += amount;
            return true;
        }
        return false;
    }

    public boolean removeData(double amount) 
    {
        if (amount > 0 && amount <= usedCapacity) 
        {
            usedCapacity -= amount;
            return true;
        }
        return false;
    }
}
