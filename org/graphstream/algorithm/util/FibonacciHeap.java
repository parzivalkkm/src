// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FibonacciHeap.java

package org.graphstream.algorithm.util;

import java.util.ArrayList;
import java.util.Iterator;

public class FibonacciHeap
{
    public class Node
    {

        protected void clear()
        {
            parent = null;
            if(child != null)
            {
                child.clear();
                child = null;
            }
            left.right = null;
            left = null;
            if(right != null)
                right.clear();
        }

        protected void concatLists(Node y)
        {
            Node r = right;
            Node l = y.left;
            right = y;
            y.left = this;
            l.right = r;
            r.left = l;
        }

        protected void addChild(Node y)
        {
            y.parent = this;
            y.left = y.right = y;
            y.lostChild = false;
            degree++;
            if(child == null)
                child = y;
            else
                child.concatLists(y);
        }

        public Comparable getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        protected Comparable key;
        protected Object value;
        protected Node parent;
        protected Node child;
        protected Node left;
        protected Node right;
        protected int degree;
        protected boolean lostChild;
        final FibonacciHeap this$0;

        protected Node(Comparable key, Object value)
        {
            this$0 = FibonacciHeap.this;
            super();
            this.key = key;
            this.value = value;
            parent = child = null;
            left = right = this;
            degree = 0;
            lostChild = false;
        }
    }


    public FibonacciHeap()
    {
        min = null;
        size = 0;
        degList = new ArrayList();
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public int size()
    {
        return size;
    }

    public void clear()
    {
        if(!isEmpty())
        {
            min.clear();
            min = null;
            size = 0;
        }
    }

    public Node add(Comparable key, Object value)
    {
        Node node = new Node(key, value);
        if(isEmpty())
        {
            min = node;
        } else
        {
            min.concatLists(node);
            if(node.key.compareTo(min.key) < 0)
                min = node;
        }
        size++;
        return node;
    }

    public void addAll(FibonacciHeap heap)
    {
        if(isEmpty())
            min = heap.min;
        else
        if(!heap.isEmpty())
        {
            min.concatLists(heap.min);
            if(heap.min.key.compareTo(min.key) < 0)
                min = heap.min;
        }
        size += heap.size;
        heap.min = null;
        heap.size = 0;
    }

    public Comparable getMinKey()
    {
        return min.key;
    }

    public Object getMinValue()
    {
        return min.value;
    }

    public Object extractMin()
    {
        Node z = min;
        Node x = z.child;
        if(x != null)
        {
            do
            {
                x.parent = null;
                x = x.right;
            } while(x != z.child);
            z.concatLists(x);
            z.child = null;
        }
        if(z == z.right)
        {
            min = null;
        } else
        {
            z.left.right = z.right;
            z.right.left = z.left;
            min = z.right;
            consolidate();
        }
        z.left = z.right = null;
        size--;
        return z.value;
    }

    protected void consolidate()
    {
        Node w = min;
        degList.clear();
        do
        {
            Node x = w;
            w = w.right;
            int d;
            for(d = x.degree; d >= degList.size(); degList.add(null));
            for(Node y = (Node)degList.get(d); y != null; y = (Node)degList.get(d))
            {
                if(x.key.compareTo(y.key) > 0)
                {
                    Node t = x;
                    x = y;
                    y = t;
                }
                x.addChild(y);
                degList.set(d, null);
                if(++d >= degList.size())
                    degList.add(null);
            }

            degList.set(d, x);
        } while(w != min);
        min = null;
        Iterator i$ = degList.iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Node s = (Node)i$.next();
            if(s != null)
            {
                s.left = s.right = s;
                if(min == null)
                {
                    min = s;
                } else
                {
                    min.concatLists(s);
                    if(s.key.compareTo(min.key) < 0)
                        min = s;
                }
            }
        } while(true);
    }

    public void decreaseKey(Node x, Comparable key)
    {
        if(key.compareTo(x.key) > 0)
            throw new IllegalArgumentException("The new key must be less than the old");
        x.key = key;
        Node y = x.parent;
        if(y != null && x.key.compareTo(y.key) < 0)
        {
            detach(x);
            multiDetach(y);
        }
        if(key.compareTo(min.key) < 0)
            min = x;
    }

    protected void detach(Node x)
    {
        Node y = x.parent;
        y.degree--;
        if(x == x.right)
        {
            y.child = null;
        } else
        {
            x.left.right = x.right;
            x.right.left = x.left;
            if(y.child == x)
                y.child = x.right;
            x.left = x.right = x;
        }
        min.concatLists(x);
        x.parent = null;
        x.lostChild = false;
    }

    protected void multiDetach(Node x)
    {
        if(x.parent == null)
            return;
        if(x.lostChild)
        {
            Node z = x.parent;
            detach(x);
            multiDetach(z);
        } else
        {
            x.lostChild = true;
        }
    }

    protected Node min;
    protected int size;
    protected ArrayList degList;
}
