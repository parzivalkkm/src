// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SiteRWSet.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            RWSet, Union, UnionFactory

public class SiteRWSet extends RWSet
{

    public SiteRWSet()
    {
        sets = new HashSet();
        callsNative = false;
    }

    public int size()
    {
        Set globals = getGlobals();
        Set fields = getFields();
        if(globals == null)
            return fields != null ? fields.size() : 0;
        if(fields == null)
            return globals.size();
        else
            return globals.size() + fields.size();
    }

    public String toString()
    {
        StringBuilder ret = new StringBuilder("SiteRWSet: ");
        boolean empty = true;
        for(Iterator iterator = sets.iterator(); iterator.hasNext();)
        {
            RWSet key = (RWSet)iterator.next();
            ret.append(key.toString());
            empty = false;
        }

        if(empty)
            ret.append("empty");
        return ret.toString();
    }

    public boolean getCallsNative()
    {
        return callsNative;
    }

    public boolean setCallsNative()
    {
        boolean ret = !callsNative;
        callsNative = true;
        return ret;
    }

    public Set getGlobals()
    {
        HashSet ret = new HashSet();
        RWSet s;
        for(Iterator iterator = sets.iterator(); iterator.hasNext(); ret.addAll(s.getGlobals()))
            s = (RWSet)iterator.next();

        return ret;
    }

    public Set getFields()
    {
        HashSet ret = new HashSet();
        RWSet s;
        for(Iterator iterator = sets.iterator(); iterator.hasNext(); ret.addAll(s.getFields()))
            s = (RWSet)iterator.next();

        return ret;
    }

    public PointsToSet getBaseForField(Object f)
    {
        Union ret = null;
        Iterator iterator = sets.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            RWSet s = (RWSet)iterator.next();
            PointsToSet os = s.getBaseForField(f);
            if(os != null && !os.isEmpty())
            {
                if(ret == null)
                    ret = G.v().Union_factory.newUnion();
                ret.addAll(os);
            }
        } while(true);
        return ret;
    }

    public boolean hasNonEmptyIntersection(RWSet oth)
    {
        if(sets.contains(oth))
            return true;
        for(Iterator iterator = sets.iterator(); iterator.hasNext();)
        {
            RWSet s = (RWSet)iterator.next();
            if(oth.hasNonEmptyIntersection(s))
                return true;
        }

        return false;
    }

    public boolean union(RWSet other)
    {
        if(other == null)
            return false;
        boolean ret = false;
        if(other.getCallsNative())
            ret = setCallsNative();
        if(other.getFields().isEmpty() && other.getGlobals().isEmpty())
            return ret;
        else
            return sets.add(other) | ret;
    }

    public boolean addGlobal(SootField global)
    {
        throw new RuntimeException("Not implemented; try MethodRWSet");
    }

    public boolean addFieldRef(PointsToSet otherBase, Object field)
    {
        throw new RuntimeException("Not implemented; try MethodRWSet");
    }

    public boolean isEquivTo(RWSet other)
    {
        if(!(other instanceof SiteRWSet))
            return false;
        SiteRWSet o = (SiteRWSet)other;
        if(o.callsNative != callsNative)
            return false;
        else
            return o.sets.equals(sets);
    }

    public HashSet sets;
    protected boolean callsNative;
}
