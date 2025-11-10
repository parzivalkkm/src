// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompositeConverter.java

package ch.qos.logback.core.pattern;


// Referenced classes of package ch.qos.logback.core.pattern:
//            DynamicConverter, Converter

public abstract class CompositeConverter extends DynamicConverter
{

    public CompositeConverter()
    {
    }

    public String convert(Object event)
    {
        StringBuilder buf = new StringBuilder();
        for(Converter c = childConverter; c != null; c = c.next)
            c.write(buf, event);

        String intermediary = buf.toString();
        return transform(event, intermediary);
    }

    protected abstract String transform(Object obj, String s);

    public Converter getChildConverter()
    {
        return childConverter;
    }

    public void setChildConverter(Converter child)
    {
        childConverter = child;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder();
        buf.append("CompositeConverter<");
        if(formattingInfo != null)
            buf.append(formattingInfo);
        if(childConverter != null)
            buf.append(", children: ").append(childConverter);
        buf.append(">");
        return buf.toString();
    }

    Converter childConverter;
}
