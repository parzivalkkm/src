// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GrayCompositeConverter.java

package ch.qos.logback.core.pattern.color;


// Referenced classes of package ch.qos.logback.core.pattern.color:
//            ForegroundCompositeConverterBase, ANSIConstants

public class GrayCompositeConverter extends ForegroundCompositeConverterBase
{

    public GrayCompositeConverter()
    {
    }

    protected String getForegroundColorCode(Object event)
    {
        return "1;30";
    }
}
