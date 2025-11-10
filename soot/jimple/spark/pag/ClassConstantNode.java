// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassConstantNode.java

package soot.jimple.spark.pag;

import soot.RefType;
import soot.jimple.ClassConstant;

// Referenced classes of package soot.jimple.spark.pag:
//            AllocNode, PAG

public class ClassConstantNode extends AllocNode
{

    public String toString()
    {
        return (new StringBuilder()).append("ClassConstantNode ").append(getNumber()).append(" ").append(newExpr).toString();
    }

    public ClassConstant getClassConstant()
    {
        return (ClassConstant)newExpr;
    }

    ClassConstantNode(PAG pag, ClassConstant cc)
    {
        super(pag, cc, RefType.v("java.lang.Class"), null);
    }
}
