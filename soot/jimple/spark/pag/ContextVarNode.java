// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextVarNode.java

package soot.jimple.spark.pag;

import soot.Context;

// Referenced classes of package soot.jimple.spark.pag:
//            LocalVarNode, PAG

public class ContextVarNode extends LocalVarNode
{

    public Context context()
    {
        return context;
    }

    public String toString()
    {
        return (new StringBuilder()).append("ContextVarNode ").append(getNumber()).append(" ").append(variable).append(" ").append(method).append(" ").append(context).toString();
    }

    ContextVarNode(PAG pag, LocalVarNode base, Context context)
    {
        super(pag, base.getVariable(), base.getType(), base.getMethod());
        this.context = context;
        base.addContext(this, context);
    }

    private Context context;
}
