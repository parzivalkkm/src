// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByteLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.TByteCollection;
import gnu.trove.function.TByteFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TByteIterator;
import gnu.trove.list.TByteList;
import gnu.trove.procedure.TByteProcedure;
import java.io.*;
import java.util.*;

public class TByteLinkedList
    implements TByteList, Externalizable
{
    class RemoveProcedure
        implements TByteProcedure
    {

        public boolean execute(byte value)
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
        final TByteLinkedList this$0;

        RemoveProcedure()
        {
            this$0 = TByteLinkedList.this;
            super();
            changed = false;
        }
    }

    static class TByteLink
    {

        public byte getValue()
        {
            return value;
        }

        public void setValue(byte value)
        {
            this.value = value;
        }

        public TByteLink getPrevious()
        {
            return previous;
        }

        public void setPrevious(TByteLink previous)
        {
            this.previous = previous;
        }

        public TByteLink getNext()
        {
            return next;
        }

        public void setNext(TByteLink next)
        {
            this.next = next;
        }

        byte value;
        TByteLink previous;
        TByteLink next;

        TByteLink(byte value)
        {
            this.value = value;
        }
    }


    public TByteLinkedList()
    {
        head = null;
        tail = head;
    }

    public TByteLinkedList(byte no_entry_value)
    {
        head = null;
        tail = head;
        this.no_entry_value = no_entry_value;
    }

    public TByteLinkedList(TByteList list)
    {
        head = null;
        tail = head;
        no_entry_value = list.getNoEntryValue();
        byte next;
        for(TByteIterator iterator = list.iterator(); iterator.hasNext(); add(next))
            next = iterator.next();

    }

    public byte getNoEntryValue()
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

    public boolean add(byte val)
    {
        TByteLink l = new TByteLink(val);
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

    public void add(byte vals[])
    {
        byte arr$[] = vals;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            byte val = arr$[i$];
            add(val);
        }

    }

    public void add(byte vals[], int offset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            byte val = vals[offset + i];
            add(val);
        }

    }

    public void insert(int offset, byte value)
    {
        TByteLinkedList tmp = new TByteLinkedList();
        tmp.add(value);
        insert(offset, tmp);
    }

    public void insert(int offset, byte values[])
    {
        insert(offset, link(values, 0, values.length));
    }

    public void insert(int offset, byte values[], int valOffset, int len)
    {
        insert(offset, link(values, valOffset, len));
    }

    void insert(int offset, TByteLinkedList tmp)
    {
        TByteLink l = getLinkAt(offset);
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
            TByteLink prev = l.getPrevious();
            l.getPrevious().setNext(tmp.head);
            tmp.tail.setNext(l);
            l.setPrevious(tmp.tail);
            tmp.head.setPrevious(prev);
        }
    }

    static TByteLinkedList link(byte values[], int valOffset, int len)
    {
        TByteLinkedList ret = new TByteLinkedList();
        for(int i = 0; i < len; i++)
            ret.add(values[valOffset + i]);

        return ret;
    }

    public byte get(int offset)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TByteLink l = getLinkAt(offset);
        if(no(l))
            return no_entry_value;
        else
            return l.getValue();
    }

    public TByteLink getLinkAt(int offset)
    {
        if(offset >= size())
            return null;
        if(offset <= size() >>> 1)
            return getLink(head, 0, offset, true);
        else
            return getLink(tail, size() - 1, offset, false);
    }

    private static TByteLink getLink(TByteLink l, int idx, int offset)
    {
        return getLink(l, idx, offset, true);
    }

    private static TByteLink getLink(TByteLink l, int idx, int offset, boolean next)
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

    public byte set(int offset, byte val)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TByteLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("at offset ").append(offset).toString());
        } else
        {
            byte prev = l.getValue();
            l.setValue(val);
            return prev;
        }
    }

    public void set(int offset, byte values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, byte values[], int valOffset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            byte value = values[valOffset + i];
            set(offset + i, value);
        }

    }

    public byte replace(int offset, byte val)
    {
        return set(offset, val);
    }

    public void clear()
    {
        size = 0;
        head = null;
        tail = null;
    }

    public boolean remove(byte value)
    {
        boolean changed = false;
        for(TByteLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
            {
                changed = true;
                removeLink(l);
            }

        return changed;
    }

    private void removeLink(TByteLink l)
    {
        if(no(l))
            return;
        size--;
        TByteLink prev = l.getPrevious();
        TByteLink next = l.getNext();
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
            if(o instanceof Byte)
            {
                Byte i = (Byte)o;
                if(!contains(i.byteValue()))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TByteCollection collection)
    {
        if(isEmpty())
            return false;
        for(TByteIterator it = collection.iterator(); it.hasNext();)
        {
            byte i = it.next();
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean containsAll(byte array[])
    {
        if(isEmpty())
            return false;
        byte arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            byte i = arr$[i$];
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
            Byte v = (Byte)i$.next();
            if(add(v.byteValue()))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(TByteCollection collection)
    {
        boolean ret = false;
        TByteIterator it = collection.iterator();
        do
        {
            if(!it.hasNext())
                break;
            byte i = it.next();
            if(add(i))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(byte array[])
    {
        boolean ret = false;
        byte arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            byte i = arr$[i$];
            if(add(i))
                ret = true;
        }

        return ret;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TByteIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Byte.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TByteCollection collection)
    {
        boolean modified = false;
        TByteIterator iter = iterator();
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

    public boolean retainAll(byte array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TByteIterator iter = iterator();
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
        TByteIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(Byte.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(TByteCollection collection)
    {
        boolean modified = false;
        TByteIterator iter = iterator();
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

    public boolean removeAll(byte array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TByteIterator iter = iterator();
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

    public byte removeAt(int offset)
    {
        TByteLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("no elemenet at ").append(offset).toString());
        } else
        {
            byte prev = l.getValue();
            removeLink(l);
            return prev;
        }
    }

    public void remove(int offset, int length)
    {
        for(int i = 0; i < length; i++)
            removeAt(offset);

    }

    public void transformValues(TByteFunction function)
    {
        for(TByteLink l = head; got(l); l = l.getNext())
            l.setValue(function.execute(l.getValue()));

    }

    public void reverse()
    {
        TByteLink h = head;
        TByteLink t = tail;
        TByteLink next;
        TByteLink tmp;
        for(TByteLink l = head; got(l); tmp.setPrevious(next))
        {
            next = l.getNext();
            TByteLink prev = l.getPrevious();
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
        TByteLink start = getLinkAt(from);
        TByteLink stop = getLinkAt(to);
        TByteLink tmp = null;
        TByteLink tmpHead = start.getPrevious();
        for(TByteLink l = start; l != stop;)
        {
            TByteLink next = l.getNext();
            TByteLink prev = l.getPrevious();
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
            TByteLink l = getLinkAt(rand.nextInt(size()));
            removeLink(l);
            add(l.getValue());
        }

    }

    public TByteList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than end index ").append(end).toString());
        if(size < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than last index ").append(size).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(size).toString());
        TByteLinkedList ret = new TByteLinkedList();
        TByteLink tmp = getLinkAt(begin);
        for(int i = begin; i < end; i++)
        {
            ret.add(tmp.getValue());
            tmp = tmp.getNext();
        }

        return ret;
    }

    public byte[] toArray()
    {
        return toArray(new byte[size], 0, size);
    }

    public byte[] toArray(int offset, int len)
    {
        return toArray(new byte[len], offset, 0, len);
    }

    public byte[] toArray(byte dest[])
    {
        return toArray(dest, 0, size);
    }

    public byte[] toArray(byte dest[], int offset, int len)
    {
        return toArray(dest, offset, 0, len);
    }

    public byte[] toArray(byte dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= size())
            throw new ArrayIndexOutOfBoundsException(source_pos);
        TByteLink tmp = getLinkAt(source_pos);
        for(int i = 0; i < len; i++)
        {
            dest[dest_pos + i] = tmp.getValue();
            tmp = tmp.getNext();
        }

        return dest;
    }

    public boolean forEach(TByteProcedure procedure)
    {
        for(TByteLink l = head; got(l); l = l.getNext())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public boolean forEachDescending(TByteProcedure procedure)
    {
        for(TByteLink l = tail; got(l); l = l.getPrevious())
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
        TByteList tmp = subList(fromIndex, toIndex);
        byte vals[] = tmp.toArray();
        Arrays.sort(vals);
        set(fromIndex, vals);
    }

    public void fill(byte val)
    {
        fill(0, size, val);
    }

    public void fill(int fromIndex, int toIndex, byte val)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        TByteLink l = getLinkAt(fromIndex);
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

    public int binarySearch(byte value)
    {
        return binarySearch(value, 0, size());
    }

    public int binarySearch(byte value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(toIndex > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index > size: ").append(toIndex).append(" > ").append(size).toString());
        if(toIndex < fromIndex)
            return -(fromIndex + 1);
        int from = fromIndex;
        TByteLink fromLink = getLinkAt(fromIndex);
        for(int to = toIndex; from < to;)
        {
            int mid = from + to >>> 1;
            TByteLink middle = getLink(fromLink, from, mid);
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

    public int indexOf(byte value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, byte value)
    {
        int count = offset;
        for(TByteLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                return count;
            count++;
        }

        return -1;
    }

    public int lastIndexOf(byte value)
    {
        return lastIndexOf(0, value);
    }

    public int lastIndexOf(int offset, byte value)
    {
        if(isEmpty())
            return -1;
        int last = -1;
        int count = offset;
        for(TByteLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                last = count;
            count++;
        }

        return last;
    }

    public boolean contains(byte value)
    {
        if(isEmpty())
            return false;
        for(TByteLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
                return true;

        return false;
    }

    public TByteIterator iterator()
    {
        return new TByteIterator() {

            public byte next()
            {
                if(TByteLinkedList.no(l))
                {
                    throw new NoSuchElementException();
                } else
                {
                    byte ret = l.getValue();
                    current = l;
                    l = l.getNext();
                    return ret;
                }
            }

            public boolean hasNext()
            {
                return TByteLinkedList.got(l);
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

            TByteLink l;
            TByteLink current;
            final TByteLinkedList this$0;

            
            {
                this$0 = TByteLinkedList.this;
                super();
                l = head;
            }
        }
;
    }

    public TByteList grep(TByteProcedure condition)
    {
        TByteList ret = new TByteLinkedList();
        for(TByteLink l = head; got(l); l = l.getNext())
            if(condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public TByteList inverseGrep(TByteProcedure condition)
    {
        TByteList ret = new TByteLinkedList();
        for(TByteLink l = head; got(l); l = l.getNext())
            if(!condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public byte max()
    {
        byte ret = -128;
        if(isEmpty())
            throw new IllegalStateException();
        for(TByteLink l = head; got(l); l = l.getNext())
            if(ret < l.getValue())
                ret = l.getValue();

        return ret;
    }

    public byte min()
    {
        byte ret = 127;
        if(isEmpty())
            throw new IllegalStateException();
        for(TByteLink l = head; got(l); l = l.getNext())
            if(ret > l.getValue())
                ret = l.getValue();

        return ret;
    }

    public byte sum()
    {
        byte sum = 0;
        for(TByteLink l = head; got(l); l = l.getNext())
            sum += l.getValue();

        return sum;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeByte(no_entry_value);
        out.writeInt(size);
        byte next;
        for(TByteIterator iterator = iterator(); iterator.hasNext(); out.writeByte(next))
            next = iterator.next();

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        no_entry_value = in.readByte();
        int len = in.readInt();
        for(int i = 0; i < len; i++)
            add(in.readByte());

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
        TByteLinkedList that = (TByteLinkedList)o;
        if(no_entry_value != that.no_entry_value)
            return false;
        if(size != that.size)
            return false;
        TByteIterator iterator = iterator();
        TByteIterator thatIterator = that.iterator();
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
        for(TByteIterator iterator = iterator(); iterator.hasNext();)
            result = 31 * result + HashFunctions.hash(iterator.next());

        return result;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        TByteIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            byte next = it.next();
            buf.append(next);
            if(it.hasNext())
                buf.append(", ");
        } while(true);
        buf.append("}");
        return buf.toString();
    }

    byte no_entry_value;
    int size;
    TByteLink head;
    TByteLink tail;

}
