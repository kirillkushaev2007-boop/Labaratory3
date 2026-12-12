import java.nio.file.Path;
import java.util.ArrayList;

public interface FileParser {

    ArrayList<Address> parseFile(Path file) throws Exception;
}
