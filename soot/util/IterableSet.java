// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableSet.java

package soot.util;

import java.util.*;

// Referenced classes of package soot.util:
//            HashChain, UnmodifiableIterableSet

public class IterableSet extends HashChain
    implements Set
{

    public IterableSet(Collection c)
    {
        addAll(c);
    }

    public IterableSet()
    {
    }

    public boolean add(Object o)
    {
        if(o == null)
            throw new IllegalArgumentException("Cannot add \"null\" to an IterableSet.");
        if(contains(o))
            return false;
        else
            return super.add(o);
    }

    public boolean remove(Object o)
    {
        if(o == null || !contains(o))
            return false;
        else
            return super.remove(o);
    }

    public boolean equals(Object o)
    {
        if(o == null)
            return false;
        if(this == o)
            return true;
        if(!(o instanceof IterableSet))
            return false;
        IterableSet other = (IterableSet)o;
        if(size() != other.size())
            return false;
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            if(!other.contains(t))
                return false;
        }

        return true;
    }

    public int hashCode()
    {
        int code = 23 * size();
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            code += t.hashCode();
        }

        return code;
    }

    public Object clone()
    {
        IterableSet s = new IterableSet();
        s.addAll(this);
        return s;
    }

    public boolean isSubsetOf(IterableSet other)
    {
        if(other == null)
            throw new IllegalArgumentException("Cannot set compare an IterableSet with \"null\".");
        if(size() > other.size())
            return false;
        for(Iterator iterator = iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            if(!other.contains(t))
                return false;
        }

        return true;
    }

    public boolean isSupersetOf(IterableSet other)
    {
        if(other == null)
            throw new IllegalArgumentException("Cannot set compare an IterableSet with \"null\".");
        if(size() < other.size())
            return false;
        for(Iterator iterator = other.iterator(); iterator.hasNext();)
        {
            Object t = iterator.next();
            if(!contains(t))
                return false;
        }

        return true;
    }

    public boolean isStrictSubsetOf(IterableSet other)
    {
        if(other == null)
            throw new IllegalArgumentException("Cannot set compare an IterableSet with \"null\".");
        if(size() >= other.size())
            return false;
        else
            return isSubsetOf(other);
    }

    public boolean isStrictSupersetOf(IterableSet other)
    {
        if(other == null)
            throw new IllegalArgumentException("Cannot set compare an IterableSet with \"null\".");
        if(size() <= other.size())
            return false;
        else
            return isSupersetOf(other);
    }

    public boolean intersects(IterableSet other)
    {
label0:
        {
            if(other == null)
                throw new IllegalArgumentException("Cannot set intersect an IterableSet with \"null\".");
            Object t;
            if(other.size() < size())
            {
                Iterator iterator = other.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    t = iterator.next();
                } while(!contains(t));
                return true;
            }
            Iterator iterator1 = iterator();
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                t = iterator1.next();
            } while(!other.contains(t));
            return true;
        }
        return false;
    }

    public IterableSet intersection(IterableSet other)
    {
        if(other == null)
            throw new IllegalArgumentException("Cannot set intersect an IterableSet with \"null\".");
        IterableSet c = new IterableSet();
        if(other.size() < size())
        {
            Iterator iterator = other.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object t = iterator.next();
                if(contains(t))
                    c.add(t);
            } while(true);
        } else
        {
            Iterator iterator1 = iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object t = iterator1.next();
                if(other.contains(t))
                    c.add(t);
            } while(true);
        }
        return c;
    }

    public IterableSet union(IterableSet other)
    {
        if(other == null)
        {
            throw new IllegalArgumentException("Cannot set union an IterableSet with \"null\".");
        } else
        {
            IterableSet c = new IterableSet();
            c.addAll(this);
            c.addAll(other);
            return c;
        }
    }

    public String toString()
    {
        StringBuilder b = new StringBuilder();
        Object t;
        for(Iterator iterator = iterator(); iterator.hasNext(); b.append(t.toString()).append('\n'))
            t = iterator.next();

        return b.toString();
    }

    public UnmodifiableIterableSet asUnmodifiable()
    {
        return new UnmodifiableIterableSet(this);
    }
}
