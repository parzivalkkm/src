// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Edge.java

package soot.jimple.toolkits.callgraph;

import soot.*;
import soot.jimple.*;
import soot.util.Invalidable;

public final class Edge
    implements Invalidable
{

    public Edge(MethodOrMethodContext src, Unit srcUnit, MethodOrMethodContext tgt, Kind kind)
    {
        invalid = false;
        nextByUnit = this;
        prevByUnit = this;
        nextBySrc = this;
        prevBySrc = this;
        nextByTgt = this;
        prevByTgt = this;
        this.src = src;
        this.srcUnit = srcUnit;
        this.tgt = tgt;
        this.kind = kind;
    }

    public Edge(MethodOrMethodContext src, Stmt srcUnit, MethodOrMethodContext tgt)
    {
        invalid = false;
        nextByUnit = this;
        prevByUnit = this;
        nextBySrc = this;
        prevBySrc = this;
        nextByTgt = this;
        prevByTgt = this;
        kind = ieToKind(srcUnit.getInvokeExpr());
        this.src = src;
        this.srcUnit = srcUnit;
        this.tgt = tgt;
    }

    public SootMethod src()
    {
        return src != null ? src.method() : null;
    }

    public Context srcCtxt()
    {
        return src != null ? src.context() : null;
    }

    public MethodOrMethodContext getSrc()
    {
        return src;
    }

    public Unit srcUnit()
    {
        return srcUnit;
    }

    public Stmt srcStmt()
    {
        return (Stmt)srcUnit;
    }

    public SootMethod tgt()
    {
        return tgt != null ? tgt.method() : null;
    }

    public Context tgtCtxt()
    {
        return tgt != null ? tgt.context() : null;
    }

    public MethodOrMethodContext getTgt()
    {
        return tgt;
    }

    public Kind kind()
    {
        return kind;
    }

    public static Kind ieToKind(InvokeExpr ie)
    {
        if(ie instanceof VirtualInvokeExpr)
            return Kind.VIRTUAL;
        if(ie instanceof SpecialInvokeExpr)
            return Kind.SPECIAL;
        if(ie instanceof InterfaceInvokeExpr)
            return Kind.INTERFACE;
        if(ie instanceof StaticInvokeExpr)
            return Kind.STATIC;
        else
            throw new RuntimeException();
    }

    public boolean isExplicit()
    {
        return Kind.isExplicit(kind);
    }

    public boolean isInstance()
    {
        return Kind.isInstance(kind);
    }

    public boolean isVirtual()
    {
        return Kind.isVirtual(kind);
    }

    public boolean isSpecial()
    {
        return Kind.isSpecial(kind);
    }

    public boolean isClinit()
    {
        return Kind.isClinit(kind);
    }

    public boolean isStatic()
    {
        return Kind.isStatic(kind);
    }

    public boolean isThreadRunCall()
    {
        return Kind.isThread(kind);
    }

    public boolean passesParameters()
    {
        return Kind.passesParameters(kind);
    }

    public boolean isInvalid()
    {
        return invalid;
    }

    public void invalidate()
    {
        src = null;
        srcUnit = null;
        tgt = null;
        invalid = true;
    }

    public int hashCode()
    {
        if(invalid)
            return 0;
        int ret = tgt.hashCode() + 20 + (kind != null ? kind.getNumber() : 0);
        if(src != null)
            ret = ret * 32 + src.hashCode();
        if(srcUnit != null)
            ret = ret * 32 + srcUnit.hashCode();
        return ret;
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Edge))
        {
            return false;
        } else
        {
            Edge o = (Edge)other;
            return o.src == src && o.srcUnit == srcUnit && o.tgt == tgt && o.kind == kind;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append(String.valueOf(kind)).append(" edge: ").append(srcUnit).append(" in ").append(src).append(" ==> ").append(tgt).toString();
    }

    void insertAfterByUnit(Edge other)
    {
        nextByUnit = other.nextByUnit;
        nextByUnit.prevByUnit = this;
        other.nextByUnit = this;
        prevByUnit = other;
    }

    void insertAfterBySrc(Edge other)
    {
        nextBySrc = other.nextBySrc;
        nextBySrc.prevBySrc = this;
        other.nextBySrc = this;
        prevBySrc = other;
    }

    void insertAfterByTgt(Edge other)
    {
        nextByTgt = other.nextByTgt;
        nextByTgt.prevByTgt = this;
        other.nextByTgt = this;
        prevByTgt = other;
    }

    void insertBeforeByUnit(Edge other)
    {
        prevByUnit = other.prevByUnit;
        prevByUnit.nextByUnit = this;
        other.prevByUnit = this;
        nextByUnit = other;
    }

    void insertBeforeBySrc(Edge other)
    {
        prevBySrc = other.prevBySrc;
        prevBySrc.nextBySrc = this;
        other.prevBySrc = this;
        nextBySrc = other;
    }

    void insertBeforeByTgt(Edge other)
    {
        prevByTgt = other.prevByTgt;
        prevByTgt.nextByTgt = this;
        other.prevByTgt = this;
        nextByTgt = other;
    }

    void remove()
    {
        invalid = true;
        nextByUnit.prevByUnit = prevByUnit;
        prevByUnit.nextByUnit = nextByUnit;
        nextBySrc.prevBySrc = prevBySrc;
        prevBySrc.nextBySrc = nextBySrc;
        nextByTgt.prevByTgt = prevByTgt;
        prevByTgt.nextByTgt = nextByTgt;
    }

    Edge nextByUnit()
    {
        return nextByUnit;
    }

    Edge nextBySrc()
    {
        return nextBySrc;
    }

    Edge nextByTgt()
    {
        return nextByTgt;
    }

    Edge prevByUnit()
    {
        return prevByUnit;
    }

    Edge prevBySrc()
    {
        return prevBySrc;
    }

    Edge prevByTgt()
    {
        return prevByTgt;
    }

    private MethodOrMethodContext src;
    private MethodOrMethodContext tgt;
    private Unit srcUnit;
    private final Kind kind;
    private boolean invalid;
    private Edge nextByUnit;
    private Edge prevByUnit;
    private Edge nextBySrc;
    private Edge prevBySrc;
    private Edge nextByTgt;
    private Edge prevByTgt;
}
