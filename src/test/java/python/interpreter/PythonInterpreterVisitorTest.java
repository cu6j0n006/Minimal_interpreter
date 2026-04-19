package python.interpreter;
import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import python.interpreter.util.PythonOriginalExecutor;
import python.interpreter.util.PythonTestedExecutor;

import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;


public class PythonInterpreterVisitorTest {

    @ParameterizedTest
    @Timeout(value = 5)
    @MethodSource("providesPythonFileNames")
    public void testPythonScriptInterpretation(String pythonScriptFileName) {
        try {
            String actualOutput = new PythonTestedExecutor().executeAndGetOutput(pythonScriptFileName,
                    new PythonInterpreterVisitor());
            String expectedOutput = new PythonOriginalExecutor().executeAndGetOutput(pythonScriptFileName);
            assertThat(actualOutput).isEqualTo(expectedOutput);
        }
        catch (IOException e) {
            fail("Exception during test: ", e);
        }
   }


   private static Stream<Arguments> providesPythonFileNames() throws IOException {
       var fileNames =  Files.newDirectoryStream(Path.of("src/test/resources"), "*.py");
       ArrayList<Path> result = new ArrayList<>();
       try (DirectoryStream<Path> stream = fileNames) {
           for (Path entry: stream) {
               result.add(entry);
           }
       } catch (DirectoryIteratorException ex) {
           throw ex.getCause();
       }
       return result.stream().map(path -> Arguments.of(path.getFileName().toString()));
   }
}
