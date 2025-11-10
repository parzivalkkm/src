// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtensibleList.java

package soot.jimple.infoflow.util.extensiblelist;

import java.io.PrintStream;
import java.util.*;

public class ExtensibleList
{
    private static class ExtensibleListIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(list == null)
                return false;
            if(it == null || !it.hasPrevious())
            {
                do
                {
                    int l;
                    do
                    {
                        l = list.previousLockedAt;
                        list = list.previous;
                        if(list == null)
                            return false;
                    } while(list.actualList == null);
                    if(l < 0)
                        l = list.actualList.size();
                    if(l < 0)
                        throw new RuntimeException("List has less than zero elements");
                    it = list.actualList.listIterator(l);
                } while(!it.hasPrevious());
                return true;
            } else
            {
                return it.hasPrevious();
            }
        }

        public Object next()
        {
            if(!hasNext())
                throw new ArrayIndexOutOfBoundsException("No more elements");
            else
                return it.previous();
        }

        public boolean isSamePosition(ExtensibleListIterator it2)
        {
            return list.actualList == it2.list && it.previousIndex() == it2.it.previousIndex();
        }

        ExtensibleList list;
        private ListIterator it;

        public ExtensibleListIterator(ExtensibleList start, ListIterator itStart)
        {
            list = start;
            it = itStart;
        }
    }


    public ExtensibleList(ExtensibleList original)
    {
        lastLocked = -1;
        actualList = null;
        savedHashCode = 0x80000000;
        synchronized(original)
        {
            size = original.size;
            previous = original;
            if(original.actualList != null)
            {
                previousLockedAt = original.actualList.size();
                original.lastLocked = Math.min(original.lastLocked, original.actualList.size());
                if(original.lastLocked == -1)
                    original.lastLocked = original.actualList.size();
            } else
            if(original.previous != null)
            {
                previousLockedAt = original.previousLockedAt;
                previous = original.previous;
            } else
            {
                previousLockedAt = 0;
            }
            parentHashCode = original.onlyElementHashCode();
        }
    }

    public int hashCode()
    {
        return onlyElementHashCode() ^ size * 15;
    }

    private int onlyElementHashCode()
    {
        if(savedHashCode != 0x80000000)
            return savedHashCode;
        int h = parentHashCode;
        if(actualList != null)
        {
            for(Iterator iterator = actualList.iterator(); iterator.hasNext();)
            {
                Object l = iterator.next();
                h = 31 * h + l.hashCode();
            }

        }
        savedHashCode = h;
        return h;
    }

    public ExtensibleList()
    {
        lastLocked = -1;
        actualList = null;
        savedHashCode = 0x80000000;
        previousLockedAt = -1;
        parentHashCode = 0;
    }

    public int size()
    {
        return size;
    }

    public ExtensibleList add(Object add)
    {
        if(actualList == null)
            actualList = new ArrayList(4);
        actualList.add(add);
        size++;
        savedHashCode = 0x80000000;
        return this;
    }

    private void printStats()
    {
        int i = 0;
        int max = 0;
        int min = 0;
        for(ExtensibleList list = this; list != null; list = list.previous)
        {
            i++;
            if(list.actualList != null)
                max = Math.max(max, list.actualList.size());
            if(list.actualList != null)
                min = Math.min(min, list.actualList.size());
        }

        System.out.println(String.format("%d list parts for %d elements, min: %d, max: %d", new Object[] {
            Integer.valueOf(i), Integer.valueOf(size), Integer.valueOf(min), Integer.valueOf(max)
        }));
    }

    public transient ExtensibleList addAll(Object add[])
    {
        for(int i = 0; i < add.length; i++)
            add(add[i]);

        return this;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public Object removeLast()
    {
        return getOrRemoveLast(true);
    }

    public ExtensibleListIterator reverseIterator()
    {
        ListIterator itStart;
        if(actualList != null)
            itStart = actualList.listIterator(actualList.size());
        else
            itStart = null;
        return new ExtensibleListIterator(this, itStart);
    }

    public Object getLast()
    {
        return getOrRemoveLast(false);
    }

    private Object getOrRemoveLast(boolean remove)
    {
        ExtensibleList check;
        int lockedAt;
        boolean updateHash;
        if(size == 0)
            return null;
        check = this;
        lockedAt = -1;
        updateHash = remove;
_L1:
        int elem;
        ExtensibleList extensiblelist;
        if(check == null)
            break MISSING_BLOCK_LABEL_582;
        if(check.actualList == null || check.actualList.isEmpty())
            break MISSING_BLOCK_LABEL_567;
        if(lockedAt == -1)
            elem = check.actualList.size() - 1;
        else
            elem = lockedAt;
        if(!remove)
            break MISSING_BLOCK_LABEL_437;
        if(elem >= check.lastLocked)
            break MISSING_BLOCK_LABEL_287;
        ExtensibleList result = new ExtensibleList();
        result.actualList = new ArrayList(size);
        ExtensibleListIterator it = reverseIterator();
        it.next();
        Object n;
        for(; it.hasNext(); result.actualList.add(n))
            n = it.next();

        Collections.reverse(result.actualList);
        result.size = size - 1;
        updateHash = false;
        extensiblelist = result;
        if(updateHash)
        {
            ExtensibleList update = this;
            List chain = new ArrayList();
            do
            {
                chain.add(update);
                if(update == check)
                    break;
                update = update.previous;
            } while(true);
            int parentHashCode = check.parentHashCode;
            for(ListIterator l = chain.listIterator(chain.size()); l.hasPrevious();)
            {
                ExtensibleList list = (ExtensibleList)l.previous();
                list.parentHashCode = parentHashCode;
                list.savedHashCode = 0x80000000;
                parentHashCode = list.onlyElementHashCode();
            }

        }
        return extensiblelist;
        Object obj1;
        Object b = check.actualList.remove(elem);
        size--;
        savedHashCode = 0x80000000;
        obj1 = b;
        if(updateHash)
        {
            ExtensibleList update = this;
            List chain = new ArrayList();
            do
            {
                chain.add(update);
                if(update == check)
                    break;
                update = update.previous;
            } while(true);
            int parentHashCode = check.parentHashCode;
            for(ListIterator l = chain.listIterator(chain.size()); l.hasPrevious();)
            {
                ExtensibleList list = (ExtensibleList)l.previous();
                list.parentHashCode = parentHashCode;
                list.savedHashCode = 0x80000000;
                parentHashCode = list.onlyElementHashCode();
            }

        }
        return obj1;
        Object obj = check.actualList.get(elem);
        if(updateHash)
        {
            ExtensibleList update = this;
            List chain = new ArrayList();
            do
            {
                chain.add(update);
                if(update == check)
                    break;
                update = update.previous;
            } while(true);
            int parentHashCode = check.parentHashCode;
            for(ListIterator l = chain.listIterator(chain.size()); l.hasPrevious();)
            {
                ExtensibleList list = (ExtensibleList)l.previous();
                list.parentHashCode = parentHashCode;
                list.savedHashCode = 0x80000000;
                parentHashCode = list.onlyElementHashCode();
            }

        }
        return obj;
        lockedAt = check.previousLockedAt - 1;
        check = check.previous;
          goto _L1
        if(remove)
            throw new RuntimeException("No element found to delete");
        if(updateHash)
        {
            ExtensibleList update = this;
            List chain = new ArrayList();
            do
            {
                chain.add(update);
                if(update == check)
                    break;
                update = update.previous;
            } while(true);
            int parentHashCode = check.parentHashCode;
            for(ListIterator l = chain.listIterator(chain.size()); l.hasPrevious();)
            {
                ExtensibleList list = (ExtensibleList)l.previous();
                list.parentHashCode = parentHashCode;
                list.savedHashCode = 0x80000000;
                parentHashCode = list.onlyElementHashCode();
            }

        }
        break MISSING_BLOCK_LABEL_832;
        Exception exception;
        exception;
        if(updateHash)
        {
            ExtensibleList update = this;
            List chain = new ArrayList();
            do
            {
                chain.add(update);
                if(update == check)
                    break;
                update = update.previous;
            } while(true);
            int parentHashCode = check.parentHashCode;
            for(ListIterator l = chain.listIterator(chain.size()); l.hasPrevious();)
            {
                ExtensibleList list = (ExtensibleList)l.previous();
                list.parentHashCode = parentHashCode;
                list.savedHashCode = 0x80000000;
                parentHashCode = list.onlyElementHashCode();
            }

        }
        throw exception;
        return null;
    }

    public boolean equals(Object obj)
    {
        ExtensibleList other = (ExtensibleList)obj;
        if(other.size != size)
            return false;
        if(previous == other.previous)
        {
            if(previousLockedAt != other.previousLockedAt)
                return false;
            if(actualList == null || actualList.isEmpty())
                return other.actualList == null || other.actualList.isEmpty();
            else
                return actualList.equals(other.actualList);
        }
        ExtensibleListIterator it1 = reverseIterator();
        ExtensibleListIterator it2 = other.reverseIterator();
        Object t1;
        Object t2;
        do
        {
            boolean i1 = it1.hasNext();
            boolean i2 = it2.hasNext();
            if(i1 != i2)
                return false;
            if(!i1)
                return true;
            if(it1.isSamePosition(it2))
                return true;
            t1 = it1.next();
            t2 = it2.next();
        } while(t1.equals(t2));
        return false;
    }

    public Object getFirstSlow()
    {
        ExtensibleList list = this;
        Object first = null;
        do
        {
            if(list.actualList != null)
                first = list.actualList.get(0);
            if(list.previous != null)
                list = list.previous;
            else
                return first;
        } while(true);
    }

    public ExtensibleList addFirstSlow(Object toAdd)
    {
        ExtensibleList list = new ExtensibleList();
        list.actualList = new LinkedList();
        for(ExtensibleListIterator it = reverseIterator(); it.hasNext(); list.actualList.add(0, it.next()));
        list.actualList.add(0, toAdd);
        list.size = size + 1;
        return list;
    }

    public String toString()
    {
        List res = new ArrayList();
        for(ExtensibleListIterator it = reverseIterator(); it.hasNext(); res.add(it.next()));
        Collections.reverse(res);
        return res.toString();
    }

    public List getActualList()
    {
        return actualList;
    }

    ExtensibleList previous;
    int size;
    int lastLocked;
    private List actualList;
    private int previousLockedAt;
    private int savedHashCode;
    private int parentHashCode;


}
