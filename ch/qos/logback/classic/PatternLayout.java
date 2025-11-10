// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PatternLayout.java

package ch.qos.logback.classic;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.classic.pattern.ClassOfCallerConverter;
import ch.qos.logback.classic.pattern.ContextNameConverter;
import ch.qos.logback.classic.pattern.DateConverter;
import ch.qos.logback.classic.pattern.EnsureExceptionHandling;
import ch.qos.logback.classic.pattern.ExtendedThrowableProxyConverter;
import ch.qos.logback.classic.pattern.FileOfCallerConverter;
import ch.qos.logback.classic.pattern.KeyValuePairConverter;
import ch.qos.logback.classic.pattern.LevelConverter;
import ch.qos.logback.classic.pattern.LineOfCallerConverter;
import ch.qos.logback.classic.pattern.LineSeparatorConverter;
import ch.qos.logback.classic.pattern.LocalSequenceNumberConverter;
import ch.qos.logback.classic.pattern.LoggerConverter;
import ch.qos.logback.classic.pattern.MDCConverter;
import ch.qos.logback.classic.pattern.MarkerConverter;
import ch.qos.logback.classic.pattern.MessageConverter;
import ch.qos.logback.classic.pattern.MethodOfCallerConverter;
import ch.qos.logback.classic.pattern.MicrosecondConverter;
import ch.qos.logback.classic.pattern.NopThrowableInformationConverter;
import ch.qos.logback.classic.pattern.PrefixCompositeConverter;
import ch.qos.logback.classic.pattern.PropertyConverter;
import ch.qos.logback.classic.pattern.RelativeTimeConverter;
import ch.qos.logback.classic.pattern.RootCauseFirstThrowableProxyConverter;
import ch.qos.logback.classic.pattern.SequenceNumberConverter;
import ch.qos.logback.classic.pattern.ThreadConverter;
import ch.qos.logback.classic.pattern.ThrowableProxyConverter;
import ch.qos.logback.classic.pattern.color.HighlightingCompositeConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.pattern.PatternLayoutBase;
import ch.qos.logback.core.pattern.color.*;
import ch.qos.logback.core.pattern.parser.Parser;
import java.util.HashMap;
import java.util.Map;

public class PatternLayout extends PatternLayoutBase
{

    public PatternLayout()
    {
        postCompileProcessor = new EnsureExceptionHandling();
    }

    public Map getDefaultConverterMap()
    {
        return DEFAULT_CONVERTER_MAP;
    }

    public String doLayout(ILoggingEvent event)
    {
        if(!isStarted())
            return "";
        else
            return writeLoopOnConverters(event);
    }

    protected String getPresentationHeaderPrefix()
    {
        return "#logback.classic pattern: ";
    }

    public volatile String doLayout(Object obj)
    {
        return doLayout((ILoggingEvent)obj);
    }

    public static final Map DEFAULT_CONVERTER_MAP;
    public static final Map CONVERTER_CLASS_TO_KEY_MAP;
    /**
     * @deprecated Field defaultConverterMap is deprecated
     */
    public static final Map defaultConverterMap;
    public static final String HEADER_PREFIX = "#logback.classic pattern: ";

    static 
    {
        DEFAULT_CONVERTER_MAP = new HashMap();
        CONVERTER_CLASS_TO_KEY_MAP = new HashMap();
        defaultConverterMap = DEFAULT_CONVERTER_MAP;
        DEFAULT_CONVERTER_MAP.putAll(Parser.DEFAULT_COMPOSITE_CONVERTER_MAP);
        DEFAULT_CONVERTER_MAP.put("d", ch/qos/logback/classic/pattern/DateConverter.getName());
        DEFAULT_CONVERTER_MAP.put("date", ch/qos/logback/classic/pattern/DateConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/DateConverter.getName(), "date");
        DEFAULT_CONVERTER_MAP.put("ms", ch/qos/logback/classic/pattern/MicrosecondConverter.getName());
        DEFAULT_CONVERTER_MAP.put("micros", ch/qos/logback/classic/pattern/MicrosecondConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/MicrosecondConverter.getName(), "micros");
        DEFAULT_CONVERTER_MAP.put("r", ch/qos/logback/classic/pattern/RelativeTimeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("relative", ch/qos/logback/classic/pattern/RelativeTimeConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/RelativeTimeConverter.getName(), "relative");
        DEFAULT_CONVERTER_MAP.put("level", ch/qos/logback/classic/pattern/LevelConverter.getName());
        DEFAULT_CONVERTER_MAP.put("le", ch/qos/logback/classic/pattern/LevelConverter.getName());
        DEFAULT_CONVERTER_MAP.put("p", ch/qos/logback/classic/pattern/LevelConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/LevelConverter.getName(), "level");
        DEFAULT_CONVERTER_MAP.put("t", ch/qos/logback/classic/pattern/ThreadConverter.getName());
        DEFAULT_CONVERTER_MAP.put("thread", ch/qos/logback/classic/pattern/ThreadConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/ThreadConverter.getName(), "thread");
        DEFAULT_CONVERTER_MAP.put("lo", ch/qos/logback/classic/pattern/LoggerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("logger", ch/qos/logback/classic/pattern/LoggerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("c", ch/qos/logback/classic/pattern/LoggerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/LoggerConverter.getName(), "logger");
        DEFAULT_CONVERTER_MAP.put("m", ch/qos/logback/classic/pattern/MessageConverter.getName());
        DEFAULT_CONVERTER_MAP.put("msg", ch/qos/logback/classic/pattern/MessageConverter.getName());
        DEFAULT_CONVERTER_MAP.put("message", ch/qos/logback/classic/pattern/MessageConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/MessageConverter.getName(), "message");
        DEFAULT_CONVERTER_MAP.put("C", ch/qos/logback/classic/pattern/ClassOfCallerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("class", ch/qos/logback/classic/pattern/ClassOfCallerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/ClassOfCallerConverter.getName(), "class");
        DEFAULT_CONVERTER_MAP.put("M", ch/qos/logback/classic/pattern/MethodOfCallerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("method", ch/qos/logback/classic/pattern/MethodOfCallerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/MethodOfCallerConverter.getName(), "method");
        DEFAULT_CONVERTER_MAP.put("L", ch/qos/logback/classic/pattern/LineOfCallerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("line", ch/qos/logback/classic/pattern/LineOfCallerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/LineOfCallerConverter.getName(), "line");
        DEFAULT_CONVERTER_MAP.put("F", ch/qos/logback/classic/pattern/FileOfCallerConverter.getName());
        DEFAULT_CONVERTER_MAP.put("file", ch/qos/logback/classic/pattern/FileOfCallerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/FileOfCallerConverter.getName(), "file");
        DEFAULT_CONVERTER_MAP.put("X", ch/qos/logback/classic/pattern/MDCConverter.getName());
        DEFAULT_CONVERTER_MAP.put("mdc", ch/qos/logback/classic/pattern/MDCConverter.getName());
        DEFAULT_CONVERTER_MAP.put("ex", ch/qos/logback/classic/pattern/ThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("exception", ch/qos/logback/classic/pattern/ThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("rEx", ch/qos/logback/classic/pattern/RootCauseFirstThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("rootException", ch/qos/logback/classic/pattern/RootCauseFirstThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("throwable", ch/qos/logback/classic/pattern/ThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("xEx", ch/qos/logback/classic/pattern/ExtendedThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("xException", ch/qos/logback/classic/pattern/ExtendedThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("xThrowable", ch/qos/logback/classic/pattern/ExtendedThrowableProxyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("nopex", ch/qos/logback/classic/pattern/NopThrowableInformationConverter.getName());
        DEFAULT_CONVERTER_MAP.put("nopexception", ch/qos/logback/classic/pattern/NopThrowableInformationConverter.getName());
        DEFAULT_CONVERTER_MAP.put("cn", ch/qos/logback/classic/pattern/ContextNameConverter.getName());
        DEFAULT_CONVERTER_MAP.put("contextName", ch/qos/logback/classic/pattern/ContextNameConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/ContextNameConverter.getName(), "contextName");
        DEFAULT_CONVERTER_MAP.put("caller", ch/qos/logback/classic/pattern/CallerDataConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/CallerDataConverter.getName(), "caller");
        DEFAULT_CONVERTER_MAP.put("marker", ch/qos/logback/classic/pattern/MarkerConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/MarkerConverter.getName(), "marker");
        DEFAULT_CONVERTER_MAP.put("kvp", ch/qos/logback/classic/pattern/KeyValuePairConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/KeyValuePairConverter.getName(), "kvp");
        DEFAULT_CONVERTER_MAP.put("property", ch/qos/logback/classic/pattern/PropertyConverter.getName());
        DEFAULT_CONVERTER_MAP.put("n", ch/qos/logback/classic/pattern/LineSeparatorConverter.getName());
        DEFAULT_CONVERTER_MAP.put("black", ch/qos/logback/core/pattern/color/BlackCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("red", ch/qos/logback/core/pattern/color/RedCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("green", ch/qos/logback/core/pattern/color/GreenCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("yellow", ch/qos/logback/core/pattern/color/YellowCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("blue", ch/qos/logback/core/pattern/color/BlueCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("magenta", ch/qos/logback/core/pattern/color/MagentaCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("cyan", ch/qos/logback/core/pattern/color/CyanCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("white", ch/qos/logback/core/pattern/color/WhiteCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("gray", ch/qos/logback/core/pattern/color/GrayCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldRed", ch/qos/logback/core/pattern/color/BoldRedCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldGreen", ch/qos/logback/core/pattern/color/BoldGreenCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldYellow", ch/qos/logback/core/pattern/color/BoldYellowCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldBlue", ch/qos/logback/core/pattern/color/BoldBlueCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldMagenta", ch/qos/logback/core/pattern/color/BoldMagentaCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldCyan", ch/qos/logback/core/pattern/color/BoldCyanCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("boldWhite", ch/qos/logback/core/pattern/color/BoldWhiteCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("highlight", ch/qos/logback/classic/pattern/color/HighlightingCompositeConverter.getName());
        DEFAULT_CONVERTER_MAP.put("lsn", ch/qos/logback/classic/pattern/LocalSequenceNumberConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/LocalSequenceNumberConverter.getName(), "lsn");
        DEFAULT_CONVERTER_MAP.put("sn", ch/qos/logback/classic/pattern/SequenceNumberConverter.getName());
        DEFAULT_CONVERTER_MAP.put("sequenceNumber", ch/qos/logback/classic/pattern/SequenceNumberConverter.getName());
        CONVERTER_CLASS_TO_KEY_MAP.put(ch/qos/logback/classic/pattern/SequenceNumberConverter.getName(), "sequenceNumber");
        DEFAULT_CONVERTER_MAP.put("prefix", ch/qos/logback/classic/pattern/PrefixCompositeConverter.getName());
    }
}
