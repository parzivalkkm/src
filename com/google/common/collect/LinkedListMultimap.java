// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedListMultimap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.*;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractMultimap, ListMultimap, Platform, Multimap, 
//            Iterators, Lists, Multimaps, CompactLinkedHashMap, 
//            Multiset, CollectPreconditions, AbstractMapEntry, Sets, 
//            TransformedListIterator

public class LinkedListMultimap extends AbstractMultimap
    implements ListMultimap, Serializable
{
    private class ValueForKeyIterator
        implements ListIterator
    {

        public boolean hasNext()
        {
            return next != null;
        }

        public Object next()
        {
            LinkedListMultimap.checkElement(next);
            previous = current = next;
            next = next.nextSibling;
            nextIndex++;
            return current.value;
        }

        public boolean hasPrevious()
        {
            return previous != null;
        }

        public Object previous()
        {
            LinkedListMultimap.checkElement(previous);
            next = current = previous;
            previous = previous.previousSibling;
            nextIndex--;
            return current.value;
        }

        public int nextIndex()
        {
            return nextIndex;
        }

        public int previousIndex()
        {
            return nextIndex - 1;
        }

        public void remove()
        {
            CollectPreconditions.checkRemove(current != null);
            if(current != next)
            {
                previous = current.previousSibling;
                nextIndex--;
            } else
            {
                next = current.nextSibling;
            }
            removeNode(current);
            current = null;
        }

        public void set(Object value)
        {
            Preconditions.checkState(current != null);
            current.value = value;
        }

        public void add(Object value)
        {
            previous = addNode(key, value, next);
            nextIndex++;
            current = null;
        }

        final Object key;
        int nextIndex;
        Node next;
        Node current;
        Node previous;
        final LinkedListMultimap this$0;

        ValueForKeyIterator(Object key)
        {
            this$0 = LinkedListMultimap.this;
            super();
            this.key = key;
            KeyList keyList = (KeyList)keyToKeyList.get(key);
            next = keyList != null ? keyList.head : null;
        }

        public ValueForKeyIterator(Object key, int index)
        {
            this$0 = LinkedListMultimap.this;
            super();
            KeyList keyList = (KeyList)keyToKeyList.get(key);
            int size = keyList != null ? keyList.count : 0;
            Preconditions.checkPositionIndex(index, size);
            if(index >= size / 2)
            {
                previous = keyList != null ? keyList.tail : null;
                nextIndex = size;
                while(index++ < size) 
                    previous();
            } else
            {
                next = keyList != null ? keyList.head : null;
                while(index-- > 0) 
                    next();
            }
            this.key = key;
            current = null;
        }
    }

    private class DistinctKeyIterator
        implements Iterator
    {

        private void checkForConcurrentModification()
        {
            if(modCount != expectedModCount)
                throw new ConcurrentModificationException();
            else
                return;
        }

        public boolean hasNext()
        {
            checkForConcurrentModification();
            return next != null;
        }

        public Object next()
        {
            checkForConcurrentModification();
            LinkedListMultimap.checkElement(next);
            current = next;
            seenKeys.add(current.key);
            do
                next = next.next;
            while(next != null && !seenKeys.add(next.key));
            return current.key;
        }

        public void remove()
        {
            checkForConcurrentModification();
            CollectPreconditions.checkRemove(current != null);
            removeAllNodes(current.key);
            current = null;
            expectedModCount = modCount;
        }

        final Set seenKeys;
        Node next;
        Node current;
        int expectedModCount;
        final LinkedListMultimap this$0;

        private DistinctKeyIterator()
        {
            this$0 = LinkedListMultimap.this;
            super();
            seenKeys = Sets.newHashSetWithExpectedSize(keySet().size());
            next = head;
            expectedModCount = modCount;
        }

    }

    private class NodeIterator
        implements ListIterator
    {

        private void checkForConcurrentModification()
        {
            if(modCount != expectedModCount)
                throw new ConcurrentModificationException();
            else
                return;
        }

        public boolean hasNext()
        {
            checkForConcurrentModification();
            return next != null;
        }

        public Node next()
        {
            checkForConcurrentModification();
            LinkedListMultimap.checkElement(next);
            previous = current = next;
            next = next.next;
            nextIndex++;
            return current;
        }

        public void remove()
        {
            checkForConcurrentModification();
            CollectPreconditions.checkRemove(current != null);
            if(current != next)
            {
                previous = current.previous;
                nextIndex--;
            } else
            {
                next = current.next;
            }
            removeNode(current);
            current = null;
            expectedModCount = modCount;
        }

        public boolean hasPrevious()
        {
            checkForConcurrentModification();
            return previous != null;
        }

        public Node previous()
        {
            checkForConcurrentModification();
            LinkedListMultimap.checkElement(previous);
            next = current = previous;
            previous = previous.previous;
            nextIndex--;
            return current;
        }

        public int nextIndex()
        {
            return nextIndex;
        }

        public int previousIndex()
        {
            return nextIndex - 1;
        }

        public void set(java.util.Map.Entry e)
        {
            throw new UnsupportedOperationException();
        }

        public void add(java.util.Map.Entry e)
        {
            throw new UnsupportedOperationException();
        }

        void setValue(Object value)
        {
            Preconditions.checkState(current != null);
            current.value = value;
        }

        public volatile void add(Object obj)
        {
            add((java.util.Map.Entry)obj);
        }

        public volatile void set(Object obj)
        {
            set((java.util.Map.Entry)obj);
        }

        public volatile Object previous()
        {
            return previous();
        }

        public volatile Object next()
        {
            return next();
        }

        int nextIndex;
        Node next;
        Node current;
        Node previous;
        int expectedModCount;
        final LinkedListMultimap this$0;

        NodeIterator(int index)
        {
            this$0 = LinkedListMultimap.this;
            super();
            expectedModCount = modCount;
            int size = LinkedListMultimap.this.size();
            Preconditions.checkPositionIndex(index, size);
            if(index >= size / 2)
            {
                previous = tail;
                nextIndex = size;
                while(index++ < size) 
                    previous();
            } else
            {
                next = head;
                while(index-- > 0) 
                    next();
            }
            current = null;
        }
    }

    private static class KeyList
    {

        Node head;
        Node tail;
        int count;

        KeyList(Node firstNode)
        {
            head = firstNode;
            tail = firstNode;
            firstNode.previousSibling = null;
            firstNode.nextSibling = null;
            count = 1;
        }
    }

    private static final class Node extends AbstractMapEntry
    {

        public Object getKey()
        {
            return key;
        }

        public Object getValue()
        {
            return value;
        }

        public Object setValue(Object newValue)
        {
            Object result = value;
            value = newValue;
            return result;
        }

        final Object key;
        Object value;
        Node next;
        Node previous;
        Node nextSibling;
        Node previousSibling;

        Node(Object key, Object value)
        {
            this.key = key;
            this.value = value;
        }
    }


    public static LinkedListMultimap create()
    {
        return new LinkedListMultimap();
    }

    public static LinkedListMultimap create(int expectedKeys)
    {
        return new LinkedListMultimap(expectedKeys);
    }

    public static LinkedListMultimap create(Multimap multimap)
    {
        return new LinkedListMultimap(multimap);
    }

    LinkedListMultimap()
    {
        this(12);
    }

    private LinkedListMultimap(int expectedKeys)
    {
        keyToKeyList = Platform.newHashMapWithExpectedSize(expectedKeys);
    }

    private LinkedListMultimap(Multimap multimap)
    {
        this(multimap.keySet().size());
        putAll(multimap);
    }

    private Node addNode(Object key, Object value, Node nextSibling)
    {
        Node node = new Node(key, value);
        if(head == null)
        {
            head = tail = node;
            keyToKeyList.put(key, new KeyList(node));
            modCount++;
        } else
        if(nextSibling == null)
        {
            tail.next = node;
            node.previous = tail;
            tail = node;
            KeyList keyList = (KeyList)keyToKeyList.get(key);
            if(keyList == null)
            {
                keyToKeyList.put(key, keyList = new KeyList(node));
                modCount++;
            } else
            {
                keyList.count++;
                Node keyTail = keyList.tail;
                keyTail.nextSibling = node;
                node.previousSibling = keyTail;
                keyList.tail = node;
            }
        } else
        {
            KeyList keyList = (KeyList)keyToKeyList.get(key);
            keyList.count++;
            node.previous = nextSibling.previous;
            node.previousSibling = nextSibling.previousSibling;
            node.next = nextSibling;
            node.nextSibling = nextSibling;
            if(nextSibling.previousSibling == null)
                ((KeyList)keyToKeyList.get(key)).head = node;
            else
                nextSibling.previousSibling.nextSibling = node;
            if(nextSibling.previous == null)
                head = node;
            else
                nextSibling.previous.next = node;
            nextSibling.previous = node;
            nextSibling.previousSibling = node;
        }
        size++;
        return node;
    }

    private void removeNode(Node node)
    {
        if(node.previous != null)
            node.previous.next = node.next;
        else
            head = node.next;
        if(node.next != null)
            node.next.previous = node.previous;
        else
            tail = node.previous;
        if(node.previousSibling == null && node.nextSibling == null)
        {
            KeyList keyList = (KeyList)keyToKeyList.remove(node.key);
            keyList.count = 0;
            modCount++;
        } else
        {
            KeyList keyList = (KeyList)keyToKeyList.get(node.key);
            keyList.count--;
            if(node.previousSibling == null)
                keyList.head = node.nextSibling;
            else
                node.previousSibling.nextSibling = node.nextSibling;
            if(node.nextSibling == null)
                keyList.tail = node.previousSibling;
            else
                node.nextSibling.previousSibling = node.previousSibling;
        }
        size--;
    }

    private void removeAllNodes(Object key)
    {
        Iterators.clear(new ValueForKeyIterator(key));
    }

    private static void checkElement(Object node)
    {
        if(node == null)
            throw new NoSuchElementException();
        else
            return;
    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public boolean containsKey(Object key)
    {
        return keyToKeyList.containsKey(key);
    }

    public boolean containsValue(Object value)
    {
        return values().contains(value);
    }

    public boolean put(Object key, Object value)
    {
        addNode(key, value, null);
        return true;
    }

    public List replaceValues(Object key, Iterable values)
    {
        List oldValues = getCopy(key);
        ListIterator keyValues = new ValueForKeyIterator(key);
        Iterator newValues;
        for(newValues = values.iterator(); keyValues.hasNext() && newValues.hasNext(); keyValues.set(newValues.next()))
            keyValues.next();

        for(; keyValues.hasNext(); keyValues.remove())
            keyValues.next();

        for(; newValues.hasNext(); keyValues.add(newValues.next()));
        return oldValues;
    }

    private List getCopy(Object key)
    {
        return Collections.unmodifiableList(Lists.newArrayList(new ValueForKeyIterator(key)));
    }

    public List removeAll(Object key)
    {
        List oldValues = getCopy(key);
        removeAllNodes(key);
        return oldValues;
    }

    public void clear()
    {
        head = null;
        tail = null;
        keyToKeyList.clear();
        size = 0;
        modCount++;
    }

    public List get(final Object key)
    {
        return new AbstractSequentialList() {

            public int size()
            {
                KeyList keyList = (KeyList)keyToKeyList.get(key);
                return keyList != null ? keyList.count : 0;
            }

            public ListIterator listIterator(int index)
            {
                return new ValueForKeyIterator(key, index);
            }

            final Object val$key;
            final LinkedListMultimap this$0;

            
            {
                this.this$0 = LinkedListMultimap.this;
                key = obj;
                super();
            }
        }
;
    }

    Set createKeySet()
    {
        class _cls1KeySetImpl extends Sets.ImprovedAbstractSet
        {

            public int size()
            {
                return keyToKeyList.size();
            }

            public Iterator iterator()
            {
                return new DistinctKeyIterator();
            }

            public boolean contains(Object key)
            {
                return containsKey(key);
            }

            public boolean remove(Object o)
            {
                return !removeAll(o).isEmpty();
            }

            final LinkedListMultimap this$0;

            _cls1KeySetImpl()
            {
                this.this$0 = LinkedListMultimap.this;
                super();
            }
        }

        return new _cls1KeySetImpl();
    }

    Multiset createKeys()
    {
        return new Multimaps.Keys(this);
    }

    public List values()
    {
        return (List)super.values();
    }

    List createValues()
    {
        class _cls1ValuesImpl extends AbstractSequentialList
        {

            public int size()
            {
                return LinkedListMultimap.this.size;
            }

            public ListIterator listIterator(int index)
            {
                final NodeIterator nodeItr = new NodeIterator(index);
                return new TransformedListIterator(nodeItr) {

                    Object transform(java.util.Map.Entry entry)
                    {
                        return entry.getValue();
                    }

                    public void set(Object value)
                    {
                        nodeItr.setValue(value);
                    }

                    volatile Object transform(Object obj)
                    {
                        return transform((java.util.Map.Entry)obj);
                    }

                    final NodeIterator val$nodeItr;
                    final _cls1ValuesImpl this$1;

                    
                    {
                        this.this$1 = _cls1ValuesImpl.this;
                        nodeItr = nodeiterator;
                        super(backingIterator);
                    }
                }
;
            }

            final LinkedListMultimap this$0;

            _cls1ValuesImpl()
            {
                this.this$0 = LinkedListMultimap.this;
                super();
            }
        }

        return new _cls1ValuesImpl();
    }

    public List entries()
    {
        return (List)super.entries();
    }

    List createEntries()
    {
        class _cls1EntriesImpl extends AbstractSequentialList
        {

            public int size()
            {
                return LinkedListMultimap.this.size;
            }

            public ListIterator listIterator(int index)
            {
                return new NodeIterator(index);
            }

            final LinkedListMultimap this$0;

            _cls1EntriesImpl()
            {
                this.this$0 = LinkedListMultimap.this;
                super();
            }
        }

        return new _cls1EntriesImpl();
    }

    Iterator entryIterator()
    {
        throw new AssertionError("should never be called");
    }

    Map createAsMap()
    {
        return new Multimaps.AsMap(this);
    }

    private void writeObject(ObjectOutputStream stream)
        throws IOException
    {
        stream.defaultWriteObject();
        stream.writeInt(size());
        java.util.Map.Entry entry;
        for(Iterator iterator = entries().iterator(); iterator.hasNext(); stream.writeObject(entry.getValue()))
        {
            entry = (java.util.Map.Entry)iterator.next();
            stream.writeObject(entry.getKey());
        }

    }

    private void readObject(ObjectInputStream stream)
        throws IOException, ClassNotFoundException
    {
        stream.defaultReadObject();
        keyToKeyList = CompactLinkedHashMap.create();
        int size = stream.readInt();
        for(int i = 0; i < size; i++)
        {
            Object key = stream.readObject();
            Object value = stream.readObject();
            put(key, value);
        }

    }

    public volatile String toString()
    {
        return super.toString();
    }

    public volatile int hashCode()
    {
        return super.hashCode();
    }

    public volatile boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    public volatile Map asMap()
    {
        return super.asMap();
    }

    volatile Collection createValues()
    {
        return createValues();
    }

    public volatile Collection values()
    {
        return values();
    }

    public volatile Multiset keys()
    {
        return super.keys();
    }

    public volatile Set keySet()
    {
        return super.keySet();
    }

    volatile Collection createEntries()
    {
        return createEntries();
    }

    public volatile Collection entries()
    {
        return entries();
    }

    public volatile Collection replaceValues(Object obj, Iterable iterable)
    {
        return replaceValues(obj, iterable);
    }

    public volatile boolean putAll(Multimap multimap)
    {
        return super.putAll(multimap);
    }

    public volatile boolean putAll(Object obj, Iterable iterable)
    {
        return super.putAll(obj, iterable);
    }

    public volatile boolean remove(Object obj, Object obj1)
    {
        return super.remove(obj, obj1);
    }

    public volatile boolean containsEntry(Object obj, Object obj1)
    {
        return super.containsEntry(obj, obj1);
    }

    public volatile Collection get(Object obj)
    {
        return get(obj);
    }

    public volatile Collection removeAll(Object obj)
    {
        return removeAll(obj);
    }

    private transient Node head;
    private transient Node tail;
    private transient Map keyToKeyList;
    private transient int size;
    private transient int modCount;
    private static final long serialVersionUID = 0L;









}
