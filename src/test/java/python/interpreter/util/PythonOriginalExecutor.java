package python.interpreter.util;
import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecutor;
import org.apache.commons.exec.PumpStreamHandler;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class PythonOriginalExecutor {

    public String executeAndGetOutput(String pythonScriptFileName) throws IOException{
        String line = "python3 src/test/resources/" + pythonScriptFileName;
        CommandLine cmdLine = CommandLine.parse(line);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PumpStreamHandler streamHandler = new PumpStreamHandler(outputStream);

        DefaultExecutor executor = DefaultExecutor.builder().get();
        executor.setStreamHandler(streamHandler);

        executor.execute(cmdLine);
        return outputStream.toString();
    }

}
