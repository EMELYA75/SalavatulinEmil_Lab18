public class Task_2 {
    public static void main(final String[] args) {
        final UserInputException userInputException = new UserInputException("Ошибка ввода!");
        System.out.println(userInputException.getMessage());
    }
}

class UserInputException extends Exception {

    public UserInputException() {
        super();
    }

    public UserInputException(String inputString) {
        super(inputString);
    }
}
