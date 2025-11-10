// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmallSet.java

package org.objectweb.asm.tree.analysis;

import java.util.*;

final class SmallSet extends AbstractSet
{
    static class IteratorImpl
        implements Iterator
    {

        public boolean hasNext()
        {
            return firstElement != null;
        }

        public Object next()
        {
            if(firstElement == null)
            {
                throw new NoSuchElementException();
            } else
            {
                Object element = firstElement;
                firstElement = secondElement;
                secondElement = null;
                return element;
            }
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        private Object firstElement;
        private Object secondElement;

        IteratorImpl(Object firstElement, Object secondElement)
        {
            this.firstElement = firstElement;
            this.secondElement = secondElement;
        }
    }


    SmallSet()
    {
        element1 = null;
        element2 = null;
    }

    SmallSet(Object element)
    {
        element1 = element;
        element2 = null;
    }

    private SmallSet(Object element1, Object element2)
    {
        this.element1 = element1;
        this.element2 = element2;
    }

    public Iterator iterator()
    {
        return new IteratorImpl(element1, element2);
    }

    public int size()
    {
        if(element1 == null)
            return 0;
        return element2 != null ? 2 : 1;
    }

    Set union(SmallSet otherSet)
    {
        if(otherSet.element1 == element1 && otherSet.element2 == element2 || otherSet.element1 == element2 && otherSet.element2 == element1)
            return this;
        if(otherSet.element1 == null)
            return this;
        if(element1 == null)
            return otherSet;
        if(otherSet.element2 == null)
        {
            if(element2 == null)
                return new SmallSet(element1, otherSet.element1);
            if(otherSet.element1 == element1 || otherSet.element1 == element2)
                return this;
        }
        if(element2 == null && (element1 == otherSet.element1 || element1 == otherSet.element2))
            return otherSet;
        HashSet result = new HashSet(4);
        result.add(element1);
        if(element2 != null)
            result.add(element2);
        result.add(otherSet.element1);
        if(otherSet.element2 != null)
            result.add(otherSet.element2);
        return result;
    }

    private final Object element1;
    private final Object element2;
}
