// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloatLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.TFloatCollection;
import gnu.trove.function.TFloatFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TFloatIterator;
import gnu.trove.list.TFloatList;
import gnu.trove.procedure.TFloatProcedure;
import java.io.*;
import java.util.*;

public class TFloatLinkedList
    implements TFloatList, Externalizable
{
    class RemoveProcedure
        implements TFloatProcedure
    {

        public boolean execute(float value)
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
        final TFloatLinkedList this$0;

        RemoveProcedure()
        {
            this$0 = TFloatLinkedList.this;
            super();
            changed = false;
        }
    }

    static class TFloatLink
    {

        public float getValue()
        {
            return value;
        }

        public void setValue(float value)
        {
            this.value = value;
        }

        public TFloatLink getPrevious()
        {
            return previous;
        }

        public void setPrevious(TFloatLink previous)
        {
            this.previous = previous;
        }

        public TFloatLink getNext()
        {
            return next;
        }

        public void setNext(TFloatLink next)
        {
            this.next = next;
        }

        float value;
        TFloatLink previous;
        TFloatLink next;

        TFloatLink(float value)
        {
            this.value = value;
        }
    }


    public TFloatLinkedList()
    {
        head = null;
        tail = head;
    }

    public TFloatLinkedList(float no_entry_value)
    {
        head = null;
        tail = head;
        this.no_entry_value = no_entry_value;
    }

    public TFloatLinkedList(TFloatList list)
    {
        head = null;
        tail = head;
        no_entry_value = list.getNoEntryValue();
        float next;
        for(TFloatIterator iterator = list.iterator(); iterator.hasNext(); add(next))
            next = iterator.next();

    }

    public float getNoEntryValue()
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

    public boolean add(float val)
    {
        TFloatLink l = new TFloatLink(val);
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

    public void add(float vals[])
    {
        float arr$[] = vals;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            float val = arr$[i$];
            add(val);
        }

    }

    public void add(float vals[], int offset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            float val = vals[offset + i];
            add(val);
        }

    }

    public void insert(int offset, float value)
    {
        TFloatLinkedList tmp = new TFloatLinkedList();
        tmp.add(value);
        insert(offset, tmp);
    }

    public void insert(int offset, float values[])
    {
        insert(offset, link(values, 0, values.length));
    }

    public void insert(int offset, float values[], int valOffset, int len)
    {
        insert(offset, link(values, valOffset, len));
    }

    void insert(int offset, TFloatLinkedList tmp)
    {
        TFloatLink l = getLinkAt(offset);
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
            TFloatLink prev = l.getPrevious();
            l.getPrevious().setNext(tmp.head);
            tmp.tail.setNext(l);
            l.setPrevious(tmp.tail);
            tmp.head.setPrevious(prev);
        }
    }

    static TFloatLinkedList link(float values[], int valOffset, int len)
    {
        TFloatLinkedList ret = new TFloatLinkedList();
        for(int i = 0; i < len; i++)
            ret.add(values[valOffset + i]);

        return ret;
    }

    public float get(int offset)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TFloatLink l = getLinkAt(offset);
        if(no(l))
            return no_entry_value;
        else
            return l.getValue();
    }

    public TFloatLink getLinkAt(int offset)
    {
        if(offset >= size())
            return null;
        if(offset <= size() >>> 1)
            return getLink(head, 0, offset, true);
        else
            return getLink(tail, size() - 1, offset, false);
    }

    private static TFloatLink getLink(TFloatLink l, int idx, int offset)
    {
        return getLink(l, idx, offset, true);
    }

    private static TFloatLink getLink(TFloatLink l, int idx, int offset, boolean next)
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

    public float set(int offset, float val)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TFloatLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("at offset ").append(offset).toString());
        } else
        {
            float prev = l.getValue();
            l.setValue(val);
            return prev;
        }
    }

    public void set(int offset, float values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, float values[], int valOffset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            float value = values[valOffset + i];
            set(offset + i, value);
        }

    }

    public float replace(int offset, float val)
    {
        return set(offset, val);
    }

    public void clear()
    {
        size = 0;
        head = null;
        tail = null;
    }

    public boolean remove(float value)
    {
        boolean changed = false;
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
            {
                changed = true;
                removeLink(l);
            }

        return changed;
    }

    private void removeLink(TFloatLink l)
    {
        if(no(l))
            return;
        size--;
        TFloatLink prev = l.getPrevious();
        TFloatLink next = l.getNext();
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
            if(o instanceof Float)
            {
                Float i = (Float)o;
                if(!contains(i.floatValue()))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TFloatCollection collection)
    {
        if(isEmpty())
            return false;
        for(TFloatIterator it = collection.iterator(); it.hasNext();)
        {
            float i = it.next();
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean containsAll(float array[])
    {
        if(isEmpty())
            return false;
        float arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            float i = arr$[i$];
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
            Float v = (Float)i$.next();
            if(add(v.floatValue()))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(TFloatCollection collection)
    {
        boolean ret = false;
        TFloatIterator it = collection.iterator();
        do
        {
            if(!it.hasNext())
                break;
            float i = it.next();
            if(add(i))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(float array[])
    {
        boolean ret = false;
        float arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            float i = arr$[i$];
            if(add(i))
                ret = true;
        }

        return ret;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TFloatIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Float.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TFloatCollection collection)
    {
        boolean modified = false;
        TFloatIterator iter = iterator();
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

    public boolean retainAll(float array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TFloatIterator iter = iterator();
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
        TFloatIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(Float.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(TFloatCollection collection)
    {
        boolean modified = false;
        TFloatIterator iter = iterator();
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

    public boolean removeAll(float array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TFloatIterator iter = iterator();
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

    public float removeAt(int offset)
    {
        TFloatLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("no elemenet at ").append(offset).toString());
        } else
        {
            float prev = l.getValue();
            removeLink(l);
            return prev;
        }
    }

    public void remove(int offset, int length)
    {
        for(int i = 0; i < length; i++)
            removeAt(offset);

    }

    public void transformValues(TFloatFunction function)
    {
        for(TFloatLink l = head; got(l); l = l.getNext())
            l.setValue(function.execute(l.getValue()));

    }

    public void reverse()
    {
        TFloatLink h = head;
        TFloatLink t = tail;
        TFloatLink next;
        TFloatLink tmp;
        for(TFloatLink l = head; got(l); tmp.setPrevious(next))
        {
            next = l.getNext();
            TFloatLink prev = l.getPrevious();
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
        TFloatLink start = getLinkAt(from);
        TFloatLink stop = getLinkAt(to);
        TFloatLink tmp = null;
        TFloatLink tmpHead = start.getPrevious();
        for(TFloatLink l = start; l != stop;)
        {
            TFloatLink next = l.getNext();
            TFloatLink prev = l.getPrevious();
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
            TFloatLink l = getLinkAt(rand.nextInt(size()));
            removeLink(l);
            add(l.getValue());
        }

    }

    public TFloatList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than end index ").append(end).toString());
        if(size < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than last index ").append(size).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(size).toString());
        TFloatLinkedList ret = new TFloatLinkedList();
        TFloatLink tmp = getLinkAt(begin);
        for(int i = begin; i < end; i++)
        {
            ret.add(tmp.getValue());
            tmp = tmp.getNext();
        }

        return ret;
    }

    public float[] toArray()
    {
        return toArray(new float[size], 0, size);
    }

    public float[] toArray(int offset, int len)
    {
        return toArray(new float[len], offset, 0, len);
    }

    public float[] toArray(float dest[])
    {
        return toArray(dest, 0, size);
    }

    public float[] toArray(float dest[], int offset, int len)
    {
        return toArray(dest, offset, 0, len);
    }

    public float[] toArray(float dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= size())
            throw new ArrayIndexOutOfBoundsException(source_pos);
        TFloatLink tmp = getLinkAt(source_pos);
        for(int i = 0; i < len; i++)
        {
            dest[dest_pos + i] = tmp.getValue();
            tmp = tmp.getNext();
        }

        return dest;
    }

    public boolean forEach(TFloatProcedure procedure)
    {
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public boolean forEachDescending(TFloatProcedure procedure)
    {
        for(TFloatLink l = tail; got(l); l = l.getPrevious())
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
        TFloatList tmp = subList(fromIndex, toIndex);
        float vals[] = tmp.toArray();
        Arrays.sort(vals);
        set(fromIndex, vals);
    }

    public void fill(float val)
    {
        fill(0, size, val);
    }

    public void fill(int fromIndex, int toIndex, float val)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        TFloatLink l = getLinkAt(fromIndex);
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

    public int binarySearch(float value)
    {
        return binarySearch(value, 0, size());
    }

    public int binarySearch(float value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(toIndex > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index > size: ").append(toIndex).append(" > ").append(size).toString());
        if(toIndex < fromIndex)
            return -(fromIndex + 1);
        int from = fromIndex;
        TFloatLink fromLink = getLinkAt(fromIndex);
        for(int to = toIndex; from < to;)
        {
            int mid = from + to >>> 1;
            TFloatLink middle = getLink(fromLink, from, mid);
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

    public int indexOf(float value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, float value)
    {
        int count = offset;
        for(TFloatLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                return count;
            count++;
        }

        return -1;
    }

    public int lastIndexOf(float value)
    {
        return lastIndexOf(0, value);
    }

    public int lastIndexOf(int offset, float value)
    {
        if(isEmpty())
            return -1;
        int last = -1;
        int count = offset;
        for(TFloatLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                last = count;
            count++;
        }

        return last;
    }

    public boolean contains(float value)
    {
        if(isEmpty())
            return false;
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
                return true;

        return false;
    }

    public TFloatIterator iterator()
    {
        return new TFloatIterator() {

            public float next()
            {
                if(TFloatLinkedList.no(l))
                {
                    throw new NoSuchElementException();
                } else
                {
                    float ret = l.getValue();
                    current = l;
                    l = l.getNext();
                    return ret;
                }
            }

            public boolean hasNext()
            {
                return TFloatLinkedList.got(l);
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

            TFloatLink l;
            TFloatLink current;
            final TFloatLinkedList this$0;

            
            {
                this$0 = TFloatLinkedList.this;
                super();
                l = head;
            }
        }
;
    }

    public TFloatList grep(TFloatProcedure condition)
    {
        TFloatList ret = new TFloatLinkedList();
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public TFloatList inverseGrep(TFloatProcedure condition)
    {
        TFloatList ret = new TFloatLinkedList();
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(!condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public float max()
    {
        float ret = (-1.0F / 0.0F);
        if(isEmpty())
            throw new IllegalStateException();
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(ret < l.getValue())
                ret = l.getValue();

        return ret;
    }

    public float min()
    {
        float ret = (1.0F / 0.0F);
        if(isEmpty())
            throw new IllegalStateException();
        for(TFloatLink l = head; got(l); l = l.getNext())
            if(ret > l.getValue())
                ret = l.getValue();

        return ret;
    }

    public float sum()
    {
        float sum = 0.0F;
        for(TFloatLink l = head; got(l); l = l.getNext())
            sum += l.getValue();

        return sum;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeFloat(no_entry_value);
        out.writeInt(size);
        float next;
        for(TFloatIterator iterator = iterator(); iterator.hasNext(); out.writeFloat(next))
            next = iterator.next();

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        no_entry_value = in.readFloat();
        int len = in.readInt();
        for(int i = 0; i < len; i++)
            add(in.readFloat());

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
        TFloatLinkedList that = (TFloatLinkedList)o;
        if(no_entry_value != that.no_entry_value)
            return false;
        if(size != that.size)
            return false;
        TFloatIterator iterator = iterator();
        TFloatIterator thatIterator = that.iterator();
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
        for(TFloatIterator iterator = iterator(); iterator.hasNext();)
            result = 31 * result + HashFunctions.hash(iterator.next());

        return result;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        TFloatIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            float next = it.next();
            buf.append(next);
            if(it.hasNext())
                buf.append(", ");
        } while(true);
        buf.append("}");
        return buf.toString();
    }

    float no_entry_value;
    int size;
    TFloatLink head;
    TFloatLink tail;

}
