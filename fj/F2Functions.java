// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F2Functions.java

package fj;

import fj.control.parallel.Promise;
import fj.data.Array;
import fj.data.IterableW;
import fj.data.List;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import fj.data.Tree;
import fj.data.TreeZipper;
import fj.data.Zipper;
import java.lang.invoke.MethodHandles;
import java.util.Iterator;

// Referenced classes of package fj:
//            F2, F, Ord, P4, 
//            P3, P, P1, P2

public class F2Functions
{

    public F2Functions()
    {
    }

    public static F f(F2 f, Object a)
    {
        return new F(f, a) {

            public Object f(Object b)
            {
                return f.f(a, b);
            }

            final F2 val$f;
            final Object val$a;

            
            {
                f = f2;
                a = obj;
                super();
            }
        }
;
    }

    public static F curry(F2 f)
    {
        return new F(f) {

            public F f(final Object a)
            {
                return new F() {

                    public Object f(Object b)
                    {
                        return _cls2.this.f.f(a, b);
                    }

                    final Object val$a;
                    final _cls2 this$0;

                    
                    {
                        this.this$0 = _cls2.this;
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

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 flip(F2 f)
    {
        return new F2(f) {

            public Object f(Object b, Object a)
            {
                return f.f(a, b);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F tuple(F2 f)
    {
        return new F(f) {

            public Object f(P2 p)
            {
                return f.f(p._1(), p._2());
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 arrayM(F2 f)
    {
        return new F2(f) {

            public Array f(Array a, Array b)
            {
                return a.bind(b, F2Functions.curry(f));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Array)obj, (Array)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 promiseM(F2 f)
    {
        return new F2(f) {

            public Promise f(Promise a, Promise b)
            {
                return a.bind(b, F2Functions.curry(f));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Promise)obj, (Promise)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 iterableM(F2 f)
    {
        return new F2(f) {

            public IterableW f(Iterable a, Iterable b)
            {
                return (IterableW)((F)IterableW.liftM2(F2Functions.curry(f)).f(a)).f(b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Iterable)obj, (Iterable)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 listM(F2 f)
    {
        return new F2(f) {

            public List f(List a, List b)
            {
                return (List)((F)List.liftM2(F2Functions.curry(f)).f(a)).f(b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 nelM(F2 f)
    {
        return new F2(f) {

            public NonEmptyList f(NonEmptyList as, NonEmptyList bs)
            {
                return (NonEmptyList)NonEmptyList.fromList(as.toList().bind(bs.toList(), f)).some();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((NonEmptyList)obj, (NonEmptyList)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 optionM(F2 f)
    {
        return new F2(f) {

            public Option f(Option a, Option b)
            {
                return (Option)((F)Option.liftM2(F2Functions.curry(f)).f(a)).f(b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, (Option)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 setM(F2 f, Ord o)
    {
        return new F2(o, f) {

            public Set f(Set as, Set bs)
            {
                Set cs = Set.empty(o);
                for(Iterator iterator = as.iterator(); iterator.hasNext();)
                {
                    Object a = iterator.next();
                    Iterator iterator1 = bs.iterator();
                    while(iterator1.hasNext()) 
                    {
                        Object b = iterator1.next();
                        cs = cs.insert(f.f(a, b));
                    }
                }

                return cs;
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

            final Ord val$o;
            final F2 val$f;

            
            {
                o = ord;
                f = f2;
                super();
            }
        }
;
    }

    public static F2 streamM(F2 f)
    {
        return new F2(f) {

            public Stream f(Stream as, Stream bs)
            {
                return as.bind(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Stream)obj, (Stream)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 treeM(F2 f)
    {
        return new F2(f) {

            public Tree f(final Tree as, final Tree bs)
            {
                final F2 self = this;
                return Tree.node(f.f(as.root(), bs.root()), new P1() {

                    public Stream _1()
                    {
                        return (Stream)F2Functions.streamM(self).f(as.subForest()._1(), bs.subForest()._1());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final F2 val$self;
                    final Tree val$as;
                    final Tree val$bs;
                    final _cls13 this$0;

                    
                    {
                        this.this$0 = _cls13.this;
                        self = f2;
                        as = tree;
                        bs = tree1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Tree)obj, (Tree)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipArrayM(F2 f)
    {
        return new F2(f) {

            public Array f(Array as, Array bs)
            {
                return as.zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Array)obj, (Array)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipIterableM(F2 f)
    {
        return new F2(f) {

            public Iterable f(Iterable as, Iterable bs)
            {
                return IterableW.wrap(as).zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Iterable)obj, (Iterable)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipListM(F2 f)
    {
        return new F2(f) {

            public List f(List as, List bs)
            {
                return as.zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((List)obj, (List)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipStreamM(F2 f)
    {
        return new F2(f) {

            public Stream f(Stream as, Stream bs)
            {
                return as.zipWith(bs, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Stream)obj, (Stream)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipNelM(F2 f)
    {
        return new F2(f) {

            public NonEmptyList f(NonEmptyList as, NonEmptyList bs)
            {
                return (NonEmptyList)NonEmptyList.fromList(as.toList().zipWith(bs.toList(), f)).some();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((NonEmptyList)obj, (NonEmptyList)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipSetM(F2 f, Ord o)
    {
        return new F2(o, f) {

            public Set f(Set as, Set bs)
            {
                return Set.iterableSet(o, as.toStream().zipWith(bs.toStream(), f));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Set)obj, (Set)obj1);
            }

            final Ord val$o;
            final F2 val$f;

            
            {
                o = ord;
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipTreeM(F2 f)
    {
        return new F2(f) {

            public Tree f(final Tree ta, final Tree tb)
            {
                final F2 self = this;
                return Tree.node(f.f(ta.root(), tb.root()), new P1() {

                    public Stream _1()
                    {
                        return (Stream)F2Functions.zipStreamM(self).f(ta.subForest()._1(), tb.subForest()._1());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final F2 val$self;
                    final Tree val$ta;
                    final Tree val$tb;
                    final _cls20 this$0;

                    
                    {
                        this.this$0 = _cls20.this;
                        self = f2;
                        ta = tree;
                        tb = tree1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Tree)obj, (Tree)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipZipperM(F2 f)
    {
        return new F2(f) {

            public Zipper f(Zipper ta, Zipper tb)
            {
                F2 sf = F2Functions.zipStreamM(f);
                return Zipper.zipper((Stream)sf.f(ta.lefts(), tb.lefts()), f.f(ta.focus(), tb.focus()), (Stream)sf.f(ta.rights(), tb.rights()));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Zipper)obj, (Zipper)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 zipTreeZipperM(F2 f)
    {
        return new F2(f) {

            public TreeZipper f(TreeZipper ta, TreeZipper tb)
            {
                F2 sf = F2Functions.zipStreamM(F2Functions.treeM(f));
                F2 pf = F2Functions.zipStreamM(new F2() {

                    public P3 f(P3 pa, P3 pb)
                    {
                        return P.p(F2Functions.zipStreamM(F2Functions.treeM(_cls22.this.f)).f(pa._1(), pb._1()), _cls22.this.f.f(pa._2(), pb._2()), F2Functions.zipStreamM(F2Functions.treeM(_cls22.this.f)).f(pa._3(), pb._3()));
                    }

                    public volatile Object f(Object obj, Object obj1)
                    {
                        return f((P3)obj, (P3)obj1);
                    }

                    final _cls22 this$0;

                    
                    {
                        this.this$0 = _cls22.this;
                        super();
                    }
                }
);
                return TreeZipper.treeZipper((Tree)F2Functions.treeM(f).f(ta.p()._1(), tb.p()._1()), (Stream)sf.f(ta.lefts(), tb.lefts()), (Stream)sf.f(ta.rights(), tb.rights()), (Stream)pf.f(ta.p()._4(), tb.p()._4()));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((TreeZipper)obj, (TreeZipper)obj1);
            }

            final F2 val$f;

            
            {
                f = f2;
                super();
            }
        }
;
    }

    public static F2 contramapFirst(F2 target, F f)
    {
        class .Lambda._cls1
            implements F2
        {

            private static F2 get$Lambda(F2 f2, F f1)
            {
                return new .Lambda._cls1(f2, f1);
            }

            public Object f(Object obj, Object obj1)
            {
                return F2Functions.lambda$contramapFirst$48(arg$1, arg$2, obj, obj1);
            }

            public static F2 lambdaFactory$(F2 f2, F f1)
            {
                return new .Lambda._cls1(f2, f1);
            }

            private final F2 arg$1;
            private final F arg$2;

            private .Lambda._cls1(F2 f2, F f1)
            {
                arg$1 = f2;
                arg$2 = f1;
            }
        }

        return .Lambda._cls1.lambdaFactory.(target, f);
    }

    public static F2 contramapSecond(F2 target, F f)
    {
        class .Lambda._cls2
            implements F2
        {

            private static F2 get$Lambda(F2 f2, F f1)
            {
                return new .Lambda._cls2(f2, f1);
            }

            public Object f(Object obj, Object obj1)
            {
                return F2Functions.lambda$contramapSecond$49(arg$1, arg$2, obj, obj1);
            }

            public static F2 lambdaFactory$(F2 f2, F f1)
            {
                return new .Lambda._cls2(f2, f1);
            }

            private final F2 arg$1;
            private final F arg$2;

            private .Lambda._cls2(F2 f2, F f1)
            {
                arg$1 = f2;
                arg$2 = f1;
            }
        }

        return .Lambda._cls2.lambdaFactory.(target, f);
    }

    public static F2 contramap(F2 target, F f, F g)
    {
        return contramapSecond(contramapFirst(target, f), g);
    }

    public static F2 map(F2 target, F f)
    {
        class .Lambda._cls3
            implements F2
        {

            private static F2 get$Lambda(F f1, F2 f2)
            {
                return new .Lambda._cls3(f1, f2);
            }

            public Object f(Object obj, Object obj1)
            {
                return F2Functions.lambda$map$50(arg$1, arg$2, obj, obj1);
            }

            public static F2 lambdaFactory$(F f1, F2 f2)
            {
                return new .Lambda._cls3(f1, f2);
            }

            private final F arg$1;
            private final F2 arg$2;

            private .Lambda._cls3(F f1, F2 f2)
            {
                arg$1 = f1;
                arg$2 = f2;
            }
        }

        return .Lambda._cls3.lambdaFactory.(f, target);
    }

    private static Object lambda$map$50(F f1, F2 f2, Object a, Object b)
    {
        return f1.f(f2.f(a, b));
    }

    private static Object lambda$contramapSecond$49(F2 f2, F f1, Object a, Object z)
    {
        return f2.f(a, f1.f(z));
    }

    private static Object lambda$contramapFirst$48(F2 f2, F f1, Object z, Object b)
    {
        return f2.f(f1.f(z), b);
    }



}
