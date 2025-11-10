// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeZipper.java

package fj.data;

import fj.*;
import fj.function.Booleans;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Tree, Stream, Option

public final class TreeZipper
    implements Iterable
{

    public Iterator iterator()
    {
        return positions().toTree().iterator();
    }

    private TreeZipper(Tree tree, Stream lefts, Stream rights, Stream parents)
    {
        this.tree = tree;
        this.lefts = lefts;
        this.rights = rights;
        this.parents = parents;
    }

    public static TreeZipper treeZipper(Tree tree, Stream lefts, Stream rights, Stream parents)
    {
        return new TreeZipper(tree, lefts, rights, parents);
    }

    public static F treeZipper()
    {
        return Function.curry(new F4() {

            public TreeZipper f(Tree tree, Stream lefts, Stream rights, Stream parents)
            {
                return TreeZipper.treeZipper(tree, lefts, rights, parents);
            }

            public volatile Object f(Object obj, Object obj1, Object obj2, Object obj3)
            {
                return f((Tree)obj, (Stream)obj1, (Stream)obj2, (Stream)obj3);
            }

        }
);
    }

    public P4 p()
    {
        return P.p(tree, lefts, rights, parents);
    }

    public static F p_()
    {
        return new F() {

            public P4 f(TreeZipper a)
            {
                return a.p();
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

        }
;
    }

    public static Equal eq(Equal e)
    {
        return Equal.p4Equal(Equal.treeEqual(e), Equal.streamEqual(Equal.treeEqual(e)), Equal.streamEqual(Equal.treeEqual(e)), Equal.streamEqual(Equal.p3Equal(Equal.streamEqual(Equal.treeEqual(e)), e, Equal.streamEqual(Equal.treeEqual(e))))).comap(p_());
    }

    public static Show show(Show s)
    {
        return Show.p4Show(Show.treeShow(s), Show.streamShow(Show.treeShow(s)), Show.streamShow(Show.treeShow(s)), Show.streamShow(Show.p3Show(Show.streamShow(Show.treeShow(s)), s, Show.streamShow(Show.treeShow(s))))).comap(p_());
    }

    private static Stream combChildren(Stream ls, Tree t, Stream rs)
    {
        return (Stream)ls.foldLeft(Function.compose(Function.flip(Stream.cons()), P.p1()), Stream.cons(t, P.p(rs)));
    }

    public Option parent()
    {
        if(parents.isEmpty())
        {
            return Option.none();
        } else
        {
            P3 p = (P3)parents.head();
            return Option.some(treeZipper(Tree.node(p._2(), combChildren(lefts, tree, rights)), (Stream)p._1(), (Stream)p._3(), (Stream)parents.tail()._1()));
        }
    }

    public TreeZipper root()
    {
        return (TreeZipper)parent().option(this, root_());
    }

    public static F root_()
    {
        return new F() {

            public TreeZipper f(TreeZipper a)
            {
                return a.root();
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

        }
;
    }

    public Option left()
    {
        return lefts.isEmpty() ? Option.none() : Option.some(treeZipper((Tree)lefts.head(), (Stream)lefts.tail()._1(), rights.cons(tree), parents));
    }

    public Option right()
    {
        return rights.isEmpty() ? Option.none() : Option.some(treeZipper((Tree)rights.head(), lefts.cons(tree), (Stream)rights.tail()._1(), parents));
    }

    public Option firstChild()
    {
        Stream ts = (Stream)tree.subForest()._1();
        return ts.isEmpty() ? Option.none() : Option.some(treeZipper((Tree)ts.head(), Stream.nil(), (Stream)ts.tail()._1(), downParents()));
    }

    public Option lastChild()
    {
        Stream ts = ((Stream)tree.subForest()._1()).reverse();
        return ts.isEmpty() ? Option.none() : Option.some(treeZipper((Tree)ts.head(), (Stream)ts.tail()._1(), Stream.nil(), downParents()));
    }

    public Option getChild(int n)
    {
        Option r = Option.none();
        for(Iterator iterator1 = splitChildren(Stream.nil(), (Stream)tree.subForest()._1(), n).iterator(); iterator1.hasNext();)
        {
            P2 lr = (P2)iterator1.next();
            r = Option.some(treeZipper((Tree)((Stream)lr._1()).head(), (Stream)((Stream)lr._1()).tail()._1(), (Stream)lr._2(), downParents()));
        }

        return r;
    }

    public Option findChild(final F p)
    {
        Option r = Option.none();
        F2 split = new F2() {

            public Option f(Stream acc, Stream xs)
            {
                return xs.isNotEmpty() ? ((Boolean)p.f(xs.head())).booleanValue() ? Option.some(P.p(acc, xs.head(), xs.tail()._1())) : f(acc.cons(xs.head()), (Stream)xs.tail()._1()) : Option.none();
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Stream)obj, (Stream)obj1);
            }

            final F val$p;
            final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                p = f1;
                super();
            }
        }
;
        Stream subforest = (Stream)tree.subForest()._1();
        if(subforest.isNotEmpty())
        {
            for(Iterator iterator1 = ((Option)split.f(Stream.nil(), subforest)).iterator(); iterator1.hasNext();)
            {
                P3 ltr = (P3)iterator1.next();
                r = Option.some(treeZipper((Tree)ltr._2(), (Stream)ltr._1(), (Stream)ltr._3(), downParents()));
            }

        }
        return r;
    }

    private Stream downParents()
    {
        return parents.cons(P.p(lefts, tree.root(), rights));
    }

    private static Option splitChildren(Stream acc, Stream xs, int n)
    {
        return n != 0 ? xs.isNotEmpty() ? splitChildren(acc.cons(xs.head()), (Stream)xs.tail()._1(), n - 1) : Option.none() : Option.some(P.p(acc, xs));
    }

    private static Stream lp3nil()
    {
        return Stream.nil();
    }

    public static TreeZipper fromTree(Tree t)
    {
        return treeZipper(t, Stream.nil(), Stream.nil(), lp3nil());
    }

    public static Option fromForest(Stream ts)
    {
        return ts.isNotEmpty() ? Option.some(treeZipper((Tree)ts.head(), Stream.nil(), (Stream)ts.tail()._1(), lp3nil())) : Option.none();
    }

    public Tree toTree()
    {
        return root().tree;
    }

    public Stream toForest()
    {
        TreeZipper r = root();
        return combChildren(r.lefts, r.tree, r.rights);
    }

    public Tree focus()
    {
        return tree;
    }

    public Stream lefts()
    {
        return lefts;
    }

    public Stream rights()
    {
        return rights;
    }

    public boolean isRoot()
    {
        return parents.isEmpty();
    }

    public boolean isFirst()
    {
        return lefts.isEmpty();
    }

    public boolean isLast()
    {
        return rights.isEmpty();
    }

    public boolean isLeaf()
    {
        return ((Stream)tree.subForest()._1()).isEmpty();
    }

    public boolean isChild()
    {
        return !isRoot();
    }

    public boolean hasChildren()
    {
        return !isLeaf();
    }

    public TreeZipper setTree(Tree t)
    {
        return treeZipper(t, lefts, rights, parents);
    }

    public TreeZipper modifyTree(F f)
    {
        return setTree((Tree)f.f(tree));
    }

    public TreeZipper modifyLabel(F f)
    {
        return setLabel(f.f(getLabel()));
    }

    public TreeZipper setLabel(final Object v)
    {
        return modifyTree(new F() {

            public Tree f(Tree t)
            {
                return Tree.node(v, t.subForest());
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

            final Object val$v;
            final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                v = obj;
                super();
            }
        }
);
    }

    public Object getLabel()
    {
        return tree.root();
    }

    public TreeZipper insertLeft(Tree t)
    {
        return treeZipper(t, lefts, rights.cons(tree), parents);
    }

    public TreeZipper insertRight(Tree t)
    {
        return treeZipper(t, lefts.cons(tree), rights, parents);
    }

    public TreeZipper insertDownFirst(Tree t)
    {
        return treeZipper(t, Stream.nil(), (Stream)tree.subForest()._1(), downParents());
    }

    public TreeZipper insertDownLast(Tree t)
    {
        return treeZipper(t, ((Stream)tree.subForest()._1()).reverse(), Stream.nil(), downParents());
    }

    public Option insertDownAt(int n, Tree t)
    {
        Option r = Option.none();
        for(Iterator iterator1 = splitChildren(Stream.nil(), (Stream)tree.subForest()._1(), n).iterator(); iterator1.hasNext();)
        {
            P2 lr = (P2)iterator1.next();
            r = Option.some(treeZipper(t, (Stream)lr._1(), (Stream)lr._2(), downParents()));
        }

        return r;
    }

    public Option delete()
    {
        Option r = Option.none();
        if(rights.isNotEmpty())
            r = Option.some(treeZipper((Tree)rights.head(), lefts, (Stream)rights.tail()._1(), parents));
        else
        if(lefts.isNotEmpty())
        {
            r = Option.some(treeZipper((Tree)lefts.head(), (Stream)lefts.tail()._1(), rights, parents));
        } else
        {
            for(Iterator iterator1 = parent().iterator(); iterator1.hasNext();)
            {
                TreeZipper loc = (TreeZipper)iterator1.next();
                r = Option.some(loc.modifyTree(new F() {

                    public Tree f(Tree t)
                    {
                        return Tree.node(t.root(), Stream.nil());
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((Tree)obj);
                    }

                    final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                super();
            }
                }
));
            }

        }
        return r;
    }

    public TreeZipper zipWithFocus()
    {
        F f = (F)Function.flip(P.p2()).f(Boolean.valueOf(false));
        return map(f).modifyLabel(P2.map2_(Booleans.not));
    }

    public TreeZipper map(final F f)
    {
        F g = (F)Tree.fmap_().f(f);
        final F h = (F)Stream.map_().f(g);
        return treeZipper(tree.fmap(f), lefts.map(g), rights.map(g), parents.map(new F() {

            public P3 f(P3 p)
            {
                return p.map1(h).map2(f).map3(h);
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final F val$h;
            final F val$f;
            final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                h = f1;
                f = f2;
                super();
            }
        }
));
    }

    public static F fromTree()
    {
        return new F() {

            public TreeZipper f(Tree t)
            {
                return TreeZipper.fromTree(t);
            }

            public volatile Object f(Object obj)
            {
                return f((Tree)obj);
            }

        }
;
    }

    public static F left_()
    {
        return new F() {

            public Option f(TreeZipper z)
            {
                return z.left();
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

        }
;
    }

    public static F right_()
    {
        return new F() {

            public Option f(TreeZipper z)
            {
                return z.right();
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

        }
;
    }

    public TreeZipper positions()
    {
        Tree t = (Tree)Tree.unfoldTree(dwn()).f(this);
        Stream l = uf(left_());
        Stream r = uf(right_());
        Stream p = Stream.unfold(new F() {

            public Option f(Option o)
            {
                Option r = Option.none();
                for(Iterator iterator1 = o.iterator(); iterator1.hasNext();)
                {
                    TreeZipper z = (TreeZipper)iterator1.next();
                    r = Option.some(P.p(P.p(z.uf(TreeZipper.left_()), z, z.uf(TreeZipper.right_())), z.parent()));
                }

                return r;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                super();
            }
        }
, parent());
        return treeZipper(t, l, r, p);
    }

    private Stream uf(final F f)
    {
        return Stream.unfold(new F() {

            public Option f(Option o)
            {
                Option r = Option.none();
                for(Iterator iterator1 = o.iterator(); iterator1.hasNext();)
                {
                    TreeZipper c = (TreeZipper)iterator1.next();
                    r = Option.some(P.p(Tree.unfoldTree(TreeZipper.dwn()).f(c), f.f(c)));
                }

                return r;
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

            final F val$f;
            final TreeZipper this$0;

            
            {
                this.this$0 = TreeZipper.this;
                f = f1;
                super();
            }
        }
, f.f(this));
    }

    private static F dwn()
    {
        return new F() {

            public P2 f(TreeZipper tz)
            {
                return P.p(tz, tz. new P1() {

                    private F fwd()
                    {
                        return new F() {

                            public Option f(Option o)
                            {
                                Option r = Option.none();
                                for(Iterator iterator1 = o.iterator(); iterator1.hasNext();)
                                {
                                    TreeZipper c = (TreeZipper)iterator1.next();
                                    r = Option.some(P.p(c, c.right()));
                                }

                                return r;
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((Option)obj);
                            }

                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            super();
                        }
                        }
;
                    }

                    public Stream _1()
                    {
                        return Stream.unfold(fwd(), tz.firstChild());
                    }

                    public volatile Object _1()
                    {
                        return _1();
                    }

                    final TreeZipper val$tz;
                    final _cls13 this$0;


// JavaClassFileOutputException: Invalid index accessing method local variables table of <init>
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((TreeZipper)obj);
            }

        }
;
    }

    public TreeZipper cobind(F f)
    {
        return positions().map(f);
    }

    public static F2 findChild()
    {
        return new F2() {

            public Option f(F f, TreeZipper az)
            {
                return az.findChild(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (TreeZipper)obj1);
            }

        }
;
    }

    public TreeZipper zipWith(TreeZipper bs, F2 f)
    {
        return (TreeZipper)F2Functions.zipTreeZipperM(f).f(this, bs);
    }

    public TreeZipper zipWith(TreeZipper bs, F f)
    {
        return zipWith(bs, Function.uncurryF2(f));
    }

    private final Tree tree;
    private final Stream lefts;
    private final Stream rights;
    private final Stream parents;


}
