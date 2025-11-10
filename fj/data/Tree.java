// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tree.java

package fj.data;

import fj.*;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Stream, List

public final class Tree
    implements Iterable
{

    public Iterator iterator()
    {
        return flatten().iterator();
    }

    private Tree(Object root, P1 subForest)
    {
        this.root = root;
        this.subForest = subForest;
    }

    public static Tree leaf(Object root)
    {
        return node(root, Stream.nil());
    }

    public static Tree node(Object root, P1 forest)
    {
        return new Tree(root, forest);
    }

    public static Tree node(Object root, Stream forest)
    {
        return new Tree(root, P.p(forest));
    }

    public static Tree node(Object root, List forest)
    {
        return node(root, forest.toStream());
    }

    public static F node()
    {
        return Function.curry(new F2() {

            public Tree f(Object a, P1 p1)
            {
                return Tree.node(a, p1);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (P1)obj1);
            }

        }
);
    }

    public Object root()
    {
        return root;
    }

    public P1 subForest()
    {
        return subForest;
    }

    public static F root_()
    {
        return new F() {

            public Object f(Tree a)
            {
                return a.root();
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

        }
;
    }

    public static F subForest_()
    {
        return new F() {

            public P1 f(Tree a)
            {
                return a.subForest();
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

        }
;
    }

    public Stream flatten()
    {
        F2 squish = new F2() {

            public Stream f(Tree t, P1 xs)
            {
                return Stream.cons(t.root(), t.subForest().map((F)((F)Stream.foldRight().f(F2Functions.curry(this))).f(xs._1())));
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Tree)obj, (P1)obj1);
            }

            final Tree this$0;

            
            {
                this.this$0 = Tree.this;
                super();
            }
        }
;
        return (Stream)squish.f(this, P.p(Stream.nil()));
    }

    public static F flatten_()
    {
        return new F() {

            public Stream f(Tree t)
            {
                return t.flatten();
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

        }
;
    }

    public Stream levels()
    {
        F flatSubForests = (F)Stream.bind_().f(Function.compose(P1.__1(), subForest_()));
        F roots = (F)Stream.map_().f(root_());
        return Stream.iterateWhile(flatSubForests, Stream.isNotEmpty_(), Stream.single(this)).map(roots);
    }

    public Tree fmap(F f)
    {
        return node(f.f(root()), subForest().map((F)Stream.map_().f(fmap_().f(f))));
    }

    public static F fmap_()
    {
        return new F() {

            public F f(final F f)
            {
                return new F() {

                    public Tree f(Tree a)
                    {
                        return a.fmap(f);
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Tree)obj);
                    }

                    final F val$f;
                    final _cls6 this$0;

                    
                    {
                        this.this$0 = _cls6.this;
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

    public Object foldMap(F f, Monoid m)
    {
        return m.sum(f.f(root()), m.sumRight(((Stream)subForest()._1()).map(foldMap_(f, m)).toList()));
    }

    public Collection toCollection()
    {
        return flatten().toCollection();
    }

    public static F foldMap_(F f, Monoid m)
    {
        return new F(f, m) {

            public Object f(Tree t)
            {
                return t.foldMap(f, m);
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final F val$f;
            final Monoid val$m;

            
            {
                f = f1;
                m = monoid;
                super();
            }
        }
;
    }

    public static F unfoldTree(F f)
    {
        return new F(f) {

            public Tree f(Object b)
            {
                P2 p = (P2)f.f(b);
                return Tree.node(p._1(), ((P1)p._2()).map((F)Stream.map_().f(Tree.unfoldTree(f))));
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

    public Tree cobind(final F f)
    {
        return (Tree)unfoldTree(new F() {

            public P2 f(Tree t)
            {
                return P.p(f.f(t), t.subForest());
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final F val$f;
            final Tree this$0;

            
            {
                this.this$0 = Tree.this;
                f = f1;
                super();
            }
        }
).f(this);
    }

    public Tree cojoin()
    {
        F id = Function.identity();
        return cobind(id);
    }

    private static Stream drawSubTrees(Show s, Stream ts)
    {
        return ts.isEmpty() ? Stream.nil() : ((Stream)ts.tail()._1()).isEmpty() ? shift("`- ", "   ", ((Tree)ts.head()).drawTree(s)).cons("|") : shift("+- ", "|  ", ((Tree)ts.head()).drawTree(s)).append(drawSubTrees(s, (Stream)ts.tail()._1()));
    }

    private static Stream shift(String f, String o, Stream s)
    {
        return Stream.repeat(o).cons(f).zipWith(s, Monoid.stringMonoid.sum());
    }

    private Stream drawTree(Show s)
    {
        return drawSubTrees(s, (Stream)subForest._1()).cons(s.showS(root));
    }

    public String draw(Show s)
    {
        return (String)Monoid.stringMonoid.join(drawTree(s), "\n");
    }

    public static Show show2D(Show s)
    {
        return Show.showS(new F(s) {

            public String f(Tree tree)
            {
                return tree.draw(s);
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final Show val$s;

            
            {
                s = show;
                super();
            }
        }
);
    }

    public Tree zipWith(Tree bs, F2 f)
    {
        return (Tree)F2Functions.zipTreeM(f).f(this, bs);
    }

    public Tree zipWith(Tree bs, F f)
    {
        return zipWith(bs, Function.uncurryF2(f));
    }

    public static Tree bottomUp(Tree t, F f)
    {
        F recursiveCall = new F(f) {

            public Tree f(Tree a)
            {
                return Tree.bottomUp(a, f);
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
;
        Stream tbs = ((Stream)t.subForest()._1()).map(recursiveCall);
        return node(f.f(P.p(t.root(), tbs.map(getRoot()))), tbs);
    }

    private static F getRoot()
    {
        return new F() {

            public Object f(Tree a)
            {
                return a.root();
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

        }
;
    }

    private final Object root;
    private final P1 subForest;
}
