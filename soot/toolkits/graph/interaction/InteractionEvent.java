// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InteractionEvent.java

package soot.toolkits.graph.interaction;


public class InteractionEvent
{

    public InteractionEvent(int type)
    {
        type(type);
    }

    public InteractionEvent(int type, Object info)
    {
        type(type);
        info(info);
    }

    private void type(int t)
    {
        type = t;
    }

    private void info(Object i)
    {
        info = i;
    }

    public int type()
    {
        return type;
    }

    public Object info()
    {
        return info;
    }

    private int type;
    private Object info;
}
