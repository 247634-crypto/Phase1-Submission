package groupproject;

public class CPU
{
    private final String model ;
    private final int numberOfCores ;
    private double clockSpeed ;
    private int accumulatorRegister ;
    private int programCounter ;

    public CPU(String model, int numberOfCores, double clockSpeed,int accumulatorRegister, int programCounter)
    {
        this.model = model;

        if (numberOfCores > 0)
            this.numberOfCores = numberOfCores;
        else
            this.numberOfCores = 1;

        if (clockSpeed > 0)
            this.clockSpeed = clockSpeed;
        else
            this.clockSpeed = 1.0;

        if (accumulatorRegister >= 0 && accumulatorRegister <= 255)
            this.accumulatorRegister = accumulatorRegister;
        else
            this.accumulatorRegister = 0;

        if (programCounter >= 0 && programCounter <= 255)
            this.programCounter = programCounter;
        else
            this.programCounter = 0;
    }

    public String getModel() 
    {
        return model;
    }

    public int getNumberOfCores()
    {
        return numberOfCores;
    }

    public double getClockSpeed() 
    {
        return clockSpeed;
    }

    public int getAccumulatorRegister() 
    {
        return accumulatorRegister;
    }

    public int getProgramCounter() 
    {
        return programCounter;
    }

    public void setClockSpeed(double clockSpeed)
    {
        if (clockSpeed > 0)
        {
            this.clockSpeed = clockSpeed;
        }
    }

    public void setAccumulatorRegister(int accumulatorRegister)
    {
        if (accumulatorRegister >= 0 && accumulatorRegister <= 255)
            this.accumulatorRegister = accumulatorRegister;
    }
    
    public void setProgramCounter(int programCounter)
    {
        if (programCounter >= 0 && programCounter <= 255)
            this.programCounter = programCounter;
    }
    
    public void resetCPURegisters()
    {
        accumulatorRegister = 0;
        programCounter = 0;
    }

    
    public void displayCPUSpecifications()
    {
        System.out.println("CPU Specifications : ");        
        System.out.println("model = " + model);
        System.out.println("Number Of Cores = " + numberOfCores);
        System.out.println("Clock Speed = " + clockSpeed);
        System.out.println("Accumulator Register = " + accumulatorRegister);
        System.out.println("Program Counter = " + programCounter);
    }
    
    
}
