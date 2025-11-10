// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SharedListSet.java

package soot.jimple.spark.sets;

import java.util.Map;
import soot.Type;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor, AllSharedListNodes, P2SetFactory

public class SharedListSet extends PointsToSetInternal
{
    public class ListNode
    {

        public void incRefCount()
        {
            refCount++;
        }

        public void decRefCount()
        {
            if(--refCount == 0L)
                AllSharedListNodes.v().allNodes.remove(new Pair(elem, next));
        }

        private Node elem;
        private ListNode next;
        public long refCount;
        final SharedListSet this$0;



        public ListNode(Node elem, ListNode next)
        {
            this.this$0 = SharedListSet.this;
            super();
            this.next = null;
            this.elem = elem;
            this.next = next;
            refCount = 0L;
        }
    }

    public class Pair
    {

        public int hashCode()
        {
            if(second == null)
                return first.hashCode();
            else
                return first.hashCode() + second.hashCode();
        }

        public boolean equals(Object other)
        {
            if(!(other instanceof Pair))
            {
                return false;
            } else
            {
                Pair o = (Pair)other;
                return (first == null && o.first == null || first == o.first) && (second == null && o.second == null || second == o.second);
            }
        }

        public Node first;
        public ListNode second;
        final SharedListSet this$0;

        public Pair(Node first, ListNode second)
        {
            this.this$0 = SharedListSet.this;
            super();
            this.first = first;
            this.second = second;
        }
    }


    public SharedListSet(Type type, PAG pag)
    {
        super(type);
        data = null;
        this.pag = pag;
    }

    public static final P2SetFactory getFactory()
    {
        return new P2SetFactory() {

            public final PointsToSetInternal newSet(Type type, PAG pag)
            {
                return new SharedListSet(type, pag);
            }

        }
;
    }

    public boolean contains(Node n)
    {
        for(ListNode i = data; i != null; i = i.next)
            if(i.elem == n)
                return true;

        return false;
    }

    public boolean isEmpty()
    {
        return data == null;
    }

    public boolean forall(P2SetVisitor v)
    {
        for(ListNode i = data; i != null; i = i.next)
            v.visit(i.elem);

        return v.getReturnValue();
    }

    private ListNode advanceExclude(ListNode exclude, ListNode other)
    {
        for(int otherNum = other.elem.getNumber(); exclude != null && exclude.elem.getNumber() < otherNum; exclude = exclude.next);
        return exclude;
    }

    private boolean excluded(ListNode exclude, ListNode other, BitVector mask)
    {
        return exclude != null && other.elem == exclude.elem || mask != null && !mask.get(other.elem.getNumber());
    }

    private ListNode union(ListNode first, ListNode other, ListNode exclude, BitVector mask, boolean detachChildren)
    {
        if(first == null)
        {
            if(other == null)
                return null;
            if(exclude == null && mask == null)
                return makeNode(other.elem, other.next);
            exclude = advanceExclude(exclude, other);
            if(excluded(exclude, other, mask))
                return union(first, other.next, exclude, mask, detachChildren);
            else
                return makeNode(other.elem, union(first, other.next, exclude, mask, detachChildren));
        }
        if(other == null)
            return first;
        if(first == other)
            return first;
        ListNode retVal;
        if(first.elem.getNumber() > other.elem.getNumber())
        {
            exclude = advanceExclude(exclude, other);
            if(excluded(exclude, other, mask))
                retVal = union(first, other.next, exclude, mask, detachChildren);
            else
                retVal = makeNode(other.elem, union(first, other.next, exclude, mask, detachChildren));
        } else
        {
            if(first.refCount > 1L)
                detachChildren = false;
            if(first.elem == other.elem)
                other = other.next;
            retVal = makeNode(first.elem, union(first.next, other, exclude, mask, detachChildren));
            if(detachChildren && first != retVal && first.next != null)
                first.next.decRefCount();
        }
        return retVal;
    }

    private boolean addOrAddAll(ListNode first, ListNode other, ListNode exclude, BitVector mask)
    {
        ListNode result = union(first, other, exclude, mask, true);
        if(result == data)
            return false;
        result.incRefCount();
        if(data != null)
            data.decRefCount();
        data = result;
        return true;
    }

    public boolean add(Node n)
    {
        ListNode other = makeNode(n, null);
        other.incRefCount();
        boolean added = addOrAddAll(data, other, null, null);
        other.decRefCount();
        return added;
    }

    public boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if(other == null)
            return false;
        if(!(other instanceof SharedListSet) || exclude != null && !(exclude instanceof SharedListSet))
        {
            return super.addAll(other, exclude);
        } else
        {
            SharedListSet realOther = (SharedListSet)other;
            SharedListSet realExclude = (SharedListSet)exclude;
            BitVector mask = getBitMask(realOther, pag);
            ListNode excludeData = realExclude != null ? realExclude.data : null;
            return addOrAddAll(data, realOther.data, excludeData, mask);
        }
    }

    private ListNode makeNode(Node elem, ListNode next)
    {
        Pair p = new Pair(elem, next);
        ListNode retVal = (ListNode)AllSharedListNodes.v().allNodes.get(p);
        if(retVal == null)
        {
            retVal = new ListNode(elem, next);
            if(next != null)
                next.incRefCount();
            AllSharedListNodes.v().allNodes.put(p, retVal);
        }
        return retVal;
    }

    private PAG pag;
    private ListNode data;
}
