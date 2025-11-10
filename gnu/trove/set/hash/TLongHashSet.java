// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLongHashSet.java

package gnu.trove.set.hash;

import gnu.trove.TLongCollection;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.THashPrimitiveIterator;
import gnu.trove.impl.hash.TLongHash;
import gnu.trove.iterator.TLongIterator;
import gnu.trove.set.TLongSet;
import java.io.*;
import java.util.*;

public class TLongHashSet extends TLongHash
    implements TLongSet, Externalizable
{
    class TLongHashIterator extends THashPrimitiveIterator
        implements TLongIterator
    {

        public long next()
        {
            moveToNextIndex();
            return _hash._set[_index];
        }

        private final TLongHash _hash;
        final TLongHashSet this$0;

        public TLongHashIterator(TLongHash hash)
        {
            this$0 = TLongHashSet.this;
            super(hash);
            _hash = hash;
        }
    }


    public TLongHashSet()
    {
    }

    public TLongHashSet(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TLongHashSet(int initialCapacity, float load_factor)
    {
        super(initialCapacity, load_factor);
    }

    public TLongHashSet(int initial_capacity, float load_factor, long no_entry_value)
    {
        super(initial_capacity, load_factor, no_entry_value);
        if(no_entry_value != 0L)
            Arrays.fill(_set, no_entry_value);
    }

    public TLongHashSet(Collection collection)
    {
        this(Math.max(collection.size(), 10));
        addAll(collection);
    }

    public TLongHashSet(TLongCollection collection)
    {
        this(Math.max(collection.size(), 10));
        if(collection instanceof TLongHashSet)
        {
            TLongHashSet hashset = (TLongHashSet)collection;
            _loadFactor = hashset._loadFactor;
            no_entry_value = hashset.no_entry_value;
            if(no_entry_value != 0L)
                Arrays.fill(_set, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        addAll(collection);
    }

    public TLongHashSet(long array[])
    {
        this(Math.max(array.length, 10));
        addAll(array);
    }

    public TLongIterator iterator()
    {
        return new TLongHashIterator(this);
    }

    public long[] toArray()
    {
        long result[] = new long[size()];
        long set[] = _set;
        byte states[] = _states;
        int i = states.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                result[j++] = set[i];
        } while(true);
        return result;
    }

    public long[] toArray(long dest[])
    {
        long set[] = _set;
        byte states[] = _states;
        int i = states.length;
        int j = 0;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1)
                dest[j++] = set[i];
        } while(true);
        if(dest.length > _size)
            dest[_size] = no_entry_value;
        return dest;
    }

    public boolean add(long val)
    {
        int index = insertKey(val);
        if(index < 0)
        {
            return false;
        } else
        {
            postInsertHook(consumeFreeSlot);
            return true;
        }
    }

    public boolean remove(long val)
    {
        int index = index(val);
        if(index >= 0)
        {
            removeAt(index);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean containsAll(Collection collection)
    {
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object element = i$.next();
            if(element instanceof Long)
            {
                long c = ((Long)element).longValue();
                if(!contains(c))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TLongCollection collection)
    {
        for(TLongIterator iter = collection.iterator(); iter.hasNext();)
        {
            long element = iter.next();
            if(!contains(element))
                return false;
        }

        return true;
    }

    public boolean containsAll(long array[])
    {
        for(int i = array.length; i-- > 0;)
            if(!contains(array[i]))
                return false;

        return true;
    }

    public boolean addAll(Collection collection)
    {
        boolean changed = false;
        Iterator i$ = collection.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Long element = (Long)i$.next();
            long e = element.longValue();
            if(add(e))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(TLongCollection collection)
    {
        boolean changed = false;
        TLongIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            long element = iter.next();
            if(add(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(long array[])
    {
        boolean changed = false;
        int i = array.length;
        do
        {
            if(i-- <= 0)
                break;
            if(add(array[i]))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TLongIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Long.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TLongCollection collection)
    {
        if(this == collection)
            return false;
        boolean modified = false;
        TLongIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(iter.next()))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(long array[])
    {
        boolean changed = false;
        Arrays.sort(array);
        long set[] = _set;
        byte states[] = _states;
        _autoCompactTemporaryDisable = true;
        int i = set.length;
        do
        {
            if(i-- <= 0)
                break;
            if(states[i] == 1 && Arrays.binarySearch(array, set[i]) < 0)
            {
                removeAt(i);
                changed = true;
            }
        } while(true);
        _autoCompactTemporaryDisable = false;
        return changed;
    }

    public boolean removeAll(Collection collection)
    {
        boolean changed = false;
        Iterator i$ = collection.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Object element = i$.next();
            if(element instanceof Long)
            {
                long c = ((Long)element).longValue();
                if(remove(c))
                    changed = true;
            }
        } while(true);
        return changed;
    }

    public boolean removeAll(TLongCollection collection)
    {
        boolean changed = false;
        TLongIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            long element = iter.next();
            if(remove(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean removeAll(long array[])
    {
        boolean changed = false;
        int i = array.length;
        do
        {
            if(i-- <= 0)
                break;
            if(remove(array[i]))
                changed = true;
        } while(true);
        return changed;
    }

    public void clear()
    {
        super.clear();
        long set[] = _set;
        byte states[] = _states;
        for(int i = set.length; i-- > 0;)
        {
            set[i] = no_entry_value;
            states[i] = 0;
        }

    }

    protected void rehash(int newCapacity)
    {
        int oldCapacity = _set.length;
        long oldSet[] = _set;
        byte oldStates[] = _states;
        _set = new long[newCapacity];
        _states = new byte[newCapacity];
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            if(oldStates[i] == 1)
            {
                long o = oldSet[i];
                int index = insertKey(o);
            }
        } while(true);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TLongSet))
            return false;
        TLongSet that = (TLongSet)other;
        if(that.size() != size())
            return false;
        for(int i = _states.length; i-- > 0;)
            if(_states[i] == 1 && !that.contains(_set[i]))
                return false;

        return true;
    }

    public int hashCode()
    {
        int hashcode = 0;
        int i = _states.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
                hashcode += HashFunctions.hash(_set[i]);
        } while(true);
        return hashcode;
    }

    public String toString()
    {
        StringBuilder buffy = new StringBuilder(_size * 2 + 2);
        buffy.append("{");
        int i = _states.length;
        int j = 1;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
            {
                buffy.append(_set[i]);
                if(j++ < _size)
                    buffy.append(",");
            }
        } while(true);
        buffy.append("}");
        return buffy.toString();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(1);
        super.writeExternal(out);
        out.writeInt(_size);
        out.writeFloat(_loadFactor);
        out.writeLong(no_entry_value);
        int i = _states.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
                out.writeLong(_set[i]);
        } while(true);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        int version = in.readByte();
        super.readExternal(in);
        int size = in.readInt();
        if(version >= 1)
        {
            _loadFactor = in.readFloat();
            no_entry_value = in.readLong();
            if(no_entry_value != 0L)
                Arrays.fill(_set, no_entry_value);
        }
        setUp(size);
        while(size-- > 0) 
        {
            long val = in.readLong();
            add(val);
        }
    }

    static final long serialVersionUID = 1L;
}
