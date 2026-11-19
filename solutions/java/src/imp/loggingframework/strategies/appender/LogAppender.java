package imp.loggingframework.strategies.appender;

import imp.loggingframework.entities.LogMessage;
import imp.loggingframework.strategies.formatter.LogFormatter;

public interface LogAppender {
    void append(LogMessage logMessage);
    void close();
    LogFormatter getFormatter();
    void setFormatter(LogFormatter formatter);
}
