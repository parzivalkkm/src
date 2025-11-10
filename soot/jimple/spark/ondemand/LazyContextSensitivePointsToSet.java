// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyContextSensitivePointsToSet.java

package soot.jimple.spark.ondemand;

import java.util.Set;
import soot.Local;
import soot.PointsToSet;
import soot.jimple.spark.sets.EqualsSupportingPointsToSet;

// Referenced classes of package soot.jimple.spark.ondemand:
//            DemandCSPointsTo

public class LazyContextSensitivePointsToSet
    implements EqualsSupportingPointsToSet
{

    public boolean isContextSensitive()
    {
        return isContextSensitive;
    }

    public LazyContextSensitivePointsToSet(Local l, EqualsSupportingPointsToSet contextInsensitiveSet, DemandCSPointsTo demandCSPointsTo)
    {
        local = l;
        _flddelegate = contextInsensitiveSet;
        this.demandCSPointsTo = demandCSPointsTo;
        isContextSensitive = false;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        PointsToSet otherInner;
        if(other instanceof LazyContextSensitivePointsToSet)
            otherInner = ((LazyContextSensitivePointsToSet)other)._flddelegate;
        else
            otherInner = other;
        if(_flddelegate.hasNonEmptyIntersection(otherInner))
        {
            if(other instanceof LazyContextSensitivePointsToSet)
            {
                ((LazyContextSensitivePointsToSet)other).computeContextSensitiveInfo();
                otherInner = ((LazyContextSensitivePointsToSet)other)._flddelegate;
            }
            computeContextSensitiveInfo();
            return _flddelegate.hasNonEmptyIntersection(otherInner);
        } else
        {
            return false;
        }
    }

    public void computeContextSensitiveInfo()
    {
        if(!isContextSensitive)
        {
            _flddelegate = (EqualsSupportingPointsToSet)demandCSPointsTo.doReachingObjects(local);
            isContextSensitive = true;
        }
    }

    public boolean isEmpty()
    {
        return _flddelegate.isEmpty();
    }

    public Set possibleClassConstants()
    {
        return _flddelegate.possibleClassConstants();
    }

    public Set possibleStringConstants()
    {
        return _flddelegate.possibleStringConstants();
    }

    public Set possibleTypes()
    {
        return _flddelegate.possibleTypes();
    }

    public boolean pointsToSetEquals(Object other)
    {
        if(!(other instanceof LazyContextSensitivePointsToSet))
            return false;
        else
            return ((LazyContextSensitivePointsToSet)other)._flddelegate.equals(_flddelegate);
    }

    public int pointsToSetHashCode()
    {
        return _flddelegate.pointsToSetHashCode();
    }

    public EqualsSupportingPointsToSet getDelegate()
    {
        return _flddelegate;
    }

    private EqualsSupportingPointsToSet _flddelegate;
    private final DemandCSPointsTo demandCSPointsTo;
    private final Local local;
    private boolean isContextSensitive;
}
