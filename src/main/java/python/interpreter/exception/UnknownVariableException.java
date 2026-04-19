package python.interpreter.exception;

public class UnknownVariableException extends ParserException {
    public UnknownVariableException(int line, String variableName) {
        super(line, "Unknown variable " + variableName);
    }
}
