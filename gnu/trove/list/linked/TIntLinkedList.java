// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.TIntCollection;
import gnu.trove.function.TIntFunction;
import gnu.trove.impl.HashFunctions;
import gnu.trove.iterator.TIntIterator;
import gnu.trove.list.TIntList;
import gnu.trove.procedure.TIntProcedure;
import java.io.*;
import java.util.*;

public class TIntLinkedList
    implements TIntList, Externalizable
{
    class RemoveProcedure
        implements TIntProcedure
    {

        public boolean execute(int value)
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
        final TIntLinkedList this$0;

        RemoveProcedure()
        {
            this$0 = TIntLinkedList.this;
            super();
            changed = false;
        }
    }

    static class TIntLink
    {

        public int getValue()
        {
            return value;
        }

        public void setValue(int value)
        {
            this.value = value;
        }

        public TIntLink getPrevious()
        {
            return previous;
        }

        public void setPrevious(TIntLink previous)
        {
            this.previous = previous;
        }

        public TIntLink getNext()
        {
            return next;
        }

        public void setNext(TIntLink next)
        {
            this.next = next;
        }

        int value;
        TIntLink previous;
        TIntLink next;

        TIntLink(int value)
        {
            this.value = value;
        }
    }


    public TIntLinkedList()
    {
        head = null;
        tail = head;
    }

    public TIntLinkedList(int no_entry_value)
    {
        head = null;
        tail = head;
        this.no_entry_value = no_entry_value;
    }

    public TIntLinkedList(TIntList list)
    {
        head = null;
        tail = head;
        no_entry_value = list.getNoEntryValue();
        int next;
        for(TIntIterator iterator = list.iterator(); iterator.hasNext(); add(next))
            next = iterator.next();

    }

    public int getNoEntryValue()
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

    public boolean add(int val)
    {
        TIntLink l = new TIntLink(val);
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

    public void add(int vals[])
    {
        int arr$[] = vals;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int val = arr$[i$];
            add(val);
        }

    }

    public void add(int vals[], int offset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            int val = vals[offset + i];
            add(val);
        }

    }

    public void insert(int offset, int value)
    {
        TIntLinkedList tmp = new TIntLinkedList();
        tmp.add(value);
        insert(offset, tmp);
    }

    public void insert(int offset, int values[])
    {
        insert(offset, link(values, 0, values.length));
    }

    public void insert(int offset, int values[], int valOffset, int len)
    {
        insert(offset, link(values, valOffset, len));
    }

    void insert(int offset, TIntLinkedList tmp)
    {
        TIntLink l = getLinkAt(offset);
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
            TIntLink prev = l.getPrevious();
            l.getPrevious().setNext(tmp.head);
            tmp.tail.setNext(l);
            l.setPrevious(tmp.tail);
            tmp.head.setPrevious(prev);
        }
    }

    static TIntLinkedList link(int values[], int valOffset, int len)
    {
        TIntLinkedList ret = new TIntLinkedList();
        for(int i = 0; i < len; i++)
            ret.add(values[valOffset + i]);

        return ret;
    }

    public int get(int offset)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TIntLink l = getLinkAt(offset);
        if(no(l))
            return no_entry_value;
        else
            return l.getValue();
    }

    public TIntLink getLinkAt(int offset)
    {
        if(offset >= size())
            return null;
        if(offset <= size() >>> 1)
            return getLink(head, 0, offset, true);
        else
            return getLink(tail, size() - 1, offset, false);
    }

    private static TIntLink getLink(TIntLink l, int idx, int offset)
    {
        return getLink(l, idx, offset, true);
    }

    private static TIntLink getLink(TIntLink l, int idx, int offset, boolean next)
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

    public int set(int offset, int val)
    {
        if(offset > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index ").append(offset).append(" exceeds size ").append(size).toString());
        TIntLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("at offset ").append(offset).toString());
        } else
        {
            int prev = l.getValue();
            l.setValue(val);
            return prev;
        }
    }

    public void set(int offset, int values[])
    {
        set(offset, values, 0, values.length);
    }

    public void set(int offset, int values[], int valOffset, int length)
    {
        for(int i = 0; i < length; i++)
        {
            int value = values[valOffset + i];
            set(offset + i, value);
        }

    }

    public int replace(int offset, int val)
    {
        return set(offset, val);
    }

    public void clear()
    {
        size = 0;
        head = null;
        tail = null;
    }

    public boolean remove(int value)
    {
        boolean changed = false;
        for(TIntLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
            {
                changed = true;
                removeLink(l);
            }

        return changed;
    }

    private void removeLink(TIntLink l)
    {
        if(no(l))
            return;
        size--;
        TIntLink prev = l.getPrevious();
        TIntLink next = l.getNext();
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
            if(o instanceof Integer)
            {
                Integer i = (Integer)o;
                if(!contains(i.intValue()))
                    return false;
            } else
            {
                return false;
            }
        }

        return true;
    }

    public boolean containsAll(TIntCollection collection)
    {
        if(isEmpty())
            return false;
        for(TIntIterator it = collection.iterator(); it.hasNext();)
        {
            int i = it.next();
            if(!contains(i))
                return false;
        }

        return true;
    }

    public boolean containsAll(int array[])
    {
        if(isEmpty())
            return false;
        int arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int i = arr$[i$];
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
            Integer v = (Integer)i$.next();
            if(add(v.intValue()))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(TIntCollection collection)
    {
        boolean ret = false;
        TIntIterator it = collection.iterator();
        do
        {
            if(!it.hasNext())
                break;
            int i = it.next();
            if(add(i))
                ret = true;
        } while(true);
        return ret;
    }

    public boolean addAll(int array[])
    {
        boolean ret = false;
        int arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int i = arr$[i$];
            if(add(i))
                ret = true;
        }

        return ret;
    }

    public boolean retainAll(Collection collection)
    {
        boolean modified = false;
        TIntIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(!collection.contains(Integer.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean retainAll(TIntCollection collection)
    {
        boolean modified = false;
        TIntIterator iter = iterator();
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

    public boolean retainAll(int array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TIntIterator iter = iterator();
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
        TIntIterator iter = iterator();
        do
        {
            if(!iter.hasNext())
                break;
            if(collection.contains(Integer.valueOf(iter.next())))
            {
                iter.remove();
                modified = true;
            }
        } while(true);
        return modified;
    }

    public boolean removeAll(TIntCollection collection)
    {
        boolean modified = false;
        TIntIterator iter = iterator();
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

    public boolean removeAll(int array[])
    {
        Arrays.sort(array);
        boolean modified = false;
        TIntIterator iter = iterator();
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

    public int removeAt(int offset)
    {
        TIntLink l = getLinkAt(offset);
        if(no(l))
        {
            throw new ArrayIndexOutOfBoundsException((new StringBuilder()).append("no elemenet at ").append(offset).toString());
        } else
        {
            int prev = l.getValue();
            removeLink(l);
            return prev;
        }
    }

    public void remove(int offset, int length)
    {
        for(int i = 0; i < length; i++)
            removeAt(offset);

    }

    public void transformValues(TIntFunction function)
    {
        for(TIntLink l = head; got(l); l = l.getNext())
            l.setValue(function.execute(l.getValue()));

    }

    public void reverse()
    {
        TIntLink h = head;
        TIntLink t = tail;
        TIntLink next;
        TIntLink tmp;
        for(TIntLink l = head; got(l); tmp.setPrevious(next))
        {
            next = l.getNext();
            TIntLink prev = l.getPrevious();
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
        TIntLink start = getLinkAt(from);
        TIntLink stop = getLinkAt(to);
        TIntLink tmp = null;
        TIntLink tmpHead = start.getPrevious();
        for(TIntLink l = start; l != stop;)
        {
            TIntLink next = l.getNext();
            TIntLink prev = l.getPrevious();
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
            TIntLink l = getLinkAt(rand.nextInt(size()));
            removeLink(l);
            add(l.getValue());
        }

    }

    public TIntList subList(int begin, int end)
    {
        if(end < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than end index ").append(end).toString());
        if(size < begin)
            throw new IllegalArgumentException((new StringBuilder()).append("begin index ").append(begin).append(" greater than last index ").append(size).toString());
        if(begin < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(end > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index < ").append(size).toString());
        TIntLinkedList ret = new TIntLinkedList();
        TIntLink tmp = getLinkAt(begin);
        for(int i = begin; i < end; i++)
        {
            ret.add(tmp.getValue());
            tmp = tmp.getNext();
        }

        return ret;
    }

    public int[] toArray()
    {
        return toArray(new int[size], 0, size);
    }

    public int[] toArray(int offset, int len)
    {
        return toArray(new int[len], offset, 0, len);
    }

    public int[] toArray(int dest[])
    {
        return toArray(dest, 0, size);
    }

    public int[] toArray(int dest[], int offset, int len)
    {
        return toArray(dest, offset, 0, len);
    }

    public int[] toArray(int dest[], int source_pos, int dest_pos, int len)
    {
        if(len == 0)
            return dest;
        if(source_pos < 0 || source_pos >= size())
            throw new ArrayIndexOutOfBoundsException(source_pos);
        TIntLink tmp = getLinkAt(source_pos);
        for(int i = 0; i < len; i++)
        {
            dest[dest_pos + i] = tmp.getValue();
            tmp = tmp.getNext();
        }

        return dest;
    }

    public boolean forEach(TIntProcedure procedure)
    {
        for(TIntLink l = head; got(l); l = l.getNext())
            if(!procedure.execute(l.getValue()))
                return false;

        return true;
    }

    public boolean forEachDescending(TIntProcedure procedure)
    {
        for(TIntLink l = tail; got(l); l = l.getPrevious())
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
        TIntList tmp = subList(fromIndex, toIndex);
        int vals[] = tmp.toArray();
        Arrays.sort(vals);
        set(fromIndex, vals);
    }

    public void fill(int val)
    {
        fill(0, size, val);
    }

    public void fill(int fromIndex, int toIndex, int val)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        TIntLink l = getLinkAt(fromIndex);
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

    public int binarySearch(int value)
    {
        return binarySearch(value, 0, size());
    }

    public int binarySearch(int value, int fromIndex, int toIndex)
    {
        if(fromIndex < 0)
            throw new IndexOutOfBoundsException("begin index can not be < 0");
        if(toIndex > size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("end index > size: ").append(toIndex).append(" > ").append(size).toString());
        if(toIndex < fromIndex)
            return -(fromIndex + 1);
        int from = fromIndex;
        TIntLink fromLink = getLinkAt(fromIndex);
        for(int to = toIndex; from < to;)
        {
            int mid = from + to >>> 1;
            TIntLink middle = getLink(fromLink, from, mid);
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

    public int indexOf(int value)
    {
        return indexOf(0, value);
    }

    public int indexOf(int offset, int value)
    {
        int count = offset;
        for(TIntLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                return count;
            count++;
        }

        return -1;
    }

    public int lastIndexOf(int value)
    {
        return lastIndexOf(0, value);
    }

    public int lastIndexOf(int offset, int value)
    {
        if(isEmpty())
            return -1;
        int last = -1;
        int count = offset;
        for(TIntLink l = getLinkAt(offset); got(l.getNext()); l = l.getNext())
        {
            if(l.getValue() == value)
                last = count;
            count++;
        }

        return last;
    }

    public boolean contains(int value)
    {
        if(isEmpty())
            return false;
        for(TIntLink l = head; got(l); l = l.getNext())
            if(l.getValue() == value)
                return true;

        return false;
    }

    public TIntIterator iterator()
    {
        return new TIntIterator() {

            public int next()
            {
                if(TIntLinkedList.no(l))
                {
                    throw new NoSuchElementException();
                } else
                {
                    int ret = l.getValue();
                    current = l;
                    l = l.getNext();
                    return ret;
                }
            }

            public boolean hasNext()
            {
                return TIntLinkedList.got(l);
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

            TIntLink l;
            TIntLink current;
            final TIntLinkedList this$0;

            
            {
                this$0 = TIntLinkedList.this;
                super();
                l = head;
            }
        }
;
    }

    public TIntList grep(TIntProcedure condition)
    {
        TIntList ret = new TIntLinkedList();
        for(TIntLink l = head; got(l); l = l.getNext())
            if(condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public TIntList inverseGrep(TIntProcedure condition)
    {
        TIntList ret = new TIntLinkedList();
        for(TIntLink l = head; got(l); l = l.getNext())
            if(!condition.execute(l.getValue()))
                ret.add(l.getValue());

        return ret;
    }

    public int max()
    {
        int ret = 0x80000000;
        if(isEmpty())
            throw new IllegalStateException();
        for(TIntLink l = head; got(l); l = l.getNext())
            if(ret < l.getValue())
                ret = l.getValue();

        return ret;
    }

    public int min()
    {
        int ret = 0x7fffffff;
        if(isEmpty())
            throw new IllegalStateException();
        for(TIntLink l = head; got(l); l = l.getNext())
            if(ret > l.getValue())
                ret = l.getValue();

        return ret;
    }

    public int sum()
    {
        int sum = 0;
        for(TIntLink l = head; got(l); l = l.getNext())
            sum += l.getValue();

        return sum;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeInt(no_entry_value);
        out.writeInt(size);
        int next;
        for(TIntIterator iterator = iterator(); iterator.hasNext(); out.writeInt(next))
            next = iterator.next();

    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        no_entry_value = in.readInt();
        int len = in.readInt();
        for(int i = 0; i < len; i++)
            add(in.readInt());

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
        TIntLinkedList that = (TIntLinkedList)o;
        if(no_entry_value != that.no_entry_value)
            return false;
        if(size != that.size)
            return false;
        TIntIterator iterator = iterator();
        TIntIterator thatIterator = that.iterator();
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
        for(TIntIterator iterator = iterator(); iterator.hasNext();)
            result = 31 * result + HashFunctions.hash(iterator.next());

        return result;
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder("{");
        TIntIterator it = iterator();
        do
        {
            if(!it.hasNext())
                break;
            int next = it.next();
            buf.append(next);
            if(it.hasNext())
                buf.append(", ");
        } while(true);
        buf.append("}");
        return buf.toString();
    }

    int no_entry_value;
    int size;
    TIntLink head;
    TIntLink tail;

}
