package groupproject;

public class Computer 
{
    private final String model ;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerState ;

    public Computer(String model, CPU cpu, RAM ram, Storage storage) 
    {
        this.model = model;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public void powerOn ()
    {
        powerState = true ;
    }
    
    public void shutDown ()
    {
        powerState = false ;
    }

    public void  displaySpecifications()
    {
        System.out.println("Computer Specifications :");
        System.out.println("Model = " + model);
        System.out.println("");
        cpu.displayCPUSpecifications();
        System.out.println("");
        ram.displayMemory();
        System.out.println("");
        storage.displaySpecifications();
        System.out.println("");        
    }
        
    public void displayCurrentPowerStatus ()
    {
        if(powerState)
            System.out.println("Power Status : On");
        else
            System.out.println("Power Status : Off");            
    }

    public CPU getCpu() 
    {
        return cpu;
    }

    public RAM getRam() 
    {
        return ram;
    }

    public Storage getStorage() 
    {
        return storage;
    }

}
 