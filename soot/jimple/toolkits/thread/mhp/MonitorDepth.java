// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MonitorDepth.java

package soot.jimple.toolkits.thread.mhp;


public class MonitorDepth
{

    MonitorDepth(String s, int d)
    {
        objName = s;
        depth = d;
    }

    protected String getObjName()
    {
        return objName;
    }

    protected void SetObjName(String s)
    {
        objName = s;
    }

    protected int getDepth()
    {
        return depth;
    }

    protected void setDepth(int d)
    {
        depth = d;
    }

    protected void decreaseDepth()
    {
        if(depth > 0)
            depth = depth - 1;
        else
            throw new RuntimeException((new StringBuilder()).append("Error! You can not decrease a monitor depth of ").append(depth).toString());
    }

    protected void increaseDepth()
    {
        depth++;
    }

    private String objName;
    private int depth;
}
