// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RedBlackTree.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.math.Ordering;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            Nil$, List, RedBlackTree

public final class RedBlackTree$
{

    public boolean isEmpty(RedBlackTree.Tree tree)
    {
        return tree == null;
    }

    public boolean contains(RedBlackTree.Tree tree, Object x, Ordering ordering)
    {
        return lookup(tree, x, ordering) != null;
    }

    public Option get(RedBlackTree.Tree tree, Object x, Ordering ordering)
    {
        RedBlackTree.Tree tree1 = lookup(tree, x, ordering);
        Object obj;
        if(tree1 == null)
            obj = None$.MODULE$;
        else
            obj = new Some(tree1.value());
        return ((Option) (obj));
    }

    public RedBlackTree.Tree lookup(RedBlackTree.Tree tree, Object x, Ordering ordering)
    {
_L5:
        if(tree != null) goto _L2; else goto _L1
_L1:
        null;
          goto _L3
_L2:
        int cmp = ordering.compare(x, tree.key());
        if(cmp < 0)
        {
            tree = tree.left();
            continue; /* Loop/switch isn't completed */
        }
        if(cmp <= 0)
            break; /* Loop/switch isn't completed */
        tree = tree.right();
        if(true) goto _L5; else goto _L4
_L4:
        tree;
_L3:
        return;
    }

    public int count(RedBlackTree.Tree tree)
    {
        return tree != null ? tree.count() : 0;
    }

    public RedBlackTree.Tree update(RedBlackTree.Tree tree, Object k, Object v, boolean overwrite, Ordering ordering)
    {
        return blacken(upd(tree, k, v, overwrite, ordering));
    }

    public RedBlackTree.Tree delete(RedBlackTree.Tree tree, Object k, Ordering ordering)
    {
        return blacken(del(tree, k, ordering));
    }

    public RedBlackTree.Tree rangeImpl(RedBlackTree.Tree tree, Option from, Option until, Ordering evidence$1)
    {
        Tuple2 tuple2;
        RedBlackTree.Tree tree1;
        Some some2;
        tuple2 = new Tuple2(from, until);
        if(tuple2 != null && (tuple2._1() instanceof Some))
        {
            Some some = (Some)tuple2._1();
            if(tuple2._2() instanceof Some)
            {
                Some some1 = (Some)tuple2._2();
                tree1 = range(tree, some.x(), some1.x(), evidence$1);
                break MISSING_BLOCK_LABEL_298;
            }
        }
        if(tuple2 == null || !(tuple2._1() instanceof Some))
            break MISSING_BLOCK_LABEL_154;
        some2 = (Some)tuple2._1();
        None$.MODULE$;
        Object obj;
        obj = tuple2._2();
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_129;
        JVM INSTR pop ;
        if(obj != null)
            break MISSING_BLOCK_LABEL_154;
        break MISSING_BLOCK_LABEL_137;
        obj;
        equals();
        JVM INSTR ifeq 154;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_137;
_L2:
        break MISSING_BLOCK_LABEL_154;
        tree1 = from(tree, some2.x(), evidence$1);
        break MISSING_BLOCK_LABEL_298;
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_228;
        None$.MODULE$;
        Object obj1;
        obj1 = tuple2._1();
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_182;
        JVM INSTR pop ;
        if(obj1 != null)
            break MISSING_BLOCK_LABEL_228;
        break MISSING_BLOCK_LABEL_190;
        obj1;
        equals();
        JVM INSTR ifeq 228;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_190;
_L4:
        break MISSING_BLOCK_LABEL_228;
        if(tuple2._2() instanceof Some)
        {
            Some some3 = (Some)tuple2._2();
            tree1 = until(tree, some3.x(), evidence$1);
            break MISSING_BLOCK_LABEL_298;
        }
        if(tuple2 == null)
            break MISSING_BLOCK_LABEL_301;
        None$.MODULE$;
        Object obj2;
        obj2 = tuple2._1();
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_256;
        JVM INSTR pop ;
        if(obj2 != null)
            break MISSING_BLOCK_LABEL_301;
        break MISSING_BLOCK_LABEL_264;
        obj2;
        equals();
        JVM INSTR ifeq 301;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_264;
_L6:
        break MISSING_BLOCK_LABEL_301;
        None$.MODULE$;
        Object obj3;
        obj3 = tuple2._2();
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_287;
        JVM INSTR pop ;
        if(obj3 != null)
            break MISSING_BLOCK_LABEL_301;
        break MISSING_BLOCK_LABEL_295;
        obj3;
        equals();
        JVM INSTR ifeq 301;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_295;
_L8:
        break MISSING_BLOCK_LABEL_301;
        tree1 = tree;
        return tree1;
        throw new MatchError(tuple2);
    }

    public RedBlackTree.Tree range(RedBlackTree.Tree tree, Object from, Object until, Ordering evidence$2)
    {
        return blacken(doRange(tree, from, until, evidence$2));
    }

    public RedBlackTree.Tree from(RedBlackTree.Tree tree, Object from, Ordering evidence$3)
    {
        return blacken(doFrom(tree, from, evidence$3));
    }

    public RedBlackTree.Tree to(RedBlackTree.Tree tree, Object to, Ordering evidence$4)
    {
        return blacken(doTo(tree, to, evidence$4));
    }

    public RedBlackTree.Tree until(RedBlackTree.Tree tree, Object key, Ordering evidence$5)
    {
        return blacken(doUntil(tree, key, evidence$5));
    }

    public RedBlackTree.Tree drop(RedBlackTree.Tree tree, int n, Ordering evidence$6)
    {
        return blacken(doDrop(tree, n));
    }

    public RedBlackTree.Tree take(RedBlackTree.Tree tree, int n, Ordering evidence$7)
    {
        return blacken(doTake(tree, n));
    }

    public RedBlackTree.Tree slice(RedBlackTree.Tree tree, int from, int until, Ordering evidence$8)
    {
        return blacken(doSlice(tree, from, until));
    }

    public RedBlackTree.Tree smallest(RedBlackTree.Tree tree)
    {
        if(tree == null)
            throw new NoSuchElementException("empty map");
        RedBlackTree.Tree result;
        for(result = tree; result.left() != null; result = result.left());
        return result;
    }

    public RedBlackTree.Tree greatest(RedBlackTree.Tree tree)
    {
        if(tree == null)
            throw new NoSuchElementException("empty map");
        RedBlackTree.Tree result;
        for(result = tree; result.right() != null; result = result.right());
        return result;
    }

    public void foreach(RedBlackTree.Tree tree, Function1 f)
    {
        do
        {
            if(tree == null)
                break;
            if(tree.left() != null)
                foreach(tree.left(), f);
            f.apply(new Tuple2(tree.key(), tree.value()));
            if(tree.right() == null)
                break;
            tree = tree.right();
        } while(true);
    }

    public void foreachKey(RedBlackTree.Tree tree, Function1 f)
    {
        do
        {
            if(tree == null)
                break;
            if(tree.left() != null)
                foreachKey(tree.left(), f);
            f.apply(tree.key());
            if(tree.right() == null)
                break;
            tree = tree.right();
        } while(true);
    }

    public Iterator iterator(RedBlackTree.Tree tree)
    {
        return new RedBlackTree.EntriesIterator(tree);
    }

    public Iterator keysIterator(RedBlackTree.Tree tree)
    {
        return new RedBlackTree.KeysIterator(tree);
    }

    public Iterator valuesIterator(RedBlackTree.Tree tree)
    {
        return new RedBlackTree.ValuesIterator(tree);
    }

    public RedBlackTree.Tree nth(RedBlackTree.Tree tree, int n)
    {
        do
        {
            int count = count(tree.left());
            if(n < count)
                tree = tree.left();
            else
            if(n > count)
            {
                n = n - count - 1;
                tree = tree.right();
            } else
            {
                return tree;
            }
        } while(true);
    }

    public boolean isBlack(RedBlackTree.Tree tree)
    {
        return tree == null || scala$collection$immutable$RedBlackTree$$isBlackTree(tree);
    }

    private boolean isRedTree(RedBlackTree.Tree tree)
    {
        return tree instanceof RedBlackTree.RedTree;
    }

    public boolean scala$collection$immutable$RedBlackTree$$isBlackTree(RedBlackTree.Tree tree)
    {
        return tree instanceof RedBlackTree.BlackTree;
    }

    private RedBlackTree.Tree blacken(RedBlackTree.Tree t)
    {
        return t != null ? t.black() : null;
    }

    private RedBlackTree.Tree mkTree(boolean isBlack, Object k, Object v, RedBlackTree.Tree l, RedBlackTree.Tree r)
    {
        if(!isBlack) goto _L2; else goto _L1
_L1:
        RedBlackTree.BlackTree. 1 = RedBlackTree.BlackTree..MODULE$;
        new RedBlackTree.BlackTree(k, v, l, r);
          goto _L3
_L2:
        RedBlackTree.RedTree. 2 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(k, v, l, r);
_L3:
        return;
    }

    public RedBlackTree.Tree scala$collection$immutable$RedBlackTree$$balanceLeft(boolean isBlack, Object z, Object zv, RedBlackTree.Tree l, RedBlackTree.Tree d)
    {
        if(!isRedTree(l) || !isRedTree(l.left())) goto _L2; else goto _L1
_L1:
        Object obj2;
        Object obj3;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.BlackTree blacktree1;
        RedBlackTree.Tree tree1 = l.left().right();
        RedBlackTree.Tree tree = l.left().left();
        Object obj1 = l.left().value();
        Object obj = l.left().key();
        RedBlackTree.BlackTree. 1 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree2 = l.right();
        RedBlackTree.BlackTree. 2 = RedBlackTree.BlackTree..MODULE$;
        blacktree1 = new RedBlackTree.BlackTree(z, zv, tree2, d);
        blacktree = new RedBlackTree.BlackTree(obj, obj1, tree, tree1);
        obj3 = l.value();
        obj2 = l.key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj2, obj3, blacktree, blacktree1);
          goto _L3
_L2:
        if(!isRedTree(l) || !isRedTree(l.right())) goto _L5; else goto _L4
_L4:
        Object obj6;
        Object obj7;
        RedBlackTree.BlackTree blacktree2;
        RedBlackTree.BlackTree blacktree3;
        RedBlackTree.Tree tree4 = l.right().left();
        RedBlackTree.Tree tree3 = l.left();
        Object obj5 = l.value();
        Object obj4 = l.key();
        RedBlackTree.BlackTree. 4 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree5 = l.right().right();
        RedBlackTree.BlackTree. 5 = RedBlackTree.BlackTree..MODULE$;
        blacktree3 = new RedBlackTree.BlackTree(z, zv, tree5, d);
        blacktree2 = new RedBlackTree.BlackTree(obj4, obj5, tree3, tree4);
        obj7 = l.right().value();
        obj6 = l.right().key();
        RedBlackTree.RedTree. 6 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj6, obj7, blacktree2, blacktree3);
          goto _L3
_L5:
        mkTree(isBlack, z, zv, l, d);
_L3:
        return;
    }

    public RedBlackTree.Tree scala$collection$immutable$RedBlackTree$$balanceRight(boolean isBlack, Object x, Object xv, RedBlackTree.Tree a, RedBlackTree.Tree r)
    {
        if(!isRedTree(r) || !isRedTree(r.left())) goto _L2; else goto _L1
_L1:
        Object obj2;
        Object obj3;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.BlackTree blacktree1;
        RedBlackTree.Tree tree = r.left().left();
        RedBlackTree.BlackTree. 1 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree2 = r.right();
        RedBlackTree.Tree tree1 = r.left().right();
        Object obj1 = r.value();
        Object obj = r.key();
        RedBlackTree.BlackTree. 2 = RedBlackTree.BlackTree..MODULE$;
        blacktree1 = new RedBlackTree.BlackTree(obj, obj1, tree1, tree2);
        blacktree = new RedBlackTree.BlackTree(x, xv, a, tree);
        obj3 = r.left().value();
        obj2 = r.left().key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj2, obj3, blacktree, blacktree1);
          goto _L3
_L2:
        if(!isRedTree(r) || !isRedTree(r.right())) goto _L5; else goto _L4
_L4:
        Object obj6;
        Object obj7;
        RedBlackTree.BlackTree blacktree2;
        RedBlackTree.BlackTree blacktree3;
        RedBlackTree.Tree tree3 = r.left();
        RedBlackTree.BlackTree. 4 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree5 = r.right().right();
        RedBlackTree.Tree tree4 = r.right().left();
        Object obj5 = r.right().value();
        Object obj4 = r.right().key();
        RedBlackTree.BlackTree. 5 = RedBlackTree.BlackTree..MODULE$;
        blacktree3 = new RedBlackTree.BlackTree(obj4, obj5, tree4, tree5);
        blacktree2 = new RedBlackTree.BlackTree(x, xv, a, tree3);
        obj7 = r.value();
        obj6 = r.key();
        RedBlackTree.RedTree. 6 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj6, obj7, blacktree2, blacktree3);
          goto _L3
_L5:
        mkTree(isBlack, x, xv, a, r);
_L3:
        return;
    }

    private RedBlackTree.Tree upd(RedBlackTree.Tree tree, Object k, Object v, boolean overwrite, Ordering ordering)
    {
        if(tree != null) goto _L2; else goto _L1
_L1:
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(k, v, null, null);
          goto _L3
_L2:
        int cmp = ordering.compare(k, tree.key());
        if(cmp >= 0) goto _L5; else goto _L4
_L4:
        scala$collection$immutable$RedBlackTree$$balanceLeft(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), tree.key(), tree.value(), upd(tree.left(), k, v, overwrite, ordering), tree.right());
          goto _L3
_L5:
        if(cmp <= 0) goto _L7; else goto _L6
_L6:
        scala$collection$immutable$RedBlackTree$$balanceRight(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), tree.key(), tree.value(), tree.left(), upd(tree.right(), k, v, overwrite, ordering));
          goto _L3
_L7:
        if(overwrite) goto _L9; else goto _L8
_L8:
        Object obj = tree.key();
        if(k != obj ? k != null ? (k instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)k, obj) : (k instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)k, obj) : !k.equals(obj) : true : false) goto _L9; else goto _L10
_L10:
        tree;
          goto _L3
_L9:
        mkTree(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), k, v, tree.left(), tree.right());
_L3:
        return;
    }

    private RedBlackTree.Tree updNth(RedBlackTree.Tree tree, int idx, Object k, Object v, boolean overwrite)
    {
        if(tree != null) goto _L2; else goto _L1
_L1:
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(k, v, null, null);
          goto _L3
_L2:
        int rank = count(tree.left()) + 1;
        idx >= rank ? idx <= rank ? overwrite ? mkTree(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), k, v, tree.left(), tree.right()) : tree : scala$collection$immutable$RedBlackTree$$balanceRight(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), tree.key(), tree.value(), tree.left(), updNth(tree.right(), idx - rank, k, v, overwrite)) : scala$collection$immutable$RedBlackTree$$balanceLeft(scala$collection$immutable$RedBlackTree$$isBlackTree(tree), tree.key(), tree.value(), updNth(tree.left(), idx, k, v, overwrite), tree.right());
_L3:
        return;
    }

    private RedBlackTree.Tree del(RedBlackTree.Tree tree, Object k, Ordering ordering)
    {
        int cmp;
        return tree != null ? (cmp = ordering.compare(k, tree.key())) >= 0 ? cmp <= 0 ? append$1(tree.left(), tree.right()) : delRight$1(tree, k, ordering) : delLeft$1(tree, k, ordering) : null;
    }

    private RedBlackTree.Tree doFrom(RedBlackTree.Tree tree, Object from, Ordering ordering)
    {
        if(tree == null)
            return null;
        if(ordering.lt(tree.key(), from))
        {
            return doFrom(tree.right(), from, ordering);
        } else
        {
            RedBlackTree.Tree newLeft = doFrom(tree.left(), from, ordering);
            return newLeft != tree.left() ? newLeft != null ? rebalance(tree, newLeft, tree.right()) : upd(tree.right(), tree.key(), tree.value(), false, ordering) : tree;
        }
    }

    private RedBlackTree.Tree doTo(RedBlackTree.Tree tree, Object to, Ordering ordering)
    {
        if(tree == null)
            return null;
        if(ordering.lt(to, tree.key()))
        {
            return doTo(tree.left(), to, ordering);
        } else
        {
            RedBlackTree.Tree newRight = doTo(tree.right(), to, ordering);
            return newRight != tree.right() ? newRight != null ? rebalance(tree, tree.left(), newRight) : upd(tree.left(), tree.key(), tree.value(), false, ordering) : tree;
        }
    }

    private RedBlackTree.Tree doUntil(RedBlackTree.Tree tree, Object until, Ordering ordering)
    {
        if(tree == null)
            return null;
        if(ordering.lteq(until, tree.key()))
        {
            return doUntil(tree.left(), until, ordering);
        } else
        {
            RedBlackTree.Tree newRight = doUntil(tree.right(), until, ordering);
            return newRight != tree.right() ? newRight != null ? rebalance(tree, tree.left(), newRight) : upd(tree.left(), tree.key(), tree.value(), false, ordering) : tree;
        }
    }

    private RedBlackTree.Tree doRange(RedBlackTree.Tree tree, Object from, Object until, Ordering ordering)
    {
        if(tree == null)
            return null;
        if(ordering.lt(tree.key(), from))
            return doRange(tree.right(), from, until, ordering);
        if(ordering.lteq(until, tree.key()))
        {
            return doRange(tree.left(), from, until, ordering);
        } else
        {
            RedBlackTree.Tree newLeft = doFrom(tree.left(), from, ordering);
            RedBlackTree.Tree newRight = doUntil(tree.right(), until, ordering);
            return newLeft != tree.left() || newRight != tree.right() ? newLeft != null ? newRight != null ? rebalance(tree, newLeft, newRight) : upd(newLeft, tree.key(), tree.value(), false, ordering) : upd(newRight, tree.key(), tree.value(), false, ordering) : tree;
        }
    }

    private RedBlackTree.Tree doDrop(RedBlackTree.Tree tree, int n)
    {
        if(n <= 0)
            return tree;
        if(n >= count(tree))
            return null;
        int count = count(tree.left());
        if(n > count)
        {
            return doDrop(tree.right(), n - count - 1);
        } else
        {
            RedBlackTree.Tree newLeft = doDrop(tree.left(), n);
            return newLeft != tree.left() ? newLeft != null ? rebalance(tree, newLeft, tree.right()) : updNth(tree.right(), n - count - 1, tree.key(), tree.value(), false) : tree;
        }
    }

    private RedBlackTree.Tree doTake(RedBlackTree.Tree tree, int n)
    {
        if(n <= 0)
            return null;
        if(n >= count(tree))
            return tree;
        int count = count(tree.left());
        if(n <= count)
        {
            return doTake(tree.left(), n);
        } else
        {
            RedBlackTree.Tree newRight = doTake(tree.right(), n - count - 1);
            return newRight != tree.right() ? newRight != null ? rebalance(tree, tree.left(), newRight) : updNth(tree.left(), n, tree.key(), tree.value(), false) : tree;
        }
    }

    private RedBlackTree.Tree doSlice(RedBlackTree.Tree tree, int from, int until)
    {
        if(tree == null)
            return null;
        int count = count(tree.left());
        if(from > count)
            return doSlice(tree.right(), from - count - 1, until - count - 1);
        if(until <= count)
        {
            return doSlice(tree.left(), from, until);
        } else
        {
            RedBlackTree.Tree newLeft = doDrop(tree.left(), from);
            RedBlackTree.Tree newRight = doTake(tree.right(), until - count - 1);
            return newLeft != tree.left() || newRight != tree.right() ? newLeft != null ? newRight != null ? rebalance(tree, newLeft, newRight) : updNth(newLeft, until, tree.key(), tree.value(), false) : updNth(newRight, from - count - 1, tree.key(), tree.value(), false) : tree;
        }
    }

    private Tuple4 compareDepth(RedBlackTree.Tree left, RedBlackTree.Tree right)
    {
        return unzipBoth$1(left, right, Nil$.MODULE$, Nil$.MODULE$, 0);
    }

    private RedBlackTree.Tree rebalance(RedBlackTree.Tree tree, RedBlackTree.Tree newLeft, RedBlackTree.Tree newRight)
    {
        RedBlackTree.Tree blkNewLeft;
        RedBlackTree.Tree blkNewRight;
        Tuple4 tuple4_1;
        blkNewLeft = blacken(newLeft);
        blkNewRight = blacken(newRight);
        tuple4_1 = compareDepth(blkNewLeft, blkNewRight);
        if(tuple4_1 == null) goto _L2; else goto _L1
_L1:
        boolean levelled;
        List zipper;
        int smallerDepth;
        boolean leftMost;
        Tuple4 tuple4 = new Tuple4(tuple4_1._1(), tuple4_1._2(), tuple4_1._3(), tuple4_1._4());
        zipper = (List)tuple4._1();
        levelled = BoxesRunTime.unboxToBoolean(tuple4._2());
        leftMost = BoxesRunTime.unboxToBoolean(tuple4._3());
        smallerDepth = BoxesRunTime.unboxToInt(tuple4._4());
        if(!levelled) goto _L4; else goto _L3
_L3:
        Object obj;
        Object obj1;
        obj1 = tree.value();
        obj = tree.key();
        RedBlackTree.BlackTree. 1 = RedBlackTree.BlackTree..MODULE$;
        new RedBlackTree.BlackTree(obj, obj1, blkNewLeft, blkNewRight);
          goto _L5
_L4:
        RedBlackTree.Tree zippedTree;
        List zipFrom = findDepth$1(zipper, smallerDepth);
        RedBlackTree.RedTree union;
        if(leftMost)
        {
            RedBlackTree.Tree tree1 = (RedBlackTree.Tree)zipFrom.head();
            Object obj3 = tree.value();
            Object obj2 = tree.key();
            RedBlackTree.RedTree. 2 = RedBlackTree.RedTree..MODULE$;
            union = new RedBlackTree.RedTree(obj2, obj3, blkNewLeft, tree1);
        } else
        {
            RedBlackTree.Tree tree2 = (RedBlackTree.Tree)zipFrom.head();
            Object obj5 = tree.value();
            Object obj4 = tree.key();
            RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
            union = new RedBlackTree.RedTree(obj4, obj5, tree2, blkNewRight);
        }
        zippedTree = (RedBlackTree.Tree)((LinearSeqOptimized)zipFrom.tail()).foldLeft(union, new Serializable(leftMost) {

            public final RedBlackTree.Tree apply(RedBlackTree.Tree tree, RedBlackTree.Tree node)
            {
                return leftMost$1 ? RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$balanceLeft(RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$isBlackTree(node), node.key(), node.value(), tree, node.right()) : RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$balanceRight(RedBlackTree$.MODULE$.scala$collection$immutable$RedBlackTree$$isBlackTree(node), node.key(), node.value(), node.left(), tree);
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return apply((RedBlackTree.Tree)v1, (RedBlackTree.Tree)v2);
            }

            public static final long serialVersionUID = 0L;
            private final boolean leftMost$1;

            public 
            {
                this.leftMost$1 = leftMost$1;
                super();
            }
        }
);
        zippedTree;
_L5:
        return;
_L2:
        throw new MatchError(tuple4_1);
    }

    private final RedBlackTree.Tree balance$1(Object x, Object xv, RedBlackTree.Tree tl, RedBlackTree.Tree tr)
    {
        if(!isRedTree(tl)) goto _L2; else goto _L1
_L1:
        if(!isRedTree(tr)) goto _L4; else goto _L3
_L3:
        RedBlackTree.Tree tree;
        RedBlackTree.Tree tree1;
        tree1 = tr.black();
        tree = tl.black();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(x, xv, tree, tree1);
          goto _L5
_L4:
        if(!isRedTree(tl.left())) goto _L7; else goto _L6
_L6:
        Object obj;
        Object obj1;
        RedBlackTree.Tree tree3;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.Tree tree2 = tl.right();
        RedBlackTree.BlackTree. 2 = RedBlackTree.BlackTree..MODULE$;
        blacktree = new RedBlackTree.BlackTree(x, xv, tree2, tr);
        tree3 = tl.left().black();
        obj1 = tl.value();
        obj = tl.key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj, obj1, tree3, blacktree);
          goto _L5
_L7:
        if(!isRedTree(tl.right())) goto _L9; else goto _L8
_L8:
        Object obj4;
        Object obj5;
        RedBlackTree.BlackTree blacktree1;
        RedBlackTree.BlackTree blacktree2;
        RedBlackTree.Tree tree5 = tl.right().left();
        RedBlackTree.Tree tree4 = tl.left();
        Object obj3 = tl.value();
        Object obj2 = tl.key();
        RedBlackTree.BlackTree. 4 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree6 = tl.right().right();
        RedBlackTree.BlackTree. 5 = RedBlackTree.BlackTree..MODULE$;
        blacktree2 = new RedBlackTree.BlackTree(x, xv, tree6, tr);
        blacktree1 = new RedBlackTree.BlackTree(obj2, obj3, tree4, tree5);
        obj5 = tl.right().value();
        obj4 = tl.right().key();
        RedBlackTree.RedTree. 6 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj4, obj5, blacktree1, blacktree2);
          goto _L5
_L9:
        RedBlackTree.BlackTree. 7 = RedBlackTree.BlackTree..MODULE$;
        new RedBlackTree.BlackTree(x, xv, tl, tr);
          goto _L5
_L2:
        if(!isRedTree(tr)) goto _L11; else goto _L10
_L10:
        if(!isRedTree(tr.right())) goto _L13; else goto _L12
_L12:
        Object obj6;
        Object obj7;
        RedBlackTree.BlackTree blacktree3;
        RedBlackTree.Tree tree8;
        RedBlackTree.Tree tree7 = tr.left();
        RedBlackTree.BlackTree. 8 = RedBlackTree.BlackTree..MODULE$;
        tree8 = tr.right().black();
        blacktree3 = new RedBlackTree.BlackTree(x, xv, tl, tree7);
        obj7 = tr.value();
        obj6 = tr.key();
        RedBlackTree.RedTree. 9 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj6, obj7, blacktree3, tree8);
          goto _L5
_L13:
        if(!isRedTree(tr.left())) goto _L15; else goto _L14
_L14:
        Object obj10;
        Object obj11;
        RedBlackTree.BlackTree blacktree4;
        RedBlackTree.BlackTree blacktree5;
        RedBlackTree.Tree tree9 = tr.left().left();
        RedBlackTree.BlackTree. 10 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree11 = tr.right();
        RedBlackTree.Tree tree10 = tr.left().right();
        Object obj9 = tr.value();
        Object obj8 = tr.key();
        RedBlackTree.BlackTree. 11 = RedBlackTree.BlackTree..MODULE$;
        blacktree5 = new RedBlackTree.BlackTree(obj8, obj9, tree10, tree11);
        blacktree4 = new RedBlackTree.BlackTree(x, xv, tl, tree9);
        obj11 = tr.left().value();
        obj10 = tr.left().key();
        RedBlackTree.RedTree. 12 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj10, obj11, blacktree4, blacktree5);
          goto _L5
_L15:
        RedBlackTree.BlackTree. 13 = RedBlackTree.BlackTree..MODULE$;
        new RedBlackTree.BlackTree(x, xv, tl, tr);
          goto _L5
_L11:
        RedBlackTree.BlackTree. 14 = RedBlackTree.BlackTree..MODULE$;
        new RedBlackTree.BlackTree(x, xv, tl, tr);
_L5:
        return;
    }

    private final RedBlackTree.Tree subl$1(RedBlackTree.Tree t)
    {
        if(t instanceof RedBlackTree.BlackTree)
            return t.red();
        else
            throw package$.MODULE$.error((new StringBuilder()).append("Defect: invariance violation; expected black, got ").append(t).toString());
    }

    private final RedBlackTree.Tree balLeft$1(Object x, Object xv, RedBlackTree.Tree tl, RedBlackTree.Tree tr)
    {
        if(!isRedTree(tl)) goto _L2; else goto _L1
_L1:
        RedBlackTree.Tree tree;
        tree = tl.black();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(x, xv, tree, tr);
          goto _L3
_L2:
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(tr)) goto _L5; else goto _L4
_L4:
        balance$1(x, xv, tl, tr.red());
          goto _L3
_L5:
        if(!isRedTree(tr) || !scala$collection$immutable$RedBlackTree$$isBlackTree(tr.left())) goto _L7; else goto _L6
_L6:
        Object obj;
        Object obj1;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.Tree tree2;
        RedBlackTree.Tree tree1 = tr.left().left();
        RedBlackTree.BlackTree. 2 = RedBlackTree.BlackTree..MODULE$;
        tree2 = balance$1(tr.key(), tr.value(), tr.left().right(), subl$1(tr.right()));
        blacktree = new RedBlackTree.BlackTree(x, xv, tl, tree1);
        obj1 = tr.left().value();
        obj = tr.left().key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj, obj1, blacktree, tree2);
_L3:
        return;
_L7:
        throw package$.MODULE$.error("Defect: invariance violation");
    }

    private final RedBlackTree.Tree balRight$1(Object x, Object xv, RedBlackTree.Tree tl, RedBlackTree.Tree tr)
    {
        if(!isRedTree(tr)) goto _L2; else goto _L1
_L1:
        RedBlackTree.Tree tree;
        tree = tr.black();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(x, xv, tl, tree);
          goto _L3
_L2:
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(tl)) goto _L5; else goto _L4
_L4:
        balance$1(x, xv, tl.red(), tr);
          goto _L3
_L5:
        if(!isRedTree(tl) || !scala$collection$immutable$RedBlackTree$$isBlackTree(tl.right())) goto _L7; else goto _L6
_L6:
        Object obj;
        Object obj1;
        RedBlackTree.Tree tree2;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.Tree tree1 = tl.right().right();
        RedBlackTree.BlackTree. 2 = RedBlackTree.BlackTree..MODULE$;
        blacktree = new RedBlackTree.BlackTree(x, xv, tree1, tr);
        tree2 = balance$1(tl.key(), tl.value(), subl$1(tl.left()), tl.right().left());
        obj1 = tl.right().value();
        obj = tl.right().key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj, obj1, tree2, blacktree);
_L3:
        return;
_L7:
        throw package$.MODULE$.error("Defect: invariance violation");
    }

    private final RedBlackTree.Tree delLeft$1(RedBlackTree.Tree tree$1, Object k$1, Ordering ordering$1)
    {
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(tree$1.left())) goto _L2; else goto _L1
_L1:
        balLeft$1(tree$1.key(), tree$1.value(), del(tree$1.left(), k$1, ordering$1), tree$1.right());
          goto _L3
_L2:
        Object obj;
        Object obj1;
        RedBlackTree.Tree tree;
        RedBlackTree.Tree tree1;
        tree1 = tree$1.right();
        tree = del(tree$1.left(), k$1, ordering$1);
        obj1 = tree$1.value();
        obj = tree$1.key();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj, obj1, tree, tree1);
_L3:
        return;
    }

    private final RedBlackTree.Tree delRight$1(RedBlackTree.Tree tree$1, Object k$1, Ordering ordering$1)
    {
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(tree$1.right())) goto _L2; else goto _L1
_L1:
        balRight$1(tree$1.key(), tree$1.value(), tree$1.left(), del(tree$1.right(), k$1, ordering$1));
          goto _L3
_L2:
        Object obj;
        Object obj1;
        RedBlackTree.Tree tree;
        RedBlackTree.Tree tree1;
        tree1 = del(tree$1.right(), k$1, ordering$1);
        tree = tree$1.left();
        obj1 = tree$1.value();
        obj = tree$1.key();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj, obj1, tree, tree1);
_L3:
        return;
    }

    private final RedBlackTree.Tree append$1(RedBlackTree.Tree tl, RedBlackTree.Tree tr)
    {
        if(tl != null) goto _L2; else goto _L1
_L1:
        tr;
          goto _L3
_L2:
        if(tr != null) goto _L5; else goto _L4
_L4:
        tl;
          goto _L3
_L5:
        if(!isRedTree(tl) || !isRedTree(tr)) goto _L7; else goto _L6
_L6:
        RedBlackTree.Tree bc = append$1(tl.right(), tr.left());
        if(!isRedTree(bc)) goto _L9; else goto _L8
_L8:
        Object obj4;
        Object obj5;
        RedBlackTree.RedTree redtree;
        RedBlackTree.RedTree redtree1;
        RedBlackTree.Tree tree1 = bc.left();
        RedBlackTree.Tree tree = tl.left();
        Object obj1 = tl.value();
        Object obj = tl.key();
        RedBlackTree.RedTree. 1 = RedBlackTree.RedTree..MODULE$;
        RedBlackTree.Tree tree3 = tr.right();
        RedBlackTree.Tree tree2 = bc.right();
        Object obj3 = tr.value();
        Object obj2 = tr.key();
        RedBlackTree.RedTree. 2 = RedBlackTree.RedTree..MODULE$;
        redtree1 = new RedBlackTree.RedTree(obj2, obj3, tree2, tree3);
        redtree = new RedBlackTree.RedTree(obj, obj1, tree, tree1);
        obj5 = bc.value();
        obj4 = bc.key();
        RedBlackTree.RedTree. 3 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj4, obj5, redtree, redtree1);
          goto _L3
_L9:
        Object obj8;
        Object obj9;
        RedBlackTree.Tree tree5;
        RedBlackTree.RedTree redtree2;
        RedBlackTree.Tree tree4 = tr.right();
        Object obj7 = tr.value();
        Object obj6 = tr.key();
        RedBlackTree.RedTree. 4 = RedBlackTree.RedTree..MODULE$;
        redtree2 = new RedBlackTree.RedTree(obj6, obj7, bc, tree4);
        tree5 = tl.left();
        obj9 = tl.value();
        obj8 = tl.key();
        RedBlackTree.RedTree. 5 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj8, obj9, tree5, redtree2);
          goto _L3
_L7:
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(tl) || !scala$collection$immutable$RedBlackTree$$isBlackTree(tr)) goto _L11; else goto _L10
_L10:
        RedBlackTree.Tree bc = append$1(tl.right(), tr.left());
        if(!isRedTree(bc)) goto _L13; else goto _L12
_L12:
        Object obj14;
        Object obj15;
        RedBlackTree.BlackTree blacktree;
        RedBlackTree.BlackTree blacktree1;
        RedBlackTree.Tree tree7 = bc.left();
        RedBlackTree.Tree tree6 = tl.left();
        Object obj11 = tl.value();
        Object obj10 = tl.key();
        RedBlackTree.BlackTree. 6 = RedBlackTree.BlackTree..MODULE$;
        RedBlackTree.Tree tree9 = tr.right();
        RedBlackTree.Tree tree8 = bc.right();
        Object obj13 = tr.value();
        Object obj12 = tr.key();
        RedBlackTree.BlackTree. 7 = RedBlackTree.BlackTree..MODULE$;
        blacktree1 = new RedBlackTree.BlackTree(obj12, obj13, tree8, tree9);
        blacktree = new RedBlackTree.BlackTree(obj10, obj11, tree6, tree7);
        obj15 = bc.value();
        obj14 = bc.key();
        RedBlackTree.RedTree. 8 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj14, obj15, blacktree, blacktree1);
          goto _L3
_L13:
        Object obj16;
        Object obj17;
        RedBlackTree.Tree tree10;
        tree10 = tr.right();
        obj17 = tr.value();
        obj16 = tr.key();
        RedBlackTree.BlackTree. 9 = RedBlackTree.BlackTree..MODULE$;
        balLeft$1(tl.key(), tl.value(), tl.left(), new RedBlackTree.BlackTree(obj16, obj17, bc, tree10));
          goto _L3
_L11:
        if(!isRedTree(tr)) goto _L15; else goto _L14
_L14:
        Object obj18;
        Object obj19;
        RedBlackTree.Tree tree11;
        RedBlackTree.Tree tree12;
        tree12 = tr.right();
        tree11 = append$1(tl, tr.left());
        obj19 = tr.value();
        obj18 = tr.key();
        RedBlackTree.RedTree. 10 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj18, obj19, tree11, tree12);
          goto _L3
_L15:
        if(!isRedTree(tl)) goto _L17; else goto _L16
_L16:
        Object obj20;
        Object obj21;
        RedBlackTree.Tree tree13;
        RedBlackTree.Tree tree14;
        tree14 = append$1(tl.right(), tr);
        tree13 = tl.left();
        obj21 = tl.value();
        obj20 = tl.key();
        RedBlackTree.RedTree. 11 = RedBlackTree.RedTree..MODULE$;
        new RedBlackTree.RedTree(obj20, obj21, tree13, tree14);
_L3:
        return;
_L17:
        throw package$.MODULE$.error((new StringBuilder()).append("unmatched tree on append: ").append(tl).append(", ").append(tr).toString());
    }

    private final List unzip$1(List zipper, boolean leftMost)
    {
        do
        {
            RedBlackTree.Tree next = leftMost ? ((RedBlackTree.Tree)zipper.head()).left() : ((RedBlackTree.Tree)zipper.head()).right();
            if(next == null)
                return zipper;
            zipper = zipper.$colon$colon(next);
        } while(true);
    }

    private final Tuple4 unzipBoth$1(RedBlackTree.Tree left, RedBlackTree.Tree right, List leftZipper, List rightZipper, int smallerDepth)
    {
        do
        {
            for(; scala$collection$immutable$RedBlackTree$$isBlackTree(left) && scala$collection$immutable$RedBlackTree$$isBlackTree(right); left = left.right())
            {
                smallerDepth++;
                rightZipper = rightZipper.$colon$colon(right);
                leftZipper = leftZipper.$colon$colon(left);
                right = right.left();
            }

            if(isRedTree(left) && isRedTree(right))
            {
                rightZipper = rightZipper.$colon$colon(right);
                leftZipper = leftZipper.$colon$colon(left);
                right = right.left();
                left = left.right();
                continue;
            }
            if(isRedTree(right))
            {
                rightZipper = rightZipper.$colon$colon(right);
                right = right.left();
                continue;
            }
            if(!isRedTree(left))
                break;
            leftZipper = leftZipper.$colon$colon(left);
            left = left.right();
        } while(true);
        if(left != null || right != null) goto _L2; else goto _L1
_L1:
        new Tuple4(Nil$.MODULE$, BoxesRunTime.boxToBoolean(true), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToInteger(smallerDepth));
          goto _L3
_L2:
        if(left != null || !scala$collection$immutable$RedBlackTree$$isBlackTree(right)) goto _L5; else goto _L4
_L4:
        new Tuple4(unzip$1(rightZipper.$colon$colon(right), true), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToBoolean(true), BoxesRunTime.boxToInteger(smallerDepth));
          goto _L3
_L5:
        if(!scala$collection$immutable$RedBlackTree$$isBlackTree(left) || right != null) goto _L7; else goto _L6
_L6:
        new Tuple4(unzip$1(leftZipper.$colon$colon(left), false), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToInteger(smallerDepth));
_L3:
        return;
_L7:
        throw package$.MODULE$.error((new StringBuilder()).append("unmatched trees in unzip: ").append(left).append(", ").append(right).toString());
    }

    private final List findDepth$1(List zipper, int depth)
    {
        do
        {
            if(zipper instanceof .colon.colon)
            {
                .colon.colon colon = (.colon.colon)zipper;
                if(scala$collection$immutable$RedBlackTree$$isBlackTree((RedBlackTree.Tree)colon.hd$1()))
                {
                    if(depth == 1)
                        return zipper;
                    depth--;
                    zipper = colon.tl$1();
                    continue;
                }
            }
            if(!(zipper instanceof .colon.colon))
                break;
            .colon.colon colon1 = (.colon.colon)zipper;
            zipper = colon1.tl$1();
        } while(true);
        Nil$.MODULE$;
        if(Nil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_82;
        JVM INSTR pop ;
        if(zipper != null)
            break MISSING_BLOCK_LABEL_99;
        break MISSING_BLOCK_LABEL_89;
        zipper;
        equals();
        JVM INSTR ifeq 99;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_89;
_L2:
        break MISSING_BLOCK_LABEL_99;
        throw package$.MODULE$.error("Defect: unexpected empty zipper while computing range");
        throw new MatchError(zipper);
    }

    private RedBlackTree$()
    {
    }

    public static final RedBlackTree$ MODULE$ = this;

    static 
    {
        new RedBlackTree$();
    }
}
