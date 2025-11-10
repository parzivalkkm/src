// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityGlobalNode.java

package soot.jimple.toolkits.annotation.purity;


// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode

public class PurityGlobalNode
    implements PurityNode
{

    private PurityGlobalNode()
    {
    }

    public String toString()
    {
        return "GBL";
    }

    public int hashCode()
    {
        return 0;
    }

    public boolean equals(Object o)
    {
        return o instanceof PurityGlobalNode;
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
        return false;
    }

    public static final PurityGlobalNode node = new PurityGlobalNode();

}
