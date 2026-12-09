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
    +List<Address> parseFile(Path file)
  }
  %% Класс для парсинга CSV файлов
  class CsvParser{
    +List<Address> parseFile(Path file)
  }
  %% Класс для парсинга XML файлов
  class XmlParser{
    +List<Address> parseFile(Path file)
  }
  %% Класс для ответа на вопросы по лабе (связан с анализом файла)
  class DataAnalyzer{
  }
  CsvParser ..|> FileParser
  XmlParser ..|> FileParser
  FileParser ..> Address
  
```
