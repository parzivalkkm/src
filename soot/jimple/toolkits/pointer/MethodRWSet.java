// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodRWSet.java

package soot.jimple.toolkits.pointer;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            RWSet, StmtRWSet, FullObjectSet, Union, 
//            UnionFactory

public class MethodRWSet extends RWSet
{

    public MethodRWSet()
    {
        callsNative = false;
        isFull = false;
    }

    public String toString()
    {
        StringBuilder ret = new StringBuilder();
        boolean empty = true;
        if(fields != null)
        {
            for(Iterator iterator = fields.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
                ret.append("[Field: ").append(e.getKey()).append(' ').append(e.getValue()).append("]\n");
                empty = false;
            }

        }
        if(globals != null)
        {
            for(Iterator iterator1 = globals.iterator(); iterator1.hasNext();)
            {
                SootField global = (SootField)iterator1.next();
                ret.append("[Global: ").append(global).append("]\n");
                empty = false;
            }

        }
        if(empty)
            ret.append("empty");
        return ret.toString();
    }

    public int size()
    {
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
        if(isFull)
            return G.v().MethodRWSet_allGlobals;
        else
            return globals != null ? globals : Collections.emptySet();
    }

    public Set getFields()
    {
        if(isFull)
            return G.v().MethodRWSet_allFields;
        else
            return fields != null ? fields.keySet() : Collections.emptySet();
    }

    public PointsToSet getBaseForField(Object f)
    {
        if(isFull)
            return FullObjectSet.v();
        else
            return fields != null ? (PointsToSet)fields.get(f) : null;
    }

    public boolean hasNonEmptyIntersection(RWSet oth)
    {
        MethodRWSet other;
label0:
        {
            if(isFull)
                return oth != null;
            if(!(oth instanceof MethodRWSet))
                return oth.hasNonEmptyIntersection(this);
            other = (MethodRWSet)oth;
            if(globals == null || other.globals == null || globals.isEmpty() || other.globals.isEmpty())
                break label0;
            Iterator iterator = other.globals.iterator();
            SootField next;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                next = (SootField)iterator.next();
            } while(!globals.contains(next));
            return true;
        }
label1:
        {
            if(fields == null || other.fields == null || fields.isEmpty() || other.fields.isEmpty())
                break label1;
            Iterator iterator1 = other.fields.keySet().iterator();
            Object field;
            do
            {
                if(!iterator1.hasNext())
                    break label1;
                field = iterator1.next();
            } while(!fields.containsKey(field) || !Union.hasNonEmptyIntersection(getBaseForField(field), other.getBaseForField(field)));
            return true;
        }
        return false;
    }

    public boolean union(RWSet other)
    {
        if(other == null || isFull)
            return false;
        boolean ret = false;
        if(other instanceof MethodRWSet)
        {
            MethodRWSet o = (MethodRWSet)other;
            if(o.getCallsNative())
            {
                ret = (!getCallsNative()) | ret;
                setCallsNative();
            }
            if(o.isFull)
            {
                ret = (!isFull) | ret;
                isFull = true;
                throw new RuntimeException((new StringBuilder()).append("attempt to add full set ").append(o).append(" into ").append(this).toString());
            }
            if(o.globals != null)
            {
                if(globals == null)
                    globals = new HashSet();
                ret = globals.addAll(o.globals) | ret;
                if(globals.size() > 0x7fffffff)
                {
                    globals = null;
                    isFull = true;
                    throw new RuntimeException((new StringBuilder()).append("attempt to add full set ").append(o).append(" into ").append(this).toString());
                }
            }
            if(o.fields != null)
            {
                for(Iterator iterator = o.fields.keySet().iterator(); iterator.hasNext();)
                {
                    Object field = iterator.next();
                    ret = addFieldRef(o.getBaseForField(field), field) | ret;
                }

            }
        } else
        {
            StmtRWSet oth = (StmtRWSet)other;
            if(oth.base != null)
                ret = addFieldRef(oth.base, oth.field) | ret;
            else
            if(oth.field != null)
                ret = addGlobal((SootField)oth.field) | ret;
        }
        if(!getCallsNative() && other.getCallsNative())
        {
            setCallsNative();
            return true;
        } else
        {
            return ret;
        }
    }

    public boolean addGlobal(SootField global)
    {
        if(globals == null)
            globals = new HashSet();
        boolean ret = globals.add(global);
        if(globals.size() > 0x7fffffff)
        {
            globals = null;
            isFull = true;
            throw new RuntimeException((new StringBuilder()).append("attempt to add more than 2147483647 globals into ").append(this).toString());
        } else
        {
            return ret;
        }
    }

    public boolean addFieldRef(PointsToSet otherBase, Object field)
    {
        boolean ret = false;
        if(fields == null)
            fields = new HashMap();
        PointsToSet base = getBaseForField(field);
        if(base instanceof FullObjectSet)
            return false;
        if(otherBase instanceof FullObjectSet)
        {
            fields.put(field, otherBase);
            return true;
        }
        if(otherBase.equals(base))
            return false;
        Union u;
        if(base == null || !(base instanceof Union))
        {
            u = G.v().Union_factory.newUnion();
            if(base != null)
                u.addAll(base);
            fields.put(field, u);
            if(base == null)
                addedField(fields.size());
            ret = true;
            if(fields.keySet().size() > 0x7fffffff)
            {
                fields = null;
                isFull = true;
                throw new RuntimeException((new StringBuilder()).append("attempt to add more than 2147483647 fields into ").append(this).toString());
            }
        } else
        {
            u = (Union)base;
        }
        ret = u.addAll(otherBase) | ret;
        return ret;
    }

    static void addedField(int i)
    {
    }

    public boolean isEquivTo(RWSet other)
    {
        return other == this;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/MethodRWSet);
    public static final int MAX_SIZE = 0x7fffffff;
    public Set globals;
    public Map fields;
    protected boolean callsNative;
    protected boolean isFull;

}
