public class SolarSystem {
    private Planet[] planets;

    public SolarSystem() {
        planets = new Planet[8];
        planets[0] = new RockyPlanet("Mercury", 4879.0, 88.0, true, 0);
        planets[1] = new RockyPlanet("Mars", 6792.0, 687.0, false, 2);
        planets[2] = new RockyPlanet("Venus", 12104.0, 224.7, false, 0);
        planets[3] = new RockyPlanet("Earth", 12756.0, 365.2, true, 1);
        planets[4] = new IceGiant("Neptune", 49528.0, 59800.0, true, 16, true);
        planets[5] = new IceGiant("Uranus", 51118.0, 30589.0, true, 28, true);
        planets[6] = new GasGiant("Saturn", 120536.0, 10747.0, true, 146, true);
        planets[7] = new GasGiant("Jupiter", 142984.0, 4331.0, true, 95, true);
    }

    public Planet[] getPlanets() {
        return planets;
    }

    public void bubbleSortByDiameter() {
        int n = planets.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (planets[j].getDiameter() > planets[j + 1].getDiameter()) {
                    Planet temp = planets[j];
                    planets[j] = planets[j + 1];
                    planets[j + 1] = temp;
                }
            }
        }
    }

    public void printSortedPlanets() {
        bubbleSortByDiameter();
        System.out.println("Planets sorted by diameter:");
        for (Planet p : planets) {
            System.out.print(p.displayInfo());
        }

        Planet mercury = findByName("Mercury");
        Planet earth = findByName("Earth");
        Planet mars = findByName("Mars");
        Planet neptune = findByName("Neptune");

        System.out.print("Does Mars have the same surface material as Earth? -> ");
        System.out.println(mars.equals(earth) ? "Yes" : "No");

        System.out.print("Does Neptune have the same surface material as Mercury? -> ");
        System.out.println(neptune.equals(mercury) ? "Yes" : "No");
    }

    private Planet findByName(String name) {
        for (Planet p : planets) {
            if (p.getName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }
}
