package python.interpreter.value;
import python.interpreter.exception.BinaryOperationTypeException;

/**
 * Represents a value in the Python interpreter.
 */
public interface PythonValue {

    /**
     * Enum representing the possible types of Python values.
     */
    enum Type {
        /** Represents an integer value. */
        INTEGER,
        /** Represents a boolean value. */
        BOOLEAN,
        /** Represents a None value. */
        NONE
    }

    /**
     * Returns the type of this Python value.
     *
     * @return the type of this value
     */
    Type getType();

    /**
     * Returns a string representation of this Python value.
     *
     * @return the string representation of this value
     */
    @Override
    String toString();

    /**
     * Performs addition with another Python value.
     *
     * @param other the other Python value to add
     * @return the result of the addition
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    PythonValue plus(PythonValue other);

    /**
     * performs substraction with another python value
     *
     * @param other the other python value to add
     * @return the result of the subtraction
     *@throws BinaryOperationTypeException if the operation is not supported
     */
    PythonValue minus (PythonValue other);

    /**
     * performs multiplication with another python value
     *
     * @param other the other python value to add
     * @return the result of the multiplication
     *@throws BinaryOperationTypeException if the operation is not supported
     */
    PythonValue multiply (PythonValue other);

    /**
     * performs Euclidean division with another python value
     *
     * @param other the other python value to add
     * @return the result of the division
     *@throws BinaryOperationTypeException if the operation is not supported
     */
    PythonValue integerDivide (PythonValue other);

    PythonValue unaryOp ();


    /**
     * Compares this value with another to check if it is greater than the other.
     *
     * @param other the other Python value to compare with
     * @return true if this value is greater than the other, false otherwise
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    boolean isGreaterThan (PythonValue other);

    /**
     * Compares this value with another to check if it is Greater or equal than the other.
     *
     * @param other the other Python value to compare with
     * @return true if this value is greater or equal than the other, false otherwise
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    boolean isGreaterThanOrEqual (PythonValue other);

    /**
     * Compares this value with another to check if it is less or equal than the other.
     *
     * @param other the other Python value to compare with
     * @return true if this value is less or equal than the other, false otherwise
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    boolean isLessOrEqual (PythonValue other);

    /**
     * Compares this value with another to check if it is equal to other.
     *
     * @param other the other Python value to compare with
     * @return true if this value is equal to other, false otherwise
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    boolean isEquals (PythonValue other);


    PythonValue or (PythonValue other);
    PythonValue and (PythonValue other);


    /**
     * Compares this value with another to check if it is less than the other.
     *
     * @param other the other Python value to compare with
     * @return true if this value is less than the other, false otherwise
     * @throws BinaryOperationTypeException if the operation is not supported
     */
    boolean isLessThan(PythonValue other);

    /**
     * Determines whether this Python value evaluates to true.
     *
     * @return true if this value is considered true, false otherwise
     */
    boolean isTrue();




}
