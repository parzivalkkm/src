// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVarNode.java

package soot.jimple.spark.pag;

import java.util.HashMap;
import java.util.Map;
import soot.SootMethod;
import soot.Type;

// Referenced classes of package soot.jimple.spark.pag:
//            VarNode, ContextVarNode, PAG

public class LocalVarNode extends VarNode
{

    public ContextVarNode context(Object context)
    {
        return cvns != null ? (ContextVarNode)cvns.get(context) : null;
    }

    public SootMethod getMethod()
    {
        return method;
    }

    public String toString()
    {
        return (new StringBuilder()).append("LocalVarNode ").append(getNumber()).append(" ").append(variable).append(" ").append(method).toString();
    }

    LocalVarNode(PAG pag, Object variable, Type t, SootMethod m)
    {
        super(pag, variable, t);
        method = m;
    }

    void addContext(ContextVarNode cvn, Object context)
    {
        if(cvns == null)
            cvns = new HashMap();
        cvns.put(context, cvn);
    }

    protected Map cvns;
    protected SootMethod method;
}
