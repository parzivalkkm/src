// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeCallSite.java

package soot.jimple.toolkits.callgraph;

import soot.Local;
import soot.SootMethod;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            AbstractCallSite, ConstantArrayAnalysis

public class InvokeCallSite extends AbstractCallSite
{

    public InvokeCallSite(Stmt stmt, SootMethod container, InstanceInvokeExpr iie, Local base)
    {
        this(stmt, container, iie, base, (Local)null, 0);
    }

    public InvokeCallSite(Stmt stmt, SootMethod container, InstanceInvokeExpr iie, Local base, Local argArray, int nullnessCode)
    {
        super(stmt, container);
        this.iie = iie;
        this.base = base;
        this.argArray = argArray;
        this.nullnessCode = nullnessCode;
        reachingTypes = null;
    }

    public InvokeCallSite(Stmt stmt, SootMethod container, InstanceInvokeExpr iie, Local base, ConstantArrayAnalysis.ArrayTypes reachingArgTypes, int nullnessCode)
    {
        super(stmt, container);
        this.iie = iie;
        this.base = base;
        argArray = null;
        this.nullnessCode = nullnessCode;
        reachingTypes = reachingArgTypes;
    }

    /**
     * @deprecated Method stmt is deprecated
     */

    public Stmt stmt()
    {
        return stmt;
    }

    /**
     * @deprecated Method container is deprecated
     */

    public SootMethod container()
    {
        return container;
    }

    public InstanceInvokeExpr iie()
    {
        return iie;
    }

    public Local base()
    {
        return base;
    }

    public Local argArray()
    {
        return argArray;
    }

    public int nullnessCode()
    {
        return nullnessCode;
    }

    public ConstantArrayAnalysis.ArrayTypes reachingTypes()
    {
        return reachingTypes;
    }

    public String toString()
    {
        return stmt.toString();
    }

    public static final int MUST_BE_NULL = 0;
    public static final int MUST_NOT_BE_NULL = 1;
    public static final int MAY_BE_NULL = -1;
    private final InstanceInvokeExpr iie;
    private final Local argArray;
    private final Local base;
    private final int nullnessCode;
    private final ConstantArrayAnalysis.ArrayTypes reachingTypes;
}
