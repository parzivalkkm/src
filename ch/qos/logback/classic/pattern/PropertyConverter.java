// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.LoggerContextVO;
import java.util.Map;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public final class PropertyConverter extends ClassicConverter
{

    public PropertyConverter()
    {
    }

    public void start()
    {
        String optStr = getFirstOption();
        if(optStr != null)
        {
            key = optStr;
            super.start();
        }
    }

    public String getKey()
    {
        return key;
    }

    public String convert(ILoggingEvent event)
    {
        if(key == null)
            return "Property_HAS_NO_KEY";
        LoggerContextVO lcvo = event.getLoggerContextVO();
        Map map = lcvo.getPropertyMap();
        String val = (String)map.get(key);
        if(val != null)
            return val;
        else
            return System.getProperty(key);
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }

    String key;
}
