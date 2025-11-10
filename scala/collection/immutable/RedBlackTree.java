// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RedBlackTree.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.*;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction2;

// Referenced classes of package scala.collection.immutable:
//            RedBlackTree$, Stream, List, IndexedSeq, 
//            Set, Vector, Map

public final class RedBlackTree
{
    public static abstract class Tree
        implements Serializable
    {

        public final Object key()
        {
            return key;
        }

        public final Object value()
        {
            return value;
        }

        public final Tree left()
        {
            return left;
        }

        public final Tree right()
        {
            return right;
        }

        public final int count()
        {
            return count;
        }

        public abstract Tree black();

        public abstract Tree red();

        private final Object key;
        private final Object value;
        private final Tree left;
        private final Tree right;
        private final int count;

        public Tree(Object key, Object value, Tree left, Tree right)
        {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
            super();
            count = 1 + RedBlackTree$.MODULE$.count(left) + RedBlackTree$.MODULE$.count(right);
        }
    }

    public static class RedTree extends Tree
    {

        public Tree black()
        {
            Tree tree1 = super.right();
            Tree tree = super.left();
            Object obj1 = super.value();
            Object obj = super.key();
            BlackTree. 1 = BlackTree..MODULE.;
            return new BlackTree(obj, obj1, tree, tree1);
        }

        public Tree red()
        {
            return this;
        }

        public String toString()
        {
            return (new StringBuilder()).append("RedTree(").append(super.key()).append(", ").append(super.value()).append(", ").append(super.left()).append(", ").append(super.right()).append(")").toString();
        }

        public RedTree(Object key, Object value, Tree left, Tree right)
        {
            super(key, value, left, right);
        }
    }

    public static class RedTree.
        implements Serializable
    {

        public RedTree apply(Object key, Object value, Tree left, Tree right)
        {
            return new RedTree(key, value, left, right);
        }

        public Some unapply(RedTree t)
        {
            return new Some(new Tuple4(t.key(), t.value(), t.left(), t.right()));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final RedTree. MODULE$ = this;

        static 
        {
            new RedTree.();
        }

        public RedTree.()
        {
        }
    }

    public static class BlackTree extends Tree
    {

        public Tree black()
        {
            return this;
        }

        public Tree red()
        {
            Tree tree1 = super.right();
            Tree tree = super.left();
            Object obj1 = super.value();
            Object obj = super.key();
            RedTree. 1 = RedTree..MODULE.;
            return new RedTree(obj, obj1, tree, tree1);
        }

        public String toString()
        {
            return (new StringBuilder()).append("BlackTree(").append(super.key()).append(", ").append(super.value()).append(", ").append(super.left()).append(", ").append(super.right()).append(")").toString();
        }

        public BlackTree(Object key, Object value, Tree left, Tree right)
        {
            super(key, value, left, right);
        }
    }

    public static class BlackTree.
        implements Serializable
    {

        public BlackTree apply(Object key, Object value, Tree left, Tree right)
        {
            return new BlackTree(key, value, left, right);
        }

        public Some unapply(BlackTree t)
        {
            return new Some(new Tuple4(t.key(), t.value(), t.left(), t.right()));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final BlackTree. MODULE$ = this;

        static 
        {
            new BlackTree.();
        }

        public BlackTree.()
        {
        }
    }

    public static abstract class TreeIterator
        implements Iterator
    {

        public Iterator seq()
        {
            return scala.collection.Iterator.class.seq(this);
        }

        public boolean isEmpty()
        {
            return scala.collection.Iterator.class.isEmpty(this);
        }

        public boolean isTraversableAgain()
        {
            return scala.collection.Iterator.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return scala.collection.Iterator.class.hasDefiniteSize(this);
        }

        public Iterator take(int n)
        {
            return scala.collection.Iterator.class.take(this, n);
        }

        public Iterator drop(int n)
        {
            return scala.collection.Iterator.class.drop(this, n);
        }

        public Iterator slice(int from, int until)
        {
            return scala.collection.Iterator.class.slice(this, from, until);
        }

        public Iterator map(Function1 f)
        {
            return scala.collection.Iterator.class.map(this, f);
        }

        public Iterator $plus$plus(Function0 that)
        {
            return scala.collection.Iterator.class.$plus$plus(this, that);
        }

        public Iterator flatMap(Function1 f)
        {
            return scala.collection.Iterator.class.flatMap(this, f);
        }

        public Iterator filter(Function1 p)
        {
            return scala.collection.Iterator.class.filter(this, p);
        }

        public boolean corresponds(GenTraversableOnce that, Function2 p)
        {
            return scala.collection.Iterator.class.corresponds(this, that, p);
        }

        public Iterator withFilter(Function1 p)
        {
            return scala.collection.Iterator.class.withFilter(this, p);
        }

        public Iterator filterNot(Function1 p)
        {
            return scala.collection.Iterator.class.filterNot(this, p);
        }

        public Iterator collect(PartialFunction pf)
        {
            return scala.collection.Iterator.class.collect(this, pf);
        }

        public Iterator scanLeft(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanLeft(this, z, op);
        }

        public Iterator scanRight(Object z, Function2 op)
        {
            return scala.collection.Iterator.class.scanRight(this, z, op);
        }

        public Iterator takeWhile(Function1 p)
        {
            return scala.collection.Iterator.class.takeWhile(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return scala.collection.Iterator.class.partition(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return scala.collection.Iterator.class.span(this, p);
        }

        public Iterator dropWhile(Function1 p)
        {
            return scala.collection.Iterator.class.dropWhile(this, p);
        }

        public Iterator zip(Iterator that)
        {
            return scala.collection.Iterator.class.zip(this, that);
        }

        public Iterator padTo(int len, Object elem)
        {
            return scala.collection.Iterator.class.padTo(this, len, elem);
        }

        public Iterator zipWithIndex()
        {
            return scala.collection.Iterator.class.zipWithIndex(this);
        }

        public Iterator zipAll(Iterator that, Object thisElem, Object thatElem)
        {
            return scala.collection.Iterator.class.zipAll(this, that, thisElem, thatElem);
        }

        public void foreach(Function1 f)
        {
            scala.collection.Iterator.class.foreach(this, f);
        }

        public boolean forall(Function1 p)
        {
            return scala.collection.Iterator.class.forall(this, p);
        }

        public boolean exists(Function1 p)
        {
            return scala.collection.Iterator.class.exists(this, p);
        }

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
        }

        public Option find(Function1 p)
        {
            return scala.collection.Iterator.class.find(this, p);
        }

        public int indexWhere(Function1 p)
        {
            return scala.collection.Iterator.class.indexWhere(this, p);
        }

        public int indexOf(Object elem)
        {
            return scala.collection.Iterator.class.indexOf(this, elem);
        }

        public BufferedIterator buffered()
        {
            return scala.collection.Iterator.class.buffered(this);
        }

        public scala.collection.Iterator.GroupedIterator grouped(int size)
        {
            return scala.collection.Iterator.class.grouped(this, size);
        }

        public scala.collection.Iterator.GroupedIterator sliding(int size, int step)
        {
            return scala.collection.Iterator.class.sliding(this, size, step);
        }

        public int length()
        {
            return scala.collection.Iterator.class.length(this);
        }

        public Tuple2 duplicate()
        {
            return scala.collection.Iterator.class.duplicate(this);
        }

        public Iterator patch(int from, Iterator patchElems, int replaced)
        {
            return scala.collection.Iterator.class.patch(this, from, patchElems, replaced);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            scala.collection.Iterator.class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(Iterator that)
        {
            return scala.collection.Iterator.class.sameElements(this, that);
        }

        public Traversable toTraversable()
        {
            return scala.collection.Iterator.class.toTraversable(this);
        }

        public Iterator toIterator()
        {
            return scala.collection.Iterator.class.toIterator(this);
        }

        public Stream toStream()
        {
            return scala.collection.Iterator.class.toStream(this);
        }

        public String toString()
        {
            return scala.collection.Iterator.class.toString(this);
        }

        public int sliding$default$2()
        {
            return scala.collection.Iterator.class.sliding$default$2(this);
        }

        public List reversed()
        {
            return scala.collection.TraversableOnce.class.reversed(this);
        }

        public int size()
        {
            return scala.collection.TraversableOnce.class.size(this);
        }

        public boolean nonEmpty()
        {
            return scala.collection.TraversableOnce.class.nonEmpty(this);
        }

        public int count(Function1 p)
        {
            return scala.collection.TraversableOnce.class.count(this, p);
        }

        public Option collectFirst(PartialFunction pf)
        {
            return scala.collection.TraversableOnce.class.collectFirst(this, pf);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.$colon$bslash(this, z, op);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceRightOption(this, op);
        }

        public Object reduce(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return scala.collection.TraversableOnce.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return scala.collection.TraversableOnce.class.aggregate(this, z, seqop, combop);
        }

        public Object sum(Numeric num)
        {
            return scala.collection.TraversableOnce.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return scala.collection.TraversableOnce.class.product(this, num);
        }

        public Object min(Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.min(this, cmp);
        }

        public Object max(Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.max(this, cmp);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return scala.collection.TraversableOnce.class.minBy(this, f, cmp);
        }

        public void copyToBuffer(Buffer dest)
        {
            scala.collection.TraversableOnce.class.copyToBuffer(this, dest);
        }

        public void copyToArray(Object xs, int start)
        {
            scala.collection.TraversableOnce.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs)
        {
            scala.collection.TraversableOnce.class.copyToArray(this, xs);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return scala.collection.TraversableOnce.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return scala.collection.TraversableOnce.class.toList(this);
        }

        public Iterable toIterable()
        {
            return scala.collection.TraversableOnce.class.toIterable(this);
        }

        public Seq toSeq()
        {
            return scala.collection.TraversableOnce.class.toSeq(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return scala.collection.TraversableOnce.class.toIndexedSeq(this);
        }

        public Buffer toBuffer()
        {
            return scala.collection.TraversableOnce.class.toBuffer(this);
        }

        public Set toSet()
        {
            return scala.collection.TraversableOnce.class.toSet(this);
        }

        public Vector toVector()
        {
            return scala.collection.TraversableOnce.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return scala.collection.TraversableOnce.class.to(this, cbf);
        }

        public Map toMap(scala.Predef..less.colon.less ev)
        {
            return scala.collection.TraversableOnce.class.toMap(this, ev);
        }

        public String mkString(String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return scala.collection.TraversableOnce.class.mkString(this, sep);
        }

        public String mkString()
        {
            return scala.collection.TraversableOnce.class.mkString(this);
        }

        public StringBuilder addString(StringBuilder b, String start, String sep, String end)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, start, sep, end);
        }

        public StringBuilder addString(StringBuilder b, String sep)
        {
            return scala.collection.TraversableOnce.class.addString(this, b, sep);
        }

        public StringBuilder addString(StringBuilder b)
        {
            return scala.collection.TraversableOnce.class.addString(this, b);
        }

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public abstract Object nextResult(Tree tree);

        public boolean hasNext()
        {
            return next != null;
        }

        public Object next()
        {
            Tree tree = next;
            if(tree == null)
            {
                throw new NoSuchElementException("next on empty iterator");
            } else
            {
                next = findNext(tree.right());
                return nextResult(tree);
            }
        }

        private Tree findNext(Tree tree)
        {
_L7:
            if(tree != null) goto _L2; else goto _L1
_L1:
            popPath();
              goto _L3
_L2:
            if(tree.left() != null) goto _L5; else goto _L4
_L4:
            tree;
_L3:
            return;
_L5:
            pushPath(tree);
            tree = tree.left();
            if(true) goto _L7; else goto _L6
_L6:
        }

        private void pushPath(Tree tree)
        {
            do
                try
                {
                    path[index] = tree;
                    index = index + 1;
                    break;
                }
                catch(ArrayIndexOutOfBoundsException _ex)
                {
                    Predef$.MODULE$.assert(index >= path.length);
                    path = (Tree[])Predef$.MODULE$.refArrayOps((Object[])path).$colon$plus(null, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply(scala/collection/immutable/RedBlackTree$Tree)));
                }
            while(true);
        }

        private Tree popPath()
        {
            if(index != 0) goto _L2; else goto _L1
_L1:
            null;
              goto _L3
_L2:
            index = index - 1;
            path[index];
_L3:
            return;
        }

        public volatile GenMap toMap(scala.Predef..less.colon.less ev)
        {
            return toMap(ev);
        }

        public volatile GenSet toSet()
        {
            return toSet();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenTraversable toTraversable()
        {
            return toTraversable();
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        private Tree path[];
        private int index;
        private Tree next;

        public TreeIterator(Tree tree)
        {
            scala.collection.GenTraversableOnce.class.$init$(this);
            scala.collection.TraversableOnce.class.$init$(this);
            scala.collection.Iterator.class.$init$(this);
            int maximumHeight;
            path = tree != null ? new Tree[maximumHeight = 2 * (32 - Integer.numberOfLeadingZeros((tree.count() + 2) - 1)) - 2 - 1] : null;
            index = 0;
            next = findNext(tree);
        }
    }

    public static class KeysIterator extends TreeIterator
    {

        public Object nextResult(Tree tree)
        {
            return tree.key();
        }

        public KeysIterator(Tree tree)
        {
            super(tree);
        }
    }

    public static class ValuesIterator extends TreeIterator
    {

        public Object nextResult(Tree tree)
        {
            return tree.value();
        }

        public ValuesIterator(Tree tree)
        {
            super(tree);
        }
    }

    public static class EntriesIterator extends TreeIterator
    {

        public Tuple2 nextResult(Tree tree)
        {
            return new Tuple2(tree.key(), tree.value());
        }

        public volatile Object nextResult(Tree tree)
        {
            return nextResult(tree);
        }

        public EntriesIterator(Tree tree)
        {
            super(tree);
        }
    }


    public static boolean isBlack(Tree tree)
    {
        return RedBlackTree$.MODULE$.isBlack(tree);
    }

    public static Tree nth(Tree tree, int i)
    {
        return RedBlackTree$.MODULE$.nth(tree, i);
    }

    public static Iterator valuesIterator(Tree tree)
    {
        return RedBlackTree$.MODULE$.valuesIterator(tree);
    }

    public static Iterator keysIterator(Tree tree)
    {
        return RedBlackTree$.MODULE$.keysIterator(tree);
    }

    public static Iterator iterator(Tree tree)
    {
        return RedBlackTree$.MODULE$.iterator(tree);
    }

    public static void foreachKey(Tree tree, Function1 function1)
    {
        RedBlackTree$.MODULE$.foreachKey(tree, function1);
    }

    public static void foreach(Tree tree, Function1 function1)
    {
        RedBlackTree$.MODULE$.foreach(tree, function1);
    }

    public static Tree greatest(Tree tree)
    {
        return RedBlackTree$.MODULE$.greatest(tree);
    }

    public static Tree smallest(Tree tree)
    {
        return RedBlackTree$.MODULE$.smallest(tree);
    }

    public static Tree slice(Tree tree, int i, int j, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.slice(tree, i, j, ordering);
    }

    public static Tree take(Tree tree, int i, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.take(tree, i, ordering);
    }

    public static Tree drop(Tree tree, int i, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.drop(tree, i, ordering);
    }

    public static Tree until(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.until(tree, obj, ordering);
    }

    public static Tree to(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.to(tree, obj, ordering);
    }

    public static Tree from(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.from(tree, obj, ordering);
    }

    public static Tree range(Tree tree, Object obj, Object obj1, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.range(tree, obj, obj1, ordering);
    }

    public static Tree rangeImpl(Tree tree, Option option, Option option1, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.rangeImpl(tree, option, option1, ordering);
    }

    public static Tree delete(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.delete(tree, obj, ordering);
    }

    public static Tree update(Tree tree, Object obj, Object obj1, boolean flag, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.update(tree, obj, obj1, flag, ordering);
    }

    public static int count(Tree tree)
    {
        return RedBlackTree$.MODULE$.count(tree);
    }

    public static Tree lookup(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.lookup(tree, obj, ordering);
    }

    public static Option get(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.get(tree, obj, ordering);
    }

    public static boolean contains(Tree tree, Object obj, Ordering ordering)
    {
        return RedBlackTree$.MODULE$.contains(tree, obj, ordering);
    }

    public static boolean isEmpty(Tree tree)
    {
        return RedBlackTree$.MODULE$.isEmpty(tree);
    }

    // Unreferenced inner class scala/collection/immutable/RedBlackTree$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Tree apply(Tree tree, Tree node)
        {
            return leftMost$1 ? RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$balanceLeft(RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$isBlackTree(node), node.key(), node.value(), tree, node.right()) : RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$balanceRight(RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$isBlackTree(node), node.key(), node.value(), node.left(), tree);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Tree)v1, (Tree)v2);
        }

        public static final long serialVersionUID = 0L;
        private final boolean leftMost$1;

            public 
            {
                this.leftMost$1 = leftMost$1;
                super();
            }
    }

}
