// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PatchingChain.java

package soot;

import java.util.*;
import soot.util.Chain;

// Referenced classes of package soot:
//            Unit

public class PatchingChain extends AbstractCollection
    implements Chain
{
    protected class PatchingIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            return innerIterator.hasNext();
        }

        public Unit next()
        {
            lastObject = (Unit)innerIterator.next();
            state = true;
            return lastObject;
        }

        public void remove()
        {
            if(!state)
            {
                throw new IllegalStateException("remove called before first next() call");
            } else
            {
                state = false;
                PatchingChain.patchBeforeRemoval(innerChain, lastObject);
                innerIterator.remove();
                return;
            }
        }

        public volatile Object next()
        {
            return next();
        }

        protected final Chain innerChain;
        protected final Iterator innerIterator;
        protected Unit lastObject;
        protected boolean state;
        final PatchingChain this$0;

        protected PatchingIterator(Chain innerChain)
        {
            this.this$0 = PatchingChain.this;
            super();
            state = false;
            this.innerChain = innerChain;
            innerIterator = innerChain.iterator();
        }

        protected PatchingIterator(Chain innerChain, Unit u)
        {
            this.this$0 = PatchingChain.this;
            super();
            state = false;
            this.innerChain = innerChain;
            innerIterator = innerChain.iterator(u);
        }

        protected PatchingIterator(Chain innerChain, Unit head, Unit tail)
        {
            this.this$0 = PatchingChain.this;
            super();
            state = false;
            this.innerChain = innerChain;
            innerIterator = innerChain.iterator(head, tail);
        }
    }


    public PatchingChain(Chain aChain)
    {
        innerChain = aChain;
    }

    public Chain getNonPatchingChain()
    {
        return innerChain;
    }

    public boolean add(Unit o)
    {
        return innerChain.add(o);
    }

    public void swapWith(Unit out, Unit in)
    {
        innerChain.swapWith(out, in);
        out.redirectJumpsToThisTo(in);
    }

    public void insertAfter(Unit toInsert, Unit point)
    {
        innerChain.insertAfter(toInsert, point);
    }

    public void insertAfter(List toInsert, Unit point)
    {
        innerChain.insertAfter(toInsert, point);
    }

    public void insertAfter(Chain toInsert, Unit point)
    {
        innerChain.insertAfter(toInsert, point);
    }

    public void insertAfter(Collection toInsert, Unit point)
    {
        innerChain.insertAfter(toInsert, point);
    }

    public void insertBefore(List toInsert, Unit point)
    {
        if(!toInsert.isEmpty())
        {
            Unit previousPoint = point;
            for(ListIterator it = toInsert.listIterator(toInsert.size()); it.hasPrevious();)
            {
                Unit o = (Unit)it.previous();
                insertBeforeNoRedirect(o, previousPoint);
                previousPoint = o;
            }

            point.redirectJumpsToThisTo((Unit)toInsert.get(0));
        }
    }

    public void insertBefore(Chain toInsert, Unit point)
    {
        if(!toInsert.isEmpty())
        {
            Unit previousPoint = point;
            for(Unit o = (Unit)toInsert.getLast(); o != null; o = (Unit)toInsert.getPredOf(o))
            {
                insertBeforeNoRedirect(o, previousPoint);
                previousPoint = o;
            }

            point.redirectJumpsToThisTo((Unit)toInsert.getFirst());
        }
    }

    public void insertBefore(Unit toInsert, Unit point)
    {
        point.redirectJumpsToThisTo(toInsert);
        innerChain.insertBefore(toInsert, point);
    }

    public void insertBefore(Collection toInsert, Unit point)
    {
        if(toInsert instanceof Chain)
        {
            Chain temp = (Chain)toInsert;
            insertBefore(temp, point);
        } else
        if(toInsert instanceof List)
        {
            List temp = (List)toInsert;
            insertBefore(temp, point);
        } else
        {
            insertBefore(((List) (new ArrayList(toInsert))), point);
        }
    }

    public void insertBeforeNoRedirect(Unit toInsert, Unit point)
    {
        innerChain.insertBefore(toInsert, point);
    }

    public void insertBeforeNoRedirect(List toInsert, Unit point)
    {
        if(!toInsert.isEmpty())
        {
            Unit previousPoint = point;
            for(ListIterator it = toInsert.listIterator(toInsert.size()); it.hasPrevious();)
            {
                Unit o = (Unit)it.previous();
                insertBeforeNoRedirect(o, previousPoint);
                previousPoint = o;
            }

        }
    }

    public boolean follows(Unit a, Unit b)
    {
        return innerChain.follows(a, b);
    }

    public boolean remove(Object obj)
    {
        if(contains(obj))
        {
            Unit objCast = (Unit)obj;
            patchBeforeRemoval(innerChain, objCast);
            return innerChain.remove(objCast);
        } else
        {
            return false;
        }
    }

    protected static void patchBeforeRemoval(Chain chain, Unit removing)
    {
        Unit successor = (Unit)chain.getSuccOf(removing);
        if(successor == null)
            successor = (Unit)chain.getPredOf(removing);
        removing.redirectJumpsToThisTo(successor);
    }

    public boolean contains(Object u)
    {
        return innerChain.contains(u);
    }

    public void addFirst(Unit u)
    {
        innerChain.addFirst(u);
    }

    public void addLast(Unit u)
    {
        innerChain.addLast(u);
    }

    public void removeFirst()
    {
        remove(innerChain.getFirst());
    }

    public void removeLast()
    {
        remove(innerChain.getLast());
    }

    public Unit getFirst()
    {
        return (Unit)innerChain.getFirst();
    }

    public Unit getLast()
    {
        return (Unit)innerChain.getLast();
    }

    public Unit getSuccOf(Unit point)
    {
        return (Unit)innerChain.getSuccOf(point);
    }

    public Unit getPredOf(Unit point)
    {
        return (Unit)innerChain.getPredOf(point);
    }

    public int size()
    {
        return innerChain.size();
    }

    public long getModificationCount()
    {
        return innerChain.getModificationCount();
    }

    public Collection getElementsUnsorted()
    {
        return innerChain.getElementsUnsorted();
    }

    public Iterator snapshotIterator()
    {
        return innerChain.snapshotIterator();
    }

    public Iterator iterator()
    {
        return new PatchingIterator(innerChain);
    }

    public Iterator iterator(Unit u)
    {
        return new PatchingIterator(innerChain, u);
    }

    public Iterator iterator(Unit head, Unit tail)
    {
        return new PatchingIterator(innerChain, head, tail);
    }

    public volatile boolean add(Object obj)
    {
        return add((Unit)obj);
    }

    public volatile Iterator iterator(Object obj, Object obj1)
    {
        return iterator((Unit)obj, (Unit)obj1);
    }

    public volatile Iterator iterator(Object obj)
    {
        return iterator((Unit)obj);
    }

    public volatile Object getPredOf(Object obj)
    {
        return getPredOf((Unit)obj);
    }

    public volatile Object getSuccOf(Object obj)
    {
        return getSuccOf((Unit)obj);
    }

    public volatile Object getLast()
    {
        return getLast();
    }

    public volatile Object getFirst()
    {
        return getFirst();
    }

    public volatile boolean follows(Object obj, Object obj1)
    {
        return follows((Unit)obj, (Unit)obj1);
    }

    public volatile void addLast(Object obj)
    {
        addLast((Unit)obj);
    }

    public volatile void addFirst(Object obj)
    {
        addFirst((Unit)obj);
    }

    public volatile void swapWith(Object obj, Object obj1)
    {
        swapWith((Unit)obj, (Unit)obj1);
    }

    public volatile void insertAfter(Collection collection, Object obj)
    {
        insertAfter(collection, (Unit)obj);
    }

    public volatile void insertBefore(Collection collection, Object obj)
    {
        insertBefore(collection, (Unit)obj);
    }

    public volatile void insertAfter(List list, Object obj)
    {
        insertAfter(list, (Unit)obj);
    }

    public volatile void insertBefore(List list, Object obj)
    {
        insertBefore(list, (Unit)obj);
    }

    public volatile void insertAfter(Chain chain, Object obj)
    {
        insertAfter(chain, (Unit)obj);
    }

    public volatile void insertBefore(Chain chain, Object obj)
    {
        insertBefore(chain, (Unit)obj);
    }

    public volatile void insertAfter(Object obj, Object obj1)
    {
        insertAfter((Unit)obj, (Unit)obj1);
    }

    public volatile void insertBefore(Object obj, Object obj1)
    {
        insertBefore((Unit)obj, (Unit)obj1);
    }

    protected final Chain innerChain;
}
