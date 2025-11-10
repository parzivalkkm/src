// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortArrayList.java

package gnu.trove.list.array;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.list.TShortList;
import gnu.trove.procedure.TShortProcedure;
import java.io.*;
import java.util.*;

public class TShortArrayList
    implements TShortList, Externalizable
{
    class TShortArrayIterator
        implements TShortIterator
    {

        public boolean hasNext()
        {
            return cursor < size();
        }

        public short next()
        {
            try
            {
                short next = get(cursor);
                lastRet = cursor++;
                return next;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new NoSuchElementException();
            }
        }

        public void remove()
        {
            if(lastRet == -1)
                throw new IllegalStateException();
            try
            {
                TShortArrayList.this.remove(lastRet, 1);
                if(lastRet < cursor)
                    cursor--;
                lastRet = -1;
            }
            catch(IndexOutOfBoundsException e)
            {
                throw new ConcurrentModificationException();
            }
        }

        private int cursor;
        int lastRet;
        final TShortArrayList this$0;

        TShortArrayIterator(int index)
        {
            this$0 = TShortArrayList.this;
            super();
            cursor = 0;
            lastRet = -1;
            cursor = index;
        }
    }


    public TShortArrayList()
    {
        this(10, (short)0);
    }

    public TShortArrayList(int capacity)
    {
        this(capacity, (short)0);
    }

    public TShortArrayList(int capacity, short no_entry_value)
    {
        _data = new short[capacity];
        _pos = 0;
        this.no_entry_value = no_entry_value;
    }

    public TShortArrayList(TShortCollection collection)
    {
        this(collection.size());
        addAll(collection);
    }

    public TShortArrayList(short values[])
    {
        this(values.length);
        add(values);
    }

    protected TShortArrayList(short values[], short no_entry_value, boolean wrap)
    {
        if(!wrap)
            throw new IllegalStateException("Wrong call");
        if(values == null)
        {
            throw new IllegalArgumentException("values can not be null");
        } else
        {
            _data = values;
            _pos = values.length;
            this.no_entry_value = no_entry_value;
            return;
        }
    }

    public static TShortArrayList wrap(short values[])
    {
        return wrap(values, (short)0);
    }

    public static TShortArrayList wrap(short values[], short no_entry_value)
    {
        return new TShortArrayList(values, no_entry_value, true) {

            public void ensureCapacity(int capacity)
            {
                if(capacity > _data.length)
                    throw new IllegalStateException("Can not grow ArrayList wrapped external array");
                else
                    return;
            }

        }
;
    }

    public short getNoEntryValue()
    {
        return no_entry_value;
    }

    public void ensureCapacity(int capacity)
    {
        if(capacity > _data.length)
        {
            int newCap = Math.max(_data.length << 1, capacity);
            short tmp[] = new short[newCap];
            System.arraycopy(_data, 0, tmp, 0, _data.length);
            _data = tmp;
        }
    }

    public int size()
    {
        return _pos;
    }

    public boolean isEmpty()
    {
        return _pos == 0;
    }

    public void trimToSize()
    {
        if(_data.length > size())
        {
            short tmp[] = new short[size()];
            toArray(tmp, 0, tmp.length);
            _data = tmp;
        }
    }

    public boolean add(short val)
    {
        ensureCapacity(_pos + 1);
        _data[_pos++] = val;
        return true;
    }

    public void add(short vals[])
    {
        add(vals, 0, vals.length);
    }

    public void add(short vals[], int offset, int length)
    {
        ensureCapacity(_pos + length);
        System.arraycopy(vals, offset, _data, _pos, length);
        _pos += length;
    }

    public void insert(int offset, short value)
    {
        if(offset == _pos)
        {
            add(value);
            return;
        } else
        {
            ensureCapacity(_pos + 1);
            System.arraycopy(_data, offset, _data, offset + 1, _pos - offset);
            _data[offset] = value;
            _pos++;
            return;
        }
    }

    public void insert(int offset, short values[])
    {
        insert(offset, values, 0, values.length);
    }

    public void insert(int offset, short values[], int valOffset, int len)
    {
        if(offset == _pos)
        {
            add(values, valOffset, len);
            return;
        } else
        {
            ensureCapacity(_pos + len);
            System.arraycopy(_data, offset, _data, offset + len, _pos - offset);
            System.arraycopy(values, valOffset, _data, offset, len);
            _pos += len;
            return;
        }
    }

    public short get(int offset)
    {
        if(offset >= _pos)
            throw new ArrayIndexOutOfBoundsException(offset);
        else
            return _data[offset];
    }

    public short getQuick(int offset)
    {
        return _data[offset];
    }

    public short set(int offset, short val)
    {
        if(offset >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            short prev_val = _data[offset];
            _data[offset] = val;
            return prev_val;
        }
    }

    public short replace(int offset, short val)
    {
        if(offset >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            short old = _data[offset];
            _data[offset] = val;
            return old;
        }
    }

    public void set(int offset, short values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, short values[], int valOffset, int length)
    {
        if(offset < 0 || offset + length > _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            System.arraycopy(values, valOffset, _data, offset, length);
            return;
        }
    }

    public void setQuick(int offset, short val)
    {
        _data[offset] = val;
    }

    public void clear()
    {
        clear(10);
    }

    public void clear(int capacity)
    {
        _data = new short[capacity];
        _pos = 0;
    }

    public void reset()
    {
        _pos = 0;
        Arrays.fill(_data, no_entry_value);
    }

    public void resetQuick()
    {
        _pos = 0;
    }

    public boolean remove(short value)
    {
        for(int index = 0; index < _pos; index++)
            if(value == _data[index])
            {
                remove(index, 1);
                return true;
            }

        return false;
    }

    public short removeAt(int offset)
    {
        short old = get(offset);
        remove(offset, 1);
        return old;
    }

    public void remove(int offset, int length)
    {
        if(length == 0)
            return;
        if(offset < 0 || offset >= _pos)
            throw new ArrayIndexOutOfBoundsException(offset);
        if(offset == 0)
            System.arraycopy(_data, length, _data, 0, _pos - length);
        else
        if(_pos - length != offset)
            System.arraycopy(_data, offset + length, _data, offset, _pos - (offset + length));
        _pos -= length;
    }

    public TShortIterator iterator()
    {
        return new TShortArrayIterator(0);
    }

    public boolean containsAll(Collection collection)
    {
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object element = i$.next();
            if(element instanceof Short)
            {
                short c = ((Short)element).shortValue();
                if(!contains(c))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TShortCollection collection)
    {
        if(this == collection)
            return true;
        for(TShortIterator iter = collection.iterator(); iter.hasNext();)
        {
            short element = iter.next();
            if(!contains(element))
                return false;
        }

        return true;
    }

    public boolean containsAll(short array[])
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
            Short element = (Short)i$.next();
            short e = element.shortValue();
            if(add(e))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(TShortCollection collection)
    {
        boolean changed = false;
        TShortIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            short element = iter.next();
            if(add(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(short array[])
    {
        boolean changed = false;
        short arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            short element = arr$[i$];
            if(add(element))
                changed = true;
        }

        return changed;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TShortIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Short.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TShortCollection collection)
    {
        if(this == collection)
            return false;
        boolean modified = false;
        TShortIterator iter = iterator();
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

    public boolean retainAll(short array[])
    {
        boolean changed = false;
        Arrays.sort(array);
        short data[] = _data;
        int i = _pos;
        do
        {
            if(i-- <= 0)
                break;
            if(Arrays.binarySearch(array, data[i]) < 0)
            {
                remove(i, 1);
                changed = true;
            }
        } while(true);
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
            if(element instanceof Short)
            {
                short c = ((Short)element).shortValue();
                if(remove(c))
                    changed = true;
            }
        } while(true);
        return changed;
    }

    public boolean removeAll(TShortCollection collection)
    {
        if(collection == this)
        {
            clear();
            return true;
        }
        boolean changed = false;
        TShortIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            short element = iter.next();
            if(remove(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean removeAll(short array[])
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

    public void transformValues(TShortFunction function)
    {
        for(int i = _pos; i-- > 0;)
            _data[i] = function.execute(_data[i]);

    }

    public void reverse()
    {
        reverse(0, _pos);
    }

    public void reverse(int from, int to)
    {
        if(from == to)
            return;
        if(from > to)
            throw new IllegalArgumentException("from cannot be greater than to");
        int i = from;
        for(int j = to - 1; i < j; j--)
        {
            swap(i, j);
            i++;
        }

    }

    public void shuffle(Random rand)
    {
        for(int i = _pos; i-- > 1;)
            swap(i, rand.nextInt(i));

    }

    private void swap(int i, int j)
    {
        short tmp = _data[i];
        _data[i] = _data[j];
        _data[j] = tmp;
    }

    public TShortList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("end index ").append(end).append(" greater than begin index ").append(begin).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > _data.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(_data.length).toString());
        TShortArrayList list = new TShortArrayList(end - begin);
        for(int i = begin; i < end; i++)
            list.add(_data[i]);

        return list;
    }

    public short[] toArray()
    {
        return toArray(0, _pos);
    }

    public short[] toArray(int offset, int len)
    {
        short rv[] = new short[len];
        toArray(rv, offset, len);
        return rv;
    }

    public short[] toArray(short dest[])
    {
        int len = dest.length;
        if(dest.length > _pos)
        {
            len = _pos;
            dest[len] = no_entry_value;
        }
        toArray(dest, 0, len);
        return dest;
    }

    public short[] toArray(short dest[], int offset, int len)
    {
        if(len == 0)
            return dest;
        if(offset < 0 || offset >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            System.arraycopy(_data, offset, dest, 0, len);
            return dest;
        }
    }

    public short[] toArray(short dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(source_pos);
        } else
        {
            System.arraycopy(_data, source_pos, dest, dest_pos, len);
            return dest;
        }
    }

    public boolean equals(Object other)
    {
        if(other == this)
            return true;
        if(other instanceof TShortArrayList)
        {
            TShortArrayList that = (TShortArrayList)other;
            if(that.size() != size())
                return false;
            for(int i = _pos; i-- > 0;)
                if(_data[i] != that._data[i])
                    return false;

            return true;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        int h = 0;
        for(int i = _pos; i-- > 0;)
            h += HashFunctions.hash(_data[i]);

        return h;
    }

    public boolean forEach(TShortProcedure procedure)
    {
        for(int i = 0; i < _pos; i++)
            if(!procedure.execute(_data[i]))
                return false;

        return true;
    }

    public boolean forEachDescending(TShortProcedure procedure)
    {
        for(int i = _pos; i-- > 0;)
            if(!procedure.execute(_data[i]))
                return false;

        return true;
    }

    public void sort()
    {
        Arrays.sort(_data, 0, _pos);
    }

    public void sort(int fromIndex, int toIndex)
    {
        Arrays.sort(_data, fromIndex, toIndex);
    }

    public void fill(short val)
    {
        Arrays.fill(_data, 0, _pos, val);
    }

    public void fill(int fromIndex, int toIndex, short val)
    {
        if(toIndex > _pos)
        {
            ensureCapacity(toIndex);
            _pos = toIndex;
        }
        Arrays.fill(_data, fromIndex, toIndex, val);
    }

    public int binarySearch(short value)
    {
        return binarySearch(value, 0, _pos);
    }

    public int binarySearch(short value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new ArrayIndexOutOfBoundsException(fromIndex);
        if(toIndex > _pos)
            throw new ArrayIndexOutOfBoundsException(toIndex);
        int low = fromIndex;
        for(int high = toIndex - 1; low <= high;)
        {
            int mid = low + high >>> 1;
            short midVal = _data[mid];
            if(midVal < value)
                low = mid + 1;
            else
            if(midVal > value)
                high = mid - 1;
            else
                return mid;
        }

        return -(low + 1);
    }

    public int indexOf(short value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, short value)
    {
        for(int i = offset; i < _pos; i++)
            if(_data[i] == value)
                return i;

        return -1;
    }

    public int lastIndexOf(short value)
    {
        return lastIndexOf(_pos, value);
    }

    public int lastIndexOf(int offset, short value)
    {
        for(int i = offset; i-- > 0;)
            if(_data[i] == value)
                return i;

        return -1;
    }

    public boolean contains(short value)
    {
        return lastIndexOf(value) >= 0;
    }

    public TShortList grep(TShortProcedure condition)
    {
        TShortArrayList list = new TShortArrayList();
        for(int i = 0; i < _pos; i++)
            if(condition.execute(_data[i]))
                list.add(_data[i]);

        return list;
    }

    public TShortList inverseGrep(TShortProcedure condition)
    {
        TShortArrayList list = new TShortArrayList();
        for(int i = 0; i < _pos; i++)
            if(!condition.execute(_data[i]))
                list.add(_data[i]);

        return list;
    }

    public short max()
    {
        if(size() == 0)
            throw new IllegalStateException("cannot find maximum of an empty list");
        short max = -32768;
        for(int i = 0; i < _pos; i++)
            if(_data[i] > max)
                max = _data[i];

        return max;
    }

    public short min()
    {
        if(size() == 0)
            throw new IllegalStateException("cannot find minimum of an empty list");
        short min = 32767;
        for(int i = 0; i < _pos; i++)
            if(_data[i] < min)
                min = _data[i];

        return min;
    }

    public short sum()
    {
        short sum = 0;
        for(int i = 0; i < _pos; i++)
            sum += _data[i];

        return sum;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        int i = 0;
        for(int end = _pos - 1; i < end; i++)
        {
            buf.append(_data[i]);
            buf.append(", ");
        }

        if(size() > 0)
            buf.append(_data[_pos - 1]);
        buf.append("}");
        return buf.toString();
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeInt(_pos);
        out.writeShort(no_entry_value);
        int len = _data.length;
        out.writeInt(len);
        for(int i = 0; i < len; i++)
            out.writeShort(_data[i]);

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _pos = in.readInt();
        no_entry_value = in.readShort();
        int len = in.readInt();
        _data = new short[len];
        for(int i = 0; i < len; i++)
            _data[i] = in.readShort();

    }

    static final long serialVersionUID = 1L;
    protected short _data[];
    protected int _pos;
    protected static final int DEFAULT_CAPACITY = 10;
    protected short no_entry_value;
}
