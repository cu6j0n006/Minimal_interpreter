package python.interpreter.exception;

public class UnknownFunctionException extends ParserException {
    public UnknownFunctionException(int line, String functionName) {
        super(line, "unknown function " + functionName);
    }
}
