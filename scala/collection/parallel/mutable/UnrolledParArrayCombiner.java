// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnrolledParArrayCombiner.scala

package scala.collection.parallel.mutable;

import scala.Array$;
import scala.Function1;
import scala.LowPriorityImplicits;
import scala.MatchError;
import scala.Option;
import scala.Predef$;
import scala.Tuple2;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.Growable;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.ArraySeq;
import scala.collection.mutable.Builder;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.UnrolledBuffer;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.Task;
import scala.collection.parallel.TaskSupport;
import scala.math.package$;
import scala.reflect.ClassTag$;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel.mutable:
//            DoublingUnrolledBuffer, ParArray, UnrolledParArrayCombiner$

public interface UnrolledParArrayCombiner
    extends Combiner
{
    public class CopyUnrolledToArray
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
            if(howmany > 0)
            {
                int totalleft = howmany;
                Tuple2 tuple2_1 = findStart(offset);
                if(tuple2_1 != null)
                {
                    Tuple2 tuple2 = new Tuple2(tuple2_1._1(), BoxesRunTime.boxToInteger(tuple2_1._2$mcI$sp()));
                    scala.collection.mutable.UnrolledBuffer.Unrolled startnode = (scala.collection.mutable.UnrolledBuffer.Unrolled)tuple2._1();
                    int startpos = tuple2._2$mcI$sp();
                    scala.collection.mutable.UnrolledBuffer.Unrolled curr = startnode;
                    int pos = startpos;
                    int arroffset = offset;
                    while(totalleft > 0) 
                    {
                        int lefthere = package$.MODULE$.min(totalleft, curr.size() - pos);
                        Array$.MODULE$.copy(curr.array(), pos, ((Object) (array)), arroffset, lefthere);
                        totalleft -= lefthere;
                        arroffset += lefthere;
                        pos = 0;
                        curr = curr.next();
                    }
                } else
                {
                    throw new MatchError(tuple2_1);
                }
            }
        }

        private Tuple2 findStart(int pos)
        {
            int left = pos;
            scala.collection.mutable.UnrolledBuffer.Unrolled node;
            for(node = scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer().buff().headPtr(); left - node.size() >= 0; node = node.next())
                left -= node.size();

            return new Tuple2(node, BoxesRunTime.boxToInteger(left));
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new CopyUnrolledToArray[] {
                scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer(). new CopyUnrolledToArray(array, offset, fp), scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer(). new CopyUnrolledToArray(array, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > scala.collection.parallel.package$.MODULE$.thresholdFromSize(scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer().size(), scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public String toString()
        {
            return (new StringBuilder()).append("CopyUnrolledToArray(").append(BoxesRunTime.boxToInteger(offset)).append(", ").append(BoxesRunTime.boxToInteger(howmany)).append(")").toString();
        }

        public UnrolledParArrayCombiner scala$collection$parallel$mutable$UnrolledParArrayCombiner$CopyUnrolledToArray$$$outer()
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

        private final Object array[];
        private final int offset;
        private final int howmany;
        private BoxedUnit result;
        public final UnrolledParArrayCombiner $outer;
        private volatile Throwable throwable;

        public CopyUnrolledToArray(Object array[], int offset, int howmany)
        {
            this.array = array;
            this.offset = offset;
            this.howmany = howmany;
            if(UnrolledParArrayCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = UnrolledParArrayCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }


    public abstract void scala$collection$parallel$mutable$UnrolledParArrayCombiner$_setter_$buff_$eq(DoublingUnrolledBuffer doublingunrolledbuffer);

    public abstract DoublingUnrolledBuffer buff();

    public abstract UnrolledParArrayCombiner $plus$eq(Object obj);

    public abstract ParArray result();

    public abstract void clear();

    public abstract void sizeHint(int i);

    public abstract Combiner combine(Combiner combiner);

    public abstract int size();

    // Unreferenced inner class scala/collection/parallel/mutable/UnrolledParArrayCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements UnrolledParArrayCombiner
    {
            private class class
            {

                public static UnrolledParArrayCombiner $plus$eq(UnrolledParArrayCombiner $this, Object elem)
                {
                    $this.buff().$plus$eq(elem);
                    return $this;
                }

                public static ParArray result(UnrolledParArrayCombiner $this)
                {
                    ArraySeq arrayseq = new ArraySeq($this.size());
                    Object array[] = arrayseq.array();
                    $this.combinerTaskSupport().executeAndWaitResult($this. new CopyUnrolledToArray(array, 0, $this.size()));
                    return new ParArray(arrayseq);
                }

                public static void clear(UnrolledParArrayCombiner $this)
                {
                    $this.buff().clear();
                }

                public static void sizeHint(UnrolledParArrayCombiner $this, int sz)
                {
                    $this.buff().lastPtr().next_$eq(new scala.collection.mutable.UnrolledBuffer.Unrolled(0, ((Object) (new Object[sz])), null, $this.buff(), ClassTag$.MODULE$.Any()));
                    $this.buff().lastPtr_$eq($this.buff().lastPtr().next());
                }

                public static Combiner combine(UnrolledParArrayCombiner $this, Combiner other)
                {
label0:
                    {
                        if(other != $this)
                        {
                            if(!(other instanceof UnrolledParArrayCombiner))
                                break label0;
                            UnrolledParArrayCombiner unrolledpararraycombiner = (UnrolledParArrayCombiner)other;
                            $this.buff().concat(unrolledpararraycombiner.buff());
                        }
                        return $this;
                    }
                    throw scala.collection.parallel.package$.MODULE$.unsupportedop("Cannot combine with combiner of different type.");
                }

                public static int size(UnrolledParArrayCombiner $this)
                {
                    return $this.buff().size();
                }

                public static void $init$(UnrolledParArrayCombiner $this)
                {
                    $this.scala$collection$parallel$mutable$UnrolledParArrayCombiner$_setter_$buff_$eq(new DoublingUnrolledBuffer(ClassTag$.MODULE$.Any()));
                }
            }


        public DoublingUnrolledBuffer buff()
        {
            return buff;
        }

        public void scala$collection$parallel$mutable$UnrolledParArrayCombiner$_setter_$buff_$eq(DoublingUnrolledBuffer x$1)
        {
            buff = x$1;
        }

        public UnrolledParArrayCombiner $plus$eq(Object elem)
        {
            return class..plus.eq(this, elem);
        }

        public ParArray result()
        {
            return class.result(this);
        }

        public void clear()
        {
            class.clear(this);
        }

        public void sizeHint(int sz)
        {
            class.sizeHint(this, sz);
        }

        public Combiner combine(Combiner other)
        {
            return class.combine(this, other);
        }

        public int size()
        {
            return class.size(this);
        }

        public TaskSupport _combinerTaskSupport()
        {
            return _combinerTaskSupport;
        }

        public void _combinerTaskSupport_$eq(TaskSupport x$1)
        {
            _combinerTaskSupport = x$1;
        }

        public TaskSupport combinerTaskSupport()
        {
            return scala.collection.parallel.Combiner.class.combinerTaskSupport(this);
        }

        public void combinerTaskSupport_$eq(TaskSupport cts)
        {
            scala.collection.parallel.Combiner.class.combinerTaskSupport_$eq(this, cts);
        }

        public boolean canBeShared()
        {
            return scala.collection.parallel.Combiner.class.canBeShared(this);
        }

        public Object resultWithTaskSupport()
        {
            return scala.collection.parallel.Combiner.class.resultWithTaskSupport(this);
        }

        public void sizeHint(TraversableLike coll)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll);
        }

        public void sizeHint(TraversableLike coll, int delta)
        {
            scala.collection.mutable.Builder.class.sizeHint(this, coll, delta);
        }

        public void sizeHintBounded(int size, TraversableLike boundingColl)
        {
            scala.collection.mutable.Builder.class.sizeHintBounded(this, size, boundingColl);
        }

        public Builder mapResult(Function1 f)
        {
            return scala.collection.mutable.Builder.class.mapResult(this, f);
        }

        public Growable $plus$eq(Object elem1, Object elem2, Seq elems)
        {
            return scala.collection.generic.Growable.class.$plus$eq(this, elem1, elem2, elems);
        }

        public Growable $plus$plus$eq(TraversableOnce xs)
        {
            return scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
        }

        public volatile Object result()
        {
            return result();
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        private final DoublingUnrolledBuffer buff;
        private volatile transient TaskSupport _combinerTaskSupport;

            public 
            {
                scala.collection.generic.Growable.class.$init$(this);
                scala.collection.mutable.Builder.class.$init$(this);
                scala.collection.parallel.Combiner.class.$init$(this);
                class..init.(this);
            }
    }

}
