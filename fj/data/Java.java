// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Java.java

package fj.data;

import fj.*;
import fj.function.Effect1;
import java.lang.invoke.MethodHandles;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package fj.data:
//            Conversions, List, Either, Option, 
//            Stream, Array

public final class Java
{

    private Java()
    {
        throw new UnsupportedOperationException();
    }

    public static F List_ArrayList()
    {
        return new F() {

            public ArrayList f(fj.data.List as)
            {
                return new ArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_EnumSet()
    {
        return new F() {

            public EnumSet f(fj.data.List as)
            {
                return EnumSet.copyOf(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_HashSet()
    {
        return new F() {

            public HashSet f(fj.data.List as)
            {
                return new HashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_LinkedHashSet()
    {
        return new F() {

            public LinkedHashSet f(fj.data.List as)
            {
                return new LinkedHashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_LinkedList()
    {
        return new F() {

            public LinkedList f(fj.data.List as)
            {
                return new LinkedList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_PriorityQueue()
    {
        return new F() {

            public PriorityQueue f(fj.data.List as)
            {
                return new PriorityQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_Stack()
    {
        return new F() {

            public Stack f(fj.data.List as)
            {
                Stack s = new Stack();
                s.addAll(as.toCollection());
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_TreeSet()
    {
        return new F() {

            public TreeSet f(fj.data.List as)
            {
                return new TreeSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_Vector()
    {
        return new F() {

            public Vector f(fj.data.List as)
            {
                return new Vector(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_ArrayBlockingQueue(boolean fair)
    {
        return new F(fair) {

            public ArrayBlockingQueue f(fj.data.List as)
            {
                return new ArrayBlockingQueue(as.length(), fair, as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F List_ConcurrentLinkedQueue()
    {
        return new F() {

            public ConcurrentLinkedQueue f(fj.data.List as)
            {
                return new ConcurrentLinkedQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_CopyOnWriteArrayList()
    {
        return new F() {

            public CopyOnWriteArrayList f(fj.data.List as)
            {
                return new CopyOnWriteArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_CopyOnWriteArraySet()
    {
        return new F() {

            public CopyOnWriteArraySet f(fj.data.List as)
            {
                return new CopyOnWriteArraySet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_DelayQueue()
    {
        return new F() {

            public DelayQueue f(fj.data.List as)
            {
                return new DelayQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_LinkedBlockingQueue()
    {
        return new F() {

            public LinkedBlockingQueue f(fj.data.List as)
            {
                return new LinkedBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_PriorityBlockingQueue()
    {
        return new F() {

            public PriorityBlockingQueue f(fj.data.List as)
            {
                return new PriorityBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

        }
;
    }

    public static F List_SynchronousQueue(boolean fair)
    {
        return new F(fair) {

            public SynchronousQueue f(fj.data.List as)
            {
                SynchronousQueue q = new SynchronousQueue(fair);
                q.addAll(as.toCollection());
                return q;
            }

            public volatile Object f(Object obj)
            {
                return f((fj.data.List)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Array_ArrayList()
    {
        return new F() {

            public ArrayList f(Array as)
            {
                return new ArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_EnumSet()
    {
        return new F() {

            public EnumSet f(Array as)
            {
                return EnumSet.copyOf(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_HashSet()
    {
        return new F() {

            public HashSet f(Array as)
            {
                return new HashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_LinkedHashSet()
    {
        return new F() {

            public LinkedHashSet f(Array as)
            {
                return new LinkedHashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_LinkedList()
    {
        return new F() {

            public LinkedList f(Array as)
            {
                return new LinkedList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_PriorityQueue()
    {
        return new F() {

            public PriorityQueue f(Array as)
            {
                return new PriorityQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_Stack()
    {
        return new F() {

            public Stack f(Array as)
            {
                Stack s = new Stack();
                s.addAll(as.toCollection());
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_TreeSet()
    {
        return new F() {

            public TreeSet f(Array as)
            {
                return new TreeSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_Vector()
    {
        return new F() {

            public Vector f(Array as)
            {
                return new Vector(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_ArrayBlockingQueue(boolean fair)
    {
        return new F(fair) {

            public ArrayBlockingQueue f(Array as)
            {
                return new ArrayBlockingQueue(as.length(), fair, as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Array_ConcurrentLinkedQueue()
    {
        return new F() {

            public ConcurrentLinkedQueue f(Array as)
            {
                return new ConcurrentLinkedQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_CopyOnWriteArrayList()
    {
        return new F() {

            public CopyOnWriteArrayList f(Array as)
            {
                return new CopyOnWriteArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_CopyOnWriteArraySet()
    {
        return new F() {

            public CopyOnWriteArraySet f(Array as)
            {
                return new CopyOnWriteArraySet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_DelayQueue()
    {
        return new F() {

            public DelayQueue f(Array as)
            {
                return new DelayQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_LinkedBlockingQueue()
    {
        return new F() {

            public LinkedBlockingQueue f(Array as)
            {
                return new LinkedBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_PriorityBlockingQueue()
    {
        return new F() {

            public PriorityBlockingQueue f(Array as)
            {
                return new PriorityBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public static F Array_SynchronousQueue(boolean fair)
    {
        return new F(fair) {

            public SynchronousQueue f(Array as)
            {
                SynchronousQueue q = new SynchronousQueue(fair);
                q.addAll(as.toCollection());
                return q;
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Stream_Iterable()
    {
        return new F() {

            public Iterable f(final Stream as)
            {
                return new Iterable() {

                    public Iterator iterator()
                    {
                        return new Iterator() {

                            public boolean hasNext()
                            {
                                return x.isNotEmpty();
                            }

                            public Object next()
                            {
                                if(x.isEmpty())
                                {
                                    throw new NoSuchElementException("Empty iterator");
                                } else
                                {
                                    Object a = x.head();
                                    x = (Stream)x.tail()._1();
                                    return a;
                                }
                            }

                            public void remove()
                            {
                                throw new UnsupportedOperationException();
                            }

                            private Stream x;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                            x = as;
                        }
                        }
;
                    }

                    final Stream val$as;
                    final _cls37 this$0;

                    
                    {
                        this.this$0 = _cls37.this;
                        as = stream;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_ArrayList()
    {
        return new F() {

            public ArrayList f(Stream as)
            {
                return new ArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_EnumSet()
    {
        return new F() {

            public EnumSet f(Stream as)
            {
                return EnumSet.copyOf(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_HashSet()
    {
        return new F() {

            public HashSet f(Stream as)
            {
                return new HashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_LinkedHashSet()
    {
        return new F() {

            public LinkedHashSet f(Stream as)
            {
                return new LinkedHashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_LinkedList()
    {
        return new F() {

            public LinkedList f(Stream as)
            {
                return new LinkedList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_PriorityQueue()
    {
        return new F() {

            public PriorityQueue f(Stream as)
            {
                return new PriorityQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_Stack()
    {
        return new F() {

            public Stack f(Stream as)
            {
                Stack s = new Stack();
                s.addAll(as.toCollection());
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_TreeSet()
    {
        return new F() {

            public TreeSet f(Stream as)
            {
                return new TreeSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_Vector()
    {
        return new F() {

            public Vector f(Stream as)
            {
                return new Vector(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_ArrayBlockingQueue(boolean fair)
    {
        return new F(fair) {

            public ArrayBlockingQueue f(Stream as)
            {
                return new ArrayBlockingQueue(as.length(), fair, as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Stream_ConcurrentLinkedQueue()
    {
        return new F() {

            public ConcurrentLinkedQueue f(Stream as)
            {
                return new ConcurrentLinkedQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_CopyOnWriteArrayList()
    {
        return new F() {

            public CopyOnWriteArrayList f(Stream as)
            {
                return new CopyOnWriteArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_CopyOnWriteArraySet()
    {
        return new F() {

            public CopyOnWriteArraySet f(Stream as)
            {
                return new CopyOnWriteArraySet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_DelayQueue()
    {
        return new F() {

            public DelayQueue f(Stream as)
            {
                return new DelayQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_LinkedBlockingQueue()
    {
        return new F() {

            public LinkedBlockingQueue f(Stream as)
            {
                return new LinkedBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_PriorityBlockingQueue()
    {
        return new F() {

            public PriorityBlockingQueue f(Stream as)
            {
                return new PriorityBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F Stream_SynchronousQueue(boolean fair)
    {
        return new F(fair) {

            public SynchronousQueue f(Stream as)
            {
                SynchronousQueue q = new SynchronousQueue(fair);
                q.addAll(as.toCollection());
                return q;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Option_ArrayList()
    {
        return new F() {

            public ArrayList f(Option as)
            {
                return new ArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_EnumSet()
    {
        return new F() {

            public EnumSet f(Option as)
            {
                return EnumSet.copyOf(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_HashSet()
    {
        return new F() {

            public HashSet f(Option as)
            {
                return new HashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_LinkedHashSet()
    {
        return new F() {

            public LinkedHashSet f(Option as)
            {
                return new LinkedHashSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_LinkedList()
    {
        return new F() {

            public LinkedList f(Option as)
            {
                return new LinkedList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_PriorityQueue()
    {
        return new F() {

            public PriorityQueue f(Option as)
            {
                return new PriorityQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_Stack()
    {
        return new F() {

            public Stack f(Option as)
            {
                Stack s = new Stack();
                s.addAll(as.toCollection());
                return s;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_TreeSet()
    {
        return new F() {

            public TreeSet f(Option as)
            {
                return new TreeSet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_Vector()
    {
        return new F() {

            public Vector f(Option as)
            {
                return new Vector(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_ArrayBlockingQueue(boolean fair)
    {
        return new F(fair) {

            public ArrayBlockingQueue f(Option as)
            {
                return new ArrayBlockingQueue(as.length(), fair, as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Option_ConcurrentLinkedQueue()
    {
        return new F() {

            public ConcurrentLinkedQueue f(Option as)
            {
                return new ConcurrentLinkedQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_CopyOnWriteArrayList()
    {
        return new F() {

            public CopyOnWriteArrayList f(Option as)
            {
                return new CopyOnWriteArrayList(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_CopyOnWriteArraySet()
    {
        return new F() {

            public CopyOnWriteArraySet f(Option as)
            {
                return new CopyOnWriteArraySet(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_DelayQueue()
    {
        return new F() {

            public DelayQueue f(Option as)
            {
                return new DelayQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_LinkedBlockingQueue()
    {
        return new F() {

            public LinkedBlockingQueue f(Option as)
            {
                return new LinkedBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_PriorityBlockingQueue()
    {
        return new F() {

            public PriorityBlockingQueue f(Option as)
            {
                return new PriorityBlockingQueue(as.toCollection());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F Option_SynchronousQueue(boolean fair)
    {
        return new F(fair) {

            public SynchronousQueue f(Option as)
            {
                SynchronousQueue q = new SynchronousQueue(fair);
                q.addAll(as.toCollection());
                return q;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final boolean val$fair;

            
            {
                fair = flag;
                super();
            }
        }
;
    }

    public static F Either_ArrayListA()
    {
        return Function.compose(Option_ArrayList(), Conversions.Either_OptionA());
    }

    public static F Either_ArrayListB()
    {
        return Function.compose(Option_ArrayList(), Conversions.Either_OptionB());
    }

    public static F Either_BitSetA()
    {
        return Function.compose(Option_BitSet, Conversions.Either_OptionA());
    }

    public static F Either_BitSetB()
    {
        return Function.compose(Option_BitSet, Conversions.Either_OptionB());
    }

    public static F Either_EnumSetA()
    {
        return Function.compose(Option_EnumSet(), Conversions.Either_OptionA());
    }

    public static F Either_EnumSetB()
    {
        return Function.compose(Option_EnumSet(), Conversions.Either_OptionB());
    }

    public static F Either_HashSetA()
    {
        return Function.compose(Option_HashSet(), Conversions.Either_OptionA());
    }

    public static F Either_HashSetB()
    {
        return Function.compose(Option_HashSet(), Conversions.Either_OptionB());
    }

    public static F Either_LinkedHashSetA()
    {
        return Function.compose(Option_LinkedHashSet(), Conversions.Either_OptionA());
    }

    public static F Either_LinkedHashSetB()
    {
        return Function.compose(Option_LinkedHashSet(), Conversions.Either_OptionB());
    }

    public static F Either_LinkedListA()
    {
        return Function.compose(Option_LinkedList(), Conversions.Either_OptionA());
    }

    public static F Option_PriorityQueueA()
    {
        return Function.compose(Option_PriorityQueue(), Conversions.Either_OptionA());
    }

    public static F Option_PriorityQueueB()
    {
        return Function.compose(Option_PriorityQueue(), Conversions.Either_OptionB());
    }

    public static F Either_LinkedListB()
    {
        return Function.compose(Option_LinkedList(), Conversions.Either_OptionB());
    }

    public static F Either_StackA()
    {
        return Function.compose(Option_Stack(), Conversions.Either_OptionA());
    }

    public static F Either_StackB()
    {
        return Function.compose(Option_Stack(), Conversions.Either_OptionB());
    }

    public static F Either_TreeSetA()
    {
        return Function.compose(Option_TreeSet(), Conversions.Either_OptionA());
    }

    public static F Either_TreeSetB()
    {
        return Function.compose(Option_TreeSet(), Conversions.Either_OptionB());
    }

    public static F Either_VectorA()
    {
        return Function.compose(Option_Vector(), Conversions.Either_OptionA());
    }

    public static F Either_VectorB()
    {
        return Function.compose(Option_Vector(), Conversions.Either_OptionB());
    }

    public static F Either_ArrayBlockingQueueA(boolean fair)
    {
        return Function.compose(Option_ArrayBlockingQueue(fair), Conversions.Either_OptionA());
    }

    public static F Either_ArrayBlockingQueueB(boolean fair)
    {
        return Function.compose(Option_ArrayBlockingQueue(fair), Conversions.Either_OptionB());
    }

    public static F Either_ConcurrentLinkedQueueA()
    {
        return Function.compose(Option_ConcurrentLinkedQueue(), Conversions.Either_OptionA());
    }

    public static F Either_ConcurrentLinkedQueueB()
    {
        return Function.compose(Option_ConcurrentLinkedQueue(), Conversions.Either_OptionB());
    }

    public static F Either_CopyOnWriteArrayListA()
    {
        return Function.compose(Option_CopyOnWriteArrayList(), Conversions.Either_OptionA());
    }

    public static F Either_CopyOnWriteArrayListB()
    {
        return Function.compose(Option_CopyOnWriteArrayList(), Conversions.Either_OptionB());
    }

    public static F Either_CopyOnWriteArraySetA()
    {
        return Function.compose(Option_CopyOnWriteArraySet(), Conversions.Either_OptionA());
    }

    public static F Either_CopyOnWriteArraySetB()
    {
        return Function.compose(Option_CopyOnWriteArraySet(), Conversions.Either_OptionB());
    }

    public static F Either_DelayQueueA()
    {
        return Function.compose(Option_DelayQueue(), Conversions.Either_OptionA());
    }

    public static F Either_DelayQueueB()
    {
        return Function.compose(Option_DelayQueue(), Conversions.Either_OptionB());
    }

    public static F Either_LinkedBlockingQueueA()
    {
        return Function.compose(Option_LinkedBlockingQueue(), Conversions.Either_OptionA());
    }

    public static F Either_LinkedBlockingQueueB()
    {
        return Function.compose(Option_LinkedBlockingQueue(), Conversions.Either_OptionB());
    }

    public static F Either_PriorityBlockingQueueA()
    {
        return Function.compose(Option_PriorityBlockingQueue(), Conversions.Either_OptionA());
    }

    public static F Either_PriorityBlockingQueueB()
    {
        return Function.compose(Option_PriorityBlockingQueue(), Conversions.Either_OptionB());
    }

    public static F Either_SynchronousQueueA(boolean fair)
    {
        return Function.compose(Option_SynchronousQueue(fair), Conversions.Either_OptionA());
    }

    public static F Either_SynchronousQueueB(boolean fair)
    {
        return Function.compose(Option_SynchronousQueue(fair), Conversions.Either_OptionB());
    }

    public static F String_ArrayBlockingQueue(boolean fair)
    {
        return Function.compose(List_ArrayBlockingQueue(fair), Conversions.String_List);
    }

    public static F String_SynchronousQueue(boolean fair)
    {
        return Function.compose(List_SynchronousQueue(fair), Conversions.String_List);
    }

    public static F StringBuffer_ArrayBlockingQueue(boolean fair)
    {
        return Function.compose(List_ArrayBlockingQueue(fair), Conversions.StringBuffer_List);
    }

    public static F StringBuffer_SynchronousQueue(boolean fair)
    {
        return Function.compose(List_SynchronousQueue(fair), Conversions.StringBuffer_List);
    }

    public static F StringBuilder_ArrayBlockingQueue(boolean fair)
    {
        return Function.compose(List_ArrayBlockingQueue(fair), Conversions.StringBuilder_List);
    }

    public static F StringBuilder_SynchronousQueue(boolean fair)
    {
        return Function.compose(List_SynchronousQueue(fair), Conversions.StringBuilder_List);
    }

    public static F ArrayList_List()
    {
        return new F() {

            public fj.data.List f(ArrayList as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((ArrayList)obj);
            }

        }
;
    }

    public static F JUList_List()
    {
        return new F() {

            public fj.data.List f(List as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F EnumSet_List()
    {
        return new F() {

            public fj.data.List f(EnumSet as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((EnumSet)obj);
            }

        }
;
    }

    public static fj.data.List Collection_List(Collection c)
    {
        return (fj.data.List)Collection_List().f(c);
    }

    public static F Collection_List()
    {
        class .Lambda._cls1
            implements F
        {

            public Object f(Object obj)
            {
                return Java.lambda$Collection_List$153((Collection)obj);
            }

            public static F lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        return .Lambda._cls1.lambdaFactory.();
    }

    private static transient Object[] array(int length, Object array[])
    {
        return Arrays.copyOf(array, length);
    }

    public static F HashSet_List()
    {
        return new F() {

            public fj.data.List f(HashSet as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((HashSet)obj);
            }

        }
;
    }

    public static F LinkedHashSet_List()
    {
        return new F() {

            public fj.data.List f(LinkedHashSet as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((LinkedHashSet)obj);
            }

        }
;
    }

    public static F LinkedList_List()
    {
        return new F() {

            public fj.data.List f(LinkedList as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((LinkedList)obj);
            }

        }
;
    }

    public static F PriorityQueue_List()
    {
        return new F() {

            public fj.data.List f(PriorityQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((PriorityQueue)obj);
            }

        }
;
    }

    public static F Stack_List()
    {
        return new F() {

            public fj.data.List f(Stack as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Stack)obj);
            }

        }
;
    }

    public static F TreeSet_List()
    {
        return new F() {

            public fj.data.List f(TreeSet as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((TreeSet)obj);
            }

        }
;
    }

    public static F Vector_List()
    {
        return new F() {

            public fj.data.List f(Vector as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Vector)obj);
            }

        }
;
    }

    public static F ArrayBlockingQueue_List()
    {
        return new F() {

            public fj.data.List f(ArrayBlockingQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((ArrayBlockingQueue)obj);
            }

        }
;
    }

    public static F ConcurrentLinkedQueue_List()
    {
        return new F() {

            public fj.data.List f(ConcurrentLinkedQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((ConcurrentLinkedQueue)obj);
            }

        }
;
    }

    public static F CopyOnWriteArrayList_List()
    {
        return new F() {

            public fj.data.List f(CopyOnWriteArrayList as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((CopyOnWriteArrayList)obj);
            }

        }
;
    }

    public static F CopyOnWriteArraySet_List()
    {
        return new F() {

            public fj.data.List f(CopyOnWriteArraySet as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((CopyOnWriteArraySet)obj);
            }

        }
;
    }

    public static F DelayQueue_List()
    {
        return new F() {

            public fj.data.List f(DelayQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((DelayQueue)obj);
            }

        }
;
    }

    public static F LinkedBlockingQueue_List()
    {
        return new F() {

            public fj.data.List f(LinkedBlockingQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((LinkedBlockingQueue)obj);
            }

        }
;
    }

    public static F PriorityBlockingQueue_List()
    {
        return new F() {

            public fj.data.List f(PriorityBlockingQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((PriorityBlockingQueue)obj);
            }

        }
;
    }

    public static F SynchronousQueue_List()
    {
        return new F() {

            public fj.data.List f(SynchronousQueue as)
            {
                return Java.Collection_List(as);
            }

            public volatile Object f(Object obj)
            {
                return f((SynchronousQueue)obj);
            }

        }
;
    }

    public static F P1_Callable()
    {
        return new F() {

            public Callable f(final P1 a)
            {
                return new Callable() {

                    public Object call()
                    {
                        return a._1();
                    }

                    final P1 val$a;
                    final _cls93 this$0;

                    
                    {
                        this.this$0 = _cls93.this;
                        a = p1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

        }
;
    }

    public static F Future_P1()
    {
        return new F() {

            public P1 f(final Future a)
            {
                return new P1() {

                    public Either _1()
                    {
                        Either r;
                        try
                        {
                            r = Either.right(a.get());
                        }
                        catch(Exception e)
                        {
                            r = Either.left(e);
                        }
                        return r;
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final Future val$a;
                    final _cls94 this$0;

                    
                    {
                        this.this$0 = _cls94.this;
                        a = future;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Future)obj);
            }

        }
;
    }

    private static fj.data.List lambda$Collection_List$153(Collection c)
    {
        return List.list(c.toArray(array(c.size(), new Object[0])));
    }

    public static final F List_BitSet = new F() {

        public BitSet f(fj.data.List bs)
        {
            final BitSet s = new BitSet(bs.length());
            bs.zipIndex().foreachDoEffect(new Effect1() {

                public void f(P2 bi)
                {
                    s.set(((Integer)bi._2()).intValue(), ((Boolean)bi._1()).booleanValue());
                }

                public volatile void f(Object obj)
                {
                    f((P2)obj);
                }

                final BitSet val$s;
                final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
                        s = bitset;
                        super();
                    }
            }
);
            return s;
        }

        public volatile Object f(Object obj)
        {
            return f((fj.data.List)obj);
        }

    }
;
    public static final F Array_BitSet = new F() {

        public BitSet f(Array bs)
        {
            final BitSet s = new BitSet(bs.length());
            bs.zipIndex().foreachDoEffect(new Effect1() {

                public void f(P2 bi)
                {
                    s.set(((Integer)bi._2()).intValue(), ((Boolean)bi._1()).booleanValue());
                }

                public volatile void f(Object obj)
                {
                    f((P2)obj);
                }

                final BitSet val$s;
                final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        s = bitset;
                        super();
                    }
            }
);
            return s;
        }

        public volatile Object f(Object obj)
        {
            return f((Array)obj);
        }

    }
;
    public static final F Stream_BitSet = new F() {

        public BitSet f(Stream bs)
        {
            final BitSet s = new BitSet(bs.length());
            bs.zipIndex().foreachDoEffect(new Effect1() {

                public void f(P2 bi)
                {
                    s.set(((Integer)bi._2()).intValue(), ((Boolean)bi._1()).booleanValue());
                }

                public volatile void f(Object obj)
                {
                    f((P2)obj);
                }

                final BitSet val$s;
                final _cls39 this$0;

                    
                    {
                        this.this$0 = _cls39.this;
                        s = bitset;
                        super();
                    }
            }
);
            return s;
        }

        public volatile Object f(Object obj)
        {
            return f((Stream)obj);
        }

    }
;
    public static final F Option_BitSet = new F() {

        public BitSet f(Option bs)
        {
            final BitSet s = new BitSet(bs.length());
            bs.foreachDoEffect(new Effect1() {

                public void f(Boolean b)
                {
                    if(b.booleanValue())
                        s.set(0);
                }

                public volatile void f(Object obj)
                {
                    f((Boolean)obj);
                }

                final BitSet val$s;
                final _cls57 this$0;

                    
                    {
                        this.this$0 = _cls57.this;
                        s = bitset;
                        super();
                    }
            }
);
            return s;
        }

        public volatile Object f(Object obj)
        {
            return f((Option)obj);
        }

    }
;
    public static final F String_ArrayList;
    public static final F String_HashSet;
    public static final F String_LinkedHashSet;
    public static final F String_LinkedList;
    public static final F String_PriorityQueue;
    public static final F String_Stack;
    public static final F String_TreeSet;
    public static final F String_Vector;
    public static final F String_ConcurrentLinkedQueue;
    public static final F String_CopyOnWriteArrayList;
    public static final F String_CopyOnWriteArraySet;
    public static final F String_LinkedBlockingQueue;
    public static final F String_PriorityBlockingQueue;
    public static final F StringBuffer_ArrayList;
    public static final F StringBuffer_HashSet;
    public static final F StringBuffer_LinkedHashSet;
    public static final F StringBuffer_LinkedList;
    public static final F StringBuffer_PriorityQueue;
    public static final F StringBuffer_Stack;
    public static final F StringBuffer_TreeSet;
    public static final F StringBuffer_Vector;
    public static final F StringBuffer_ConcurrentLinkedQueue;
    public static final F StringBuffer_CopyOnWriteArrayList;
    public static final F StringBuffer_CopyOnWriteArraySet;
    public static final F StringBuffer_LinkedBlockingQueue;
    public static final F StringBuffer_PriorityBlockingQueue;
    public static final F StringBuilder_ArrayList;
    public static final F StringBuilder_HashSet;
    public static final F StringBuilder_LinkedHashSet;
    public static final F StringBuilder_LinkedList;
    public static final F StringBuilder_PriorityQueue;
    public static final F StringBuilder_Stack;
    public static final F StringBuilder_TreeSet;
    public static final F StringBuilder_Vector;
    public static final F StringBuilder_ConcurrentLinkedQueue;
    public static final F StringBuilder_CopyOnWriteArrayList;
    public static final F StringBuilder_CopyOnWriteArraySet;
    public static final F StringBuilder_LinkedBlockingQueue;
    public static final F StringBuilder_PriorityBlockingQueue;
    public static final F BitSet_List = new F() {

        public fj.data.List f(final BitSet s)
        {
            return List.unfold(new F() {

                public Option f(Integer i)
                {
                    return i.intValue() != s.length() ? Option.some(P.p(Boolean.valueOf(s.get(i.intValue())), Integer.valueOf(i.intValue() + 1))) : Option.none();
                }

                public volatile Object f(Object obj)
                {
                    return f((Integer)obj);
                }

                final BitSet val$s;
                final _cls76 this$0;

                    
                    {
                        this.this$0 = _cls76.this;
                        s = bitset;
                        super();
                    }
            }
, Integer.valueOf(0));
        }

        public volatile Object f(Object obj)
        {
            return f((BitSet)obj);
        }

    }
;

    static 
    {
        String_ArrayList = Function.compose(List_ArrayList(), Conversions.String_List);
        String_HashSet = Function.compose(List_HashSet(), Conversions.String_List);
        String_LinkedHashSet = Function.compose(List_LinkedHashSet(), Conversions.String_List);
        String_LinkedList = Function.compose(List_LinkedList(), Conversions.String_List);
        String_PriorityQueue = Function.compose(List_PriorityQueue(), Conversions.String_List);
        String_Stack = Function.compose(List_Stack(), Conversions.String_List);
        String_TreeSet = Function.compose(List_TreeSet(), Conversions.String_List);
        String_Vector = Function.compose(List_Vector(), Conversions.String_List);
        String_ConcurrentLinkedQueue = Function.compose(List_ConcurrentLinkedQueue(), Conversions.String_List);
        String_CopyOnWriteArrayList = Function.compose(List_CopyOnWriteArrayList(), Conversions.String_List);
        String_CopyOnWriteArraySet = Function.compose(List_CopyOnWriteArraySet(), Conversions.String_List);
        String_LinkedBlockingQueue = Function.compose(List_LinkedBlockingQueue(), Conversions.String_List);
        String_PriorityBlockingQueue = Function.compose(List_PriorityBlockingQueue(), Conversions.String_List);
        StringBuffer_ArrayList = Function.compose(List_ArrayList(), Conversions.StringBuffer_List);
        StringBuffer_HashSet = Function.compose(List_HashSet(), Conversions.StringBuffer_List);
        StringBuffer_LinkedHashSet = Function.compose(List_LinkedHashSet(), Conversions.StringBuffer_List);
        StringBuffer_LinkedList = Function.compose(List_LinkedList(), Conversions.StringBuffer_List);
        StringBuffer_PriorityQueue = Function.compose(List_PriorityQueue(), Conversions.StringBuffer_List);
        StringBuffer_Stack = Function.compose(List_Stack(), Conversions.StringBuffer_List);
        StringBuffer_TreeSet = Function.compose(List_TreeSet(), Conversions.StringBuffer_List);
        StringBuffer_Vector = Function.compose(List_Vector(), Conversions.StringBuffer_List);
        StringBuffer_ConcurrentLinkedQueue = Function.compose(List_ConcurrentLinkedQueue(), Conversions.StringBuffer_List);
        StringBuffer_CopyOnWriteArrayList = Function.compose(List_CopyOnWriteArrayList(), Conversions.StringBuffer_List);
        StringBuffer_CopyOnWriteArraySet = Function.compose(List_CopyOnWriteArraySet(), Conversions.StringBuffer_List);
        StringBuffer_LinkedBlockingQueue = Function.compose(List_LinkedBlockingQueue(), Conversions.StringBuffer_List);
        StringBuffer_PriorityBlockingQueue = Function.compose(List_PriorityBlockingQueue(), Conversions.StringBuffer_List);
        StringBuilder_ArrayList = Function.compose(List_ArrayList(), Conversions.StringBuilder_List);
        StringBuilder_HashSet = Function.compose(List_HashSet(), Conversions.StringBuilder_List);
        StringBuilder_LinkedHashSet = Function.compose(List_LinkedHashSet(), Conversions.StringBuilder_List);
        StringBuilder_LinkedList = Function.compose(List_LinkedList(), Conversions.StringBuilder_List);
        StringBuilder_PriorityQueue = Function.compose(List_PriorityQueue(), Conversions.StringBuilder_List);
        StringBuilder_Stack = Function.compose(List_Stack(), Conversions.StringBuilder_List);
        StringBuilder_TreeSet = Function.compose(List_TreeSet(), Conversions.StringBuilder_List);
        StringBuilder_Vector = Function.compose(List_Vector(), Conversions.StringBuilder_List);
        StringBuilder_ConcurrentLinkedQueue = Function.compose(List_ConcurrentLinkedQueue(), Conversions.StringBuilder_List);
        StringBuilder_CopyOnWriteArrayList = Function.compose(List_CopyOnWriteArrayList(), Conversions.StringBuilder_List);
        StringBuilder_CopyOnWriteArraySet = Function.compose(List_CopyOnWriteArraySet(), Conversions.StringBuilder_List);
        StringBuilder_LinkedBlockingQueue = Function.compose(List_LinkedBlockingQueue(), Conversions.StringBuilder_List);
        StringBuilder_PriorityBlockingQueue = Function.compose(List_PriorityBlockingQueue(), Conversions.StringBuilder_List);
    }

}
