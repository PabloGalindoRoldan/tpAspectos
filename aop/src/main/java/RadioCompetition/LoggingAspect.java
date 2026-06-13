package RadioCompetition;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
public class LoggingAspect {

    @Before("@annotation(RadioCompetition.Log)")
    public void logMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        String params;

        if (args == null || args.length == 0) {
            params = "sin parametros";
        } else {
            params = String.join("|", java.util.stream.Stream.of(args)
                    .map(String::valueOf)
                    .toArray(String[]::new));
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"));
        String logEntry = String.format("\"%s\", \"%s\", \"%s\"", methodName, params, timestamp);

        try (PrintWriter out = new PrintWriter(new FileWriter("log.txt", true))) {
            out.println(logEntry);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}