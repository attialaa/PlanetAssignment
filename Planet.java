public class Planet {
    private String name;
    private double diameter;
    private double daysToOrbitSun;
    private SurfaceMaterial material;
    private boolean globalMagneticField;

    public Planet(String name, double diameter, double daysToOrbitSun, SurfaceMaterial material, boolean globalMagneticField) {
        this.name = name;
        this.diameter = diameter;
        this.daysToOrbitSun = daysToOrbitSun;
        this.material = material;
        this.globalMagneticField = globalMagneticField;
    }

    public String getName() { return name; }
    public double getDiameter() { return diameter; }
    public double getDaysToOrbitSun() { return daysToOrbitSun; }
    public SurfaceMaterial getMaterial() { return material; }
    public boolean hasGlobalMagneticField() { return globalMagneticField; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(name).append(System.lineSeparator());
        sb.append("Surface Material: ").append(materialToString(material)).append(System.lineSeparator());
        sb.append("Days to Orbit Sun: ").append(daysToOrbitSun).append(System.lineSeparator());
        sb.append("Diameter: ").append(diameter).append(System.lineSeparator());
        sb.append("Global Magnetic Field: ").append(globalMagneticField ? "Yes" : "No").append(System.lineSeparator());
        return sb.toString();
    }

    protected String displayBaseInfo() {
        return toString();
    }

    private String materialToString(SurfaceMaterial m) {
        switch (m) {
            case TERRESTRIAL: return "Terrestrial";
            case GASEOUS: return "Gaseous";
            case ICY: return "Icy";
            default: return m.name();
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (!(obj instanceof Planet)) return false;
        Planet other = (Planet) obj;
        if (this.material == null || other.material == null) return false;
        return this.material == other.material;
    }

    public String displayInfo() {
        return displayBaseInfo();
    }
}
