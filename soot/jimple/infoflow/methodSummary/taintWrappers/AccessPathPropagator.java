// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPathPropagator.java

package soot.jimple.infoflow.methodSummary.taintWrappers;

import soot.jimple.Stmt;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;

// Referenced classes of package soot.jimple.infoflow.methodSummary.taintWrappers:
//            Taint

class AccessPathPropagator
{

    public AccessPathPropagator(Taint taint)
    {
        this(taint, null, null);
    }

    public AccessPathPropagator(Taint taint, GapDefinition gap, AccessPathPropagator parent)
    {
        this(taint, gap, parent, null, null, null);
    }

    public AccessPathPropagator(Taint taint, GapDefinition gap, AccessPathPropagator parent, Stmt stmt, Abstraction d1, Abstraction d2)
    {
        this(taint, gap, parent, stmt, d1, d2, false);
    }

    public AccessPathPropagator(Taint taint, GapDefinition gap, AccessPathPropagator parent, Stmt stmt, Abstraction d1, Abstraction d2, boolean inversePropagator)
    {
        this.taint = taint;
        this.gap = gap;
        this.parent = parent;
        this.stmt = stmt;
        this.d1 = d1;
        this.d2 = d2;
        this.inversePropagator = inversePropagator;
    }

    public Taint getTaint()
    {
        return taint;
    }

    public GapDefinition getGap()
    {
        return gap;
    }

    public AccessPathPropagator getParent()
    {
        return parent;
    }

    public Stmt getStmt()
    {
        return stmt;
    }

    public Abstraction getD1()
    {
        return d1;
    }

    public Abstraction getD2()
    {
        return d2;
    }

    public AccessPathPropagator copyWithNewTaint(Taint newTaint)
    {
        return new AccessPathPropagator(newTaint, gap, parent, stmt, d1, d2, inversePropagator);
    }

    public boolean isInversePropagator()
    {
        return inversePropagator;
    }

    public AccessPathPropagator deriveInversePropagator()
    {
        return new AccessPathPropagator(taint, gap, parent, stmt, d1, d2, !inversePropagator);
    }

    public String toString()
    {
        return (new StringBuilder()).append(inversePropagator ? "_" : "").append(taint.toString()).toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (taint != null ? taint.hashCode() : 0);
        result = 31 * result + (gap != null ? gap.hashCode() : 0);
        result = 31 * result + (stmt != null ? stmt.hashCode() : 0);
        result = 31 * result + (d1 != null ? d1.hashCode() : 0);
        result = 31 * result + (d2 != null ? d2.hashCode() : 0);
        result = 31 * result + (inversePropagator ? 1 : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AccessPathPropagator other = (AccessPathPropagator)obj;
        if(taint == null)
        {
            if(other.taint != null)
                return false;
        } else
        if(!taint.equals(other.taint))
            return false;
        if(gap == null)
        {
            if(other.gap != null)
                return false;
        } else
        if(!gap.equals(other.gap))
            return false;
        if(stmt == null)
        {
            if(other.stmt != null)
                return false;
        } else
        if(!stmt.equals(other.stmt))
            return false;
        if(d1 == null)
        {
            if(other.d1 != null)
                return false;
        } else
        if(!d1.equals(other.d1))
            return false;
        if(d2 == null)
        {
            if(other.d2 != null)
                return false;
        } else
        if(!d2.equals(other.d2))
            return false;
        return inversePropagator == other.inversePropagator;
    }

    private final Taint taint;
    private final GapDefinition gap;
    private final AccessPathPropagator parent;
    private final boolean inversePropagator;
    private final Stmt stmt;
    private final Abstraction d1;
    private final Abstraction d2;
}
