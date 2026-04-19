package python.interpreter.value;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;

public class VariableTable {
    Map<String, PythonValue> globalVariables = new HashMap<>();
    Stack<Map<String, PythonValue>> localVariables = new Stack<>();

    public void assignVariable(String variableName, PythonValue value) {
        if (!localVariables.isEmpty()) {
            Map<String, PythonValue> map = localVariables.peek();
            map.put(variableName, value);
        } else {
            globalVariables.put(variableName, value);
        }
    }

    public void pushLocalEnvironment(){
        Map<String, PythonValue> variables = new HashMap<>();
        localVariables.push(variables);
    }

    public void popLocalEnvironment(){
        localVariables.pop();
    }


    public Optional<PythonValue> getVariableValue(String variableName) {
        PythonValue value = globalVariables.get(variableName);
        if (!localVariables.isEmpty() && localVariables.peek().containsKey(variableName)) {
            return Optional.of(localVariables.peek().get(variableName));
        }
        return (value == null ) ? Optional.empty() : Optional.of(value);
    }
}
