package python.interpreter.exception;

import python.interpreter.value.PythonValue;

public class UnaryOperationTypeException extends ParserException {
    public UnaryOperationTypeException(String operation, PythonValue value) {
        super(0, "operation " + operation + " not permitted on "  + value.getType());
    }
}
