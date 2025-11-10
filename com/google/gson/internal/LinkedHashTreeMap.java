// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashTreeMap.java

package com.google.gson.internal;

import java.io.*;
import java.util.*;

public final class LinkedHashTreeMap extends AbstractMap
    implements Serializable
{
    final class KeySet extends AbstractSet
    {

        public int size()
        {
            return LinkedHashTreeMap.this.size;
        }

        public Iterator iterator()
        {
            return new LinkedTreeMapIterator() {

                public Object next()
                {
                    return nextNode().key;
                }

                final KeySet this$1;

                
                {
                    this.this$1 = KeySet.this;
                    super();
                }
            }
;
        }

        public boolean contains(Object o)
        {
            return containsKey(o);
        }

        public boolean remove(Object key)
        {
            return removeInternalByKey(key) != null;
        }

        public void clear()
        {
            LinkedHashTreeMap.this.clear();
        }

        final LinkedHashTreeMap this$0;

        KeySet()
        {
            this.this$0 = LinkedHashTreeMap.this;
            super();
        }
    }

    final class EntrySet extends AbstractSet
    {

        public int size()
        {
            return LinkedHashTreeMap.this.size;
        }

        public Iterator iterator()
        {
            return new LinkedTreeMapIterator() {

                public java.util.Map.Entry next()
                {
                    return nextNode();
                }

                public volatile Object next()
                {
                    return next();
                }

                final EntrySet this$1;

                
                {
                    this.this$1 = EntrySet.this;
                    super();
                }
            }
;
        }

        public boolean contains(Object o)
        {
            return (o instanceof java.util.Map.Entry) && findByEntry((java.util.Map.Entry)o) != null;
        }

        public boolean remove(Object o)
        {
            if(!(o instanceof java.util.Map.Entry))
                return false;
            Node node = findByEntry((java.util.Map.Entry)o);
            if(node == null)
            {
                return false;
            } else
            {
                removeInternal(node, true);
                return true;
            }
        }

        public void clear()
        {
            LinkedHashTreeMap.this.clear();
        }

        final LinkedHashTreeMap this$0;

        EntrySet()
        {
            this.this$0 = LinkedHashTreeMap.this;
            super();
        }
    }

    private abstract class LinkedTreeMapIterator
        implements Iterator
    {

        public final boolean hasNext()
        {
            return next != header;
        }

        final Node nextNode()
        {
            Node e = next;
            if(e == header)
                throw new NoSuchElementException();
            if(modCount != expectedModCount)
            {
                throw new ConcurrentModificationException();
            } else
            {
                next = e.next;
                return lastReturned = e;
            }
        }

        public final void remove()
        {
            if(lastReturned == null)
            {
                throw new IllegalStateException();
            } else
            {
                removeInternal(lastReturned, true);
                lastReturned = null;
                expectedModCount = modCount;
                return;
            }
        }

        Node next;
        Node lastReturned;
        int expectedModCount;
        final LinkedHashTreeMap this$0;

        LinkedTreeMapIterator()
        {
            this$0 = LinkedHashTreeMap.this;
            super();
            next = header.next;
            lastReturned = null;
            expectedModCount = modCount;
        }
    }

    static final class AvlBuilder
    {

        void reset(int targetSize)
        {
            int treeCapacity = Integer.highestOneBit(targetSize) * 2 - 1;
            leavesToSkip = treeCapacity - targetSize;
            size = 0;
            leavesSkipped = 0;
            stack = null;
        }

        void add(Node node)
        {
            node.left = node.parent = node.right = null;
            node.height = 1;
            if(leavesToSkip > 0 && (size & 1) == 0)
            {
                size++;
                leavesToSkip--;
                leavesSkipped++;
            }
            node.parent = stack;
            stack = node;
            size++;
            if(leavesToSkip > 0 && (size & 1) == 0)
            {
                size++;
                leavesToSkip--;
                leavesSkipped++;
            }
            for(int scale = 4; (size & scale - 1) == scale - 1; scale *= 2)
            {
                if(leavesSkipped == 0)
                {
                    Node right = stack;
                    Node center = right.parent;
                    Node left = center.parent;
                    center.parent = left.parent;
                    stack = center;
                    center.left = left;
                    center.right = right;
                    center.height = right.height + 1;
                    left.parent = center;
                    right.parent = center;
                    continue;
                }
                if(leavesSkipped == 1)
                {
                    Node right = stack;
                    Node center = right.parent;
                    stack = center;
                    center.right = right;
                    center.height = right.height + 1;
                    right.parent = center;
                    leavesSkipped = 0;
                    continue;
                }
                if(leavesSkipped == 2)
                    leavesSkipped = 0;
            }

        }

        Node root()
        {
            Node stackTop = stack;
            if(stackTop.parent != null)
                throw new IllegalStateException();
            else
                return stackTop;
        }

        private Node stack;
        private int leavesToSkip;
        private int leavesSkipped;
        private int size;

        AvlBuilder()
        {
        }
    }

    static class AvlIterator
    {

        void reset(Node root)
        {
            Node stackTop = null;
            for(Node n = root; n != null; n = n.left)
            {
                n.parent = stackTop;
                stackTop = n;
            }

            this.stackTop = stackTop;
        }

        public Node next()
        {
            Node stackTop = this.stackTop;
            if(stackTop == null)
                return null;
            Node result = stackTop;
            stackTop = result.parent;
            result.parent = null;
            for(Node n = result.right; n != null; n = n.left)
            {
                n.parent = stackTop;
                stackTop = n;
            }

            this.stackTop = stackTop;
            return result;
        }

        private Node stackTop;

        AvlIterator()
        {
        }
    }

    static final class Node
        implements java.util.Map.Entry
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public Object setValue(Object value)
        {
            Object oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        public boolean equals(Object o)
        {
            if(o instanceof java.util.Map.Entry)
            {
                java.util.Map.Entry other = (java.util.Map.Entry)o;
                return (key != null ? key.equals(other.getKey()) : other.getKey() == null) && (value != null ? value.equals(other.getValue()) : other.getValue() == null);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return (key != null ? key.hashCode() : 0) ^ (value != null ? value.hashCode() : 0);
        }

        public String toString()
        {
            return (new StringBuilder()).append(key).append("=").append(value).toString();
        }

        public Node first()
        {
            Node node = this;
            for(Node child = node.left; child != null; child = node.left)
                node = child;

            return node;
        }

        public Node last()
        {
            Node node = this;
            for(Node child = node.right; child != null; child = node.right)
                node = child;

            return node;
        }

        Node parent;
        Node left;
        Node right;
        Node next;
        Node prev;
        final Object key;
        final int hash;
        Object value;
        int height;

        Node()
        {
            key = null;
            hash = -1;
            next = prev = this;
        }

        Node(Node parent, Object key, int hash, Node next, Node prev)
        {
            this.parent = parent;
            this.key = key;
            this.hash = hash;
            height = 1;
            this.next = next;
            this.prev = prev;
            prev.next = this;
            next.prev = this;
        }
    }


    public LinkedHashTreeMap()
    {
        this(NATURAL_ORDER);
    }

    public LinkedHashTreeMap(Comparator comparator)
    {
        size = 0;
        modCount = 0;
        this.comparator = comparator == null ? NATURAL_ORDER : comparator;
        header = new Node();
        table = new Node[16];
        threshold = table.length / 2 + table.length / 4;
    }

    public int size()
    {
        return size;
    }

    public Object get(Object key)
    {
        Node node = findByObject(key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(Object key)
    {
        return findByObject(key) != null;
    }

    public Object put(Object key, Object value)
    {
        if(key == null)
        {
            throw new NullPointerException("key == null");
        } else
        {
            Node created = find(key, true);
            Object result = created.value;
            created.value = value;
            return result;
        }
    }

    public void clear()
    {
        Arrays.fill(table, null);
        size = 0;
        modCount++;
        Node header = this.header;
        Node next;
        for(Node e = header.next; e != header; e = next)
        {
            next = e.next;
            e.next = e.prev = null;
        }

        header.next = header.prev = header;
    }

    public Object remove(Object key)
    {
        Node node = removeInternalByKey(key);
        return node == null ? null : node.value;
    }

    Node find(Object key, boolean create)
    {
        Comparator comparator = this.comparator;
        Node table[] = this.table;
        int hash = secondaryHash(key.hashCode());
        int index = hash & table.length - 1;
        Node nearest = table[index];
        int comparison = 0;
        if(nearest != null)
        {
            Comparable comparableKey = comparator != NATURAL_ORDER ? null : (Comparable)key;
            do
            {
                comparison = comparableKey == null ? comparator.compare(key, nearest.key) : comparableKey.compareTo(nearest.key);
                if(comparison == 0)
                    return nearest;
                Node child = comparison >= 0 ? nearest.right : nearest.left;
                if(child == null)
                    break;
                nearest = child;
            } while(true);
        }
        if(!create)
            return null;
        Node header = this.header;
        Node created;
        if(nearest == null)
        {
            if(comparator == NATURAL_ORDER && !(key instanceof Comparable))
                throw new ClassCastException((new StringBuilder()).append(key.getClass().getName()).append(" is not Comparable").toString());
            created = new Node(nearest, key, hash, header, header.prev);
            table[index] = created;
        } else
        {
            created = new Node(nearest, key, hash, header, header.prev);
            if(comparison < 0)
                nearest.left = created;
            else
                nearest.right = created;
            rebalance(nearest, true);
        }
        if(size++ > threshold)
            doubleCapacity();
        modCount++;
        return created;
    }

    Node findByObject(Object key)
    {
        try
        {
            return key == null ? null : find(key, false);
        }
        catch(ClassCastException e)
        {
            return null;
        }
    }

    Node findByEntry(java.util.Map.Entry entry)
    {
        Node mine = findByObject(entry.getKey());
        boolean valuesEqual = mine != null && equal(mine.value, entry.getValue());
        return valuesEqual ? mine : null;
    }

    private boolean equal(Object a, Object b)
    {
        return a == b || a != null && a.equals(b);
    }

    private static int secondaryHash(int h)
    {
        h ^= h >>> 20 ^ h >>> 12;
        return h ^ h >>> 7 ^ h >>> 4;
    }

    void removeInternal(Node node, boolean unlink)
    {
        if(unlink)
        {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.next = node.prev = null;
        }
        Node left = node.left;
        Node right = node.right;
        Node originalParent = node.parent;
        if(left != null && right != null)
        {
            Node adjacent = left.height <= right.height ? right.first() : left.last();
            removeInternal(adjacent, false);
            int leftHeight = 0;
            left = node.left;
            if(left != null)
            {
                leftHeight = left.height;
                adjacent.left = left;
                left.parent = adjacent;
                node.left = null;
            }
            int rightHeight = 0;
            right = node.right;
            if(right != null)
            {
                rightHeight = right.height;
                adjacent.right = right;
                right.parent = adjacent;
                node.right = null;
            }
            adjacent.height = Math.max(leftHeight, rightHeight) + 1;
            replaceInParent(node, adjacent);
            return;
        }
        if(left != null)
        {
            replaceInParent(node, left);
            node.left = null;
        } else
        if(right != null)
        {
            replaceInParent(node, right);
            node.right = null;
        } else
        {
            replaceInParent(node, null);
        }
        rebalance(originalParent, false);
        size--;
        modCount++;
    }

    Node removeInternalByKey(Object key)
    {
        Node node = findByObject(key);
        if(node != null)
            removeInternal(node, true);
        return node;
    }

    private void replaceInParent(Node node, Node replacement)
    {
        Node parent = node.parent;
        node.parent = null;
        if(replacement != null)
            replacement.parent = parent;
        if(parent != null)
        {
            if(parent.left == node)
            {
                parent.left = replacement;
            } else
            {
                if(!$assertionsDisabled && parent.right != node)
                    throw new AssertionError();
                parent.right = replacement;
            }
        } else
        {
            int index = node.hash & table.length - 1;
            table[index] = replacement;
        }
    }

    private void rebalance(Node unbalanced, boolean insert)
    {
        for(Node node = unbalanced; node != null; node = node.parent)
        {
            Node left = node.left;
            Node right = node.right;
            int leftHeight = left == null ? 0 : left.height;
            int rightHeight = right == null ? 0 : right.height;
            int delta = leftHeight - rightHeight;
            if(delta == -2)
            {
                Node rightLeft = right.left;
                Node rightRight = right.right;
                int rightRightHeight = rightRight == null ? 0 : rightRight.height;
                int rightLeftHeight = rightLeft == null ? 0 : rightLeft.height;
                int rightDelta = rightLeftHeight - rightRightHeight;
                if(rightDelta == -1 || rightDelta == 0 && !insert)
                {
                    rotateLeft(node);
                } else
                {
                    if(!$assertionsDisabled && rightDelta != 1)
                        throw new AssertionError();
                    rotateRight(right);
                    rotateLeft(node);
                }
                if(insert)
                    break;
                continue;
            }
            if(delta == 2)
            {
                Node leftLeft = left.left;
                Node leftRight = left.right;
                int leftRightHeight = leftRight == null ? 0 : leftRight.height;
                int leftLeftHeight = leftLeft == null ? 0 : leftLeft.height;
                int leftDelta = leftLeftHeight - leftRightHeight;
                if(leftDelta == 1 || leftDelta == 0 && !insert)
                {
                    rotateRight(node);
                } else
                {
                    if(!$assertionsDisabled && leftDelta != -1)
                        throw new AssertionError();
                    rotateLeft(left);
                    rotateRight(node);
                }
                if(insert)
                    break;
                continue;
            }
            if(delta == 0)
            {
                node.height = leftHeight + 1;
                if(insert)
                    break;
                continue;
            }
            if(!$assertionsDisabled && delta != -1 && delta != 1)
                throw new AssertionError();
            node.height = Math.max(leftHeight, rightHeight) + 1;
            if(!insert)
                break;
        }

    }

    private void rotateLeft(Node root)
    {
        Node left = root.left;
        Node pivot = root.right;
        Node pivotLeft = pivot.left;
        Node pivotRight = pivot.right;
        root.right = pivotLeft;
        if(pivotLeft != null)
            pivotLeft.parent = root;
        replaceInParent(root, pivot);
        pivot.left = root;
        root.parent = pivot;
        root.height = Math.max(left == null ? 0 : left.height, pivotLeft == null ? 0 : pivotLeft.height) + 1;
        pivot.height = Math.max(root.height, pivotRight == null ? 0 : pivotRight.height) + 1;
    }

    private void rotateRight(Node root)
    {
        Node pivot = root.left;
        Node right = root.right;
        Node pivotLeft = pivot.left;
        Node pivotRight = pivot.right;
        root.left = pivotRight;
        if(pivotRight != null)
            pivotRight.parent = root;
        replaceInParent(root, pivot);
        pivot.right = root;
        root.parent = pivot;
        root.height = Math.max(right == null ? 0 : right.height, pivotRight == null ? 0 : pivotRight.height) + 1;
        pivot.height = Math.max(root.height, pivotLeft == null ? 0 : pivotLeft.height) + 1;
    }

    public Set entrySet()
    {
        EntrySet result = entrySet;
        return result == null ? (entrySet = new EntrySet()) : result;
    }

    public Set keySet()
    {
        KeySet result = keySet;
        return result == null ? (keySet = new KeySet()) : result;
    }

    private void doubleCapacity()
    {
        table = doubleCapacity(table);
        threshold = table.length / 2 + table.length / 4;
    }

    static Node[] doubleCapacity(Node oldTable[])
    {
        int oldCapacity = oldTable.length;
        Node newTable[] = new Node[oldCapacity * 2];
        AvlIterator iterator = new AvlIterator();
        AvlBuilder leftBuilder = new AvlBuilder();
        AvlBuilder rightBuilder = new AvlBuilder();
        for(int i = 0; i < oldCapacity; i++)
        {
            Node root = oldTable[i];
            if(root == null)
                continue;
            iterator.reset(root);
            int leftSize = 0;
            int rightSize = 0;
            Node node;
            while((node = iterator.next()) != null) 
                if((node.hash & oldCapacity) == 0)
                    leftSize++;
                else
                    rightSize++;
            leftBuilder.reset(leftSize);
            rightBuilder.reset(rightSize);
            iterator.reset(root);
            while((node = iterator.next()) != null) 
                if((node.hash & oldCapacity) == 0)
                    leftBuilder.add(node);
                else
                    rightBuilder.add(node);
            newTable[i] = leftSize <= 0 ? null : leftBuilder.root();
            newTable[i + oldCapacity] = rightSize <= 0 ? null : rightBuilder.root();
        }

        return newTable;
    }

    private Object writeReplace()
        throws ObjectStreamException
    {
        return new LinkedHashMap(this);
    }

    private void readObject(ObjectInputStream in)
        throws IOException
    {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private static final Comparator NATURAL_ORDER = new Comparator() {

        public int compare(Comparable a, Comparable b)
        {
            return a.compareTo(b);
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((Comparable)obj, (Comparable)obj1);
        }

    }
;
    Comparator comparator;
    Node table[];
    final Node header;
    int size;
    int modCount;
    int threshold;
    private EntrySet entrySet;
    private KeySet keySet;
    static final boolean $assertionsDisabled = !com/google/gson/internal/LinkedHashTreeMap.desiredAssertionStatus();

}
