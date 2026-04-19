package python.interpreter.function;

import python.interpreter.PythonInterpreterVisitor;
import python.interpreter.exception.IllegalNumberOfArguments;
import python.interpreter.value.PythonNone;
import python.interpreter.value.PythonValue;

import java.util.List;

public class PrintPythonFunction implements PythonFunction {

    @Override
    public PythonValue execute(PythonInterpreterVisitor interpreter, List<PythonValue> arguments) {
        if (arguments.size() != getExpectedNumberOfArguments()) {
            throw new IllegalNumberOfArguments(0, this, arguments.size());
        }
        System.out.println(arguments.getFirst());
        return PythonNone.NONE;
    }

    @Override
    public int getExpectedNumberOfArguments() {
        return 1;
    }

    @Override
    public String getName() {
        return "print";
    }
}
