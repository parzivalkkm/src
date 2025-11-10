// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParArray.scala

package scala.collection.parallel.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Array$;
import scala.Function0;
import scala.Function1;
import scala.Function2;
import scala.Function3;
import scala.Function4;
import scala.Function5;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.PartialFunction;
import scala.Predef;
import scala.Predef$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.Tuple3;
import scala.collection.BufferedIterator;
import scala.collection.GenIterable;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.SeqLike;
import scala.collection.Traversable;
import scala.collection.TraversableOnce;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.Growable;
import scala.collection.generic.Signalling;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.immutable.Set;
import scala.collection.immutable.Stream;
import scala.collection.immutable.Vector;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.ArraySeq;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.UnrolledBuffer;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.CombinerFactory;
import scala.collection.parallel.IterableSplitter;
import scala.collection.parallel.ParIterable;
import scala.collection.parallel.ParIterableLike;
import scala.collection.parallel.ParIterableView;
import scala.collection.parallel.ParSeq;
import scala.collection.parallel.ParSeqLike;
import scala.collection.parallel.ParSeqView;
import scala.collection.parallel.PreciseSplitter;
import scala.collection.parallel.RemainsIterator;
import scala.collection.parallel.SeqSplitter;
import scala.collection.parallel.Splitter;
import scala.collection.parallel.Task;
import scala.collection.parallel.TaskSupport;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.package$;
import scala.math.Integral;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.IntRef;
import scala.runtime.RichInt$;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.parallel.mutable:
//            ParSeq, ParArray$, ResizableParArrayCombiner, ParIterable, 
//            ExposedArrayBuffer, UnrolledParArrayCombiner

public class ParArray
    implements scala.collection.parallel.mutable.ParSeq, Serializable
{
    public class Map
        implements Task
    {

        public Throwable throwable()
        {
            return throwable;
        }

        public void throwable_$eq(Throwable x$1)
        {
            throwable = x$1;
        }

        public Object repr()
        {
            return scala.collection.parallel.Task.class.repr(this);
        }

        public void merge(Object that)
        {
            scala.collection.parallel.Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            scala.collection.parallel.Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            scala.collection.parallel.Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            scala.collection.parallel.Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            scala.collection.parallel.Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            scala.collection.parallel.Task.class.signalAbort(this);
        }

        public void result()
        {
        }

        public void result_$eq(BoxedUnit x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            Object tarr[] = targetarr;
            Object sarr[] = scala$collection$parallel$mutable$ParArray$Map$$$outer().scala$collection$parallel$mutable$ParArray$$array();
            int i = offset;
            for(int until = offset + howmany; i < until; i++)
                tarr[i] = f.apply(sarr[i]);

        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Map[] {
                scala$collection$parallel$mutable$ParArray$Map$$$outer(). new Map(f, targetarr, offset, fp), scala$collection$parallel$mutable$ParArray$Map$$$outer(). new Map(f, targetarr, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(scala$collection$parallel$mutable$ParArray$Map$$$outer().length(), scala$collection$parallel$mutable$ParArray$Map$$$outer().tasksupport().parallelismLevel());
        }

        public ParArray scala$collection$parallel$mutable$ParArray$Map$$$outer()
        {
            return $outer;
        }

        public volatile Seq split()
        {
            return split();
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((BoxedUnit)x$1);
        }

        public volatile Object result()
        {
            result();
            return BoxedUnit.UNIT;
        }

        private final Function1 f;
        private final Object targetarr[];
        private final int offset;
        private final int howmany;
        private BoxedUnit result;
        public final ParArray $outer;
        private volatile Throwable throwable;

        public Map(Function1 f, Object targetarr[], int offset, int howmany)
        {
            this.f = f;
            this.targetarr = targetarr;
            this.offset = offset;
            this.howmany = howmany;
            if(ParArray.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParArray.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }

    public class ScanToArray
        implements Task
    {

        public Throwable throwable()
        {
            return throwable;
        }

        public void throwable_$eq(Throwable x$1)
        {
            throwable = x$1;
        }

        public Object repr()
        {
            return scala.collection.parallel.Task.class.repr(this);
        }

        public void merge(Object that)
        {
            scala.collection.parallel.Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            scala.collection.parallel.Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            scala.collection.parallel.Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            scala.collection.parallel.Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            scala.collection.parallel.Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            scala.collection.parallel.Task.class.signalAbort(this);
        }

        public void result()
        {
        }

        public void result_$eq(BoxedUnit x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            iterate(tree);
        }

        private void iterate(scala.collection.parallel.ParIterableLike.ScanTree tree)
        {
            scala.collection.parallel.ParIterableLike.ScanLeaf scanleaf;
            boolean flag;
            do
            {
                flag = false;
                scanleaf = null;
                if(!(tree instanceof scala.collection.parallel.ParIterableLike.ScanNode))
                    break;
                scala.collection.parallel.ParIterableLike.ScanNode scannode = (scala.collection.parallel.ParIterableLike.ScanNode)tree;
                iterate(scannode.left());
                tree = scannode.right();
            } while(true);
            if(tree instanceof scala.collection.parallel.ParIterableLike.ScanLeaf)
            {
                flag = true;
                if((scanleaf = (scala.collection.parallel.ParIterableLike.ScanLeaf)tree).prev() instanceof Some)
                {
                    Some some = (Some)scanleaf.prev();
                    scanLeaf(scala$collection$parallel$mutable$ParArray$ScanToArray$$$outer().scala$collection$parallel$mutable$ParArray$$array(), targetarr, scanleaf.from(), scanleaf.len(), ((scala.collection.parallel.ParIterableLike.ScanLeaf)some.x()).acc());
                    break MISSING_BLOCK_LABEL_172;
                }
            }
            if(!flag)
                break MISSING_BLOCK_LABEL_173;
            None$.MODULE$;
            Option option;
            option = scanleaf.prev();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_135;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_173;
            break MISSING_BLOCK_LABEL_143;
            option;
            equals();
            JVM INSTR ifeq 173;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_143;
_L2:
            break MISSING_BLOCK_LABEL_173;
            scanLeaf(scala$collection$parallel$mutable$ParArray$ScanToArray$$$outer().scala$collection$parallel$mutable$ParArray$$array(), targetarr, scanleaf.from(), scanleaf.len(), z);
            return;
            throw new MatchError(tree);
        }

        private void scanLeaf(Object srcarr[], Object targetarr[], int from, int len, Object startval)
        {
            int i = from;
            int until = from + len;
            Object curr = startval;
            Function2 operation = op;
            while(i < until) 
            {
                curr = operation.apply(curr, srcarr[i]);
                i++;
                targetarr[i] = curr;
            }
        }

        public Seq split()
        {
            scala.collection.parallel.ParIterableLike.ScanTree scantree = tree;
            if(scantree instanceof scala.collection.parallel.ParIterableLike.ScanNode)
            {
                scala.collection.parallel.ParIterableLike.ScanNode scannode = (scala.collection.parallel.ParIterableLike.ScanNode)scantree;
                return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ScanToArray[] {
                    scala$collection$parallel$mutable$ParArray$ScanToArray$$$outer(). new ScanToArray(scannode.left(), z, op, targetarr), scala$collection$parallel$mutable$ParArray$ScanToArray$$$outer(). new ScanToArray(scannode.right(), z, op, targetarr)
                })));
            } else
            {
                throw scala.sys.package$.MODULE$.error("Can only split scan tree internal nodes.");
            }
        }

        public boolean shouldSplitFurther()
        {
            scala.collection.parallel.ParIterableLike.ScanTree scantree = tree;
            boolean flag;
            if(scantree instanceof scala.collection.parallel.ParIterableLike.ScanNode)
                flag = true;
            else
                flag = false;
            return flag;
        }

        public ParArray scala$collection$parallel$mutable$ParArray$ScanToArray$$$outer()
        {
            return $outer;
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((BoxedUnit)x$1);
        }

        public volatile Object result()
        {
            result();
            return BoxedUnit.UNIT;
        }

        private final scala.collection.parallel.ParIterableLike.ScanTree tree;
        private final Object z;
        private final Function2 op;
        private final Object targetarr[];
        private BoxedUnit result;
        public final ParArray $outer;
        private volatile Throwable throwable;

        public ScanToArray(scala.collection.parallel.ParIterableLike.ScanTree tree, Object z, Function2 op, Object targetarr[])
        {
            this.tree = tree;
            this.z = z;
            this.op = op;
            this.targetarr = targetarr;
            if(ParArray.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParArray.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }

    public class ParArrayIterator.
    {

        public int $lessinit$greater$default$1()
        {
            return 0;
        }

        public int $lessinit$greater$default$2()
        {
            return $outer.length();
        }

        public Object[] $lessinit$greater$default$3()
        {
            return $outer.scala$collection$parallel$mutable$ParArray$$array();
        }

        private final ParArray $outer;

        public ParArrayIterator.()
        {
            if(ParArray.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParArray.this;
                super();
                return;
            }
        }

        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$1

/* anonymous class */
        public class anonfun._cls1 extends scala.runtime.AbstractFunction2.mcIII.sp
            implements Serializable
        {

            public final int apply(int x$1, int x$2)
            {
                return x$1 + x$2;
            }

            public int apply$mcIII$sp(int x$1, int x$2)
            {
                return x$1 + x$2;
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
            }

            public static final long serialVersionUID = 0L;

        }


        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$psplit$1

/* anonymous class */
        public class anonfun.psplit._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final ParArrayIterator apply(int sz)
            {
                if(traversed$1.elem >= $outer.until()) goto _L2; else goto _L1
_L1:
                int start;
                int end;
                start = traversed$1.elem;
                int i = traversed$1.elem + sz;
                Predef$ predef$ = Predef$.MODULE$;
                end = RichInt$.MODULE$.min$extension(i, $outer.until());
                traversed$1.elem = end;
                $outer.outer(). new ParArrayIterator(start, end, $outer.arr());
                  goto _L3
_L2:
                $outer.outer(). new ParArrayIterator(traversed$1.elem, traversed$1.elem, $outer.arr());
_L3:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;
            private final IntRef traversed$1;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.traversed$1 = traversed$1;
                        super();
                        return;
                    }
                }
        }


        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$copy2builder$2

/* anonymous class */
        public class anonfun.copy2builder._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(ResizableParArrayCombiner pac)
            {
                Object targetarr[] = ((ExposedArrayBuffer)pac.lastbuff()).internalArray();
                Array$.MODULE$.copy(((Object) ($outer.arr())), $outer.i(), ((Object) (targetarr)), ((SeqLike)pac.lastbuff()).size(), $outer.until() - $outer.i());
                ((ExposedArrayBuffer)pac.lastbuff()).setInternalSize($outer.remaining());
            }

            public final volatile Object apply(Object v1)
            {
                apply((ResizableParArrayCombiner)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        return;
                    }
                }
        }


        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$copy2builder$1

/* anonymous class */
        public class anonfun.copy2builder._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
            implements Serializable
        {

            public final void apply()
            {
                apply$mcV$sp();
            }

            public void apply$mcV$sp()
            {
                $outer.outer().builder2ops(cb$2).ifIs(new Serializable() {

                    public final void apply(UnrolledParArrayCombiner pac)
                    {
                        Object targetarr[] = (Object[])pac.buff().lastPtr().array();
        public class anonfun.copy2builder._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
            implements Serializable
        {

            public final void apply()
            {
                apply$mcV$sp();
            }

            public void apply$mcV$sp()
            {
                $outer.outer().builder2ops(cb$2).ifIs(new Serializable()                         Array$.MODULE$.copy(((Object) ($outer.outer.arr())), $outer.outer.i(), ((Object) (targetarr)), 0, $outer.outer.until() - $outer.outer().i());
                        pac.buff().size_$eq((pac.buff().size() + $outer.outer().until()) - $outer.outer().i());
                        pac.buff().lastPtr().size_$eq($outer.outer().until() - $outer.outer().i());
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((UnrolledParArrayCombiner)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.copy2builder._cls1 $outer;

                        public 
                        {
                            if(anonfun.copy2builder._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = anonfun.copy2builder._cls1.this;
                                super();
                                return;
                            }
                        }
                }
).otherwise(new Serializable() {

                    public final void apply()
                    {
                        apply$mcV$sp();
                    }

                    public void apply$mcV$sp()
                    {
                        $outer.outer.copy2builder_quick($outer._fld2, $outer.outer.arr(), $outer.outer.until(), $outer.outer().i());
                        $outer.outer().eq($outer.outer().until());
                    }

                    public final volatile Object apply()
                    {
                        apply();
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.copy2builder._cls1 $outer;

                        public 
                        {
                            if(anonfun.copy2builder._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = anonfun.copy2builder._cls1.this;
                                super();
                                return;
                            }
                        }
                }
, ClassTag$.MODULE$.apply(scala/collection/parallel/mutable/UnrolledParArrayCombiner));
            }

            public ParArrayIterator scala$collection$parallel$mutable$ParArray$ParArrayIterator$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                apply();
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final ParArrayIterator $outer;
            public final Builder cb$2;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.cb$2 = cb$2;
                        super();
                        return;
                    }
                }
        }


        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$reverse2combiner$2

/* anonymous class */
        public class anonfun.reverse2combiner._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(ResizableParArrayCombiner pac)
            {
                int sz = $outer.remaining();
                pac.sizeHint(sz);
                Object targetarr[] = ((ExposedArrayBuffer)pac.lastbuff()).internalArray();
                $outer.reverse2combiner_quick(targetarr, $outer.arr(), 0, $outer.i(), $outer.until());
                ((ExposedArrayBuffer)pac.lastbuff()).setInternalSize(sz);
            }

            public final volatile Object apply(Object v1)
            {
                apply((ResizableParArrayCombiner)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        return;
                    }
                }
        }


        // Unreferenced inner class scala/collection/parallel/mutable/ParArray$ParArrayIterator$$anonfun$reverse2combiner$1

/* anonymous class */
        public class anonfun.reverse2combiner._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
            implements Serializable
        {

            public final void apply()
            {
                apply$mcV$sp();
            }

            public void apply$mcV$sp()
            {
                $outer.outer().builder2ops(cb$3).ifIs(new Serializable() {

                    public final void apply(UnrolledParArrayCombiner pac)
                    {
        public class anonfun.reverse2combiner._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
            implements Serializable
        {

            public final void apply()
            {
                apply$mcV$sp();
            }

            public void apply$mcV$sp()
            {
                $outer.outer().builder2ops(cb$3).ifIs(new Serializable()                         int sz = $outer.outer.remaining();
                        pac.sizeHint(sz);
                        Object targetarr[] = (Object[])pac.buff().lastPtr().array();
                        $outer.outer.reverse2combiner_quick(targetarr, $outer.outer.arr(), 0, $outer.outer().i(), $outer.outer().until());
                        pac.buff().size_$eq(pac.buff().size() + sz);
                        pac.buff().lastPtr().size_$eq(sz);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        apply((UnrolledParArrayCombiner)v1);
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    private final anonfun.reverse2combiner._cls1 $outer;

                        public 
                        {
                            if(anonfun.reverse2combiner._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = anonfun.reverse2combiner._cls1.this;
                                super();
                                return;
                            }
                        }
                }
).otherwise(new Serializable() {

                    public final void apply()
                    {
                        $outer.outer.reverse2combiner($outer._fld3);
                    }

                    public void apply$mcV$sp()
                    {
                        $outer.outer.reverse2combiner($outer._fld3);
                    }

                    public final volatile Object apply()
                    {
                        apply();
                        return BoxedUnit.UNIT;
                    }

                    public static final long serialVersionUID = 0L;
                    public final anonfun.reverse2combiner._cls1 $outer;

                        public 
                        {
                            if(anonfun.reverse2combiner._cls1.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = anonfun.reverse2combiner._cls1.this;
                                super();
                                return;
                            }
                        }
                }
, ClassTag$.MODULE$.apply(scala/collection/parallel/mutable/UnrolledParArrayCombiner));
            }

            public ParArrayIterator scala$collection$parallel$mutable$ParArray$ParArrayIterator$$anonfun$$$outer()
            {
                return $outer;
            }

            public final volatile Object apply()
            {
                apply();
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            public final ParArrayIterator $outer;
            public final Combiner cb$3;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.cb$3 = cb$3;
                        super();
                        return;
                    }
                }
        }

    }

    public class ParArrayIterator
        implements SeqSplitter
    {

        public Seq splitWithSignalling()
        {
            return scala.collection.parallel.SeqSplitter.class.splitWithSignalling(this);
        }

        public Seq psplitWithSignalling(Seq sizes)
        {
            return scala.collection.parallel.SeqSplitter.class.psplitWithSignalling(this, sizes);
        }

        public scala.collection.parallel.SeqSplitter.Taken newTaken(int until)
        {
            return scala.collection.parallel.SeqSplitter.class.newTaken(this, until);
        }

        public SeqSplitter take(int n)
        {
            return scala.collection.parallel.SeqSplitter.class.take(this, n);
        }

        public SeqSplitter slice(int from1, int until1)
        {
            return scala.collection.parallel.SeqSplitter.class.slice(this, from1, until1);
        }

        public scala.collection.parallel.SeqSplitter.Mapped map(Function1 f)
        {
            return scala.collection.parallel.SeqSplitter.class.map(this, f);
        }

        public scala.collection.parallel.SeqSplitter.Appended appendParSeq(SeqSplitter that)
        {
            return scala.collection.parallel.SeqSplitter.class.appendParSeq(this, that);
        }

        public scala.collection.parallel.SeqSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return scala.collection.parallel.SeqSplitter.class.zipParSeq(this, that);
        }

        public scala.collection.parallel.SeqSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return scala.collection.parallel.SeqSplitter.class.zipAllParSeq(this, that, thisElem, thatElem);
        }

        public SeqSplitter reverse()
        {
            return scala.collection.parallel.SeqSplitter.class.reverse(this);
        }

        public scala.collection.parallel.SeqSplitter.Patched patchParSeq(int from, SeqSplitter patchElems, int replaced)
        {
            return scala.collection.parallel.SeqSplitter.class.patchParSeq(this, from, patchElems, replaced);
        }

        public boolean corresponds(Function2 corr, Iterator that)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.corresponds(this, corr, that);
        }

        public Combiner reverseMap2combiner(Function1 f, Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.reverseMap2combiner(this, f, cb);
        }

        public Combiner updated2combiner(int index, Object elem, Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.updated2combiner(this, index, elem, cb);
        }

        public Signalling signalDelegate()
        {
            return signalDelegate;
        }

        public void signalDelegate_$eq(Signalling x$1)
        {
            signalDelegate = x$1;
        }

        public boolean shouldSplitFurther(ParIterable coll, int parallelismLevel)
        {
            return scala.collection.parallel.IterableSplitter.class.shouldSplitFurther(this, coll, parallelismLevel);
        }

        public String buildString(Function1 closure)
        {
            return scala.collection.parallel.IterableSplitter.class.buildString(this, closure);
        }

        public String debugInformation()
        {
            return scala.collection.parallel.IterableSplitter.class.debugInformation(this);
        }

        public scala.collection.parallel.IterableSplitter.Taken newSliceInternal(scala.collection.parallel.IterableSplitter.Taken it, int from1)
        {
            return scala.collection.parallel.IterableSplitter.class.newSliceInternal(this, it, from1);
        }

        public scala.collection.parallel.IterableSplitter.Appended appendParIterable(IterableSplitter that)
        {
            return scala.collection.parallel.IterableSplitter.class.appendParIterable(this, that);
        }

        public boolean isAborted()
        {
            return scala.collection.generic.DelegatedSignalling.class.isAborted(this);
        }

        public void abort()
        {
            scala.collection.generic.DelegatedSignalling.class.abort(this);
        }

        public int indexFlag()
        {
            return scala.collection.generic.DelegatedSignalling.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.DelegatedSignalling.class.setIndexFlagIfLesser(this, f);
        }

        public int tag()
        {
            return scala.collection.generic.DelegatedSignalling.class.tag(this);
        }

        public Object reduce(Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduce(this, op);
        }

        public Object min(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.max(this, ord);
        }

        public Object reduceLeft(int howmany, Function2 op)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.reduceLeft(this, howmany, op);
        }

        public Combiner slice2combiner(int from, int until, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.slice2combiner(this, from, until, cb);
        }

        public Tuple2 splitAt2combiners(int at, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.splitAt2combiners(this, at, before, after);
        }

        public Tuple2 takeWhile2combiner(Function1 p, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.takeWhile2combiner(this, p, cb);
        }

        public Tuple2 span2combiners(Function1 p, Combiner before, Combiner after)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.span2combiners(this, p, before, after);
        }

        public Combiner scanToCombiner(Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, startValue, op, cb);
        }

        public Combiner scanToCombiner(int howmany, Object startValue, Function2 op, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.scanToCombiner(this, howmany, startValue, op, cb);
        }

        public Combiner zip2combiner(RemainsIterator otherpit, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zip2combiner(this, otherpit, cb);
        }

        public Combiner zipAll2combiner(RemainsIterator that, Object thiselem, Object thatelem, Combiner cb)
        {
            return scala.collection.parallel.AugmentedIterableIterator.class.zipAll2combiner(this, that, thiselem, thatelem, cb);
        }

        public boolean isRemainingCheap()
        {
            return scala.collection.parallel.RemainsIterator.class.isRemainingCheap(this);
        }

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

        public boolean contains(Object elem)
        {
            return scala.collection.Iterator.class.contains(this, elem);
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

        public Option reduceOption(Function2 op)
        {
            return scala.collection.TraversableOnce.class.reduceOption(this, op);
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

        public scala.collection.immutable.Map toMap(scala.Predef..less.colon.less ev)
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

        public Combiner scala$collection$parallel$mutable$ParArray$ParArrayIterator$$super$reverse2combiner(Combiner cb)
        {
            return scala.collection.parallel.AugmentedSeqIterator.class.reverse2combiner(this, cb);
        }

        public int i()
        {
            return i;
        }

        public void i_$eq(int x$1)
        {
            i = x$1;
        }

        public int until()
        {
            return until;
        }

        public Object[] arr()
        {
            return arr;
        }

        public boolean hasNext()
        {
            return i() < until();
        }

        public Object next()
        {
            Object elem = arr()[i()];
            i_$eq(i() + 1);
            return elem;
        }

        public int remaining()
        {
            return until() - i();
        }

        public ParArrayIterator dup()
        {
            return scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer(). new ParArrayIterator(i(), until(), arr());
        }

        public Seq psplit(Seq sizesIncomplete)
        {
            IntRef traversed = new IntRef(i());
            int total = BoxesRunTime.unboxToInt(sizesIncomplete.reduceLeft(new Serializable()         public class anonfun._cls1 extends scala.runtime.AbstractFunction2.mcIII.sp
            implements Serializable
        {

            public final int apply(int x$1, int x$2)
            {
                return x$1 + x$2;
            }

            public int apply$mcIII$sp(int x$1, int x$2)
            {
                return x$1 + x$2;
            }

            public final volatile Object apply(Object v1, Object v2)
            {
                return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), BoxesRunTime.unboxToInt(v2)));
            }

            public static final long serialVersionUID = 0L;

        }
));
            int left = remaining();
            Seq sizes = total < left ? (Seq)sizesIncomplete.$colon$plus(BoxesRunTime.boxToInteger(left - total), Seq$.MODULE$.canBuildFrom()) : sizesIncomplete;
            return (Seq)sizes.map(new Serializable(this, traversed)         public class anonfun.psplit._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final ParArrayIterator apply(int sz)
            {
                if(traversed$1.elem >= $outer.until()) goto _L2; else goto _L1
_L1:
                int start;
                int end;
                start = traversed$1.elem;
                int i = traversed$1.elem + sz;
                Predef$ predef$ = Predef$.MODULE$;
                end = RichInt$.MODULE$.min$extension(i, $outer.until());
                traversed$1.elem = end;
                $outer.outer(). new ParArrayIterator(start, end, $outer.arr());
                  goto _L3
_L2:
                $outer.outer(). new ParArrayIterator(traversed$1.elem, traversed$1.elem, $outer.arr());
_L3:
                return;
            }

            public final volatile Object apply(Object v1)
            {
                return apply(BoxesRunTime.unboxToInt(v1));
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;
            private final IntRef traversed$1;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        this.traversed$1 = traversed$1;
                        super();
                        return;
                    }
                }
        }
, Seq$.MODULE$.canBuildFrom());
        }

        public Seq split()
        {
            int left = remaining();
            if(left < 2) goto _L2; else goto _L1
_L1:
            Seq sq;
            int splitpoint = left / 2;
            sq = (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ParArrayIterator[] {
                scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer(). new ParArrayIterator(i(), i() + splitpoint, arr()), scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer(). new ParArrayIterator(i() + splitpoint, until(), arr())
            })));
            i_$eq(until());
            sq;
              goto _L3
_L2:
            (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ParArrayIterator[] {
                this
            })));
_L3:
            return;
        }

        public String toString()
        {
            return (new StringBuilder()).append("ParArrayIterator(").append(BoxesRunTime.boxToInteger(i())).append(", ").append(BoxesRunTime.boxToInteger(until())).append(")").toString();
        }

        public void foreach(Function1 f)
        {
            foreach_quick(f, arr(), until(), i());
            i_$eq(until());
        }

        private void foreach_quick(Function1 f, Object a[], int ntil, int from)
        {
            for(int j = from; j < ntil; j++)
                f.apply(a[j]);

        }

        public int count(Function1 p)
        {
            int c = count_quick(p, arr(), until(), i());
            i_$eq(until());
            return c;
        }

        private int count_quick(Function1 p, Object a[], int ntil, int from)
        {
            int cnt = 0;
            for(int j = from; j < ntil; j++)
                if(BoxesRunTime.unboxToBoolean(p.apply(a[j])))
                    cnt++;

            return cnt;
        }

        public Object foldLeft(Object z, Function2 op)
        {
            Object r = foldLeft_quick(arr(), until(), op, z);
            i_$eq(until());
            return r;
        }

        private Object foldLeft_quick(Object a[], int ntil, Function2 op, Object z)
        {
            int j = i();
            Object sum = z;
            for(; j < ntil; j++)
                sum = op.apply(sum, a[j]);

            return sum;
        }

        public Object fold(Object z, Function2 op)
        {
            return foldLeft(z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return foldLeft(z, seqop);
        }

        public Object sum(Numeric num)
        {
            Object s = sum_quick(num, arr(), until(), i(), num.zero());
            i_$eq(until());
            return s;
        }

        private Object sum_quick(Numeric num, Object a[], int ntil, int from, Object zero)
        {
            int j = from;
            Object sum = zero;
            for(; j < ntil; j++)
                sum = num.plus(sum, a[j]);

            return sum;
        }

        public Object product(Numeric num)
        {
            Object p = product_quick(num, arr(), until(), i(), num.one());
            i_$eq(until());
            return p;
        }

        private Object product_quick(Numeric num, Object a[], int ntil, int from, Object one)
        {
            int j = from;
            Object prod = one;
            for(; j < ntil; j++)
                prod = num.times(prod, a[j]);

            return prod;
        }

        public boolean forall(Function1 p)
        {
            if(isAborted())
                return false;
            boolean all = true;
            while(i() < until()) 
            {
                int nextuntil = i() + package$.MODULE$.CHECK_RATE() <= until() ? i() + package$.MODULE$.CHECK_RATE() : until();
                if(all = forall_quick(p, scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().scala$collection$parallel$mutable$ParArray$$array(), nextuntil, i()))
                {
                    i_$eq(nextuntil);
                } else
                {
                    i_$eq(until());
                    abort();
                }
                if(isAborted())
                    return false;
            }
            return all;
        }

        private boolean forall_quick(Function1 p, Object a[], int nextuntil, int start)
        {
            for(int j = start; j < nextuntil;)
                if(BoxesRunTime.unboxToBoolean(p.apply(a[j])))
                    j++;
                else
                    return false;

            return true;
        }

        public boolean exists(Function1 p)
        {
            if(isAborted())
                return true;
            boolean some = false;
            while(i() < until()) 
            {
                int nextuntil = i() + package$.MODULE$.CHECK_RATE() <= until() ? i() + package$.MODULE$.CHECK_RATE() : until();
                if(some = exists_quick(p, scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().scala$collection$parallel$mutable$ParArray$$array(), nextuntil, i()))
                {
                    i_$eq(until());
                    abort();
                } else
                {
                    i_$eq(nextuntil);
                }
                if(isAborted())
                    return true;
            }
            return some;
        }

        private boolean exists_quick(Function1 p, Object a[], int nextuntil, int start)
        {
            for(int j = start; j < nextuntil; j++)
                if(BoxesRunTime.unboxToBoolean(p.apply(a[j])))
                    return true;

            return false;
        }

        public Option find(Function1 p)
        {
            Option r;
            if(isAborted())
                return None$.MODULE$;
            r = None$.MODULE$;
_L6:
            int nextuntil;
            None$ none$;
            Option option;
            if(i() >= until())
                break MISSING_BLOCK_LABEL_143;
            nextuntil = i() + package$.MODULE$.CHECK_RATE() >= until() ? until() : i() + package$.MODULE$.CHECK_RATE();
            option = r = find_quick(p, scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().scala$collection$parallel$mutable$ParArray$$array(), nextuntil, i());
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 102;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_93;
_L2:
            break MISSING_BLOCK_LABEL_102;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_118;
            break MISSING_BLOCK_LABEL_110;
            none$;
            equals();
            JVM INSTR ifeq 118;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_110;
_L4:
            break MISSING_BLOCK_LABEL_118;
            i_$eq(nextuntil);
            continue; /* Loop/switch isn't completed */
            i_$eq(until());
            abort();
            if(!isAborted()) goto _L6; else goto _L5
_L5:
            return r;
            return r;
        }

        private Option find_quick(Function1 p, Object a[], int nextuntil, int start)
        {
            for(int j = start; j < nextuntil; j++)
            {
                Object elem = a[j];
                if(BoxesRunTime.unboxToBoolean(p.apply(elem)))
                    return new Some(elem);
            }

            return None$.MODULE$;
        }

        public ParArrayIterator drop(int n)
        {
            i_$eq(i() + n);
            return this;
        }

        public void copyToArray(Object array, int from, int len)
        {
            int j = scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().length() - i();
            Predef$ predef$ = Predef$.MODULE$;
            int k = RichInt$.MODULE$.min$extension(j, len);
            Predef$ predef$1 = Predef$.MODULE$;
            int totallen = RichInt$.MODULE$.min$extension(k, ScalaRunTime$.MODULE$.array_length(array) - from);
            Array$.MODULE$.copy(((Object) (arr())), i(), array, from, totallen);
            i_$eq(i() + totallen);
        }

        public int prefixLength(Function1 pred)
        {
            int r = prefixLength_quick(pred, arr(), until(), i());
            i_$eq(i() + (r + 1));
            return r;
        }

        private int prefixLength_quick(Function1 pred, Object a[], int ntil, int startpos)
        {
            int j = startpos;
            int endpos;
            for(endpos = ntil; j < endpos;)
                if(BoxesRunTime.unboxToBoolean(pred.apply(a[j])))
                    j++;
                else
                    endpos = j;

            return endpos - startpos;
        }

        public int indexWhere(Function1 pred)
        {
            int r = indexWhere_quick(pred, arr(), until(), i());
            int ret = r == -1 ? r : r - i();
            i_$eq(until());
            return ret;
        }

        private int indexWhere_quick(Function1 pred, Object a[], int ntil, int from)
        {
            int j = from;
            int pos = -1;
            while(j < ntil) 
                if(BoxesRunTime.unboxToBoolean(pred.apply(a[j])))
                {
                    pos = j;
                    j = ntil;
                } else
                {
                    j++;
                }
            return pos;
        }

        public int lastIndexWhere(Function1 pred)
        {
            int r = lastIndexWhere_quick(pred, arr(), i(), until());
            int ret = r == -1 ? r : r - i();
            i_$eq(until());
            return ret;
        }

        private int lastIndexWhere_quick(Function1 pred, Object a[], int from, int ntil)
        {
            int pos = -1;
            for(int j = ntil - 1; j >= from;)
                if(BoxesRunTime.unboxToBoolean(pred.apply(a[j])))
                {
                    pos = j;
                    j = -1;
                } else
                {
                    j--;
                }

            return pos;
        }

        public boolean sameElements(Iterator that)
        {
            boolean same = true;
            for(; i() < until() && that.hasNext(); i_$eq(i() + 1))
            {
                Object obj1 = that.next();
                Object obj = arr()[i()];
                if(arr()[i()] != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false)
                {
                    i_$eq(until());
                    same = false;
                }
            }

            return same;
        }

        public Combiner map2combiner(Function1 f, Combiner cb)
        {
            cb.sizeHint(remaining());
            map2combiner_quick(f, arr(), cb, until(), i());
            i_$eq(until());
            return cb;
        }

        private void map2combiner_quick(Function1 f, Object a[], Builder cb, int ntil, int from)
        {
            for(int j = from; j < ntil; j++)
                cb.$plus$eq(f.apply(a[j]));

        }

        public Combiner collect2combiner(PartialFunction pf, Combiner cb)
        {
            collect2combiner_quick(pf, arr(), cb, until(), i());
            i_$eq(until());
            return cb;
        }

        private void collect2combiner_quick(PartialFunction pf, Object a[], Builder cb, int ntil, int from)
        {
            for(int j = from; j < ntil; j++)
            {
                Object curr = a[j];
                Object _tmp = pf.isDefinedAt(curr) ? cb.$plus$eq(pf.apply(curr)) : BoxedUnit.UNIT;
            }

        }

        public Combiner flatmap2combiner(Function1 f, Combiner cb)
        {
            for(; i() < until(); i_$eq(i() + 1))
            {
                GenTraversableOnce traversable = (GenTraversableOnce)f.apply(arr()[i()]);
                Growable _tmp = (traversable instanceof Iterable) ? cb.$plus$plus$eq(((Iterable)traversable).iterator()) : cb.$plus$plus$eq(traversable.seq());
            }

            return cb;
        }

        public Combiner filter2combiner(Function1 pred, Combiner cb)
        {
            filter2combiner_quick(pred, cb, arr(), until(), i());
            i_$eq(until());
            return cb;
        }

        private void filter2combiner_quick(Function1 pred, Builder cb, Object a[], int ntil, int from)
        {
            for(int j = i(); j < ntil; j++)
            {
                Object curr = a[j];
                Object _tmp = BoxesRunTime.unboxToBoolean(pred.apply(curr)) ? cb.$plus$eq(curr) : BoxedUnit.UNIT;
            }

        }

        public Combiner filterNot2combiner(Function1 pred, Combiner cb)
        {
            filterNot2combiner_quick(pred, cb, arr(), until(), i());
            i_$eq(until());
            return cb;
        }

        private void filterNot2combiner_quick(Function1 pred, Builder cb, Object a[], int ntil, int from)
        {
            for(int j = i(); j < ntil; j++)
            {
                Object curr = a[j];
                Object _tmp = BoxesRunTime.unboxToBoolean(pred.apply(curr)) ? BoxedUnit.UNIT : cb.$plus$eq(curr);
            }

        }

        public Builder copy2builder(Builder cb)
        {
            cb.sizeHint(remaining());
            scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().builder2ops(cb).ifIs(new Serializable(this)         public class anonfun.copy2builder._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(ResizableParArrayCombiner pac)
            {
                Object targetarr[] = ((ExposedArrayBuffer)pac.lastbuff()).internalArray();
                Array$.MODULE$.copy(((Object) ($outer.arr())), $outer.i(), ((Object) (targetarr)), ((SeqLike)pac.lastbuff()).size(), $outer.until() - $outer.i());
                ((ExposedArrayBuffer)pac.lastbuff()).setInternalSize($outer.remaining());
            }

            public final volatile Object apply(Object v1)
            {
                apply((ResizableParArrayCombiner)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        return;
                    }
                }
        }
).otherwise(new .anonfun.copy2builder._cls1(this, cb), ClassTag$.MODULE$.apply(scala/collection/parallel/mutable/ResizableParArrayCombiner));
            return cb;
        }

        public void scala$collection$parallel$mutable$ParArray$ParArrayIterator$$copy2builder_quick(Builder b, Object a[], int ntil, int from)
        {
            for(int j = from; j < ntil; j++)
                b.$plus$eq(a[j]);

        }

        public Tuple2 partition2combiners(Function1 pred, Combiner btrue, Combiner bfalse)
        {
            partition2combiners_quick(pred, btrue, bfalse, arr(), until(), i());
            i_$eq(until());
            return new Tuple2(btrue, bfalse);
        }

        private void partition2combiners_quick(Function1 p, Builder btrue, Builder bfalse, Object a[], int ntil, int from)
        {
            for(int j = from; j < ntil; j++)
            {
                Object curr = a[j];
                Builder _tmp = BoxesRunTime.unboxToBoolean(p.apply(curr)) ? btrue.$plus$eq(curr) : bfalse.$plus$eq(curr);
            }

        }

        public Combiner take2combiner(int n, Combiner cb)
        {
            cb.sizeHint(n);
            int ntil = i() + n;
            Object a[] = arr();
            for(; i() < ntil; i_$eq(i() + 1))
                cb.$plus$eq(a[i()]);

            return cb;
        }

        public Combiner drop2combiner(int n, Combiner cb)
        {
            drop(n);
            cb.sizeHint(remaining());
            for(; i() < until(); i_$eq(i() + 1))
                cb.$plus$eq(arr()[i()]);

            return cb;
        }

        public Combiner reverse2combiner(Combiner cb)
        {
            scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().builder2ops(cb).ifIs(new Serializable(this)         public class anonfun.reverse2combiner._cls2 extends AbstractFunction1
            implements Serializable
        {

            public final void apply(ResizableParArrayCombiner pac)
            {
                int sz = $outer.remaining();
                pac.sizeHint(sz);
                Object targetarr[] = ((ExposedArrayBuffer)pac.lastbuff()).internalArray();
                $outer.reverse2combiner_quick(targetarr, $outer.arr(), 0, $outer.i(), $outer.until());
                ((ExposedArrayBuffer)pac.lastbuff()).setInternalSize(sz);
            }

            public final volatile Object apply(Object v1)
            {
                apply((ResizableParArrayCombiner)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParArrayIterator $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        return;
                    }
                }
        }
).otherwise(new .anonfun.reverse2combiner._cls1(this, cb), ClassTag$.MODULE$.apply(scala/collection/parallel/mutable/ResizableParArrayCombiner));
            return cb;
        }

        public void scala$collection$parallel$mutable$ParArray$ParArrayIterator$$reverse2combiner_quick(Object targ[], Object a[], int targfrom, int srcfrom, int srcuntil)
        {
            int j = srcfrom;
            for(int k = (targfrom + srcuntil) - srcfrom - 1; j < srcuntil; k--)
            {
                targ[k] = a[j];
                j++;
            }

        }

        public void scanToArray(Object z, Function2 op, Object destarr, int from)
        {
            scanToArray_quick(scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer().scala$collection$parallel$mutable$ParArray$$array(), (Object[])destarr, op, z, i(), until(), from);
            i_$eq(until());
        }

        public void scanToArray_quick(Object srcarr[], Object destarr[], Function2 op, Object z, int srcfrom, int srcntil, int destfrom)
        {
            Object last = z;
            int j = srcfrom;
            for(int k = destfrom; j < srcntil; k++)
            {
                last = op.apply(last, srcarr[j]);
                destarr[k] = last;
                j++;
            }

        }

        public ParArray scala$collection$parallel$mutable$ParArray$ParArrayIterator$$$outer()
        {
            return $outer;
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

        public volatile scala.collection.parallel.IterableSplitter.ZippedAll zipAllParSeq(SeqSplitter that, Object thisElem, Object thatElem)
        {
            return zipAllParSeq(that, thisElem, thatElem);
        }

        public volatile scala.collection.parallel.IterableSplitter.Zipped zipParSeq(SeqSplitter that)
        {
            return zipParSeq(that);
        }

        public volatile Iterator map(Function1 f)
        {
            return map(f);
        }

        public volatile scala.collection.parallel.IterableSplitter.Mapped map(Function1 f)
        {
            return map(f);
        }

        public volatile Iterator slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile IterableSplitter slice(int from1, int until1)
        {
            return slice(from1, until1);
        }

        public volatile Iterator take(int n)
        {
            return take(n);
        }

        public volatile IterableSplitter take(int n)
        {
            return take(n);
        }

        public volatile scala.collection.parallel.IterableSplitter.Taken newTaken(int until)
        {
            return newTaken(until);
        }

        public volatile Iterator drop(int n)
        {
            return drop(n);
        }

        public volatile IterableSplitter dup()
        {
            return dup();
        }

        public volatile SeqSplitter dup()
        {
            return dup();
        }

        private int i;
        private final int until;
        private final Object arr[];
        public final ParArray $outer;
        private Signalling signalDelegate;

        public ParArrayIterator(int i, int until, Object arr[])
        {
            this.i = i;
            this.until = until;
            this.arr = arr;
            if(ParArray.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParArray.this;
                super();
                scala.collection.GenTraversableOnce.class.$init$(this);
                scala.collection.TraversableOnce.class.$init$(this);
                scala.collection.Iterator.class.$init$(this);
                scala.collection.parallel.RemainsIterator.class.$init$(this);
                scala.collection.parallel.AugmentedIterableIterator.class.$init$(this);
                scala.collection.generic.DelegatedSignalling.class.$init$(this);
                scala.collection.parallel.IterableSplitter.class.$init$(this);
                scala.collection.parallel.AugmentedSeqIterator.class.$init$(this);
                scala.collection.parallel.SeqSplitter.class.$init$(this);
                return;
            }
        }
    }


    public static ParArray fromTraversables(Seq seq1)
    {
        return ParArray$.MODULE$.fromTraversables(seq1);
    }

    public static ParArray createFromCopy(Object aobj[], ClassTag classtag)
    {
        return ParArray$.MODULE$.createFromCopy(aobj, classtag);
    }

    public static ParArray handoff(Object obj, int i)
    {
        return ParArray$.MODULE$.handoff(obj, i);
    }

    public static ParArray handoff(Object obj)
    {
        return ParArray$.MODULE$.handoff(obj);
    }

    public static CanCombineFrom canBuildFrom()
    {
        return ParArray$.MODULE$.canBuildFrom();
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return ParArray$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return ParArray$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return ParArray$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return ParArray$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return ParArray$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return ParArray$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return ParArray$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return ParArray$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return ParArray$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return ParArray$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return ParArray$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return ParArray$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return ParArray$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return ParArray$.MODULE$.concat(seq1);
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return ParArray$.MODULE$.ReusableCBF();
    }

    public static GenTraversable empty()
    {
        return ParArray$.MODULE$.empty();
    }

    private ParArrayIterator. ParArrayIterator$lzycompute()
    {
        ParArray pararray = this;
        JVM INSTR monitorenter ;
        if(ParArrayIterator$module == null)
            ParArrayIterator$module = new ParArrayIterator.();
        this;
        JVM INSTR monitorexit ;
        return ParArrayIterator$module;
        pararray;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.mutable.ParSeq toSeq()
    {
        return ParSeq.class.toSeq(this);
    }

    public String toString()
    {
        return scala.collection.parallel.ParSeq.class.toString(this);
    }

    public String stringPrefix()
    {
        return scala.collection.parallel.ParSeq.class.stringPrefix(this);
    }

    public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zip(this, that, bf);
    }

    public PreciseSplitter iterator()
    {
        return scala.collection.parallel.ParSeqLike.class.iterator(this);
    }

    public int size()
    {
        return scala.collection.parallel.ParSeqLike.class.size(this);
    }

    public int segmentLength(Function1 p, int from)
    {
        return scala.collection.parallel.ParSeqLike.class.segmentLength(this, p, from);
    }

    public int indexWhere(Function1 p, int from)
    {
        return scala.collection.parallel.ParSeqLike.class.indexWhere(this, p, from);
    }

    public int lastIndexWhere(Function1 p, int end)
    {
        return scala.collection.parallel.ParSeqLike.class.lastIndexWhere(this, p, end);
    }

    public ParSeq reverse()
    {
        return scala.collection.parallel.ParSeqLike.class.reverse(this);
    }

    public Object reverseMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.reverseMap(this, f, bf);
    }

    public boolean startsWith(GenSeq that, int offset)
    {
        return scala.collection.parallel.ParSeqLike.class.startsWith(this, that, offset);
    }

    public boolean sameElements(GenIterable that)
    {
        return scala.collection.parallel.ParSeqLike.class.sameElements(this, that);
    }

    public boolean endsWith(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.endsWith(this, that);
    }

    public Object patch(int from, GenSeq patch, int replaced, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.patch(this, from, patch, replaced, bf);
    }

    public Object updated(int index, Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.updated(this, index, elem, bf);
    }

    public Object $plus$colon(Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.$plus$colon(this, elem, bf);
    }

    public Object $colon$plus(Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.$colon$plus(this, elem, bf);
    }

    public Object padTo(int len, Object elem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.padTo(this, len, elem, bf);
    }

    public Object zip(GenIterable that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParSeqLike.class.zip(this, that, bf);
    }

    public boolean corresponds(GenSeq that, Function2 p)
    {
        return scala.collection.parallel.ParSeqLike.class.corresponds(this, that, p);
    }

    public ParSeq diff(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.diff(this, that);
    }

    public ParSeq intersect(GenSeq that)
    {
        return scala.collection.parallel.ParSeqLike.class.intersect(this, that);
    }

    public ParSeq distinct()
    {
        return scala.collection.parallel.ParSeqLike.class.distinct(this);
    }

    public ParSeqView view()
    {
        return scala.collection.parallel.ParSeqLike.class.view(this);
    }

    public SeqSplitter down(IterableSplitter p)
    {
        return scala.collection.parallel.ParSeqLike.class.down(this, p);
    }

    public scala.collection.parallel.mutable.ParIterable toIterable()
    {
        return ParIterable.class.toIterable(this);
    }

    public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
    {
        return scala$collection$parallel$ParIterableLike$$_tasksupport;
    }

    public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
    {
        scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
    }

    private scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$lzycompute()
    {
        ParArray pararray = this;
        JVM INSTR monitorenter ;
        if(ScanNode$module == null)
            ScanNode$module = new scala.collection.parallel.ParIterableLike.ScanNode.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanNode$module;
        pararray;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanNode. ScanNode()
    {
        return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
    }

    private scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
    {
        ParArray pararray = this;
        JVM INSTR monitorenter ;
        if(ScanLeaf$module == null)
            ScanLeaf$module = new scala.collection.parallel.ParIterableLike.ScanLeaf.(this);
        this;
        JVM INSTR monitorexit ;
        return ScanLeaf$module;
        pararray;
        JVM INSTR monitorexit ;
        throw ;
    }

    public scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf()
    {
        return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
    }

    public void initTaskSupport()
    {
        scala.collection.parallel.ParIterableLike.class.initTaskSupport(this);
    }

    public TaskSupport tasksupport()
    {
        return scala.collection.parallel.ParIterableLike.class.tasksupport(this);
    }

    public void tasksupport_$eq(TaskSupport ts)
    {
        scala.collection.parallel.ParIterableLike.class.tasksupport_$eq(this, ts);
    }

    public ParIterable repr()
    {
        return scala.collection.parallel.ParIterableLike.class.repr(this);
    }

    public final boolean isTraversableAgain()
    {
        return scala.collection.parallel.ParIterableLike.class.isTraversableAgain(this);
    }

    public boolean hasDefiniteSize()
    {
        return scala.collection.parallel.ParIterableLike.class.hasDefiniteSize(this);
    }

    public boolean isEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.isEmpty(this);
    }

    public boolean nonEmpty()
    {
        return scala.collection.parallel.ParIterableLike.class.nonEmpty(this);
    }

    public Object head()
    {
        return scala.collection.parallel.ParIterableLike.class.head(this);
    }

    public Option headOption()
    {
        return scala.collection.parallel.ParIterableLike.class.headOption(this);
    }

    public ParIterable tail()
    {
        return scala.collection.parallel.ParIterableLike.class.tail(this);
    }

    public Object last()
    {
        return scala.collection.parallel.ParIterableLike.class.last(this);
    }

    public Option lastOption()
    {
        return scala.collection.parallel.ParIterableLike.class.lastOption(this);
    }

    public ParIterable init()
    {
        return scala.collection.parallel.ParIterableLike.class.init(this);
    }

    public ParIterable par()
    {
        return scala.collection.parallel.ParIterableLike.class.par(this);
    }

    public boolean isStrictSplitterCollection()
    {
        return scala.collection.parallel.ParIterableLike.class.isStrictSplitterCollection(this);
    }

    public Combiner reuse(Option oldc, Combiner newc)
    {
        return scala.collection.parallel.ParIterableLike.class.reuse(this, oldc, newc);
    }

    public scala.collection.parallel.ParIterableLike.TaskOps task2ops(scala.collection.parallel.ParIterableLike.StrictSplitterCheckTask tsk)
    {
        return scala.collection.parallel.ParIterableLike.class.task2ops(this, tsk);
    }

    public scala.collection.parallel.ParIterableLike.NonDivisible wrap(Function0 body)
    {
        return scala.collection.parallel.ParIterableLike.class.wrap(this, body);
    }

    public scala.collection.parallel.ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
    {
        return scala.collection.parallel.ParIterableLike.class.delegatedSignalling2ops(this, it);
    }

    public scala.collection.parallel.ParIterableLike.BuilderOps builder2ops(Builder cb)
    {
        return scala.collection.parallel.ParIterableLike.class.builder2ops(this, cb);
    }

    public CanBuildFrom bf2seq(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.bf2seq(this, bf);
    }

    public ParIterable sequentially(Function1 b)
    {
        return scala.collection.parallel.ParIterableLike.class.sequentially(this, b);
    }

    public String mkString(String start, String sep, String end)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, start, sep, end);
    }

    public String mkString(String sep)
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this, sep);
    }

    public String mkString()
    {
        return scala.collection.parallel.ParIterableLike.class.mkString(this);
    }

    public boolean canEqual(Object other)
    {
        return scala.collection.parallel.ParIterableLike.class.canEqual(this, other);
    }

    public Object reduce(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduce(this, op);
    }

    public Option reduceOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceOption(this, op);
    }

    public Object fold(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.fold(this, z, op);
    }

    public Object aggregate(Object z, Function2 seqop, Function2 combop)
    {
        return scala.collection.parallel.ParIterableLike.class.aggregate(this, z, seqop, combop);
    }

    public Object foldLeft(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldLeft(this, z, op);
    }

    public Object foldRight(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.foldRight(this, z, op);
    }

    public Object reduceLeft(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeft(this, op);
    }

    public Object reduceRight(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRight(this, op);
    }

    public Option reduceLeftOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceLeftOption(this, op);
    }

    public Option reduceRightOption(Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.reduceRightOption(this, op);
    }

    public void foreach(Function1 f)
    {
        scala.collection.parallel.ParIterableLike.class.foreach(this, f);
    }

    public int count(Function1 p)
    {
        return scala.collection.parallel.ParIterableLike.class.count(this, p);
    }

    public Object sum(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.sum(this, num);
    }

    public Object product(Numeric num)
    {
        return scala.collection.parallel.ParIterableLike.class.product(this, num);
    }

    public Object min(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.min(this, ord);
    }

    public Object max(Ordering ord)
    {
        return scala.collection.parallel.ParIterableLike.class.max(this, ord);
    }

    public Object maxBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.maxBy(this, f, cmp);
    }

    public Object minBy(Function1 f, Ordering cmp)
    {
        return scala.collection.parallel.ParIterableLike.class.minBy(this, f, cmp);
    }

    public Object collect(PartialFunction pf, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.collect(this, pf, bf);
    }

    public Object flatMap(Function1 f, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.flatMap(this, f, bf);
    }

    public boolean forall(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.forall(this, pred);
    }

    public boolean exists(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.exists(this, pred);
    }

    public Option find(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.find(this, pred);
    }

    public CombinerFactory combinerFactory()
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this);
    }

    public CombinerFactory combinerFactory(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.combinerFactory(this, cbf);
    }

    public ParIterable filter(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filter(this, pred);
    }

    public ParIterable filterNot(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.filterNot(this, pred);
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.$plus$plus(this, that, bf);
    }

    public Tuple2 partition(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.partition(this, pred);
    }

    public ParMap groupBy(Function1 f)
    {
        return scala.collection.parallel.ParIterableLike.class.groupBy(this, f);
    }

    public ParIterable take(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.take(this, n);
    }

    public ParIterable drop(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.drop(this, n);
    }

    public ParIterable slice(int unc_from, int unc_until)
    {
        return scala.collection.parallel.ParIterableLike.class.slice(this, unc_from, unc_until);
    }

    public Tuple2 splitAt(int n)
    {
        return scala.collection.parallel.ParIterableLike.class.splitAt(this, n);
    }

    public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanLeft(this, z, op, bf);
    }

    public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.scanRight(this, z, op, bf);
    }

    public ParIterable takeWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.takeWhile(this, pred);
    }

    public Tuple2 span(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.span(this, pred);
    }

    public ParIterable dropWhile(Function1 pred)
    {
        return scala.collection.parallel.ParIterableLike.class.dropWhile(this, pred);
    }

    public void copyToArray(Object xs)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs);
    }

    public void copyToArray(Object xs, int start)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start);
    }

    public void copyToArray(Object xs, int start, int len)
    {
        scala.collection.parallel.ParIterableLike.class.copyToArray(this, xs, start, len);
    }

    public Object zipWithIndex(CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipWithIndex(this, bf);
    }

    public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
    {
        return scala.collection.parallel.ParIterableLike.class.zipAll(this, that, thisElem, thatElem, bf);
    }

    public Object toParCollection(Function0 cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.toParCollection(this, cbf);
    }

    public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toParMap(this, cbf, ev);
    }

    public Object toArray(ClassTag evidence$1)
    {
        return scala.collection.parallel.ParIterableLike.class.toArray(this, evidence$1);
    }

    public List toList()
    {
        return scala.collection.parallel.ParIterableLike.class.toList(this);
    }

    public IndexedSeq toIndexedSeq()
    {
        return scala.collection.parallel.ParIterableLike.class.toIndexedSeq(this);
    }

    public Stream toStream()
    {
        return scala.collection.parallel.ParIterableLike.class.toStream(this);
    }

    public Iterator toIterator()
    {
        return scala.collection.parallel.ParIterableLike.class.toIterator(this);
    }

    public Buffer toBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.toBuffer(this);
    }

    public GenTraversable toTraversable()
    {
        return scala.collection.parallel.ParIterableLike.class.toTraversable(this);
    }

    public ParSet toSet()
    {
        return scala.collection.parallel.ParIterableLike.class.toSet(this);
    }

    public ParMap toMap(scala.Predef..less.colon.less ev)
    {
        return scala.collection.parallel.ParIterableLike.class.toMap(this, ev);
    }

    public Vector toVector()
    {
        return scala.collection.parallel.ParIterableLike.class.toVector(this);
    }

    public Object to(CanBuildFrom cbf)
    {
        return scala.collection.parallel.ParIterableLike.class.to(this, cbf);
    }

    public int scanBlockSize()
    {
        return scala.collection.parallel.ParIterableLike.class.scanBlockSize(this);
    }

    public Object $div$colon(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$div$colon(this, z, op);
    }

    public Object $colon$bslash(Object z, Function2 op)
    {
        return scala.collection.parallel.ParIterableLike.class.$colon$bslash(this, z, op);
    }

    public String debugInformation()
    {
        return scala.collection.parallel.ParIterableLike.class.debugInformation(this);
    }

    public Seq brokenInvariants()
    {
        return scala.collection.parallel.ParIterableLike.class.brokenInvariants(this);
    }

    public ArrayBuffer debugBuffer()
    {
        return scala.collection.parallel.ParIterableLike.class.debugBuffer(this);
    }

    public void debugclear()
    {
        scala.collection.parallel.ParIterableLike.class.debugclear(this);
    }

    public ArrayBuffer debuglog(String s)
    {
        return scala.collection.parallel.ParIterableLike.class.debuglog(this, s);
    }

    public void printDebugBuffer()
    {
        scala.collection.parallel.ParIterableLike.class.printDebugBuffer(this);
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

    public Builder newBuilder()
    {
        return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
    }

    public Combiner newCombiner()
    {
        return scala.collection.generic.GenericParTemplate.class.newCombiner(this);
    }

    public Combiner genericBuilder()
    {
        return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
    }

    public Combiner genericCombiner()
    {
        return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
    }

    public Tuple2 unzip(Function1 asPair)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip(this, asPair);
    }

    public Tuple3 unzip3(Function1 asTriple)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.unzip3(this, asTriple);
    }

    public GenTraversable flatten(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.flatten(this, asTraversable);
    }

    public GenTraversable transpose(Function1 asTraversable)
    {
        return scala.collection.generic.GenericTraversableTemplate.class.transpose(this, asTraversable);
    }

    public boolean isDefinedAt(int idx)
    {
        return scala.collection.GenSeqLike.class.isDefinedAt(this, idx);
    }

    public int prefixLength(Function1 p)
    {
        return scala.collection.GenSeqLike.class.prefixLength(this, p);
    }

    public int indexWhere(Function1 p)
    {
        return scala.collection.GenSeqLike.class.indexWhere(this, p);
    }

    public int indexOf(Object elem)
    {
        return scala.collection.GenSeqLike.class.indexOf(this, elem);
    }

    public int indexOf(Object elem, int from)
    {
        return scala.collection.GenSeqLike.class.indexOf(this, elem, from);
    }

    public int lastIndexOf(Object elem)
    {
        return scala.collection.GenSeqLike.class.lastIndexOf(this, elem);
    }

    public int lastIndexOf(Object elem, int end)
    {
        return scala.collection.GenSeqLike.class.lastIndexOf(this, elem, end);
    }

    public int lastIndexWhere(Function1 p)
    {
        return scala.collection.GenSeqLike.class.lastIndexWhere(this, p);
    }

    public boolean startsWith(GenSeq that)
    {
        return scala.collection.GenSeqLike.class.startsWith(this, that);
    }

    public Object union(GenSeq that, CanBuildFrom bf)
    {
        return scala.collection.GenSeqLike.class.union(this, that, bf);
    }

    public int hashCode()
    {
        return scala.collection.GenSeqLike.class.hashCode(this);
    }

    public boolean equals(Object that)
    {
        return scala.collection.GenSeqLike.class.equals(this, that);
    }

    /**
     * @deprecated Method $div$colon$bslash is deprecated
     */

    public Object $div$colon$bslash(Object z, Function2 op)
    {
        return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
    }

    public ArraySeq arrayseq()
    {
        return arrayseq;
    }

    public Object[] scala$collection$parallel$mutable$ParArray$$array()
    {
        return scala$collection$parallel$mutable$ParArray$$array;
    }

    private void scala$collection$parallel$mutable$ParArray$$array_$eq(Object x$1[])
    {
        scala$collection$parallel$mutable$ParArray$$array = x$1;
    }

    public GenericCompanion companion()
    {
        return ParArray$.MODULE$;
    }

    public Object apply(int i)
    {
        return scala$collection$parallel$mutable$ParArray$$array()[i];
    }

    public void update(int i, Object elem)
    {
        scala$collection$parallel$mutable$ParArray$$array()[i] = elem;
    }

    public int length()
    {
        return arrayseq().length();
    }

    public ArraySeq seq()
    {
        return arrayseq();
    }

    public ParArrayIterator splitter()
    {
        ParArrayIterator pit = new ParArrayIterator(ParArrayIterator()._mth1(), ParArrayIterator()._mth2(), ParArrayIterator()._mth3());
        return pit;
    }

    public ParArrayIterator. ParArrayIterator()
    {
        return ParArrayIterator$module != null ? ParArrayIterator$module : ParArrayIterator$lzycompute();
    }

    private Task asTask(Object t)
    {
        return (Task)t;
    }

    private boolean buildsArray(Builder c)
    {
        return c instanceof ResizableParArrayCombiner;
    }

    public Object map(Function1 f, CanBuildFrom bf)
    {
        if(!buildsArray(bf.apply(repr()))) goto _L2; else goto _L1
_L1:
        ArraySeq targarrseq;
        targarrseq = new ArraySeq(length());
        Object targetarr[] = targarrseq.array();
        tasksupport().executeAndWaitResult(new Map(f, targetarr, 0, length()));
        new ParArray(targarrseq);
          goto _L3
_L2:
        scala.collection.parallel.ParIterableLike.class.map(this, f, bf);
_L3:
        return;
    }

    public Object scan(Object z, Function2 op, CanBuildFrom cbf)
    {
        if(tasksupport().parallelismLevel() <= 1 || !buildsArray(cbf.apply(repr()))) goto _L2; else goto _L1
_L1:
        ArraySeq targarrseq;
        targarrseq = new ArraySeq(length() + 1);
        Object targetarr[] = targarrseq.array();
        targetarr[0] = z;
        length() <= 0 ? BoxedUnit.UNIT : tasksupport().executeAndWaitResult(task2ops(new scala.collection.parallel.ParIterableLike.CreateScanTree(this, 0, size(), z, op, splitter())).mapResult(new Serializable(z, op, targetarr) {

            public final void apply(scala.collection.parallel.ParIterableLike.ScanTree tree)
            {
                $outer.tasksupport().executeAndWaitResult($outer. new ScanToArray(tree, z$1, op$1, targetarr$1));
            }

            public final volatile Object apply(Object v1)
            {
                apply((scala.collection.parallel.ParIterableLike.ScanTree)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final ParArray $outer;
            private final Object z$1;
            private final Function2 op$1;
            private final Object targetarr$1[];

            public 
            {
                if(ParArray.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParArray.this;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    this.targetarr$1 = targetarr$1;
                    super();
                    return;
                }
            }
        }
));
        new ParArray(targarrseq);
          goto _L3
_L2:
        scala.collection.parallel.ParIterableLike.class.scan(this, z, op, cbf);
_L3:
        return;
    }

    private void writeObject(ObjectOutputStream out)
    {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in)
    {
        in.defaultReadObject();
        scala$collection$parallel$mutable$ParArray$$array_$eq(arrayseq().array());
    }

    public volatile Builder genericBuilder()
    {
        return genericBuilder();
    }

    public volatile GenMap toMap(scala.Predef..less.colon.less ev)
    {
        return toMap(ev);
    }

    public volatile GenSet toSet()
    {
        return toSet();
    }

    public volatile Object dropWhile(Function1 pred)
    {
        return dropWhile(pred);
    }

    public volatile Object takeWhile(Function1 pred)
    {
        return takeWhile(pred);
    }

    public volatile Object slice(int unc_from, int unc_until)
    {
        return slice(unc_from, unc_until);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile Object filterNot(Function1 pred)
    {
        return filterNot(pred);
    }

    public volatile Object filter(Function1 pred)
    {
        return filter(pred);
    }

    public volatile Parallel par()
    {
        return par();
    }

    public volatile Object init()
    {
        return init();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object repr()
    {
        return repr();
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile ParIterable toIterable()
    {
        return toIterable();
    }

    public volatile ParIterableView view()
    {
        return view();
    }

    public volatile Object distinct()
    {
        return distinct();
    }

    public volatile Object intersect(GenSeq that)
    {
        return intersect(that);
    }

    public volatile Object diff(GenSeq that)
    {
        return diff(that);
    }

    public volatile Object reverse()
    {
        return reverse();
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile Splitter iterator()
    {
        return iterator();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile ParSeq toSeq()
    {
        return toSeq();
    }

    public volatile IterableSplitter splitter()
    {
        return splitter();
    }

    public volatile SeqSplitter splitter()
    {
        return splitter();
    }

    public volatile TraversableOnce seq()
    {
        return seq();
    }

    public volatile Traversable seq()
    {
        return seq();
    }

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.mutable.Seq seq()
    {
        return seq();
    }

    public ParArray(ArraySeq arrayseq)
    {
        this.arrayseq = arrayseq;
        super();
        scala.collection.GenTraversableOnce.class.$init$(this);
        scala.collection.Parallelizable.class.$init$(this);
        scala.collection.GenSeqLike.class.$init$(this);
        scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
        scala.collection.GenTraversable.class.$init$(this);
        scala.collection.GenIterable.class.$init$(this);
        scala.collection.GenSeq.class.$init$(this);
        scala.collection.generic.GenericParTemplate.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        scala.collection.parallel.ParIterableLike.class.$init$(this);
        scala.collection.parallel.ParIterable.class.$init$(this);
        ParIterable.class.$init$(this);
        scala.collection.parallel.ParSeqLike.class.$init$(this);
        scala.collection.parallel.ParSeq.class.$init$(this);
        ParSeq.class.$init$(this);
        scala$collection$parallel$mutable$ParArray$$array = arrayseq.array();
    }

    public ParArray(int sz)
    {
        Predef$.MODULE$.require(sz >= 0);
        this(new ArraySeq(sz));
    }

    public static final long serialVersionUID = 1L;
    private final ArraySeq arrayseq;
    private transient Object scala$collection$parallel$mutable$ParArray$$array[];
    private volatile ParArrayIterator. ParArrayIterator$module;
    private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
    private volatile scala.collection.parallel.ParIterableLike.ScanNode. ScanNode$module;
    private volatile scala.collection.parallel.ParIterableLike.ScanLeaf. ScanLeaf$module;

    // Unreferenced inner class scala/collection/parallel/mutable/ParArray$$anonfun$fromTraversables$1

/* anonymous class */
    public static class .anonfun.fromTraversables._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ResizableParArrayCombiner apply(GenTraversableOnce xs)
        {
            return (ResizableParArrayCombiner)cb$1.$plus$plus$eq(xs.seq());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((GenTraversableOnce)v1);
        }

        public static final long serialVersionUID = 0L;
        private final ResizableParArrayCombiner cb$1;

            public 
            {
                this.cb$1 = cb$1;
                super();
            }
    }

}
