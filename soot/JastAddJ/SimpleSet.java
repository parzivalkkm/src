// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleSet.java

package soot.JastAddJ;

import java.util.*;

public interface SimpleSet
{
    public static class SimpleSetImpl
        implements SimpleSet
    {

        public int size()
        {
            return internalSet.size();
        }

        public boolean isEmpty()
        {
            return internalSet.isEmpty();
        }

        public SimpleSet add(Object o)
        {
            if(internalSet.contains(o))
            {
                return this;
            } else
            {
                SimpleSetImpl set = new SimpleSetImpl(this);
                set.internalSet.add(o);
                return set;
            }
        }

        public Iterator iterator()
        {
            return internalSet.iterator();
        }

        public boolean contains(Object o)
        {
            return internalSet.contains(o);
        }

        public boolean isSingleton()
        {
            return internalSet.size() == 1;
        }

        public boolean isSingleton(Object o)
        {
            return isSingleton() && contains(o);
        }

        private HashSet internalSet;

        public SimpleSetImpl()
        {
            internalSet = new HashSet(4);
        }

        public SimpleSetImpl(Collection c)
        {
            internalSet = new HashSet(c.size());
            internalSet.addAll(c);
        }

        private SimpleSetImpl(SimpleSetImpl set)
        {
            internalSet = new HashSet(set.internalSet);
        }
    }


    public abstract int size();

    public abstract boolean isEmpty();

    public abstract SimpleSet add(Object obj);

    public abstract Iterator iterator();

    public abstract boolean contains(Object obj);

    public abstract boolean isSingleton();

    public abstract boolean isSingleton(Object obj);

    public static final SimpleSet emptySet = new SimpleSet() {

        public int size()
        {
            return 0;
        }

        public boolean isEmpty()
        {
            return true;
        }

        public SimpleSet add(Object o)
        {
            if(o instanceof SimpleSet)
                return (SimpleSet)o;
            else
                return (new SimpleSetImpl()).add(o);
        }

        public boolean contains(Object o)
        {
            return false;
        }

        public Iterator iterator()
        {
            return Collections.EMPTY_LIST.iterator();
        }

        public boolean isSingleton()
        {
            return false;
        }

        public boolean isSingleton(Object o)
        {
            return false;
        }

    }
;
    public static final SimpleSet fullSet = new SimpleSet() {

        public int size()
        {
            throw new Error("Operation size not supported on the full set");
        }

        public boolean isEmpty()
        {
            return false;
        }

        public SimpleSet add(Object o)
        {
            return this;
        }

        public boolean contains(Object o)
        {
            return true;
        }

        public Iterator iterator()
        {
            throw new Error("Operation iterator not support on the full set");
        }

        public boolean isSingleton()
        {
            return false;
        }

        public boolean isSingleton(Object o)
        {
            return false;
        }

    }
;

}
