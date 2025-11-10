// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConverterUtil.java

package ch.qos.logback.core.pattern;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAware;

// Referenced classes of package ch.qos.logback.core.pattern:
//            CompositeConverter, DynamicConverter, Converter

public class ConverterUtil
{

    public ConverterUtil()
    {
    }

    public static void startConverters(Converter head)
    {
        for(Converter c = head; c != null; c = c.getNext())
        {
            if(c instanceof CompositeConverter)
            {
                CompositeConverter cc = (CompositeConverter)c;
                Converter childConverter = cc.childConverter;
                startConverters(childConverter);
                cc.start();
                continue;
            }
            if(c instanceof DynamicConverter)
            {
                DynamicConverter dc = (DynamicConverter)c;
                dc.start();
            }
        }

    }

    public static Converter findTail(Converter head)
    {
        Converter p = head;
        do
        {
            if(p == null)
                break;
            Converter next = p.getNext();
            if(next == null)
                break;
            p = next;
        } while(true);
        return p;
    }

    public static void setContextForConverters(Context context, Converter head)
    {
        for(Converter c = head; c != null; c = c.getNext())
        {
            if(c instanceof ContextAware)
                ((ContextAware)c).setContext(context);
            if(c instanceof CompositeConverter)
            {
                CompositeConverter cc = (CompositeConverter)c;
                Converter childConverter = cc.childConverter;
                setContextForConverters(context, childConverter);
            }
        }

    }
}
