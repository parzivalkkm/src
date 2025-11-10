// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllTop.java

package heros.edgefunc;

import heros.EdgeFunction;

public class AllTop
    implements EdgeFunction
{

    public AllTop(Object topElement)
    {
        this.topElement = topElement;
    }

    public Object computeTarget(Object source)
    {
        return topElement;
    }

    public EdgeFunction composeWith(EdgeFunction secondFunction)
    {
        return this;
    }

    public EdgeFunction meetWith(EdgeFunction otherFunction)
    {
        return otherFunction;
    }

    public boolean equalTo(EdgeFunction other)
    {
        if(other instanceof AllTop)
        {
            AllTop allTop = (AllTop)other;
            return allTop.topElement.equals(topElement);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return "alltop";
    }

    private final Object topElement;
}
