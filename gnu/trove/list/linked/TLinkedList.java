// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLinkedList.java

package gnu.trove.list.linked;

import gnu.trove.list.TLinkable;
import gnu.trove.procedure.TObjectProcedure;
import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class TLinkedList extends AbstractSequentialList
    implements Externalizable
{
    protected final class IteratorImpl
        implements ListIterator
    {

        public final void add(TLinkable linkable)
        {
            _lastReturned = null;
            _nextIndex++;
            if(_size == 0)
                TLinkedList.this.add(linkable);
            else
                addBefore(_next, linkable);
        }

        public final boolean hasNext()
        {
            return _nextIndex != _size;
        }

        public final boolean hasPrevious()
        {
            return _nextIndex != 0;
        }

        public final TLinkable next()
        {
            if(_nextIndex == _size)
            {
                throw new NoSuchElementException();
            } else
            {
                _lastReturned = _next;
                _next = _next.getNext();
                _nextIndex++;
                return _lastReturned;
            }
        }

        public final int nextIndex()
        {
            return _nextIndex;
        }

        public final TLinkable previous()
        {
            if(_nextIndex == 0)
                throw new NoSuchElementException();
            if(_nextIndex == _size)
                _lastReturned = _next = _tail;
            else
                _lastReturned = _next = _next.getPrevious();
            _nextIndex--;
            return _lastReturned;
        }

        public final int previousIndex()
        {
            return _nextIndex - 1;
        }

        public final void remove()
        {
            if(_lastReturned == null)
                throw new IllegalStateException("must invoke next or previous before invoking remove");
            if(_lastReturned != _next)
                _nextIndex--;
            _next = _lastReturned.getNext();
            TLinkedList.this.remove(_lastReturned);
            _lastReturned = null;
        }

        public final void set(TLinkable linkable)
        {
            if(_lastReturned == null)
            {
                throw new IllegalStateException();
            } else
            {
                swap(_lastReturned, linkable);
                _lastReturned = linkable;
                return;
            }
        }

        private void swap(TLinkable from, TLinkable to)
        {
            TLinkable from_p = from.getPrevious();
            TLinkable from_n = from.getNext();
            TLinkable to_p = to.getPrevious();
            TLinkable to_n = to.getNext();
            if(from_n == to)
            {
                if(from_p != null)
                    from_p.setNext(to);
                to.setPrevious(from_p);
                to.setNext(from);
                from.setPrevious(to);
                from.setNext(to_n);
                if(to_n != null)
                    to_n.setPrevious(from);
            } else
            if(to_n == from)
            {
                if(to_p != null)
                    to_p.setNext(to);
                to.setPrevious(from);
                to.setNext(from_n);
                from.setPrevious(to_p);
                from.setNext(to);
                if(from_n != null)
                    from_n.setPrevious(to);
            } else
            {
                from.setNext(to_n);
                from.setPrevious(to_p);
                if(to_p != null)
                    to_p.setNext(from);
                if(to_n != null)
                    to_n.setPrevious(from);
                to.setNext(from_n);
                to.setPrevious(from_p);
                if(from_p != null)
                    from_p.setNext(to);
                if(from_n != null)
                    from_n.setPrevious(to);
            }
            if(_head == from)
                _head = to;
            else
            if(_head == to)
                _head = from;
            if(_tail == from)
                _tail = to;
            else
            if(_tail == to)
                _tail = from;
            if(_lastReturned == from)
                _lastReturned = to;
            else
            if(_lastReturned == to)
                _lastReturned = from;
            if(_next == from)
                _next = to;
            else
            if(_next == to)
                _next = from;
        }

        public volatile void add(Object x0)
        {
            add((TLinkable)x0);
        }

        public volatile void set(Object x0)
        {
            set((TLinkable)x0);
        }

        public volatile Object previous()
        {
            return previous();
        }

        public volatile Object next()
        {
            return next();
        }

        private int _nextIndex;
        private TLinkable _next;
        private TLinkable _lastReturned;
        final TLinkedList this$0;

        IteratorImpl(int position)
        {
            this$0 = TLinkedList.this;
            super();
            _nextIndex = 0;
            if(position < 0 || position > _size)
                throw new IndexOutOfBoundsException();
            _nextIndex = position;
            if(position == 0)
                _next = _head;
            else
            if(position == _size)
                _next = null;
            else
            if(position < _size >> 1)
            {
                int pos = 0;
                _next = _head;
                for(; pos < position; pos++)
                    _next = _next.getNext();

            } else
            {
                int pos = _size - 1;
                _next = _tail;
                for(; pos > position; pos--)
                    _next = _next.getPrevious();

            }
        }
    }


    public TLinkedList()
    {
        _size = 0;
    }

    public ListIterator listIterator(int index)
    {
        return new IteratorImpl(index);
    }

    public int size()
    {
        return _size;
    }

    public void add(int index, TLinkable linkable)
    {
        if(index < 0 || index > size())
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("index:").append(index).toString());
        } else
        {
            insert(index, linkable);
            return;
        }
    }

    public boolean add(TLinkable linkable)
    {
        insert(_size, linkable);
        return true;
    }

    public void addFirst(TLinkable linkable)
    {
        insert(0, linkable);
    }

    public void addLast(TLinkable linkable)
    {
        insert(size(), linkable);
    }

    public void clear()
    {
        if(null != _head)
        {
            for(TLinkable link = _head.getNext(); link != null; link = link.getNext())
            {
                TLinkable prev = link.getPrevious();
                prev.setNext(null);
                link.setPrevious(null);
            }

            _head = _tail = null;
        }
        _size = 0;
    }

    public Object[] toArray()
    {
        Object o[] = new Object[_size];
        int i = 0;
        for(TLinkable link = _head; link != null; link = link.getNext())
            o[i++] = link;

        return o;
    }

    public Object[] toUnlinkedArray()
    {
        Object o[] = new Object[_size];
        int i = 0;
        for(TLinkable link = _head; link != null;)
        {
            o[i] = link;
            TLinkable tmp = link;
            link = link.getNext();
            tmp.setNext(null);
            tmp.setPrevious(null);
            i++;
        }

        _size = 0;
        _head = _tail = null;
        return o;
    }

    public TLinkable[] toUnlinkedArray(TLinkable a[])
    {
        int size = size();
        if(a.length < size)
            a = (TLinkable[])(TLinkable[])Array.newInstance(a.getClass().getComponentType(), size);
        int i = 0;
        for(TLinkable link = _head; link != null;)
        {
            a[i] = link;
            TLinkable tmp = link;
            link = link.getNext();
            tmp.setNext(null);
            tmp.setPrevious(null);
            i++;
        }

        _size = 0;
        _head = _tail = null;
        return a;
    }

    public boolean contains(Object o)
    {
        for(TLinkable link = _head; link != null; link = link.getNext())
            if(o.equals(link))
                return true;

        return false;
    }

    public TLinkable get(int index)
    {
        if(index < 0 || index >= _size)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Index: ").append(index).append(", Size: ").append(_size).toString());
        int position;
        TLinkable node;
        if(index > _size >> 1)
        {
            position = _size - 1;
            node = _tail;
            for(; position > index; position--)
                node = node.getPrevious();

            return node;
        }
        position = 0;
        node = _head;
        for(; position < index; position++)
            node = node.getNext();

        return node;
    }

    public TLinkable getFirst()
    {
        return _head;
    }

    public TLinkable getLast()
    {
        return _tail;
    }

    public TLinkable getNext(TLinkable current)
    {
        return current.getNext();
    }

    public TLinkable getPrevious(TLinkable current)
    {
        return current.getPrevious();
    }

    public TLinkable removeFirst()
    {
        TLinkable o = _head;
        if(o == null)
            return null;
        TLinkable n = o.getNext();
        o.setNext(null);
        if(null != n)
            n.setPrevious(null);
        _head = n;
        if(--_size == 0)
            _tail = null;
        return o;
    }

    public TLinkable removeLast()
    {
        TLinkable o = _tail;
        if(o == null)
            return null;
        TLinkable prev = o.getPrevious();
        o.setPrevious(null);
        if(null != prev)
            prev.setNext(null);
        _tail = prev;
        if(--_size == 0)
            _head = null;
        return o;
    }

    protected void insert(int index, TLinkable linkable)
    {
        if(_size == 0)
            _head = _tail = linkable;
        else
        if(index == 0)
        {
            linkable.setNext(_head);
            _head.setPrevious(linkable);
            _head = linkable;
        } else
        if(index == _size)
        {
            _tail.setNext(linkable);
            linkable.setPrevious(_tail);
            _tail = linkable;
        } else
        {
            TLinkable node = get(index);
            TLinkable before = node.getPrevious();
            if(before != null)
                before.setNext(linkable);
            linkable.setPrevious(before);
            linkable.setNext(node);
            node.setPrevious(linkable);
        }
        _size++;
    }

    public boolean remove(Object o)
    {
        if(o instanceof TLinkable)
        {
            TLinkable link = (TLinkable)o;
            TLinkable p = link.getPrevious();
            TLinkable n = link.getNext();
            if(n == null && p == null)
            {
                if(o != _head)
                    return false;
                _head = _tail = null;
            } else
            if(n == null)
            {
                link.setPrevious(null);
                p.setNext(null);
                _tail = p;
            } else
            if(p == null)
            {
                link.setNext(null);
                n.setPrevious(null);
                _head = n;
            } else
            {
                p.setNext(n);
                n.setPrevious(p);
                link.setNext(null);
                link.setPrevious(null);
            }
            _size--;
            return true;
        } else
        {
            return false;
        }
    }

    public void addBefore(TLinkable current, TLinkable newElement)
    {
        if(current == _head)
            addFirst(newElement);
        else
        if(current == null)
        {
            addLast(newElement);
        } else
        {
            TLinkable p = current.getPrevious();
            newElement.setNext(current);
            p.setNext(newElement);
            newElement.setPrevious(p);
            current.setPrevious(newElement);
            _size++;
        }
    }

    public void addAfter(TLinkable current, TLinkable newElement)
    {
        if(current == _tail)
            addLast(newElement);
        else
        if(current == null)
        {
            addFirst(newElement);
        } else
        {
            TLinkable n = current.getNext();
            newElement.setPrevious(current);
            newElement.setNext(n);
            current.setNext(newElement);
            n.setPrevious(newElement);
            _size++;
        }
    }

    public boolean forEachValue(TObjectProcedure procedure)
    {
        for(TLinkable node = _head; node != null; node = node.getNext())
        {
            boolean keep_going = procedure.execute(node);
            if(!keep_going)
                return false;
        }

        return true;
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        out.writeByte(0);
        out.writeInt(_size);
        out.writeObject(_head);
        out.writeObject(_tail);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        in.readByte();
        _size = in.readInt();
        _head = (TLinkable)in.readObject();
        _tail = (TLinkable)in.readObject();
    }

    public volatile void add(int x0, Object x1)
    {
        add(x0, (TLinkable)x1);
    }

    public volatile Object get(int x0)
    {
        return get(x0);
    }

    public volatile boolean add(Object x0)
    {
        return add((TLinkable)x0);
    }

    static final long serialVersionUID = 1L;
    protected TLinkable _head;
    protected TLinkable _tail;
    protected int _size;
}
