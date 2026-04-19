package python.interpreter;

import org.antlr.v4.runtime.tree.TerminalNode;
import python.PythonParser;
import python.PythonParserBaseVisitor;
import python.interpreter.exception.*;
import python.interpreter.function.FunctionTable;
import python.interpreter.function.NonNativeFunction;
import python.interpreter.function.PythonFunction;
import python.interpreter.value.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PythonInterpreterVisitor extends PythonParserBaseVisitor<PythonValue> {
    private final VariableTable variableTable = new VariableTable();
    private final FunctionTable functionTable = new FunctionTable();

    public VariableTable getVariableTable() {
        return variableTable;
    }
    @Override
    public PythonValue visitFile_input(PythonParser.File_inputContext ctx) {
        for (var node : ctx.statement()) {
            node.accept(this);
        }
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitSimpleStatement(PythonParser.SimpleStatementContext ctx) {
        return ctx.simple_statement().accept(this);
    }

    @Override
    public PythonValue visitWhileStatement(PythonParser.WhileStatementContext ctx) {
        var conditionNode = ctx.expression();
        while (conditionNode.accept(this).isTrue()) {
            ctx.block().accept(this);
        }
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitBreak (PythonParser.BreakContext ctx){
        throw new BreakException("Break");
    }

    @Override
    public PythonValue visitContinue (PythonParser.ContinueContext ctx){
        throw new ContinueException("Continue");
    }

    @Override
    public PythonValue visitReturn(PythonParser.ReturnContext ctx) {
        PythonValue returnValue;
        if (ctx.expression() != null){
            returnValue = ctx.expression().accept(this);
        } else {
            returnValue = PythonNone.NONE;
        }
        throw new ReturnException(returnValue);
    }

    @Override
    public PythonValue visitIfElif(PythonParser.IfElifContext ctx) {
        int expressionSize = ctx.expression().size();
        for (int i  = 0; i < expressionSize; i++) {
            if (ctx.expression(i).accept(this).isTrue()) {
                ctx.block(i).accept(this);
                return PythonNone.NONE;
            }
        }
        if (ctx.block().size() > expressionSize) {
            ctx.block(expressionSize).accept(this);
        }
        return PythonNone.NONE;
    }


    @Override
    public PythonValue visitExpressionStatement(PythonParser.ExpressionStatementContext ctx) {
        return ctx.expression().accept(this);
    }

    @Override
    public PythonValue visitFunctionCallWithoutArgument(PythonParser.FunctionCallWithoutArgumentContext ctx) {
        int line = ctx.start.getLine();
        PythonFunction function = getPythonFunction(ctx.NAME(), line);
        List<PythonValue> arguments = List.of();
        return executeFunction(function, arguments, line);
    }

    private PythonValue executeFunction(PythonFunction function, List<PythonValue> arguments, int line) {
        try {
            return function.execute(this, arguments);
        } catch (IllegalNumberOfArguments e) {
            e.setLine(line);
            throw e;
        }
    }

    private PythonFunction getPythonFunction(TerminalNode functionNode, int line) {
        String functionName = functionNode.getText();
        Optional<PythonFunction> function = functionTable.getFunction(functionName);
        if (function.isEmpty()) {
            throw new UnknownFunctionException(line, functionName);
        }
        return function.get();
    }

    @Override
    public PythonValue visitFunctionCallWithArguments(PythonParser.FunctionCallWithArgumentsContext ctx) {
        int line = ctx.start.getLine();
        PythonFunction function = getPythonFunction(ctx.NAME(), line);
        List<PythonValue> arguments = getArguments(ctx);
        return executeFunction(function, arguments, line);
    }

    private List<PythonValue> getArguments(PythonParser.FunctionCallWithArgumentsContext ctx) {
        List<PythonValue> arguments = new ArrayList<>();
        for(var argumentNode : ctx.expression())
            arguments.add(argumentNode.accept(this));
        return arguments;
    }

    @Override
    public PythonValue visitDefineFunction(PythonParser.DefineFunctionContext ctx){
        String nameFunction = ctx.NAME(0).getText();
        List<String> params = new ArrayList<>();
        for (int i = 1; i < ctx.NAME().size(); i++) {
            params.add(ctx.NAME(i).getText());
        }
        //System.out.println("params : " +params);
        NonNativeFunction function = new NonNativeFunction(nameFunction, params, ctx.block());
        functionTable.addFunction(function);
        //System.out.println("added function : " + nameFunction + " to function table ");
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitAssignment(PythonParser.AssignmentContext ctx) {
        String variableName = ctx.NAME().getText();
        PythonValue value = ctx.expression().accept(this);
        variableTable.assignVariable(variableName, value);
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitListBlock(PythonParser.ListBlockContext ctx) {
        for (var statement : ctx.statement()) {
            statement.accept(this);
        }
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitLessThan(PythonParser.LessThanContext ctx) {
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return new PythonBoolean(value1.isLessThan(value2));
    }

    @Override
    public PythonValue visitLiteralNumber(PythonParser.LiteralNumberContext ctx) {
        String literalText = ctx.NUMBER().getText();
        return new PythonInteger(literalText);
    }

    @Override
    public PythonValue visitVariable(PythonParser.VariableContext ctx) {
        String variableName = ctx.NAME().getText();
        Optional<PythonValue> value = variableTable.getVariableValue(variableName);
        if (value.isPresent()) {
            return value.get();
        }
        throw new UnknownVariableException(ctx.start.getLine(), variableName);
    }

    @Override
    public PythonValue visitAddition(PythonParser.AdditionContext ctx) {
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return value1.plus(value2);
    }

    @Override
    public PythonValue visitSubtraction(PythonParser.SubtractionContext ctx) {
        PythonValue value1 = ctx.expression(1).accept(this);
        PythonValue value2 = ctx.expression(0).accept(this);
        return value1.minus(value2);
    }

    @Override
    public PythonValue visitMultiplication(PythonParser.MultiplicationContext ctx) {
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return value1.multiply(value2);
    }

    @Override
    public PythonValue visitIntegerDivision(PythonParser.IntegerDivisionContext ctx) {
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return value1.integerDivide(value2);
    }

    @Override
    public PythonValue visitUnaryOP(PythonParser.UnaryOPContext ctx){
        PythonValue value  = ctx.expression().accept(this);
        return value.unaryOp();
    }

    @Override
    public PythonValue visitGreaterThan(PythonParser.GreaterThanContext ctx ){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return new  PythonBoolean(value1.isGreaterThan(value2));
    }

    @Override
    public PythonValue visitGreaterOrEqual(PythonParser.GreaterOrEqualContext ctx ){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return new PythonBoolean(value1.isGreaterThanOrEqual(value2));
    }

    @Override
    public PythonValue visitLessOrEqual(PythonParser.LessOrEqualContext ctx ){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return new PythonBoolean(value1.isLessOrEqual(value2));
    }


    @Override
    public PythonValue visitBetweenParenthesesExpression(PythonParser.BetweenParenthesesExpressionContext ctx) {
        return ctx.expression().accept(this);
    }

    @Override
    public PythonValue visitOr (PythonParser.OrContext ctx){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return value1.or(value2);
    }

    @Override
    public PythonValue visitAnd (PythonParser.AndContext ctx){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return  value1.and(value2);
    }

    @Override
    public PythonValue visitEquals (PythonParser.EqualsContext ctx){
        PythonValue value1 = ctx.expression(0).accept(this);
        PythonValue value2 = ctx.expression(1).accept(this);
        return new PythonBoolean(value1.equals(value2));
    }

    @Override
    public PythonValue visitTrue(PythonParser.TrueContext ctx) {
        return new PythonBoolean(true);
    }

    @Override
    public PythonValue visitFalse(PythonParser.FalseContext ctx) {
        return new PythonBoolean(false);
    }

    @Override
    public PythonValue visitNone(PythonParser.NoneContext ctx) {
        return PythonNone.NONE;
    }

    @Override
    public PythonValue visitNot(PythonParser.NotContext ctx) {
        return new PythonBoolean(!ctx.expression().accept(this).isTrue());
    }
}
