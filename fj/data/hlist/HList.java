// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HList.java

package fj.data.hlist;

import fj.*;

public abstract class HList
{
    public static final class HNil extends HList
    {

        public HCons extend(Object e)
        {
            return cons(e, this);
        }

        public Apply extender()
        {
            return Apply.cons();
        }

        HNil()
        {
        }
    }

    public static final class HCons extends HList
    {

        public Object head()
        {
            return e;
        }

        public HList tail()
        {
            return l;
        }

        public Apply extender()
        {
            return Apply.cons();
        }

        public HCons extend(Object e)
        {
            return cons(e, this);
        }

        private final Object e;
        private final HList l;

        HCons(Object e, HList l)
        {
            this.e = e;
            this.l = l;
        }
    }

    public static final class HFoldr
    {

        public static HFoldr hFoldr()
        {
            return new HFoldr(new F3() {

                public Object f(Object f, Object v, HNil hNil)
                {
                    return v;
                }

                public volatile Object f(Object obj, Object obj1, Object obj2)
                {
                    return f(obj, obj1, (HNil)obj2);
                }

            }
);
        }

        public static HFoldr hFoldr(Apply p, HFoldr h)
        {
            return new HFoldr(new F3(p, h) {

                public Object f(Object f, Object v, HCons c)
                {
                    return p.apply(f, P.p(c.head(), h.foldRight(f, v, c.tail())));
                }

                public volatile Object f(Object obj, Object obj1, Object obj2)
                {
                    return f(obj, obj1, (HCons)obj2);
                }

                final Apply val$p;
                final HFoldr val$h;

                
                {
                    p = apply;
                    h = hfoldr;
                    super();
                }
            }
);
        }

        public Object foldRight(Object f, Object v, Object l)
        {
            return foldRight.f(f, v, l);
        }

        private final F3 foldRight;

        private HFoldr(F3 foldRight)
        {
            this.foldRight = foldRight;
        }
    }

    public static abstract class Apply
    {

        public abstract Object apply(Object obj, Object obj1);

        public static Apply f()
        {
            return new Apply() {

                public Object apply(F f, Object x)
                {
                    return f.f(x);
                }

                public volatile Object apply(Object obj, Object obj1)
                {
                    return apply((F)obj, obj1);
                }

            }
;
        }

        public static Apply id()
        {
            return new Apply() {

                public Object apply(Unit f, Object x)
                {
                    return x;
                }

                public volatile Object apply(Object obj, Object obj1)
                {
                    return apply((Unit)obj, obj1);
                }

            }
;
        }

        public static Apply comp()
        {
            return new Apply() {

                public F apply(Unit f, P2 fs)
                {
                    return Function.compose((F)fs._2(), (F)fs._1());
                }

                public volatile Object apply(Object obj, Object obj1)
                {
                    return apply((Unit)obj, (P2)obj1);
                }

            }
;
        }

        public static Apply cons()
        {
            return new Apply() {

                public HCons apply(Unit f, P2 p)
                {
                    return HList.cons(p._1(), (HList)p._2());
                }

                public volatile Object apply(Object obj, Object obj1)
                {
                    return apply((Unit)obj, (P2)obj1);
                }

            }
;
        }

        public static Apply append()
        {
            return new Apply() {

                public Object apply(HAppend f, P2 p)
                {
                    return f.append(p._1(), p._2());
                }

                public volatile Object apply(Object obj, Object obj1)
                {
                    return apply((HAppend)obj, (P2)obj1);
                }

            }
;
        }

        public Apply()
        {
        }
    }

    public static final class HAppend
    {

        public Object append(Object a, Object b)
        {
            return append.f(a, b);
        }

        public static HAppend append()
        {
            return new HAppend(new F2() {

                public HList f(HNil hNil, HList l)
                {
                    return l;
                }

                public volatile Object f(Object obj, Object obj1)
                {
                    return f((HNil)obj, (HList)obj1);
                }

            }
);
        }

        public static HAppend append(HAppend h)
        {
            return new HAppend(new F2(h) {

                public HCons f(HCons c, Object l)
                {
                    return HList.cons(c.head(), (HList)h.append(c.tail(), l));
                }

                public volatile Object f(Object obj, Object obj1)
                {
                    return f((HCons)obj, obj1);
                }

                final HAppend val$h;

                
                {
                    h = happend;
                    super();
                }
            }
);
        }

        private final F2 append;

        private HAppend(F2 f)
        {
            append = f;
        }
    }


    HList()
    {
    }

    public abstract HCons extend(Object obj);

    public abstract Apply extender();

    public static HNil nil()
    {
        return nil;
    }

    public static HCons cons(Object e, HList l)
    {
        return new HCons(e, l);
    }

    public static HCons single(Object e)
    {
        return cons(e, nil());
    }

    private static final HNil nil = new HNil();

}
