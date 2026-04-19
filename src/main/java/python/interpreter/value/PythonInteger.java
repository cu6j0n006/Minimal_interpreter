package python.interpreter.value;

import python.interpreter.exception.BinaryOperationTypeException;

import java.math.BigInteger;

public class PythonInteger implements PythonValue {
    BigInteger value;

    public PythonInteger(String literal) {
        this.value = new BigInteger(literal);
    }

    public PythonInteger(BigInteger value) {
        this.value = value;
    }

    public PythonInteger(int value) {
        this.value = BigInteger.valueOf(value);
    }

    @Override
    public Type getType() {
        return Type.INTEGER;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public PythonValue plus(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return new PythonInteger(otherInteger.value.add(this.value));
        }
        if (other instanceof PythonBoolean otherBoolean) {
            return plus(otherBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("+", this, other);
    }

    @Override
    public PythonValue minus(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return new PythonInteger(otherInteger.value.subtract(this.value));
        }
        if (other instanceof PythonBoolean otherBoolean) {
            return minus(otherBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("-", this, other);
    }

    @Override
    public PythonValue multiply(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return new PythonInteger(otherInteger.value.multiply(this.value));
        }
        if (other instanceof PythonBoolean otherBoolean) {
            return multiply(otherBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("*", this, other);
    }



    @Override
    public PythonValue integerDivide(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            if (otherInteger.value.equals(BigInteger.ZERO)) {
                throw new ArithmeticException("cannot divide by zero");
            }
            return new PythonInteger(this.value.divide(otherInteger.value));
        }
        if (other instanceof PythonBoolean otherBoolean) {
            return integerDivide(otherBoolean.convertToInteger());
        }
        throw new BinaryOperationTypeException("//", this, other);
    }

    @Override
    public PythonValue unaryOp() {
        return new PythonInteger((this.value.negate()));
    }

    @Override
    public boolean isGreaterThan(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return value.compareTo(otherInteger.value) > 0;
        }
        throw new BinaryOperationTypeException(">", this, other);
    }

    @Override
    public boolean isGreaterThanOrEqual(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return this.value.compareTo(otherInteger.value) >= 0;
        }
        throw new BinaryOperationTypeException(">=", this, other);
    }

    @Override
    public boolean isLessOrEqual(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return this.value.compareTo(otherInteger.value) <= 0;
        }
        throw new BinaryOperationTypeException("<=", this, other);
    }

    @Override
    public PythonValue and(PythonValue other) {
        if (this.isTrue()) {
            return other;
        } else {
            return this;
        }
    }

    @Override
    public PythonValue or(PythonValue other) {
        if (this.isTrue()) {
            return this;
        } else {
            return other;
        }
    }

    @Override
    public boolean isEquals(PythonValue other) {
        if (other instanceof PythonInteger otherInteger) {
            return this.value.compareTo(otherInteger.value) == 0;
        }
        throw new BinaryOperationTypeException("==", this, other);
    }

    @Override
    public boolean isLessThan(PythonValue other) {
         if (other instanceof PythonInteger) {
             return this.value.compareTo(((PythonInteger) other).value) < 0;
         }
         throw new BinaryOperationTypeException("<", this, other);
    }

    @Override
    public boolean isTrue() {
        return this.value.compareTo(BigInteger.ZERO) != 0;
    }
}
