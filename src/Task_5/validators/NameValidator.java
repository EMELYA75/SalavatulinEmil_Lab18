package Task_5.validators;

import Task_5.exceptions.ValidateException;
import Task_5.exceptions.ValidateNameException;

public class NameValidator implements Validator{
// допишите код класса
    @Override
    public void validate(String value) throws ValidateException {
        if (value.isBlank())
            throw new ValidateNameException("«Имя не должно быть пустым»");
    }
}