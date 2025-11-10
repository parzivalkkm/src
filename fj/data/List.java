// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   List.java

package fj.data;

import fj.*;
import fj.control.Trampoline;
import fj.function.Booleans;
import fj.function.Effect1;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Array;
import java.util.*;

// Referenced classes of package fj.data:
//            Option, Either, Stream, Array, 
//            TreeMap

public abstract class List
    implements Iterable
{
    public static final class Buffer
        implements Iterable
    {

        public Iterator iterator()
        {
            return start.iterator();
        }

        public Buffer snoc(Object a)
        {
            if(exported)
                copy();
            Cons t = new Cons(a, List.nil());
            if(tail == null)
                start = t;
            else
                tail.tail(t);
            tail = t;
            return this;
        }

        public Buffer append(List as)
        {
            for(List xs = as; xs.isNotEmpty(); xs = xs.tail())
                snoc(xs.head());

            return this;
        }

        public List toList()
        {
            exported = !start.isEmpty();
            return start;
        }

        public Collection toCollection()
        {
            return start.toCollection();
        }

        public static Buffer empty()
        {
            return new Buffer();
        }

        public static Buffer fromList(List as)
        {
            Buffer b = new Buffer();
            for(List xs = as; xs.isNotEmpty(); xs = xs.tail())
                b.snoc(xs.head());

            return b;
        }

        public static Buffer iterableBuffer(Iterable i)
        {
            Buffer b = empty();
            Object a;
            for(Iterator iterator1 = i.iterator(); iterator1.hasNext(); b.snoc(a))
                a = iterator1.next();

            return b;
        }

        private void copy()
        {
            List s = start;
            Cons t = tail;
            start = List.nil();
            exported = false;
            for(; s != t; s = s.tail())
                snoc(s.head());

            if(t != null)
                snoc(t.head());
        }

        private List start;
        private Cons tail;
        private boolean exported;

        public Buffer()
        {
            start = List.nil();
        }
    }

    private static final class Cons extends List
    {

        public Object head()
        {
            return head;
        }

        public List tail()
        {
            return tail;
        }

        private void tail(List tail)
        {
            this.tail = tail;
        }

        private final Object head;
        private List tail;


        Cons(Object head, List tail)
        {
            this.head = head;
            this.tail = tail;
        }
    }

    private static final class Nil extends List
    {

        public Object head()
        {
            throw Bottom.error("head on empty list");
        }

        public List tail()
        {
            throw Bottom.error("tail on empty list");
        }

        private Nil()
        {
        }

    }


    private List()
    {
    }

    public final Iterator iterator()
    {
        return toCollection().iterator();
    }

    public abstract Object head();

    public abstract List tail();

    public final int length()
    {
        return ((Integer)foldLeft(new F() {

            public F f(final Integer i)
            {
                return new F() {

                    public Integer f(Object a)
                    {
                        return Integer.valueOf(i.intValue() + 1);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Integer val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = integer;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Integer)obj);
            }

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
, Integer.valueOf(0))).intValue();
    }

    public final boolean isEmpty()
    {
        return this instanceof Nil;
    }

    public final boolean isNotEmpty()
    {
        return this instanceof Cons;
    }

    public final Object list(Object nil, F cons)
    {
        return isEmpty() ? nil : ((F)cons.f(head())).f(tail());
    }

    public final Object orHead(P1 a)
    {
        return isEmpty() ? a._1() : head();
    }

    public final List orTail(P1 as)
    {
        return isEmpty() ? (List)as._1() : tail();
    }

    public final Option toOption()
    {
        return isEmpty() ? Option.none() : Option.some(head());
    }

    public final Either toEither(P1 x)
    {
        return isEmpty() ? Either.left(x._1()) : Either.right(head());
    }

    public final Stream toStream()
    {
        Stream nil = Stream.nil();
        return (Stream)foldRight(new F() {

            public F f(final Object a)
            {
                return new F() {

                    public Stream f(Stream as)
                    {
                        return as.cons(a);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Stream)obj);
                    }

                    final Object val$a;
                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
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

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
, nil);
    }

    public final fj.data.Array toArray()
    {
        Object a[] = new Object[length()];
        List x = this;
        for(int i = 0; i < length(); i++)
        {
            a[i] = x.head();
            x = x.tail();
        }

        return Array.mkArray(a);
    }

    public final fj.data.Array toArray(Class c)
    {
        Object a[] = (Object[])(Object[])Array.newInstance(c.getComponentType(), length());
        List x = this;
        for(int i = 0; i < length(); i++)
        {
            a[i] = x.head();
            x = x.tail();
        }

        return Array.array(a);
    }

    public final Object[] array(Class c)
    {
        return toArray(c).array(c);
    }

    public final List cons(Object a)
    {
        return new Cons(a, this);
    }

    public final List conss(Object a)
    {
        return new Cons(a, this);
    }

    public final List map(F f)
    {
        Buffer bs = Buffer.empty();
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
            bs.snoc(f.f(xs.head()));

        return bs.toList();
    }

    public final Unit foreach(F f)
    {
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
            f.f(xs.head());

        return Unit.unit();
    }

    public final void foreachDoEffect(Effect1 f)
    {
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
            f.f(xs.head());

    }

    public final List filter(F f)
    {
        Buffer b = Buffer.empty();
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
        {
            Object h = xs.head();
            if(((Boolean)f.f(h)).booleanValue())
                b.snoc(h);
        }

        return b.toList();
    }

    public final List removeAll(F f)
    {
        return filter(Function.compose(Booleans.not, f));
    }

    public final List delete(Object a, Equal e)
    {
        P2 p = span(Function.compose(Booleans.not, e.eq(a)));
        return ((List)p._2()).isEmpty() ? (List)p._1() : ((List)p._1()).append(((List)p._2()).tail());
    }

    public final List takeWhile(F f)
    {
        Buffer b = Buffer.empty();
        boolean taking = true;
        for(List xs = this; xs.isNotEmpty() && taking; xs = xs.tail())
        {
            Object h = xs.head();
            if(((Boolean)f.f(h)).booleanValue())
                b.snoc(h);
            else
                taking = false;
        }

        return b.toList();
    }

    public final List dropWhile(F f)
    {
        List xs;
        for(xs = this; xs.isNotEmpty() && ((Boolean)f.f(xs.head())).booleanValue(); xs = xs.tail());
        return xs;
    }

    public final P2 span(F p)
    {
        Buffer b = Buffer.empty();
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
            if(((Boolean)p.f(xs.head())).booleanValue())
                b.snoc(xs.head());
            else
                return P.p(b.toList(), xs);

        return P.p(b.toList(), nil());
    }

    public final P2 breakk(final F p)
    {
        return span(new F() {

            public Boolean f(Object a)
            {
                return Boolean.valueOf(!((Boolean)p.f(a)).booleanValue());
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$p;
            final List this$0;

            
            {
                this.this$0 = List.this;
                p = f1;
                super();
            }
        }
);
    }

    public final List group(Equal e)
    {
        if(isEmpty())
        {
            return nil();
        } else
        {
            P2 z = tail().span(e.eq(head()));
            return cons(((List)z._1()).cons(head()), ((List)z._2()).group(e));
        }
    }

    public final List bind(F f)
    {
        Buffer b = Buffer.empty();
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
            b.append((List)f.f(xs.head()));

        return b.toList();
    }

    public final List bind(List lb, F f)
    {
        return lb.apply(map(f));
    }

    public final List bind(List lb, F2 f)
    {
        return bind(lb, Function.curry(f));
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public List f(List as, List bs)
            {
                return as.bind(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public final List bind(List lb, List lc, F f)
    {
        return lc.apply(bind(lb, f));
    }

    public final List bind(List lb, List lc, List ld, F f)
    {
        return ld.apply(bind(lb, lc, f));
    }

    public final List bind(List lb, List lc, List ld, List le, F f)
    {
        return le.apply(bind(lb, lc, ld, f));
    }

    public final List bind(List lb, List lc, List ld, List le, List lf, F f)
    {
        return lf.apply(bind(lb, lc, ld, le, f));
    }

    public final List bind(List lb, List lc, List ld, List le, List lf, List lg, F f)
    {
        return lg.apply(bind(lb, lc, ld, le, lf, f));
    }

    public final List bind(List lb, List lc, List ld, List le, List lf, List lg, List lh, 
            F f)
    {
        return lh.apply(bind(lb, lc, ld, le, lf, lg, f));
    }

    public final List sequence(List bs)
    {
        F c = Function.constant(bs);
        return bind(c);
    }

    public final List apply(List lf)
    {
        return lf.bind(new F() {

            public List f(F f)
            {
                return map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
);
    }

    public final List append(List as)
    {
        return Buffer.fromList(this).append(as).toList();
    }

    public final Object foldRight(F f, Object b)
    {
        return isEmpty() ? b : ((F)f.f(head())).f(tail().foldRight(f, b));
    }

    public final Object foldRight(F2 f, Object b)
    {
        return foldRight(Function.curry(f), b);
    }

    public final Trampoline foldRightC(final F2 f, final Object b)
    {
        return Trampoline.suspend(new P1() {

            public Trampoline _1()
            {
                return isEmpty() ? Trampoline.pure(b) : tail().foldRightC(f, b).map(F2Functions.f(f, head()));
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Object val$b;
            final F2 val$f;
            final List this$0;

            
            {
                this.this$0 = List.this;
                b = obj;
                f = f2;
                super();
            }
        }
);
    }

    public final Object foldLeft(F f, Object b)
    {
        Object x = b;
        for(List xs = this; !xs.isEmpty(); xs = xs.tail())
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
            return tail().foldLeft(f, head());
    }

    public final List reverse()
    {
        return (List)foldLeft(new F() {

            public F f(List as)
            {
                return as. new F() {

                    public List f(Object a)
                    {
                        return List.cons(a, as);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final List val$as;
                    final _cls7 this$1;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
, nil());
    }

    public final Object index(int i)
    {
        if(i < 0 || i > length() - 1)
            throw Bottom.error((new StringBuilder()).append("index ").append(i).append(" out of range on list with length ").append(length()).toString());
        List xs = this;
        for(int c = 0; c < i; c++)
            xs = xs.tail();

        return xs.head();
    }

    public final List take(int i)
    {
        return i > 0 && !isEmpty() ? cons(head(), tail().take(i - 1)) : nil();
    }

    public final List drop(int i)
    {
        int c = 0;
        List xs;
        for(xs = this; xs.isNotEmpty() && c < i; xs = xs.tail())
            c++;

        return xs;
    }

    public final P2 splitAt(int i)
    {
        P2 s = P.p(nil(), nil());
        int c = 0;
        for(List xs = this; xs.isNotEmpty(); xs = xs.tail())
        {
            final Object h = xs.head();
            s = c >= i ? s.map2(new F() {

                public List f(List as)
                {
                    return as.snoc(h);
                }

                public volatile Object f(Object obj)
                {
                    return f((List)obj);
                }

                final Object val$h;
                final List this$0;

            
            {
                this.this$0 = List.this;
                h = obj;
                super();
            }
            }
) : s.map1(new F() {

                public List f(List as)
                {
                    return as.snoc(h);
                }

                public volatile Object f(Object obj)
                {
                    return f((List)obj);
                }

                final Object val$h;
                final List this$0;

            
            {
                this.this$0 = List.this;
                h = obj;
                super();
            }
            }
);
            c++;
        }

        return s;
    }

    public final List partition(final int n)
    {
        if(n < 1)
            throw Bottom.error("Can't create list partitions shorter than 1 element long.");
        if(isEmpty())
            throw Bottom.error("Partition on empty list.");
        else
            return unfold(new F() {

                public Option f(List as)
                {
                    return as.isEmpty() ? Option.none() : Option.some(as.splitAt(n));
                }

                public volatile Object f(Object obj)
                {
                    return f((List)obj);
                }

                final int val$n;
                final List this$0;

            
            {
                this.this$0 = List.this;
                n = i;
                super();
            }
            }
, this);
    }

    public final List inits()
    {
        List s = single(nil());
        if(isNotEmpty())
            s = s.append(tail().inits().map((F)cons().f(head())));
        return s;
    }

    public final List tails()
    {
        return isEmpty() ? single(nil()) : cons(this, tail().tails());
    }

    public final List sort(Ord o)
    {
        if(isEmpty())
            return nil();
        if(tail().isEmpty())
        {
            return this;
        } else
        {
            P2 s = splitAt(length() / 2);
            final class _cls1Merge
            {

                List merge(List xs, List ys, Ord o)
                {
                    Buffer buf = Buffer.empty();
                    do
                    {
                        if(xs.isEmpty())
                        {
                            buf.append(ys);
                            break;
                        }
                        if(ys.isEmpty())
                        {
                            buf.append(xs);
                            break;
                        }
                        Object x = xs.head();
                        Object y = ys.head();
                        if(o.isLessThan(x, y))
                        {
                            buf.snoc(x);
                            xs = xs.tail();
                        } else
                        {
                            buf.snoc(y);
                            ys = ys.tail();
                        }
                    } while(true);
                    return buf.toList();
                }

                final List this$0;

            _cls1Merge()
            {
                this.this$0 = List.this;
                super();
            }
            }

            return (new _cls1Merge()).merge(((List)s._1()).sort(o), ((List)s._2()).sort(o), o);
        }
    }

    public final List zipWith(List bs, F f)
    {
        Buffer buf = Buffer.empty();
        for(List as = this; as.isNotEmpty() && bs.isNotEmpty(); bs = bs.tail())
        {
            buf.snoc(((F)f.f(as.head())).f(bs.head()));
            as = as.tail();
        }

        return buf.toList();
    }

    public final List zipWith(List bs, F2 f)
    {
        return zipWith(bs, Function.curry(f));
    }

    public static F zipWith()
    {
        return Function.curry(new F3() {

            public List f(List as, List bs, F f)
            {
                return as.zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((List)obj, (List)obj1, (F)obj2);
            }

        }
);
    }

    public final List zip(List bs)
    {
        F __2 = P.p2();
        return zipWith(bs, __2);
    }

    public static F zip()
    {
        return Function.curry(new F2() {

            public List f(List as, List bs)
            {
                return as.zip(bs);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

        }
);
    }

    public final List zipIndex()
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
                    final _cls13 this$1;

                    
                    {
                        this.this$1 = _cls13.this;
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

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
);
    }

    public final List snoc(Object a)
    {
        return Buffer.fromList(this).snoc(a).toList();
    }

    public final boolean forall(F f)
    {
        return isEmpty() || ((Boolean)f.f(head())).booleanValue() && tail().forall(f);
    }

    public final boolean exists(F f)
    {
        return find(f).isSome();
    }

    public final Option find(F f)
    {
        for(List as = this; as.isNotEmpty(); as = as.tail())
            if(((Boolean)f.f(as.head())).booleanValue())
                return Option.some(as.head());

        return Option.none();
    }

    public final List intersperse(Object a)
    {
        return !isEmpty() && !tail().isEmpty() ? cons(head(), cons(a, tail().intersperse(a))) : this;
    }

    public final List intercalate(List as)
    {
        return join(as.intersperse(this));
    }

    public final List nub()
    {
        return nub(Equal.anyEqual());
    }

    public final List nub(final Equal eq)
    {
        return isEmpty() ? this : cons(head(), tail().filter(new F() {

            public Boolean f(Object a)
            {
                return Boolean.valueOf(!eq.eq(a, head()));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Equal val$eq;
            final List this$0;

            
            {
                this.this$0 = List.this;
                eq = equal;
                super();
            }
        }
).nub(eq));
    }

    public final List nub(Ord o)
    {
        return sort(o).group(o.equal()).map(head_());
    }

    public static F head_()
    {
        return new F() {

            public Object f(List list)
            {
                return list.head();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F tail_()
    {
        return new F() {

            public List f(List list)
            {
                return list.tail();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public final List minus(Equal eq, List xs)
    {
        return removeAll(Function.compose(Monoid.disjunctionMonoid.sumLeft(), xs.mapM(Function.curry(eq.eq()))));
    }

    public final F mapM(F f)
    {
        return sequence_(map(f));
    }

    public final Option mapMOption(final F f)
    {
        return (Option)foldRight(new F2() {

            public Option f(Object a, final Option bs)
            {
                return ((Option)f.f(a)).bind(new F() {

                    public Option f(final Object b)
                    {
                        return bs.map(new F() {

                            public List f(List bbs)
                            {
                                return bbs.cons(b);
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((List)obj);
                            }

                            final Object val$b;
                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Option val$bs;
                    final _cls17 this$1;

                    
                    {
                        this.this$1 = _cls17.this;
                        bs = option;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Option)obj1);
            }

            final F val$f;
            final List this$0;

            
            {
                this.this$0 = List.this;
                f = f1;
                super();
            }
        }
, Option.some(nil()));
    }

    public final Trampoline mapMTrampoline(final F f)
    {
        return (Trampoline)foldRight(new F2() {

            public Trampoline f(Object a, final Trampoline bs)
            {
                return ((Trampoline)f.f(a)).bind(new F() {

                    public Trampoline f(final Object b)
                    {
                        return bs.map(new F() {

                            public List f(List bbs)
                            {
                                return bbs.cons(b);
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((List)obj);
                            }

                            final Object val$b;
                            final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            b = obj;
                            super();
                        }
                        }
);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f(obj);
                    }

                    final Trampoline val$bs;
                    final _cls18 this$1;

                    
                    {
                        this.this$1 = _cls18.this;
                        bs = trampoline;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Trampoline)obj1);
            }

            final F val$f;
            final List this$0;

            
            {
                this.this$0 = List.this;
                f = f1;
                super();
            }
        }
, Trampoline.pure(nil()));
    }

    public final Option elementIndex(Equal e, Object a)
    {
        return lookup(e, zipIndex(), a);
    }

    public final Object last()
    {
        Object a = head();
        for(List xs = tail(); xs.isNotEmpty(); xs = xs.tail())
            a = xs.head();

        return a;
    }

    public final List init()
    {
        List ys = this;
        Buffer a = Buffer.empty();
        for(; ys.isNotEmpty() && ys.tail().isNotEmpty(); ys = ys.tail())
            a.snoc(head());

        return a.toList();
    }

    public final List insertBy(F f, Object x)
    {
        List ys = this;
        Buffer xs = Buffer.empty();
        for(; ys.isNotEmpty() && ((F)f.f(x)).f(ys.head()) == Ordering.GT; ys = ys.tail())
            xs = xs.snoc(ys.head());

        return xs.append(ys.cons(x)).toList();
    }

    public final Object mode(Ord o)
    {
        return ((List)sort(o).group(o.equal()).maximum(Ord.intOrd.comap(length_()))).head();
    }

    public final TreeMap groupBy(F keyFunction)
    {
        return groupBy(keyFunction, Ord.hashOrd());
    }

    public final TreeMap groupBy(F keyFunction, Ord keyOrd)
    {
        return groupBy(keyFunction, Function.identity(), keyOrd);
    }

    public final TreeMap groupBy(F keyFunction, F valueFunction)
    {
        return groupBy(keyFunction, valueFunction, Ord.hashOrd());
    }

    public final TreeMap groupBy(F keyFunction, F valueFunction, Ord keyOrd)
    {
        class .Lambda._cls1
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return List.cons(obj, (List)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls1 instance = new .Lambda._cls1();


            private .Lambda._cls1()
            {
            }
        }

        return groupBy(keyFunction, valueFunction, nil(), .Lambda._cls1.lambdaFactory.(), keyOrd);
    }

    public final TreeMap groupBy(F keyFunction, F valueFunction, Monoid monoid, Ord keyOrd)
    {
        return groupBy(keyFunction, valueFunction, monoid.zero(), Function.uncurryF2(monoid.sum()), keyOrd);
    }

    public final TreeMap groupBy(F keyFunction, F valueFunction, Object groupingIdentity, F2 groupingAcc, Ord keyOrd)
    {
        class .Lambda._cls2
            implements F
        {

            private static F get$Lambda(F f1, F f2, F2 f2_1, Object obj)
            {
                return new .Lambda._cls2(f1, f2, f2_1, obj);
            }

            public Object f(Object obj)
            {
                return List.lambda$groupBy$37(arg$1, arg$2, arg$3, arg$4, (TreeMap)obj);
            }

            public static F lambdaFactory$(F f1, F f2, F2 f2_1, Object obj)
            {
                return new .Lambda._cls2(f1, f2, f2_1, obj);
            }

            private final F arg$1;
            private final F arg$2;
            private final F2 arg$3;
            private final Object arg$4;

            private .Lambda._cls2(F f1, F f2, F2 f2_1, Object obj)
            {
                arg$1 = f1;
                arg$2 = f2;
                arg$3 = f2_1;
                arg$4 = obj;
            }
        }

        return (TreeMap)foldLeft(.Lambda._cls2.lambdaFactory.(keyFunction, valueFunction, groupingAcc, groupingIdentity), TreeMap.empty(keyOrd));
    }

    public boolean allEqual(Equal eq)
    {
        return isEmpty() || tail().isEmpty() || eq.eq(head(), tail().head()) && tail().allEqual(eq);
    }

    public static F length_()
    {
        return new F() {

            public Integer f(List a)
            {
                return Integer.valueOf(a.length());
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public final Object maximum(Ord o)
    {
        return foldLeft1(o.max);
    }

    public final Object minimum(Ord o)
    {
        return foldLeft1(o.min);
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
                            xs = xs.tail();
                            return a;
                        }
                    }

                    public void remove()
                    {
                        throw new UnsupportedOperationException();
                    }

                    private List xs;
                    final _cls20 this$1;

                    
                    {
                        this.this$1 = _cls20.this;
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

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
;
    }

    public static transient List list(Object as[])
    {
        return Array.array(as).toList();
    }

    public static List nil()
    {
        return new Nil();
    }

    public static F cons()
    {
        return new F() {

            public F f(final Object a)
            {
                return new F() {

                    public List f(List tail)
                    {
                        return List.cons(a, tail);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((List)obj);
                    }

                    final Object val$a;
                    final _cls21 this$0;

                    
                    {
                        this.this$0 = _cls21.this;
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

    public static F2 cons_()
    {
        class .Lambda._cls3
            implements F2
        {

            public Object f(Object obj, Object obj1)
            {
                return List.lambda$cons_$38(obj, (List)obj1);
            }

            public static F2 lambdaFactory$()
            {
                return instance;
            }

            private static final .Lambda._cls3 instance = new .Lambda._cls3();


            private .Lambda._cls3()
            {
            }
        }

        return .Lambda._cls3.lambdaFactory.();
    }

    public static F cons(List tail)
    {
        return new F(tail) {

            public List f(Object a)
            {
                return tail.cons(a);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final List val$tail;

            
            {
                tail = list1;
                super();
            }
        }
;
    }

    public static F cons_(Object a)
    {
        return new F(a) {

            public List f(List as)
            {
                return as.cons(a);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final Object val$a;

            
            {
                a = obj;
                super();
            }
        }
;
    }

    public static List cons(Object head, List tail)
    {
        return new Cons(head, tail);
    }

    public static F isEmpty_()
    {
        return new F() {

            public Boolean f(List as)
            {
                return Boolean.valueOf(as.isEmpty());
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static F isNotEmpty_()
    {
        return new F() {

            public Boolean f(List as)
            {
                return Boolean.valueOf(as.isNotEmpty());
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static List join(List o)
    {
        F id = Function.identity();
        return o.bind(id);
    }

    public static F join()
    {
        return new F() {

            public List f(List as)
            {
                return List.join(as);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static List unfold(F f, Object b)
    {
        Buffer buf = Buffer.empty();
        for(Option o = (Option)f.f(b); o.isSome(); o = (Option)f.f(((P2)o.some())._2()))
            buf = buf.snoc(((P2)o.some())._1());

        return buf.toList();
    }

    public static P2 unzip(List xs)
    {
        Buffer ba = Buffer.empty();
        Buffer bb = Buffer.empty();
        for(Iterator iterator1 = xs.iterator(); iterator1.hasNext();)
        {
            P2 p = (P2)iterator1.next();
            ba = ba.snoc(p._1());
            bb = bb.snoc(p._2());
        }

        return P.p(ba.toList(), bb.toList());
    }

    public static List replicate(int n, Object a)
    {
        return n > 0 ? replicate(n - 1, a).cons(a) : nil();
    }

    public static List range(int from, int to)
    {
        return from < to ? cons(Integer.valueOf(from), range(from + 1, to)) : nil();
    }

    public static List fromString(String s)
    {
        List cs = nil();
        for(int i = s.length() - 1; i >= 0; i--)
            cs = cons(Character.valueOf(s.charAt(i)), cs);

        return cs;
    }

    public static F fromString()
    {
        return new F() {

            public List f(String s)
            {
                return List.fromString(s);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
;
    }

    public static String asString(List cs)
    {
        StringBuilder sb = new StringBuilder();
        cs.foreach(new F(sb) {

            public Unit f(Character c)
            {
                sb.append(c);
                return Unit.unit();
            }

            public volatile Object f(Object obj)
            {
                return f((Character)obj);
            }

            final StringBuilder val$sb;

            
            {
                sb = stringbuilder;
                super();
            }
        }
);
        return sb.toString();
    }

    public static F asString()
    {
        return new F() {

            public String f(List cs)
            {
                return List.asString(cs);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

        }
;
    }

    public static List single(Object a)
    {
        return cons(a, nil());
    }

    public static List iterateWhile(F f, F p, Object a)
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
                    final _cls30 this$0;

                    
                    {
                        this.this$0 = _cls30.this;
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

    public static Option lookup(Equal e, List x, Object a)
    {
        return x.find(new F(e, a) {

            public Boolean f(P2 p)
            {
                return Boolean.valueOf(e.eq(p._1(), a));
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final Equal val$e;
            final Object val$a;

            
            {
                e = equal;
                a = obj;
                super();
            }
        }
).map(P2.__2());
    }

    public static F2 lookup(Equal e)
    {
        return new F2(e) {

            public Option f(List x, Object a)
            {
                return List.lookup(e, x, a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, obj1);
            }

            final Equal val$e;

            
            {
                e = equal;
                super();
            }
        }
;
    }

    public static F bind_()
    {
        return Function.curry(new F2() {

            public List f(F f, List as)
            {
                return as.bind(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (List)obj1);
            }

        }
);
    }

    public static F map_()
    {
        return Function.curry(new F2() {

            public List f(F f, List as)
            {
                return as.map(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (List)obj1);
            }

        }
);
    }

    public static F sequence_(List fs)
    {
        return (F)fs.foldRight(Function.lift(cons()), Function.constant(nil()));
    }

    public static F foldLeft()
    {
        return Function.curry(new F3() {

            public Object f(F f, Object b, List as)
            {
                return as.foldLeft(f, b);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((F)obj, obj1, (List)obj2);
            }

        }
);
    }

    public static F take()
    {
        return Function.curry(new F2() {

            public List f(Integer n, List as)
            {
                return as.take(n.intValue());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Integer)obj, (List)obj1);
            }

        }
);
    }

    public static List iterableList(Iterable i)
    {
        Buffer bs = Buffer.empty();
        Object a;
        for(Iterator iterator1 = i.iterator(); iterator1.hasNext(); bs.snoc(a))
            a = iterator1.next();

        return bs.toList();
    }

    public boolean equals(Object obj)
    {
        if(obj == null || !(obj instanceof List))
            return false;
        else
            return Equal.listEqual(Equal.anyEqual()).eq(this, (List)obj);
    }

    public int hashCode()
    {
        return Hash.listHash(Hash.anyHash()).hash(this);
    }

    public String toString()
    {
        return (String)Show.listShow(Show.anyShow()).show(this).foldLeft(new F2() {

            public String f(String s, Character c)
            {
                return (new StringBuilder()).append(s).append(c).toString();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((String)obj, (Character)obj1);
            }

            final List this$0;

            
            {
                this.this$0 = List.this;
                super();
            }
        }
, "");
    }

    private static List lambda$cons_$38(Object a, List listA)
    {
        return cons(a, listA);
    }

    private static F lambda$groupBy$37(F f, F f1, F2 f2, Object obj, TreeMap map)
    {
        class .Lambda._cls4
            implements F
        {

            private static F get$Lambda(F f3, F f4, TreeMap treemap, F2 f2_1, Object obj1)
            {
                return new .Lambda._cls4(f3, f4, treemap, f2_1, obj1);
            }

            public Object f(Object obj1)
            {
                return List.lambda$null$36(arg$1, arg$2, arg$3, arg$4, arg$5, obj1);
            }

            public static F lambdaFactory$(F f3, F f4, TreeMap treemap, F2 f2_1, Object obj1)
            {
                return new .Lambda._cls4(f3, f4, treemap, f2_1, obj1);
            }

            private final F arg$1;
            private final F arg$2;
            private final TreeMap arg$3;
            private final F2 arg$4;
            private final Object arg$5;

            private .Lambda._cls4(F f1, F f2, TreeMap treemap, F2 f2_1, Object obj)
            {
                arg$1 = f1;
                arg$2 = f2;
                arg$3 = treemap;
                arg$4 = f2_1;
                arg$5 = obj;
            }
        }

        return .Lambda._cls4.lambdaFactory.(f, f1, map, f2, obj);
    }

    private static TreeMap lambda$null$36(F f, F f1, TreeMap treemap, F2 f2, Object obj, Object element)
    {
        Object key = f.f(element);
        Object value = f1.f(element);
        class .Lambda._cls5
            implements F
        {

            private static F get$Lambda(F2 f2_1, Object obj1)
            {
                return new .Lambda._cls5(f2_1, obj1);
            }

            public Object f(Object obj1)
            {
                return List.lambda$null$35(arg$1, arg$2, obj1);
            }

            public static F lambdaFactory$(F2 f2_1, Object obj1)
            {
                return new .Lambda._cls5(f2_1, obj1);
            }

            private final F2 arg$1;
            private final Object arg$2;

            private .Lambda._cls5(F2 f2, Object obj)
            {
                arg$1 = f2;
                arg$2 = obj;
            }
        }

        return treemap.set(key, treemap.get(key).map(.Lambda._cls5.lambdaFactory.(f2, value)).orSome(f2.f(value, obj)));
    }

    private static Object lambda$null$35(F2 f2, Object obj, Object existing)
    {
        return f2.f(obj, existing);
    }






}
