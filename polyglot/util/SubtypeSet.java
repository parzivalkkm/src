// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubtypeSet.java

package polyglot.util;

import java.util.*;
import polyglot.types.Type;
import polyglot.types.TypeSystem;

// Referenced classes of package polyglot.util:
//            InternalCompilerError

public class SubtypeSet
    implements Set
{

    public SubtypeSet(TypeSystem ts)
    {
        this(((Type) (ts.Object())));
    }

    public SubtypeSet(Type top)
    {
        v = new Vector();
        ts = top.typeSystem();
        topType = top;
    }

    public SubtypeSet(SubtypeSet s)
    {
        v = new Vector(s.v);
        ts = s.ts;
        topType = s.topType;
    }

    public SubtypeSet(TypeSystem ts, Collection c)
    {
        this(ts);
        addAll(c);
    }

    public SubtypeSet(Type top, Collection c)
    {
        this(top);
        addAll(c);
    }

    public boolean add(Object o)
    {
        if(o == null)
            return false;
        if(o instanceof Type)
        {
            Type type = (Type)o;
            if(ts.isSubtype(type, topType))
            {
                boolean haveToAdd = true;
                Iterator i = v.iterator();
                do
                {
                    if(!i.hasNext())
                        break;
                    Type t = (Type)i.next();
                    if(ts.descendsFrom(t, type))
                        i.remove();
                    if(!ts.isSubtype(type, t))
                        continue;
                    haveToAdd = false;
                    break;
                } while(true);
                if(haveToAdd)
                    v.add(type);
                return haveToAdd;
            }
        }
        throw new InternalCompilerError("Can only add " + topType + "s to the set. Got a " + o);
    }

    public boolean addAll(Collection c)
    {
        if(c == null)
            return false;
        boolean changed = false;
        for(Iterator i = c.iterator(); i.hasNext();)
            changed |= add(i.next());

        return changed;
    }

    public void clear()
    {
        v.clear();
    }

    public boolean contains(Object o)
    {
label0:
        {
            if(!(o instanceof Type))
                break label0;
            Type type = (Type)o;
            Iterator i = v.iterator();
            Type t;
            do
            {
                if(!i.hasNext())
                    break label0;
                t = (Type)i.next();
            } while(!ts.isSubtype(type, t));
            return true;
        }
        return false;
    }

    public boolean containsSubtype(Type type)
    {
        for(Iterator i = v.iterator(); i.hasNext();)
        {
            Type t = (Type)i.next();
            if(ts.isSubtype(type, t) || ts.isSubtype(t, type))
                return true;
        }

        return false;
    }

    public boolean containsAll(Collection c)
    {
        for(Iterator i = c.iterator(); i.hasNext();)
            if(!contains(i.next()))
                return false;

        return true;
    }

    public boolean isEmpty()
    {
        return v.isEmpty();
    }

    public Iterator iterator()
    {
        return v.iterator();
    }

    public boolean remove(Object o)
    {
        Type type = (Type)o;
        boolean removed = false;
        Iterator i = v.iterator();
        do
        {
            if(!i.hasNext())
                break;
            Type t = (Type)i.next();
            if(ts.isSubtype(t, type))
            {
                removed = true;
                i.remove();
            }
        } while(true);
        return removed;
    }

    public boolean removeAll(Collection c)
    {
        boolean changed = false;
        for(Iterator i = c.iterator(); i.hasNext();)
        {
            Object o = i.next();
            changed |= remove(o);
        }

        return changed;
    }

    public boolean retainAll(Collection c)
    {
        throw new UnsupportedOperationException("Not supported");
    }

    public int size()
    {
        return v.size();
    }

    public Object[] toArray()
    {
        return v.toArray();
    }

    public Object[] toArray(Object a[])
    {
        return v.toArray(a);
    }

    public String toString()
    {
        return v.toString();
    }

    Vector v;
    TypeSystem ts;
    Type topType;
}
