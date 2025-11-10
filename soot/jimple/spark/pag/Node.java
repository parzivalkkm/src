// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package soot.jimple.spark.pag;

import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.sets.*;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;
import soot.options.Options;
import soot.util.Numberable;

// Referenced classes of package soot.jimple.spark.pag:
//            VarNode, PAG

public class Node
    implements ReferenceVariable, Numberable
{

    public final int hashCode()
    {
        return number;
    }

    public final boolean equals(Object other)
    {
        return this == other;
    }

    public Type getType()
    {
        return type;
    }

    public void setType(Type type)
    {
        if(TypeManager.isUnresolved(type) && !Options.v().ignore_resolution_errors())
        {
            throw new RuntimeException((new StringBuilder()).append("Unresolved type ").append(type).toString());
        } else
        {
            this.type = type;
            return;
        }
    }

    public Node getReplacement()
    {
        if(replacement != replacement.replacement)
            replacement = replacement.getReplacement();
        return replacement;
    }

    public void mergeWith(Node other)
    {
        if(other.replacement != other)
            throw new RuntimeException("Shouldn't happen");
        Node myRep = getReplacement();
        if(other == myRep)
            return;
        other.replacement = myRep;
        if(other.p2set != p2set && other.p2set != null && !other.p2set.isEmpty())
            if(myRep.p2set == null || myRep.p2set.isEmpty())
                myRep.p2set = other.p2set;
            else
                myRep.p2set.mergeWith(other.p2set);
        other.p2set = null;
        pag.mergedWith(myRep, other);
        if((other instanceof VarNode) && (myRep instanceof VarNode) && ((VarNode)other).isInterProcTarget())
            ((VarNode)myRep).setInterProcTarget();
    }

    public PointsToSetInternal getP2Set()
    {
        if(p2set != null)
            if(replacement != this)
                throw new RuntimeException((new StringBuilder()).append("Node ").append(this).append(" has replacement ").append(replacement).append(" but has p2set").toString());
            else
                return p2set;
        Node rep = getReplacement();
        if(rep == this)
            return EmptyPointsToSet.v();
        else
            return rep.getP2Set();
    }

    public PointsToSetInternal makeP2Set()
    {
        if(p2set != null)
            if(replacement != this)
                throw new RuntimeException((new StringBuilder()).append("Node ").append(this).append(" has replacement ").append(replacement).append(" but has p2set").toString());
            else
                return p2set;
        Node rep = getReplacement();
        if(rep == this)
            p2set = pag.getSetFactory().newSet(type, pag);
        return rep.makeP2Set();
    }

    public PAG getPag()
    {
        return pag;
    }

    public void discardP2Set()
    {
        p2set = null;
    }

    public void setP2Set(PointsToSetInternal ptsInternal)
    {
        p2set = ptsInternal;
    }

    Node(PAG pag, Type type)
    {
        number = 0;
        if(TypeManager.isUnresolved(type) && !Options.v().ignore_resolution_errors())
        {
            throw new RuntimeException((new StringBuilder()).append("Unresolved type ").append(type).toString());
        } else
        {
            this.type = type;
            this.pag = pag;
            replacement = this;
            return;
        }
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    private int number;
    protected Type type;
    protected Node replacement;
    protected PAG pag;
    protected PointsToSetInternal p2set;
}
