package python.interpreter.value;

import python.interpreter.exception.BinaryOperationTypeException;
import python.interpreter.exception.UnaryOperationTypeException;

public class PythonNone implements PythonValue{

    public static final PythonNone NONE = new PythonNone();

    private PythonNone() {}

    @Override
    public Type getType() {
        return Type.NONE;
    }

    @Override
    public PythonValue plus(PythonValue other) {
        throw new BinaryOperationTypeException("+", this, other);
    }

    @Override
    public PythonValue minus(PythonValue other) {
        throw new BinaryOperationTypeException("-", this, other);

    }

    @Override
    public PythonValue multiply(PythonValue other) {
        throw new BinaryOperationTypeException("*", this, other);

    }

    @Override
    public PythonValue integerDivide(PythonValue other) {
        throw new BinaryOperationTypeException("+", this, other);
    }

    @Override
    public PythonValue unaryOp() {
        throw new UnaryOperationTypeException("-", this);
    }

    @Override
    public boolean isGreaterThan(PythonValue other) {
        throw new BinaryOperationTypeException(">", this, other);
    }

    @Override
    public boolean isGreaterThanOrEqual(PythonValue other) {
        throw new BinaryOperationTypeException(">=", this, other);

    }

    @Override
    public boolean isLessOrEqual(PythonValue other) {
        throw new BinaryOperationTypeException("<=", this, other);
    }

    @Override
    public PythonValue or(PythonValue other) {
        throw new BinaryOperationTypeException("or", this, other);
    }

    @Override
    public PythonValue and(PythonValue other) {
        throw new BinaryOperationTypeException("and", this, other);
    }

    @Override
    public boolean isEquals(PythonValue other) {
        throw new BinaryOperationTypeException("==", this, other);
    }

    @Override
    public boolean isLessThan(PythonValue other) {
        throw new BinaryOperationTypeException("<", this, other);
    }

    @Override
    public boolean isTrue() {
        return false;
    }

    @Override
    public String toString() {
        return "None";
    }
}
