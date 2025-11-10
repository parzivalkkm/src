// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityParamNode.java

package soot.jimple.toolkits.annotation.purity;


// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode

public class PurityParamNode
    implements PurityNode
{

    PurityParamNode(int id)
    {
        this.id = id;
    }

    public String toString()
    {
        return (new StringBuilder()).append("P_").append(id).toString();
    }

    public int hashCode()
    {
        return id;
    }

    public boolean equals(Object o)
    {
        if(o instanceof PurityParamNode)
            return id == ((PurityParamNode)o).id;
        else
            return false;
    }

    public boolean isInside()
    {
        return false;
    }

    public boolean isLoad()
    {
        return false;
    }

    public boolean isParam()
    {
        return true;
    }

    private final int id;
}
