// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypedListIterator.java

package polyglot.util;

import java.util.ListIterator;

public class TypedListIterator
    implements ListIterator
{

    public TypedListIterator(ListIterator iter, Class c, boolean immutable)
    {
        this.immutable = immutable;
        allowed_type = c;
        backing_iterator = iter;
    }

    public Class getAllowedType()
    {
        return allowed_type;
    }

    public void add(Object o)
    {
        tryIns(o);
        backing_iterator.add(o);
    }

    public void set(Object o)
    {
        tryIns(o);
        backing_iterator.set(o);
    }

    public boolean hasNext()
    {
        return backing_iterator.hasNext();
    }

    public boolean hasPrevious()
    {
        return backing_iterator.hasPrevious();
    }

    public Object next()
    {
        return backing_iterator.next();
    }

    public int nextIndex()
    {
        return backing_iterator.nextIndex();
    }

    public Object previous()
    {
        return backing_iterator.previous();
    }

    public int previousIndex()
    {
        return backing_iterator.previousIndex();
    }

    public void remove()
    {
        if(immutable)
        {
            throw new UnsupportedOperationException("Remove from an immutable TypedListIterator");
        } else
        {
            backing_iterator.remove();
            return;
        }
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

    private Class allowed_type;
    private boolean immutable;
    private ListIterator backing_iterator;
}
