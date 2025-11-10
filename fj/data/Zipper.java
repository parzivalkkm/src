// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Zipper.java

package fj.data;

import fj.*;
import fj.function.Integers;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Stream, Option

public final class Zipper
    implements Iterable
{

    private Zipper(Stream left, Object focus, Stream right)
    {
        this.left = left;
        this.focus = focus;
        this.right = right;
    }

    public static Zipper zipper(Stream left, Object focus, Stream right)
    {
        return new Zipper(left, focus, right);
    }

    public static Zipper zipper(P3 p)
    {
        return new Zipper((Stream)p._1(), p._2(), (Stream)p._3());
    }

    public static F3 zipper()
    {
        return new F3() {

            public Zipper f(Stream l, Object a, Stream r)
            {
                return Zipper.zipper(l, a, r);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2)
            {
                return f((Stream)obj, obj1, (Stream)obj2);
            }

        }
;
    }

    public P3 p()
    {
        return P.p(left, focus, right);
    }

    public static F p_()
    {
        return new F() {

            public P3 f(Zipper a)
            {
                return a.p();
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

        }
;
    }

    public static Ord ord(Ord o)
    {
        Ord so = Ord.streamOrd(o);
        return Ord.p3Ord(so, o, so).comap(p_());
    }

    public static Equal eq(Equal e)
    {
        Equal se = Equal.streamEqual(e);
        return Equal.p3Equal(se, e, se).comap(p_());
    }

    public static Show show(Show s)
    {
        Show ss = Show.streamShow(s);
        return Show.p3Show(ss, s, ss).comap(p_());
    }

    public Zipper map(F f)
    {
        return zipper(left.map(f), f.f(focus), right.map(f));
    }

    public Object foldRight(F f, Object z)
    {
        return left.foldLeft(Function.flip(f), right.cons(focus).foldRight(Function.compose((F)Function.andThen().f(P1.__1()), f), z));
    }

    public static Zipper single(Object a)
    {
        return zipper(Stream.nil(), a, Stream.nil());
    }

    public static Option fromStream(Stream a)
    {
        if(a.isEmpty())
            return Option.none();
        else
            return Option.some(zipper(Stream.nil(), a.head(), (Stream)a.tail()._1()));
    }

    public static Option fromStreamEnd(Stream a)
    {
        if(a.isEmpty())
        {
            return Option.none();
        } else
        {
            Stream xs = a.reverse();
            return Option.some(zipper((Stream)xs.tail()._1(), xs.head(), Stream.nil()));
        }
    }

    public Object focus()
    {
        return focus;
    }

    public Option next()
    {
        return right.isEmpty() ? Option.none() : Option.some(tryNext());
    }

    public Zipper tryNext()
    {
        if(right.isEmpty())
            throw new Error("Tried next at the end of a zipper.");
        else
            return zipper(left.cons(focus), right.head(), (Stream)right.tail()._1());
    }

    public Option previous()
    {
        return left.isEmpty() ? Option.none() : Option.some(tryPrevious());
    }

    public Zipper tryPrevious()
    {
        if(left.isEmpty())
            throw new Error("Tried previous at the beginning of a zipper.");
        else
            return zipper((Stream)left.tail()._1(), left.head(), right.cons(focus));
    }

    public static F next_()
    {
        return new F() {

            public Option f(Zipper as)
            {
                return as.next();
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

        }
;
    }

    public static F previous_()
    {
        return new F() {

            public Option f(Zipper as)
            {
                return as.previous();
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

        }
;
    }

    public Zipper insertLeft(Object a)
    {
        return zipper(left, a, right.cons(focus));
    }

    public Zipper insertRight(Object a)
    {
        return zipper(left.cons(focus), a, right);
    }

    public Option deleteLeft()
    {
        return !left.isEmpty() || !right.isEmpty() ? Option.some(zipper(left.isEmpty() ? left : (Stream)left.tail()._1(), left.isEmpty() ? right.head() : left.head(), left.isEmpty() ? (Stream)right.tail()._1() : right)) : Option.none();
    }

    public Option deleteRight()
    {
        return !left.isEmpty() || !right.isEmpty() ? Option.some(zipper(right.isEmpty() ? (Stream)left.tail()._1() : left, right.isEmpty() ? left.head() : right.head(), right.isEmpty() ? right : (Stream)right.tail()._1())) : Option.none();
    }

    public Zipper deleteOthers()
    {
        Stream nil = Stream.nil();
        return zipper(nil, focus, nil);
    }

    public int length()
    {
        return ((Integer)foldRight(Function.constant(Integers.add.f(Integer.valueOf(1))), Integer.valueOf(0))).intValue();
    }

    public boolean atStart()
    {
        return left.isEmpty();
    }

    public boolean atEnd()
    {
        return right.isEmpty();
    }

    public Zipper positions()
    {
        Stream left = Stream.unfold(new F() {

            public Option f(Zipper p)
            {
                return p.previous().map(Function.join(P.p2()));
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

            final Zipper this$0;

            
            {
                this.this$0 = Zipper.this;
                super();
            }
        }
, this);
        Stream right = Stream.unfold(new F() {

            public Option f(Zipper p)
            {
                return p.next().map(Function.join(P.p2()));
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

            final Zipper this$0;

            
            {
                this.this$0 = Zipper.this;
                super();
            }
        }
, this);
        return zipper(left, this, right);
    }

    public Zipper cobind(F f)
    {
        return positions().map(f);
    }

    public Zipper zipWithFocus()
    {
        return zipper(left.zip(Stream.repeat(Boolean.valueOf(false))), P.p(focus, Boolean.valueOf(true)), right.zip(Stream.repeat(Boolean.valueOf(false))));
    }

    public Option move(int n)
    {
        int ll = left.length();
        int rl = right.length();
        Option p = Option.some(this);
        if(n < 0 || n >= length())
            return Option.none();
        if(ll >= n)
        {
            for(int i = ll - n; i > 0; i--)
                p = p.bind(previous_());

        } else
        if(rl >= n)
        {
            for(int i = rl - n; i > 0; i--)
                p = p.bind(next_());

        }
        return p;
    }

    public static F move()
    {
        return Function.curry(new F2() {

            public Option f(Integer i, Zipper a)
            {
                return a.move(i.intValue());
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Integer)obj, (Zipper)obj1);
            }

        }
);
    }

    public Option find(final F p)
    {
        if(((Boolean)p.f(focus())).booleanValue())
        {
            return Option.some(this);
        } else
        {
            Zipper ps = positions();
            return ps.lefts().interleave(ps.rights()).find(new F() {

                public Boolean f(Zipper zipper)
                {
                    return (Boolean)p.f(zipper.focus());
                }

                public volatile Object f(Object obj)
                {
                    return f((Zipper)obj);
                }

                final F val$p;
                final Zipper this$0;

            
            {
                this.this$0 = Zipper.this;
                p = f1;
                super();
            }
            }
);
        }
    }

    public int index()
    {
        return left.length();
    }

    public Zipper cycleNext()
    {
        if(left.isEmpty() && right.isEmpty())
            return this;
        if(right.isEmpty())
        {
            Stream xs = left.reverse();
            return zipper(Stream.nil(), xs.head(), ((Stream)xs.tail()._1()).snoc(P.p(focus)));
        } else
        {
            return tryNext();
        }
    }

    public Zipper cyclePrevious()
    {
        if(left.isEmpty() && right.isEmpty())
            return this;
        if(left.isEmpty())
        {
            Stream xs = right.reverse();
            return zipper(((Stream)xs.tail()._1()).snoc(P.p(focus)), xs.head(), Stream.nil());
        } else
        {
            return tryPrevious();
        }
    }

    public Option deleteLeftCycle()
    {
        if(left.isEmpty() && right.isEmpty())
            return Option.none();
        if(left.isNotEmpty())
        {
            return Option.some(zipper((Stream)left.tail()._1(), left.head(), right));
        } else
        {
            Stream xs = right.reverse();
            return Option.some(zipper((Stream)xs.tail()._1(), xs.head(), Stream.nil()));
        }
    }

    public Option deleteRightCycle()
    {
        if(left.isEmpty() && right.isEmpty())
            return Option.none();
        if(right.isNotEmpty())
        {
            return Option.some(zipper(left, right.head(), (Stream)right.tail()._1()));
        } else
        {
            Stream xs = left.reverse();
            return Option.some(zipper(Stream.nil(), xs.head(), (Stream)xs.tail()._1()));
        }
    }

    public Zipper replace(Object a)
    {
        return zipper(left, a, right);
    }

    public Stream toStream()
    {
        return left.reverse().snoc(P.p(focus)).append(right);
    }

    public Stream lefts()
    {
        return left;
    }

    public Stream rights()
    {
        return right;
    }

    public Zipper zipWith(Zipper bs, F2 f)
    {
        return (Zipper)F2Functions.zipZipperM(f).f(this, bs);
    }

    public Zipper zipWith(Zipper bs, F f)
    {
        return zipWith(bs, Function.uncurryF2(f));
    }

    public Iterator iterator()
    {
        return positions().toStream().iterator();
    }

    private final Stream left;
    private final Object focus;
    private final Stream right;
}
