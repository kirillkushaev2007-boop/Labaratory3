import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.ArrayList;

public class XmlParser implements FileParser {

    @Override
    public ArrayList<Address> parseFile(Path file) throws Exception {
        ArrayList<Address> addressesList = new ArrayList<>();

        // Загружаем XML-документ и достаём сразу все теги <item>
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file.toFile());
        NodeList items = doc.getElementsByTagName("item");

        // Проходим обычным циклом по всем найденным тегам
        for (int i = 0; i < items.getLength(); i++) {
            Element item = (Element) items.item(i);

            String city = item.getAttribute("city");
            String street = item.getAttribute("street");
            int house = Integer.parseInt(item.getAttribute("house"));
            int floor = Integer.parseInt(item.getAttribute("floor"));

            addressesList.add(new Address(city, street, house, floor));
        }

        return addressesList;
    }
}
