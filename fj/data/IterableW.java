// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableW.java

package fj.data;

import fj.*;
import java.util.*;

// Referenced classes of package fj.data:
//            Option, Stream, Zipper, Array

public final class IterableW
    implements Iterable
{

    private IterableW(Iterable i)
    {
        this.i = i;
    }

    public static IterableW wrap(Iterable a)
    {
        return new IterableW(a);
    }

    public static F wrap()
    {
        return new F() {

            public IterableW f(Iterable a)
            {
                return IterableW.wrap(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Iterable)obj);
            }

        }
;
    }

    public static IterableW iterable(Object a)
    {
        return wrap(Option.some(a));
    }

    public static F iterable(F f)
    {
        return new F(f) {

            public IterableW f(Object a)
            {
                return IterableW.iterable(f.f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F arrow()
    {
        return new F() {

            public F f(F f)
            {
                return IterableW.iterable(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public IterableW bind(final F f)
    {
        return wrap(Stream.iterableStream(this).bind(new F() {

            public Stream f(Object a)
            {
                return Stream.iterableStream((Iterable)f.f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final IterableW this$0;

            
            {
                this.this$0 = IterableW.this;
                f = f1;
                super();
            }
        }
));
    }

    public IterableW apply(Iterable f)
    {
        return wrap(f).bind(new F() {

            public Iterable f(F f)
            {
                return map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final IterableW this$0;

            
            {
                this.this$0 = IterableW.this;
                super();
            }
        }
);
    }

    public static IterableW bind(Iterable a, Iterable b, F f)
    {
        return wrap(b).apply(wrap(a).map(f));
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public IterableW f(Iterable ca, Iterable cb)
            {
                return IterableW.bind(ca, cb, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Iterable)obj, (Iterable)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static IterableW sequence(Iterable as)
    {
        Stream ts = Stream.iterableStream(as);
        return ts.isEmpty() ? iterable(wrap(Option.none())) : wrap((Iterable)ts.head()).bind(new F(ts) {

            public Iterable f(final Object a)
            {
                return IterableW.sequence((Iterable)ts.tail().map(IterableW.wrap())._1()).bind(new F() {

                    public Iterable f(IterableW as)
                    {
                        return IterableW.iterable(IterableW.wrap(Stream.cons(a, as. new P1() {

                            public Stream _1()
                            {
                                return Stream.iterableStream(as);
                            }

                            public volatile Object _1()
                            {
                                return _1();
                            }

                            final IterableW val$as;
                            final _cls1 this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                        }
)));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((IterableW)obj);
                    }

                    final Object val$a;
                    final _cls7 this$0;

                    
                    {
                        this.this$0 = _cls7.this;
                        a = obj;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Stream val$ts;

            
            {
                ts = stream;
                super();
            }
        }
);
    }

    public static F bind()
    {
        return new F() {

            public F f(IterableW a)
            {
                return a. new F() {

                    public IterableW f(F f)
                    {
                        return a.bind(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((F)obj);
                    }

                    final IterableW val$a;
                    final _cls8 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((IterableW)obj);
            }

        }
;
    }

    public static IterableW join(Iterable as)
    {
        F id = Function.identity();
        return wrap(as).bind(id);
    }

    public static F join()
    {
        return new F() {

            public IterableW f(Iterable a)
            {
                return IterableW.join(a);
            }

            public volatile Object f(Object obj)
            {
                return f((Iterable)obj);
            }

        }
;
    }

    public IterableW map(F f)
    {
        return bind(iterable(f));
    }

    public static F map()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public IterableW f(IterableW a)
                    {
                        return a.map(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((IterableW)obj);
                    }

                    final F val$f;
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
                        f = f1;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
;
    }

    public Object foldLeft(F f, Object z)
    {
        Object p = z;
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Object x = iterator1.next();
            p = ((F)f.f(p)).f(x);
        }

        return p;
    }

    public Object foldLeft1(F2 f)
    {
        return foldLeft1(Function.curry(f));
    }

    public Object foldLeft1(F f)
    {
        return Stream.iterableStream(this).foldLeft1(f);
    }

    public Object foldRight(final F2 f, Object z)
    {
        F id = Function.identity();
        return ((F)foldLeft(Function.curry(new F3() {

            public Object f(F k, Object a, Object b)
            {
                return k.f(f.f(a, b));
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((F)obj, obj1, obj2);
            }

            final F2 val$f;
            final IterableW this$0;

            
            {
                this.this$0 = IterableW.this;
                f = f2;
                super();
            }
        }
), id)).f(z);
    }

    public Iterator iterator()
    {
        return i.iterator();
    }

    public IterableW zapp(Iterable fs)
    {
        return wrap(Stream.iterableStream(this).zapp(Stream.iterableStream(fs)));
    }

    public Iterable zipWith(Iterable bs, F f)
    {
        return wrap(Stream.iterableStream(this).zipWith(Stream.iterableStream(bs), f));
    }

    public Iterable zipWith(Iterable bs, F2 f)
    {
        return zipWith(bs, Function.curry(f));
    }

    public Iterable zip(Iterable bs)
    {
        return wrap(Stream.iterableStream(this).zip(Stream.iterableStream(bs)));
    }

    public Iterable zipIndex()
    {
        return wrap(Stream.iterableStream(this).zipIndex());
    }

    public List toStandardList()
    {
        return new List() {

            public int size()
            {
                return Stream.iterableStream(IterableW.this).length();
            }

            public boolean isEmpty()
            {
                return Stream.iterableStream(IterableW.this).isEmpty();
            }

            public boolean contains(Object o)
            {
                return Stream.iterableStream(IterableW.this).exists(Equal.anyEqual().eq(o));
            }

            public Iterator iterator()
            {
                return IterableW.this.iterator();
            }

            public Object[] toArray()
            {
                return Array.iterableArray(Stream.iterableStream(IterableW.this)).array();
            }

            public Object[] toArray(Object a[])
            {
                return Stream.iterableStream(IterableW.this).toCollection().toArray(a);
            }

            public boolean add(Object a)
            {
                return false;
            }

            public boolean remove(Object o)
            {
                return false;
            }

            public boolean containsAll(Collection c)
            {
                return Stream.iterableStream(IterableW.this).toCollection().containsAll(c);
            }

            public boolean addAll(Collection c)
            {
                return false;
            }

            public boolean addAll(int index, Collection c)
            {
                return false;
            }

            public boolean removeAll(Collection c)
            {
                return false;
            }

            public boolean retainAll(Collection c)
            {
                return false;
            }

            public void clear()
            {
                throw new UnsupportedOperationException("Modifying an immutable List.");
            }

            public Object get(int index)
            {
                return Stream.iterableStream(IterableW.this).index(index);
            }

            public Object set(int index, Object element)
            {
                throw new UnsupportedOperationException("Modifying an immutable List.");
            }

            public void add(int index, Object element)
            {
                throw new UnsupportedOperationException("Modifying an immutable List.");
            }

            public Object remove(int index)
            {
                throw new UnsupportedOperationException("Modifying an immutable List.");
            }

            public int indexOf(Object o)
            {
                int i = -1;
                for(Iterator iterator1 = IterableW.this.iterator(); iterator1.hasNext();)
                {
                    Object a = iterator1.next();
                    i++;
                    if(a.equals(o))
                        return i;
                }

                return i;
            }

            public int lastIndexOf(Object o)
            {
                int i = -1;
                int last = -1;
                Iterator iterator1 = IterableW.this.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    Object a = iterator1.next();
                    i++;
                    if(a.equals(o))
                        last = i;
                } while(true);
                return last;
            }

            public ListIterator listIterator()
            {
                return toListIterator(toZipper());
            }

            public ListIterator listIterator(int index)
            {
                return toListIterator(toZipper().bind((F)Zipper.move().f(Integer.valueOf(index))));
            }

            public List subList(int fromIndex, int toIndex)
            {
                return IterableW.wrap(Stream.iterableStream(IterableW.this).drop(fromIndex).take(toIndex - fromIndex)).toStandardList();
            }

            private ListIterator toListIterator(final Option z)
            {
                return new ListIterator() {

                    public boolean hasNext()
                    {
                        return pz.isSome() && !((Zipper)pz.some()).atEnd();
                    }

                    public Object next()
                    {
                        if(pz.isSome())
                            pz = ((Zipper)pz.some()).next();
                        else
                            throw new NoSuchElementException();
                        if(pz.isSome())
                            return ((Zipper)pz.some()).focus();
                        else
                            throw new NoSuchElementException();
                    }

                    public boolean hasPrevious()
                    {
                        return pz.isSome() && !((Zipper)pz.some()).atStart();
                    }

                    public Object previous()
                    {
                        pz = ((Zipper)pz.some()).previous();
                        return ((Zipper)pz.some()).focus();
                    }

                    public int nextIndex()
                    {
                        return ((Zipper)pz.some()).index() + (((Zipper)pz.some()).atEnd() ? 0 : 1);
                    }

                    public int previousIndex()
                    {
                        return ((Zipper)pz.some()).index() - (((Zipper)pz.some()).atStart() ? 0 : 1);
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException("Remove on immutable ListIterator");
                    }

                    public void set(Object a)
                    {
                        throw new UnsupportedOperationException("Set on immutable ListIterator");
                    }

                    public void add(Object a)
                    {
                        throw new UnsupportedOperationException("Add on immutable ListIterator");
                    }

                    private Option pz;
                    final Option val$z;
                    final _cls12 this$1;

                    
                    {
                        this.this$1 = _cls12.this;
                        z = option;
                        super();
                        pz = z;
                    }
                }
;
            }

            final IterableW this$0;

            
            {
                this.this$0 = IterableW.this;
                super();
            }
        }
;
    }

    public Option toZipper()
    {
        return Zipper.fromStream(Stream.iterableStream(this));
    }

    private final Iterable i;
}
