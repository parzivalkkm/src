// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocNode.java

package soot.jimple.spark.pag;

import java.util.*;
import soot.*;
import soot.options.CGOptions;
import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            Node, AllocDotField, ContextVarNode, PAG, 
//            SparkField

public class AllocNode extends Node
    implements Context
{

    public Object getNewExpr()
    {
        return newExpr;
    }

    public Collection getAllFieldRefs()
    {
        if(fields == null)
            return Collections.emptySet();
        else
            return fields.values();
    }

    public AllocDotField dot(SparkField field)
    {
        return fields != null ? (AllocDotField)fields.get(field) : null;
    }

    public String toString()
    {
        return (new StringBuilder()).append("AllocNode ").append(getNumber()).append(" ").append(newExpr).append(" in method ").append(method).toString();
    }

    AllocNode(PAG pag, Object newExpr, Type t, SootMethod m)
    {
        super(pag, t);
        method = m;
        if(t instanceof RefType)
        {
            RefType rt = (RefType)t;
            if(rt.getSootClass().isAbstract())
            {
                boolean usesReflectionLog = (new CGOptions(PhaseOptions.v().getPhaseOptions("cg"))).reflection_log() != null;
                if(!usesReflectionLog)
                    throw new RuntimeException((new StringBuilder()).append("Attempt to create allocnode with abstract type ").append(t).toString());
            }
        }
        this.newExpr = newExpr;
        if(newExpr instanceof ContextVarNode)
        {
            throw new RuntimeException();
        } else
        {
            pag.getAllocNodeNumberer().add(this);
            return;
        }
    }

    void addField(AllocDotField adf, SparkField field)
    {
        if(fields == null)
            fields = new HashMap();
        fields.put(field, adf);
    }

    public Set getFields()
    {
        if(fields == null)
            return Collections.emptySet();
        else
            return new HashSet(fields.values());
    }

    public SootMethod getMethod()
    {
        return method;
    }

    protected Object newExpr;
    protected Map fields;
    private SootMethod method;
}
