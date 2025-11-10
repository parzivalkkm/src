// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggingEventVO.java

package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.Level;
import java.io.*;
import java.util.List;
import java.util.Map;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;

// Referenced classes of package ch.qos.logback.classic.spi:
//            ILoggingEvent, ThrowableProxyVO, LoggerContextVO, IThrowableProxy

public class LoggingEventVO
    implements ILoggingEvent, Serializable
{

    public LoggingEventVO()
    {
    }

    public static LoggingEventVO build(ILoggingEvent le)
    {
        LoggingEventVO ledo = new LoggingEventVO();
        ledo.loggerName = le.getLoggerName();
        ledo.loggerContextVO = le.getLoggerContextVO();
        ledo.threadName = le.getThreadName();
        ledo.level = le.getLevel();
        ledo.message = le.getMessage();
        ledo.argumentArray = le.getArgumentArray();
        ledo.markerList = le.getMarkerList();
        ledo.keyValuePairList = le.getKeyValuePairs();
        ledo.mdcPropertyMap = le.getMDCPropertyMap();
        ledo.timestamp = le.getTimeStamp();
        ledo.nanoseconds = le.getNanoseconds();
        ledo.sequenceNumber = le.getSequenceNumber();
        ledo.throwableProxy = ThrowableProxyVO.build(le.getThrowableProxy());
        if(le.hasCallerData())
            ledo.callerDataArray = le.getCallerData();
        return ledo;
    }

    public String getThreadName()
    {
        return threadName;
    }

    public LoggerContextVO getLoggerContextVO()
    {
        return loggerContextVO;
    }

    public String getLoggerName()
    {
        return loggerName;
    }

    public Level getLevel()
    {
        return level;
    }

    public String getMessage()
    {
        return message;
    }

    public String getFormattedMessage()
    {
        if(formattedMessage != null)
            return formattedMessage;
        if(argumentArray != null)
            formattedMessage = MessageFormatter.arrayFormat(message, argumentArray).getMessage();
        else
            formattedMessage = message;
        return formattedMessage;
    }

    public Object[] getArgumentArray()
    {
        return argumentArray;
    }

    public IThrowableProxy getThrowableProxy()
    {
        return throwableProxy;
    }

    public StackTraceElement[] getCallerData()
    {
        return callerDataArray;
    }

    public boolean hasCallerData()
    {
        return callerDataArray != null;
    }

    public List getMarkerList()
    {
        return markerList;
    }

    public long getTimeStamp()
    {
        return timestamp;
    }

    public int getNanoseconds()
    {
        return nanoseconds;
    }

    public long getSequenceNumber()
    {
        return sequenceNumber;
    }

    public long getContextBirthTime()
    {
        return loggerContextVO.getBirthTime();
    }

    public LoggerContextVO getContextLoggerRemoteView()
    {
        return loggerContextVO;
    }

    public Map getMDCPropertyMap()
    {
        return mdcPropertyMap;
    }

    public Map getMdc()
    {
        return mdcPropertyMap;
    }

    public List getKeyValuePairs()
    {
        return keyValuePairList;
    }

    public void prepareForDeferredProcessing()
    {
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.defaultWriteObject();
        out.writeInt(level.levelInt);
        if(argumentArray != null)
        {
            int len = argumentArray.length;
            out.writeInt(len);
            for(int i = 0; i < argumentArray.length; i++)
                if(argumentArray[i] != null)
                    out.writeObject(argumentArray[i].toString());
                else
                    out.writeObject("NULL_ARGUMENT_ARRAY_ELEMENT");

        } else
        {
            out.writeInt(-1);
        }
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        in.defaultReadObject();
        int levelInt = in.readInt();
        level = Level.toLevel(levelInt);
        int argArrayLen = in.readInt();
        if(argArrayLen != -1)
        {
            argumentArray = new String[argArrayLen];
            for(int i = 0; i < argArrayLen; i++)
            {
                Object val = in.readObject();
                if(!"NULL_ARGUMENT_ARRAY_ELEMENT".equals(val))
                    argumentArray[i] = val;
            }

        }
    }

    public int hashCode()
    {
        int prime = 31;
        long millis = getTimeStamp();
        int result = 1;
        result = 31 * result + (message != null ? message.hashCode() : 0);
        result = 31 * result + (threadName != null ? threadName.hashCode() : 0);
        result = 31 * result + (int)(millis ^ millis >>> 32);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        LoggingEventVO other = (LoggingEventVO)obj;
        if(message == null)
        {
            if(other.message != null)
                return false;
        } else
        if(!message.equals(other.message))
            return false;
        if(loggerName == null)
        {
            if(other.loggerName != null)
                return false;
        } else
        if(!loggerName.equals(other.loggerName))
            return false;
        if(threadName == null)
        {
            if(other.threadName != null)
                return false;
        } else
        if(!threadName.equals(other.threadName))
            return false;
        if(getTimeStamp() != other.getTimeStamp())
            return false;
        if(markerList == null)
        {
            if(other.markerList != null)
                return false;
        } else
        if(!markerList.equals(other.markerList))
            return false;
        if(mdcPropertyMap == null)
        {
            if(other.mdcPropertyMap != null)
                return false;
        } else
        if(!mdcPropertyMap.equals(other.mdcPropertyMap))
            return false;
        return true;
    }

    private static final long serialVersionUID = 0x5af38006fcec0a48L;
    private static final int NULL_ARGUMENT_ARRAY = -1;
    private static final String NULL_ARGUMENT_ARRAY_ELEMENT = "NULL_ARGUMENT_ARRAY_ELEMENT";
    private String threadName;
    private String loggerName;
    private LoggerContextVO loggerContextVO;
    private transient Level level;
    private String message;
    private transient String formattedMessage;
    private transient Object argumentArray[];
    private ThrowableProxyVO throwableProxy;
    private StackTraceElement callerDataArray[];
    private List markerList;
    private List keyValuePairList;
    private Map mdcPropertyMap;
    private long timestamp;
    private int nanoseconds;
    private long sequenceNumber;
}
