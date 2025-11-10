// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashChain.java

package soot.util;

import java.io.Serializable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

// Referenced classes of package soot.util:
//            Chain

public class HashChain extends AbstractCollection
    implements Chain
{
    protected class LinkIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(stateCount != iteratorStateCount)
                throw new ConcurrentModificationException();
            if(destination == null)
                return currentLink.getNext() != null;
            else
                return destination != currentLink.getItem();
        }

        public Object next()
            throws NoSuchElementException
        {
            if(stateCount != iteratorStateCount)
                throw new ConcurrentModificationException();
            Link temp = currentLink.getNext();
            if(temp == null)
            {
                String exceptionMsg;
                if(destination != null && destination != currentLink.getItem())
                    exceptionMsg = "HashChain.LinkIterator.next() reached end of chain without reaching specified tail unit";
                else
                    exceptionMsg = "HashChain.LinkIterator.next() called past the end of the Chain";
                throw new NoSuchElementException(exceptionMsg);
            } else
            {
                currentLink = temp;
                state = true;
                return currentLink.getItem();
            }
        }

        public void remove()
            throws IllegalStateException
        {
            if(stateCount != iteratorStateCount)
                throw new ConcurrentModificationException();
            stateCount++;
            iteratorStateCount++;
            if(!state)
            {
                throw new IllegalStateException();
            } else
            {
                currentLink.unlinkSelf();
                map.remove(currentLink.getItem());
                state = false;
                return;
            }
        }

        public String toString()
        {
            if(currentLink == null)
                return (new StringBuilder()).append("Current object under iterator is null").append(super.toString()).toString();
            else
                return currentLink.toString();
        }

        private final Object destination;
        private Link currentLink;
        private int iteratorStateCount;
        private boolean state;
        final HashChain this$0;

        public LinkIterator(Object from)
        {
            this(from, null);
        }

        public LinkIterator(Object from, Object to)
        {
            this.this$0 = HashChain.this;
            super();
            if(from == null)
                throw new RuntimeException("Chain cannot contain null objects!");
            Link nextLink = (Link)map.get(from);
            if(nextLink == null)
            {
                throw new NoSuchElementException((new StringBuilder()).append("HashChain.LinkIterator(obj) with obj that is not in the chain: ").append(from.toString()).toString());
            } else
            {
                destination = to;
                currentLink = new Link(null);
                currentLink.setNext(nextLink);
                iteratorStateCount = stateCount;
                state = false;
                return;
            }
        }
    }

    protected class Link
        implements Serializable
    {

        public Link getNext()
        {
            return nextLink;
        }

        public Link getPrevious()
        {
            return previousLink;
        }

        public void setNext(Link link)
        {
            nextLink = link;
        }

        public void setPrevious(Link link)
        {
            previousLink = link;
        }

        public void unlinkSelf()
        {
            bind(previousLink, nextLink);
        }

        public Link insertAfter(Object item)
        {
            Link newLink = new Link(item);
            bind(newLink, nextLink);
            bind(this, newLink);
            return newLink;
        }

        public Link insertBefore(Object item)
        {
            Link newLink = new Link(item);
            bind(previousLink, newLink);
            bind(newLink, this);
            return newLink;
        }

        private void bind(Link a, Link b)
        {
            if(a == null)
                firstItem = b != null ? b.item : null;
            else
                a.nextLink = b;
            if(b == null)
                lastItem = a != null ? a.item : null;
            else
                b.previousLink = a;
        }

        public Object getItem()
        {
            return item;
        }

        public String toString()
        {
            if(item != null)
                return item.toString();
            else
                return (new StringBuilder()).append("Link item is null: ").append(super.toString()).toString();
        }

        private Link nextLink;
        private Link previousLink;
        private Object item;
        final HashChain this$0;

        public Link(Object item)
        {
            this.this$0 = HashChain.this;
            super();
            this.item = item;
            nextLink = null;
            previousLink = null;
        }
    }

    private static class EmptyIteratorSingleton
    {

        static final Iterator INSTANCE = new Iterator() {

            public boolean hasNext()
            {
                return false;
            }

            public Object next()
            {
                return null;
            }

            public void remove()
            {
            }

        }
;


        private EmptyIteratorSingleton()
        {
        }
    }


    public HashChain()
    {
        stateCount = 0;
        map = new ConcurrentHashMap();
        firstItem = null;
        lastItem = null;
    }

    public HashChain(int initialCapacity)
    {
        stateCount = 0;
        map = new ConcurrentHashMap(initialCapacity);
        firstItem = null;
        lastItem = null;
    }

    public HashChain(Chain src)
    {
        this(src.size());
        addAll(src);
    }

    protected static Iterator emptyIterator()
    {
        Iterator retVal = EmptyIteratorSingleton.INSTANCE;
        return retVal;
    }

    public synchronized void clear()
    {
        stateCount++;
        firstItem = lastItem = null;
        map.clear();
    }

    public synchronized void swapWith(Object out, Object in)
    {
        insertBefore(in, out);
        remove(out);
    }

    public synchronized boolean add(Object item)
    {
        addLast(item);
        return true;
    }

    public synchronized Collection getElementsUnsorted()
    {
        return map.keySet();
    }

    /**
     * @deprecated Method toList is deprecated
     */

    public static List toList(Chain c)
    {
        return new ArrayList(c);
    }

    public synchronized boolean follows(Object someObject, Object someReferenceObject)
    {
        Iterator it;
        try
        {
            it = iterator(someReferenceObject);
        }
        catch(NoSuchElementException e)
        {
            return false;
        }
        while(it.hasNext()) 
            if(it.next() == someObject)
                return true;
        return false;
    }

    public synchronized boolean contains(Object o)
    {
        return map.containsKey(o);
    }

    public synchronized boolean containsAll(Collection c)
    {
        for(Iterator iterator1 = c.iterator(); iterator1.hasNext();)
        {
            Object next = iterator1.next();
            if(!map.containsKey(next))
                return false;
        }

        return true;
    }

    public synchronized void insertAfter(Object toInsert, Object point)
    {
        if(toInsert == null)
            throw new RuntimeException("Cannot insert a null object into a Chain!");
        if(point == null)
            throw new RuntimeException("Insertion point cannot be null!");
        if(map.containsKey(toInsert))
            throw new RuntimeException("Chain already contains object.");
        Link temp = (Link)map.get(point);
        if(temp == null)
        {
            throw new RuntimeException("Insertion point not found in chain!");
        } else
        {
            stateCount++;
            Link newLink = temp.insertAfter(toInsert);
            map.put(toInsert, newLink);
            return;
        }
    }

    public synchronized void insertAfter(Collection toInsert, Object point)
    {
        if(toInsert == null)
            throw new RuntimeException("Cannot insert a null Collection into a Chain!");
        if(point == null)
            throw new RuntimeException("Insertion point cannot be null!");
        Object previousPoint = point;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext();)
        {
            Object o = iterator1.next();
            insertAfter(o, previousPoint);
            previousPoint = o;
        }

    }

    public synchronized void insertAfter(List toInsert, Object point)
    {
        insertAfter(((Collection) (toInsert)), point);
    }

    public synchronized void insertAfter(Chain toInsert, Object point)
    {
        insertAfter(((Collection) (toInsert)), point);
    }

    public synchronized void insertBefore(Object toInsert, Object point)
    {
        if(toInsert == null)
            throw new RuntimeException("Cannot insert a null object into a Chain!");
        if(point == null)
            throw new RuntimeException("Insertion point cannot be null!");
        if(map.containsKey(toInsert))
            throw new RuntimeException("Chain already contains object.");
        Link temp = (Link)map.get(point);
        if(temp == null)
        {
            throw new RuntimeException("Insertion point not found in chain!");
        } else
        {
            stateCount++;
            Link newLink = temp.insertBefore(toInsert);
            map.put(toInsert, newLink);
            return;
        }
    }

    public synchronized void insertBefore(Collection toInsert, Object point)
    {
        if(toInsert == null)
            throw new RuntimeException("Cannot insert a null Collection into a Chain!");
        if(point == null)
            throw new RuntimeException("Insertion point cannot be null!");
        Object o;
        for(Iterator iterator1 = toInsert.iterator(); iterator1.hasNext(); insertBefore(o, point))
            o = iterator1.next();

    }

    public synchronized void insertBefore(List toInsert, Object point)
    {
        insertBefore(((Collection) (toInsert)), point);
    }

    public synchronized void insertBefore(Chain toInsert, Object point)
    {
        insertBefore(((Collection) (toInsert)), point);
    }

    public static HashChain listToHashChain(List list)
    {
        HashChain c = new HashChain();
        Object next;
        for(Iterator iterator1 = list.iterator(); iterator1.hasNext(); c.addLast(next))
            next = iterator1.next();

        return c;
    }

    public synchronized boolean remove(Object item)
    {
        if(item == null)
            throw new RuntimeException("Cannot remove a null object from a Chain!");
        stateCount++;
        Link link = (Link)map.get(item);
        if(link != null)
        {
            link.unlinkSelf();
            map.remove(item);
            return true;
        } else
        {
            return false;
        }
    }

    public synchronized void addFirst(Object item)
    {
        if(item == null)
            throw new RuntimeException("Cannot insert a null object into a Chain!");
        stateCount++;
        if(map.containsKey(item))
            throw new RuntimeException("Chain already contains object.");
        Link newLink;
        if(firstItem != null)
        {
            Link temp = (Link)map.get(firstItem);
            newLink = temp.insertBefore(item);
        } else
        {
            newLink = new Link(item);
            firstItem = lastItem = item;
        }
        map.put(item, newLink);
    }

    public synchronized void addLast(Object item)
    {
        if(item == null)
            throw new RuntimeException("Cannot insert a null object into a Chain!");
        stateCount++;
        if(map.containsKey(item))
            throw new RuntimeException((new StringBuilder()).append("Chain already contains object: ").append(item).toString());
        Link newLink;
        if(lastItem != null)
        {
            Link temp = (Link)map.get(lastItem);
            newLink = temp.insertAfter(item);
        } else
        {
            newLink = new Link(item);
            firstItem = lastItem = item;
        }
        map.put(item, newLink);
    }

    public synchronized void removeFirst()
    {
        stateCount++;
        Object item = firstItem;
        ((Link)map.get(item)).unlinkSelf();
        map.remove(item);
    }

    public synchronized void removeLast()
    {
        stateCount++;
        Object item = lastItem;
        ((Link)map.get(item)).unlinkSelf();
        map.remove(item);
    }

    public synchronized Object getFirst()
    {
        if(firstItem == null)
            throw new NoSuchElementException();
        else
            return firstItem;
    }

    public synchronized Object getLast()
    {
        if(lastItem == null)
            throw new NoSuchElementException();
        else
            return lastItem;
    }

    public synchronized Object getSuccOf(Object point)
        throws NoSuchElementException
    {
        Link link = (Link)map.get(point);
        if(link == null)
        {
            throw new NoSuchElementException();
        } else
        {
            link = link.getNext();
            return link != null ? link.getItem() : null;
        }
    }

    public synchronized Object getPredOf(Object point)
        throws NoSuchElementException
    {
        if(point == null)
            throw new RuntimeException("Chain cannot contain null objects!");
        Link link = (Link)map.get(point);
        if(link == null)
        {
            throw new NoSuchElementException();
        } else
        {
            link = link.getPrevious();
            return link != null ? link.getItem() : null;
        }
    }

    public Iterator snapshotIterator()
    {
        if(firstItem == null || isEmpty())
            return emptyIterator();
        else
            return (new ArrayList(this)).iterator();
    }

    public Iterator snapshotIterator(Object from)
    {
        if(from == null || firstItem == null || isEmpty())
            return emptyIterator();
        ArrayList l = new ArrayList(map.size());
        Object next;
        for(Iterator it = new LinkIterator(from); it.hasNext(); l.add(next))
            next = it.next();

        return l.iterator();
    }

    public synchronized Iterator iterator()
    {
        if(firstItem == null || isEmpty())
            return emptyIterator();
        else
            return new LinkIterator(firstItem);
    }

    public synchronized Iterator iterator(Object from)
    {
        if(from == null || firstItem == null || isEmpty())
            return emptyIterator();
        else
            return new LinkIterator(from);
    }

    public synchronized Iterator iterator(Object head, Object tail)
    {
        if(head == null || firstItem == null || isEmpty())
            return emptyIterator();
        if(getPredOf(head) == tail)
            return emptyIterator();
        else
            return new LinkIterator(head, tail);
    }

    public synchronized int size()
    {
        return map.size();
    }

    public synchronized String toString()
    {
        StringBuilder strBuf = new StringBuilder();
        strBuf.append('[');
        boolean b = false;
        Object next;
        for(Iterator iterator1 = iterator(); iterator1.hasNext(); strBuf.append(next.toString()))
        {
            next = iterator1.next();
            if(!b)
                b = true;
            else
                strBuf.append(", ");
        }

        strBuf.append(']');
        return strBuf.toString();
    }

    public long getModificationCount()
    {
        return (long)stateCount;
    }

    protected final Map map;
    protected Object firstItem;
    protected Object lastItem;
    protected int stateCount;
}
