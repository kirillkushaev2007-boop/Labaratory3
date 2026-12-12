import java.util.Scanner;

public class ClientInput {
    private Scanner scanner = new Scanner(System.in);

    public String readClientInput() {
        if (!scanner.hasNextLine())
            return null;
        String clientInput = scanner.nextLine();
        clientInput = clientInput.strip();
        return clientInput;
    }
}
