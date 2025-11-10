// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypedList.java

package polyglot.util;

import java.io.Serializable;
import java.util.*;

// Referenced classes of package polyglot.util:
//            InternalCompilerError, TypedListIterator

public class TypedList
    implements List, Serializable, Cloneable
{

    public static TypedList copy(List list, Class c, boolean immutable)
    {
        return new TypedList(new ArrayList(list), c, immutable);
    }

    public static TypedList copyAndCheck(List list, Class c, boolean immutable)
    {
        if(c != null)
            check(list, c);
        return copy(list, c, immutable);
    }

    public static void check(List list, Class c)
    {
        for(Iterator i = list.iterator(); i.hasNext();)
        {
            Object o = i.next();
            if(o != null && !c.isAssignableFrom(o.getClass()))
                throw new UnsupportedOperationException("Tried to add a " + o.getClass().getName() + " to a list of type " + c.getName());
        }

    }

    public TypedList(List list, Class c, boolean immutable)
    {
        this.immutable = immutable;
        allowed_type = c;
        backing_list = list;
    }

    public Class getAllowedType()
    {
        return allowed_type;
    }

    public TypedList copy()
    {
        return (TypedList)clone();
    }

    public Object clone()
    {
        TypedList l;
        l = (TypedList)super.clone();
        l.backing_list = new ArrayList(backing_list);
        return l;
        CloneNotSupportedException e;
        e;
        throw new InternalCompilerError("Java clone weirdness.");
    }

    public void add(int idx, Object o)
    {
        tryIns(o);
        backing_list.add(idx, o);
    }

    public boolean add(Object o)
    {
        tryIns(o);
        return backing_list.add(o);
    }

    public boolean addAll(int idx, Collection coll)
    {
        tryIns(coll);
        return backing_list.addAll(idx, coll);
    }

    public boolean addAll(Collection coll)
    {
        tryIns(coll);
        return backing_list.addAll(coll);
    }

    public ListIterator listIterator()
    {
        return new TypedListIterator(backing_list.listIterator(), allowed_type, immutable);
    }

    public ListIterator listIterator(int idx)
    {
        return new TypedListIterator(backing_list.listIterator(idx), allowed_type, immutable);
    }

    public Object set(int idx, Object o)
    {
        tryIns(o);
        return backing_list.set(idx, o);
    }

    public List subList(int from, int to)
    {
        return new TypedList(backing_list.subList(from, to), allowed_type, immutable);
    }

    public void clear()
    {
        tryMod();
        backing_list.clear();
    }

    public boolean contains(Object o)
    {
        return backing_list.contains(o);
    }

    public boolean containsAll(Collection coll)
    {
        return backing_list.containsAll(coll);
    }

    public boolean equals(Object o)
    {
        return backing_list.equals(o);
    }

    public Object get(int idx)
    {
        return backing_list.get(idx);
    }

    public int hashCode()
    {
        return backing_list.hashCode();
    }

    public int indexOf(Object o)
    {
        return backing_list.indexOf(o);
    }

    public boolean isEmpty()
    {
        return backing_list.isEmpty();
    }

    public Iterator iterator()
    {
        return listIterator();
    }

    public int lastIndexOf(Object o)
    {
        return backing_list.lastIndexOf(o);
    }

    public Object remove(int idx)
    {
        tryMod();
        return backing_list.remove(idx);
    }

    public boolean remove(Object o)
    {
        tryMod();
        return backing_list.remove(o);
    }

    public boolean removeAll(Collection coll)
    {
        tryMod();
        return backing_list.removeAll(coll);
    }

    public boolean retainAll(Collection coll)
    {
        tryMod();
        return backing_list.retainAll(coll);
    }

    public int size()
    {
        return backing_list.size();
    }

    public Object[] toArray()
    {
        return backing_list.toArray();
    }

    public Object[] toArray(Object oa[])
    {
        return backing_list.toArray(oa);
    }

    public String toString()
    {
        return backing_list.toString();
    }

    private final void tryIns(Object o)
    {
        if(immutable)
            throw new UnsupportedOperationException("Add to an immutable TypedListIterator");
        if(allowed_type != null && !allowed_type.isAssignableFrom(o.getClass()))
        {
            String why = "Tried to add a " + o.getClass().getName() + " to a list of type " + allowed_type.getName();
            throw new UnsupportedOperationException(why);
        } else
        {
            return;
        }
    }

    private final void tryIns(Collection coll)
    {
        if(immutable)
            throw new UnsupportedOperationException("Add to an immutable TypedListIterator");
        for(Iterator it = coll.iterator(); it.hasNext();)
        {
            Object o = it.next();
            if(allowed_type != null && !allowed_type.isAssignableFrom(o.getClass()))
            {
                String why = "Tried to add a " + o.getClass().getName() + " to a list of type " + allowed_type.getName();
                throw new UnsupportedOperationException(why);
            }
        }

    }

    private final void tryMod()
    {
        if(immutable)
            throw new UnsupportedOperationException("Change to an immutable TypedListIterator");
        else
            return;
    }

    static final long serialVersionUID = 0xecb23b108e2d73b6L;
    private Class allowed_type;
    private boolean immutable;
    private List backing_list;
}
