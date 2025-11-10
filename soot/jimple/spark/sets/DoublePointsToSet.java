// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoublePointsToSet.java

package soot.jimple.spark.sets;

import java.util.HashSet;
import java.util.Set;
import soot.*;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetFactory, P2SetVisitor

public class DoublePointsToSet extends PointsToSetInternal
{

    public DoublePointsToSet(Type type, PAG pag)
    {
        super(type);
        newSet = G.v().newSetFactory.newSet(type, pag);
        oldSet = G.v().oldSetFactory.newSet(type, pag);
        this.pag = pag;
    }

    public boolean isEmpty()
    {
        return oldSet.isEmpty() && newSet.isEmpty();
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        return oldSet.hasNonEmptyIntersection(other) || newSet.hasNonEmptyIntersection(other);
    }

    public Set possibleTypes()
    {
        Set ret = new HashSet();
        ret.addAll(oldSet.possibleTypes());
        ret.addAll(newSet.possibleTypes());
        return ret;
    }

    public boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if(exclude != null)
            throw new RuntimeException("NYI");
        else
            return newSet.addAll(other, oldSet);
    }

    public boolean forall(P2SetVisitor v)
    {
        oldSet.forall(v);
        newSet.forall(v);
        return v.getReturnValue();
    }

    public boolean add(Node n)
    {
        if(oldSet.contains(n))
            return false;
        else
            return newSet.add(n);
    }

    public PointsToSetInternal getOldSet()
    {
        return oldSet;
    }

    public PointsToSetInternal getNewSet()
    {
        return newSet;
    }

    public void flushNew()
    {
        oldSet.addAll(newSet, null);
        newSet = G.v().newSetFactory.newSet(type, pag);
    }

    public void unFlushNew()
    {
        newSet.addAll(oldSet, null);
        oldSet = G.v().oldSetFactory.newSet(type, pag);
    }

    public void mergeWith(PointsToSetInternal other)
    {
        if(!(other instanceof DoublePointsToSet))
            throw new RuntimeException("NYI");
        final DoublePointsToSet o = (DoublePointsToSet)other;
        if(other.type != null && !other.type.equals(type) || other.type == null && type != null)
        {
            throw new RuntimeException((new StringBuilder()).append("different types ").append(type).append(" and ").append(other.type).toString());
        } else
        {
            PointsToSetInternal newNewSet = G.v().newSetFactory.newSet(type, pag);
            final PointsToSetInternal newOldSet = G.v().oldSetFactory.newSet(type, pag);
            oldSet.forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    if(o.oldSet.contains(n))
                        newOldSet.add(n);
                }

                final DoublePointsToSet val$o;
                final PointsToSetInternal val$newOldSet;
                final DoublePointsToSet this$0;

            
            {
                this.this$0 = DoublePointsToSet.this;
                o = doublepointstoset;
                newOldSet = pointstosetinternal;
                super();
            }
            }
);
            newNewSet.addAll(this, newOldSet);
            newNewSet.addAll(o, newOldSet);
            newSet = newNewSet;
            oldSet = newOldSet;
            return;
        }
    }

    public boolean contains(Node n)
    {
        return oldSet.contains(n) || newSet.contains(n);
    }

    public static P2SetFactory getFactory(P2SetFactory newFactory, P2SetFactory oldFactory)
    {
        G.v().newSetFactory = newFactory;
        G.v().oldSetFactory = oldFactory;
        return defaultP2SetFactory;
    }

    private static P2SetFactory defaultP2SetFactory = new P2SetFactory() {

        public PointsToSetInternal newSet(Type type, PAG pag)
        {
            return new DoublePointsToSet(type, pag);
        }

    }
;
    private PAG pag;
    protected PointsToSetInternal newSet;
    protected PointsToSetInternal oldSet;

}
