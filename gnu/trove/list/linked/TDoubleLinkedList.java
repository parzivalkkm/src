// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDoubleLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.TDoubleCollection;
import gnu.trove.function.TDoubleFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TDoubleIterator;
import gnu.trove.list.TDoubleList;
import gnu.trove.procedure.TDoubleProcedure;
import java.io.*;
import java.util.*;

public class TDoubleLinkedList
    implements TDoubleList, Externalizable
{
    class RemoveProcedure
        implements TDoubleProcedure
    {

        public boolean execute(double value)
        {
            if(remove(value))
                changed = true;
            return true;
        }

        public boolean isChanged()
        {
            return changed;
        }

        boolean changed;
        final TDoubleLinkedList this$0;

        RemoveProcedure()
        {
            this$0 = TDoubleLinkedList.this;
            super();
            changed = false;
        }
    }

    static class TDoubleLink
    {

        public double getValue()
        {
            return value;
        }

        public void setValue(double value)
        {
            this.value = value;
        }

        public TDoubleLink getPrevious()
        {
            return previous;
        }

        public void setPrevious(TDoubleLink previous)
        {
            this.previous = previous;
        }

        public TDoubleLink getNext()
        {
            return next;
        }

        public void setNext(TDoubleLink next)
        {
            this.next = next;
        }

        double value;
        TDoubleLink previous;
        TDoubleLink next;

        TDoubleLink(double value)
        {
            this.value = value;
        }
    }


    public TDoubleLinkedList()
    {
        head = null;
        tail = head;
    }

    public TDoubleLinkedList(double no_entry_value)
    {
        head = null;
        tail = head;
        this.no_entry_value = no_entry_value;
    }

    public TDoubleLinkedList(TDoubleList list)
    {
        head = null;
        tail = head;
        no_entry_value = list.getNoEntryValue();
        double next;
        for(TDoubleIterator iterator = list.iterator(); iterator.hasNext(); add(next))
            next = iterator.next();

    }

    public double getNoEntryValue()
    {
        return no_entry_value;
    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size() == 0;
    }

    public boolean add(double val)
    {
        TDoubleLink l = new TDoubleLink(val);
        if(no(head))
        {
            head = l;
            tail = l;
        } else
        {
            l.setPrevious(tail);
            tail.setNext(l);
            tail = l;
        }
        size++;
        return true;
    }

    public void add(double vals[])
    {
        double arr$[] = vals;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double val = arr$[i$];
            add(val);
        }

    }

    public void add(double vals[], int offset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            double val = vals[offset + i];
            add(val);
        }

    }

    public void insert(int offset, double value)
    {
        TDoubleLinkedList tmp = new TDoubleLinkedList();
        tmp.add(value);
        insert(offset, tmp);
    }

    public void insert(int offset, double values[])
    {
        insert(offset, link(values, 0, values.length));
    }

    public void insert(int offset, double values[], int valOffset, int len)
    {
        insert(offset, link(values, valOffset, len));
    }

    void insert(int offset, TDoubleLinkedList tmp)
    {
        TDoubleLink l = getLinkAt(offset);
        size = size + tmp.size;
        if(l == head)
        {
            tmp.tail.setNext(head);
            head.setPrevious(tmp.tail);
            head = tmp.head;
            return;
        }
        if(no(l))
        {
            if(size == 0)
            {
                head = tmp.head;
                tail = tmp.tail;
            } else
            {
                tail.setNext(tmp.head);
                tmp.head.setPrevious(tail);
                tail = tmp.tail;
            }
        } else
        {
            TDoubleLink prev = l.getPrevious();
            l.getPrevious().setNext(tmp.head);
            tmp.tail.setNext(l);
            l.setPrevious(tmp.tail);
            tmp.head.setPrevious(prev);
        }
    }

    static TDoubleLinkedList link(double values[], int valOffset, int len)
    {
        TDoubleLinkedList ret = new TDoubleLinkedList();
        for(int i = 0; i < len; i++)
            ret.add(values[valOffset + i]);

        return ret;
    }

    public double get(int offset)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TDoubleLink l = getLinkAt(offset);
        if(no(l))
            return no_entry_value;
        else
            return l.getValue();
    }

    public TDoubleLink getLinkAt(int offset)
    {
        if(offset >= size())
            return null;
        if(offset <= size() >>> 1)
            return getLink(head, 0, offset, true);
        else
            return getLink(tail, size() - 1, offset, false);
    }

    private static TDoubleLink getLink(TDoubleLink l, int idx, int offset)
    {
        return getLink(l, idx, offset, true);
    }

    private static TDoubleLink getLink(TDoubleLink l, int idx, int offset, boolean next)
    {
        int i = idx;
        for(; got(l); l = next ? l.getNext() : l.getPrevious())
        {
            if(i == offset)
                return l;
            i += next ? 1 : -1;
        }

        return null;
    }

    public double set(int offset, double val)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TDoubleLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("at offset ").append(offset).toString());
        } else
        {
            double prev = l.getValue();
            l.setValue(val);
            return prev;
        }
    }

    public void set(int offset, double values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, double values[], int valOffset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            double value = values[valOffset + i];
            set(offset + i, value);
        }

    }

    public double replace(int offset, double val)
    {
        return set(offset, val);
    }

    public void clear()
    {
        size = 0;
        head = null;
        tail = null;
    }

    public boolean remove(double value)
    {
        boolean changed = false;
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
            {
                changed = true;
                removeLink(l);
            }

        return changed;
    }

    private void removeLink(TDoubleLink l)
    {
        if(no(l))
            return;
        size--;
        TDoubleLink prev = l.getPrevious();
        TDoubleLink next = l.getNext();
        if(got(prev))
            prev.setNext(next);
        else
            head = next;
        if(got(next))
            next.setPrevious(prev);
        else
            tail = prev;
        l.setNext(null);
        l.setPrevious(null);
    }

    public boolean containsAll(Collection collection)
    {
        if(isEmpty())
            return false;
        for(Iterator i$ = collection.iterator(); i$.hasNext();)
        {
            Object o = i$.next();
            if(o instanceof Double)
            {
                Double i = (Double)o;
                if(!contains(i.doubleValue()))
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
        if(isEmpty())
            return false;
        for(TDoubleIterator it = collection.iterator(); it.hasNext();)
        {
            double i = it.next();
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean containsAll(double array[])
    {
        if(isEmpty())
            return false;
        double arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double i = arr$[i$];
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean addAll(Collection collection)
    {
        boolean ret = false;
        Iterator i$ = collection.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Double v = (Double)i$.next();
            if(add(v.doubleValue()))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(TDoubleCollection collection)
    {
        boolean ret = false;
        TDoubleIterator it = collection.iterator();
        do
        {
            if(!it.hasNext())
                break;
            double i = it.next();
            if(add(i))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(double array[])
    {
        boolean ret = false;
        double arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double i = arr$[i$];
            if(add(i))
                ret = true;
        }

        return ret;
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
        Arrays.sort(array);
        boolean modified = false;
        TDoubleIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(Arrays.binarySearch(array, iter.next()) < 0)
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(Collection collection)
    {
        boolean modified = false;
        TDoubleIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(Double.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(TDoubleCollection collection)
    {
        boolean modified = false;
        TDoubleIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(iter.next()))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(double array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TDoubleIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(Arrays.binarySearch(array, iter.next()) >= 0)
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public double removeAt(int offset)
    {
        TDoubleLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("no elemenet at ").append(offset).toString());
        } else
        {
            double prev = l.getValue();
            removeLink(l);
            return prev;
        }
    }

    public void remove(int offset, int length)
    {
        for(int i = 0; i < length; i++)
            removeAt(offset);

    }

    public void transformValues(TDoubleFunction function)
    {
        for(TDoubleLink l = head; got(l); l = l.getNext())
            l.setValue(function.execute(l.getValue()));

    }

    public void reverse()
    {
        TDoubleLink h = head;
        TDoubleLink t = tail;
        TDoubleLink next;
        TDoubleLink tmp;
        for(TDoubleLink l = head; got(l); tmp.setPrevious(next))
        {
            next = l.getNext();
            TDoubleLink prev = l.getPrevious();
            tmp = l;
            l = l.getNext();
            tmp.setNext(prev);
        }

        head = t;
        tail = h;
    }

    public void reverse(int from, int to)
    {
        if(from > to)
            throw new IllegalArgumentException((new StringBuilder()).append("from > to : ").append(from).append(">").append(to).toString());
        TDoubleLink start = getLinkAt(from);
        TDoubleLink stop = getLinkAt(to);
        TDoubleLink tmp = null;
        TDoubleLink tmpHead = start.getPrevious();
        for(TDoubleLink l = start; l != stop;)
        {
            TDoubleLink next = l.getNext();
            TDoubleLink prev = l.getPrevious();
            tmp = l;
            l = l.getNext();
            tmp.setNext(prev);
            tmp.setPrevious(next);
        }

        if(got(tmp))
        {
            tmpHead.setNext(tmp);
            stop.setPrevious(tmpHead);
        }
        start.setNext(stop);
        stop.setPrevious(start);
    }

    public void shuffle(Random rand)
    {
        for(int i = 0; i < size; i++)
        {
            TDoubleLink l = getLinkAt(rand.nextInt(size()));
            removeLink(l);
            add(l.getValue());
        }

    }

    public TDoubleList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than end index ").append(end).toString());
        if(size < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than last index ").append(size).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(size).toString());
        TDoubleLinkedList ret = new TDoubleLinkedList();
        TDoubleLink tmp = getLinkAt(begin);
        for(int i = begin; i < end; i++)
        {
            ret.add(tmp.getValue());
            tmp = tmp.getNext();
        }

        return ret;
    }

    public double[] toArray()
    {
        return toArray(new double[size], 0, size);
    }

    public double[] toArray(int offset, int len)
    {
        return toArray(new double[len], offset, 0, len);
    }

    public double[] toArray(double dest[])
    {
        return toArray(dest, 0, size);
    }

    public double[] toArray(double dest[], int offset, int len)
    {
        return toArray(dest, offset, 0, len);
    }

    public double[] toArray(double dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= size())
            throw new ArrayIndexOutOfBoundsException(source_pos);
        TDoubleLink tmp = getLinkAt(source_pos);
        for(int i = 0; i < len; i++)
        {
            dest[dest_pos + i] = tmp.getValue();
            tmp = tmp.getNext();
        }

        return dest;
    }

    public boolean forEach(TDoubleProcedure procedure)
    {
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public boolean forEachDescending(TDoubleProcedure procedure)
    {
        for(TDoubleLink l = tail; got(l); l = l.getPrevious())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public void sort()
    {
        sort(0, size);
    }

    public void sort(int fromIndex, int toIndex)
    {
        TDoubleList tmp = subList(fromIndex, toIndex);
        double vals[] = tmp.toArray();
        Arrays.sort(vals);
        set(fromIndex, vals);
    }

    public void fill(double val)
    {
        fill(0, size, val);
    }

    public void fill(int fromIndex, int toIndex, double val)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        TDoubleLink l = getLinkAt(fromIndex);
        if(toIndex > size)
        {
            for(int i = fromIndex; i < size; i++)
            {
                l.setValue(val);
                l = l.getNext();
            }

            for(int i = size; i < toIndex; i++)
                add(val);

        } else
        {
            for(int i = fromIndex; i < toIndex; i++)
            {
                l.setValue(val);
                l = l.getNext();
            }

        }
    }

    public int binarySearch(double value)
    {
        return binarySearch(value, 0, size());
    }

    public int binarySearch(double value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(toIndex > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index > size: ").append(toIndex).append(" > ").append(size).toString());
        if(toIndex < fromIndex)
            return -(fromIndex + 1);
        int from = fromIndex;
        TDoubleLink fromLink = getLinkAt(fromIndex);
        for(int to = toIndex; from < to;)
        {
            int mid = from + to >>> 1;
            TDoubleLink middle = getLink(fromLink, from, mid);
            if(middle.getValue() == value)
                return mid;
            if(middle.getValue() < value)
            {
                from = mid + 1;
                fromLink = middle.next;
            } else
            {
                to = mid - 1;
            }
        }

        return -(from + 1);
    }

    public int indexOf(double value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, double value)
    {
        int count = offset;
        for(TDoubleLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                return count;
            count++;
        }

        return -1;
    }

    public int lastIndexOf(double value)
    {
        return lastIndexOf(0, value);
    }

    public int lastIndexOf(int offset, double value)
    {
        if(isEmpty())
            return -1;
        int last = -1;
        int count = offset;
        for(TDoubleLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                last = count;
            count++;
        }

        return last;
    }

    public boolean contains(double value)
    {
        if(isEmpty())
            return false;
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
                return true;

        return false;
    }

    public TDoubleIterator iterator()
    {
        return new TDoubleIterator() {

            public double next()
            {
                if(TDoubleLinkedList.no(l))
                {
                    throw new NoSuchElementException();
                } else
                {
                    double ret = l.getValue();
                    current = l;
                    l = l.getNext();
                    return ret;
                }
            }

            public boolean hasNext()
            {
                return TDoubleLinkedList.got(l);
            }

            public void remove()
            {
                if(current == null)
                {
                    throw new IllegalStateException();
                } else
                {
                    removeLink(current);
                    current = null;
                    return;
                }
            }

            TDoubleLink l;
            TDoubleLink current;
            final TDoubleLinkedList this$0;

            
            {
                this$0 = TDoubleLinkedList.this;
                super();
                l = head;
            }
        }
;
    }

    public TDoubleList grep(TDoubleProcedure condition)
    {
        TDoubleList ret = new TDoubleLinkedList();
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public TDoubleList inverseGrep(TDoubleProcedure condition)
    {
        TDoubleList ret = new TDoubleLinkedList();
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(!condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public double max()
    {
        double ret = (-1.0D / 0.0D);
        if(isEmpty())
            throw new IllegalStateException();
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(ret < l.getValue())
                ret = l.getValue();

        return ret;
    }

    public double min()
    {
        double ret = (1.0D / 0.0D);
        if(isEmpty())
            throw new IllegalStateException();
        for(TDoubleLink l = head; got(l); l = l.getNext())
            if(ret > l.getValue())
                ret = l.getValue();

        return ret;
    }

    public double sum()
    {
        double sum = 0.0D;
        for(TDoubleLink l = head; got(l); l = l.getNext())
            sum += l.getValue();

        return sum;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeDouble(no_entry_value);
        out.writeInt(size);
        double next;
        for(TDoubleIterator iterator = iterator(); iterator.hasNext(); out.writeDouble(next))
            next = iterator.next();

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        no_entry_value = in.readDouble();
        int len = in.readInt();
        for(int i = 0; i < len; i++)
            add(in.readDouble());

    }

    static boolean got(Object ref)
    {
        return ref != null;
    }

    static boolean no(Object ref)
    {
        return ref == null;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        TDoubleLinkedList that = (TDoubleLinkedList)o;
        if(no_entry_value != that.no_entry_value)
            return false;
        if(size != that.size)
            return false;
        TDoubleIterator iterator = iterator();
        TDoubleIterator thatIterator = that.iterator();
        while(iterator.hasNext()) 
        {
            if(!thatIterator.hasNext())
                return false;
            if(iterator.next() != thatIterator.next())
                return false;
        }
        return true;
    }

    public int hashCode()
    {
        int result = HashFunctions.hash(no_entry_value);
        result = 31 * result + size;
        for(TDoubleIterator iterator = iterator(); iterator.hasNext();)
            result = 31 * result + HashFunctions.hash(iterator.next());

        return result;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        TDoubleIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            double next = it.next();
            buf.append(next);
            if(it.hasNext())
                buf.append(", ");
        } while(true);
        buf.append("}");
        return buf.toString();
    }

    double no_entry_value;
    int size;
    TDoubleLink head;
    TDoubleLink tail;

}
