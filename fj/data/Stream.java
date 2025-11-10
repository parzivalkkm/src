// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Stream.java

package fj.data;

import fj.*;
import fj.control.parallel.Promise;
import fj.control.parallel.Strategy;
import fj.function.Booleans;
import fj.function.Effect1;
import java.lang.reflect.Array;
import java.util.*;

// Referenced classes of package fj.data:
//            Enumerator, Either, Option, List, 
//            Array, LazyString, Natural

public abstract class Stream
    implements Iterable
{
    private static final class Cons extends Stream
    {

        public Object head()
        {
            return head;
        }

        public P1 tail()
        {
            return tail;
        }

        private final Object head;
        private final P1 tail;

        Cons(Object head, P1 tail)
        {
            this.head = head;
            this.tail = tail.memo();
        }
    }

    private static final class Nil extends Stream
    {

        public Object head()
        {
            throw Bottom.error("head on empty stream");
        }

        public P1 tail()
        {
            throw Bottom.error("tail on empty stream");
        }

        private Nil()
        {
        }

    }


    private Stream()
    {
    }

    public final Iterator iterator()
    {
        return toCollection().iterator();
    }

    public abstract Object head();

    public abstract P1 tail();

    public final boolean isEmpty()
    {
        return this instanceof Nil;
    }

    public final boolean isNotEmpty()
    {
        return this instanceof Cons;
    }

    public final Object stream(Object nil, F cons)
    {
        return isEmpty() ? nil : ((F)cons.f(head())).f(tail());
    }

    public final Object foldRight(final F f, final Object b)
    {
        return isEmpty() ? b : ((F)f.f(head())).f(new P1() {

            public Object _1()
            {
                return ((Stream)tail()._1()).foldRight(f, b);
            }

            final F val$f;
            final Object val$b;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                f = f1;
                b = obj;
                super();
            }
        }
);
    }

    public final Object foldRight(F2 f, Object b)
    {
        return foldRight(Function.curry(f), b);
    }

    public final Object foldRight1(F f, Object b)
    {
        return foldRight(Function.compose((F)Function.andThen().f(P1.__1()), f), b);
    }

    public final Object foldRight1(F2 f, Object b)
    {
        return foldRight1(Function.curry(f), b);
    }

    public final Object foldLeft(F f, Object b)
    {
        Object x = b;
        for(Stream xs = this; !xs.isEmpty(); xs = (Stream)xs.tail()._1())
            x = ((F)f.f(x)).f(xs.head());

        return x;
    }

    public final Object foldLeft(F2 f, Object b)
    {
        return foldLeft(Function.curry(f), b);
    }

    public final Object foldLeft1(F2 f)
    {
        return foldLeft1(Function.curry(f));
    }

    public final Object foldLeft1(F f)
    {
        if(isEmpty())
            throw Bottom.error("Undefined: foldLeft1 on empty list");
        else
            return ((Stream)tail()._1()).foldLeft(f, head());
    }

    public final Object orHead(P1 a)
    {
        return isEmpty() ? a._1() : head();
    }

    public final P1 orTail(P1 as)
    {
        return isEmpty() ? as : tail();
    }

    public final Stream intersperse(final Object a)
    {
        return isEmpty() ? this : cons(head(), new P1() {

            public Stream _1()
            {
                return prefix(a, (Stream)tail()._1());
            }

            public Stream prefix(Object x, Stream xs)
            {
                return xs.isEmpty() ? xs : Stream.cons(x, P.p(Stream.cons(xs.head(), xs. new P1() {

                    public Stream _1()
                    {
                        return prefix(a, (Stream)xs.tail()._1());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final Stream val$xs;
                    final _cls2 this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
)));
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Object val$a;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                a = obj;
                super();
            }
        }
);
    }

    public final Stream map(final F f)
    {
        return isEmpty() ? nil() : cons(f.f(head()), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).map(f);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final F val$f;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                f = f1;
                super();
            }
        }
);
    }

    public static F map_()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public Stream f(Stream as)
                    {
                        return as.map(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final F val$f;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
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

    public final Unit foreach(F f)
    {
        for(Stream xs = this; xs.isNotEmpty(); xs = (Stream)xs.tail()._1())
            f.f(xs.head());

        return Unit.unit();
    }

    public final void foreachDoEffect(Effect1 f)
    {
        for(Stream xs = this; xs.isNotEmpty(); xs = (Stream)xs.tail()._1())
            f.f(xs.head());

    }

    public final Stream filter(final F f)
    {
        final Stream as = dropWhile(Booleans.not(f));
        return as.isNotEmpty() ? cons(as.head(), new P1() {

            public Stream _1()
            {
                return ((Stream)as.tail()._1()).filter(f);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$as;
            final F val$f;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                as = stream1;
                f = f1;
                super();
            }
        }
) : as;
    }

    public final Stream append(final Stream as)
    {
        return isEmpty() ? as : cons(head(), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).append(as);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$as;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                as = stream1;
                super();
            }
        }
);
    }

    public final Stream append(final P1 as)
    {
        return isEmpty() ? (Stream)as._1() : cons(head(), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).append(as);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final P1 val$as;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                as = p1;
                super();
            }
        }
);
    }

    public final Stream minus(Equal eq, Stream xs)
    {
        return removeAll(Function.compose(Monoid.disjunctionMonoid.sumLeftS(), xs.mapM(Function.curry(eq.eq()))));
    }

    public final Stream removeAll(F f)
    {
        return filter(Function.compose(Booleans.not, f));
    }

    public static F sequence_(Stream fs)
    {
        return (F)fs.foldRight(new F2() {

            public F f(F baf, P1 p1)
            {
                return Function.bind(baf, (F)p1._1(), Function.curry(new F2() {

                    public Stream f(Object a, Stream stream)
                    {
                        return Stream.cons(a, P.p(stream));
                    }

                    public volatile Object f(Object obj, Object obj1)
                    {
                        return f(obj, (Stream)obj1);
                    }

                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
                        super();
                    }
                }
));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (P1)obj1);
            }

        }
, Function.constant(nil()));
    }

    public final F mapM(F f)
    {
        return sequence_(map(f));
    }

    public final Stream bind(F f)
    {
        return ((Stream)map(f).foldLeft(new F2() {

            public Stream f(Stream accumulator, Stream element)
            {
                Stream result = accumulator;
                for(Iterator iterator1 = element.iterator(); iterator1.hasNext();)
                {
                    Object single = iterator1.next();
                    result = result.cons(single);
                }

                return result;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Stream)obj, (Stream)obj1);
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
, nil())).reverse();
    }

    public final Stream bind(Stream sb, F f)
    {
        return sb.apply(map(f));
    }

    public final Stream bind(Stream sb, F2 f)
    {
        return bind(sb, Function.curry(f));
    }

    public final Stream bind(Stream sb, Stream sc, F f)
    {
        return sc.apply(bind(sb, f));
    }

    public final Stream bind(Stream sb, Stream sc, Stream sd, F f)
    {
        return sd.apply(bind(sb, sc, f));
    }

    public final Stream bind(Stream sb, Stream sc, Stream sd, Stream se, F f)
    {
        return se.apply(bind(sb, sc, sd, f));
    }

    public final Stream bind(Stream sb, Stream sc, Stream sd, Stream se, Stream sf, F f)
    {
        return sf.apply(bind(sb, sc, sd, se, f));
    }

    public final Stream bind(Stream sb, Stream sc, Stream sd, Stream se, Stream sf, Stream sg, F f)
    {
        return sg.apply(bind(sb, sc, sd, se, sf, f));
    }

    public final Stream bind(Stream sb, Stream sc, Stream sd, Stream se, Stream sf, Stream sg, Stream sh, 
            F f)
    {
        return sh.apply(bind(sb, sc, sd, se, sf, sg, f));
    }

    public final Stream sequence(Stream bs)
    {
        F c = Function.constant(bs);
        return bind(c);
    }

    public final Stream apply(Stream sf)
    {
        return sf.bind(new F() {

            public Stream f(final F f)
            {
                return map(new F() {

                    public Object f(Object a)
                    {
                        return f.f(a);
                    }

                    final F val$f;
                    final _cls10 this$1;

                    
                    {
                        this.this$1 = _cls10.this;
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

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public final Stream interleave(final Stream as)
    {
        return isEmpty() ? as : as.isEmpty() ? this : cons(head(), new P1() {

            public Stream _1()
            {
                return as.interleave((Stream)tail()._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$as;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                as = stream1;
                super();
            }
        }
);
    }

    public final Stream sort(Ord o)
    {
        return mergesort(o, map((F)Function.flip(cons()).f(P.p(nil()))));
    }

    private static Stream mergesort(Ord o, Stream s)
    {
        if(s.isEmpty())
            return nil();
        Stream xss;
        for(xss = s; ((Stream)xss.tail()._1()).isNotEmpty(); xss = mergePairs(o, xss));
        return (Stream)xss.head();
    }

    private static Stream mergePairs(Ord o, Stream s)
    {
        if(s.isEmpty() || ((Stream)s.tail()._1()).isEmpty())
        {
            return s;
        } else
        {
            Stream t = (Stream)s.tail()._1();
            return cons(merge(o, (Stream)s.head(), (Stream)t.head()), new P1(o, t) {

                public Stream _1()
                {
                    return Stream.mergePairs(o, (Stream)t.tail()._1());
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final Ord val$o;
                final Stream val$t;

            
            {
                o = ord;
                t = stream1;
                super();
            }
            }
);
        }
    }

    private static Stream merge(Ord o, Stream xs, Stream ys)
    {
        if(xs.isEmpty())
            return ys;
        if(ys.isEmpty())
            return xs;
        Object x = xs.head();
        Object y = ys.head();
        if(o.isGreaterThan(x, y))
            return cons(y, new P1(o, xs, ys) {

                public Stream _1()
                {
                    return Stream.merge(o, xs, (Stream)ys.tail()._1());
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final Ord val$o;
                final Stream val$xs;
                final Stream val$ys;

            
            {
                o = ord;
                xs = stream1;
                ys = stream2;
                super();
            }
            }
);
        else
            return cons(x, new P1(o, xs, ys) {

                public Stream _1()
                {
                    return Stream.merge(o, (Stream)xs.tail()._1(), ys);
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final Ord val$o;
                final Stream val$xs;
                final Stream val$ys;

            
            {
                o = ord;
                xs = stream1;
                ys = stream2;
                super();
            }
            }
);
    }

    public final Stream sort(Ord o, Strategy s)
    {
        return (Stream)qs(o, s).claim();
    }

    private Promise qs(Ord o, Strategy s)
    {
        if(isEmpty())
        {
            return Promise.promise(s, P.p(this));
        } else
        {
            F id = Function.identity();
            Object x = head();
            P1 xs = tail();
            Promise left = Promise.join(s, xs.map(flt(o, s, x, id)));
            Promise right = (Promise)xs.map(flt(o, s, x, Booleans.not))._1();
            Monoid m = Monoid.streamMonoid();
            return right.fmap(m.sum(single(x))).apply(left.fmap(m.sum()));
        }
    }

    private static F qs_(Ord o, Strategy s)
    {
        return new F(o, s) {

            public Promise f(Stream xs)
            {
                return xs.qs(o, s);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Ord val$o;
            final Strategy val$s;

            
            {
                o = ord;
                s = strategy;
                super();
            }
        }
;
    }

    private static F flt(Ord o, Strategy s, Object x, F f)
    {
        F filter = filter();
        F lt = o.isLessThan(x);
        return Function.compose(qs_(o, s), (F)filter.f(Function.compose(f, lt)));
    }

    public final Collection toCollection()
    {
        return new AbstractCollection() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return xs.isNotEmpty();
                    }

                    public Object next()
                    {
                        if(xs.isEmpty())
                        {
                            throw new NoSuchElementException();
                        } else
                        {
                            Object a = xs.head();
                            xs = (Stream)xs.tail()._1();
                            return a;
                        }
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    private Stream xs;
                    final _cls16 this$1;

                    
                    {
                        this.this$1 = _cls16.this;
                        super();
                        xs = _fld0;
                    }
                }
;
            }

            public int size()
            {
                return length();
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
;
    }

    public static Stream range(int from, long to)
    {
        return (long)from < to ? cons(Integer.valueOf(from), new P1(from, to) {

            public Stream _1()
            {
                return Stream.range(from + 1, to);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final int val$from;
            final long val$to;

            
            {
                from = i;
                to = l;
                super();
            }
        }
) : nil();
    }

    public static transient Stream stream(Object as[])
    {
        return as.length != 0 ? unfold(P2.tuple(new F2() {

            public Option f(Object as[], Integer i)
            {
                return i.intValue() < as.length ? Option.some(P.p(as[i.intValue()], P.p(((Object) (as)), Integer.valueOf(i.intValue() + 1)))) : Option.none();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Object[])obj, (Integer)obj1);
            }

        }
), P.p(((Object) (as)), Integer.valueOf(0))) : nil();
    }

    public static Stream forever(Enumerator e, Object from)
    {
        return forever(e, from, 1L);
    }

    public static Stream forever(Enumerator e, Object from, long step)
    {
        return cons(from, new P1(e, from, step) {

            public Stream _1()
            {
                return (Stream)e.plus(from, step).map(new F() {

                    public Stream f(Object a)
                    {
                        return Stream.forever(e, a, step);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls19 this$0;

                    
                    {
                        this.this$0 = _cls19.this;
                        super();
                    }
                }
).orSome(Stream.nil());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Enumerator val$e;
            final Object val$from;
            final long val$step;

            
            {
                e = enumerator;
                from = obj;
                step = l;
                super();
            }
        }
);
    }

    public static Stream range(Enumerator e, Object from, Object to)
    {
        return range(e, from, to, 1L);
    }

    public static Stream range(Enumerator e, Object from, Object to, long step)
    {
        Ordering o = e.order().compare(from, to);
        return o != Ordering.EQ && (step <= 0L || o != Ordering.GT) && (step >= 0L || o != Ordering.LT) ? cons(from, new P1(e, from, step, o, to) {

            public Stream _1()
            {
                return Stream.join(e.plus(from, step).filter(new F() {

                    public Boolean f(Object a)
                    {
                        return Boolean.valueOf(o != Ordering.LT ? !e.order().isGreaterThan(to, a) : !e.order().isLessThan(to, a));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        super();
                    }
                }
).map(new F() {

                    public Stream f(Object a)
                    {
                        return Stream.range(e, a, to, step);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        super();
                    }
                }
).toStream());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Enumerator val$e;
            final Object val$from;
            final long val$step;
            final Ordering val$o;
            final Object val$to;

            
            {
                e = enumerator;
                from = obj;
                step = l;
                o = ordering;
                to = obj1;
                super();
            }
        }
) : single(from);
    }

    public static Stream range(int from)
    {
        return cons(Integer.valueOf(from), new P1(from) {

            public Stream _1()
            {
                return Stream.range(from + 1);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final int val$from;

            
            {
                from = i;
                super();
            }
        }
);
    }

    public static F filter()
    {
        return Function.curry(new F2() {

            public Stream f(F f, Stream as)
            {
                return as.filter(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Stream)obj1);
            }

        }
);
    }

    public final Stream zapp(final Stream fs)
    {
        return !fs.isEmpty() && !isEmpty() ? cons(((F)fs.head()).f(head()), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).zapp((Stream)fs.tail()._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$fs;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                fs = stream1;
                super();
            }
        }
) : nil();
    }

    public final Stream zipWith(Stream bs, F f)
    {
        return bs.zapp(zapp(repeat(f)));
    }

    public final Stream zipWith(Stream bs, F2 f)
    {
        return zipWith(bs, Function.curry(f));
    }

    public final F zipWith(final F f)
    {
        return new F() {

            public Stream f(Stream stream)
            {
                return zipWith(stream, f);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final F val$f;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                f = f1;
                super();
            }
        }
;
    }

    public final Stream zip(Stream bs)
    {
        F __2 = P.p2();
        return zipWith(bs, __2);
    }

    public final Stream zipIndex()
    {
        return zipWith(range(0), new F2() {

            public P2 f(Object a, Integer i)
            {
                return P.p(a, i);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Integer)obj1);
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public final Either toEither(P1 x)
    {
        return isEmpty() ? Either.left(x._1()) : Either.right(head());
    }

    public final Option toOption()
    {
        return isEmpty() ? Option.none() : Option.some(head());
    }

    public final List toList()
    {
        List as = List.nil();
        for(Stream x = this; !x.isEmpty(); x = (Stream)x.tail()._1())
            as = as.snoc(x.head());

        return as;
    }

    public final fj.data.Array toArray()
    {
        int l = length();
        Object a[] = new Object[l];
        Stream x = this;
        for(int i = 0; i < l; i++)
        {
            a[i] = x.head();
            x = (Stream)x.tail()._1();
        }

        return Array.mkArray(a);
    }

    public final fj.data.Array toArray(Class c)
    {
        Object a[] = (Object[])(Object[])Array.newInstance(c.getComponentType(), length());
        int i = 0;
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Object x = iterator1.next();
            a[i] = x;
            i++;
        }

        return Array.array(a);
    }

    public final Object[] array(Class c)
    {
        return toArray(c).array(c);
    }

    public final Stream cons(Object a)
    {
        return new Cons(a, new P1() {

            public Stream _1()
            {
                return Stream.this;
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public static String asString(Stream cs)
    {
        return LazyString.fromStream(cs).toString();
    }

    public static Stream fromString(String s)
    {
        return LazyString.str(s).toStream();
    }

    public final Stream snoc(Object a)
    {
        return snoc(P.p(a));
    }

    public final Stream snoc(final P1 a)
    {
        return append(new P1() {

            public Stream _1()
            {
                return Stream.single(a._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final P1 val$a;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                a = p1;
                super();
            }
        }
);
    }

    public final Stream take(final int n)
    {
        return n > 0 && !isEmpty() ? cons(head(), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).take(n - 1);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final int val$n;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                n = i;
                super();
            }
        }
) : nil();
    }

    public final Stream drop(int i)
    {
        int c = 0;
        Stream xs;
        for(xs = this; xs.isNotEmpty() && c < i; xs = (Stream)xs.tail()._1())
            c++;

        return xs;
    }

    public final Stream takeWhile(final F f)
    {
        return isEmpty() ? this : ((Boolean)f.f(head())).booleanValue() ? cons(head(), new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).takeWhile(f);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final F val$f;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                f = f1;
                super();
            }
        }
) : nil();
    }

    public final Stream dropWhile(F f)
    {
        Stream as;
        for(as = this; !as.isEmpty() && ((Boolean)f.f(as.head())).booleanValue(); as = (Stream)as.tail()._1());
        return as;
    }

    public final P2 span(final F p)
    {
        if(isEmpty())
            return P.p(this, this);
        if(((Boolean)p.f(head())).booleanValue())
        {
            final P1 yszs = new P1() {

                public P2 _1()
                {
                    return ((Stream)tail()._1()).span(p);
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final F val$p;
                final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                p = f;
                super();
            }
            }
;
            return new P2() {

                public Stream _1()
                {
                    return Stream.cons(head(), yszs.map(P2.__1()));
                }

                public Stream _2()
                {
                    return (Stream)((P2)yszs._1())._2();
                }

                public volatile Object _2()
                {
                    return _2();
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final P1 val$yszs;
                final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                yszs = p1;
                super();
            }
            }
;
        } else
        {
            return P.p(nil(), this);
        }
    }

    public final Stream replace(final F p, final Object a)
    {
        if(isEmpty())
        {
            return nil();
        } else
        {
            final P2 s = span(p);
            return ((Stream)s._1()).append(cons(a, new P1() {

                public Stream _1()
                {
                    return ((Stream)((Stream)s._2()).tail()._1()).replace(p, a);
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final P2 val$s;
                final F val$p;
                final Object val$a;
                final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                s = p2;
                p = f;
                a = obj;
                super();
            }
            }
));
        }
    }

    public final P2 split(F p)
    {
        return span(Function.compose(Booleans.not, p));
    }

    public final Stream reverse()
    {
        return (Stream)foldLeft(new F() {

            public F f(Stream as)
            {
                return as. new F() {

                    public Stream f(Object a)
                    {
                        return Stream.cons(a, new P1() {

                            public Stream _1()
                            {
                                return as;
                            }

                            public volatile Object _1()
                            {
                                return _1();
                            }

                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            super();
                        }
                        }
);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Stream val$as;
                    final _cls33 this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
, nil());
    }

    public final Object last()
    {
        return reverse().head();
    }

    public final int length()
    {
        Stream xs = this;
        int i;
        for(i = 0; !xs.isEmpty(); i++)
            xs = (Stream)xs.tail()._1();

        return i;
    }

    public final Object index(int i)
    {
        if(i < 0)
            throw Bottom.error((new StringBuilder()).append("index ").append(i).append(" out of range on stream").toString());
        Stream xs = this;
        for(int c = 0; c < i; c++)
        {
            if(xs.isEmpty())
                throw Bottom.error((new StringBuilder()).append("index ").append(i).append(" out of range on stream").toString());
            xs = (Stream)xs.tail()._1();
        }

        if(xs.isEmpty())
            throw Bottom.error((new StringBuilder()).append("index ").append(i).append(" out of range on stream").toString());
        else
            return xs.head();
    }

    public final boolean forall(F f)
    {
        return isEmpty() || ((Boolean)f.f(head())).booleanValue() && ((Stream)tail()._1()).forall(f);
    }

    public final boolean exists(F f)
    {
        return dropWhile(Booleans.not(f)).isNotEmpty();
    }

    public final Option find(F f)
    {
        for(Stream as = this; as.isNotEmpty(); as = (Stream)as.tail()._1())
            if(((Boolean)f.f(as.head())).booleanValue())
                return Option.some(as.head());

        return Option.none();
    }

    public final Stream cobind(F k)
    {
        return substreams().map(k);
    }

    public final Stream tails()
    {
        return isEmpty() ? nil() : cons(this, new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).tails();
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public final Stream inits()
    {
        Stream nil = cons(nil(), new P1() {

            public Stream _1()
            {
                return Stream.nil();
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
        return isEmpty() ? nil : nil.append(new P1() {

            public Stream _1()
            {
                return ((Stream)tail()._1()).inits().map((F)Stream.cons_().f(head()));
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public final Stream substreams()
    {
        return tails().bind(new F() {

            public Stream f(Stream stream)
            {
                return stream.inits();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
);
    }

    public final Option indexOf(final F p)
    {
        return zipIndex().find(new F() {

            public Boolean f(P2 p2)
            {
                return (Boolean)p.f(p2._1());
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$p;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                p = f1;
                super();
            }
        }
).map(P2.__2());
    }

    public final Stream sequenceW(final Stream fs)
    {
        return fs.isEmpty() ? nil() : cons(((F)fs.head()).f(this), new P1() {

            public Stream _1()
            {
                return sequenceW((Stream)fs.tail()._1());
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Stream val$fs;
            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                fs = stream1;
                super();
            }
        }
);
    }

    public final F toFunction()
    {
        return new F() {

            public Object f(Integer i)
            {
                return index(i.intValue());
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final Stream this$0;

            
            {
                this.this$0 = Stream.this;
                super();
            }
        }
;
    }

    public static Stream fromFunction(F f)
    {
        return fromFunction(Enumerator.naturalEnumerator, f, Natural.ZERO);
    }

    public static Stream fromFunction(Enumerator e, F f, Object i)
    {
        return cons(f.f(i), new P1(e, i, f) {

            public Stream _1()
            {
                Option s = e.successor(i);
                return s.isSome() ? Stream.fromFunction(e, f, s.some()) : Stream.nil();
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Enumerator val$e;
            final Object val$i;
            final F val$f;

            
            {
                e = enumerator;
                i = obj;
                f = f1;
                super();
            }
        }
);
    }

    public static P2 unzip(Stream xs)
    {
        return (P2)xs.foldRight(new F2() {

            public P2 f(P2 p, P1 ps)
            {
                P2 pp = (P2)ps._1();
                return P.p(Stream.cons(p._1(), P.p(pp._1())), Stream.cons(p._2(), P.p(pp._2())));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P2)obj, (P1)obj1);
            }

        }
, P.p(nil(), nil()));
    }

    public static F zipWith()
    {
        return Function.curry(new F3() {

            public Stream f(Stream as, Stream bs, F f)
            {
                return as.zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((Stream)obj, (Stream)obj1, (F)obj2);
            }

        }
);
    }

    public static F cons()
    {
        return new F() {

            public F f(final Object a)
            {
                return new F() {

                    public Stream f(P1 list)
                    {
                        return Stream.cons(a, list);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P1)obj);
                    }

                    final Object val$a;
                    final _cls44 this$0;

                    
                    {
                        this.this$0 = _cls44.this;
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

        }
;
    }

    public static F cons_()
    {
        return Function.curry(new F2() {

            public Stream f(Object a, Stream as)
            {
                return as.cons(a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Stream)obj1);
            }

        }
);
    }

    public static Stream nil()
    {
        return new Nil();
    }

    public static P1 nil_()
    {
        return new P1() {

            public Stream _1()
            {
                return new Nil();
            }

            public volatile Object _1()
            {
                return _1();
            }

        }
;
    }

    public static F isEmpty_()
    {
        return new F() {

            public Boolean f(Stream as)
            {
                return Boolean.valueOf(as.isEmpty());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static F isNotEmpty_()
    {
        return new F() {

            public Boolean f(Stream as)
            {
                return Boolean.valueOf(as.isNotEmpty());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static Stream single(Object a)
    {
        return cons(a, new P1() {

            public Stream _1()
            {
                return Stream.nil();
            }

            public volatile Object _1()
            {
                return _1();
            }

        }
);
    }

    public static F single()
    {
        return new F() {

            public Stream f(Object a)
            {
                return Stream.single(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Stream cons(Object head, P1 tail)
    {
        return new Cons(head, tail);
    }

    public static Stream join(Stream o)
    {
        return (Stream)Monoid.streamMonoid().sumRight(o);
    }

    public static F join()
    {
        return new F() {

            public Stream f(Stream as)
            {
                return Stream.join(as);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
;
    }

    public static Stream unfold(F f, Object b)
    {
        Option o = (Option)f.f(b);
        if(o.isNone())
        {
            return nil();
        } else
        {
            P2 p = (P2)o.some();
            return cons(p._1(), new P1(f, p) {

                public Stream _1()
                {
                    return Stream.unfold(f, p._2());
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final F val$f;
                final P2 val$p;

            
            {
                f = f1;
                p = p2;
                super();
            }
            }
);
        }
    }

    public static Stream iterateWhile(F f, F p, Object a)
    {
        return unfold(new F(p, f) {

            public Option f(final Object o)
            {
                return Option.iif(new F() {

                    public Boolean f(P2 p2)
                    {
                        return (Boolean)p.f(o);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((P2)obj);
                    }

                    final Object val$o;
                    final _cls53 this$0;

                    
                    {
                        this.this$0 = _cls53.this;
                        o = obj;
                        super();
                    }
                }
, P.p(o, f.f(o)));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$p;
            final F val$f;

            
            {
                p = f1;
                f = f2;
                super();
            }
        }
, a);
    }

    public static Stream iterableStream(Iterable i)
    {
        final class _cls1Util
        {

            public Stream iteratorStream(final Iterator i)
            {
                if(i.hasNext())
                {
                    Object a = i.next();
                    return Stream.cons(a, new P1() {

                        public Stream _1()
                        {
                            return iteratorStream(i);
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Iterator val$i;
                        final _cls1Util this$0;

                    
                    {
                        this.this$0 = _cls1Util.this;
                        i = iterator1;
                        super();
                    }
                    }
);
                } else
                {
                    return Stream.nil();
                }
            }

            _cls1Util()
            {
            }
        }

        return (new _cls1Util()).iteratorStream(i.iterator());
    }

    public static Stream repeat(Object a)
    {
        return cons(a, new P1(a) {

            public Stream _1()
            {
                return Stream.repeat(a);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
);
    }

    public static Stream cycle(Stream as)
    {
        if(as.isEmpty())
            throw Bottom.error("cycle on empty list");
        else
            return as.append(new P1(as) {

                public Stream _1()
                {
                    return Stream.cycle(as);
                }

                public volatile Object _1()
                {
                    return _1();
                }

                final Stream val$as;

            
            {
                as = stream1;
                super();
            }
            }
);
    }

    public static Stream iterate(F f, Object a)
    {
        return cons(a, new P1(f, a) {

            public Stream _1()
            {
                return Stream.iterate(f, f.f(a));
            }

            public volatile Object _1()
            {
                return _1();
            }

            final F val$f;
            final Object val$a;

            
            {
                f = f1;
                a = obj;
                super();
            }
        }
);
    }

    public static F iterate()
    {
        return Function.curry(new F2() {

            public Stream f(F f, Object a)
            {
                return Stream.iterate(f, a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, obj1);
            }

        }
);
    }

    public static F bind_()
    {
        return Function.curry(new F2() {

            public Stream f(F f, Stream as)
            {
                return as.bind(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Stream)obj1);
            }

        }
);
    }

    public static F foldRight()
    {
        return Function.curry(new F3() {

            public Object f(F f, Object b, Stream as)
            {
                return as.foldRight(f, b);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((F)obj, obj1, (Stream)obj2);
            }

        }
);
    }




}
