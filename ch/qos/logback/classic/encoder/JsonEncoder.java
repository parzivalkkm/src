// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonEncoder.java

package ch.qos.logback.classic.encoder;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.*;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.encoder.EncoderBase;
import ch.qos.logback.core.encoder.JsonEscapeUtil;
import ch.qos.logback.core.model.ModelConstants;
import java.util.*;
import org.slf4j.event.KeyValuePair;

public class JsonEncoder extends EncoderBase
{

    public JsonEncoder()
    {
    }

    public byte[] headerBytes()
    {
        return EMPTY_BYTES;
    }

    public byte[] encode(ILoggingEvent event)
    {
        int initialCapacity = event.getThrowableProxy() != null ? DEFAULT_SIZE_WITH_THROWABLE : DEFAULT_SIZE;
        StringBuilder sb = new StringBuilder(initialCapacity);
        sb.append('{');
        appenderMemberWithLongValue(sb, "sequenceNumber", event.getSequenceNumber());
        sb.append(',');
        appenderMemberWithLongValue(sb, "timestamp", event.getTimeStamp());
        sb.append(',');
        appenderMemberWithLongValue(sb, "nanoseconds", event.getNanoseconds());
        sb.append(',');
        String levelStr = event.getLevel() == null ? "null" : event.getLevel().levelStr;
        appenderMember(sb, "level", levelStr);
        sb.append(',');
        appenderMember(sb, "threadName", jsonEscape(event.getThreadName()));
        sb.append(',');
        appenderMember(sb, "loggerName", event.getLoggerName());
        sb.append(',');
        appendLoggerContext(sb, event.getLoggerContextVO());
        sb.append(',');
        appendMarkers(sb, event);
        appendMDC(sb, event);
        appendKeyValuePairs(sb, event);
        appenderMember(sb, "message", jsonEscape(event.getMessage()));
        sb.append(',');
        appendArgumentArray(sb, event);
        appendThrowableProxy(sb, "throwable", event.getThrowableProxy());
        sb.append('}');
        sb.append('\n');
        return sb.toString().getBytes(CoreConstants.UTF_8_CHARSET);
    }

    private void appendLoggerContext(StringBuilder sb, LoggerContextVO loggerContextVO)
    {
        sb.append('"').append("context").append("\":");
        if(loggerContextVO == null)
        {
            sb.append("null");
            return;
        } else
        {
            sb.append('{');
            appenderMember(sb, "name", nullSafeStr(loggerContextVO.getName()));
            sb.append(',');
            appenderMemberWithLongValue(sb, "birthdate", loggerContextVO.getBirthTime());
            sb.append(',');
            appendMap(sb, "properties", loggerContextVO.getPropertyMap());
            sb.append('}');
            return;
        }
    }

    private void appendMap(StringBuilder sb, String attrName, Map map)
    {
        sb.append('"').append(attrName).append("\":");
        if(map == null)
        {
            sb.append("null");
            return;
        }
        sb.append('{');
        boolean addComma = false;
        Set entries = map.entrySet();
        java.util.Map.Entry entry;
        for(Iterator iterator = entries.iterator(); iterator.hasNext(); appenderMember(sb, jsonEscapedToString(entry.getKey()), jsonEscapedToString(entry.getValue())))
        {
            entry = (java.util.Map.Entry)iterator.next();
            if(addComma)
                sb.append(',');
            addComma = true;
        }

        sb.append('}');
    }

    private void appendThrowableProxy(StringBuilder sb, String attributeName, IThrowableProxy itp)
    {
        if(attributeName != null)
        {
            sb.append('"').append(attributeName).append("\":");
            if(itp == null)
            {
                sb.append("null");
                return;
            }
        }
        sb.append('{');
        appenderMember(sb, "className", nullSafeStr(itp.getClassName()));
        sb.append(',');
        appenderMember(sb, "message", jsonEscape(itp.getMessage()));
        if(itp.isCyclic())
        {
            sb.append(',');
            appenderMember(sb, "cyclic", jsonEscape("true"));
        }
        sb.append(',');
        appendSTEPArray(sb, itp.getStackTraceElementProxyArray(), itp.getCommonFrames());
        if(itp.getCommonFrames() != 0)
        {
            sb.append(',');
            appenderMemberWithIntValue(sb, "commonFramesCount", itp.getCommonFrames());
        }
        IThrowableProxy cause = itp.getCause();
        if(cause != null)
        {
            sb.append(',');
            appendThrowableProxy(sb, "cause", cause);
        }
        IThrowableProxy suppressedArray[] = itp.getSuppressed();
        if(suppressedArray != null && suppressedArray.length != 0)
        {
            sb.append(',');
            sb.append('"').append("suppressed").append("\":");
            sb.append('[');
            boolean first = true;
            IThrowableProxy aithrowableproxy[] = suppressedArray;
            int i = aithrowableproxy.length;
            for(int j = 0; j < i; j++)
            {
                IThrowableProxy suppressedITP = aithrowableproxy[j];
                if(first)
                    first = false;
                else
                    sb.append(',');
                appendThrowableProxy(sb, null, suppressedITP);
            }

            sb.append(']');
        }
        sb.append('}');
    }

    private void appendSTEPArray(StringBuilder sb, StackTraceElementProxy stepArray[], int commonFrames)
    {
        sb.append('"').append("stepArray").append("\":").append('[');
        int len = stepArray == null ? 0 : stepArray.length;
        if(commonFrames >= len)
            commonFrames = 0;
        for(int i = 0; i < len - commonFrames; i++)
        {
            if(i != 0)
                sb.append(',');
            StackTraceElementProxy step = stepArray[i];
            sb.append('{');
            StackTraceElement ste = step.getStackTraceElement();
            appenderMember(sb, "className", nullSafeStr(ste.getClassName()));
            sb.append(',');
            appenderMember(sb, "methodName", nullSafeStr(ste.getMethodName()));
            sb.append(',');
            appenderMember(sb, "fileName", nullSafeStr(ste.getFileName()));
            sb.append(',');
            appenderMemberWithIntValue(sb, "lineNumber", ste.getLineNumber());
            sb.append('}');
        }

        sb.append(']');
    }

    private void appenderMember(StringBuilder sb, String key, String value)
    {
        sb.append('"').append(key).append("\":").append('"').append(value).append('"');
    }

    private void appenderMemberWithIntValue(StringBuilder sb, String key, int value)
    {
        sb.append('"').append(key).append("\":").append(value);
    }

    private void appenderMemberWithLongValue(StringBuilder sb, String key, long value)
    {
        sb.append('"').append(key).append("\":").append(value);
    }

    private void appendKeyValuePairs(StringBuilder sb, ILoggingEvent event)
    {
        List kvpList = event.getKeyValuePairs();
        if(kvpList == null || kvpList.isEmpty())
            return;
        sb.append('"').append("kvpList").append("\":").append(' ').append('[');
        int len = kvpList.size();
        for(int i = 0; i < len; i++)
        {
            if(i != 0)
                sb.append(',');
            KeyValuePair kvp = (KeyValuePair)kvpList.get(i);
            sb.append('{');
            appenderMember(sb, jsonEscapedToString(kvp.key), jsonEscapedToString(kvp.value));
            sb.append('}');
        }

        sb.append(']');
        sb.append(',');
    }

    private void appendArgumentArray(StringBuilder sb, ILoggingEvent event)
    {
        Object argumentArray[] = event.getArgumentArray();
        if(argumentArray == null)
            return;
        sb.append('"').append("arguments").append("\":").append(' ').append('[');
        int len = argumentArray.length;
        for(int i = 0; i < len; i++)
        {
            if(i != 0)
                sb.append(',');
            sb.append('"').append(jsonEscapedToString(argumentArray[i])).append('"');
        }

        sb.append(']');
        sb.append(',');
    }

    private void appendMarkers(StringBuilder sb, ILoggingEvent event)
    {
        List markerList = event.getMarkerList();
        if(markerList == null)
            return;
        sb.append('"').append("markers").append("\":").append(' ').append('[');
        int len = markerList.size();
        for(int i = 0; i < len; i++)
        {
            if(i != 0)
                sb.append(',');
            sb.append('"').append(jsonEscapedToString(markerList.get(i))).append('"');
        }

        sb.append(']');
        sb.append(',');
    }

    private String jsonEscapedToString(Object o)
    {
        if(o == null)
            return "null";
        else
            return JsonEscapeUtil.jsonEscapeString(o.toString());
    }

    private String nullSafeStr(String s)
    {
        if(s == null)
            return "null";
        else
            return s;
    }

    private String jsonEscape(String s)
    {
        if(s == null)
            return "null";
        else
            return JsonEscapeUtil.jsonEscapeString(s);
    }

    private void appendMDC(StringBuilder sb, ILoggingEvent event)
    {
        Map map = event.getMDCPropertyMap();
        sb.append('"').append("mdc").append("\":").append(' ').append('{');
        if(isNotEmptyMap(map))
        {
            Set entrySet = map.entrySet();
            int i = 0;
            for(Iterator iterator = entrySet.iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                if(i != 0)
                    sb.append(',');
                appenderMember(sb, jsonEscapedToString(entry.getKey()), jsonEscapedToString(entry.getValue()));
                i++;
            }

        }
        sb.append('}');
        sb.append(',');
    }

    boolean isNotEmptyMap(Map map)
    {
        if(map == null)
            return false;
        else
            return !map.isEmpty();
    }

    public byte[] footerBytes()
    {
        return EMPTY_BYTES;
    }

    public volatile byte[] encode(Object obj)
    {
        return encode((ILoggingEvent)obj);
    }

    static final boolean DO_NOT_ADD_QUOTE_KEY = false;
    static final boolean ADD_QUOTE_KEY = true;
    static int DEFAULT_SIZE;
    static int DEFAULT_SIZE_WITH_THROWABLE;
    static byte EMPTY_BYTES[] = new byte[0];
    public static final String CONTEXT_ATTR_NAME = "context";
    public static final String NAME_ATTR_NAME = "name";
    public static final String BIRTHDATE_ATTR_NAME = "birthdate";
    public static final String CONTEXT_PROPERTIES_ATTR_NAME = "properties";
    public static final String TIMESTAMP_ATTR_NAME = "timestamp";
    public static final String NANOSECONDS_ATTR_NAME = "nanoseconds";
    public static final String SEQUENCE_NUMBER_ATTR_NAME = "sequenceNumber";
    public static final String LEVEL_ATTR_NAME = "level";
    public static final String MARKERS_ATTR_NAME = "markers";
    public static final String THREAD_NAME_ATTR_NAME = "threadName";
    public static final String MDC_ATTR_NAME = "mdc";
    public static final String LOGGER_ATTR_NAME = "loggerName";
    public static final String MESSAGE_ATTR_NAME = "message";
    public static final String ARGUMENT_ARRAY_ATTR_NAME = "arguments";
    public static final String KEY_VALUE_PAIRS_ATTR_NAME = "kvpList";
    public static final String THROWABLE_ATTR_NAME = "throwable";
    private static final String CYCLIC_THROWABLE_ATTR_NAME = "cyclic";
    public static final String CAUSE_ATTR_NAME = "cause";
    public static final String SUPPRESSED_ATTR_NAME = "suppressed";
    public static final String COMMON_FRAMES_COUNT_ATTR_NAME = "commonFramesCount";
    public static final String CLASS_NAME_ATTR_NAME = "className";
    public static final String METHOD_NAME_ATTR_NAME = "methodName";
    private static final String FILE_NAME_ATTR_NAME = "fileName";
    private static final String LINE_NUMBER_ATTR_NAME = "lineNumber";
    public static final String STEP_ARRAY_NAME_ATTRIBUTE = "stepArray";
    private static final char OPEN_OBJ = 123;
    private static final char CLOSE_OBJ = 125;
    private static final char OPEN_ARRAY = 91;
    private static final char CLOSE_ARRAY = 93;
    private static final char QUOTE = 34;
    private static final char SP = 32;
    private static final char ENTRY_SEPARATOR = 58;
    private static final String COL_SP = ": ";
    private static final String QUOTE_COL = "\":";
    private static final char VALUE_SEPARATOR = 44;

    static 
    {
        DEFAULT_SIZE = 1024;
        DEFAULT_SIZE_WITH_THROWABLE = DEFAULT_SIZE * 8;
    }
}
