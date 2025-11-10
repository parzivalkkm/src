// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GlobalVarNode.java

package soot.jimple.spark.pag;

import soot.*;

// Referenced classes of package soot.jimple.spark.pag:
//            VarNode, PAG

public class GlobalVarNode extends VarNode
{

    GlobalVarNode(PAG pag, Object variable, Type t)
    {
        super(pag, variable, t);
    }

    public String toString()
    {
        return (new StringBuilder()).append("GlobalVarNode ").append(getNumber()).append(" ").append(variable).toString();
    }

    public SootClass getDeclaringClass()
    {
        if(variable instanceof SootField)
            return ((SootField)variable).getDeclaringClass();
        else
            return null;
    }
}
