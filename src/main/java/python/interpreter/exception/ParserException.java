package python.interpreter.exception;

public class ParserException extends RuntimeException {
    private int line;
    private final String error;

    public ParserException(int line, String errorParserMessage) {
        this.line = line;
        this.error = errorParserMessage;
    }

    public void setLine(int line) {
        this.line = line;
    }

    private String getLineNumber(){
        if(line < 0){
            return "unknown";
        }
        return Integer.toString(line);
    }

    @Override
    public String getMessage() {
        return "Line " + getLineNumber() + ": " + error;
    }
}
