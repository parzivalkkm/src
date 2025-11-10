// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointsToSetEqualsWrapper.java

package soot.jimple.spark.sets;

import java.util.Set;
import soot.PointsToSet;

// Referenced classes of package soot.jimple.spark.sets:
//            EqualsSupportingPointsToSet

public class PointsToSetEqualsWrapper
    implements PointsToSet
{

    public PointsToSetEqualsWrapper(EqualsSupportingPointsToSet pts)
    {
        this.pts = pts;
    }

    public EqualsSupportingPointsToSet unwarp()
    {
        return pts;
    }

    public int hashCode()
    {
        return pts.pointsToSetHashCode();
    }

    public boolean equals(Object obj)
    {
        if(this == obj || pts == obj)
        {
            return true;
        } else
        {
            obj = unwrapIfNecessary(obj);
            return pts.pointsToSetEquals(obj);
        }
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
        other = (PointsToSet)unwrapIfNecessary(other);
        return pts.hasNonEmptyIntersection(other);
    }

    public boolean isEmpty()
    {
        return pts.isEmpty();
    }

    public Set possibleClassConstants()
    {
        return pts.possibleClassConstants();
    }

    public Set possibleStringConstants()
    {
        return pts.possibleStringConstants();
    }

    public Set possibleTypes()
    {
        return pts.possibleTypes();
    }

    protected Object unwrapIfNecessary(Object obj)
    {
        if(obj instanceof PointsToSetEqualsWrapper)
        {
            PointsToSetEqualsWrapper wrapper = (PointsToSetEqualsWrapper)obj;
            obj = wrapper.pts;
        }
        return obj;
    }

    public String toString()
    {
        return pts.toString();
    }

    protected EqualsSupportingPointsToSet pts;
}
