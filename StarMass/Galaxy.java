import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class Galaxy {
    private List<CelestialObject> celestialObjects;

    public Galaxy() {
        celestialObjects = new ArrayList<>();
    }

    public List<CelestialObject> getCelestialObjects() {
        return this.celestialObjects;
    }

    public void addCelestialObject(CelestialObject cobj) {
        celestialObjects.add(cobj);
    }

    public HashMap<String, Integer> computeMassRepartition() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Star", 0);
        map.put("Planet", 0);
        map.put("Other", 0);
        for (CelestialObject cobj: celestialObjects ){
            if (cobj instanceof Star) {
                map.put("Star", map.get("Star") + cobj.getMass());

            } else if (cobj instanceof Planet) {
                map.put("Planet", map.get("Planet") +  + cobj.getMass());

            } else {
                map.put("Other", map.get("Other") +  + cobj.getMass());

            }
        }
        return map;
    }
}
