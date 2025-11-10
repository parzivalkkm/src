// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCharHashSet.java

package gnu.trove.set.hash;

import gnu.trove.TCharCollection;
import gnu.trove.impl.HashFunctions;
import gnu.trove.impl.hash.TCharHash;
import gnu.trove.impl.hash.THashPrimitiveIterator;
import gnu.trove.iterator.TCharIterator;
import gnu.trove.set.TCharSet;
import java.io.*;
import java.util.*;

public class TCharHashSet extends TCharHash
    implements TCharSet, Externalizable
{
    class TCharHashIterator extends THashPrimitiveIterator
        implements TCharIterator
    {

        public char next()
        {
            moveToNextIndex();
            return _hash._set[_index];
        }

        private final TCharHash _hash;
        final TCharHashSet this$0;

        public TCharHashIterator(TCharHash hash)
        {
            this$0 = TCharHashSet.this;
            super(hash);
            _hash = hash;
        }
    }


    public TCharHashSet()
    {
    }

    public TCharHashSet(int initialCapacity)
    {
        super(initialCapacity);
    }

    public TCharHashSet(int initialCapacity, float load_factor)
    {
        super(initialCapacity, load_factor);
    }

    public TCharHashSet(int initial_capacity, float load_factor, char no_entry_value)
    {
        super(initial_capacity, load_factor, no_entry_value);
        if(no_entry_value != 0)
            Arrays.fill(_set, no_entry_value);
    }

    public TCharHashSet(Collection collection)
    {
        this(Math.max(collection.size(), 10));
        addAll(collection);
    }

    public TCharHashSet(TCharCollection collection)
    {
        this(Math.max(collection.size(), 10));
        if(collection instanceof TCharHashSet)
        {
            TCharHashSet hashset = (TCharHashSet)collection;
            _loadFactor = hashset._loadFactor;
            no_entry_value = hashset.no_entry_value;
            if(no_entry_value != 0)
                Arrays.fill(_set, no_entry_value);
            setUp((int)Math.ceil(10F / _loadFactor));
        }
        addAll(collection);
    }

    public TCharHashSet(char array[])
    {
        this(Math.max(array.length, 10));
        addAll(array);
    }

    public TCharIterator iterator()
    {
        return new TCharHashIterator(this);
    }

    public char[] toArray()
    {
        char result[] = new char[size()];
        char set[] = _set;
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

    public char[] toArray(char dest[])
    {
        char set[] = _set;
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

    public boolean add(char val)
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

    public boolean remove(char val)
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
            if(element instanceof Character)
            {
                char c = ((Character)element).charValue();
                if(!contains(c))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TCharCollection collection)
    {
        for(TCharIterator iter = collection.iterator(); iter.hasNext();)
        {
            char element = iter.next();
            if(!contains(element))
                return false;
        }

        return true;
    }

    public boolean containsAll(char array[])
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
            Character element = (Character)i$.next();
            char e = element.charValue();
            if(add(e))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(TCharCollection collection)
    {
        boolean changed = false;
        TCharIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            char element = iter.next();
            if(add(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(char array[])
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
        TCharIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Character.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TCharCollection collection)
    {
        if(this == collection)
            return false;
        boolean modified = false;
        TCharIterator iter = iterator();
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

    public boolean retainAll(char array[])
    {
        boolean changed = false;
        Arrays.sort(array);
        char set[] = _set;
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
            if(element instanceof Character)
            {
                char c = ((Character)element).charValue();
                if(remove(c))
                    changed = true;
            }
        } while(true);
        return changed;
    }

    public boolean removeAll(TCharCollection collection)
    {
        boolean changed = false;
        TCharIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            char element = iter.next();
            if(remove(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean removeAll(char array[])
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
        char set[] = _set;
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
        char oldSet[] = _set;
        byte oldStates[] = _states;
        _set = new char[newCapacity];
        _states = new byte[newCapacity];
        int i = oldCapacity;
        do
        {
            if(i-- <= 0)
                break;
            if(oldStates[i] == 1)
            {
                char o = oldSet[i];
                int index = insertKey(o);
            }
        } while(true);
    }

    public boolean equals(Object other)
    {
        if(!(other instanceof TCharSet))
            return false;
        TCharSet that = (TCharSet)other;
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
        out.writeChar(no_entry_value);
        int i = _states.length;
        do
        {
            if(i-- <= 0)
                break;
            if(_states[i] == 1)
                out.writeChar(_set[i]);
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
            no_entry_value = in.readChar();
            if(no_entry_value != 0)
                Arrays.fill(_set, no_entry_value);
        }
        setUp(size);
        while(size-- > 0) 
        {
            char val = in.readChar();
            add(val);
        }
    }

    static final long serialVersionUID = 1L;
}
