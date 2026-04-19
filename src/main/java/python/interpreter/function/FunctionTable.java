package python.interpreter.function;

import python.interpreter.value.PythonValue;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;

public class FunctionTable {
    HashMap<String, PythonFunction> table = new HashMap<>();

    public FunctionTable() {
        addFunction(new PrintPythonFunction());
    }

    public Optional<PythonFunction> getFunction(String functionName) {
        return Optional.ofNullable(table.get(functionName));
    }



    public void addFunction(PythonFunction function) {
        table.put(function.getName(), function);
    }
}
