package imp.loggingframework.strategies.formatter;

import imp.loggingframework.entities.LogMessage;

public interface LogFormatter {
    String format(LogMessage logMessage);
}
