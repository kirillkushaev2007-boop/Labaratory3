import java.util.HashMap;
import java.util.Map;

public class ResultPrinter {
    public void printRepeatingAddresses(HashMap<Address, Integer> repeatingAddresses) {
        System.out.println("ДУБЛИРУЮЩИЕСЯ СТРОКИ:");
        for (HashMap.Entry<Address, Integer> address : repeatingAddresses.entrySet()) {
            if (address.getValue() > 1) {
                Address key = address.getKey();
                String city = key.getCity();
                String street = key.getStreet();
                Integer house = key.getHouse();
                Integer floor = key.getFloor();
                System.out.println("City: " + city + "|" + "street: " + street + "|"
                        + "house: " + house + "|" + "floor: " + floor);
                System.out.println("Repeat: " + address.getValue());
            }
        }
    }

    public void printRepeatingFloors(HashMap<String, HashMap<Integer, Integer>> repeatingFloors) {
        System.out.println("СТАТИСТИКА 1-5-ЭТАЖНЫХ ЗДАНИЙ ПО ГОРОДАМ:");
        for (HashMap.Entry<String, HashMap<Integer, Integer>> cities : repeatingFloors.entrySet()) {
            String city = cities.getKey();
            System.out.println("CITY:" + city);
            for (HashMap.Entry<Integer, Integer> floors : repeatingFloors.get(city).entrySet()) {
                System.out.println("floor: " + floors.getKey() + ";" + "repeat: " + floors.getValue());
            }
        }
    }
}
