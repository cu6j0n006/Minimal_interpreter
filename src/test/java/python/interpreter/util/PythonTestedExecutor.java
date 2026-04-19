package python.interpreter.util;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStream;
import python.PythonLexer;
import python.PythonParser;
import python.interpreter.PythonInterpreterVisitor;

import java.io.IOException;
import java.util.Objects;

public class PythonTestedExecutor {
    public String executeAndGetOutput(String pythonScriptFileName, PythonInterpreterVisitor pythonInterpreterVisitor)
            throws IOException {
        CharStream stream = CharStreams
                .fromStream(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(pythonScriptFileName)));

        PythonLexer lexer = new PythonLexer(stream);
        TokenStream tokenStream = new CommonTokenStream(lexer);
        PythonParser parser = new PythonParser(tokenStream);
        var tree = parser.file_input();

        StandardOutputSandbox sandbox = new StandardOutputSandbox(()->tree.accept(pythonInterpreterVisitor));
        sandbox.run();
        return sandbox.getProducedOutput();
    }
}
