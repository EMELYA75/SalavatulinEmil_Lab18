package Task_5.validators;

import Task_5.exceptions.ValidateException;

public interface Validator {
    void validate(String value) throws ValidateException;
}
