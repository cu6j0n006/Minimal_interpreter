package python.interpreter.function;

import python.PythonParser;
import python.interpreter.PythonInterpreterVisitor;
import python.interpreter.exception.ReturnException;
import python.interpreter.value.PythonNone;
import python.interpreter.value.PythonValue;
import python.interpreter.value.VariableTable;

import java.util.List;

public class NonNativeFunction implements PythonFunction{
    private final String nameFunction;
    List<String> args;
    PythonParser.BlockContext block;

    public NonNativeFunction(String nameFunction, List<String> args, PythonParser.BlockContext block) {
        this.nameFunction = nameFunction;
        this.args = args;
        this.block = block;
    }


    @Override
    public int getExpectedNumberOfArguments() {
        return args.size();
    }

    @Override
    public PythonValue execute(PythonInterpreterVisitor interpreter, List<PythonValue> arguments) {
        VariableTable variableTable = interpreter.getVariableTable();

        if (arguments.size() != getExpectedNumberOfArguments()) {
            throw new IllegalArgumentException("arguments that were passed in the function are different");
        }

        variableTable.pushLocalEnvironment();
        PythonValue returnValue = PythonNone.NONE;
        try {
            for (int i = 0; i < arguments.size(); i++) {
                variableTable.assignVariable(args.get(i), arguments.get(i));
            }
            block.accept(interpreter);
        } catch (ReturnException e) {
            returnValue = e.getReturnValue();
        }
        variableTable.popLocalEnvironment();
        return returnValue;
    }

    @Override
    public String getName() {
        return nameFunction;
    }
}
