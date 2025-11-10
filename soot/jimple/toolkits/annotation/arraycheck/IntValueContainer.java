// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntValueContainer.java

package soot.jimple.toolkits.annotation.arraycheck;


class IntValueContainer
{

    public IntValueContainer()
    {
        type = 0;
    }

    public IntValueContainer(int v)
    {
        type = 2;
        value = v;
    }

    public boolean isBottom()
    {
        return type == 0;
    }

    public boolean isTop()
    {
        return type == 1;
    }

    public boolean isInteger()
    {
        return type == 2;
    }

    public int getValue()
    {
        if(type != 2)
            throw new RuntimeException("IntValueContainer: not integer type");
        else
            return value;
    }

    public void setTop()
    {
        type = 1;
    }

    public void setValue(int v)
    {
        type = 2;
        value = v;
    }

    public void setBottom()
    {
        type = 0;
    }

    public String toString()
    {
        if(type == 0)
            return "[B]";
        if(type == 1)
            return "[T]";
        else
            return (new StringBuilder()).append("[").append(value).append("]").toString();
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof IntValueContainer))
            return false;
        IntValueContainer otherv = (IntValueContainer)other;
        if(type == 2 && otherv.type == 2)
            return value == otherv.value;
        else
            return type == otherv.type;
    }

    public IntValueContainer dup()
    {
        IntValueContainer other = new IntValueContainer();
        other.type = type;
        other.value = value;
        return other;
    }

    private static final int BOT = 0;
    private static final int TOP = 1;
    private static final int INT = 2;
    private int type;
    private int value;
}
