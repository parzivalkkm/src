// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VirtualCallSite.java

package soot.jimple.toolkits.callgraph;

import soot.*;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            AbstractCallSite

public class VirtualCallSite extends AbstractCallSite
{

    public VirtualCallSite(Stmt stmt, SootMethod container, InstanceInvokeExpr iie, MethodSubSignature subSig, Kind kind)
    {
        super(stmt, container);
        this.iie = iie;
        this.subSig = subSig;
        this.kind = kind;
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

    public MethodSubSignature subSig()
    {
        return subSig;
    }

    public Kind kind()
    {
        return kind;
    }

    private final InstanceInvokeExpr iie;
    private final MethodSubSignature subSig;
    final Kind kind;
}
