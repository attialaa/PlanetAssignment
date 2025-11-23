public class GasGiant extends GaseousPlanet {
    public GasGiant(String name, double diameter, double daysToOrbitSun, boolean globalMagneticField, int numberOfMoons, boolean hasRings) {
        super(name, diameter, daysToOrbitSun, SurfaceMaterial.GASEOUS, globalMagneticField, numberOfMoons, hasRings);
    }

    @Override
    public String displayInfo() {
        return super.displayInfo();
    }
}
