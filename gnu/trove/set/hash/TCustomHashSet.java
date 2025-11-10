// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCustomHashSet.java

package gnu.trove.set.hash;

import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.TCustomObjectHash;
import gnu.trove.iterator.hash.TObjectHashIterator;
import gnu.trove.procedure.TObjectProcedure;
import gnu.trove.procedure.array.ToObjectArrayProceedure;
import gnu.trove.strategy.HashingStrategy;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TCustomHashSet extends TCustomObjectHash
    implements Set, Iterable, Externalizable
{
    private final class HashProcedure
        implements TObjectProcedure
    {

        public int getHashCode()
        {
            return h;
        }

        public final boolean execute(Object key)
        {
            h += HashFunctions.hash(key);
            return true;
        }

        private int h;
        final TCustomHashSet this$0;

        private HashProcedure()
        {
            this$0 = TCustomHashSet.this;
            super();
            h = 0;
        }

    }


    public TCustomHashSet()
    {
    }

    public TCustomHashSet(HashingStrategy strategy)
    {
        super(strategy);
    }

    public TCustomHashSet(HashingStrategy strategy, int initialCapacity)
    {
        super(strategy, initialCapacity);
    }

    public TCustomHashSet(HashingStrategy strategy, int initialCapacity, float loadFactor)
    {
        super(strategy, initialCapacity, loadFactor);
    }

    public TCustomHashSet(HashingStrategy strategy, Collection collection)
    {
        this(strategy, collection.size());
        addAll(collection);
    }

    public boolean add(Object obj)
    {
        int index = insertKey(obj);
        if(index < 0)
        {
            return false;
        } else
        {
            postInsertHook(consumeFreeSlot);
            return true;
        }
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof Set))
            return false;
        Set that = (Set)other;
        if(that.size() != size())
            return false;
        else
            return containsAll(that);
    }

    public int hashCode()
    {
        HashProcedure p = new HashProcedure();
        forEach(p);
        return p.getHashCode();
    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        int oldSize = size();
        Object oldSet[] = _set;
        _set = new Object[newCapacity];
        Arrays.fill(_set, FREE);
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            Object o = oldSet[i];
            if(o != FREE && o != REMOVED)
            {
                int index = insertKey(o);
                if(index < 0)
                    throwObjectContractViolation(_set[-index - 1], o, size(), oldSize, oldSet);
            }
        } while(true);
    }

    public Object[] toArray()
    {
        Object result[] = new Object[size()];
        forEach(new ToObjectArrayProceedure(result));
        return result;
    }

    public Object[] toArray(Object a[])
    {
        int size = size();
        if(a.length < size)
            a = (Object[])(Object[])Array.newInstance(((Object) (a)).getClass().getComponentType(), size);
        forEach(new ToObjectArrayProceedure(a));
        if(a.length > size)
            a[size] = null;
        return a;
    }

    public void clear()
    {
        super.clear();
        Arrays.fill(_set, 0, _set.length, FREE);
    }

    public boolean remove(Object obj)
    {
        int index = index(obj);
        if(index >= 0)
        {
            removeAt(index);
            return true;
        } else
        {
            return false;
        }
    }

    public TObjectHashIterator iterator()
    {
        return new TObjectHashIterator(this);
    }

    public boolean containsAll(Collection collection)
    {
        for(Iterator i = collection.iterator(); i.hasNext();)
            if(!contains(i.next()))
                return false;

        return true;
    }

    public boolean addAll(Collection collection)
    {
        boolean changed = false;
        int size = collection.size();
        ensureCapacity(size);
        Iterator it = collection.iterator();
        do
        {
            if(size-- <= 0)
                break;
            if(add(it.next()))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean removeAll(Collection collection)
    {
        boolean changed = false;
        int size = collection.size();
        Iterator it = collection.iterator();
        do
        {
            if(size-- <= 0)
                break;
            if(remove(it.next()))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean retainAll(Collection collection)
    {
        boolean changed = false;
        int size = size();
        Iterator it = iterator();
        do
        {
            if(size-- <= 0)
                break;
            if(!collection.contains(it.next()))
            {
                it.remove();
                changed = true;
            }
        } while(true);
        return changed;
    }

    public String toString()
    {
        final StringBuilder buf = new StringBuilder("{");
        forEach(new TObjectProcedure() {

            public boolean execute(Object value)
            {
                if(first)
                    first = false;
                else
                    buf.append(", ");
                buf.append(value);
                return true;
            }

            private boolean first;
            final StringBuilder val$buf;
            final TCustomHashSet this$0;

            
            {
                this$0 = TCustomHashSet.this;
                buf = stringbuilder;
                super();
                first = true;
            }
        }
);
        buf.append("}");
        return buf.toString();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(1);
        super.writeExternal(out);
        out.writeInt(_size);
        int i = _set.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_set[i] != REMOVED && _set[i] != FREE)
                out.writeObject(_set[i]);
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        byte version = in.readByte();
        if(version != 0)
            super.readExternal(in);
        int size = in.readInt();
        setUp(size);
        while(size-- > 0) 
        {
            Object val = in.readObject();
            add(val);
        }
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    static final long serialVersionUID = 1L;
}
