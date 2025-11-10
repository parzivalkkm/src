// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityThisNode.java

package soot.jimple.toolkits.annotation.purity;


// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityParamNode

public class PurityThisNode extends PurityParamNode
{

    private PurityThisNode()
    {
        super(-1);
    }

    public String toString()
    {
        return "this";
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

    public static PurityThisNode node = new PurityThisNode();

}
