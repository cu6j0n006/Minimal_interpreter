package python.interpreter.exception;

import python.interpreter.function.PythonFunction;

public class IllegalNumberOfArguments extends ParserException {
    public IllegalNumberOfArguments(int line, PythonFunction function, int actualNumberOfArguments) {
        super(line, "function " + function.getName() + " expected " + function.getExpectedNumberOfArguments() + " argument(s) but received " + actualNumberOfArguments + " argument(s)");
    }
}
