// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemoryEfficientRasUnion.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.PointsToSet;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            Union

public class MemoryEfficientRasUnion extends Union
{

    public MemoryEfficientRasUnion()
    {
    }

    public boolean isEmpty()
    {
label0:
        {
            if(subsets == null)
                break label0;
            Iterator iterator = subsets.iterator();
            PointsToSet subset;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                subset = (PointsToSet)iterator.next();
            } while(subset.isEmpty());
            return false;
        }
        return true;
    }

    public boolean hasNonEmptyIntersection(PointsToSet other)
    {
label0:
        {
            if(subsets == null)
                return true;
            Iterator iterator = subsets.iterator();
            PointsToSet subset;
label1:
            do
            {
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    subset = (PointsToSet)iterator.next();
                    if(!(other instanceof Union))
                        continue label1;
                } while(!other.hasNonEmptyIntersection(subset));
                return true;
            } while(!subset.hasNonEmptyIntersection(other));
            return true;
        }
        return false;
    }

    public boolean addAll(PointsToSet s)
    {
        if(subsets == null)
            subsets = new HashSet();
        if(s instanceof MemoryEfficientRasUnion)
        {
            MemoryEfficientRasUnion meru = (MemoryEfficientRasUnion)s;
            if(meru.subsets == null || subsets.containsAll(meru.subsets))
                return false;
            else
                return subsets.addAll(meru.subsets);
        } else
        {
            return subsets.add(s);
        }
    }

    public Object clone()
    {
        MemoryEfficientRasUnion ret = new MemoryEfficientRasUnion();
        ret.addAll(this);
        return ret;
    }

    public Set possibleTypes()
    {
        if(subsets == null)
            return Collections.emptySet();
        HashSet ret = new HashSet();
        PointsToSet subset;
        for(Iterator iterator = subsets.iterator(); iterator.hasNext(); ret.addAll(subset.possibleTypes()))
            subset = (PointsToSet)iterator.next();

        return ret;
    }

    public int hashCode()
    {
        int PRIME = 31;
        int result = 1;
        result = 31 * result + (subsets != null ? subsets.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        MemoryEfficientRasUnion other = (MemoryEfficientRasUnion)obj;
        if(subsets == null)
        {
            if(other.subsets != null)
                return false;
        } else
        if(!subsets.equals(other.subsets))
            return false;
        return true;
    }

    public String toString()
    {
        return subsets != null ? subsets.toString() : "[]";
    }

    HashSet subsets;
}
