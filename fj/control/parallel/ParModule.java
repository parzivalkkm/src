// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParModule.java

package fj.control.parallel;

import fj.*;
import fj.data.*;
import fj.function.Effect1;

// Referenced classes of package fj.control.parallel:
//            Promise, Actor, Strategy

public final class ParModule
{

    private ParModule(Strategy strategy)
    {
        this.strategy = strategy;
    }

    public static ParModule parModule(Strategy u)
    {
        return new ParModule(u);
    }

    public Promise promise(P1 p)
    {
        return Promise.promise(strategy, p);
    }

    public F promise()
    {
        return new F() {

            public Promise f(P1 ap1)
            {
                return promise(ap1);
            }

            public volatile Object f(Object obj)
            {
                return f((P1)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public F promise(F f)
    {
        return F1Functions.promiseK(f, strategy);
    }

    public F promisePure()
    {
        return new F() {

            public F f(F abf)
            {
                return promise(abf);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public F2 promise(F2 f)
    {
        return P2.untuple(F1Functions.promiseK(F2Functions.tuple(f), strategy));
    }

    public Actor effect(Effect1 e)
    {
        return Actor.actor(strategy, e);
    }

    public F effect()
    {
        return new F() {

            public Actor f(Effect1 effect)
            {
                return ParModule.this.effect(effect);
            }

            public volatile Object f(Object obj)
            {
                return f((Effect1)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public Actor actor(Effect1 e)
    {
        return Actor.queueActor(strategy, e);
    }

    public F actor()
    {
        return new F() {

            public Actor f(Effect1 effect)
            {
                return actor(effect);
            }

            public volatile Object f(Object obj)
            {
                return f((Effect1)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public Promise sequence(List ps)
    {
        return Promise.sequence(strategy, ps);
    }

    public F sequenceList()
    {
        return new F() {

            public Promise f(List list)
            {
                return sequence(list);
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public Promise sequence(Stream ps)
    {
        return Promise.sequence(strategy, ps);
    }

    public F sequenceStream()
    {
        return new F() {

            public Promise f(Stream stream)
            {
                return sequence(stream);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
;
    }

    public Promise sequence(P1 p)
    {
        return Promise.sequence(strategy, p);
    }

    public Promise mapM(List as, F f)
    {
        return sequence(as.map(f));
    }

    public F mapList()
    {
        return Function.curry(new F2() {

            public Promise f(F f, List list)
            {
                return mapM(list, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (List)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise mapM(Stream as, F f)
    {
        return sequence(as.map(f));
    }

    public F mapStream()
    {
        return Function.curry(new F2() {

            public Promise f(F f, Stream stream)
            {
                return mapM(stream, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Stream)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise mapM(P1 a, F f)
    {
        return sequence(a.map(f));
    }

    public Promise parMap(List as, F f)
    {
        return mapM(as, promise(f));
    }

    public F parMapList()
    {
        return Function.curry(new F2() {

            public Promise f(F abf, List list)
            {
                return parMap(list, abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (List)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(NonEmptyList as, F f)
    {
        return mapM(as.toList(), promise(f)).fmap(new F() {

            public NonEmptyList f(List list)
            {
                return (NonEmptyList)NonEmptyList.fromList(list).some();
            }

            public volatile Object f(Object obj)
            {
                return f((List)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(Stream as, F f)
    {
        return mapM(as, promise(f));
    }

    public F parMapStream()
    {
        return Function.curry(new F2() {

            public Promise f(F abf, Stream stream)
            {
                return parMap(stream, abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Stream)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(Iterable as, F f)
    {
        return parMap(Stream.iterableStream(as), f).fmap(Function.vary(Function.identity()));
    }

    public F parMapIterable()
    {
        return Function.curry(new F2() {

            public Promise f(F abf, Iterable iterable)
            {
                return parMap(iterable, abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Iterable)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(Array as, F f)
    {
        return parMap(as.toStream(), f).fmap(new F() {

            public Array f(Stream stream)
            {
                return stream.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public F parMapArray()
    {
        return Function.curry(new F2() {

            public Promise f(F abf, Array array)
            {
                return parMap(array, abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Array)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(Zipper za, F f)
    {
        return parMap(za.rights(), f).apply(((Promise)promise(f).f(za.focus())).apply(parMap(za.lefts(), f).fmap(Function.curry(Zipper.zipper()))));
    }

    public Promise parMap(Tree ta, F f)
    {
        return mapM(ta.subForest(), (F)mapStream().f(parMapTree().f(f))).apply(((Promise)promise(f).f(ta.root())).fmap(Tree.node()));
    }

    public F parMapTree()
    {
        return Function.curry(new F2() {

            public Promise f(F abf, Tree tree)
            {
                return parMap(tree, abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Tree)obj1);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parMap(TreeZipper za, final F f)
    {
        final F tf = (F)Tree.fmap_().f(f);
        P4 p = za.p();
        return mapM((Stream)p._4(), new F() {

            public Promise f(P3 p3)
            {
                return parMap((Stream)p3._3(), tf).apply(((Promise)promise(f).f(p3._2())).apply(parMap((Stream)p3._1(), tf).fmap(P.p3())));
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final F val$tf;
            final F val$f;
            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                tf = f1;
                f = f2;
                super();
            }
        }
).apply(parMap(za.rights(), tf).apply(parMap(za.lefts(), tf).apply(parMap((Tree)p._1(), f).fmap(TreeZipper.treeZipper()))));
    }

    public Promise parFlatMap(List as, F f)
    {
        return parFoldMap(as, f, Monoid.listMonoid());
    }

    public Promise parFlatMap(Stream as, F f)
    {
        return parFoldMap(as, f, Monoid.streamMonoid());
    }

    public Promise parFlatMap(Array as, F f)
    {
        return parMap(as, f).fmap(Array.join());
    }

    public Promise parFlatMap(Iterable as, F f)
    {
        return parMap(as, f).fmap(IterableW.join()).fmap(Function.vary(Function.identity()));
    }

    public Promise parZipWith(List as, List bs, F f)
    {
        return sequence(as.zipWith(bs, promise(Function.uncurryF2(f))));
    }

    public Promise parZipWith(Stream as, Stream bs, F f)
    {
        return sequence(as.zipWith(bs, promise(Function.uncurryF2(f))));
    }

    public Promise parZipWith(Array as, Array bs, F f)
    {
        return parZipWith(as.toStream(), bs.toStream(), f).fmap(new F() {

            public Array f(Stream stream)
            {
                return stream.toArray();
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                super();
            }
        }
);
    }

    public Promise parZipWith(Iterable as, Iterable bs, F f)
    {
        return parZipWith(Stream.iterableStream(as), Stream.iterableStream(bs), f).fmap(Function.vary(Function.identity()));
    }

    public Promise parFoldMap(Stream as, F map, Monoid reduce)
    {
        return as.isEmpty() ? promise(P.p(reduce.zero())) : (Promise)as.map(promise(map)).foldLeft1(Promise.liftM2(reduce.sum()));
    }

    public Promise parFoldMap(Stream as, F map, final Monoid reduce, final F chunking)
    {
        return parMap(Stream.unfold(new F() {

            public Option f(Stream stream)
            {
                return stream.isEmpty() ? Option.none() : Option.some(chunking.f(stream));
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final F val$chunking;
            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                chunking = f1;
                super();
            }
        }
, as), (F)Stream.map_().f(map)).bind(new F() {

            public Promise f(Stream stream)
            {
                return parMap(stream, reduce.sumLeftS()).fmap(reduce.sumLeftS());
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final Monoid val$reduce;
            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                reduce = monoid;
                super();
            }
        }
);
    }

    public Promise parFoldMap(Iterable as, F map, Monoid reduce, final F chunking)
    {
        return parFoldMap(Stream.iterableStream(as), map, reduce, new F() {

            public P2 f(Stream stream)
            {
                F is = new F() {

                    public Stream f(Iterable iterable)
                    {
                        return Stream.iterableStream(iterable);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Iterable)obj);
                    }

                    final _cls20 this$1;

                    
                    {
                        this.this$1 = _cls20.this;
                        super();
                    }
                }
;
                return ((P2)chunking.f(stream)).map1(is).map2(is);
            }

            public volatile Object f(Object obj)
            {
                return f((Stream)obj);
            }

            final F val$chunking;
            final ParModule this$0;

            
            {
                this.this$0 = ParModule.this;
                chunking = f1;
                super();
            }
        }
);
    }

    public Promise parFoldMap(Iterable as, F map, Monoid reduce)
    {
        return parFoldMap(Stream.iterableStream(as), map, reduce);
    }

    public Promise parExtend(Zipper za, F f)
    {
        return parMap(za.positions(), f);
    }

    public Promise parExtend(Tree ta, F f)
    {
        return parMap(ta.cojoin(), f);
    }

    public Promise parExtend(TreeZipper za, F f)
    {
        return parMap(za.positions(), f);
    }

    public Promise parExtend(NonEmptyList as, F f)
    {
        return parMap(as.tails(), f);
    }

    private final Strategy strategy;
}
