public class RockyPlanet extends Planet {
    private int numberOfMoons;

    public RockyPlanet(String name, double diameter, double daysToOrbitSun, boolean globalMagneticField, int numberOfMoons) {
        super(name, diameter, daysToOrbitSun, SurfaceMaterial.TERRESTRIAL, globalMagneticField);
        this.numberOfMoons = numberOfMoons;
    }

    public int getNumberOfMoons() { return numberOfMoons; }

    @Override
    public String displayInfo() {
        String base = super.displayBaseInfo();
        StringBuilder sb = new StringBuilder(base);
        if (numberOfMoons > 0) {
            sb.append("Number of Moons: ").append(numberOfMoons).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
