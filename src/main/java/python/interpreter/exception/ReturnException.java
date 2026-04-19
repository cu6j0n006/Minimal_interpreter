package python.interpreter.exception;

import python.interpreter.value.PythonValue;

public class ReturnException extends RuntimeException {
    private PythonValue returnValue;
    public ReturnException(PythonValue returnValue) {
        this.returnValue = returnValue;
    }

    public PythonValue getReturnValue() {
      return returnValue;
    }

}
