package python.interpreter;

import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.TokenStream;
import python.PythonLexer;
import python.PythonParser;

import java.util.Arrays;
import java.util.Objects;

public class MainPython {
    public static void main(String[] args) {
        try {
            CharStream stream = CharStreams
                    .fromStream(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("if.py")));
            PythonLexer lexer = new PythonLexer(stream);
            TokenStream tokenStream = new CommonTokenStream(lexer);
            PythonParser parser = new PythonParser(tokenStream);
            var tree = parser.file_input();
            PythonInterpreterVisitor pythonInterpreterVisitor = new PythonInterpreterVisitor();
            tree.accept(pythonInterpreterVisitor);
            TreeViewer viewer = new TreeViewer(Arrays.asList(parser.getRuleNames()), tree);
            viewer.open();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
