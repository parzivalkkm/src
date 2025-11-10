// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TTLLLayout.java

package ch.qos.logback.classic.layout;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.pattern.ThrowableProxyConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.LayoutBase;
import ch.qos.logback.core.util.CachingDateFormatter;
import java.util.List;
import org.slf4j.event.KeyValuePair;

public class TTLLLayout extends LayoutBase
{

    public TTLLLayout()
    {
        cachingDateFormatter = new CachingDateFormatter("HH:mm:ss.SSS");
        tpc = new ThrowableProxyConverter();
    }

    public void start()
    {
        tpc.start();
        super.start();
    }

    public String doLayout(ILoggingEvent event)
    {
        if(!isStarted())
            return "";
        StringBuilder sb = new StringBuilder();
        long timestamp = event.getTimeStamp();
        sb.append(cachingDateFormatter.format(timestamp));
        sb.append(" [");
        sb.append(event.getThreadName());
        sb.append("] ");
        sb.append(event.getLevel().toString());
        sb.append(" ");
        sb.append(event.getLoggerName());
        sb.append(" -");
        kvp(event, sb);
        sb.append("- ");
        sb.append(event.getFormattedMessage());
        sb.append(CoreConstants.LINE_SEPARATOR);
        IThrowableProxy tp = event.getThrowableProxy();
        if(tp != null)
        {
            String stackTrace = tpc.convert(event);
            sb.append(stackTrace);
        }
        return sb.toString();
    }

    private void kvp(ILoggingEvent event, StringBuilder sb)
    {
        List kvpList = event.getKeyValuePairs();
        if(kvpList == null || kvpList.isEmpty())
            return;
        int len = kvpList.size();
        for(int i = 0; i < len; i++)
        {
            KeyValuePair kvp = (KeyValuePair)kvpList.get(i);
            if(i != 0)
                sb.append(' ');
            sb.append(String.valueOf(kvp.key));
            sb.append('=');
            sb.append('"');
            sb.append(String.valueOf(kvp.value));
            sb.append('"');
        }

    }

    public volatile String doLayout(Object obj)
    {
        return doLayout((ILoggingEvent)obj);
    }

    CachingDateFormatter cachingDateFormatter;
    ThrowableProxyConverter tpc;
    static final char DOUBLE_QUOTE_CHAR = 34;
}
