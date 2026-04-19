parser grammar PythonParser;

@header {
package python;
}

options { tokenVocab=PythonLexer; }


file_input
    : (NEWLINE | statement)* EOF
    ;

statement
    : simple_statement NEWLINE # simpleStatement
    | WHILE expression COLON block # whileStatement
    | IF expression COLON block ((ELIF expression COLON block)*)? (ELSE COLON block)? # ifElif
    | RETURN expression # return
    | BREAK NEWLINE # break
    | CONTINUE NEWLINE# continue
    | DEF NAME OPEN_PAREN (NAME (COMMA NAME)*)? CLOSE_PAREN COLON block # defineFunction
    ;

simple_statement:
    expression # expressionStatement
    | NAME ASSIGN expression # assignment
    ;

block
    : NEWLINE INDENT statement+ DEDENT # listBlock
    ;

expression
    :
    NAME # variable
    | NUMBER # literalNumber
    | TRUE # true
    | FALSE # false
    | NONE # none
    | expression ADD expression # addition
    | expression MINUS expression # subtraction
    | expression STAR expression # multiplication
    | expression IDIV expression # integerDivision
    | NAME OPEN_PAREN expression (COMMA expression)* CLOSE_PAREN # functionCallWithArguments
    | NAME OPEN_PAREN CLOSE_PAREN  # functionCallWithoutArgument
    | MINUS expression # unaryOP
    | expression LESS_THAN expression # lessThan
    | expression AND expression # and
    | expression OR expression # or
    | expression LT_EQ expression # lessOrEqual
    | expression GT_EQ expression # greaterOrEqual
    | expression GREATER_THAN expression # greaterThan
    | expression EQUALS  expression # equals
    | OPEN_PAREN expression CLOSE_PAREN # betweenParenthesesExpression
    | NOT expression # not
    ;

