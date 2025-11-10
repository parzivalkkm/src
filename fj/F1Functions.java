// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   F1Functions.java

package fj;

import fj.control.parallel.Actor;
import fj.control.parallel.Promise;
import fj.control.parallel.Strategy;
import fj.data.Array;
import fj.data.Either;
import fj.data.IterableW;
import fj.data.List;
import fj.data.NonEmptyList;
import fj.data.Option;
import fj.data.Set;
import fj.data.Stream;
import fj.data.Tree;
import fj.data.TreeZipper;
import fj.data.Validation;
import fj.data.Zipper;
import java.lang.invoke.MethodHandles;
import java.util.*;
import java.util.concurrent.*;

// Referenced classes of package fj:
//            P, F, P2, P1, 
//            Ord, Monoid, Unit, Show, 
//            Hash, Equal

public class F1Functions
{

    public F1Functions()
    {
    }

    public static F o(F f, F g)
    {
        return new F(f, g) {

            public Object f(Object c)
            {
                return f.f(g.f(c));
            }

            final F val$f;
            final F val$g;

            
            {
                f = f1;
                g = f2;
                super();
            }
        }
;
    }

    public static F o(F f)
    {
        return new F(f) {

            public F f(F g)
            {
                return F1Functions.o(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F andThen(F f, F g)
    {
        return o(g, f);
    }

    public static F andThen(F f)
    {
        return new F(f) {

            public F f(F g)
            {
                return F1Functions.andThen(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F bind(F f, F g)
    {
        return new F(g, f) {

            public Object f(Object a)
            {
                return ((F)g.f(f.f(a))).f(a);
            }

            final F val$g;
            final F val$f;

            
            {
                g = f1;
                f = f2;
                super();
            }
        }
;
    }

    public static F bind(F f)
    {
        return new F(f) {

            public F f(F g)
            {
                return F1Functions.bind(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F apply(F f, F g)
    {
        return new F(g, f) {

            public Object f(Object a)
            {
                return ((F)g.f(a)).f(f.f(a));
            }

            final F val$g;
            final F val$f;

            
            {
                g = f1;
                f = f2;
                super();
            }
        }
;
    }

    public static F apply(F f)
    {
        return new F(f) {

            public F f(F g)
            {
                return F1Functions.apply(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F on(F f, F g)
    {
        return new F(g, f) {

            public F f(final Object a1)
            {
                return new F() {

                    public Object f(Object a2)
                    {
                        return ((F)g.f(_cls8.this.f.f(a1))).f(_cls8.this.f.f(a2));
                    }

                    final Object val$a1;
                    final _cls8 this$0;

                    
                    {
                        this.this$0 = _cls8.this;
                        a1 = obj;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$g;
            final F val$f;

            
            {
                g = f1;
                f = f2;
                super();
            }
        }
;
    }

    public static F on(F f)
    {
        return new F(f) {

            public F f(F g)
            {
                return F1Functions.on(f, g);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F lazy(F f)
    {
        return new F(f) {

            public P1 f(final Object a)
            {
                return new P1() {

                    public Object _1()
                    {
                        return f.f(a);
                    }

                    final Object val$a;
                    final _cls10 this$0;

                    
                    {
                        this.this$0 = _cls10.this;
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

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static P1 f(F f, Object a)
    {
        class .Lambda._cls1
            implements F
        {

            private static F get$Lambda(F f1, Object obj)
            {
                return new .Lambda._cls1(f1, obj);
            }

            public Object f(Object obj)
            {
                return F1Functions.lambda$f$61(arg$1, arg$2, (Unit)obj);
            }

            public static F lambdaFactory$(F f1, Object obj)
            {
                return new .Lambda._cls1(f1, obj);
            }

            private final F arg$1;
            private final Object arg$2;

            private .Lambda._cls1(F f1, Object obj)
            {
                arg$1 = f1;
                arg$2 = obj;
            }
        }

        return P.lazy(.Lambda._cls1.lambdaFactory.(f, a));
    }

    public static F mapP1(F f)
    {
        return new F(f) {

            public P1 f(P1 p)
            {
                return p.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F optionK(F f)
    {
        return new F(f) {

            public Option f(Object a)
            {
                return Option.some(f.f(a));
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

    public static F mapOption(F f)
    {
        return new F(f) {

            public Option f(Option o)
            {
                return o.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F listK(F f)
    {
        return new F(f) {

            public List f(Object a)
            {
                return List.single(f.f(a));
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

    public static F mapList(F f)
    {
        return new F(f) {

            public List f(List x)
            {
                return x.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F streamK(F f)
    {
        return new F(f) {

            public Stream f(Object a)
            {
                return Stream.single(f.f(a));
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

    public static F mapStream(F f)
    {
        return new F(f) {

            public Stream f(Stream x)
            {
                return x.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F arrayK(F f)
    {
        return new F(f) {

            public Array f(Object a)
            {
                return Array.single(f.f(a));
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

    public static F mapArray(F f)
    {
        return new F(f) {

            public Array f(Array x)
            {
                return x.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Array)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F comapActor(F f)
    {
        return new F(f) {

            public Actor f(Actor a)
            {
                return a.comap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Actor)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F promiseK(F f, Strategy s)
    {
        return Promise.promise(s, f);
    }

    public static F mapPromise(F f)
    {
        return new F(f) {

            public Promise f(Promise p)
            {
                return p.fmap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Promise)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F eitherLeftK(F f)
    {
        return o(Either.left_(), f);
    }

    public static F eitherRightK(F f)
    {
        return o(Either.right_(), f);
    }

    public static F mapLeft(F f)
    {
        return (F)Either.leftMap_().f(f);
    }

    public static F mapRight(F f)
    {
        return (F)Either.rightMap_().f(f);
    }

    public static F onLeft(F f)
    {
        return new F(f) {

            public Object f(Either either)
            {
                return either.left().on(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F onRight(F f)
    {
        return new F(f) {

            public Object f(Either either)
            {
                return either.right().on(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Either)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F iterableK(F f)
    {
        return (F)IterableW.arrow().f(f);
    }

    public static F mapIterable(F f)
    {
        return o((F)IterableW.map().f(f), IterableW.wrap());
    }

    public static F nelK(F f)
    {
        return o(NonEmptyList.nel(), f);
    }

    public static F mapNel(F f)
    {
        return new F(f) {

            public NonEmptyList f(NonEmptyList list)
            {
                return list.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((NonEmptyList)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F setK(F f, Ord o)
    {
        return new F(o, f) {

            public Set f(Object a)
            {
                return Set.single(o, f.f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Ord val$o;
            final F val$f;

            
            {
                o = ord;
                f = f1;
                super();
            }
        }
;
    }

    public static F mapSet(F f, Ord o)
    {
        return new F(o, f) {

            public Set f(Set set)
            {
                return set.map(o, f);
            }

            public volatile Object f(Object obj)
            {
                return f((Set)obj);
            }

            final Ord val$o;
            final F val$f;

            
            {
                o = ord;
                f = f1;
                super();
            }
        }
;
    }

    public static F treeK(F f)
    {
        return new F(f) {

            public Tree f(Object a)
            {
                return Tree.leaf(f.f(a));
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

    public static F mapTree(F f)
    {
        return (F)Tree.fmap_().f(f);
    }

    public static F foldMapTree(F f, Monoid m)
    {
        return Tree.foldMap_(f, m);
    }

    public static F treeZipperK(F f)
    {
        return andThen(treeK(f), TreeZipper.fromTree());
    }

    public static F mapTreeZipper(F f)
    {
        return new F(f) {

            public TreeZipper f(TreeZipper zipper)
            {
                return zipper.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F failK(F f)
    {
        return new F(f) {

            public Validation f(Object a)
            {
                return Validation.fail(f.f(a));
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

    public static F successK(F f)
    {
        return new F(f) {

            public Validation f(Object a)
            {
                return Validation.success(f.f(a));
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

    public static F mapFail(F f)
    {
        return new F(f) {

            public Validation f(Validation validation)
            {
                return validation.f().map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F mapSuccess(F f)
    {
        return new F(f) {

            public Validation f(Validation validation)
            {
                return validation.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F onFail(F f)
    {
        return new F(f) {

            public Object f(Validation v)
            {
                return v.f().on(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F onSuccess(F f)
    {
        return new F(f) {

            public Object f(Validation v)
            {
                return v.on(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Validation)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F zipperK(F f)
    {
        return andThen(streamK(f), new F() {

            public Zipper f(Stream stream)
            {
                return (Zipper)Zipper.fromStream(stream).some();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

        }
);
    }

    public static F mapZipper(F f)
    {
        return new F(f) {

            public Zipper f(Zipper zipper)
            {
                return zipper.map(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Zipper)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F comapEqual(F f)
    {
        return new F(f) {

            public Equal f(Equal equal)
            {
                return equal.comap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Equal)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F comapHash(F f)
    {
        return new F(f) {

            public Hash f(Hash hash)
            {
                return hash.comap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Hash)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F comapShow(F f)
    {
        return new F(f) {

            public Show f(Show s)
            {
                return s.comap(f);
            }

            public volatile Object f(Object obj)
            {
                return f((Show)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static F mapFst(F f)
    {
        return P2.map1_(f);
    }

    public static F mapSnd(F f)
    {
        return P2.map2_(f);
    }

    public static F mapBoth(F f)
    {
        return new F(f) {

            public P2 f(P2 aap2)
            {
                return P2.map(f, aap2);
            }

            public volatile Object f(Object obj)
            {
                return f((P2)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
    }

    public static SynchronousQueue mapJ(F f, SynchronousQueue as)
    {
        SynchronousQueue bs = new SynchronousQueue();
        bs.addAll(Stream.iterableStream(as).map(f).toCollection());
        return bs;
    }

    public static PriorityBlockingQueue mapJ(F f, PriorityBlockingQueue as)
    {
        return new PriorityBlockingQueue(Stream.iterableStream(as).map(f).toCollection());
    }

    public static LinkedBlockingQueue mapJ(F f, LinkedBlockingQueue as)
    {
        return new LinkedBlockingQueue(Stream.iterableStream(as).map(f).toCollection());
    }

    public static CopyOnWriteArraySet mapJ(F f, CopyOnWriteArraySet as)
    {
        return new CopyOnWriteArraySet(Stream.iterableStream(as).map(f).toCollection());
    }

    public static CopyOnWriteArrayList mapJ(F f, CopyOnWriteArrayList as)
    {
        return new CopyOnWriteArrayList(Stream.iterableStream(as).map(f).toCollection());
    }

    public static ConcurrentLinkedQueue mapJ(F f, ConcurrentLinkedQueue as)
    {
        return new ConcurrentLinkedQueue(Stream.iterableStream(as).map(f).toCollection());
    }

    public static ArrayBlockingQueue mapJ(F f, ArrayBlockingQueue as)
    {
        ArrayBlockingQueue bs = new ArrayBlockingQueue(as.size());
        bs.addAll(Stream.iterableStream(as).map(f).toCollection());
        return bs;
    }

    public static TreeSet mapJ(F f, TreeSet as)
    {
        return new TreeSet(Stream.iterableStream(as).map(f).toCollection());
    }

    public static PriorityQueue mapJ(F f, PriorityQueue as)
    {
        return new PriorityQueue(Stream.iterableStream(as).map(f).toCollection());
    }

    public static LinkedList mapJ(F f, LinkedList as)
    {
        return new LinkedList(Stream.iterableStream(as).map(f).toCollection());
    }

    public static ArrayList mapJ(F f, ArrayList as)
    {
        return new ArrayList(Stream.iterableStream(as).map(f).toCollection());
    }

    public static F map(F target, F f)
    {
        return andThen(target, f);
    }

    public static F contramap(F target, F f)
    {
        return andThen(f, target);
    }

    private static Object lambda$f$61(F f1, Object obj, Unit u)
    {
        return f1.f(obj);
    }

}
