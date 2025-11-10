// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringConstantNode.java

package soot.jimple.spark.pag;

import soot.RefType;

// Referenced classes of package soot.jimple.spark.pag:
//            AllocNode, PAG

public class StringConstantNode extends AllocNode
{

    public String toString()
    {
        return (new StringBuilder()).append("StringConstantNode ").append(getNumber()).append(" ").append(newExpr).toString();
    }

    public String getString()
    {
        return (String)newExpr;
    }

    StringConstantNode(PAG pag, String sc)
    {
        super(pag, sc, RefType.v("java.lang.String"), null);
    }
}
