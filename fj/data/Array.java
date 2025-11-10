// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array.java

package fj.data;

import fj.F;
import fj.F2;
import fj.Function;
import fj.P;
import fj.P1;
import fj.P2;
import fj.Unit;
import fj.function.Effect1;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Referenced classes of package fj.data:
//            Option, Either, List, Stream

public final class Array
    implements Iterable
{
    public final class ImmutableProjection
        implements Iterable
    {

        public Iterator iterator()
        {
            return a.iterator();
        }

        public Object get(int index)
        {
            return a.get(index);
        }

        public int length()
        {
            return a.length();
        }

        public boolean isEmpty()
        {
            return a.isEmpty();
        }

        public boolean isNotEmpty()
        {
            return a.isNotEmpty();
        }

        public Option toOption()
        {
            return a.toOption();
        }

        public Either toEither(P1 x)
        {
            return a.toEither(x);
        }

        public List toList()
        {
            return a.toList();
        }

        public Stream toStream()
        {
            return a.toStream();
        }

        public Array map(F f)
        {
            return a.map(f);
        }

        public Array filter(F f)
        {
            return a.filter(f);
        }

        public Unit foreach(F f)
        {
            return a.foreach(f);
        }

        public Object foldRight(F f, Object b)
        {
            return a.foldRight(f, b);
        }

        public Object foldLeft(F f, Object b)
        {
            return a.foldLeft(f, b);
        }

        public Array bind(F f)
        {
            return a.bind(f);
        }

        public Array sequence(Array bs)
        {
            return a.sequence(bs);
        }

        public Array apply(Array lf)
        {
            return a.apply(lf);
        }

        public Array reverse()
        {
            return a.reverse();
        }

        public Array append(Array aas)
        {
            return a.append(aas);
        }

        public Collection toCollection()
        {
            return a.toCollection();
        }

        private final Array a;
        final Array this$0;

        private ImmutableProjection(Array a)
        {
            this.this$0 = Array.this;
            super();
            this.a = a;
        }

    }


    private Array(Object a[])
    {
        this.a = a;
    }

    public Iterator iterator()
    {
        return toCollection().iterator();
    }

    public Object get(int index)
    {
        return a[index];
    }

    public Unit set(int index, Object a)
    {
        this.a[index] = a;
        return Unit.unit();
    }

    public int length()
    {
        return a.length;
    }

    public ImmutableProjection immutable()
    {
        return new ImmutableProjection(this);
    }

    public boolean isEmpty()
    {
        return a.length == 0;
    }

    public boolean isNotEmpty()
    {
        return a.length != 0;
    }

    public Object[] array(Class c)
    {
        return copyOf(a, a.length, c);
    }

    public Object[] array()
    {
        return copyOf(a, a.length);
    }

    public Option toOption()
    {
        return a.length != 0 ? Option.some(a[0]) : Option.none();
    }

    public Either toEither(P1 x)
    {
        return a.length != 0 ? Either.right(a[0]) : Either.left(x._1());
    }

    public List toList()
    {
        List x = List.nil();
        for(int i = a.length - 1; i >= 0; i--)
            x = x.cons(a[i]);

        return x;
    }

    public Stream toStream()
    {
        return Stream.unfold(new F() {

            public Option f(Integer o)
            {
                return a.length <= o.intValue() ? Option.none() : Option.some(P.p(a[o.intValue()], Integer.valueOf(o.intValue() + 1)));
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Array this$0;

            
            {
                this.this$0 = Array.this;
                super();
            }
        }
, Integer.valueOf(0));
    }

    public Array map(F f)
    {
        Object bs[] = new Object[a.length];
        for(int i = 0; i < a.length; i++)
            bs[i] = f.f(a[i]);

        return new Array(bs);
    }

    public Array filter(F f)
    {
        List x = List.nil();
        for(int i = a.length - 1; i >= 0; i--)
            if(((Boolean)f.f(a[i])).booleanValue())
                x = x.cons(a[i]);

        return x.toArray();
    }

    public Unit foreach(F f)
    {
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object x = aobj[j];
            f.f(x);
        }

        return Unit.unit();
    }

    public void foreachDoEffect(Effect1 f)
    {
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object x = aobj[j];
            f.f(x);
        }

    }

    public Object foldRight(F f, Object b)
    {
        Object x = b;
        for(int i = a.length - 1; i >= 0; i--)
            x = ((F)f.f(a[i])).f(x);

        return x;
    }

    public Object foldRight(F2 f, Object b)
    {
        return foldRight(Function.curry(f), b);
    }

    public Object foldLeft(F f, Object b)
    {
        Object x = b;
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object aa = aobj[j];
            x = ((F)f.f(x)).f(aa);
        }

        return x;
    }

    public Object foldLeft(F2 f, Object b)
    {
        return foldLeft(Function.curry(f), b);
    }

    public Array scanLeft(F f, Object b)
    {
        Object bs[] = new Object[a.length];
        Object x = b;
        for(int i = 0; i < a.length; i++)
        {
            x = ((F)f.f(x)).f(a[i]);
            bs[i] = x;
        }

        return new Array(bs);
    }

    public Array scanLeft(F2 f, Object b)
    {
        return scanLeft(Function.curry(f), b);
    }

    public Array scanLeft1(F f)
    {
        Object bs[] = new Object[a.length];
        Object x = get(0);
        bs[0] = x;
        for(int i = 1; i < a.length; i++)
        {
            x = ((F)f.f(x)).f(a[i]);
            bs[i] = x;
        }

        return new Array(bs);
    }

    public Array scanLeft1(F2 f)
    {
        return scanLeft1(Function.curry(f));
    }

    public Array scanRight(F f, Object b)
    {
        Object bs[] = new Object[a.length];
        Object x = b;
        for(int i = a.length - 1; i >= 0; i--)
        {
            x = ((F)f.f(a[i])).f(x);
            bs[i] = x;
        }

        return new Array(bs);
    }

    public Array scanRight(F2 f, Object b)
    {
        return scanRight(Function.curry(f), b);
    }

    public Array scanRight1(F f)
    {
        Object bs[] = new Object[a.length];
        Object x = get(length() - 1);
        bs[length() - 1] = x;
        for(int i = a.length - 2; i >= 0; i--)
        {
            x = ((F)f.f(a[i])).f(x);
            bs[i] = x;
        }

        return new Array(bs);
    }

    public Array scanRight1(F2 f)
    {
        return scanRight1(Function.curry(f));
    }

    public Array bind(F f)
    {
        List x = List.nil();
        int len = 0;
        for(int i = a.length - 1; i >= 0; i--)
        {
            Array bs = (Array)f.f(a[i]);
            len += bs.length();
            x = x.cons(bs);
        }

        final Object bs[] = new Object[len];
        x.foreach(new F() {

            public Unit f(Array x)
            {
                System.arraycopy(((Object) (x.a)), 0, ((Object) (bs)), i, x.a.length);
                i = i + x.a.length;
                return Unit.unit();
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            private int i;
            final Object val$bs[];
            final Array this$0;

            
            {
                this.this$0 = Array.this;
                bs = aobj;
                super();
            }
        }
);
        return new Array(bs);
    }

    public Array sequence(Array bs)
    {
        F c = Function.constant(bs);
        return bind(c);
    }

    public Array bind(Array sb, F f)
    {
        return sb.apply(map(f));
    }

    public Array bind(Array sb, F2 f)
    {
        return bind(sb, Function.curry(f));
    }

    public Array apply(Array lf)
    {
        return lf.bind(new F() {

            public Array f(final F f)
            {
                return map(new F() {

                    public Object f(Object a)
                    {
                        return f.f(a);
                    }

                    final F val$f;
                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        f = f1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Array this$0;

            
            {
                this.this$0 = Array.this;
                super();
            }
        }
);
    }

    public Array reverse()
    {
        Object x[] = new Object[a.length];
        for(int i = 0; i < a.length; i++)
            x[a.length - 1 - i] = a[i];

        return new Array(x);
    }

    public Array append(Array aas)
    {
        Object x[] = new Object[a.length + aas.a.length];
        System.arraycopy(((Object) (a)), 0, ((Object) (x)), 0, a.length);
        System.arraycopy(((Object) (aas.a)), 0, ((Object) (x)), a.length, aas.a.length);
        return new Array(x);
    }

    public static Array empty()
    {
        return new Array(new Object[0]);
    }

    public static transient Array array(Object a[])
    {
        return new Array(a);
    }

    static Array mkArray(Object a[])
    {
        return new Array(a);
    }

    public static Array single(Object a)
    {
        return new Array(new Object[] {
            a
        });
    }

    public static F wrap()
    {
        return new F() {

            public Array f(Object as[])
            {
                return Array.array(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Object[])obj);
            }

        }
;
    }

    public static F map()
    {
        return Function.curry(new F2() {

            public Array f(F abf, Array array)
            {
                return array.map(abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Array)obj1);
            }

        }
);
    }

    public static Array join(Array o)
    {
        F id = Function.identity();
        return o.bind(id);
    }

    public static F join()
    {
        return new F() {

            public Array f(Array as)
            {
                return Array.join(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

        }
;
    }

    public boolean forall(F f)
    {
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object x = aobj[j];
            if(!((Boolean)f.f(x)).booleanValue())
                return false;
        }

        return true;
    }

    public boolean exists(F f)
    {
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object x = aobj[j];
            if(((Boolean)f.f(x)).booleanValue())
                return true;
        }

        return false;
    }

    public Option find(F f)
    {
        Object aobj[] = a;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object x = aobj[j];
            if(((Boolean)f.f(x)).booleanValue())
                return Option.some(x);
        }

        return Option.none();
    }

    public static Array range(int from, int to)
    {
        if(from >= to)
            return empty();
        Array a = new Array(new Integer[to - from]);
        for(int i = from; i < to; i++)
            a.set(i - from, Integer.valueOf(i));

        return a;
    }

    public Array zipWith(Array bs, F f)
    {
        int len = Math.min(a.length, bs.length());
        Array x = new Array(new Object[len]);
        for(int i = 0; i < len; i++)
            x.set(i, ((F)f.f(get(i))).f(bs.get(i)));

        return x;
    }

    public Array zipWith(Array bs, F2 f)
    {
        return zipWith(bs, Function.curry(f));
    }

    public Array zip(Array bs)
    {
        F __2 = P.p2();
        return zipWith(bs, __2);
    }

    public Array zipIndex()
    {
        return zipWith(range(0, length()), new F() {

            public F f(final Object a)
            {
                return new F() {

                    public P2 f(Integer i)
                    {
                        return P.p(a, i);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Integer)obj);
                    }

                    final Object val$a;
                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        a = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Array this$0;

            
            {
                this.this$0 = Array.this;
                super();
            }
        }
);
    }

    public Collection toCollection()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return i < a.length;
                    }

                    public Object next()
                    {
                        if(i >= a.length)
                        {
                            throw new NoSuchElementException();
                        } else
                        {
                            Object aa = a[i];
                            i++;
                            return aa;
                        }
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    private int i;
                    final _cls8 this$1;

                    
                    {
                        this.this$1 = _cls8.this;
                        super();
                    }
                }
;
            }

            public int size()
            {
                return a.length;
            }

            final Array this$0;

            
            {
                this.this$0 = Array.this;
                super();
            }
        }
;
    }

    public static Array iterableArray(Iterable i)
    {
        return List.iterableList(i).toArray();
    }

    public static P2 unzip(Array xs)
    {
        int len = xs.length();
        Array aa = new Array(new Object[len]);
        Array ab = new Array(new Object[len]);
        for(int i = len - 1; i >= 0; i--)
        {
            P2 p = (P2)xs.get(i);
            aa.set(i, p._1());
            ab.set(i, p._2());
        }

        return P.p(aa, ab);
    }

    public static Object[] copyOf(Object a[], int len, Class newType)
    {
        Object copy[] = newType != [Ljava/lang/Object; ? (Object[])(Object[])java.lang.reflect.Array.newInstance(newType.getComponentType(), len) : (Object[])new Object[len];
        System.arraycopy(((Object) (a)), 0, ((Object) (copy)), 0, Math.min(a.length, len));
        return copy;
    }

    public static Object[] copyOf(Object a[], int len)
    {
        return (Object[])copyOf(a, len, ((Object) (a)).getClass());
    }

    public static char[] copyOfRange(char a[], int from, int to)
    {
        int len = to - from;
        if(len < 0)
        {
            throw new IllegalArgumentException((new StringBuilder()).append(from).append(" > ").append(to).toString());
        } else
        {
            char copy[] = new char[len];
            System.arraycopy(a, from, copy, 0, Math.min(a.length - from, len));
            return copy;
        }
    }

    private final Object a[];

}
