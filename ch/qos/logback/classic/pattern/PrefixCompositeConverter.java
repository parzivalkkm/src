// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrefixCompositeConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.pattern.CompositeConverter;
import ch.qos.logback.core.pattern.Converter;
import java.util.Map;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            MDCConverter, PropertyConverter

public class PrefixCompositeConverter extends CompositeConverter
{

    public PrefixCompositeConverter()
    {
    }

    public String convert(ILoggingEvent event)
    {
        StringBuilder buf = new StringBuilder();
        Converter childConverter = getChildConverter();
        for(Converter c = childConverter; c != null; c = c.getNext())
        {
            if(c instanceof MDCConverter)
            {
                MDCConverter mdcConverter = (MDCConverter)c;
                String key = mdcConverter.getKey();
                if(key != null)
                    buf.append(key).append("=");
            } else
            if(c instanceof PropertyConverter)
            {
                PropertyConverter pc = (PropertyConverter)c;
                String key = pc.getKey();
                if(key != null)
                    buf.append(key).append("=");
            } else
            {
                String classOfConverter = c.getClass().getName();
                String key = (String)PatternLayout.CONVERTER_CLASS_TO_KEY_MAP.get(classOfConverter);
                if(key != null)
                    buf.append(key).append("=");
            }
            buf.append(c.convert(event));
        }

        return buf.toString();
    }

    protected String transform(ILoggingEvent event, String in)
    {
        throw new UnsupportedOperationException();
    }

    protected volatile String transform(Object obj, String s)
    {
        return transform((ILoggingEvent)obj, s);
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }
}
