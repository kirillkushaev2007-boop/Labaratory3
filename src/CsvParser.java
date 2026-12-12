import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class CsvParser implements FileParser {
    @Override
    public ArrayList<Address> parseFile(Path file) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            reader.readLine();
            String line;
            ArrayList<Address> addressesList = new ArrayList<Address>();
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] words = line.split(";");
                if (words.length < 4) continue;
                for (int i = 0; i < words.length; i++) {
                    words[i] = words[i].replace("\"", "");
                    words[i] = words[i].strip();
                }
                String city = words[0];
                String street = words[1];
                int house = Integer.parseInt(words[2]);
                int floor = Integer.parseInt(words[3]);
                Address address = new Address(city, street, house, floor);
                addressesList.add(address);
            }
            return addressesList;
        }
    }
}
