// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleArrayList.java

package gnu.trove.list.array;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.list.TDoubleList;
import gnu.trove.procedure.TDoubleProcedure;
import java.io.*;
import java.util.*;

public class TDoubleArrayList
    implements TDoubleList, Externalizable
{
    class TDoubleArrayIterator
        implements TDoubleIterator
    {

        public boolean hasNext()
        {
            return cursor < size();
        }

        public double next()
        {
            try
            {
                double next = get(cursor);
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
                TDoubleArrayList.this.remove(lastRet, 1);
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
        final TDoubleArrayList this$0;

        TDoubleArrayIterator(int index)
        {
            this$0 = TDoubleArrayList.this;
            super();
            cursor = 0;
            lastRet = -1;
            cursor = index;
        }
    }


    public TDoubleArrayList()
    {
        this(10, 0.0D);
    }

    public TDoubleArrayList(int capacity)
    {
        this(capacity, 0.0D);
    }

    public TDoubleArrayList(int capacity, double no_entry_value)
    {
        _data = new double[capacity];
        _pos = 0;
        this.no_entry_value = no_entry_value;
    }

    public TDoubleArrayList(TDoubleCollection collection)
    {
        this(collection.size());
        addAll(collection);
    }

    public TDoubleArrayList(double values[])
    {
        this(values.length);
        add(values);
    }

    protected TDoubleArrayList(double values[], double no_entry_value, boolean wrap)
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

    public static TDoubleArrayList wrap(double values[])
    {
        return wrap(values, 0.0D);
    }

    public static TDoubleArrayList wrap(double values[], double no_entry_value)
    {
        return new TDoubleArrayList(values, no_entry_value, true) {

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

    public double getNoEntryValue()
    {
        return no_entry_value;
    }

    public void ensureCapacity(int capacity)
    {
        if(capacity > _data.length)
        {
            int newCap = Math.max(_data.length << 1, capacity);
            double tmp[] = new double[newCap];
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
            double tmp[] = new double[size()];
            toArray(tmp, 0, tmp.length);
            _data = tmp;
        }
    }

    public boolean add(double val)
    {
        ensureCapacity(_pos + 1);
        _data[_pos++] = val;
        return true;
    }

    public void add(double vals[])
    {
        add(vals, 0, vals.length);
    }

    public void add(double vals[], int offset, int length)
    {
        ensureCapacity(_pos + length);
        System.arraycopy(vals, offset, _data, _pos, length);
        _pos += length;
    }

    public void insert(int offset, double value)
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

    public void insert(int offset, double values[])
    {
        insert(offset, values, 0, values.length);
    }

    public void insert(int offset, double values[], int valOffset, int len)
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

    public double get(int offset)
    {
        if(offset >= _pos)
            throw new ArrayIndexOutOfBoundsException(offset);
        else
            return _data[offset];
    }

    public double getQuick(int offset)
    {
        return _data[offset];
    }

    public double set(int offset, double val)
    {
        if(offset >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            double prev_val = _data[offset];
            _data[offset] = val;
            return prev_val;
        }
    }

    public double replace(int offset, double val)
    {
        if(offset >= _pos)
        {
            throw new ArrayIndexOutOfBoundsException(offset);
        } else
        {
            double old = _data[offset];
            _data[offset] = val;
            return old;
        }
    }

    public void set(int offset, double values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, double values[], int valOffset, int length)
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

    public void setQuick(int offset, double val)
    {
        _data[offset] = val;
    }

    public void clear()
    {
        clear(10);
    }

    public void clear(int capacity)
    {
        _data = new double[capacity];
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

    public boolean remove(double value)
    {
        for(int index = 0; index < _pos; index++)
            if(value == _data[index])
            {
                remove(index, 1);
                return true;
            }

        return false;
    }

    public double removeAt(int offset)
    {
        double old = get(offset);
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

    public TDoubleIterator iterator()
    {
        return new TDoubleArrayIterator(0);
    }

    public boolean containsAll(Collection collection)
    {
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object element = i$.next();
            if(element instanceof Double)
            {
                double c = ((Double)element).doubleValue();
                if(!contains(c))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TDoubleCollection collection)
    {
        if(this == collection)
            return true;
        for(TDoubleIterator iter = collection.iterator(); iter.hasNext();)
        {
            double element = iter.next();
            if(!contains(element))
                return false;
        }

        return true;
    }

    public boolean containsAll(double array[])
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
            Double element = (Double)i$.next();
            double e = element.doubleValue();
            if(add(e))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(TDoubleCollection collection)
    {
        boolean changed = false;
        TDoubleIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            double element = iter.next();
            if(add(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean addAll(double array[])
    {
        boolean changed = false;
        double arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double element = arr$[i$];
            if(add(element))
                changed = true;
        }

        return changed;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TDoubleIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Double.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TDoubleCollection collection)
    {
        if(this == collection)
            return false;
        boolean modified = false;
        TDoubleIterator iter = iterator();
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

    public boolean retainAll(double array[])
    {
        boolean changed = false;
        Arrays.sort(array);
        double data[] = _data;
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
            if(element instanceof Double)
            {
                double c = ((Double)element).doubleValue();
                if(remove(c))
                    changed = true;
            }
        } while(true);
        return changed;
    }

    public boolean removeAll(TDoubleCollection collection)
    {
        if(collection == this)
        {
            clear();
            return true;
        }
        boolean changed = false;
        TDoubleIterator iter = collection.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            double element = iter.next();
            if(remove(element))
                changed = true;
        } while(true);
        return changed;
    }

    public boolean removeAll(double array[])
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

    public void transformValues(TDoubleFunction function)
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
        double tmp = _data[i];
        _data[i] = _data[j];
        _data[j] = tmp;
    }

    public TDoubleList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("end index ").append(end).append(" greater than begin index ").append(begin).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > _data.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(_data.length).toString());
        TDoubleArrayList list = new TDoubleArrayList(end - begin);
        for(int i = begin; i < end; i++)
            list.add(_data[i]);

        return list;
    }

    public double[] toArray()
    {
        return toArray(0, _pos);
    }

    public double[] toArray(int offset, int len)
    {
        double rv[] = new double[len];
        toArray(rv, offset, len);
        return rv;
    }

    public double[] toArray(double dest[])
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

    public double[] toArray(double dest[], int offset, int len)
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

    public double[] toArray(double dest[], int source_pos, int dest_pos, int len)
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
        if(other instanceof TDoubleArrayList)
        {
            TDoubleArrayList that = (TDoubleArrayList)other;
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

    public boolean forEach(TDoubleProcedure procedure)
    {
        for(int i = 0; i < _pos; i++)
            if(!procedure.execute(_data[i]))
                return false;

        return true;
    }

    public boolean forEachDescending(TDoubleProcedure procedure)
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

    public void fill(double val)
    {
        Arrays.fill(_data, 0, _pos, val);
    }

    public void fill(int fromIndex, int toIndex, double val)
    {
        if(toIndex > _pos)
        {
            ensureCapacity(toIndex);
            _pos = toIndex;
        }
        Arrays.fill(_data, fromIndex, toIndex, val);
    }

    public int binarySearch(double value)
    {
        return binarySearch(value, 0, _pos);
    }

    public int binarySearch(double value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new ArrayIndexOutOfBoundsException(fromIndex);
        if(toIndex > _pos)
            throw new ArrayIndexOutOfBoundsException(toIndex);
        int low = fromIndex;
        for(int high = toIndex - 1; low <= high;)
        {
            int mid = low + high >>> 1;
            double midVal = _data[mid];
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

    public int indexOf(double value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, double value)
    {
        for(int i = offset; i < _pos; i++)
            if(_data[i] == value)
                return i;

        return -1;
    }

    public int lastIndexOf(double value)
    {
        return lastIndexOf(_pos, value);
    }

    public int lastIndexOf(int offset, double value)
    {
        for(int i = offset; i-- > 0;)
            if(_data[i] == value)
                return i;

        return -1;
    }

    public boolean contains(double value)
    {
        return lastIndexOf(value) >= 0;
    }

    public TDoubleList grep(TDoubleProcedure condition)
    {
        TDoubleArrayList list = new TDoubleArrayList();
        for(int i = 0; i < _pos; i++)
            if(condition.execute(_data[i]))
                list.add(_data[i]);

        return list;
    }

    public TDoubleList inverseGrep(TDoubleProcedure condition)
    {
        TDoubleArrayList list = new TDoubleArrayList();
        for(int i = 0; i < _pos; i++)
            if(!condition.execute(_data[i]))
                list.add(_data[i]);

        return list;
    }

    public double max()
    {
        if(size() == 0)
            throw new IllegalStateException("cannot find maximum of an empty list");
        double max = (-1.0D / 0.0D);
        for(int i = 0; i < _pos; i++)
            if(_data[i] > max)
                max = _data[i];

        return max;
    }

    public double min()
    {
        if(size() == 0)
            throw new IllegalStateException("cannot find minimum of an empty list");
        double min = (1.0D / 0.0D);
        for(int i = 0; i < _pos; i++)
            if(_data[i] < min)
                min = _data[i];

        return min;
    }

    public double sum()
    {
        double sum = 0.0D;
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
        out.writeDouble(no_entry_value);
        int len = _data.length;
        out.writeInt(len);
        for(int i = 0; i < len; i++)
            out.writeDouble(_data[i]);

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _pos = in.readInt();
        no_entry_value = in.readDouble();
        int len = in.readInt();
        _data = new double[len];
        for(int i = 0; i < len; i++)
            _data[i] = in.readDouble();

    }

    static final long serialVersionUID = 1L;
    protected double _data[];
    protected int _pos;
    protected static final int DEFAULT_CAPACITY = 10;
    protected double no_entry_value;
}
