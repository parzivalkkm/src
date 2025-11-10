// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointsToSetInternal.java

package soot.jimple.spark.sets;

import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.jimple.toolkits.pointer.FullObjectSet;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.spark.sets:
//            DoublePointsToSet, EmptyPointsToSet, EqualsSupportingPointsToSet, P2SetVisitor

public abstract class PointsToSetInternal
    implements PointsToSet, EqualsSupportingPointsToSet
{
    public static abstract class P2SetVisitorInt extends P2SetVisitor
    {

        protected int intValue;

        public P2SetVisitorInt(int i)
        {
            intValue = 1;
        }
    }

    public static abstract class P2SetVisitorDefaultTrue extends P2SetVisitor
    {

        public P2SetVisitorDefaultTrue()
        {
            returnValue = true;
        }
    }


    public boolean addAll(PointsToSetInternal other, final PointsToSetInternal exclude)
    {
        if(other instanceof DoublePointsToSet)
            return addAll(other.getNewSet(), exclude) | addAll(other.getOldSet(), exclude);
        if(other instanceof EmptyPointsToSet)
            return false;
        if(exclude instanceof EmptyPointsToSet)
            return addAll(other, null);
        if(!G.v().PointsToSetInternal_warnedAlready)
        {
            logger.warn("using default implementation of addAll. You should implement a faster specialized implementation.");
            logger.debug((new StringBuilder()).append("this is of type ").append(getClass().getName()).toString());
            logger.debug((new StringBuilder()).append("other is of type ").append(other.getClass().getName()).toString());
            if(exclude == null)
                logger.debug("exclude is null");
            else
                logger.debug((new StringBuilder()).append("exclude is of type ").append(exclude.getClass().getName()).toString());
            G.v().PointsToSetInternal_warnedAlready = true;
        }
        return other.forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                if(exclude == null || !exclude.contains(n))
                    returnValue = add(n) | returnValue;
            }

            final PointsToSetInternal val$exclude;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                exclude = pointstosetinternal;
                super();
            }
        }
);
    }

    public abstract boolean forall(P2SetVisitor p2setvisitor);

    public abstract boolean add(Node node);

    public PointsToSetInternal getNewSet()
    {
        return this;
    }

    public PointsToSetInternal getOldSet()
    {
        return EmptyPointsToSet.v();
    }

    public void flushNew()
    {
    }

    public void unFlushNew()
    {
    }

    public void mergeWith(PointsToSetInternal other)
    {
        addAll(other, null);
    }

    public abstract boolean contains(Node node);

    public PointsToSetInternal(Type type)
    {
        this.type = type;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        if(other instanceof PointsToSetInternal)
        {
            final PointsToSetInternal o = (PointsToSetInternal)other;
            return forall(new P2SetVisitor() {

                public void visit(Node n)
                {
                    if(o.contains(n))
                        returnValue = true;
                }

                final PointsToSetInternal val$o;
                final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                o = pointstosetinternal;
                super();
            }
            }
);
        }
        if(other instanceof FullObjectSet)
        {
            FullObjectSet fos = (FullObjectSet)other;
            return fos.possibleTypes().contains(type);
        } else
        {
            return false;
        }
    }

    public Set possibleTypes()
    {
        final HashSet ret = new HashSet();
        forall(new P2SetVisitor() {

            public void visit(Node n)
            {
                Type t = n.getType();
                if(t instanceof RefType)
                {
                    RefType rt = (RefType)t;
                    if(rt.getSootClass().isAbstract())
                        return;
                }
                ret.add(t);
            }

            final HashSet val$ret;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                ret = hashset;
                super();
            }
        }
);
        return ret;
    }

    public Type getType()
    {
        return type;
    }

    public void setType(Type type)
    {
        this.type = type;
    }

    public int size()
    {
        final int ret[] = new int[1];
        forall(new P2SetVisitor() {

            public void visit(Node n)
            {
                ret[0]++;
            }

            final int val$ret[];
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                ret = ai;
                super();
            }
        }
);
        return ret[0];
    }

    public String toString()
    {
        final StringBuffer ret = new StringBuffer();
        forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                ret.append((new StringBuilder()).append("").append(n).append(",").toString());
            }

            final StringBuffer val$ret;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                ret = stringbuffer;
                super();
            }
        }
);
        return ret.toString();
    }

    public Set possibleStringConstants()
    {
        final HashSet ret = new HashSet();
        return forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                if(n instanceof StringConstantNode)
                    ret.add(((StringConstantNode)n).getString());
                else
                    returnValue = true;
            }

            final HashSet val$ret;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                ret = hashset;
                super();
            }
        }
) ? null : ret;
    }

    public Set possibleClassConstants()
    {
        final HashSet ret = new HashSet();
        return forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                if(n instanceof ClassConstantNode)
                    ret.add(((ClassConstantNode)n).getClassConstant());
                else
                    returnValue = true;
            }

            final HashSet val$ret;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                ret = hashset;
                super();
            }
        }
) ? null : ret;
    }

    protected BitVector getBitMask(PointsToSetInternal other, PAG pag)
    {
        BitVector mask = null;
        TypeManager typeManager = pag.getTypeManager();
        if(!typeManager.castNeverFails(other.getType(), getType()))
            mask = typeManager.get(getType());
        return mask;
    }

    public int pointsToSetHashCode()
    {
        P2SetVisitorInt visitor = new P2SetVisitorInt(1) {

            public void visit(Node n)
            {
                intValue = 31 * intValue + n.hashCode();
            }

            final int PRIME = 31;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                super(i);
            }
        }
;
        forall(visitor);
        return visitor.intValue;
    }

    public boolean pointsToSetEquals(Object other)
    {
        if(this == other)
            return true;
        if(!(other instanceof PointsToSetInternal))
        {
            return false;
        } else
        {
            PointsToSetInternal otherPts = (PointsToSetInternal)other;
            return superSetOf(otherPts, this) && superSetOf(this, otherPts);
        }
    }

    private boolean superSetOf(PointsToSetInternal onePts, final PointsToSetInternal otherPts)
    {
        return onePts.forall(new P2SetVisitorDefaultTrue() {

            public final void visit(Node n)
            {
                returnValue = returnValue && otherPts.contains(n);
            }

            final PointsToSetInternal val$otherPts;
            final PointsToSetInternal this$0;

            
            {
                this.this$0 = PointsToSetInternal.this;
                otherPts = pointstosetinternal;
                super();
            }
        }
);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/sets/PointsToSetInternal);
    protected Type type;

}
