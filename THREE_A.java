abstract class EnergySource {
    int sourceID;
    String sourceName;
    double energyGenerated;

    // Constructor
    EnergySource(int id, String name, double energy) {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }


    abstract double calculateEfficiency();


    void displayDetails() {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}


class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

// Derived class Wind Energy
class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

// Main class
public class THREE_A{
    public static void main(String[] args) {

        // Dynamic Method Dispatch
        EnergySource source;

        source = new SolarEnergy(101, "Solar Panel", 4000);
        source.displayDetails();

        source = new WindEnergy(102, "Wind Turbine", 6000);
        source.displayDetails();
    }
}