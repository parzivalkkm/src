// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RedBlack.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.*;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.immutable:
//            Stream, Stream$, Nil$, List

/**
 * @deprecated Class RedBlack is deprecated
 */

public abstract class RedBlack
    implements Serializable
{
    public abstract class Tree
        implements Serializable
    {

        public abstract boolean isEmpty();

        public abstract boolean isBlack();

        public abstract Tree lookup(Object obj);

        public Tree update(Object k, Object v)
        {
            return scala$collection$immutable$RedBlack$Tree$$$outer().scala$collection$immutable$RedBlack$$blacken(upd(k, v));
        }

        public Tree delete(Object k)
        {
            return scala$collection$immutable$RedBlack$Tree$$$outer().scala$collection$immutable$RedBlack$$blacken(del(k));
        }

        public Tree range(Option from, Option until)
        {
            return scala$collection$immutable$RedBlack$Tree$$$outer().scala$collection$immutable$RedBlack$$blacken(rng(from, until));
        }

        public abstract void foreach(Function2 function2);

        public abstract Stream toStream();

        public abstract Iterator iterator();

        public abstract Tree upd(Object obj, Object obj1);

        public abstract Tree del(Object obj);

        public abstract NonEmpty smallest();

        public abstract Tree rng(Option option, Option option1);

        public abstract Object first();

        public abstract Object last();

        public abstract int count();

        public RedBlack scala$collection$immutable$RedBlack$Tree$$$outer()
        {
            return $outer;
        }

        public final RedBlack $outer;

        public Tree()
        {
            if(RedBlack.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = RedBlack.this;
                super();
                return;
            }
        }
    }

    public class Empty. extends Tree
        implements Product
    {

        public boolean isEmpty()
        {
            return true;
        }

        public boolean isBlack()
        {
            return true;
        }

        public Tree lookup(Object k)
        {
            return this;
        }

        public Tree upd(Object k, Object v)
        {
            return scala$collection$immutable$RedBlack$Empty$$$outer(). new RedTree(k, v, scala$collection$immutable$RedBlack$Empty$$$outer().Empty(), scala$collection$immutable$RedBlack$Empty$$$outer().Empty());
        }

        public Tree del(Object k)
        {
            return this;
        }

        public NonEmpty smallest()
        {
            throw new NoSuchElementException("empty map");
        }

        public Iterator iterator()
        {
            return Iterator$.MODULE$.empty();
        }

        public Stream toStream()
        {
            return Stream$.MODULE$.empty();
        }

        public void foreach(Function2 function2)
        {
        }

        public Empty. rng(Option from, Option until)
        {
            return this;
        }

        public Nothing$ first()
        {
            throw new NoSuchElementException("empty map");
        }

        public Nothing$ last()
        {
            throw new NoSuchElementException("empty map");
        }

        public int count()
        {
            return 0;
        }

        public String productPrefix()
        {
            return "Empty";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Empty.;
        }

        public int hashCode()
        {
            return 0x3ff952d;
        }

        public String toString()
        {
            return "Empty";
        }

        private Object readResolve()
        {
            return scala$collection$immutable$RedBlack$Empty$$$outer().Empty();
        }

        public RedBlack scala$collection$immutable$RedBlack$Empty$$$outer()
        {
            return $outer;
        }

        public volatile Object last()
        {
            throw last();
        }

        public volatile Object first()
        {
            throw first();
        }

        public volatile Tree rng(Option from, Option until)
        {
            return rng(from, until);
        }

        public Empty.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public class RedTree.
        implements Serializable
    {

        public final String toString()
        {
            return "RedTree";
        }

        public RedTree apply(Object key, Object value, Tree left, Tree right)
        {
            return $outer. new RedTree(key, value, left, right);
        }

        public Option unapply(RedTree x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple4(x$0.key(), x$0.value(), x$0.left(), x$0.right())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.RedTree();
        }

        private final RedBlack $outer;

        public RedTree.()
        {
            if(RedBlack.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = RedBlack.this;
                super();
                return;
            }
        }
    }

    public class RedTree extends NonEmpty
        implements Product
    {

        public Object key()
        {
            return key;
        }

        public Object value()
        {
            return value;
        }

        public Tree left()
        {
            return left;
        }

        public Tree right()
        {
            return right;
        }

        public boolean isBlack()
        {
            return false;
        }

        public RedTree copy(Object key, Object value, Tree left, Tree right)
        {
            return scala$collection$immutable$RedBlack$RedTree$$$outer(). new RedTree(key, value, left, right);
        }

        public Object copy$default$1()
        {
            return key();
        }

        public Object copy$default$2()
        {
            return value();
        }

        public Tree copy$default$3()
        {
            return left();
        }

        public Tree copy$default$4()
        {
            return right();
        }

        public String productPrefix()
        {
            return "RedTree";
        }

        public int productArity()
        {
            return 4;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 3: default 32
        //                       0 68
        //                       1 61
        //                       2 54
        //                       3 47;
               goto _L1 _L2 _L3 _L4 _L5
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L5:
            right();
              goto _L6
_L4:
            left();
              goto _L6
_L3:
            value();
              goto _L6
_L2:
            key();
_L6:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof RedTree;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof RedTree) && ((RedTree)x$1).scala$collection$immutable$RedBlack$RedTree$$$outer() == scala$collection$immutable$RedBlack$RedTree$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            RedTree redtree;
            Object obj4;
            redtree = (RedTree)x$1;
            obj4 = key();
            obj1 = redtree.key();
            obj = obj4;
            if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
            Object obj2;
            Object obj3;
            Object obj5;
            obj5 = value();
            obj3 = redtree.value();
            obj2 = obj5;
            if(obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
            Tree tree;
            Tree tree2 = left();
            tree2;
            tree2;
            tree = redtree.left();
            JVM INSTR ifnonnull 228;
               goto _L8 _L9
_L8:
            JVM INSTR pop ;
            if(tree == null) goto _L10; else goto _L6
_L9:
            tree;
            equals();
            JVM INSTR ifeq 281;
               goto _L10 _L6
_L10:
            Tree tree1;
            Tree tree3 = right();
            tree3;
            tree3;
            tree1 = redtree.right();
            JVM INSTR ifnonnull 260;
               goto _L11 _L12
_L11:
            JVM INSTR pop ;
            if(tree1 == null) goto _L13; else goto _L6
_L12:
            tree1;
            equals();
            JVM INSTR ifeq 281;
               goto _L13 _L6
_L13:
            if(!redtree.canEqual(this)) goto _L6; else goto _L14
_L14:
            if(true) goto _L2; else goto _L4
_L6:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L15
_L4:
            false;
_L15:
            return;
        }

        public RedBlack scala$collection$immutable$RedBlack$RedTree$$$outer()
        {
            return $outer;
        }

        private final Object key;
        private final Object value;
        private final Tree left;
        private final Tree right;

        public RedTree(Object key, Object value, Tree left, Tree right)
        {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
            super(RedBlack.this);
            scala.Product.class.$init$(this);
        }
    }

    public abstract class NonEmpty extends Tree
    {

        public boolean isEmpty()
        {
            return false;
        }

        public abstract Object key();

        public abstract Object value();

        public abstract Tree left();

        public abstract Tree right();

        public Tree lookup(Object k)
        {
            return ((Tree) (scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(k, key()) ? left().lookup(k) : scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(key(), k) ? right().lookup(k) : this));
        }

        public NonEmpty scala$collection$immutable$RedBlack$NonEmpty$$balanceLeft(boolean isBlack, Object z, Object zv, Tree l, Tree d)
        {
            Object obj;
label0:
            {
                boolean flag = false;
                RedTree redtree1 = null;
                if(l instanceof RedTree)
                {
                    flag = true;
                    if((redtree1 = (RedTree)l).left() instanceof RedTree)
                    {
                        RedTree redtree = (RedTree)redtree1.left();
                        obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree1.key(), redtree1.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree.key(), redtree.value(), redtree.left(), redtree.right()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(z, zv, redtree1.right(), d));
                        break label0;
                    }
                }
                if(flag && (redtree1.right() instanceof RedTree))
                {
                    RedTree redtree2 = (RedTree)redtree1.right();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree2.key(), redtree2.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree1.key(), redtree1.value(), redtree1.left(), redtree2.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(z, zv, redtree2.right(), d));
                } else
                {
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer().scala$collection$immutable$RedBlack$$mkTree(isBlack, z, zv, l, d);
                }
            }
            return ((NonEmpty) (obj));
        }

        public NonEmpty scala$collection$immutable$RedBlack$NonEmpty$$balanceRight(boolean isBlack, Object x, Object xv, Tree a, Tree r)
        {
            Object obj;
label0:
            {
                boolean flag = false;
                RedTree redtree1 = null;
                if(r instanceof RedTree)
                {
                    flag = true;
                    if((redtree1 = (RedTree)r).left() instanceof RedTree)
                    {
                        RedTree redtree = (RedTree)redtree1.left();
                        obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree.key(), redtree.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, a, redtree.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree1.key(), redtree1.value(), redtree.right(), redtree1.right()));
                        break label0;
                    }
                }
                if(flag && (redtree1.right() instanceof RedTree))
                {
                    RedTree redtree2 = (RedTree)redtree1.right();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree1.key(), redtree1.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, a, redtree1.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree2.key(), redtree2.value(), redtree2.left(), redtree2.right()));
                } else
                {
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer().scala$collection$immutable$RedBlack$$mkTree(isBlack, x, xv, a, r);
                }
            }
            return ((NonEmpty) (obj));
        }

        public Tree upd(Object k, Object v)
        {
            return scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(k, key()) ? scala$collection$immutable$RedBlack$NonEmpty$$balanceLeft(isBlack(), key(), value(), left().upd(k, v), right()) : scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(key(), k) ? scala$collection$immutable$RedBlack$NonEmpty$$balanceRight(isBlack(), key(), value(), left(), right().upd(k, v)) : scala$collection$immutable$RedBlack$NonEmpty$$$outer().scala$collection$immutable$RedBlack$$mkTree(isBlack(), k, v, left(), right());
        }

        public Tree del(Object k)
        {
            Object obj;
            if(scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(k, key()))
                obj = delLeft$1(k);
            else
            if(scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(key(), k))
                obj = delRight$1(k);
            else
                obj = append$1(left(), right());
            return ((Tree) (obj));
        }

        public NonEmpty smallest()
        {
            return left().isEmpty() ? this : left().smallest();
        }

        public Stream toStream()
        {
            return (Stream)((Stream)left().toStream().$plus$plus(Stream$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Tuple2[] {
                new Tuple2(key(), value())
            }))), Stream$.MODULE$.canBuildFrom())).$plus$plus(right().toStream(), Stream$.MODULE$.canBuildFrom());
        }

        public Iterator iterator()
        {
            return left().iterator().$plus$plus(new Serializable() {

                public final Iterator apply()
                {
                    return Iterator$.MODULE$.single(scala.Predef.Pair..MODULE$.apply($outer.key(), $outer.value()));
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final NonEmpty $outer;

                public 
                {
                    if(NonEmpty.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = NonEmpty.this;
                        super();
                        return;
                    }
                }
            }
).$plus$plus(new Serializable() {

                public final Iterator apply()
                {
                    return $outer.right().iterator();
                }

                public final volatile Object apply()
                {
                    return apply();
                }

                public static final long serialVersionUID = 0L;
                private final NonEmpty $outer;

                public 
                {
                    if(NonEmpty.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = NonEmpty.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public void foreach(Function2 f)
        {
            left().foreach(f);
            f.apply(key(), value());
            right().foreach(f);
        }

        public Tree rng(Option from, Option until)
        {
            from;
            None$ none$;
            none$ = None$.MODULE$;
            if(from != null)
                break MISSING_BLOCK_LABEL_17;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_53;
            break MISSING_BLOCK_LABEL_24;
            none$;
            equals();
            JVM INSTR ifeq 53;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_24;
_L2:
            break MISSING_BLOCK_LABEL_53;
            until;
            None$ none$1;
            none$1 = None$.MODULE$;
            if(until != null)
                break MISSING_BLOCK_LABEL_43;
            JVM INSTR pop ;
            if(none$1 != null)
                break MISSING_BLOCK_LABEL_53;
            break MISSING_BLOCK_LABEL_51;
            none$1;
            equals();
            JVM INSTR ifeq 53;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_51;
_L4:
            break MISSING_BLOCK_LABEL_53;
            return this;
            from;
            None$ none$2;
            none$2 = None$.MODULE$;
            if(from != null)
                break MISSING_BLOCK_LABEL_72;
            JVM INSTR pop ;
            if(none$2 == null)
                break MISSING_BLOCK_LABEL_108;
            break MISSING_BLOCK_LABEL_80;
            none$2;
            equals();
            JVM INSTR ifne 108;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_80;
_L6:
            break MISSING_BLOCK_LABEL_108;
            if(scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(key(), from.get()))
                return right().rng(from, until);
            until;
            None$ none$3;
            none$3 = None$.MODULE$;
            if(until != null)
                break MISSING_BLOCK_LABEL_127;
            JVM INSTR pop ;
            if(none$3 == null)
                break MISSING_BLOCK_LABEL_171;
            break MISSING_BLOCK_LABEL_135;
            none$3;
            equals();
            JVM INSTR ifne 171;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_135;
_L8:
            break MISSING_BLOCK_LABEL_171;
            if(scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(until.get(), key()) || !scala$collection$immutable$RedBlack$NonEmpty$$$outer().isSmaller(key(), until.get()))
                break MISSING_BLOCK_LABEL_284;
            Tree newLeft = left().rng(from, None$.MODULE$);
            Tree newRight = right().rng(None$.MODULE$, until);
            return ((Tree) (newLeft != left() || newRight != right() ? newLeft != scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty() ? newRight != scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty() ? rebalance(newLeft, newRight) : newLeft.upd(key(), value()) : newRight.upd(key(), value()) : this));
            return left().rng(from, until);
        }

        private Tuple4 compareDepth(Tree left, Tree right)
        {
            return unzipBoth$1(left, right, Nil$.MODULE$, Nil$.MODULE$, 0);
        }

        private Tree rebalance(Tree newLeft, Tree newRight)
        {
            Tree blkNewLeft;
            Tree blkNewRight;
            Tuple4 tuple4_1;
            blkNewLeft = scala$collection$immutable$RedBlack$NonEmpty$$$outer().scala$collection$immutable$RedBlack$$blacken(newLeft);
            blkNewRight = scala$collection$immutable$RedBlack$NonEmpty$$$outer().scala$collection$immutable$RedBlack$$blacken(newRight);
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
            scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(key(), value(), blkNewLeft, blkNewRight);
              goto _L5
_L4:
            Tree zippedTree;
            List zipFrom = findDepth$1(zipper, smallerDepth);
            RedTree union = leftMost ? scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(key(), value(), blkNewLeft, (Tree)zipFrom.head()) : scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(key(), value(), (Tree)zipFrom.head(), blkNewRight);
            zippedTree = (Tree)((LinearSeqOptimized)zipFrom.tail()).foldLeft(union, new Serializable(leftMost) {

                public final NonEmpty apply(Tree tree, NonEmpty node)
                {
                    return leftMost$1 ? $outer.balanceLeft(node.isBlack(), node.key(), node.value(), tree, node.right()) : $outer.balanceRight(node.isBlack(), node.key(), node.value(), node.left(), tree);
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return apply((Tree)v1, (NonEmpty)v2);
                }

                public static final long serialVersionUID = 0L;
                private final NonEmpty $outer;
                private final boolean leftMost$1;

                public 
                {
                    if(NonEmpty.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = NonEmpty.this;
                        this.leftMost$1 = leftMost$1;
                        super();
                        return;
                    }
                }
            }
);
            zippedTree;
_L5:
            return;
_L2:
            throw new MatchError(tuple4_1);
        }

        public Object first()
        {
            return left().isEmpty() ? key() : left().first();
        }

        public Object last()
        {
            return right().isEmpty() ? key() : right().last();
        }

        public int count()
        {
            return 1 + left().count() + right().count();
        }

        public RedBlack scala$collection$immutable$RedBlack$NonEmpty$$$outer()
        {
            return $outer;
        }

        private final NonEmpty balance$1(Object x, Object xv, Tree tl, Tree tr)
        {
            Tuple2 tuple2;
label0:
            {
                Object obj;
label1:
                {
                    tuple2 = new Tuple2(tl, tr);
                    if(tuple2 != null && (tuple2._1() instanceof RedTree))
                    {
                        RedTree redtree = (RedTree)tuple2._1();
                        if(tuple2._2() instanceof RedTree)
                        {
                            RedTree redtree1 = (RedTree)tuple2._2();
                            obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(x, xv, scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree.key(), redtree.value(), redtree.left(), redtree.right()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree1.key(), redtree1.value(), redtree1.left(), redtree1.right()));
                            break label1;
                        }
                    }
                    if(tuple2 != null && (tuple2._1() instanceof RedTree))
                    {
                        RedTree redtree2 = (RedTree)tuple2._1();
                        if(redtree2.left() instanceof RedTree)
                        {
                            RedTree redtree3 = (RedTree)redtree2.left();
                            obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree2.key(), redtree2.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree3.key(), redtree3.value(), redtree3.left(), redtree3.right()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, redtree2.right(), (Tree)tuple2._2()));
                            break label1;
                        }
                    }
                    if(tuple2 != null && (tuple2._1() instanceof RedTree))
                    {
                        RedTree redtree4 = (RedTree)tuple2._1();
                        if(redtree4.right() instanceof RedTree)
                        {
                            RedTree redtree5 = (RedTree)redtree4.right();
                            obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree5.key(), redtree5.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree4.key(), redtree4.value(), redtree4.left(), redtree5.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, redtree5.right(), (Tree)tuple2._2()));
                            break label1;
                        }
                    }
                    if(tuple2 != null && (tuple2._2() instanceof RedTree))
                    {
                        RedTree redtree6 = (RedTree)tuple2._2();
                        if(redtree6.right() instanceof RedTree)
                        {
                            RedTree redtree7 = (RedTree)redtree6.right();
                            obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree6.key(), redtree6.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, (Tree)tuple2._1(), redtree6.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree7.key(), redtree7.value(), redtree7.left(), redtree7.right()));
                            break label1;
                        }
                    }
                    if(tuple2 != null && (tuple2._2() instanceof RedTree))
                    {
                        RedTree redtree8 = (RedTree)tuple2._2();
                        if(redtree8.left() instanceof RedTree)
                        {
                            RedTree redtree9 = (RedTree)redtree8.left();
                            obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree9.key(), redtree9.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, (Tree)tuple2._1(), redtree9.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree8.key(), redtree8.value(), redtree9.right(), redtree8.right()));
                            break label1;
                        }
                    }
                    if(tuple2 == null)
                        break label0;
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, (Tree)tuple2._1(), (Tree)tuple2._2());
                }
                return ((NonEmpty) (obj));
            }
            throw new MatchError(tuple2);
        }

        private final RedTree subl$1(Tree t)
        {
            if(t instanceof BlackTree)
            {
                BlackTree blacktree = (BlackTree)t;
                return scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(blacktree.key(), blacktree.value(), blacktree.left(), blacktree.right());
            } else
            {
                throw package$.MODULE$.error((new StringBuilder()).append("Defect: invariance violation; expected black, got ").append(t).toString());
            }
        }

        private final NonEmpty balLeft$1(Object x, Object xv, Tree tl, Tree tr)
        {
label0:
            {
                Tuple2 tuple2 = new Tuple2(tl, tr);
                Object obj;
                if(tuple2 != null && (tuple2._1() instanceof RedTree))
                {
                    RedTree redtree = (RedTree)tuple2._1();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(x, xv, scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree.key(), redtree.value(), redtree.left(), redtree.right()), (Tree)tuple2._2());
                } else
                if(tuple2 != null && (tuple2._2() instanceof BlackTree))
                {
                    BlackTree blacktree = (BlackTree)tuple2._2();
                    obj = balance$1(x, xv, (Tree)tuple2._1(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(blacktree.key(), blacktree.value(), blacktree.left(), blacktree.right()));
                } else
                {
                    if(tuple2 == null || !(tuple2._2() instanceof RedTree))
                        break label0;
                    RedTree redtree1 = (RedTree)tuple2._2();
                    if(!(redtree1.left() instanceof BlackTree))
                        break label0;
                    BlackTree blacktree1 = (BlackTree)redtree1.left();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(blacktree1.key(), blacktree1.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, (Tree)tuple2._1(), blacktree1.left()), balance$1(redtree1.key(), redtree1.value(), blacktree1.right(), subl$1(redtree1.right())));
                }
                return ((NonEmpty) (obj));
            }
            throw package$.MODULE$.error((new StringBuilder()).append("Defect: invariance violation at ").append(right()).toString());
        }

        private final NonEmpty balRight$1(Object x, Object xv, Tree tl, Tree tr)
        {
label0:
            {
                Tuple2 tuple2 = new Tuple2(tl, tr);
                Object obj;
                if(tuple2 != null && (tuple2._2() instanceof RedTree))
                {
                    RedTree redtree = (RedTree)tuple2._2();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(x, xv, (Tree)tuple2._1(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(redtree.key(), redtree.value(), redtree.left(), redtree.right()));
                } else
                if(tuple2 != null && (tuple2._1() instanceof BlackTree))
                {
                    BlackTree blacktree = (BlackTree)tuple2._1();
                    obj = balance$1(x, xv, scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(blacktree.key(), blacktree.value(), blacktree.left(), blacktree.right()), (Tree)tuple2._2());
                } else
                {
                    if(tuple2 == null || !(tuple2._1() instanceof RedTree))
                        break label0;
                    RedTree redtree1 = (RedTree)tuple2._1();
                    if(!(redtree1.right() instanceof BlackTree))
                        break label0;
                    BlackTree blacktree1 = (BlackTree)redtree1.right();
                    obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(blacktree1.key(), blacktree1.value(), balance$1(redtree1.key(), redtree1.value(), subl$1(redtree1.left()), blacktree1.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(x, xv, blacktree1.right(), (Tree)tuple2._2()));
                }
                return ((NonEmpty) (obj));
            }
            throw package$.MODULE$.error((new StringBuilder()).append("Defect: invariance violation at ").append(left()).toString());
        }

        private final NonEmpty delLeft$1(Object k$1)
        {
            Tree tree = left();
            Object obj;
            if(tree instanceof BlackTree)
                obj = balLeft$1(key(), value(), left().del(k$1), right());
            else
                obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(key(), value(), left().del(k$1), right());
            return ((NonEmpty) (obj));
        }

        private final NonEmpty delRight$1(Object k$1)
        {
            Tree tree = right();
            Object obj;
            if(tree instanceof BlackTree)
                obj = balRight$1(key(), value(), left(), right().del(k$1));
            else
                obj = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(key(), value(), left(), right().del(k$1));
            return ((NonEmpty) (obj));
        }

        private final Tree append$1(Tree tl, Tree tr)
        {
            Tuple2 tuple2;
            Object obj;
            Empty. 1;
            tuple2 = new Tuple2(tl, tr);
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_60;
            1 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            1;
            1;
            obj = tuple2._1();
            JVM INSTR ifnonnull 40;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_31;
_L2:
            break MISSING_BLOCK_LABEL_40;
            JVM INSTR pop ;
            if(obj != null)
                break MISSING_BLOCK_LABEL_60;
            break MISSING_BLOCK_LABEL_48;
            obj;
            equals();
            JVM INSTR ifeq 60;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_48;
_L4:
            break MISSING_BLOCK_LABEL_60;
            Object obj1;
            obj1 = (Tree)tuple2._2();
            break MISSING_BLOCK_LABEL_688;
            Object obj2;
            Empty. 2;
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_110;
            2 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            2;
            2;
            obj2 = tuple2._2();
            JVM INSTR ifnonnull 90;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_81;
_L6:
            break MISSING_BLOCK_LABEL_90;
            JVM INSTR pop ;
            if(obj2 != null)
                break MISSING_BLOCK_LABEL_110;
            break MISSING_BLOCK_LABEL_98;
            obj2;
            equals();
            JVM INSTR ifeq 110;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_98;
_L8:
            break MISSING_BLOCK_LABEL_110;
            obj1 = (Tree)tuple2._1();
            break MISSING_BLOCK_LABEL_688;
            if(tuple2 != null && (tuple2._1() instanceof RedTree))
            {
                RedTree redtree = (RedTree)tuple2._1();
                if(tuple2._2() instanceof RedTree)
                {
                    RedTree redtree1 = (RedTree)tuple2._2();
                    Tree tree = append$1(redtree.right(), redtree1.left());
                    RedTree redtree3;
                    if(tree instanceof RedTree)
                    {
                        RedTree redtree2 = (RedTree)tree;
                        redtree3 = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree2.key(), redtree2.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree.key(), redtree.value(), redtree.left(), redtree2.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree1.key(), redtree1.value(), redtree2.right(), redtree1.right()));
                    } else
                    {
                        redtree3 = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree.key(), redtree.value(), redtree.left(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree1.key(), redtree1.value(), tree, redtree1.right()));
                    }
                    obj1 = redtree3;
                    break MISSING_BLOCK_LABEL_688;
                }
            }
            if(tuple2 != null && (tuple2._1() instanceof BlackTree))
            {
                BlackTree blacktree = (BlackTree)tuple2._1();
                if(tuple2._2() instanceof BlackTree)
                {
                    BlackTree blacktree1 = (BlackTree)tuple2._2();
                    Tree tree1 = append$1(blacktree.right(), blacktree1.left());
                    Object obj3;
                    if(tree1 instanceof RedTree)
                    {
                        RedTree redtree4 = (RedTree)tree1;
                        obj3 = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree4.key(), redtree4.value(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(blacktree.key(), blacktree.value(), blacktree.left(), redtree4.left()), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(blacktree1.key(), blacktree1.value(), redtree4.right(), blacktree1.right()));
                    } else
                    {
                        obj3 = balLeft$1(blacktree.key(), blacktree.value(), blacktree.left(), scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new BlackTree(blacktree1.key(), blacktree1.value(), tree1, blacktree1.right()));
                    }
                    obj1 = obj3;
                    break MISSING_BLOCK_LABEL_688;
                }
            }
            if(tuple2 != null && (tuple2._2() instanceof RedTree))
            {
                RedTree redtree5 = (RedTree)tuple2._2();
                obj1 = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree5.key(), redtree5.value(), append$1((Tree)tuple2._1(), redtree5.left()), redtree5.right());
            } else
            {
                if(tuple2 == null || !(tuple2._1() instanceof RedTree))
                    break MISSING_BLOCK_LABEL_691;
                RedTree redtree6 = (RedTree)tuple2._1();
                obj1 = scala$collection$immutable$RedBlack$NonEmpty$$$outer(). new RedTree(redtree6.key(), redtree6.value(), redtree6.left(), append$1(redtree6.right(), (Tree)tuple2._2()));
            }
            return ((Tree) (obj1));
            throw new MatchError(tuple2);
        }

        private final List unzip$1(List zipper, boolean leftMost)
        {
            Tree next;
            Empty. 1;
            do
            {
                next = leftMost ? ((NonEmpty)zipper.head()).left() : ((NonEmpty)zipper.head()).right();
                if(!(next instanceof NonEmpty))
                    break;
                NonEmpty nonempty = (NonEmpty)next;
                zipper = zipper.$colon$colon(nonempty);
            } while(true);
            1 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            1;
            if(1 != null)
                break MISSING_BLOCK_LABEL_76;
            JVM INSTR pop ;
            if(next != null)
                break MISSING_BLOCK_LABEL_86;
            break MISSING_BLOCK_LABEL_84;
            next;
            equals();
            JVM INSTR ifeq 86;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_84;
_L2:
            break MISSING_BLOCK_LABEL_86;
            return zipper;
            throw new MatchError(next);
        }

        private final Tuple4 unzipBoth$1(Tree left, Tree right, List leftZipper, List rightZipper, int smallerDepth)
        {
            Object obj;
            Tuple2 tuple2;
            Empty. 1;
            do
            {
                tuple2 = new Tuple2(left, right);
                if(tuple2 != null && (tuple2._1() instanceof BlackTree))
                {
                    BlackTree blacktree = (BlackTree)tuple2._1();
                    if(tuple2._2() instanceof BlackTree)
                    {
                        BlackTree blacktree1 = (BlackTree)tuple2._2();
                        smallerDepth++;
                        rightZipper = rightZipper.$colon$colon(blacktree1);
                        leftZipper = leftZipper.$colon$colon(blacktree);
                        right = blacktree1.left();
                        left = blacktree.right();
                        continue;
                    }
                }
                if(tuple2 != null && (tuple2._1() instanceof RedTree))
                {
                    RedTree redtree = (RedTree)tuple2._1();
                    if(tuple2._2() instanceof RedTree)
                    {
                        RedTree redtree1 = (RedTree)tuple2._2();
                        rightZipper = rightZipper.$colon$colon(redtree1);
                        leftZipper = leftZipper.$colon$colon(redtree);
                        right = redtree1.left();
                        left = redtree.right();
                        continue;
                    }
                }
                if(tuple2 != null && (tuple2._2() instanceof RedTree))
                {
                    RedTree redtree2 = (RedTree)tuple2._2();
                    rightZipper = rightZipper.$colon$colon(redtree2);
                    right = redtree2.left();
                    continue;
                }
                if(tuple2 == null || !(tuple2._1() instanceof RedTree))
                    break;
                RedTree redtree3 = (RedTree)tuple2._1();
                leftZipper = leftZipper.$colon$colon(redtree3);
                left = redtree3.right();
            } while(true);
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_362;
            1 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            1;
            1;
            obj = tuple2._1();
            JVM INSTR ifnonnull 291;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_282;
_L2:
            break MISSING_BLOCK_LABEL_291;
            JVM INSTR pop ;
            if(obj != null)
                break MISSING_BLOCK_LABEL_362;
            break MISSING_BLOCK_LABEL_299;
            obj;
            equals();
            JVM INSTR ifeq 362;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_299;
_L4:
            break MISSING_BLOCK_LABEL_362;
            Object obj1;
            Empty. 2 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            2;
            2;
            obj1 = tuple2._2();
            JVM INSTR ifnonnull 326;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_317;
_L6:
            break MISSING_BLOCK_LABEL_326;
            JVM INSTR pop ;
            if(obj1 != null)
                break MISSING_BLOCK_LABEL_362;
            break MISSING_BLOCK_LABEL_334;
            obj1;
            equals();
            JVM INSTR ifeq 362;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_334;
_L8:
            break MISSING_BLOCK_LABEL_362;
            Tuple4 tuple4;
            tuple4 = new Tuple4(Nil$.MODULE$, BoxesRunTime.boxToBoolean(true), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToInteger(smallerDepth));
            break MISSING_BLOCK_LABEL_554;
            Object obj2;
            Empty. 3;
            if(tuple2 == null)
                break MISSING_BLOCK_LABEL_460;
            3 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            3;
            3;
            obj2 = tuple2._1();
            JVM INSTR ifnonnull 394;
               goto _L9 _L10
_L9:
            break MISSING_BLOCK_LABEL_385;
_L10:
            break MISSING_BLOCK_LABEL_394;
            JVM INSTR pop ;
            if(obj2 != null)
                break MISSING_BLOCK_LABEL_460;
            break MISSING_BLOCK_LABEL_402;
            obj2;
            equals();
            JVM INSTR ifeq 460;
               goto _L11 _L12
_L11:
            break MISSING_BLOCK_LABEL_402;
_L12:
            break MISSING_BLOCK_LABEL_460;
            if(tuple2._2() instanceof BlackTree)
            {
                BlackTree blacktree2 = (BlackTree)tuple2._2();
                tuple4 = new Tuple4(unzip$1(rightZipper.$colon$colon(blacktree2), true), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToBoolean(true), BoxesRunTime.boxToInteger(smallerDepth));
                break MISSING_BLOCK_LABEL_554;
            }
            Object obj3;
            BlackTree blacktree3;
            Empty. 4;
            if(tuple2 == null || !(tuple2._1() instanceof BlackTree))
                break MISSING_BLOCK_LABEL_557;
            blacktree3 = (BlackTree)tuple2._1();
            4 = scala$collection$immutable$RedBlack$NonEmpty$$$outer().Empty();
            4;
            4;
            obj3 = tuple2._2();
            JVM INSTR ifnonnull 513;
               goto _L13 _L14
_L13:
            break MISSING_BLOCK_LABEL_504;
_L14:
            break MISSING_BLOCK_LABEL_513;
            JVM INSTR pop ;
            if(obj3 != null)
                break MISSING_BLOCK_LABEL_557;
            break MISSING_BLOCK_LABEL_521;
            obj3;
            equals();
            JVM INSTR ifeq 557;
               goto _L15 _L16
_L15:
            break MISSING_BLOCK_LABEL_521;
_L16:
            break MISSING_BLOCK_LABEL_557;
            tuple4 = new Tuple4(unzip$1(leftZipper.$colon$colon(blacktree3), false), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToBoolean(false), BoxesRunTime.boxToInteger(smallerDepth));
            return tuple4;
            throw new MatchError(tuple2);
        }

        private final List findDepth$1(List zipper, int depth)
        {
            do
            {
                boolean flag = false;
                .colon.colon colon = null;
                if(zipper instanceof .colon.colon)
                {
                    flag = true;
                    if((colon = (.colon.colon)zipper).hd$1() instanceof BlackTree)
                    {
                        if(depth == 1)
                            return zipper;
                        depth--;
                        zipper = colon.tl$1();
                        continue;
                    }
                }
                if(!flag)
                    break;
                zipper = colon.tl$1();
            } while(true);
            Nil$.MODULE$;
            if(Nil$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_78;
            JVM INSTR pop ;
            if(zipper != null)
                break MISSING_BLOCK_LABEL_95;
            break MISSING_BLOCK_LABEL_85;
            zipper;
            equals();
            JVM INSTR ifeq 95;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_85;
_L2:
            break MISSING_BLOCK_LABEL_95;
            throw package$.MODULE$.error("Defect: unexpected empty zipper while computing range");
            throw new MatchError(zipper);
        }

        public NonEmpty()
        {
        }
    }

    public class BlackTree.
        implements Serializable
    {

        public final String toString()
        {
            return "BlackTree";
        }

        public BlackTree apply(Object key, Object value, Tree left, Tree right)
        {
            return $outer. new BlackTree(key, value, left, right);
        }

        public Option unapply(BlackTree x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple4(x$0.key(), x$0.value(), x$0.left(), x$0.right())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.BlackTree();
        }

        private final RedBlack $outer;

        public BlackTree.()
        {
            if(RedBlack.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = RedBlack.this;
                super();
                return;
            }
        }
    }

    public class BlackTree extends NonEmpty
        implements Product
    {

        public Object key()
        {
            return key;
        }

        public Object value()
        {
            return value;
        }

        public Tree left()
        {
            return left;
        }

        public Tree right()
        {
            return right;
        }

        public boolean isBlack()
        {
            return true;
        }

        public BlackTree copy(Object key, Object value, Tree left, Tree right)
        {
            return scala$collection$immutable$RedBlack$BlackTree$$$outer(). new BlackTree(key, value, left, right);
        }

        public Object copy$default$1()
        {
            return key();
        }

        public Object copy$default$2()
        {
            return value();
        }

        public Tree copy$default$3()
        {
            return left();
        }

        public Tree copy$default$4()
        {
            return right();
        }

        public String productPrefix()
        {
            return "BlackTree";
        }

        public int productArity()
        {
            return 4;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 3: default 32
        //                       0 68
        //                       1 61
        //                       2 54
        //                       3 47;
               goto _L1 _L2 _L3 _L4 _L5
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L5:
            right();
              goto _L6
_L4:
            left();
              goto _L6
_L3:
            value();
              goto _L6
_L2:
            key();
_L6:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof BlackTree;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof BlackTree) && ((BlackTree)x$1).scala$collection$immutable$RedBlack$BlackTree$$$outer() == scala$collection$immutable$RedBlack$BlackTree$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            BlackTree blacktree;
            Object obj4;
            blacktree = (BlackTree)x$1;
            obj4 = key();
            obj1 = blacktree.key();
            obj = obj4;
            if(obj4 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
            Object obj2;
            Object obj3;
            Object obj5;
            obj5 = value();
            obj3 = blacktree.value();
            obj2 = obj5;
            if(obj5 != obj3 ? obj2 != null ? (obj2 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj2, obj3) : (obj2 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj2, obj3) : !obj2.equals(obj3) : true : false) goto _L6; else goto _L7
_L7:
            Tree tree;
            Tree tree2 = left();
            tree2;
            tree2;
            tree = blacktree.left();
            JVM INSTR ifnonnull 228;
               goto _L8 _L9
_L8:
            JVM INSTR pop ;
            if(tree == null) goto _L10; else goto _L6
_L9:
            tree;
            equals();
            JVM INSTR ifeq 281;
               goto _L10 _L6
_L10:
            Tree tree1;
            Tree tree3 = right();
            tree3;
            tree3;
            tree1 = blacktree.right();
            JVM INSTR ifnonnull 260;
               goto _L11 _L12
_L11:
            JVM INSTR pop ;
            if(tree1 == null) goto _L13; else goto _L6
_L12:
            tree1;
            equals();
            JVM INSTR ifeq 281;
               goto _L13 _L6
_L13:
            if(!blacktree.canEqual(this)) goto _L6; else goto _L14
_L14:
            if(true) goto _L2; else goto _L4
_L6:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L15
_L4:
            false;
_L15:
            return;
        }

        public RedBlack scala$collection$immutable$RedBlack$BlackTree$$$outer()
        {
            return $outer;
        }

        private final Object key;
        private final Object value;
        private final Tree left;
        private final Tree right;

        public BlackTree(Object key, Object value, Tree left, Tree right)
        {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
            super(RedBlack.this);
            scala.Product.class.$init$(this);
        }
    }


    private Empty. Empty$lzycompute()
    {
        RedBlack redblack = this;
        JVM INSTR monitorenter ;
        if(Empty$module == null)
            Empty$module = new Empty.();
        this;
        JVM INSTR monitorexit ;
        return Empty$module;
        redblack;
        JVM INSTR monitorexit ;
        throw ;
    }

    private RedTree. RedTree$lzycompute()
    {
        RedBlack redblack = this;
        JVM INSTR monitorenter ;
        if(RedTree$module == null)
            RedTree$module = new RedTree.();
        this;
        JVM INSTR monitorexit ;
        return RedTree$module;
        redblack;
        JVM INSTR monitorexit ;
        throw ;
    }

    private BlackTree. BlackTree$lzycompute()
    {
        RedBlack redblack = this;
        JVM INSTR monitorenter ;
        if(BlackTree$module == null)
            BlackTree$module = new BlackTree.();
        this;
        JVM INSTR monitorexit ;
        return BlackTree$module;
        redblack;
        JVM INSTR monitorexit ;
        throw ;
    }

    public abstract boolean isSmaller(Object obj, Object obj1);

    public Tree scala$collection$immutable$RedBlack$$blacken(Tree t)
    {
        Object obj;
        if(t instanceof RedTree)
        {
            RedTree redtree = (RedTree)t;
            obj = new BlackTree(redtree.key(), redtree.value(), redtree.left(), redtree.right());
        } else
        {
            obj = t;
        }
        return ((Tree) (obj));
    }

    public NonEmpty scala$collection$immutable$RedBlack$$mkTree(boolean isBlack, Object k, Object v, Tree l, Tree r)
    {
        return ((NonEmpty) (isBlack ? new BlackTree(k, v, l, r) : new RedTree(k, v, l, r)));
    }

    public Empty. Empty()
    {
        return Empty$module != null ? Empty$module : Empty$lzycompute();
    }

    public RedTree. RedTree()
    {
        return RedTree$module != null ? RedTree$module : RedTree$lzycompute();
    }

    public BlackTree. BlackTree()
    {
        return BlackTree$module != null ? BlackTree$module : BlackTree$lzycompute();
    }

    public RedBlack()
    {
    }

    public static final long serialVersionUID = 0x789fc834ea731979L;
    private volatile Empty. Empty$module;
    private volatile RedTree. RedTree$module;
    private volatile BlackTree. BlackTree$module;
}
