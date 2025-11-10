// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForegroundCompositeConverterBase.java

package ch.qos.logback.core.pattern.color;

import ch.qos.logback.core.pattern.CompositeConverter;

// Referenced classes of package ch.qos.logback.core.pattern.color:
//            ANSIConstants

public abstract class ForegroundCompositeConverterBase extends CompositeConverter
{

    public ForegroundCompositeConverterBase()
    {
    }

    protected String transform(Object event, String in)
    {
        StringBuilder sb = new StringBuilder();
        sb.append("\033[");
        sb.append(getForegroundColorCode(event));
        sb.append("m");
        sb.append(in);
        sb.append("\033[0;39m");
        return sb.toString();
    }

    protected abstract String getForegroundColorCode(Object obj);

    private static final String SET_DEFAULT_COLOR = "\033[0;39m";
}
