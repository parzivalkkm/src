// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowInfo.java

package soot.toolkits.graph.interaction;


public class FlowInfo
{

    public FlowInfo(Object info, Object unit, boolean b)
    {
        info(info);
        unit(unit);
        setBefore(b);
    }

    public Object unit()
    {
        return unit;
    }

    public void unit(Object u)
    {
        unit = u;
    }

    public Object info()
    {
        return info;
    }

    public void info(Object i)
    {
        info = i;
    }

    public boolean isBefore()
    {
        return before;
    }

    public void setBefore(boolean b)
    {
        before = b;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        sb.append((new StringBuilder()).append("unit: ").append(unit).toString());
        sb.append((new StringBuilder()).append(" info: ").append(info).toString());
        sb.append((new StringBuilder()).append(" before: ").append(before).toString());
        return sb.toString();
    }

    private Object info;
    private Object unit;
    private boolean before;
}
