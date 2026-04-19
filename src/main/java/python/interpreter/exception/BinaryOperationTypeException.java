package python.interpreter.exception;

import python.interpreter.value.PythonValue;

public class BinaryOperationTypeException extends ParserException {
    public BinaryOperationTypeException(String operation, PythonValue value1, PythonValue value2) {
        super(0, "TypeError: unsupported operand type(s) for " + operation + ": "  + value1.getType() + " and " + value2.getType());
    }
}
