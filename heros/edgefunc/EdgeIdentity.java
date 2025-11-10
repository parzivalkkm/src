// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EdgeIdentity.java

package heros.edgefunc;

import heros.EdgeFunction;

// Referenced classes of package heros.edgefunc:
//            AllBottom, AllTop

public class EdgeIdentity
    implements EdgeFunction
{

    private EdgeIdentity()
    {
    }

    public Object computeTarget(Object source)
    {
        return source;
    }

    public EdgeFunction composeWith(EdgeFunction secondFunction)
    {
        return secondFunction;
    }

    public EdgeFunction meetWith(EdgeFunction otherFunction)
    {
        if(otherFunction == this || otherFunction.equalTo(this))
            return this;
        if(otherFunction instanceof AllBottom)
            return otherFunction;
        if(otherFunction instanceof AllTop)
            return this;
        else
            return otherFunction.meetWith(this);
    }

    public boolean equalTo(EdgeFunction other)
    {
        return other == this;
    }

    public static EdgeIdentity v()
    {
        return instance;
    }

    public String toString()
    {
        return "id";
    }

    private static final EdgeIdentity instance = new EdgeIdentity();

}
