package MapContains;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class MapInventory {
    public static int getProductPrice(Map<String, Integer> inventory, String productId) {
        if (inventory.containsKey(productId)) return inventory.get(productId);
        return -1;

    }

    public static List<String> getProductIdsByPrice(Map<String, Integer> inventory, int price) {
        List<String> res = new ArrayList<String>();
        inventory.forEach((k, v) -> {
            if (v == price) res.add(k);
        });
        return res;
    }
}