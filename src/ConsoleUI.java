import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class ConsoleUI {
    public Path toFile(String clientInput) {
        try {
            Path file=Paths.get(clientInput);
            if(!Files.exists(file) || !Files.isRegularFile(file)){
                System.out.println("Ошибка: файл по указанному пути не найден");
                return null;
            }
            return file;
        } catch(InvalidPathException e){
            System.out.println("Ошибка: Некорректный путь к файлу.");
            return null;
        }
    }
    public void menuLoop()  {
        ClientInput clientInput = new ClientInput();
        ResultPrinter resultPrinter=new ResultPrinter();
        while (true) {
            System.out.println("Введите путь к файлу (Ctrl + D для выхода)");

            String input=clientInput.readClientInput();
            if(input== null || input.equalsIgnoreCase("exit")){
                System.out.println("Работа программы завершена.");
                break;
            }
            Path file = toFile(input);
            if (file == null) continue;
            String fileName = file.getFileName().toString().toLowerCase();
            FileParser fileParser;
            ArrayList<Address> addresses = new ArrayList<>();
            long startTime = System.currentTimeMillis();
            try {
                if (fileName.endsWith(".csv")) {
                    fileParser = new CsvParser();
                    addresses = fileParser.parseFile(file);
                } else if (fileName.endsWith(".xml")) {
                    fileParser = new XmlParser();
                    addresses = fileParser.parseFile(file);
                }
                else {
                    System.out.println("Ошибка: поддерживаются только файлы формата .csv и .xml.");
                    continue;
                }
            } catch (Exception e){
                System.out.println("Ошибка парсинга файла.");
                continue;
            }
            DataAnalyzer dataAnalyzer=new DataAnalyzer(addresses);
            resultPrinter.printRepeatingAddresses(dataAnalyzer.getRepeatingAddresses());
            resultPrinter.printRepeatingFloors(dataAnalyzer.getRepeatingFloors());
            printExecutionTime(startTime);
        }
    }

    public void printExecutionTime(long startTime) {
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("Время обработки файла: " + duration + " мс");
    }

    public static void main(String[] args){
        new ConsoleUI().menuLoop();
    }
}
