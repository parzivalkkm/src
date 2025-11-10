// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocAndContextSet.java

package soot.jimple.spark.ondemand;

import java.util.*;
import soot.PointsToSet;
import soot.jimple.spark.ondemand.genericutil.ArraySet;
import soot.jimple.spark.ondemand.genericutil.ImmutableStack;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.*;

// Referenced classes of package soot.jimple.spark.ondemand:
//            WrappedPointsToSet, AllocAndContext

public final class AllocAndContextSet extends ArraySet
    implements EqualsSupportingPointsToSet
{

    public AllocAndContextSet()
    {
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        if(other instanceof AllocAndContextSet)
            return nonEmptyHelper((AllocAndContextSet)other);
        if(other instanceof WrappedPointsToSet)
            return hasNonEmptyIntersection(((PointsToSet) (((WrappedPointsToSet)other).getWrapped())));
        if(other instanceof PointsToSetInternal)
            return ((PointsToSetInternal)other).forall(new P2SetVisitor() {

                public void visit(Node n)
                {
label0:
                    {
                        if(returnValue)
                            break label0;
                        Iterator iterator = AllocAndContextSet.this.iterator();
                        AllocAndContext allocAndContext;
                        do
                        {
                            if(!iterator.hasNext())
                                break label0;
                            allocAndContext = (AllocAndContext)iterator.next();
                        } while(!n.equals(allocAndContext.alloc));
                        returnValue = true;
                    }
                }

                final AllocAndContextSet this$0;

            
            {
                this.this$0 = AllocAndContextSet.this;
                super();
            }
            }
);
        else
            throw new UnsupportedOperationException((new StringBuilder()).append("can't check intersection with set of type ").append(other.getClass()).toString());
    }

    private boolean nonEmptyHelper(AllocAndContextSet other)
    {
        Iterator iterator = other.iterator();
_L2:
        AllocAndContext otherAllocAndContext;
        Iterator iterator1;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_108;
        otherAllocAndContext = (AllocAndContext)iterator.next();
        iterator1 = iterator();
_L4:
        if(!iterator1.hasNext()) goto _L2; else goto _L1
_L1:
        AllocAndContext myAllocAndContext = (AllocAndContext)iterator1.next();
        if(!otherAllocAndContext.alloc.equals(myAllocAndContext.alloc)) goto _L4; else goto _L3
_L3:
        ImmutableStack myContext;
        ImmutableStack otherContext;
        myContext = myAllocAndContext.context;
        otherContext = otherAllocAndContext.context;
        if(!myContext.topMatches(otherContext) && !otherContext.topMatches(myContext)) goto _L4; else goto _L5
_L5:
        return true;
        return false;
    }

    public Set possibleClassConstants()
    {
        Set res = new HashSet();
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            AllocAndContext allocAndContext = (AllocAndContext)iterator.next();
            AllocNode n = allocAndContext.alloc;
            if(n instanceof ClassConstantNode)
                res.add(((ClassConstantNode)n).getClassConstant());
            else
                return null;
        }

        return res;
    }

    public Set possibleStringConstants()
    {
        Set res = new HashSet();
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            AllocAndContext allocAndContext = (AllocAndContext)iterator.next();
            AllocNode n = allocAndContext.alloc;
            if(n instanceof StringConstantNode)
                res.add(((StringConstantNode)n).getString());
            else
                return null;
        }

        return res;
    }

    public Set possibleTypes()
    {
        Set res = new HashSet();
        AllocAndContext allocAndContext;
        for(Iterator iterator = iterator(); iterator.hasNext(); res.add(allocAndContext.alloc.getType()))
            allocAndContext = (AllocAndContext)iterator.next();

        return res;
    }

    public int pointsToSetHashCode()
    {
        int PRIME = 31;
        int result = 1;
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            AllocAndContext elem = (AllocAndContext)iterator.next();
            result = 31 * result + elem.hashCode();
        }

        return result;
    }

    public boolean pointsToSetEquals(Object other)
    {
        if(this == other)
            return true;
        if(!(other instanceof AllocAndContextSet))
        {
            return false;
        } else
        {
            AllocAndContextSet otherPts = (AllocAndContextSet)other;
            return superSetOf(otherPts, this) && superSetOf(this, otherPts);
        }
    }

    private boolean superSetOf(AllocAndContextSet onePts, AllocAndContextSet otherPts)
    {
        return onePts.containsAll(otherPts);
    }
}
