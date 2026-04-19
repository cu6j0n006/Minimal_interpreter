package python.interpreter.function;

import python.interpreter.PythonInterpreterVisitor;
import python.interpreter.value.PythonValue;

import java.util.List;

/**
 * Represents a function in the Python interpreter.
 */
public interface PythonFunction {
    /**
     * Returns the expected number of arguments for this function.
     *
     * @return the number of expected arguments
     */
    int getExpectedNumberOfArguments();

    /**
     * Executes the function with the given interpreter and arguments.
     *
     * @param interpreter the interpreter executing the function
     * @param arguments the list of arguments passed to the function
     * @return the result of executing the function
     * @throws IllegalArgumentException if the number of arguments is incorrect
     */
    PythonValue execute(PythonInterpreterVisitor interpreter, List<PythonValue> arguments);

    /**
     * Returns the name of this function.
     *
     * @return the function name
     */
    String getName();
}
