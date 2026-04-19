package python.interpreter.value;

import python.interpreter.exception.BinaryOperationTypeException;

public class PythonBoolean implements PythonValue {
    boolean value;

    public PythonBoolean(boolean value) {
        this.value = value;
    }

    public boolean isValue() {
        return value;
    }

    @Override
    public Type getType() {
        return Type.BOOLEAN;
    }

    public PythonInteger convertToInteger() {
        return new PythonInteger(value ? 1 : 0);
    }

    @Override
    public PythonValue plus(PythonValue other) {
        if (other.getType() == Type.INTEGER) {
            return this.convertToInteger().plus(this);
        }
        if (other instanceof PythonBoolean pythonBoolean) {
            return this.convertToInteger().plus(pythonBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("+", this, other);
    }

    @Override
    public PythonValue minus(PythonValue other) {
        if (other.getType() == Type.INTEGER) {
            return this.convertToInteger().minus(this);
        }
        if (other instanceof PythonBoolean pythonBoolean) {
            return this.convertToInteger().multiply(pythonBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("-", this, other);
    }

    @Override
    public PythonValue multiply(PythonValue other) {
        if (other.getType() == Type.INTEGER) {
            return this.convertToInteger().multiply(this);
        }
        if (other instanceof PythonBoolean pythonBoolean) {
            return this.convertToInteger().multiply(pythonBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("*", this, other);
    }

    @Override
    public PythonValue integerDivide(PythonValue other) {
        if (other.getType() == Type.INTEGER) {
            return this.convertToInteger().integerDivide(this);
        }
        if (other instanceof PythonBoolean pythonBoolean) {
            return this.convertToInteger().integerDivide(pythonBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("//", this, other);
    }

    @Override
    public PythonValue unaryOp() {
        return new PythonBoolean(!value);
    }

    @Override
    public boolean isGreaterThan(PythonValue other) {
        return (this.value ? 1 : 0) > (other.isTrue() ? 1 : 0);
    }

    @Override
    public boolean isGreaterThanOrEqual(PythonValue other) {
        return (this.value ? 1 : 0) >= (other.isTrue() ? 1 : 0);
    }

    @Override
    public boolean isLessOrEqual(PythonValue other) {
        return (this.value ? 1 : 0) <= (other.isTrue() ? 1 : 0);

    }

    @Override
    public PythonValue or(PythonValue other) {
        return new PythonBoolean(this.value || other.isTrue());
    }

    @Override
    public PythonValue and(PythonValue other) {
        return new PythonBoolean(this.value && other.isTrue());
    }


    @Override
    public boolean isEquals(PythonValue other) {
        return (this.value ? 1 : 0) == (other.isTrue() ? 1 : 0);
    }


    @Override
    public boolean isLessThan(PythonValue other) {
        throw new BinaryOperationTypeException("<", this, other);
    }

    @Override
    public boolean isTrue() {
        return value;
    }

    @Override
    public String toString() {
        return value ? "True" : "False";
    }
}