public class GaseousPlanet extends Planet {
    private int numberOfMoons;
    private boolean hasRings;

    public GaseousPlanet(String name, double diameter, double daysToOrbitSun, SurfaceMaterial mat, boolean globalMagneticField, int numberOfMoons, boolean hasRings) {
        super(name, diameter, daysToOrbitSun, mat, globalMagneticField);
        this.numberOfMoons = numberOfMoons;
        this.hasRings = hasRings;
    }

    public int getNumberOfMoons() { return numberOfMoons; }
    public boolean hasRings() { return hasRings; }

    @Override
    public String displayInfo() {
        String base = super.displayBaseInfo();
        StringBuilder sb = new StringBuilder(base);
        sb.append("Number of Moons: ").append(numberOfMoons).append(System.lineSeparator());
        sb.append("Rings: ").append(hasRings ? "Yes" : "No").append(System.lineSeparator());
        return sb.toString();
    }
}
