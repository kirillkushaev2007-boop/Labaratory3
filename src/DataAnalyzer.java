import java.util.ArrayList;
import java.util.HashMap;

public class DataAnalyzer {
    private HashMap<Address, Integer> repeatingAddresses;
    private HashMap<String, HashMap<Integer, Integer>> repeatingFloors;

    public DataAnalyzer(ArrayList<Address> addresses) {
        repeatingAddresses = new HashMap<>();
        repeatingFloors = new HashMap<>();
        for (Address address : addresses) {
            // Добавление элементов в repeatingAddresses(повторяющиеся строки и их учёт)
            if (!repeatingAddresses.containsKey(address))
                repeatingAddresses.put(address, 1);
            else {
                int currentValue = repeatingAddresses.get(address);
                repeatingAddresses.put(address, currentValue + 1);
            }

            //Добавление элементов в repeatingFloors
            String city = address.getCity();
            int floor = address.getFloor();
            if (floor < 1 || floor > 5)
                continue;
            if (!repeatingFloors.containsKey(city)) {
                repeatingFloors.put(city, new HashMap<>());
                repeatingFloors.get(city).put(floor, 1);
            } else if (!repeatingFloors.get(city).containsKey(floor)) {
                repeatingFloors.get(city).put(floor, 1);
            } else if (repeatingFloors.get(city).containsKey(floor)) {
                int currentValue = repeatingFloors.get(city).get(floor);
                repeatingFloors.get(city).put(floor, currentValue + 1);
            }
        }

    }

    public HashMap<Address, Integer> getRepeatingAddresses() {
        return repeatingAddresses;
    }

    public HashMap<String, HashMap<Integer, Integer>> getRepeatingFloors() {
        return repeatingFloors;
    }

}
