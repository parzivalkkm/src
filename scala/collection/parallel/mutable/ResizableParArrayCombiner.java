// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResizableParArrayCombiner.scala

package scala.collection.parallel.mutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.immutable.List;
import scala.collection.immutable.List$;
import scala.collection.mutable.*;
import scala.collection.parallel.*;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.parallel.mutable:
//            LazyCombiner, ParArray, ExposedArrayBuffer, ResizableParArrayCombiner$, 
//            ExposedArraySeq

public interface ResizableParArrayCombiner
    extends LazyCombiner
{
    public class CopyChainToArray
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
                Tuple2 tuple2 = findStart(offset);
                if(tuple2 != null)
                {
                    scala.Tuple2.mcII.sp sp = new scala.Tuple2.mcII.sp(tuple2._1$mcI$sp(), tuple2._2$mcI$sp());
                    int stbuff = sp._1$mcI$sp();
                    int stind = sp._2$mcI$sp();
                    int buffind = stbuff;
                    int ind = stind;
                    int arrayIndex = offset;
                    while(totalleft > 0) 
                    {
                        ExposedArrayBuffer currbuff = (ExposedArrayBuffer)scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer().chain().apply(buffind);
                        int chunksize = totalleft >= currbuff.size() - ind ? currbuff.size() - ind : totalleft;
                        int until = ind + chunksize;
                        copyChunk(currbuff.internalArray(), ind, array, arrayIndex, until);
                        arrayIndex += chunksize;
                        totalleft -= chunksize;
                        buffind++;
                        ind = 0;
                    }
                } else
                {
                    throw new MatchError(tuple2);
                }
            }
        }

        private void copyChunk(Object buffarr[], int buffStart, Object ra[], int arrayStart, int until)
        {
            Array$.MODULE$.copy(((Object) (buffarr)), buffStart, ((Object) (ra)), arrayStart, until - buffStart);
        }

        private Tuple2 findStart(int pos)
        {
            int left = pos;
            int buffind;
            for(buffind = 0; left >= ((SeqLike)scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer().chain().apply(buffind)).size(); buffind++)
                left -= ((SeqLike)scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer().chain().apply(buffind)).size();

            return new scala.Tuple2.mcII.sp(buffind, left);
        }

        public List split()
        {
            int fp = howmany / 2;
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new CopyChainToArray[] {
                scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer(). new CopyChainToArray(array, offset, fp), scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer(). new CopyChainToArray(array, offset + fp, howmany - fp)
            })));
        }

        public boolean shouldSplitFurther()
        {
            return howmany > package$.MODULE$.thresholdFromSize(scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer().size(), scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer().combinerTaskSupport().parallelismLevel());
        }

        public ResizableParArrayCombiner scala$collection$parallel$mutable$ResizableParArrayCombiner$CopyChainToArray$$$outer()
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
        public final ResizableParArrayCombiner $outer;
        private volatile Throwable throwable;

        public CopyChainToArray(Object array[], int offset, int howmany)
        {
            this.array = array;
            this.offset = offset;
            this.howmany = howmany;
            if(ResizableParArrayCombiner.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ResizableParArrayCombiner.this;
                super();
                scala.collection.parallel.Task.class.$init$(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }


    public abstract void sizeHint(int i);

    public abstract ResizableParArrayCombiner newLazyCombiner(ArrayBuffer arraybuffer);

    public abstract ParArray allocateAndCopy();

    public abstract String toString();

    // Unreferenced inner class scala/collection/parallel/mutable/ResizableParArrayCombiner$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements ResizableParArrayCombiner
    {
            private class class
            {

                public static void sizeHint(ResizableParArrayCombiner $this, int sz)
                {
                    if($this.chain().length() == 1)
                        ((ExposedArrayBuffer)$this.chain().apply(0)).sizeHint(sz);
                }

                public static ResizableParArrayCombiner newLazyCombiner(ResizableParArrayCombiner $this, ArrayBuffer c)
                {
                    return ResizableParArrayCombiner$.MODULE$.apply(c);
                }

                public static ParArray allocateAndCopy(ResizableParArrayCombiner $this)
                {
                    if($this.chain().size() <= 1) goto _L2; else goto _L1
_L1:
                    ArraySeq arrayseq;
                    arrayseq = new ArraySeq($this.size());
                    Object array[] = arrayseq.array();
                    $this.combinerTaskSupport().executeAndWaitResult($this. new CopyChainToArray(array, 0, $this.size()));
                    new ParArray(arrayseq);
                      goto _L3
_L2:
                    new ParArray(new ExposedArraySeq(((ExposedArrayBuffer)$this.chain().apply(0)).internalArray(), $this.size()));
_L3:
                    return;
                }

                public static String toString(ResizableParArrayCombiner $this)
                {
                    return (new StringBuilder()).append("ResizableParArrayCombiner(").append(BoxesRunTime.boxToInteger($this.size())).append("): ").toString();
                }

                public static void $init$(ResizableParArrayCombiner resizablepararraycombiner)
                {
                }
            }


        public void sizeHint(int sz)
        {
            class.sizeHint(this, sz);
        }

        public ResizableParArrayCombiner newLazyCombiner(ArrayBuffer c)
        {
            return class.newLazyCombiner(this, c);
        }

        public ParArray allocateAndCopy()
        {
            return class.allocateAndCopy(this);
        }

        public String toString()
        {
            return class.toString(this);
        }

        public Growable lastbuff()
        {
            return lastbuff;
        }

        public void scala$collection$parallel$mutable$LazyCombiner$_setter_$lastbuff_$eq(Growable x$1)
        {
            lastbuff = x$1;
        }

        public LazyCombiner $plus$eq(Object elem)
        {
            return LazyCombiner.class.$plus$eq(this, elem);
        }

        public Object result()
        {
            return LazyCombiner.class.result(this);
        }

        public void clear()
        {
            LazyCombiner.class.clear(this);
        }

        public Combiner combine(Combiner other)
        {
            return LazyCombiner.class.combine(this, other);
        }

        public int size()
        {
            return LazyCombiner.class.size(this);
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

        public ArrayBuffer chain()
        {
            return chain;
        }

        public volatile Growable $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Builder $plus$eq(Object elem)
        {
            return $plus$eq(elem);
        }

        public volatile Object allocateAndCopy()
        {
            return allocateAndCopy();
        }

        public volatile LazyCombiner newLazyCombiner(ArrayBuffer buffchain)
        {
            return newLazyCombiner(buffchain);
        }

        private final ArrayBuffer chain;
        private final Growable lastbuff;
        private volatile transient TaskSupport _combinerTaskSupport;

            public 
            {
                chain = c$1;
                super();
                scala.collection.generic.Growable.class.$init$(this);
                scala.collection.mutable.Builder.class.$init$(this);
                scala.collection.parallel.Combiner.class.$init$(this);
                LazyCombiner.class.$init$(this);
                class..init.(this);
            }
    }

}
