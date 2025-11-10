// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.java

package fj.data;

import fj.*;
import fj.function.Booleans;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Either, Stream, List, Option

public abstract class Set
    implements Iterable
{
    private static final class Tree extends Set
    {

        public Color color()
        {
            return c;
        }

        public Set l()
        {
            return a;
        }

        public Object head()
        {
            return x;
        }

        public Set r()
        {
            return b;
        }

        private final Color c;
        private final Set a;
        private final Object x;
        private final Set b;

        private Tree(Ord ord, Color c, Set a, Object x, Set b)
        {
            super(ord, null);
            this.c = c;
            this.a = a;
            this.x = x;
            this.b = b;
        }

    }

    private static final class Empty extends Set
    {

        public Color color()
        {
            return Color.B;
        }

        public Set l()
        {
            throw new Error("Left on empty set.");
        }

        public Set r()
        {
            throw new Error("Right on empty set.");
        }

        public Object head()
        {
            throw new Error("Head on empty set.");
        }

        private Empty(Ord ord)
        {
            super(ord, null);
        }

    }

    private static final class Color extends Enum
    {

        public static Color[] values()
        {
            return (Color[])$VALUES.clone();
        }

        public static Color valueOf(String name)
        {
            return (Color)Enum.valueOf(fj/data/Set$Color, name);
        }

        public static final Color R;
        public static final Color B;
        private static final Color $VALUES[];

        static 
        {
            R = new Color("R", 0);
            B = new Color("B", 1);
            $VALUES = (new Color[] {
                R, B
            });
        }

        private Color(String s, int i)
        {
            super(s, i);
        }
    }


    private Set(Ord ord)
    {
        this.ord = ord;
    }

    public final boolean isEmpty()
    {
        return this instanceof Empty;
    }

    abstract Color color();

    abstract Set l();

    abstract Object head();

    abstract Set r();

    public final Ord ord()
    {
        return ord;
    }

    public final P2 update(final Object a, F f)
    {
        return isEmpty() ? P.p(Boolean.valueOf(false), this) : (P2)tryUpdate(a, f).either(new F() {

            public P2 f(Object a2)
            {
                return P.p(Boolean.valueOf(true), delete(a).insert(a2));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Object val$a;
            final Set this$0;

            
            {
                this.this$0 = Set.this;
                a = obj;
                super();
            }
        }
, Function.identity());
    }

    private Either tryUpdate(Object a, F f)
    {
        if(isEmpty())
            return Either.right(P.p(Boolean.valueOf(false), this));
        if(ord.isLessThan(a, head()))
            return l().tryUpdate(a, f).right().map(new F() {

                public P2 f(P2 set)
                {
                    return ((Boolean)set._1()).booleanValue() ? P.p(Boolean.valueOf(true), new Tree(ord, color(), (Set)set._2(), head(), r())) : set;
                }

                public volatile Object f(Object obj)
                {
                    return f((P2)obj);
                }

                final Set this$0;

            
            {
                this.this$0 = Set.this;
                super();
            }
            }
);
        if(ord.eq(a, head()))
        {
            Object h = f.f(head());
            return ord.eq(head(), h) ? Either.right(P.p(Boolean.valueOf(true), new Tree(ord, color(), l(), h, r()))) : Either.left(h);
        } else
        {
            return r().tryUpdate(a, f).right().map(new F() {

                public P2 f(P2 set)
                {
                    return ((Boolean)set._1()).booleanValue() ? P.p(Boolean.valueOf(true), new Tree(ord, color(), l(), head(), (Set)set._2())) : set;
                }

                public volatile Object f(Object obj)
                {
                    return f((P2)obj);
                }

                final Set this$0;

            
            {
                this.this$0 = Set.this;
                super();
            }
            }
);
        }
    }

    public static Set empty(Ord ord)
    {
        return new Empty(ord);
    }

    public final boolean member(Object x)
    {
        return !isEmpty() && (ord.isLessThan(x, head()) ? l().member(x) : ord.eq(head(), x) || r().member(x));
    }

    public static F member()
    {
        return Function.curry(new F2() {

            public Boolean f(Set s, Object a)
            {
                return Boolean.valueOf(s.member(a));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, obj1);
            }

        }
);
    }

    public final Set insert(Object x)
    {
        return ins(x).makeBlack();
    }

    public static F insert()
    {
        return Function.curry(new F2() {

            public Set f(Object a, Set set)
            {
                return set.insert(a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Set)obj1);
            }

        }
);
    }

    private Set ins(Object x)
    {
        return ((Set) (isEmpty() ? new Tree(ord, Color.R, empty(ord), x, empty(ord)) : ord.isLessThan(x, head()) ? balance(ord, color(), l().ins(x), head(), r()) : ord.eq(x, head()) ? new Tree(ord, color(), l(), x, r()) : balance(ord, color(), l(), head(), r().ins(x))));
    }

    private Set makeBlack()
    {
        return new Tree(ord, Color.B, l(), head(), r());
    }

    private static Tree tr(Ord o, Set a, Object x, Set b, Object y, Set c, Object z, Set d)
    {
        return new Tree(o, Color.R, new Tree(o, Color.B, a, x, b), y, new Tree(o, Color.B, c, z, d));
    }

    private static Set balance(Ord ord, Color c, Set l, Object h, Set r)
    {
        return c != Color.B || !l.isTR() || !l.l().isTR() ? c != Color.B || !l.isTR() || !l.r().isTR() ? c != Color.B || !r.isTR() || !r.l().isTR() ? c != Color.B || !r.isTR() || !r.r().isTR() ? new Tree(ord, c, l, h, r) : tr(ord, l, h, r.l(), r.head(), r.r().l(), r.r().head(), r.r().r()) : tr(ord, l, h, r.l().l(), r.l().head(), r.l().r(), r.head(), r.r()) : tr(ord, l.l(), l.head(), l.r().l(), l.r().head(), l.r().r(), h, r) : tr(ord, l.l().l(), l.l().head(), l.l().r(), l.head(), l.r(), h, r);
    }

    private boolean isTR()
    {
        return !isEmpty() && color() == Color.R;
    }

    public final Iterator iterator()
    {
        return toStream().iterator();
    }

    public static Set single(Ord o, Object a)
    {
        return empty(o).insert(a);
    }

    public final Set map(Ord o, F f)
    {
        return iterableSet(o, toStream().map(f));
    }

    public final Object foldMap(F f, Monoid m)
    {
        return isEmpty() ? m.zero() : m.sum(m.sum(r().foldMap(f, m), f.f(head())), l().foldMap(f, m));
    }

    public final List toList()
    {
        return (List)foldMap(List.cons(List.nil()), Monoid.listMonoid());
    }

    public final Stream toStream()
    {
        return (Stream)foldMap(Stream.single(), Monoid.streamMonoid());
    }

    public final Set bind(Ord o, F f)
    {
        return join(o, map(Ord.setOrd(o), f));
    }

    public final Set union(Set s)
    {
        return iterableSet(ord, s.toStream().append(toStream()));
    }

    public static F union()
    {
        return Function.curry(new F2() {

            public Set f(Set s1, Set s2)
            {
                return s1.union(s2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

        }
);
    }

    public final Set filter(F f)
    {
        return iterableSet(ord, toStream().filter(f));
    }

    public final Set delete(Object a)
    {
        return minus(single(ord, a));
    }

    public final F delete()
    {
        return Function.curry(new F2() {

            public Set f(Object a, Set set)
            {
                return set.delete(a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Set)obj1);
            }

            final Set this$0;

            
            {
                this.this$0 = Set.this;
                super();
            }
        }
);
    }

    public final Set intersect(Set s)
    {
        return filter((F)member().f(s));
    }

    public static F intersect()
    {
        return Function.curry(new F2() {

            public Set f(Set s1, Set s2)
            {
                return s1.intersect(s2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

        }
);
    }

    public final Set minus(Set s)
    {
        return filter(Function.compose(Booleans.not, (F)member().f(s)));
    }

    public static F minus()
    {
        return Function.curry(new F2() {

            public Set f(Set s1, Set s2)
            {
                return s1.minus(s2);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

        }
);
    }

    public final int size()
    {
        F one = Function.constant(Integer.valueOf(1));
        return ((Integer)foldMap(one, Monoid.intAdditionMonoid)).intValue();
    }

    public final P3 split(Object a)
    {
        if(isEmpty())
            return P.p(empty(ord), Option.none(), empty(ord));
        Object h = head();
        Ordering i = ord.compare(a, h);
        if(i == Ordering.LT)
        {
            P3 lg = l().split(a);
            return P.p(lg._1(), lg._2(), ((Set)lg._3()).insert(h).union(r()));
        }
        if(i == Ordering.GT)
        {
            P3 lg = r().split(a);
            return P.p(((Set)lg._1()).insert(h).union(l()), lg._2(), lg._3());
        } else
        {
            return P.p(l(), Option.some(h), r());
        }
    }

    public final boolean subsetOf(Set s)
    {
        if(isEmpty() || s.isEmpty())
        {
            return isEmpty();
        } else
        {
            P3 find = s.split(head());
            return ((Option)find._2()).isSome() && l().subsetOf((Set)find._1()) && r().subsetOf((Set)find._3());
        }
    }

    public static Set join(Ord o, Set s)
    {
        F id = Function.identity();
        return (Set)s.foldMap(id, Monoid.setMonoid(o));
    }

    public static Set iterableSet(Ord o, Iterable as)
    {
        Set s = empty(o);
        for(Iterator iterator1 = as.iterator(); iterator1.hasNext();)
        {
            Object a = iterator1.next();
            s = s.insert(a);
        }

        return s;
    }

    public static transient Set set(Ord o, Object as[])
    {
        Set s = empty(o);
        Object aobj[] = as;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object a = aobj[j];
            s = s.insert(a);
        }

        return s;
    }


    private final Ord ord;

}
