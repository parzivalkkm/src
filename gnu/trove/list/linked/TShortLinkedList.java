// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShortLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.TShortCollection;
import gnu.trove.function.TShortFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TShortIterator;
import gnu.trove.list.TShortList;
import gnu.trove.procedure.TShortProcedure;
import java.io.*;
import java.util.*;

public class TShortLinkedList
    implements TShortList, Externalizable
{
    class RemoveProcedure
        implements TShortProcedure
    {

        public boolean execute(short value)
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
        final TShortLinkedList this$0;

        RemoveProcedure()
        {
            this$0 = TShortLinkedList.this;
            super();
            changed = false;
        }
    }

    static class TShortLink
    {

        public short getValue()
        {
            return value;
        }

        public void setValue(short value)
        {
            this.value = value;
        }

        public TShortLink getPrevious()
        {
            return previous;
        }

        public void setPrevious(TShortLink previous)
        {
            this.previous = previous;
        }

        public TShortLink getNext()
        {
            return next;
        }

        public void setNext(TShortLink next)
        {
            this.next = next;
        }

        short value;
        TShortLink previous;
        TShortLink next;

        TShortLink(short value)
        {
            this.value = value;
        }
    }


    public TShortLinkedList()
    {
        head = null;
        tail = head;
    }

    public TShortLinkedList(short no_entry_value)
    {
        head = null;
        tail = head;
        this.no_entry_value = no_entry_value;
    }

    public TShortLinkedList(TShortList list)
    {
        head = null;
        tail = head;
        no_entry_value = list.getNoEntryValue();
        short next;
        for(TShortIterator iterator = list.iterator(); iterator.hasNext(); add(next))
            next = iterator.next();

    }

    public short getNoEntryValue()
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

    public boolean add(short val)
    {
        TShortLink l = new TShortLink(val);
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

    public void add(short vals[])
    {
        short arr$[] = vals;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            short val = arr$[i$];
            add(val);
        }

    }

    public void add(short vals[], int offset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            short val = vals[offset + i];
            add(val);
        }

    }

    public void insert(int offset, short value)
    {
        TShortLinkedList tmp = new TShortLinkedList();
        tmp.add(value);
        insert(offset, tmp);
    }

    public void insert(int offset, short values[])
    {
        insert(offset, link(values, 0, values.length));
    }

    public void insert(int offset, short values[], int valOffset, int len)
    {
        insert(offset, link(values, valOffset, len));
    }

    void insert(int offset, TShortLinkedList tmp)
    {
        TShortLink l = getLinkAt(offset);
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
            TShortLink prev = l.getPrevious();
            l.getPrevious().setNext(tmp.head);
            tmp.tail.setNext(l);
            l.setPrevious(tmp.tail);
            tmp.head.setPrevious(prev);
        }
    }

    static TShortLinkedList link(short values[], int valOffset, int len)
    {
        TShortLinkedList ret = new TShortLinkedList();
        for(int i = 0; i < len; i++)
            ret.add(values[valOffset + i]);

        return ret;
    }

    public short get(int offset)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TShortLink l = getLinkAt(offset);
        if(no(l))
            return no_entry_value;
        else
            return l.getValue();
    }

    public TShortLink getLinkAt(int offset)
    {
        if(offset >= size())
            return null;
        if(offset <= size() >>> 1)
            return getLink(head, 0, offset, true);
        else
            return getLink(tail, size() - 1, offset, false);
    }

    private static TShortLink getLink(TShortLink l, int idx, int offset)
    {
        return getLink(l, idx, offset, true);
    }

    private static TShortLink getLink(TShortLink l, int idx, int offset, boolean next)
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

    public short set(int offset, short val)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TShortLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("at offset ").append(offset).toString());
        } else
        {
            short prev = l.getValue();
            l.setValue(val);
            return prev;
        }
    }

    public void set(int offset, short values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, short values[], int valOffset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            short value = values[valOffset + i];
            set(offset + i, value);
        }

    }

    public short replace(int offset, short val)
    {
        return set(offset, val);
    }

    public void clear()
    {
        size = 0;
        head = null;
        tail = null;
    }

    public boolean remove(short value)
    {
        boolean changed = false;
        for(TShortLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
            {
                changed = true;
                removeLink(l);
            }

        return changed;
    }

    private void removeLink(TShortLink l)
    {
        if(no(l))
            return;
        size--;
        TShortLink prev = l.getPrevious();
        TShortLink next = l.getNext();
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
            if(o instanceof Short)
            {
                Short i = (Short)o;
                if(!contains(i.shortValue()))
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
        if(isEmpty())
            return false;
        for(TShortIterator it = collection.iterator(); it.hasNext();)
        {
            short i = it.next();
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean containsAll(short array[])
    {
        if(isEmpty())
            return false;
        short arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            short i = arr$[i$];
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
            Short v = (Short)i$.next();
            if(add(v.shortValue()))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(TShortCollection collection)
    {
        boolean ret = false;
        TShortIterator it = collection.iterator();
        do
        {
            if(!it.hasNext())
                break;
            short i = it.next();
            if(add(i))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(short array[])
    {
        boolean ret = false;
        short arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            short i = arr$[i$];
            if(add(i))
                ret = true;
        }

        return ret;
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
        Arrays.sort(array);
        boolean modified = false;
        TShortIterator iter = iterator();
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
        TShortIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(Short.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(TShortCollection collection)
    {
        boolean modified = false;
        TShortIterator iter = iterator();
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

    public boolean removeAll(short array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TShortIterator iter = iterator();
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

    public short removeAt(int offset)
    {
        TShortLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("no elemenet at ").append(offset).toString());
        } else
        {
            short prev = l.getValue();
            removeLink(l);
            return prev;
        }
    }

    public void remove(int offset, int length)
    {
        for(int i = 0; i < length; i++)
            removeAt(offset);

    }

    public void transformValues(TShortFunction function)
    {
        for(TShortLink l = head; got(l); l = l.getNext())
            l.setValue(function.execute(l.getValue()));

    }

    public void reverse()
    {
        TShortLink h = head;
        TShortLink t = tail;
        TShortLink next;
        TShortLink tmp;
        for(TShortLink l = head; got(l); tmp.setPrevious(next))
        {
            next = l.getNext();
            TShortLink prev = l.getPrevious();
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
        TShortLink start = getLinkAt(from);
        TShortLink stop = getLinkAt(to);
        TShortLink tmp = null;
        TShortLink tmpHead = start.getPrevious();
        for(TShortLink l = start; l != stop;)
        {
            TShortLink next = l.getNext();
            TShortLink prev = l.getPrevious();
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
            TShortLink l = getLinkAt(rand.nextInt(size()));
            removeLink(l);
            add(l.getValue());
        }

    }

    public TShortList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than end index ").append(end).toString());
        if(size < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than last index ").append(size).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(size).toString());
        TShortLinkedList ret = new TShortLinkedList();
        TShortLink tmp = getLinkAt(begin);
        for(int i = begin; i < end; i++)
        {
            ret.add(tmp.getValue());
            tmp = tmp.getNext();
        }

        return ret;
    }

    public short[] toArray()
    {
        return toArray(new short[size], 0, size);
    }

    public short[] toArray(int offset, int len)
    {
        return toArray(new short[len], offset, 0, len);
    }

    public short[] toArray(short dest[])
    {
        return toArray(dest, 0, size);
    }

    public short[] toArray(short dest[], int offset, int len)
    {
        return toArray(dest, offset, 0, len);
    }

    public short[] toArray(short dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= size())
            throw new ArrayIndexOutOfBoundsException(source_pos);
        TShortLink tmp = getLinkAt(source_pos);
        for(int i = 0; i < len; i++)
        {
            dest[dest_pos + i] = tmp.getValue();
            tmp = tmp.getNext();
        }

        return dest;
    }

    public boolean forEach(TShortProcedure procedure)
    {
        for(TShortLink l = head; got(l); l = l.getNext())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public boolean forEachDescending(TShortProcedure procedure)
    {
        for(TShortLink l = tail; got(l); l = l.getPrevious())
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
        TShortList tmp = subList(fromIndex, toIndex);
        short vals[] = tmp.toArray();
        Arrays.sort(vals);
        set(fromIndex, vals);
    }

    public void fill(short val)
    {
        fill(0, size, val);
    }

    public void fill(int fromIndex, int toIndex, short val)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        TShortLink l = getLinkAt(fromIndex);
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

    public int binarySearch(short value)
    {
        return binarySearch(value, 0, size());
    }

    public int binarySearch(short value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(toIndex > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index > size: ").append(toIndex).append(" > ").append(size).toString());
        if(toIndex < fromIndex)
            return -(fromIndex + 1);
        int from = fromIndex;
        TShortLink fromLink = getLinkAt(fromIndex);
        for(int to = toIndex; from < to;)
        {
            int mid = from + to >>> 1;
            TShortLink middle = getLink(fromLink, from, mid);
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

    public int indexOf(short value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, short value)
    {
        int count = offset;
        for(TShortLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                return count;
            count++;
        }

        return -1;
    }

    public int lastIndexOf(short value)
    {
        return lastIndexOf(0, value);
    }

    public int lastIndexOf(int offset, short value)
    {
        if(isEmpty())
            return -1;
        int last = -1;
        int count = offset;
        for(TShortLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                last = count;
            count++;
        }

        return last;
    }

    public boolean contains(short value)
    {
        if(isEmpty())
            return false;
        for(TShortLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
                return true;

        return false;
    }

    public TShortIterator iterator()
    {
        return new TShortIterator() {

            public short next()
            {
                if(TShortLinkedList.no(l))
                {
                    throw new NoSuchElementException();
                } else
                {
                    short ret = l.getValue();
                    current = l;
                    l = l.getNext();
                    return ret;
                }
            }

            public boolean hasNext()
            {
                return TShortLinkedList.got(l);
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

            TShortLink l;
            TShortLink current;
            final TShortLinkedList this$0;

            
            {
                this$0 = TShortLinkedList.this;
                super();
                l = head;
            }
        }
;
    }

    public TShortList grep(TShortProcedure condition)
    {
        TShortList ret = new TShortLinkedList();
        for(TShortLink l = head; got(l); l = l.getNext())
            if(condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public TShortList inverseGrep(TShortProcedure condition)
    {
        TShortList ret = new TShortLinkedList();
        for(TShortLink l = head; got(l); l = l.getNext())
            if(!condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public short max()
    {
        short ret = -32768;
        if(isEmpty())
            throw new IllegalStateException();
        for(TShortLink l = head; got(l); l = l.getNext())
            if(ret < l.getValue())
                ret = l.getValue();

        return ret;
    }

    public short min()
    {
        short ret = 32767;
        if(isEmpty())
            throw new IllegalStateException();
        for(TShortLink l = head; got(l); l = l.getNext())
            if(ret > l.getValue())
                ret = l.getValue();

        return ret;
    }

    public short sum()
    {
        short sum = 0;
        for(TShortLink l = head; got(l); l = l.getNext())
            sum += l.getValue();

        return sum;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeShort(no_entry_value);
        out.writeInt(size);
        short next;
        for(TShortIterator iterator = iterator(); iterator.hasNext(); out.writeShort(next))
            next = iterator.next();

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        no_entry_value = in.readShort();
        int len = in.readInt();
        for(int i = 0; i < len; i++)
            add(in.readShort());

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
        TShortLinkedList that = (TShortLinkedList)o;
        if(no_entry_value != that.no_entry_value)
            return false;
        if(size != that.size)
            return false;
        TShortIterator iterator = iterator();
        TShortIterator thatIterator = that.iterator();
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
        for(TShortIterator iterator = iterator(); iterator.hasNext();)
            result = 31 * result + HashFunctions.hash(iterator.next());

        return result;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        TShortIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            short next = it.next();
            buf.append(next);
            if(it.hasNext())
                buf.append(", ");
        } while(true);
        buf.append("}");
        return buf.toString();
    }

    short no_entry_value;
    int size;
    TShortLink head;
    TShortLink tail;

}
