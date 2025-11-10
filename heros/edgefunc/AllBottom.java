// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllBottom.java

package heros.edgefunc;

import heros.EdgeFunction;

// Referenced classes of package heros.edgefunc:
//            EdgeIdentity, AllTop

public class AllBottom
    implements EdgeFunction
{

    public AllBottom(Object bottomElement)
    {
        this.bottomElement = bottomElement;
    }

    public Object computeTarget(Object source)
    {
        return bottomElement;
    }

    public EdgeFunction composeWith(EdgeFunction secondFunction)
    {
        if(secondFunction instanceof EdgeIdentity)
            return this;
        else
            return secondFunction;
    }

    public EdgeFunction meetWith(EdgeFunction otherFunction)
    {
        if(otherFunction == this || otherFunction.equalTo(this))
            return this;
        if(otherFunction instanceof AllTop)
            return this;
        if(otherFunction instanceof EdgeIdentity)
            return this;
        else
            throw new IllegalStateException((new StringBuilder()).append("unexpected edge function: ").append(otherFunction).toString());
    }

    public boolean equalTo(EdgeFunction other)
    {
        if(other instanceof AllBottom)
        {
            AllBottom allBottom = (AllBottom)other;
            return allBottom.bottomElement.equals(bottomElement);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return "allbottom";
    }

    private final Object bottomElement;
}
