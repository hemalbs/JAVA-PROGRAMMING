abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceId = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void displayDetails() {
        System.out.println("Source ID: " + sourceId);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {

    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {

    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

class Main {
    public static void main(String[] args) {

        EnergySource e;

        e = new SolarEnergy(101, "Solar Plant", 4000);
        System.out.println("SOLAR ENERGY DETAILS");
        e.displayDetails();

        System.out.println();

        e = new WindEnergy(102, "Wind Plant", 6000);
        System.out.println("WIND ENERGY DETAILS");
        e.displayDetails();

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
    }
}