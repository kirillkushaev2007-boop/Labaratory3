```mermaid
  classDiagram
  %% Обработка ввода клиента
  class ClientInput{
    -Scanner scanner
    +String readClientInput()
  }
  %% Класс для хранения данных с одной строки
  class Address{
    -String city
    -String street
    -int house
    -int floor
  }
  %% Интерфейс для парсинга файлов
  class FileParser{
    <<interface>>
    +ArrayList~Address~ parseFile(Path file)
  }
  %% Класс для парсинга CSV файлов
  class CsvParser{
    +ArrayList~Address~ parseFile(Path file)
  }
  %% Класс для парсинга XML файлов
  class XmlParser{
    +ArrayList~Address~ parseFile(Path file)
  }
  %% Класс для ответа на вопросы по лабе (связан с анализом файла)
  class DataAnalyzer{
    -HashMap~Address, Integer~ repeatingAddresses
    -HashMap~String, HashMap ~Integer, Integer~ ~ repeatingFloors
    
    + HashMap~String, Integer~ getRepeatingAddresses()
    %% Возвращает данные в формате строка-число повторений
    + HashMap~String, HashMap~Integer, Integer~~ getRepeatingFloors()
    %% Возвращает данные в формате Номер этажа - количество повторений
  }
  
  %% Выводит требуемые данные по файлу
  class ResultPrinter{
    +void printRepeatingAddresses(HashMap~String, Integer~)
    +void printRepeatingFloors(HashMap~String, HashMap~Integer, Integer~~)
  }

  %% Отображает меню для пользователя
  class ConsoleUI{
    +Path toFile(String clientInput)
    +void printExecutionTime(long timeMs)    
    +void menuLoop()
    +static void main(String args[])
  }

  
  CsvParser ..|> FileParser
  XmlParser ..|> FileParser
  FileParser ..> Address
  DataAnalyzer..> Address
  ConsoleUI ..> ClientInput
  ConsoleUI..> FileParser
  ConsoleUI..> DataAnalyzer
  ConsoleUI..> ResultPrinter
```
