// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrappedPointsToSet.java

package soot.jimple.spark.ondemand;

import java.util.Set;
import soot.PointsToSet;
import soot.jimple.spark.sets.EqualsSupportingPointsToSet;
import soot.jimple.spark.sets.PointsToSetInternal;

// Referenced classes of package soot.jimple.spark.ondemand:
//            AllocAndContextSet

public class WrappedPointsToSet
    implements EqualsSupportingPointsToSet
{

    public PointsToSetInternal getWrapped()
    {
        return wrapped;
    }

    public WrappedPointsToSet(PointsToSetInternal wrapped)
    {
        this.wrapped = wrapped;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        if(other instanceof AllocAndContextSet)
            return other.hasNonEmptyIntersection(this);
        if(other instanceof WrappedPointsToSet)
            return hasNonEmptyIntersection(((PointsToSet) (((WrappedPointsToSet)other).getWrapped())));
        else
            return wrapped.hasNonEmptyIntersection(other);
    }

    public boolean isEmpty()
    {
        return wrapped.isEmpty();
    }

    public Set possibleClassConstants()
    {
        return wrapped.possibleClassConstants();
    }

    public Set possibleStringConstants()
    {
        return wrapped.possibleStringConstants();
    }

    public Set possibleTypes()
    {
        return wrapped.possibleTypes();
    }

    public String toString()
    {
        return wrapped.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj == null)
            return false;
        if(this == obj)
            return true;
        if(obj instanceof WrappedPointsToSet)
        {
            WrappedPointsToSet wrapper = (WrappedPointsToSet)obj;
            return wrapped.equals(wrapper.wrapped);
        } else
        {
            return obj.equals(wrapped);
        }
    }

    public int hashCode()
    {
        return wrapped.hashCode();
    }

    public boolean pointsToSetEquals(Object other)
    {
        if(!(other instanceof EqualsSupportingPointsToSet))
        {
            return false;
        } else
        {
            EqualsSupportingPointsToSet otherPts = (EqualsSupportingPointsToSet)unwrapIfNecessary(other);
            return wrapped.pointsToSetEquals(otherPts);
        }
    }

    public int pointsToSetHashCode()
    {
        return wrapped.pointsToSetHashCode();
    }

    protected Object unwrapIfNecessary(Object obj)
    {
        if(obj instanceof WrappedPointsToSet)
        {
            WrappedPointsToSet wrapper = (WrappedPointsToSet)obj;
            obj = wrapper.wrapped;
        }
        return obj;
    }

    final PointsToSetInternal wrapped;
}
