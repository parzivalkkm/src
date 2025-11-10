// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StmtRWSet.java

package soot.jimple.toolkits.pointer;

import java.util.Collections;
import java.util.Set;
import soot.PointsToSet;
import soot.SootField;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            RWSet, MethodRWSet, FullObjectSet, Union

public class StmtRWSet extends RWSet
{

    public StmtRWSet()
    {
        callsNative = false;
    }

    public String toString()
    {
        return (new StringBuilder()).append("[Field: ").append(field).append(base).append("]\n").toString();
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
        return base != null ? Collections.emptySet() : Collections.singleton(field);
    }

    public Set getFields()
    {
        return base == null ? Collections.emptySet() : Collections.singleton(field);
    }

    public PointsToSet getBaseForField(Object f)
    {
        return field.equals(f) ? base : null;
    }

    public boolean hasNonEmptyIntersection(RWSet other)
    {
        if(field == null)
            return false;
        if(other instanceof StmtRWSet)
        {
            StmtRWSet o = (StmtRWSet)other;
            if(!field.equals(o.field))
                return false;
            if(base == null)
                return o.base == null;
            else
                return Union.hasNonEmptyIntersection(base, o.base);
        }
        if(other instanceof MethodRWSet)
        {
            if(base == null)
                return other.getGlobals().contains(field);
            else
                return Union.hasNonEmptyIntersection(base, other.getBaseForField(field));
        } else
        {
            return other.hasNonEmptyIntersection(this);
        }
    }

    public boolean union(RWSet other)
    {
        throw new RuntimeException("Can't do that");
    }

    public boolean addGlobal(SootField global)
    {
        if(field != null || base != null)
        {
            throw new RuntimeException("Can't do that");
        } else
        {
            field = global;
            return true;
        }
    }

    public boolean addFieldRef(PointsToSet otherBase, Object field)
    {
        if(this.field != null || base != null)
        {
            throw new RuntimeException("Can't do that");
        } else
        {
            this.field = field;
            base = otherBase;
            return true;
        }
    }

    public boolean isEquivTo(RWSet other)
    {
        if(!(other instanceof StmtRWSet))
            return false;
        StmtRWSet o = (StmtRWSet)other;
        if(callsNative != o.callsNative || !field.equals(o.field))
            return false;
        if((base instanceof FullObjectSet) && (o.base instanceof FullObjectSet))
            return true;
        else
            return base == o.base;
    }

    protected Object field;
    protected PointsToSet base;
    protected boolean callsNative;
}
