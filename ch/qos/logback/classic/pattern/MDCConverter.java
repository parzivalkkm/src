// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.util.OptionHelper;
import java.util.*;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public class MDCConverter extends ClassicConverter
{

    public MDCConverter()
    {
        defaultValue = "";
    }

    public void start()
    {
        String keyInfo[] = OptionHelper.extractDefaultReplacement(getFirstOption());
        key = keyInfo[0];
        if(keyInfo[1] != null)
            defaultValue = keyInfo[1];
        super.start();
    }

    public void stop()
    {
        key = null;
        super.stop();
    }

    public String convert(ILoggingEvent event)
    {
        Map mdcPropertyMap = event.getMDCPropertyMap();
        if(mdcPropertyMap == null)
            return defaultValue;
        if(key == null)
            return outputMDCForAllKeys(mdcPropertyMap);
        String value = (String)mdcPropertyMap.get(key);
        if(value != null)
            return value;
        else
            return defaultValue;
    }

    private String outputMDCForAllKeys(Map mdcPropertyMap)
    {
        StringBuilder buf = new StringBuilder();
        boolean first = true;
        java.util.Map.Entry entry;
        for(Iterator iterator = mdcPropertyMap.entrySet().iterator(); iterator.hasNext(); buf.append((String)entry.getKey()).append('=').append((String)entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            if(first)
                first = false;
            else
                buf.append(", ");
        }

        return buf.toString();
    }

    public String getKey()
    {
        return key;
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }

    private String key;
    private String defaultValue;
}
