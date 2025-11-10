// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterableLike.scala

package scala.collection.parallel;

import java.util.concurrent.atomic.AtomicInteger;
import scala.Function0;
import scala.Function1;
import scala.Function2;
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
import scala.Tuple6;
import scala.collection.CustomParallelizable;
import scala.collection.DebugUtils$;
import scala.collection.GenIterable;
import scala.collection.GenIterableLike;
import scala.collection.GenMap;
import scala.collection.GenSeq;
import scala.collection.GenSet;
import scala.collection.GenTraversable;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.IterableLike;
import scala.collection.IterableView;
import scala.collection.Iterator;
import scala.collection.Parallel;
import scala.collection.Parallelizable;
import scala.collection.Seq;
import scala.collection.Seq$;
import scala.collection.Traversable;
import scala.collection.TraversableLike;
import scala.collection.TraversableOnce;
import scala.collection.generic.AtomicIndexFlag;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.CanCombineFrom;
import scala.collection.generic.DefaultSignalling;
import scala.collection.generic.DelegatedSignalling;
import scala.collection.generic.FilterMonadic;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParTemplate;
import scala.collection.generic.HasNewCombiner;
import scala.collection.generic.Signalling;
import scala.collection.generic.Sizing;
import scala.collection.generic.SliceInterval;
import scala.collection.immutable.IndexedSeq;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Stream;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.immutable.Vector;
import scala.collection.immutable.Vector$;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.ArrayBuffer$;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.mutable.ResizableArray;
import scala.collection.mutable.StringBuilder;
import scala.collection.parallel.immutable.HashMapCombiner;
import scala.collection.parallel.immutable.HashMapCombiner$;
import scala.collection.parallel.immutable.ParHashMap;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParMap$;
import scala.collection.parallel.immutable.ParRange$;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.immutable.ParSet$;
import scala.collection.parallel.immutable.Repetition;
import scala.collection.parallel.immutable.package$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.ObjectRef;
import scala.runtime.RichInt$;
import scala.runtime.ScalaRunTime$;
import scala.runtime.Statics;

// Referenced classes of package scala.collection.parallel:
//            TaskSupport, ParIterable, IterableSplitter, Splitter, 
//            Combiner, CombinerFactory, ParIterableView, ParSeq, 
//            Task, package$, SeqSplitter, ParIterableViewLike, 
//            TraversableOps, FactoryOps, ParSeq$

public interface ParIterableLike
    extends GenIterableLike, CustomParallelizable, Parallel, HasNewCombiner
{
    public class Sum
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            result_$eq(pit().sum(num));
        }

        public Sum newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Sum$$$outer(). new Sum(num, p);
        }

        public void merge(Sum that)
        {
            result_$eq(num.plus(result(), that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Sum$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Sum$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Sum$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Sum)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        private final Numeric num;
        private final IterableSplitter pit;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Sum(Numeric num, IterableSplitter pit)
        {
            this.num = num;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Min
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Option result()
        {
            return result;
        }

        public void result_$eq(Option x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            if(pit().remaining() > 0)
                result_$eq(new Some(pit().min(ord)));
        }

        public Min newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Min$$$outer(). new Min(ord, p);
        }

        public void merge(Min that)
        {
            None$ none$;
            Option option = result();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 20;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_12;
_L2:
            break MISSING_BLOCK_LABEL_20;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_38;
            break MISSING_BLOCK_LABEL_27;
            none$;
            equals();
            JVM INSTR ifeq 38;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_27;
_L4:
            break MISSING_BLOCK_LABEL_38;
            result_$eq(that.result());
            break MISSING_BLOCK_LABEL_106;
            None$ none$1;
            Option option1 = that.result();
            option1;
            option1;
            none$1 = None$.MODULE$;
            JVM INSTR ifnonnull 58;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_50;
_L6:
            break MISSING_BLOCK_LABEL_58;
            JVM INSTR pop ;
            if(none$1 == null)
                break MISSING_BLOCK_LABEL_106;
            break MISSING_BLOCK_LABEL_65;
            none$1;
            equals();
            JVM INSTR ifne 106;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_65;
_L8:
            break MISSING_BLOCK_LABEL_106;
            result_$eq(ord.lteq(result().get(), that.result().get()) ? result() : that.result());
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Min$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Min$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Min$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Min)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Option)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Ordering ord;
        private final IterableSplitter pit;
        private volatile Option result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Min(Ordering ord, IterableSplitter pit)
        {
            this.ord = ord;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = None$.MODULE$;
                return;
            }
        }
    }

    public class Max
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Option result()
        {
            return result;
        }

        public void result_$eq(Option x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            if(pit().remaining() > 0)
                result_$eq(new Some(pit().max(ord)));
        }

        public Max newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Max$$$outer(). new Max(ord, p);
        }

        public void merge(Max that)
        {
            None$ none$;
            Option option = result();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 20;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_12;
_L2:
            break MISSING_BLOCK_LABEL_20;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_38;
            break MISSING_BLOCK_LABEL_27;
            none$;
            equals();
            JVM INSTR ifeq 38;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_27;
_L4:
            break MISSING_BLOCK_LABEL_38;
            result_$eq(that.result());
            break MISSING_BLOCK_LABEL_106;
            None$ none$1;
            Option option1 = that.result();
            option1;
            option1;
            none$1 = None$.MODULE$;
            JVM INSTR ifnonnull 58;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_50;
_L6:
            break MISSING_BLOCK_LABEL_58;
            JVM INSTR pop ;
            if(none$1 == null)
                break MISSING_BLOCK_LABEL_106;
            break MISSING_BLOCK_LABEL_65;
            none$1;
            equals();
            JVM INSTR ifne 106;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_65;
_L8:
            break MISSING_BLOCK_LABEL_106;
            result_$eq(ord.gteq(result().get(), that.result().get()) ? result() : that.result());
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Max$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Max$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Max$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Max)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Option)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Ordering ord;
        private final IterableSplitter pit;
        private volatile Option result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Max(Ordering ord, IterableSplitter pit)
        {
            this.ord = ord;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = None$.MODULE$;
                return;
            }
        }
    }

    public class Map
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().map2combiner(f, scala$collection$parallel$ParIterableLike$Map$$$outer().reuse(prev, cbf.apply())));
        }

        public Map newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Map$$$outer(). new Map(f, cbf, p);
        }

        public void merge(Map that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Map$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Map$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Map$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Map)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 f;
        private final CombinerFactory cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Map(Function1 f, CombinerFactory cbf, IterableSplitter pit)
        {
            this.f = f;
            this.cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Zip
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public SeqSplitter othpit()
        {
            return othpit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().zip2combiner(othpit(), scala$collection$parallel$ParIterableLike$Zip$$pbf.apply()));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            Seq sizes = (Seq)pits.map(new Serializable() {

                public final int apply(IterableSplitter x$58)
                {
                    return x$58.remaining();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((IterableSplitter)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            Seq opits = othpit().psplitWithSignalling(sizes);
            return (Seq)((TraversableLike)pits.zip(opits, Seq$.MODULE$.canBuildFrom())).map(new Serializable() {

                public final Zip apply(Tuple2 p)
                {
                    return $outer.outer(). new Zip($outer.pbf, (IterableSplitter)p._1(), (SeqSplitter)p._2());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Zip $outer;

                public 
                {
                    if(Zip.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Zip.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Zip that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Zip$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Zip$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Zip$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Zip)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final CombinerFactory scala$collection$parallel$ParIterableLike$Zip$$pbf;
        private final IterableSplitter pit;
        private final SeqSplitter othpit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Zip(CombinerFactory pbf, IterableSplitter pit, SeqSplitter othpit)
        {
            scala$collection$parallel$ParIterableLike$Zip$$pbf = pbf;
            this.pit = pit;
            this.othpit = othpit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Fold
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            result_$eq(pit().fold(z, op));
        }

        public Fold newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Fold$$$outer(). new Fold(z, op, p);
        }

        public void merge(Fold that)
        {
            result_$eq(op.apply(result(), that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Fold$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Fold$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Fold$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Fold)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        private final Object z;
        private final Function2 op;
        private final IterableSplitter pit;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Fold(Object z, Function2 op, IterableSplitter pit)
        {
            this.z = z;
            this.op = op;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Find
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Option result()
        {
            return result;
        }

        public void result_$eq(Option x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            None$ none$;
            Option option;
            if(!pit().isAborted())
                result_$eq(pit().find(pred));
            option = result();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 49;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_41;
_L2:
            break MISSING_BLOCK_LABEL_49;
            JVM INSTR pop ;
            if(none$ == null)
                break MISSING_BLOCK_LABEL_65;
            break MISSING_BLOCK_LABEL_56;
            none$;
            equals();
            JVM INSTR ifne 65;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_56;
_L4:
            break MISSING_BLOCK_LABEL_65;
            pit().abort();
        }

        public Find newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Find$$$outer(). new Find(pred, p);
        }

        public void merge(Find that)
        {
            None$ none$;
            Option option = result();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 20;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_12;
_L2:
            break MISSING_BLOCK_LABEL_20;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_35;
            break MISSING_BLOCK_LABEL_27;
            none$;
            equals();
            JVM INSTR ifeq 35;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_27;
_L4:
            break MISSING_BLOCK_LABEL_35;
            result_$eq(that.result());
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Find$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Find$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Find$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Find)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Option)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 pred;
        private final IterableSplitter pit;
        private volatile Option result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Find(Function1 pred, IterableSplitter pit)
        {
            this.pred = pred;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = None$.MODULE$;
                return;
            }
        }
    }

    public class Copy
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq((Combiner)pit().copy2builder(scala$collection$parallel$ParIterableLike$Copy$$$outer().reuse(prev, cfactory.apply())));
        }

        public Copy newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Copy$$$outer(). new Copy(cfactory, p);
        }

        public void merge(Copy that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Copy$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Copy$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Copy$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Copy)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final CombinerFactory cfactory;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Copy(CombinerFactory cfactory, IterableSplitter pit)
        {
            this.cfactory = cfactory;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Take
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().take2combiner(scala$collection$parallel$ParIterableLike$Take$$n, scala$collection$parallel$ParIterableLike$Take$$$outer().reuse(prev, scala$collection$parallel$ParIterableLike$Take$$cbf.apply())));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            Seq sizes = (Seq)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$31, IterableSplitter x$32)
                {
                    return x$31 + x$32.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)((TraversableLike)pits.zip(sizes, Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$1)
                {
                    boolean flag;
                    if(check$ifrefutable$1 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).withFilter(new Serializable() {

                public final boolean apply(Tuple2 x$33)
                {
                    if(x$33 != null)
                        return x$33._2$mcI$sp() <= $outer.n;
                    else
                        throw new MatchError(x$33);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final Take $outer;

                public 
                {
                    if(Take.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Take.this;
                        super();
                        return;
                    }
                }
            }
).map(new Serializable() {

                public final Take apply(Tuple2 x$34)
                {
                    if(x$34 != null)
                        return x$34._2$mcI$sp() + ((IterableSplitter)x$34._1()).remaining() >= $outer.n ? $outer.outer(). new Take($outer.n - x$34._2$mcI$sp(), $outer.cbf, (IterableSplitter)x$34._1()) : $outer.outer(). new Take(((IterableSplitter)x$34._1()).remaining(), $outer.cbf, (IterableSplitter)x$34._1());
                    else
                        throw new MatchError(x$34);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Take $outer;

                public 
                {
                    if(Take.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Take.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Take that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Take$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Take$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Take$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Take)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$Take$$n;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$Take$$cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Take(int n, CombinerFactory cbf, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$Take$$n = n;
            scala$collection$parallel$ParIterableLike$Take$$cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Drop
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().drop2combiner(scala$collection$parallel$ParIterableLike$Drop$$n, scala$collection$parallel$ParIterableLike$Drop$$$outer().reuse(prev, scala$collection$parallel$ParIterableLike$Drop$$cbf.apply())));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            Seq sizes = (Seq)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$35, IterableSplitter x$36)
                {
                    return x$35 + x$36.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)((TraversableLike)pits.zip((GenIterable)sizes.tail(), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$2)
                {
                    boolean flag;
                    if(check$ifrefutable$2 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).withFilter(new Serializable() {

                public final boolean apply(Tuple2 x$37)
                {
                    if(x$37 != null)
                        return x$37._2$mcI$sp() >= $outer.n;
                    else
                        throw new MatchError(x$37);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final Drop $outer;

                public 
                {
                    if(Drop.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Drop.this;
                        super();
                        return;
                    }
                }
            }
).map(new Serializable() {

                public final Drop apply(Tuple2 x$38)
                {
                    if(x$38 != null)
                        return x$38._2$mcI$sp() - ((IterableSplitter)x$38._1()).remaining() <= $outer.n ? $outer.outer(). new Drop(($outer.n - x$38._2$mcI$sp()) + ((IterableSplitter)x$38._1()).remaining(), $outer.cbf, (IterableSplitter)x$38._1()) : $outer.outer(). new Drop(0, $outer.cbf, (IterableSplitter)x$38._1());
                    else
                        throw new MatchError(x$38);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Drop $outer;

                public 
                {
                    if(Drop.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Drop.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Drop that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Drop$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Drop$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Drop$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Drop)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$Drop$$n;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$Drop$$cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Drop(int n, CombinerFactory cbf, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$Drop$$n = n;
            scala$collection$parallel$ParIterableLike$Drop$$cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Span
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(scala$collection$parallel$ParIterableLike$Span$$pos < pit().indexFlag())
            {
                result_$eq(pit().span2combiners(scala$collection$parallel$ParIterableLike$Span$$pred, scala$collection$parallel$ParIterableLike$Span$$cbfBefore.apply(), scala$collection$parallel$ParIterableLike$Span$$cbfAfter.apply()));
                if(((Sizing)result()._2()).size() > 0)
                    pit().setIndexFlagIfLesser(scala$collection$parallel$ParIterableLike$Span$$pos);
            } else
            {
                result_$eq(new Tuple2(scala$collection$parallel$ParIterableLike$Span$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._2()))))), scala$collection$parallel$ParIterableLike$Span$$cbfBefore.apply()), pit().copy2builder(scala$collection$parallel$ParIterableLike$Span$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._2()))))), scala$collection$parallel$ParIterableLike$Span$$cbfAfter.apply()))));
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$55, IterableSplitter x$56)
                {
                    return x$55 + x$56.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$6)
                {
                    boolean flag;
                    if(check$ifrefutable$6 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).map(new Serializable() {

                public final Span apply(Tuple2 x$57)
                {
                    if(x$57 != null)
                        return $outer.outer(). new Span($outer.pos + x$57._2$mcI$sp(), $outer.pred, $outer.cbfBefore, $outer.cbfAfter, (IterableSplitter)x$57._1());
                    else
                        throw new MatchError(x$57);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Span $outer;

                public 
                {
                    if(Span.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Span.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Span that)
        {
            result_$eq(((Sizing)result()._2()).size() != 0 ? new Tuple2(result()._1(), ((Combiner)result()._2()).combine((Combiner)that.result()._1()).combine((Combiner)that.result()._2())) : new Tuple2(((Combiner)result()._1()).combine((Combiner)that.result()._1()), that.result()._2()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Span$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Span$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Span$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Span)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$Span$$pos;
        public final Function1 scala$collection$parallel$ParIterableLike$Span$$pred;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$Span$$cbfBefore;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$Span$$cbfAfter;
        private final IterableSplitter pit;
        private volatile Tuple2 result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Span(int pos, Function1 pred, CombinerFactory cbfBefore, CombinerFactory cbfAfter, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$Span$$pos = pos;
            scala$collection$parallel$ParIterableLike$Span$$pred = pred;
            scala$collection$parallel$ParIterableLike$Span$$cbfBefore = cbfBefore;
            scala$collection$parallel$ParIterableLike$Span$$cbfAfter = cbfAfter;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Count
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public int result()
        {
            return result;
        }

        public void result_$eq(int x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            result_$eq(pit().count(pred));
        }

        public Count newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Count$$$outer(). new Count(pred, p);
        }

        public void merge(Count that)
        {
            result_$eq(result() + that.result());
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Count$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Count$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Count$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Count)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToInt(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToInteger(result());
        }

        private final Function1 pred;
        private final IterableSplitter pit;
        private volatile int result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Count(Function1 pred, IterableSplitter pit)
        {
            this.pred = pred;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = 0;
                return;
            }
        }
    }

    public class Slice
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().slice2combiner(scala$collection$parallel$ParIterableLike$Slice$$from, scala$collection$parallel$ParIterableLike$Slice$$until, scala$collection$parallel$ParIterableLike$Slice$$$outer().reuse(prev, scala$collection$parallel$ParIterableLike$Slice$$cbf.apply())));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            Seq sizes = (Seq)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$39, IterableSplitter x$40)
                {
                    return x$39 + x$40.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)((TraversableLike)pits.zip(sizes, Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$3)
                {
                    boolean flag;
                    if(check$ifrefutable$3 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).withFilter(new Serializable() {

                public final boolean apply(Tuple2 x$41)
                {
                    if(x$41 != null)
                        return x$41._2$mcI$sp() + ((IterableSplitter)x$41._1()).remaining() >= $outer.from || x$41._2$mcI$sp() <= $outer.until;
                    else
                        throw new MatchError(x$41);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final Slice $outer;

                public 
                {
                    if(Slice.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Slice.this;
                        super();
                        return;
                    }
                }
            }
).map(new Serializable() {

                public final Slice apply(Tuple2 x$42)
                {
                    if(x$42 != null)
                    {
                        int i = $outer.from;
                        Predef$ predef$ = Predef$.MODULE$;
                        int f = RichInt$.MODULE$.max$extension(i, x$42._2$mcI$sp()) - x$42._2$mcI$sp();
                        int j = $outer.until;
                        Predef$ predef$1 = Predef$.MODULE$;
                        int u = RichInt$.MODULE$.min$extension(j, x$42._2$mcI$sp() + ((IterableSplitter)x$42._1()).remaining()) - x$42._2$mcI$sp();
                        return $outer.outer(). new Slice(f, u, $outer.cbf, (IterableSplitter)x$42._1());
                    } else
                    {
                        throw new MatchError(x$42);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Slice $outer;

                public 
                {
                    if(Slice.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Slice.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(Slice that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Slice$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Slice$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Slice$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Slice)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$Slice$$from;
        public final int scala$collection$parallel$ParIterableLike$Slice$$until;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$Slice$$cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Slice(int from, int until, CombinerFactory cbf, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$Slice$$from = from;
            scala$collection$parallel$ParIterableLike$Slice$$until = until;
            scala$collection$parallel$ParIterableLike$Slice$$cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Reduce
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Option result()
        {
            return result;
        }

        public void result_$eq(Option x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            if(pit().remaining() > 0)
                result_$eq(new Some(pit().reduce(op)));
        }

        public Reduce newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Reduce$$$outer(). new Reduce(op, p);
        }

        public void merge(Reduce that)
        {
            None$ none$;
            Option option = result();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 20;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_12;
_L2:
            break MISSING_BLOCK_LABEL_20;
            JVM INSTR pop ;
            if(none$ != null)
                break MISSING_BLOCK_LABEL_38;
            break MISSING_BLOCK_LABEL_27;
            none$;
            equals();
            JVM INSTR ifeq 38;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_27;
_L4:
            break MISSING_BLOCK_LABEL_38;
            result_$eq(that.result());
            break MISSING_BLOCK_LABEL_99;
            None$ none$1;
            Option option1 = that.result();
            option1;
            option1;
            none$1 = None$.MODULE$;
            JVM INSTR ifnonnull 58;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_50;
_L6:
            break MISSING_BLOCK_LABEL_58;
            JVM INSTR pop ;
            if(none$1 == null)
                break MISSING_BLOCK_LABEL_99;
            break MISSING_BLOCK_LABEL_65;
            none$1;
            equals();
            JVM INSTR ifne 99;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_65;
_L8:
            break MISSING_BLOCK_LABEL_99;
            result_$eq(new Some(op.apply(result().get(), that.result().get())));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Reduce$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Reduce$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Reduce$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Reduce)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Option)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function2 op;
        private final IterableSplitter pit;
        private volatile Option result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Reduce(Function2 op, IterableSplitter pit)
        {
            this.op = op;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = None$.MODULE$;
                return;
            }
        }
    }

    public class Forall
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public boolean result()
        {
            return result;
        }

        public void result_$eq(boolean x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(!pit().isAborted())
                result_$eq(pit().forall(pred));
            if(!result())
                pit().abort();
        }

        public Forall newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Forall$$$outer(). new Forall(pred, p);
        }

        public void merge(Forall that)
        {
            result_$eq(result() && that.result());
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Forall$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Forall$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Forall$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Forall)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToBoolean(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToBoolean(result());
        }

        private final Function1 pred;
        private final IterableSplitter pit;
        private volatile boolean result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Forall(Function1 pred, IterableSplitter pit)
        {
            this.pred = pred;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = true;
                return;
            }
        }
    }

    public class Exists
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public boolean result()
        {
            return result;
        }

        public void result_$eq(boolean x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(!pit().isAborted())
                result_$eq(pit().exists(pred));
            if(result())
                pit().abort();
        }

        public Exists newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Exists$$$outer(). new Exists(pred, p);
        }

        public void merge(Exists that)
        {
            result_$eq(result() || that.result());
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Exists$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Exists$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Exists$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Exists)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq(BoxesRunTime.unboxToBoolean(x$1));
        }

        public volatile Object result()
        {
            return BoxesRunTime.boxToBoolean(result());
        }

        private final Function1 pred;
        private final IterableSplitter pit;
        private volatile boolean result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Exists(Function1 pred, IterableSplitter pit)
        {
            this.pred = pred;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = false;
                return;
            }
        }
    }

    public class Filter
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().filter2combiner(pred, scala$collection$parallel$ParIterableLike$Filter$$$outer().reuse(prev, cbf.apply())));
        }

        public Filter newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Filter$$$outer(). new Filter(pred, cbf, p);
        }

        public void merge(Filter that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Filter$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Filter$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Filter$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Filter)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 pred;
        private final CombinerFactory cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Filter(Function1 pred, CombinerFactory cbf, IterableSplitter pit)
        {
            this.pred = pred;
            this.cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class ZipAll
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public SeqSplitter othpit()
        {
            return othpit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().zipAll2combiner(othpit(), scala$collection$parallel$ParIterableLike$ZipAll$$thiselem, scala$collection$parallel$ParIterableLike$ZipAll$$thatelem, scala$collection$parallel$ParIterableLike$ZipAll$$pbf.apply()));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            if(pit().remaining() > len) goto _L2; else goto _L1
_L1:
            Seq pits;
            Seq sizes;
            Seq opits;
            pits = pit().splitWithSignalling();
            sizes = (Seq)pits.map(new Serializable() {

                public final int apply(IterableSplitter x$59)
                {
                    return x$59.remaining();
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToInteger(apply((IterableSplitter)v1));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            opits = othpit().psplitWithSignalling(sizes);
            (Seq)((TraversableLike)((IterableLike)pits.zip(opits, Seq$.MODULE$.canBuildFrom())).zip(sizes, Seq$.MODULE$.canBuildFrom())).map(new Serializable() {

                public final ZipAll apply(Tuple2 t)
                {
                    return $outer.outer(). new ZipAll(t._2$mcI$sp(), $outer.thiselem, $outer.thatelem, $outer.pbf, (IterableSplitter)((Tuple2)t._1())._1(), (SeqSplitter)((Tuple2)t._1())._2());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final ZipAll $outer;

                public 
                {
                    if(ZipAll.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = ZipAll.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
              goto _L3
_L2:
            Seq opits;
            int diff;
            opits = othpit().psplitWithSignalling(Predef$.MODULE$.wrapIntArray(new int[] {
                pit().remaining()
            }));
            diff = len - pit().remaining();
            (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new ZipAll[] {
                scala$collection$parallel$ParIterableLike$ZipAll$$$outer(). new ZipAll(pit().remaining(), scala$collection$parallel$ParIterableLike$ZipAll$$thiselem, scala$collection$parallel$ParIterableLike$ZipAll$$thatelem, scala$collection$parallel$ParIterableLike$ZipAll$$pbf, pit(), (SeqSplitter)opits.apply(0)), scala$collection$parallel$ParIterableLike$ZipAll$$$outer(). new ZipAll(diff, scala$collection$parallel$ParIterableLike$ZipAll$$thiselem, scala$collection$parallel$ParIterableLike$ZipAll$$thatelem, scala$collection$parallel$ParIterableLike$ZipAll$$pbf, package$.MODULE$.repetition(scala$collection$parallel$ParIterableLike$ZipAll$$thiselem, diff).splitter(), (SeqSplitter)opits.apply(1))
            })));
_L3:
            return;
        }

        public void merge(ZipAll that)
        {
            result_$eq(result().combine(that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ZipAll$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ZipAll$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ZipAll$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((ZipAll)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final int len;
        public final Object scala$collection$parallel$ParIterableLike$ZipAll$$thiselem;
        public final Object scala$collection$parallel$ParIterableLike$ZipAll$$thatelem;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$ZipAll$$pbf;
        private final IterableSplitter pit;
        private final SeqSplitter othpit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public ZipAll(int len, Object thiselem, Object thatelem, CombinerFactory pbf, IterableSplitter pit, SeqSplitter othpit)
        {
            this.len = len;
            scala$collection$parallel$ParIterableLike$ZipAll$$thiselem = thiselem;
            scala$collection$parallel$ParIterableLike$ZipAll$$thatelem = thatelem;
            scala$collection$parallel$ParIterableLike$ZipAll$$pbf = pbf;
            this.pit = pit;
            this.othpit = othpit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public interface TaskOps
    {

        public abstract ResultMapping mapResult(Function1 function1);

        public abstract SeqComposite compose(StrictSplitterCheckTask strictsplitterchecktask, Function2 function2);

        public abstract ParComposite parallel(StrictSplitterCheckTask strictsplitterchecktask, Function2 function2);
    }

    public class Foreach
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public void result()
        {
        }

        public void result_$eq(BoxedUnit x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            pit().foreach(op);
        }

        public Foreach newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Foreach$$$outer(). new Foreach(op, p);
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Foreach$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Foreach$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Foreach$$$outer();
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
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

        private final Function1 op;
        private final IterableSplitter pit;
        private volatile BoxedUnit result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Foreach(Function1 op, IterableSplitter pit)
        {
            this.op = op;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }

    public class Product
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            result_$eq(pit().product(num));
        }

        public Product newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Product$$$outer(). new Product(num, p);
        }

        public void merge(Product that)
        {
            result_$eq(num.times(result(), that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Product$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Product$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Product$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Product)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        private final Numeric num;
        private final IterableSplitter pit;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Product(Numeric num, IterableSplitter pit)
        {
            this.num = num;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Collect
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().collect2combiner(pf, pbf.apply()));
        }

        public Collect newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Collect$$$outer(). new Collect(pf, pbf, p);
        }

        public void merge(Collect that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Collect$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Collect$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Collect$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Collect)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final PartialFunction pf;
        private final CombinerFactory pbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Collect(PartialFunction pf, CombinerFactory pbf, IterableSplitter pit)
        {
            this.pf = pf;
            this.pbf = pbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class FlatMap
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().flatmap2combiner(f, pbf.apply()));
        }

        public FlatMap newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$FlatMap$$$outer(). new FlatMap(f, pbf, p);
        }

        public void merge(FlatMap that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$FlatMap$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$FlatMap$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$FlatMap$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((FlatMap)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 f;
        private final CombinerFactory pbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public FlatMap(Function1 f, CombinerFactory pbf, IterableSplitter pit)
        {
            this.f = f;
            this.pbf = pbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class GroupBy
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public HashMapCombiner result()
        {
            return result;
        }

        public void result_$eq(HashMapCombiner x$1)
        {
            result = x$1;
        }

        public final void leaf(Option prev)
        {
            HashMapCombiner cb = (HashMapCombiner)mcf.apply();
            Object obj;
            Object elem;
            for(; pit().hasNext(); cb.$plus$eq(new Tuple2(obj, elem)))
            {
                elem = pit().next();
                obj = f.apply(elem);
                Predef$ predef$ = Predef$.MODULE$;
                scala.Predef.ArrowAssoc. 1 = scala.Predef.ArrowAssoc..MODULE$;
            }

            result_$eq(cb);
        }

        public GroupBy newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$GroupBy$$$outer(). new GroupBy(f, mcf, p);
        }

        public void merge(GroupBy that)
        {
            result_$eq((HashMapCombiner)result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$GroupBy$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$GroupBy$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$GroupBy$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((GroupBy)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((HashMapCombiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 f;
        private final Function0 mcf;
        private final IterableSplitter pit;
        private volatile HashMapCombiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public GroupBy(Function1 f, Function0 mcf, IterableSplitter pit)
        {
            this.f = f;
            this.mcf = mcf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class SplitAt
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().splitAt2combiners(scala$collection$parallel$ParIterableLike$SplitAt$$at, scala$collection$parallel$ParIterableLike$SplitAt$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._1()))))), scala$collection$parallel$ParIterableLike$SplitAt$$cbfBefore.apply()), scala$collection$parallel$ParIterableLike$SplitAt$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._2()))))), scala$collection$parallel$ParIterableLike$SplitAt$$cbfAfter.apply())));
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            Seq sizes = (Seq)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$45, IterableSplitter x$46)
                {
                    return x$45 + x$46.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom());
            return (Seq)((TraversableLike)pits.zip(sizes, Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$4)
                {
                    boolean flag;
                    if(check$ifrefutable$4 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).map(new Serializable() {

                public final SplitAt apply(Tuple2 x$47)
                {
                    if(x$47 != null)
                    {
                        int i = $outer.at;
                        Predef$ predef$ = Predef$.MODULE$;
                        int j = RichInt$.MODULE$.max$extension(i, x$47._2$mcI$sp());
                        Predef$ predef$1 = Predef$.MODULE$;
                        return $outer.outer(). new SplitAt(RichInt$.MODULE$.min$extension(j, x$47._2$mcI$sp() + ((IterableSplitter)x$47._1()).remaining()) - x$47._2$mcI$sp(), $outer.cbfBefore, $outer.cbfAfter, (IterableSplitter)x$47._1());
                    } else
                    {
                        throw new MatchError(x$47);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final SplitAt $outer;

                public 
                {
                    if(SplitAt.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = SplitAt.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(SplitAt that)
        {
            result_$eq(new Tuple2(((Combiner)result()._1()).combine((Combiner)that.result()._1()), ((Combiner)result()._2()).combine((Combiner)that.result()._2())));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$SplitAt$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$SplitAt$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$SplitAt$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((SplitAt)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$SplitAt$$at;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$SplitAt$$cbfBefore;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$SplitAt$$cbfAfter;
        private final IterableSplitter pit;
        private volatile Tuple2 result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public SplitAt(int at, CombinerFactory cbfBefore, CombinerFactory cbfAfter, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$SplitAt$$at = at;
            scala$collection$parallel$ParIterableLike$SplitAt$$cbfBefore = cbfBefore;
            scala$collection$parallel$ParIterableLike$SplitAt$$cbfAfter = cbfAfter;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class ScanNode.
        implements Serializable
    {

        public final String toString()
        {
            return "ScanNode";
        }

        public ScanNode apply(ScanTree left, ScanTree right)
        {
            return $outer. new ScanNode(left, right);
        }

        public Option unapply(ScanNode x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.left(), x$0.right())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.ScanNode();
        }

        private final ParIterableLike $outer;

        public ScanNode.()
        {
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                return;
            }
        }
    }

    public class ScanLeaf.
        implements Serializable
    {

        public final String toString()
        {
            return "ScanLeaf";
        }

        public ScanLeaf apply(IterableSplitter pit, Function2 op, int from, int len, Option prev, Object acc)
        {
            return $outer. new ScanLeaf(pit, op, from, len, prev, acc);
        }

        public Option unapply(ScanLeaf x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple6(x$0.pit(), x$0.op(), BoxesRunTime.boxToInteger(x$0.from()), BoxesRunTime.boxToInteger(x$0.len()), x$0.prev(), x$0.acc())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.ScanLeaf();
        }

        private final ParIterableLike $outer;

        public ScanLeaf.()
        {
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                return;
            }
        }
    }

    public interface Accessor
        extends StrictSplitterCheckTask
    {

        public abstract String scala$collection$parallel$ParIterableLike$Accessor$$super$toString();

        public abstract IterableSplitter pit();

        public abstract Accessor newSubtask(IterableSplitter iterablesplitter);

        public abstract boolean shouldSplitFurther();

        public abstract Seq split();

        public abstract void signalAbort();

        public abstract String toString();

        public abstract ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer();

        // Unreferenced inner class scala/collection/parallel/ParIterableLike$Accessor$$anonfun$split$1

/* anonymous class */
        public class .anonfun.split._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Accessor apply(IterableSplitter x$28)
            {
                return $outer.newSubtask(x$28);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((IterableSplitter)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Accessor $outer;

                public 
                {
                    if(Accessor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Accessor.this;
                        super();
                        return;
                    }
                }
        }

    }

    public class ToParMap
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(cbf.apply());
            for(; pit().hasNext(); result().$plus$eq(ev.apply(pit().next())));
        }

        public ToParMap newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$ToParMap$$$outer(). new ToParMap(cbf, p, ev);
        }

        public void merge(ToParMap that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ToParMap$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ToParMap$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ToParMap$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((ToParMap)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final CombinerFactory cbf;
        private final IterableSplitter pit;
        private final scala.Predef..less.colon.less ev;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public ToParMap(CombinerFactory cbf, IterableSplitter pit, scala.Predef..less.colon.less ev)
        {
            this.cbf = cbf;
            this.pit = pit;
            this.ev = ev;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public interface ScanTree
    {

        public abstract int beginsAt();

        public abstract void pushdown(Object obj);

        public abstract ScanLeaf leftmost();

        public abstract ScanLeaf rightmost();

        public abstract void print(int i);

        public abstract int print$default$1();

        public abstract ParIterableLike scala$collection$parallel$ParIterableLike$ScanTree$$$outer();
    }

    public class ScanNode
        implements ScanTree, scala.Product, Serializable
    {

        public int print$default$1()
        {
            return ScanTree.class.print.default._mth1(this);
        }

        public ScanTree left()
        {
            return left;
        }

        public ScanTree right()
        {
            return right;
        }

        public ScanLeaf leftmost()
        {
            return leftmost;
        }

        public ScanLeaf rightmost()
        {
            return rightmost;
        }

        public int beginsAt()
        {
            return left().beginsAt();
        }

        public void pushdown(Object v)
        {
            left().pushdown(v);
            right().pushdown(v);
        }

        public void print(int depth)
        {
            Predef$ predef$ = Predef$.MODULE$;
            Predef$.MODULE$.println((new StringBuilder()).append((new StringOps(" ")).$times(depth)).append("ScanNode, begins at ").append(BoxesRunTime.boxToInteger(beginsAt())).toString());
            left().print(depth + 1);
            right().print(depth + 1);
        }

        public ScanNode copy(ScanTree left, ScanTree right)
        {
            return scala$collection$parallel$ParIterableLike$ScanNode$$$outer(). new ScanNode(left, right);
        }

        public ScanTree copy$default$1()
        {
            return left();
        }

        public ScanTree copy$default$2()
        {
            return right();
        }

        public String productPrefix()
        {
            return "ScanNode";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            right();
              goto _L4
_L2:
            left();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof ScanNode;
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
            if((x$1 instanceof ScanNode) && ((ScanNode)x$1).scala$collection$parallel$ParIterableLike$ScanNode$$$outer() == scala$collection$parallel$ParIterableLike$ScanNode$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            ScanTree scantree;
            ScanNode scannode;
            ScanTree scantree2;
            scannode = (ScanNode)x$1;
            scantree2 = left();
            scantree2;
            scantree2;
            scantree = scannode.left();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(scantree == null) goto _L8; else goto _L7
_L6:
            scantree;
            equals();
            JVM INSTR ifeq 117;
               goto _L8 _L7
_L8:
            ScanTree scantree1;
            ScanTree scantree3 = right();
            scantree3;
            scantree3;
            scantree1 = scannode.right();
            JVM INSTR ifnonnull 96;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(scantree1 == null) goto _L11; else goto _L7
_L10:
            scantree1;
            equals();
            JVM INSTR ifeq 117;
               goto _L11 _L7
_L11:
            if(!scannode.canEqual(this)) goto _L7; else goto _L12
_L12:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L13
_L4:
            false;
_L13:
            return;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ScanNode$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ScanTree$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ScanNode$$$outer();
        }

        private final ScanTree left;
        private final ScanTree right;
        private final ScanLeaf leftmost;
        private final ScanLeaf rightmost;
        public final ParIterableLike $outer;

        public ScanNode(ScanTree left, ScanTree right)
        {
            this.left = left;
            this.right = right;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                ScanTree.class..init.(this);
                scala.Product.class.$init$(this);
                right.pushdown(left.rightmost().acc());
                right.leftmost().eq(new Some(left.rightmost()));
                leftmost = left.leftmost();
                rightmost = right.rightmost();
                return;
            }
        }
    }

    public class ScanLeaf
        implements ScanTree, scala.Product, Serializable
    {

        public int print$default$1()
        {
            return ScanTree.class.print.default._mth1(this);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Function2 op()
        {
            return op;
        }

        public int from()
        {
            return from;
        }

        public int len()
        {
            return len;
        }

        public Option prev()
        {
            return prev;
        }

        public void prev_$eq(Option x$1)
        {
            prev = x$1;
        }

        public Object acc()
        {
            return acc;
        }

        public void acc_$eq(Object x$1)
        {
            acc = x$1;
        }

        public int beginsAt()
        {
            return from();
        }

        public void pushdown(Object v)
        {
            acc_$eq(op().apply(v, acc()));
        }

        public ScanLeaf leftmost()
        {
            return this;
        }

        public ScanLeaf rightmost()
        {
            return this;
        }

        public void print(int depth)
        {
            Predef$ predef$ = Predef$.MODULE$;
            Predef$.MODULE$.println((new StringBuilder()).append((new StringOps(" ")).$times(depth)).append(this).toString());
        }

        public ScanLeaf copy(IterableSplitter pit, Function2 op, int from, int len, Option prev, Object acc)
        {
            return scala$collection$parallel$ParIterableLike$ScanLeaf$$$outer(). new ScanLeaf(pit, op, from, len, prev, acc);
        }

        public IterableSplitter copy$default$1()
        {
            return pit();
        }

        public Function2 copy$default$2()
        {
            return op();
        }

        public int copy$default$3()
        {
            return from();
        }

        public int copy$default$4()
        {
            return len();
        }

        public Option copy$default$5()
        {
            return prev();
        }

        public Object copy$default$6()
        {
            return acc();
        }

        public String productPrefix()
        {
            return "ScanLeaf";
        }

        public int productArity()
        {
            return 6;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 5: default 40
        //                       0 96
        //                       1 89
        //                       2 79
        //                       3 69
        //                       4 62
        //                       5 55;
               goto _L1 _L2 _L3 _L4 _L5 _L6 _L7
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L7:
            acc();
              goto _L8
_L6:
            prev();
              goto _L8
_L5:
            BoxesRunTime.boxToInteger(len());
              goto _L8
_L4:
            BoxesRunTime.boxToInteger(from());
              goto _L8
_L3:
            op();
              goto _L8
_L2:
            pit();
_L8:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof ScanLeaf;
        }

        public int hashCode()
        {
            return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(0xcafebabe, Statics.anyHash(pit())), Statics.anyHash(op())), from()), len()), Statics.anyHash(prev())), Statics.anyHash(acc())), 6);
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
            if((x$1 instanceof ScanLeaf) && ((ScanLeaf)x$1).scala$collection$parallel$ParIterableLike$ScanLeaf$$$outer() == scala$collection$parallel$ParIterableLike$ScanLeaf$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            IterableSplitter iterablesplitter;
            ScanLeaf scanleaf;
            IterableSplitter iterablesplitter1;
            scanleaf = (ScanLeaf)x$1;
            iterablesplitter1 = pit();
            iterablesplitter1;
            iterablesplitter1;
            iterablesplitter = scanleaf.pit();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(iterablesplitter == null) goto _L8; else goto _L7
_L6:
            iterablesplitter;
            equals();
            JVM INSTR ifeq 257;
               goto _L8 _L7
_L8:
            Function2 function2;
            Function2 function2_1 = op();
            function2_1;
            function2_1;
            function2 = scanleaf.op();
            JVM INSTR ifnonnull 96;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(function2 == null) goto _L11; else goto _L7
_L10:
            function2;
            equals();
            JVM INSTR ifeq 257;
               goto _L11 _L7
_L11:
            if(from() != scanleaf.from() || len() != scanleaf.len()) goto _L7; else goto _L12
_L12:
            Option option;
            Option option1 = prev();
            option1;
            option1;
            option = scanleaf.prev();
            JVM INSTR ifnonnull 152;
               goto _L13 _L14
_L13:
            JVM INSTR pop ;
            if(option == null) goto _L15; else goto _L7
_L14:
            option;
            equals();
            JVM INSTR ifeq 257;
               goto _L15 _L7
_L15:
            Object obj;
            Object obj1;
            Object obj2;
            obj2 = acc();
            obj1 = scanleaf.acc();
            obj = obj2;
            if((obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) || !scanleaf.canEqual(this)) goto _L7; else goto _L16
_L16:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L17
_L4:
            false;
_L17:
            return;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ScanLeaf$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ScanTree$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ScanLeaf$$$outer();
        }

        private final IterableSplitter pit;
        private final Function2 op;
        private final int from;
        private final int len;
        private Option prev;
        private Object acc;
        public final ParIterableLike $outer;

        public ScanLeaf(IterableSplitter pit, Function2 op, int from, int len, Option prev, Object acc)
        {
            this.pit = pit;
            this.op = op;
            this.from = from;
            this.len = len;
            this.prev = prev;
            this.acc = acc;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                ScanTree.class..init.(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public abstract class Composite
        implements NonDivisibleTask
    {

        public boolean shouldSplitFurther()
        {
            return NonDivisibleTask.class.shouldSplitFurther(this);
        }

        public Nothing$ split()
        {
            return NonDivisibleTask.class.split(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public StrictSplitterCheckTask ft()
        {
            return ft;
        }

        public StrictSplitterCheckTask st()
        {
            return st;
        }

        public abstract Object combineResults(Object obj, Object obj1);

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public void signalAbort()
        {
            ft().signalAbort();
            st().signalAbort();
        }

        public void mergeSubtasks()
        {
            ft().mergeThrowables(st());
            if(throwable() == null)
                result_$eq(combineResults(ft().result(), st().result()));
        }

        public boolean requiresStrictSplitters()
        {
            return ft().requiresStrictSplitters() || st().requiresStrictSplitters();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Composite$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$NonDivisibleTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Composite$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Composite$$$outer();
        }

        public volatile Seq split()
        {
            throw split();
        }

        private final StrictSplitterCheckTask ft;
        private final StrictSplitterCheckTask st;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Composite(StrictSplitterCheckTask ft, StrictSplitterCheckTask st)
        {
            this.ft = ft;
            this.st = st;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                NonDivisibleTask.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Aggregate
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public void leaf(Option prevr)
        {
            result_$eq(pit().foldLeft(z, seqop));
        }

        public Aggregate newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Aggregate$$$outer(). new Aggregate(z, seqop, combop, p);
        }

        public void merge(Aggregate that)
        {
            result_$eq(combop.apply(result(), that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Aggregate$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Aggregate$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Aggregate$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Aggregate)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        private final Object z;
        private final Function2 seqop;
        private final Function2 combop;
        private final IterableSplitter pit;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Aggregate(Object z, Function2 seqop, Function2 combop, IterableSplitter pit)
        {
            this.z = z;
            this.seqop = seqop;
            this.combop = combop;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class FilterNot
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().filterNot2combiner(pred, scala$collection$parallel$ParIterableLike$FilterNot$$$outer().reuse(prev, cbf.apply())));
        }

        public FilterNot newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$FilterNot$$$outer(). new FilterNot(pred, cbf, p);
        }

        public void merge(FilterNot that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$FilterNot$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$FilterNot$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$FilterNot$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((FilterNot)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 pred;
        private final CombinerFactory cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public FilterNot(Function1 pred, CombinerFactory cbf, IterableSplitter pit)
        {
            this.pred = pred;
            this.cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class Partition
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(pit().partition2combiners(pred, scala$collection$parallel$ParIterableLike$Partition$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._1()))))), cbfTrue.apply()), scala$collection$parallel$ParIterableLike$Partition$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._2()))))), cbfFalse.apply())));
        }

        public Partition newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$Partition$$$outer(). new Partition(pred, cbfTrue, cbfFalse, p);
        }

        public void merge(Partition that)
        {
            result_$eq(new Tuple2(((Combiner)result()._1()).combine((Combiner)that.result()._1()), ((Combiner)result()._2()).combine((Combiner)that.result()._2())));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Partition$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Partition$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$Partition$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Partition)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final Function1 pred;
        private final CombinerFactory cbfTrue;
        private final CombinerFactory cbfFalse;
        private final IterableSplitter pit;
        private volatile Tuple2 result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public Partition(Function1 pred, CombinerFactory cbfTrue, CombinerFactory cbfFalse, IterableSplitter pit)
        {
            this.pred = pred;
            this.cbfTrue = cbfTrue;
            this.cbfFalse = cbfFalse;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class TakeWhile
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Tuple2 result()
        {
            return result;
        }

        public void result_$eq(Tuple2 x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(scala$collection$parallel$ParIterableLike$TakeWhile$$pos < pit().indexFlag())
            {
                result_$eq(pit().takeWhile2combiner(scala$collection$parallel$ParIterableLike$TakeWhile$$pred, scala$collection$parallel$ParIterableLike$TakeWhile$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._1()))))), scala$collection$parallel$ParIterableLike$TakeWhile$$cbf.apply())));
                if(!result()._2$mcZ$sp())
                    pit().setIndexFlagIfLesser(scala$collection$parallel$ParIterableLike$TakeWhile$$pos);
            } else
            {
                result_$eq(new Tuple2(scala$collection$parallel$ParIterableLike$TakeWhile$$$outer().reuse(((Option) (prev.isEmpty() ? ((Option) (None$.MODULE$)) : ((Option) (new Some((Combiner)((Tuple2)prev.get())._1()))))), scala$collection$parallel$ParIterableLike$TakeWhile$$cbf.apply()), BoxesRunTime.boxToBoolean(false)));
            }
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            throw new UnsupportedOperationException();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$50, IterableSplitter x$51)
                {
                    return x$50 + x$51.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$5)
                {
                    boolean flag;
                    if(check$ifrefutable$5 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).map(new Serializable() {

                public final TakeWhile apply(Tuple2 x$52)
                {
                    if(x$52 != null)
                        return $outer.outer(). new TakeWhile($outer.pos + x$52._2$mcI$sp(), $outer.pred, $outer.cbf, (IterableSplitter)x$52._1());
                    else
                        throw new MatchError(x$52);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final TakeWhile $outer;

                public 
                {
                    if(TakeWhile.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = TakeWhile.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(TakeWhile that)
        {
            if(result()._2$mcZ$sp())
                result_$eq(new Tuple2(((Combiner)result()._1()).combine((Combiner)that.result()._1()), BoxesRunTime.boxToBoolean(that.result()._2$mcZ$sp())));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$TakeWhile$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$TakeWhile$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$TakeWhile$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((TakeWhile)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Tuple2)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        public final int scala$collection$parallel$ParIterableLike$TakeWhile$$pos;
        public final Function1 scala$collection$parallel$ParIterableLike$TakeWhile$$pred;
        public final CombinerFactory scala$collection$parallel$ParIterableLike$TakeWhile$$cbf;
        private final IterableSplitter pit;
        private volatile Tuple2 result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public TakeWhile(int pos, Function1 pred, CombinerFactory cbf, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$TakeWhile$$pos = pos;
            scala$collection$parallel$ParIterableLike$TakeWhile$$pred = pred;
            scala$collection$parallel$ParIterableLike$TakeWhile$$cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public interface BuilderOps
    {
        public interface Otherwise
        {

            public abstract void otherwise(Function0 function0, ClassTag classtag);
        }


        public abstract Otherwise ifIs(Function1 function1);

        public abstract boolean isCombiner();

        public abstract Combiner asCombiner();

        public abstract ParIterableLike scala$collection$parallel$ParIterableLike$BuilderOps$$$outer();
    }

    public interface Transformer
        extends Accessor
    {
    }

    public class CopyToArray
        implements Accessor
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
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
            pit().copyToArray(scala$collection$parallel$ParIterableLike$CopyToArray$$array, scala$collection$parallel$ParIterableLike$CopyToArray$$from, scala$collection$parallel$ParIterableLike$CopyToArray$$len);
        }

        public Nothing$ newSubtask(IterableSplitter p)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(0), new Serializable() {

                public final int apply(int x$60, IterableSplitter x$61)
                {
                    return x$60 + x$61.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$7)
                {
                    boolean flag;
                    if(check$ifrefutable$7 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).withFilter(new Serializable() {

                public final boolean apply(Tuple2 x$62)
                {
                    if(x$62 != null)
                        return x$62._2$mcI$sp() < $outer.len;
                    else
                        throw new MatchError(x$62);
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;
                private final CopyToArray $outer;

                public 
                {
                    if(CopyToArray.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CopyToArray.this;
                        super();
                        return;
                    }
                }
            }
).map(new Serializable() {

                public final CopyToArray apply(Tuple2 x$63)
                {
                    if(x$63 != null)
                    {
                        int i = ((IterableSplitter)x$63._1()).remaining();
                        Predef$ predef$ = Predef$.MODULE$;
                        int plen = RichInt$.MODULE$.min$extension(i, $outer.len - x$63._2$mcI$sp());
                        return $outer.outer(). new CopyToArray($outer.from + x$63._2$mcI$sp(), plen, $outer.array, (IterableSplitter)x$63._1());
                    } else
                    {
                        throw new MatchError(x$63);
                    }
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final CopyToArray $outer;

                public 
                {
                    if(CopyToArray.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CopyToArray.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$CopyToArray$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$CopyToArray$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$CopyToArray$$$outer();
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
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

        public final int scala$collection$parallel$ParIterableLike$CopyToArray$$from;
        public final int scala$collection$parallel$ParIterableLike$CopyToArray$$len;
        public final Object scala$collection$parallel$ParIterableLike$CopyToArray$$array;
        private final IterableSplitter pit;
        private volatile BoxedUnit result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public CopyToArray(int from, int len, Object array, IterableSplitter pit)
        {
            scala$collection$parallel$ParIterableLike$CopyToArray$$from = from;
            scala$collection$parallel$ParIterableLike$CopyToArray$$len = len;
            scala$collection$parallel$ParIterableLike$CopyToArray$$array = array;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = BoxedUnit.UNIT;
                return;
            }
        }
    }

    public interface NonDivisible
        extends NonDivisibleTask
    {
    }

    public abstract class SeqComposite extends Composite
    {

        public void leaf(Option prevr)
        {
            scala$collection$parallel$ParIterableLike$SeqComposite$$$outer().tasksupport().executeAndWaitResult(ft());
            scala$collection$parallel$ParIterableLike$SeqComposite$$$outer().tasksupport().executeAndWaitResult(st());
            mergeSubtasks();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$SeqComposite$$$outer()
        {
            return $outer;
        }

        public SeqComposite(StrictSplitterCheckTask f, StrictSplitterCheckTask s)
        {
            super(f, s);
        }
    }

    public abstract class ParComposite extends Composite
    {

        public void leaf(Option prevr)
        {
            Function0 ftfuture = scala$collection$parallel$ParIterableLike$ParComposite$$$outer().tasksupport().execute(ft());
            scala$collection$parallel$ParIterableLike$ParComposite$$$outer().tasksupport().executeAndWaitResult(st());
            ftfuture.apply();
            mergeSubtasks();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ParComposite$$$outer()
        {
            return $outer;
        }

        public ParComposite(StrictSplitterCheckTask f, StrictSplitterCheckTask s)
        {
            super(f, s);
        }
    }

    public class FromScanTree
        implements StrictSplitterCheckTask
    {

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            Task.class.signalAbort(this);
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            Combiner cb = scala$collection$parallel$ParIterableLike$FromScanTree$$$outer().reuse(prev, cbf.apply());
            iterate(tree, cb);
            result_$eq(cb);
        }

        private void iterate(ScanTree tree, Combiner cb)
        {
            ScanLeaf scanleaf;
            boolean flag;
            do
            {
                flag = false;
                scanleaf = null;
                if(!(tree instanceof ScanNode))
                    break;
                ScanNode scannode = (ScanNode)tree;
                iterate(scannode.left(), cb);
                tree = scannode.right();
            } while(true);
            if(tree instanceof ScanLeaf)
            {
                flag = true;
                if((scanleaf = (ScanLeaf)tree).prev() instanceof Some)
                {
                    Some some = (Some)scanleaf.prev();
                    scanleaf.pit().scanToCombiner(scanleaf.len(), ((ScanLeaf)some.x()).acc(), op, cb);
                    break MISSING_BLOCK_LABEL_178;
                }
            }
            if(!flag)
                break MISSING_BLOCK_LABEL_179;
            None$.MODULE$;
            Option option;
            option = scanleaf.prev();
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_134;
            JVM INSTR pop ;
            if(option != null)
                break MISSING_BLOCK_LABEL_179;
            break MISSING_BLOCK_LABEL_142;
            option;
            equals();
            JVM INSTR ifeq 179;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_142;
_L2:
            break MISSING_BLOCK_LABEL_179;
            cb.$plus$eq(z);
            scanleaf.pit().scanToCombiner(scanleaf.len(), z, op, cb);
            return;
            throw new MatchError(tree);
        }

        public Seq split()
        {
            ScanTree scantree = tree;
            if(scantree instanceof ScanNode)
            {
                ScanNode scannode = (ScanNode)scantree;
                return (Seq)Seq$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new FromScanTree[] {
                    scala$collection$parallel$ParIterableLike$FromScanTree$$$outer(). new FromScanTree(scannode.left(), z, op, cbf), scala$collection$parallel$ParIterableLike$FromScanTree$$$outer(). new FromScanTree(scannode.right(), z, op, cbf)
                })));
            } else
            {
                throw package$.MODULE$.unsupportedop("Cannot be split further");
            }
        }

        public boolean shouldSplitFurther()
        {
            ScanTree scantree;
label0:
            {
                scantree = tree;
                boolean flag;
                if(scantree instanceof ScanNode)
                {
                    flag = true;
                } else
                {
                    if(!(scantree instanceof ScanLeaf))
                        break label0;
                    flag = false;
                }
                return flag;
            }
            throw new MatchError(scantree);
        }

        public void merge(FromScanTree that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$FromScanTree$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$FromScanTree$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((FromScanTree)that);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final ScanTree tree;
        private final Object z;
        private final Function2 op;
        private final CombinerFactory cbf;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public FromScanTree(ScanTree tree, Object z, Function2 op, CombinerFactory cbf)
        {
            this.tree = tree;
            this.z = z;
            this.op = op;
            this.cbf = cbf;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public interface SignallingOps
    {

        public abstract DelegatedSignalling assign(Signalling signalling);
    }

    public abstract class ResultMapping
        implements NonDivisibleTask
    {

        public boolean shouldSplitFurther()
        {
            return NonDivisibleTask.class.shouldSplitFurther(this);
        }

        public Nothing$ split()
        {
            return NonDivisibleTask.class.split(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public StrictSplitterCheckTask inner()
        {
            return inner;
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public abstract Object map(Object obj);

        public void leaf(Option prevr)
        {
            Object initialResult = scala$collection$parallel$ParIterableLike$ResultMapping$$$outer().tasksupport().executeAndWaitResult(inner());
            result_$eq(map(initialResult));
        }

        public void signalAbort()
        {
            inner().signalAbort();
        }

        public boolean requiresStrictSplitters()
        {
            return inner().requiresStrictSplitters();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ResultMapping$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$NonDivisibleTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ResultMapping$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ResultMapping$$$outer();
        }

        public volatile Seq split()
        {
            throw split();
        }

        private final StrictSplitterCheckTask inner;
        private volatile Object result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public ResultMapping(StrictSplitterCheckTask inner)
        {
            this.inner = inner;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                NonDivisibleTask.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public class CreateScanTree
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public ScanTree result()
        {
            return result;
        }

        public void result_$eq(ScanTree x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            if(pit().remaining() > 0)
            {
                ArrayBuffer trees = (ArrayBuffer)ArrayBuffer$.MODULE$.apply(Nil$.MODULE$);
                int i = from;
                int until = from + len;
                int blocksize = scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer().scanBlockSize();
                for(; i < until; i += blocksize)
                    trees.$plus$eq(scanBlock(i, scala.math.package$.MODULE$.min(blocksize, pit().remaining())));

                result_$eq(mergeTrees(trees, 0, trees.length()));
            } else
            {
                result_$eq(((ScanTree) (null)));
            }
        }

        private ScanTree scanBlock(int from, int len)
        {
            IterableSplitter pitdup = pit().dup();
            return scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer(). new ScanLeaf(pitdup, scala$collection$parallel$ParIterableLike$CreateScanTree$$op, from, len, None$.MODULE$, pit().reduceLeft(len, scala$collection$parallel$ParIterableLike$CreateScanTree$$op));
        }

        private ScanTree mergeTrees(ArrayBuffer trees, int from, int howmany)
        {
            int half;
            return ((ScanTree) (howmany <= 1 ? (ScanTree)trees.apply(from) : scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer(). new ScanNode(mergeTrees(trees, from, half = howmany / 2), mergeTrees(trees, from + half, howmany - half))));
        }

        public Nothing$ newSubtask(IterableSplitter pit)
        {
            return package$.MODULE$.unsupported();
        }

        public Seq split()
        {
            Seq pits = pit().splitWithSignalling();
            return (Seq)((TraversableLike)pits.zip((GenIterable)pits.scanLeft(BoxesRunTime.boxToInteger(from), new Serializable() {

                public final int apply(int x$64, IterableSplitter x$65)
                {
                    return x$64 + x$65.remaining();
                }

                public final volatile Object apply(Object v1, Object v2)
                {
                    return BoxesRunTime.boxToInteger(apply(BoxesRunTime.unboxToInt(v1), (IterableSplitter)v2));
                }

                public static final long serialVersionUID = 0L;

            }
, Seq$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom())).withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$8)
                {
                    boolean flag;
                    if(check$ifrefutable$8 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).map(new Serializable() {

                public final CreateScanTree apply(Tuple2 x$66)
                {
                    if(x$66 != null)
                        return $outer.outer(). new CreateScanTree(x$66._2$mcI$sp(), ((IterableSplitter)x$66._1()).remaining(), $outer.z, $outer.op, (IterableSplitter)x$66._1());
                    else
                        throw new MatchError(x$66);
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((Tuple2)v1);
                }

                public static final long serialVersionUID = 0L;
                private final CreateScanTree $outer;

                public 
                {
                    if(CreateScanTree.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = CreateScanTree.this;
                        super();
                        return;
                    }
                }
            }
, Seq$.MODULE$.canBuildFrom());
        }

        public void merge(CreateScanTree that)
        {
            if(result() == null)
                result_$eq(that.result());
            else
            if(that.result() != null)
                result_$eq(scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer(). new ScanNode(result(), that.result()));
        }

        public boolean requiresStrictSplitters()
        {
            return true;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$CreateScanTree$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((CreateScanTree)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            throw newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((ScanTree)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final int from;
        private final int len;
        public final Object scala$collection$parallel$ParIterableLike$CreateScanTree$$z;
        public final Function2 scala$collection$parallel$ParIterableLike$CreateScanTree$$op;
        private final IterableSplitter pit;
        private volatile ScanTree result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public CreateScanTree(int from, int len, Object z, Function2 op, IterableSplitter pit)
        {
            this.from = from;
            this.len = len;
            scala$collection$parallel$ParIterableLike$CreateScanTree$$z = z;
            scala$collection$parallel$ParIterableLike$CreateScanTree$$op = op;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public abstract class ScanTree.class
    {

        public static int print$default$1(ScanTree $this)
        {
            return 0;
        }

        public static void $init$(ScanTree scantree)
        {
        }
    }

    public abstract class Accessor.class
    {

        public static boolean shouldSplitFurther(Accessor $this)
        {
            return $this.pit().shouldSplitFurther($this.outer().repr(), $this.outer().tasksupport().parallelismLevel());
        }

        public static Seq split(Accessor $this)
        {
            return (Seq)$this.pit().splitWithSignalling().map($this. new Serializable()         public class .anonfun.split._cls1 extends AbstractFunction1
            implements Serializable
        {

            public final Accessor apply(IterableSplitter x$28)
            {
                return $outer.newSubtask(x$28);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((IterableSplitter)v1);
            }

            public static final long serialVersionUID = 0L;
            private final Accessor $outer;

                public 
                {
                    if(Accessor.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Accessor.this;
                        super();
                        return;
                    }
                }
        }
, Seq$.MODULE$.canBuildFrom());
        }

        public static void signalAbort(Accessor $this)
        {
            $this.pit().abort();
        }

        public static String toString(Accessor $this)
        {
            return (new StringBuilder()).append($this.getClass().getSimpleName()).append("(").append($this.pit().toString()).append(")(").append($this.result()).append(")(supername: ").append($this.toString()).append(")").toString();
        }

        public static void $init$(Accessor accessor)
        {
        }
    }

    public class ToParCollection
        implements Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return Accessor.class.split(this);
        }

        public void signalAbort()
        {
            Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public IterableSplitter pit()
        {
            return pit;
        }

        public Combiner result()
        {
            return result;
        }

        public void result_$eq(Combiner x$1)
        {
            result = x$1;
        }

        public void leaf(Option prev)
        {
            result_$eq(cbf.apply());
            for(; pit().hasNext(); result().$plus$eq(pit().next()));
        }

        public ToParCollection newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParIterableLike$ToParCollection$$$outer(). new ToParCollection(cbf, p);
        }

        public void merge(ToParCollection that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$ToParCollection$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ToParCollection$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParIterableLike$ToParCollection$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((ToParCollection)that);
        }

        public volatile Accessor newSubtask(IterableSplitter p)
        {
            return newSubtask(p);
        }

        public volatile void result_$eq(Object x$1)
        {
            result_$eq((Combiner)x$1);
        }

        public volatile Object result()
        {
            return result();
        }

        private final CombinerFactory cbf;
        private final IterableSplitter pit;
        private volatile Combiner result;
        public final ParIterableLike $outer;
        private volatile Throwable throwable;

        public ToParCollection(CombinerFactory cbf, IterableSplitter pit)
        {
            this.cbf = cbf;
            this.pit = pit;
            if(ParIterableLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParIterableLike.this;
                super();
                Task.class.$init$(this);
                StrictSplitterCheckTask.class..init.(this);
                Accessor.class..init.(this);
                result = null;
                return;
            }
        }
    }

    public interface NonDivisibleTask
        extends StrictSplitterCheckTask
    {

        public abstract boolean shouldSplitFurther();

        public abstract Nothing$ split();

        public abstract ParIterableLike scala$collection$parallel$ParIterableLike$NonDivisibleTask$$$outer();
    }

    public abstract class BuilderOps.class
    {

        public static void $init$(BuilderOps builderops)
        {
        }
    }

    public abstract class NonDivisibleTask.class
    {

        public static boolean shouldSplitFurther(NonDivisibleTask $this)
        {
            return false;
        }

        public static Nothing$ split(NonDivisibleTask $this)
        {
            throw new UnsupportedOperationException("Does not split.");
        }

        public static void $init$(NonDivisibleTask nondivisibletask)
        {
        }
    }

    public interface StrictSplitterCheckTask
        extends Task
    {

        public abstract boolean requiresStrictSplitters();

        public abstract ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer();
    }

    public abstract class StrictSplitterCheckTask.class
    {

        public static boolean requiresStrictSplitters(StrictSplitterCheckTask $this)
        {
            return false;
        }

        public static void $init$(StrictSplitterCheckTask $this)
        {
            if($this.requiresStrictSplitters() && !$this.outer().isStrictSplitterCollection())
                throw new UnsupportedOperationException("This collection does not provide strict splitters.");
            else
                return;
        }
    }


    public abstract TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport();

    public abstract void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport tasksupport1);

    public abstract void initTaskSupport();

    public abstract TaskSupport tasksupport();

    public abstract void tasksupport_$eq(TaskSupport tasksupport1);

    public abstract Iterable seq();

    public abstract ParIterable repr();

    public abstract boolean isTraversableAgain();

    public abstract boolean hasDefiniteSize();

    public abstract boolean isEmpty();

    public abstract boolean nonEmpty();

    public abstract Object head();

    public abstract Option headOption();

    public abstract ParIterable tail();

    public abstract Object last();

    public abstract Option lastOption();

    public abstract ParIterable init();

    public abstract IterableSplitter splitter();

    public abstract Splitter iterator();

    public abstract ParIterable par();

    public abstract boolean isStrictSplitterCollection();

    public abstract Combiner reuse(Option option, Combiner combiner);

    public abstract TaskOps task2ops(StrictSplitterCheckTask strictsplitterchecktask);

    public abstract NonDivisible wrap(Function0 function0);

    public abstract SignallingOps delegatedSignalling2ops(DelegatedSignalling delegatedsignalling);

    public abstract BuilderOps builder2ops(Builder builder);

    public abstract CanBuildFrom bf2seq(CanBuildFrom canbuildfrom);

    public abstract ParIterable sequentially(Function1 function1);

    public abstract String mkString(String s, String s1, String s2);

    public abstract String mkString(String s);

    public abstract String mkString();

    public abstract String toString();

    public abstract boolean canEqual(Object obj);

    public abstract Object reduce(Function2 function2);

    public abstract Option reduceOption(Function2 function2);

    public abstract Object fold(Object obj, Function2 function2);

    public abstract Object aggregate(Object obj, Function2 function2, Function2 function2_1);

    public abstract Object foldLeft(Object obj, Function2 function2);

    public abstract Object foldRight(Object obj, Function2 function2);

    public abstract Object reduceLeft(Function2 function2);

    public abstract Object reduceRight(Function2 function2);

    public abstract Option reduceLeftOption(Function2 function2);

    public abstract Option reduceRightOption(Function2 function2);

    public abstract void foreach(Function1 function1);

    public abstract int count(Function1 function1);

    public abstract Object sum(Numeric numeric);

    public abstract Object product(Numeric numeric);

    public abstract Object min(Ordering ordering);

    public abstract Object max(Ordering ordering);

    public abstract Object maxBy(Function1 function1, Ordering ordering);

    public abstract Object minBy(Function1 function1, Ordering ordering);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract boolean forall(Function1 function1);

    public abstract boolean exists(Function1 function1);

    public abstract Option find(Function1 function1);

    public abstract CombinerFactory combinerFactory();

    public abstract CombinerFactory combinerFactory(Function0 function0);

    public abstract ParIterable filter(Function1 function1);

    public abstract ParIterable filterNot(Function1 function1);

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract Tuple2 partition(Function1 function1);

    public abstract ParMap groupBy(Function1 function1);

    public abstract ParIterable take(int i);

    public abstract ParIterable drop(int i);

    public abstract ParIterable slice(int i, int j);

    public abstract Tuple2 splitAt(int i);

    public abstract Object scan(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract ParIterable takeWhile(Function1 function1);

    public abstract Tuple2 span(Function1 function1);

    public abstract ParIterable dropWhile(Function1 function1);

    public abstract void copyToArray(Object obj);

    public abstract void copyToArray(Object obj, int i);

    public abstract void copyToArray(Object obj, int i, int j);

    public abstract boolean sameElements(GenIterable geniterable);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract Object zipAll(GenIterable geniterable, Object obj, Object obj1, CanBuildFrom canbuildfrom);

    public abstract Object toParCollection(Function0 function0);

    public abstract Object toParMap(Function0 function0, scala.Predef..less.colon.less less1);

    public abstract ParIterableView view();

    public abstract Object toArray(ClassTag classtag);

    public abstract List toList();

    public abstract IndexedSeq toIndexedSeq();

    public abstract Stream toStream();

    public abstract Iterator toIterator();

    public abstract Buffer toBuffer();

    public abstract GenTraversable toTraversable();

    public abstract ParIterable toIterable();

    public abstract ParSeq toSeq();

    public abstract ParSet toSet();

    public abstract ParMap toMap(scala.Predef..less.colon.less less1);

    public abstract Vector toVector();

    public abstract Object to(CanBuildFrom canbuildfrom);

    public abstract int scanBlockSize();

    public abstract ScanNode. ScanNode();

    public abstract ScanLeaf. ScanLeaf();

    public abstract Object $div$colon(Object obj, Function2 function2);

    public abstract Object $colon$bslash(Object obj, Function2 function2);

    public abstract String debugInformation();

    public abstract Seq brokenInvariants();

    public abstract ArrayBuffer debugBuffer();

    public abstract void debugclear();

    public abstract ArrayBuffer debuglog(String s);

    public abstract void printDebugBuffer();

    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$5

/* anonymous class */
    public class .anon._cls5
        implements NonDivisible
    {

        public boolean shouldSplitFurther()
        {
            return NonDivisibleTask.class.shouldSplitFurther(this);
        }

        public Nothing$ split()
        {
            return NonDivisibleTask.class.split(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            Task.class.signalAbort(this);
        }

        public void leaf(Option prevr)
        {
            result_$eq(body$1.apply());
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$NonDivisibleTask$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return $outer;
        }

        public volatile Seq split()
        {
            throw split();
        }

        private volatile Object result;
        private final ParIterableLike $outer;
        private final Function0 body$1;
        private volatile Throwable throwable;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.body$1 = body$1;
                    super();
                    Task.class.$init$(this);
                    StrictSplitterCheckTask.class..init.(this);
                    NonDivisibleTask.class..init.(this);
                    result = null;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$9

/* anonymous class */
    public class .anon._cls9 extends DefaultSignalling
    {

    }


    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$6

/* anonymous class */
    public class .anon._cls6 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$7

/* anonymous class */
    public class .anon._cls7 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$8

/* anonymous class */
    public class .anon._cls8 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/parallel/ParIterableLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements ParIterableView
    {
            private class class
            {

                public static void initTaskSupport(ParIterableLike $this)
                {
                    $this.scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(package$.MODULE$.defaultTaskSupport());
                }

                public static TaskSupport tasksupport(ParIterableLike $this)
                {
                    TaskSupport ts = $this.scala$collection$parallel$ParIterableLike$$_tasksupport();
                    if(ts != null) goto _L2; else goto _L1
_L1:
                    $this.scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(package$.MODULE$.defaultTaskSupport());
                    package$.MODULE$.defaultTaskSupport();
                      goto _L3
_L2:
                    ts;
_L3:
                    return;
                }

                public static void tasksupport_$eq(ParIterableLike $this, TaskSupport ts)
                {
                    $this.scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(ts);
                }

                public static ParIterable repr(ParIterableLike $this)
                {
                    return (ParIterable)$this;
                }

                public static final boolean isTraversableAgain(ParIterableLike $this)
                {
                    return true;
                }

                public static boolean hasDefiniteSize(ParIterableLike $this)
                {
                    return true;
                }

                public static boolean isEmpty(ParIterableLike $this)
                {
                    return $this.size() == 0;
                }

                public static boolean nonEmpty(ParIterableLike $this)
                {
                    return $this.size() != 0;
                }

                public static Object head(ParIterableLike $this)
                {
                    return $this.iterator().next();
                }

                public static Option headOption(ParIterableLike $this)
                {
                    return ((Option) ($this.nonEmpty() ? new Some($this.head()) : None$.MODULE$));
                }

                public static ParIterable tail(ParIterableLike $this)
                {
                    return $this.drop(1);
                }

                public static Object last(ParIterableLike $this)
                {
                    ObjectRef lst = new ObjectRef($this.head());
                    $this.seq().foreach($this. new Serializable(lst) {

                        public final void apply(Object x)
                        {
                            lst$1.elem = x;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply(v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ObjectRef lst$1;

            public 
            {
                this.lst$1 = lst$1;
                super();
            }
                    }
);
                    return lst.elem;
                }

                public static Option lastOption(ParIterableLike $this)
                {
                    return ((Option) ($this.nonEmpty() ? new Some($this.last()) : None$.MODULE$));
                }

                public static ParIterable init(ParIterableLike $this)
                {
                    return $this.take($this.size() - 1);
                }

                public static Splitter iterator(ParIterableLike $this)
                {
                    return $this.splitter();
                }

                public static ParIterable par(ParIterableLike $this)
                {
                    return $this.repr();
                }

                public static boolean isStrictSplitterCollection(ParIterableLike $this)
                {
                    return true;
                }

                public static Combiner reuse(ParIterableLike $this, Option oldc, Combiner newc)
                {
                    return newc;
                }

                public static TaskOps task2ops(ParIterableLike $this, StrictSplitterCheckTask tsk)
                {
                    return $this. new TaskOps(tsk) {

                        public ResultMapping mapResult(Function1 mapping)
                        {
                            return new ResultMapping(mapping) {

                                public Object map(Object r)
                                {
                                    return mapping$1.apply(r);
                                }

                                private final Function1 mapping$1;

                    public 
                    {
                        this.mapping$1 = mapping$1;
                        outer(). super(_fld1);
                    }
                            }
;
                        }

                        public SeqComposite compose(StrictSplitterCheckTask t2, Function2 resCombiner)
                        {
                            return new SeqComposite(t2, resCombiner) {

                                public Object combineResults(Object fr, Object sr)
                                {
                                    return resCombiner$1.apply(fr, sr);
                                }

                                private final Function2 resCombiner$1;

                    public 
                    {
                        this.resCombiner$1 = resCombiner$1;
                        outer(). super(_fld1, t2$1);
                    }
                            }
;
                        }

                        public ParComposite parallel(StrictSplitterCheckTask t2, Function2 resCombiner)
                        {
                            return new ParComposite(t2, resCombiner) {

                                public Object combineResults(Object fr, Object sr)
                                {
                                    return resCombiner$2.apply(fr, sr);
                                }

                                private final Function2 resCombiner$2;

                    public 
                    {
                        this.resCombiner$2 = resCombiner$2;
                        outer(). super(_fld1, t2$2);
                    }
                            }
;
                        }

                        public ParIterableLike scala$collection$parallel$ParIterableLike$$anon$$$outer()
                        {
                            return $outer;
                        }

                        private final ParIterableLike $outer;
                        public final StrictSplitterCheckTask tsk$1;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.tsk$1 = tsk$1;
                    super();
                    return;
                }
            }
                    }
;
                }

                public static NonDivisible wrap(ParIterableLike $this, Function0 body)
                {
                    return $this. new NonDivisible(body)     public class .anon._cls5
        implements NonDivisible
    {

        public boolean shouldSplitFurther()
        {
            return NonDivisibleTask.class.shouldSplitFurther(this);
        }

        public Nothing$ split()
        {
            return NonDivisibleTask.class.split(this);
        }

        public boolean requiresStrictSplitters()
        {
            return StrictSplitterCheckTask.class.requiresStrictSplitters(this);
        }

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
            return Task.class.repr(this);
        }

        public void merge(Object that)
        {
            Task.class.merge(this, that);
        }

        public void forwardThrowable()
        {
            Task.class.forwardThrowable(this);
        }

        public void tryLeaf(Option lastres)
        {
            Task.class.tryLeaf(this, lastres);
        }

        public void tryMerge(Object t)
        {
            Task.class.tryMerge(this, t);
        }

        public void mergeThrowables(Task that)
        {
            Task.class.mergeThrowables(this, that);
        }

        public void signalAbort()
        {
            Task.class.signalAbort(this);
        }

        public void leaf(Option prevr)
        {
            result_$eq(body$1.apply());
        }

        public Object result()
        {
            return result;
        }

        public void result_$eq(Object x$1)
        {
            result = x$1;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$NonDivisibleTask$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return $outer;
        }

        public volatile Seq split()
        {
            throw split();
        }

        private volatile Object result;
        private final ParIterableLike $outer;
        private final Function0 body$1;
        private volatile Throwable throwable;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.body$1 = body$1;
                    super();
                    Task.class.$init$(this);
                    StrictSplitterCheckTask.class..init.(this);
                    NonDivisibleTask.class..init.(this);
                    result = null;
                    return;
                }
            }
    }
;
                }

                public static SignallingOps delegatedSignalling2ops(ParIterableLike $this, DelegatedSignalling it)
                {
                    return $this. new SignallingOps(it) {

                        public DelegatedSignalling assign(Signalling cntx)
                        {
                            it$1.signalDelegate_$eq(cntx);
                            return it$1;
                        }

                        private final DelegatedSignalling it$1;

            public 
            {
                this.it$1 = it$1;
                super();
            }
                    }
;
                }

                public static BuilderOps builder2ops(ParIterableLike $this, Builder cb)
                {
                    return $this. new BuilderOps(cb) {

                        public BuilderOps.Otherwise ifIs(Function1 isbody)
                        {
                            return new BuilderOps.Otherwise(isbody) {

                                public void otherwise(Function0 notbody, ClassTag t)
                                {
                                    Class class1;
                                    Class class2 = $outer._fld2.getClass();
                                    class2;
                                    class2;
                                    class1 = t.runtimeClass();
                                    JVM INSTR ifnonnull 29;
                                       goto _L1 _L2
_L1:
                                    break MISSING_BLOCK_LABEL_21;
_L2:
                                    break MISSING_BLOCK_LABEL_29;
                                    JVM INSTR pop ;
                                    if(class1 != null)
                                        break MISSING_BLOCK_LABEL_56;
                                    break MISSING_BLOCK_LABEL_36;
                                    class1;
                                    equals();
                                    JVM INSTR ifeq 56;
                                       goto _L3 _L4
_L3:
                                    break MISSING_BLOCK_LABEL_36;
_L4:
                                    break MISSING_BLOCK_LABEL_56;
                                    isbody$1.apply($outer._fld2);
                                    break MISSING_BLOCK_LABEL_62;
                                    notbody.apply$mcV$sp();
                                }

                                private final .anon._cls14 $outer;
                                private final Function1 isbody$1;

                    public 
                    {
                        if(.anon._cls14.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls14.this;
                            this.isbody$1 = isbody$1;
                            super();
                            return;
                        }
                    }
                            }
;
                        }

                        public boolean isCombiner()
                        {
                            return cb$2 instanceof Combiner;
                        }

                        public Combiner asCombiner()
                        {
                            return (Combiner)cb$2;
                        }

                        public ParIterableLike scala$collection$parallel$ParIterableLike$BuilderOps$$$outer()
                        {
                            return $outer;
                        }

                        private final ParIterableLike $outer;
                        public final Builder cb$2;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.cb$2 = cb$2;
                    super();
                    BuilderOps.class..init.(this);
                    return;
                }
            }
                    }
;
                }

                public static CanBuildFrom bf2seq(ParIterableLike $this, CanBuildFrom bf)
                {
                    return $this. new CanBuildFrom(bf) {

                        public Builder apply(Iterable from)
                        {
                            return bf$1.apply((ParIterable)from.par());
                        }

                        public Builder apply()
                        {
                            return bf$1.apply();
                        }

                        public volatile Builder apply(Object from)
                        {
                            return apply((Iterable)from);
                        }

                        private final CanBuildFrom bf$1;

            public 
            {
                this.bf$1 = bf$1;
                super();
            }
                    }
;
                }

                public static ParIterable sequentially(ParIterableLike $this, Function1 b)
                {
                    return (ParIterable)((Parallelizable)b.apply($this.seq())).par();
                }

                public static String mkString(ParIterableLike $this, String start, String sep, String end)
                {
                    return $this.seq().mkString(start, sep, end);
                }

                public static String mkString(ParIterableLike $this, String sep)
                {
                    return $this.seq().mkString("", sep, "");
                }

                public static String mkString(ParIterableLike $this)
                {
                    return $this.seq().mkString("");
                }

                public static String toString(ParIterableLike $this)
                {
                    return $this.seq().mkString((new StringBuilder()).append($this.stringPrefix()).append("(").toString(), ", ", ")");
                }

                public static boolean canEqual(ParIterableLike $this, Object other)
                {
                    return true;
                }

                public static Object reduce(ParIterableLike $this, Function2 op)
                {
                    return $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Reduce(op, $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Option x$1)
                        {
                            return x$1.get();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Option)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Option reduceOption(ParIterableLike $this, Function2 op)
                {
                    return ((Option) ($this.isEmpty() ? None$.MODULE$ : new Some($this.reduce(op))));
                }

                public static Object fold(ParIterableLike $this, Object z, Function2 op)
                {
                    return $this.tasksupport().executeAndWaitResult($this. new Fold(z, op, $this.splitter()));
                }

                public static Object aggregate(ParIterableLike $this, Object z, Function2 seqop, Function2 combop)
                {
                    return $this.tasksupport().executeAndWaitResult($this. new Aggregate(z, seqop, combop, $this.splitter()));
                }

                public static Object foldLeft(ParIterableLike $this, Object z, Function2 op)
                {
                    return $this.seq().foldLeft(z, op);
                }

                public static Object foldRight(ParIterableLike $this, Object z, Function2 op)
                {
                    return $this.seq().foldRight(z, op);
                }

                public static Object reduceLeft(ParIterableLike $this, Function2 op)
                {
                    return $this.seq().reduceLeft(op);
                }

                public static Object reduceRight(ParIterableLike $this, Function2 op)
                {
                    return $this.seq().reduceRight(op);
                }

                public static Option reduceLeftOption(ParIterableLike $this, Function2 op)
                {
                    return $this.seq().reduceLeftOption(op);
                }

                public static Option reduceRightOption(ParIterableLike $this, Function2 op)
                {
                    return $this.seq().reduceRightOption(op);
                }

                public static void foreach(ParIterableLike $this, Function1 f)
                {
                    $this.tasksupport().executeAndWaitResult($this. new Foreach(f, $this.splitter()));
                }

                public static int count(ParIterableLike $this, Function1 p)
                {
                    return BoxesRunTime.unboxToInt($this.tasksupport().executeAndWaitResult($this. new Count(p, $this.splitter())));
                }

                public static Object sum(ParIterableLike $this, Numeric num)
                {
                    return $this.tasksupport().executeAndWaitResult($this. new Sum(num, $this.splitter()));
                }

                public static Object product(ParIterableLike $this, Numeric num)
                {
                    return $this.tasksupport().executeAndWaitResult($this. new Product(num, $this.splitter()));
                }

                public static Object min(ParIterableLike $this, Ordering ord)
                {
                    return $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Min(ord, $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Option x$2)
                        {
                            return x$2.get();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Option)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object max(ParIterableLike $this, Ordering ord)
                {
                    return $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Max(ord, $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Option x$3)
                        {
                            return x$3.get();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Option)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object maxBy(ParIterableLike $this, Function1 f, Ordering cmp)
                {
                    if($this.isEmpty())
                        throw new UnsupportedOperationException("empty.maxBy");
                    else
                        return $this.reduce($this. new Serializable(f, cmp) {

                            public final Object apply(Object x, Object y)
                            {
                                return cmp$1.gteq(f$1.apply(x), f$1.apply(y)) ? x : y;
                            }

                            public static final long serialVersionUID = 0L;
                            private final Function1 f$1;
                            private final Ordering cmp$1;

            public 
            {
                this.f$1 = f$1;
                this.cmp$1 = cmp$1;
                super();
            }
                        }
);
                }

                public static Object minBy(ParIterableLike $this, Function1 f, Ordering cmp)
                {
                    if($this.isEmpty())
                        throw new UnsupportedOperationException("empty.minBy");
                    else
                        return $this.reduce($this. new Serializable(f, cmp) {

                            public final Object apply(Object x, Object y)
                            {
                                return cmp$2.lteq(f$2.apply(x), f$2.apply(y)) ? x : y;
                            }

                            public static final long serialVersionUID = 0L;
                            private final Function1 f$2;
                            private final Ordering cmp$2;

            public 
            {
                this.f$2 = f$2;
                this.cmp$2 = cmp$2;
                super();
            }
                        }
);
                }

                public static Object map(ParIterableLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Map(f, $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$2.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$2;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$2 = bf$2;
                    super();
                    return;
                }
            }
                    }
), $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$4)
                        {
                            return x$4.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : package$.MODULE$.setTaskSupport($this.seq().map(f, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static Object collect(ParIterableLike $this, PartialFunction pf, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Collect(pf, $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$3.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$3;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$3 = bf$3;
                    super();
                    return;
                }
            }
                    }
), $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$5)
                        {
                            return x$5.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : package$.MODULE$.setTaskSupport($this.seq().collect(pf, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static Object flatMap(ParIterableLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().executeAndWaitResult($this.task2ops($this. new FlatMap(f, $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$4.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$4;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$4 = bf$4;
                    super();
                    return;
                }
            }
                    }
), $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$6)
                        {
                            return x$6.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : package$.MODULE$.setTaskSupport($this.seq().flatMap(f, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static boolean forall(ParIterableLike $this, Function1 pred)
                {
                    return BoxesRunTime.unboxToBoolean($this.tasksupport().executeAndWaitResult($this. new Forall(pred, (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign($this. new DefaultSignalling()     public class .anon._cls9 extends DefaultSignalling
    {

    }
))));
                }

                public static boolean exists(ParIterableLike $this, Function1 pred)
                {
                    return BoxesRunTime.unboxToBoolean($this.tasksupport().executeAndWaitResult($this. new Exists(pred, (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign($this. new DefaultSignalling() {

                    }
))));
                }

                public static Option find(ParIterableLike $this, Function1 pred)
                {
                    return (Option)$this.tasksupport().executeAndWaitResult($this. new Find(pred, (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign($this. new DefaultSignalling() {

                    }
)));
                }

                public static CombinerFactory combinerFactory(ParIterableLike $this)
                {
                    final Combiner combiner = $this.newCombiner();
                    combiner.combinerTaskSupport_$eq($this.tasksupport());
                    return combiner.canBeShared() ? $this. new CombinerFactory() {

                        public Combiner shared()
                        {
                            return shared;
                        }

                        public Combiner apply()
                        {
                            return shared();
                        }

                        public boolean doesShareCombiners()
                        {
                            return true;
                        }

                        private final Combiner shared;

            public 
            {
                shared = combiner$2;
            }
                    }
 : $this. new CombinerFactory() {

                        public Combiner apply()
                        {
                            return $outer.newCombiner();
                        }

                        public boolean doesShareCombiners()
                        {
                            return false;
                        }

                        private final ParIterableLike $outer;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    super();
                    return;
                }
            }
                    }
;
                }

                public static CombinerFactory combinerFactory(ParIterableLike $this, Function0 cbf)
                {
                    final Combiner combiner = (Combiner)cbf.apply();
                    combiner.combinerTaskSupport_$eq($this.tasksupport());
                    return combiner.canBeShared() ? $this. new CombinerFactory() {

                        public Combiner shared()
                        {
                            return shared;
                        }

                        public Combiner apply()
                        {
                            return shared();
                        }

                        public boolean doesShareCombiners()
                        {
                            return true;
                        }

                        private final Combiner shared;

            public 
            {
                shared = combiner$1;
            }
                    }
 : $this. new CombinerFactory(cbf) {

                        public Combiner apply()
                        {
                            return (Combiner)cbf$1.apply();
                        }

                        public boolean doesShareCombiners()
                        {
                            return false;
                        }

                        private final Function0 cbf$1;

            public 
            {
                this.cbf$1 = cbf$1;
                super();
            }
                    }
;
                }

                public static ParIterable filter(ParIterableLike $this, Function1 pred)
                {
                    return (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Filter(pred, $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$7)
                        {
                            return (ParIterable)x$7.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static ParIterable filterNot(ParIterableLike $this, Function1 pred)
                {
                    return (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new FilterNot(pred, $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$8)
                        {
                            return (ParIterable)x$8.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object $plus$plus(ParIterableLike $this, GenTraversableOnce that, CanBuildFrom bf)
                {
                    if(!package$.MODULE$.traversable2ops(that).isParallel() || !package$.MODULE$.factory2ops(bf).isParallel()) goto _L2; else goto _L1
_L1:
                    ResultMapping task;
                    ParIterable other = package$.MODULE$.traversable2ops(that).asParIterable();
                    CanCombineFrom pbf = package$.MODULE$.factory2ops(bf).asParallel();
                    CombinerFactory cfactory = $this.combinerFactory($this. new Serializable(pbf) {

                        public final Combiner apply()
                        {
                            return pbf$1.apply($outer.repr());
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanCombineFrom pbf$1;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.pbf$1 = pbf$1;
                    super();
                    return;
                }
            }
                    }
);
                    Copy copythis = $this. new Copy(cfactory, $this.splitter());
                    NonDivisible copythat = $this.wrap($this. new Serializable(other, cfactory) {

                        public final Combiner apply()
                        {
                            Copy othtask = other$1. new Copy(cfactory$1, other$1.splitter());
                            return (Combiner)$outer.tasksupport().executeAndWaitResult(othtask);
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final ParIterable other$1;
                        private final CombinerFactory cfactory$1;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.other$1 = other$1;
                    this.cfactory$1 = cfactory$1;
                    super();
                    return;
                }
            }
                    }
);
                    task = $this.task2ops($this.task2ops(copythis).parallel(copythat, $this. new Serializable() {

                        public final Combiner apply(Combiner x$9, Combiner x$10)
                        {
                            return x$9.combine(x$10);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((Combiner)v1, (Combiner)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$11)
                        {
                            return x$11.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                    $this.tasksupport().executeAndWaitResult(task);
                      goto _L3
_L2:
                    if(!$this.builder2ops(bf.apply($this.repr())).isCombiner()) goto _L5; else goto _L4
_L4:
                    Copy copythis;
                    NonDivisible copythat;
                    copythis = $this. new Copy($this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$5.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$5;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$5 = bf$5;
                    super();
                    return;
                }
            }
                    }
), $this.splitter());
                    copythat = $this.wrap($this. new Serializable(that, bf) {

                        public final Combiner apply()
                        {
                            Combiner cb = $outer.builder2ops(bf$5.apply($outer.repr())).asCombiner();
                            that$1.seq().foreach(new Serializable(cb) {

                                public final Combiner apply(Object elem)
                                {
                                    return (Combiner)cb$1.$plus$eq(elem);
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply(v1);
                                }

                                public static final long serialVersionUID = 0L;
                                private final Combiner cb$1;

                    public 
                    {
                        this.cb$1 = cb$1;
                        super();
                    }
                            }
);
                            return cb;
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final GenTraversableOnce that$1;
                        private final CanBuildFrom bf$5;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.that$1 = that$1;
                    this.bf$5 = bf$5;
                    super();
                    return;
                }
            }
                    }
);
                    $this.tasksupport().executeAndWaitResult($this.task2ops($this.task2ops(copythis).parallel(copythat, $this. new Serializable() {

                        public final Combiner apply(Combiner x$12, Combiner x$13)
                        {
                            return x$12.combine(x$13);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((Combiner)v1, (Combiner)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$14)
                        {
                            return x$14.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                      goto _L3
_L5:
                    Builder b;
                    b = bf.apply($this.repr());
                    $this.splitter().copy2builder(b);
                    that.seq().foreach($this. new Serializable(b) {

                        public final Builder apply(Object elem)
                        {
                            return b$1.$plus$eq(elem);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply(v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final Builder b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
                    }
);
                    package$.MODULE$.setTaskSupport(b.result(), $this.tasksupport());
_L3:
                    return;
                }

                public static Tuple2 partition(ParIterableLike $this, Function1 pred)
                {
                    return (Tuple2)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Partition(pred, $this.combinerFactory(), $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final Tuple2 apply(Tuple2 p)
                        {
                            return new Tuple2(((Combiner)p._1()).resultWithTaskSupport(), ((Combiner)p._2()).resultWithTaskSupport());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static ParMap groupBy(ParIterableLike $this, Function1 f)
                {
                    ParHashMap r = (ParHashMap)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new GroupBy(f, $this. new Serializable() {

                        public final HashMapCombiner apply()
                        {
                            return HashMapCombiner$.MODULE$.apply();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
, $this.splitter())).mapResult($this. new Serializable() {

                        public final ParHashMap apply(HashMapCombiner rcb)
                        {
                            return rcb.groupByKey(new Serializable() {

                                public final Combiner apply()
                                {
                                    return $outer.outer.combinerFactory().apply();
                                }

                                public final volatile Object apply()
                                {
                                    return apply();
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun._cls8 $outer;

                    public 
                    {
                        if(.anonfun._cls8.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun._cls8.this;
                            super();
                            return;
                        }
                    }
                            }
);
                        }

                        public ParIterableLike scala$collection$parallel$ParIterableLike$$anonfun$$$outer()
                        {
                            return $outer;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((HashMapCombiner)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        public final ParIterableLike $outer;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    super();
                    return;
                }
            }
                    }
));
                    return (ParMap)package$.MODULE$.setTaskSupport(r, $this.tasksupport());
                }

                public static ParIterable take(ParIterableLike $this, int n)
                {
                    int actualn = $this.size() <= n ? $this.size() : n;
                    return actualn >= package$.MODULE$.MIN_FOR_COPY() ? (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Take(actualn, $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$15)
                        {
                            return (ParIterable)x$15.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : take_sequential($this, actualn);
                }

                private static ParIterable take_sequential(ParIterableLike $this, int n)
                {
                    Combiner cb = $this.newCombiner();
                    cb.sizeHint(n);
                    IterableSplitter it = $this.splitter();
                    for(int left = n; left > 0; left--)
                        cb.$plus$eq(it.next());

                    return (ParIterable)cb.resultWithTaskSupport();
                }

                public static ParIterable drop(ParIterableLike $this, int n)
                {
                    int actualn = $this.size() <= n ? $this.size() : n;
                    return $this.size() - actualn >= package$.MODULE$.MIN_FOR_COPY() ? (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Drop(actualn, $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$16)
                        {
                            return (ParIterable)x$16.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : drop_sequential($this, actualn);
                }

                private static ParIterable drop_sequential(ParIterableLike $this, int n)
                {
                    Iterator it = $this.splitter().drop(n);
                    Combiner cb = $this.newCombiner();
                    cb.sizeHint($this.size() - n);
                    for(; it.hasNext(); cb.$plus$eq(it.next()));
                    return (ParIterable)cb.resultWithTaskSupport();
                }

                public static ParIterable slice(ParIterableLike $this, int unc_from, int unc_until)
                {
                    Predef$ predef$ = Predef$.MODULE$;
                    int i = RichInt$.MODULE$.min$extension(unc_from, $this.size());
                    Predef$ predef$1 = Predef$.MODULE$;
                    int from = RichInt$.MODULE$.max$extension(i, 0);
                    Predef$ predef$2 = Predef$.MODULE$;
                    int j = RichInt$.MODULE$.min$extension(unc_until, $this.size());
                    Predef$ predef$3 = Predef$.MODULE$;
                    int until = RichInt$.MODULE$.max$extension(j, from);
                    return until - from > package$.MODULE$.MIN_FOR_COPY() ? (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Slice(from, until, $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$17)
                        {
                            return (ParIterable)x$17.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
)) : slice_sequential($this, from, until);
                }

                private static ParIterable slice_sequential(ParIterableLike $this, int from, int until)
                {
                    Combiner cb = $this.newCombiner();
                    int left = until - from;
                    Iterator it = $this.splitter().drop(from);
                    for(; left > 0; left--)
                        cb.$plus$eq(it.next());

                    return (ParIterable)cb.resultWithTaskSupport();
                }

                public static Tuple2 splitAt(ParIterableLike $this, int n)
                {
                    return (Tuple2)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new SplitAt(n, $this.combinerFactory(), $this.combinerFactory(), $this.splitter())).mapResult($this. new Serializable() {

                        public final Tuple2 apply(Tuple2 p)
                        {
                            return new Tuple2(((Combiner)p._1()).resultWithTaskSupport(), ((Combiner)p._2()).resultWithTaskSupport());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object scan(ParIterableLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    return $this.builder2ops(bf.apply($this.repr())).isCombiner() ? $this.tasksupport().parallelismLevel() <= 1 ? package$.MODULE$.setTaskSupport($this.seq().scan(z, op, $this.bf2seq(bf)), $this.tasksupport()) : $this.size() <= 0 ? package$.MODULE$.setTaskSupport(bf.apply($this.repr()).$plus$eq(z).result(), $this.tasksupport()) : $this.tasksupport().executeAndWaitResult($this.task2ops($this. new CreateScanTree(0, $this.size(), z, op, $this.splitter())).mapResult($this. new Serializable(z, op, bf) {

                        public final Object apply(ScanTree tree)
                        {
                            return $outer.tasksupport().executeAndWaitResult($outer.task2ops($outer. new FromScanTree(tree, z$1, op$1, $outer.combinerFactory(new Serializable() {

                                public final Combiner apply()
                                {
                                    return $outer.outer.builder2ops($outer._fld6.apply($outer.outer.repr())).asCombiner();
                                }

                                public final volatile Object apply()
                                {
                                    return apply();
                                }

                                public static final long serialVersionUID = 0L;
                                private final .anonfun.scan._cls1 $outer;

                    public 
                    {
                        if(.anonfun.scan._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.scan._cls1.this;
                            super();
                            return;
                        }
                    }
                            }
))).mapResult(new Serializable() {

                                public final Object apply(Combiner cb)
                                {
                                    return cb.resultWithTaskSupport();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply((Combiner)v1);
                                }

                                public static final long serialVersionUID = 0L;

                            }
));
                        }

                        public ParIterableLike scala$collection$parallel$ParIterableLike$$anonfun$$$outer()
                        {
                            return $outer;
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((ScanTree)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        public final ParIterableLike $outer;
                        private final Object z$1;
                        private final Function2 op$1;
                        public final CanBuildFrom bf$6;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    this.bf$6 = bf$6;
                    super();
                    return;
                }
            }
                    }
)) : package$.MODULE$.setTaskSupport($this.seq().scan(z, op, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static Object scanLeft(ParIterableLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    return package$.MODULE$.setTaskSupport($this.seq().scanLeft(z, op, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static Object scanRight(ParIterableLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    return package$.MODULE$.setTaskSupport($this.seq().scanRight(z, op, $this.bf2seq(bf)), $this.tasksupport());
                }

                public static ParIterable takeWhile(ParIterableLike $this, Function1 pred)
                {
                    CombinerFactory cbf = $this.combinerFactory();
                    if(!cbf.doesShareCombiners()) goto _L2; else goto _L1
_L1:
                    ParSeq parseqspan = (ParSeq)$this.toSeq().takeWhile(pred);
                    (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Copy($this.combinerFactory(), parseqspan.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$18)
                        {
                            return (ParIterable)x$18.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                      goto _L3
_L2:
                    DefaultSignalling cntx;
                    cntx = $this. new AtomicIndexFlag()     public class .anon._cls6 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)cntx).setIndexFlag(0x7fffffff);
                    (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new TakeWhile(0, pred, $this.combinerFactory(), (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign(cntx))).mapResult($this. new Serializable() {

                        public final ParIterable apply(Tuple2 x$19)
                        {
                            return (ParIterable)((Combiner)x$19._1()).resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
_L3:
                    return;
                }

                public static Tuple2 span(ParIterableLike $this, Function1 pred)
                {
                    CombinerFactory cbf = $this.combinerFactory();
                    if(!cbf.doesShareCombiners()) goto _L2; else goto _L1
_L1:
                    Tuple2 tuple2_1 = $this.toSeq().span(pred);
                    if(tuple2_1 == null) goto _L4; else goto _L3
_L3:
                    ParComposite copyall;
                    Tuple2 tuple2 = new Tuple2(tuple2_1._1(), tuple2_1._2());
                    ParSeq xs = (ParSeq)tuple2._1();
                    ParSeq ys = (ParSeq)tuple2._2();
                    ResultMapping copyxs = $this.task2ops($this. new Copy($this.combinerFactory(), xs.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$21)
                        {
                            return (ParIterable)x$21.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                    ResultMapping copyys = $this.task2ops($this. new Copy($this.combinerFactory(), ys.splitter())).mapResult($this. new Serializable() {

                        public final ParIterable apply(Combiner x$22)
                        {
                            return (ParIterable)x$22.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                    copyall = $this.task2ops(copyxs).parallel(copyys, $this. new Serializable() {

                        public final Tuple2 apply(ParIterable xr, ParIterable yr)
                        {
                            return new Tuple2(xr, yr);
                        }

                        public final volatile Object apply(Object v1, Object v2)
                        {
                            return apply((ParIterable)v1, (ParIterable)v2);
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                    (Tuple2)$this.tasksupport().executeAndWaitResult(copyall);
                      goto _L5
_L4:
                    throw new MatchError(tuple2_1);
_L2:
                    DefaultSignalling cntx;
                    cntx = $this. new AtomicIndexFlag()     public class .anon._cls7 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)cntx).setIndexFlag(0x7fffffff);
                    (Tuple2)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Span(0, pred, $this.combinerFactory(), $this.combinerFactory(), (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign(cntx))).mapResult($this. new Serializable() {

                        public final Tuple2 apply(Tuple2 p)
                        {
                            return new Tuple2(((Combiner)p._1()).resultWithTaskSupport(), ((Combiner)p._2()).resultWithTaskSupport());
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
_L5:
                    return;
                }

                public static ParIterable dropWhile(ParIterableLike $this, Function1 pred)
                {
                    DefaultSignalling cntx = $this. new AtomicIndexFlag()     public class .anon._cls8 extends DefaultSignalling
        implements AtomicIndexFlag
    {

        public AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag()
        {
            return scala$collection$generic$AtomicIndexFlag$$intflag;
        }

        public void scala$collection$generic$AtomicIndexFlag$_setter_$scala$collection$generic$AtomicIndexFlag$$intflag_$eq(AtomicInteger x$1)
        {
            scala$collection$generic$AtomicIndexFlag$$intflag = x$1;
        }

        public int indexFlag()
        {
            return scala.collection.generic.AtomicIndexFlag.class.indexFlag(this);
        }

        public void setIndexFlag(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlag(this, f);
        }

        public void setIndexFlagIfGreater(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfGreater(this, f);
        }

        public void setIndexFlagIfLesser(int f)
        {
            scala.collection.generic.AtomicIndexFlag.class.setIndexFlagIfLesser(this, f);
        }

        private final AtomicInteger scala$collection$generic$AtomicIndexFlag$$intflag;

            public 
            {
                scala.collection.generic.AtomicIndexFlag.class.$init$(this);
            }
    }
;
                    ((AtomicIndexFlag)cntx).setIndexFlag(0x7fffffff);
                    return (ParIterable)$this.tasksupport().executeAndWaitResult($this.task2ops($this. new Span(0, pred, $this.combinerFactory(), $this.combinerFactory(), (IterableSplitter)$this.delegatedSignalling2ops($this.splitter()).assign(cntx))).mapResult($this. new Serializable() {

                        public final ParIterable apply(Tuple2 x$23)
                        {
                            return (ParIterable)((Combiner)x$23._2()).resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static void copyToArray(ParIterableLike $this, Object xs)
                {
                    $this.copyToArray(xs, 0);
                }

                public static void copyToArray(ParIterableLike $this, Object xs, int start)
                {
                    $this.copyToArray(xs, start, ScalaRunTime$.MODULE$.array_length(xs) - start);
                }

                public static void copyToArray(ParIterableLike $this, Object xs, int start, int len)
                {
                    if(len > 0)
                        $this.tasksupport().executeAndWaitResult($this. new CopyToArray(start, len, xs, $this.splitter()));
                }

                public static boolean sameElements(ParIterableLike $this, GenIterable that)
                {
                    return $this.seq().sameElements(that);
                }

                public static Object zip(ParIterableLike $this, GenIterable that, CanBuildFrom bf)
                {
                    ParSeq thatseq;
                    return !$this.builder2ops(bf.apply($this.repr())).isCombiner() || !package$.MODULE$.traversable2ops(that).isParSeq() ? package$.MODULE$.setTaskSupport($this.seq().zip(that, $this.bf2seq(bf)), $this.tasksupport()) : $this.tasksupport().executeAndWaitResult($this.task2ops($this. new Zip($this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$7.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$7;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$7 = bf$7;
                    super();
                    return;
                }
            }
                    }
), $this.splitter(), (thatseq = package$.MODULE$.traversable2ops(that).asParSeq()).splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$24)
                        {
                            return x$24.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object zipWithIndex(ParIterableLike $this, CanBuildFrom bf)
                {
                    return $this.zip(ParRange$.MODULE$.apply(0, $this.size(), 1, false), bf);
                }

                public static Object zipAll(ParIterableLike $this, GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                {
                    if(!$this.builder2ops(bf.apply($this.repr())).isCombiner() || !package$.MODULE$.traversable2ops(that).isParSeq()) goto _L2; else goto _L1
_L1:
                    int i;
                    ParSeq thatseq;
                    thatseq = package$.MODULE$.traversable2ops(that).asParSeq();
                    i = $this.size();
                    Predef$ predef$ = Predef$.MODULE$;
                    $this.tasksupport().executeAndWaitResult($this.task2ops($this. new ZipAll(RichInt$.MODULE$.max$extension(i, thatseq.length()), thisElem, thatElem, $this.combinerFactory($this. new Serializable(bf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(bf$8.apply($outer.repr())).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom bf$8;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.bf$8 = bf$8;
                    super();
                    return;
                }
            }
                    }
), $this.splitter(), thatseq.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$25)
                        {
                            return x$25.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                      goto _L3
_L2:
                    package$.MODULE$.setTaskSupport($this.seq().zipAll(that, thisElem, thatElem, $this.bf2seq(bf)), $this.tasksupport());
_L3:
                    return;
                }

                public static Object toParCollection(ParIterableLike $this, Function0 cbf)
                {
                    return $this.tasksupport().executeAndWaitResult($this.task2ops($this. new ToParCollection($this.combinerFactory(cbf), $this.splitter())).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$26)
                        {
                            return x$26.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static Object toParMap(ParIterableLike $this, Function0 cbf, scala.Predef..less.colon.less ev)
                {
                    return $this.tasksupport().executeAndWaitResult($this.task2ops($this. new ToParMap($this.combinerFactory(cbf), $this.splitter(), ev)).mapResult($this. new Serializable() {

                        public final Object apply(Combiner x$27)
                        {
                            return x$27.resultWithTaskSupport();
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Combiner)v1);
                        }

                        public static final long serialVersionUID = 0L;

                    }
));
                }

                public static ParIterableView view(ParIterableLike $this)
                {
                    return $this. new ParIterableView()     public class .anon._cls1
        implements ParIterableView
    {;
                }

                public static Object toArray(ParIterableLike $this, ClassTag evidence$1)
                {
                    Object arr = evidence$1.newArray($this.size());
                    $this.copyToArray(arr);
                    return arr;
                }

                public static List toList(ParIterableLike $this)
                {
                    return $this.seq().toList();
                }

                public static IndexedSeq toIndexedSeq(ParIterableLike $this)
                {
                    return $this.seq().toIndexedSeq();
                }

                public static Stream toStream(ParIterableLike $this)
                {
                    return $this.seq().toStream();
                }

                public static Iterator toIterator(ParIterableLike $this)
                {
                    return $this.splitter();
                }

                public static Buffer toBuffer(ParIterableLike $this)
                {
                    return $this.seq().toBuffer();
                }

                public static GenTraversable toTraversable(ParIterableLike $this)
                {
                    return (GenTraversable)$this;
                }

                public static ParIterable toIterable(ParIterableLike $this)
                {
                    return (ParIterable)$this;
                }

                public static ParSeq toSeq(ParIterableLike $this)
                {
                    return (ParSeq)$this.toParCollection($this. new Serializable() {

                        public final Combiner apply()
                        {
                            return ParSeq$.MODULE$.newCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static ParSet toSet(ParIterableLike $this)
                {
                    return (ParSet)$this.toParCollection($this. new Serializable() {

                        public final Combiner apply()
                        {
                            return ParSet$.MODULE$.newCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
);
                }

                public static ParMap toMap(ParIterableLike $this, scala.Predef..less.colon.less ev)
                {
                    return (ParMap)$this.toParMap($this. new Serializable() {

                        public final Combiner apply()
                        {
                            return ParMap$.MODULE$.newCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;

                    }
, ev);
                }

                public static Vector toVector(ParIterableLike $this)
                {
                    return (Vector)$this.to(Vector$.MODULE$.canBuildFrom());
                }

                public static Object to(ParIterableLike $this, CanBuildFrom cbf)
                {
                    return $this.builder2ops(cbf.apply()).isCombiner() ? $this.toParCollection($this. new Serializable(cbf) {

                        public final Combiner apply()
                        {
                            return $outer.builder2ops(cbf$2.apply()).asCombiner();
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;
                        private final CanBuildFrom cbf$2;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    this.cbf$2 = cbf$2;
                    super();
                    return;
                }
            }
                    }
) : $this.seq().to(cbf);
                }

                public static int scanBlockSize(ParIterableLike $this)
                {
                    int i = package$.MODULE$.thresholdFromSize($this.size(), $this.tasksupport().parallelismLevel()) / 2;
                    Predef$ predef$ = Predef$.MODULE$;
                    return RichInt$.MODULE$.max$extension(i, 1);
                }

                public static Object $div$colon(ParIterableLike $this, Object z, Function2 op)
                {
                    return $this.foldLeft(z, op);
                }

                public static Object $colon$bslash(ParIterableLike $this, Object z, Function2 op)
                {
                    return $this.foldRight(z, op);
                }

                public static String debugInformation(ParIterableLike $this)
                {
                    return (new StringBuilder()).append("Parallel collection: ").append($this.getClass()).toString();
                }

                public static Seq brokenInvariants(ParIterableLike $this)
                {
                    return (Seq)Seq$.MODULE$.apply(Nil$.MODULE$);
                }

                public static ArrayBuffer debugBuffer(ParIterableLike $this)
                {
                    return null;
                }

                public static void debugclear(ParIterableLike $this)
                {
                    ParIterableLike pariterablelike = $this;
                    JVM INSTR monitorenter ;
                    $this.debugBuffer().clear();
                    $this;
                    JVM INSTR monitorexit ;
                    return;
                    pariterablelike;
                    JVM INSTR monitorexit ;
                    throw ;
                }

                public static ArrayBuffer debuglog(ParIterableLike $this, String s)
                {
                    ParIterableLike pariterablelike = $this;
                    JVM INSTR monitorenter ;
                    ArrayBuffer arraybuffer = $this.debugBuffer().$plus$eq(s);
                    $this;
                    JVM INSTR monitorexit ;
                    return (ArrayBuffer)arraybuffer;
                    pariterablelike;
                    JVM INSTR monitorexit ;
                    throw ;
                }

                public static void printDebugBuffer(ParIterableLike $this)
                {
                    Predef$.MODULE$.println(DebugUtils$.MODULE$.buildString($this. new Serializable() {

                        public final void apply(Function1 append)
                        {
                            $outer.debugBuffer().foreach(new Serializable(append) {

                                public final void apply(String s)
                                {
                                    append$1.apply(s);
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    apply((String)v1);
                                    return BoxedUnit.UNIT;
                                }

                                public static final long serialVersionUID = 0L;
                                private final Function1 append$1;

                    public 
                    {
                        this.append$1 = append$1;
                        super();
                    }
                            }
);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            apply((Function1)v1);
                            return BoxedUnit.UNIT;
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParIterableLike $outer;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    super();
                    return;
                }
            }
                    }
));
                }

                public static void $init$(ParIterableLike $this)
                {
                    $this.scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(package$.MODULE$.defaultTaskSupport());
                }
            }


        private ParIterable underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = $outer.repr();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public void foreach(Function1 f)
        {
            ParIterableViewLike.class.foreach(this, f);
        }

        public Combiner newCombiner()
        {
            return ParIterableViewLike.class.newCombiner(this);
        }

        public ParSeq thisParSeq()
        {
            return ParIterableViewLike.class.thisParSeq(this);
        }

        public ParIterableView take(int n)
        {
            return ParIterableViewLike.class.take(this, n);
        }

        public ParIterableView drop(int n)
        {
            return ParIterableViewLike.class.drop(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return ParIterableViewLike.class.splitAt(this, n);
        }

        public ParIterableView slice(int from, int until)
        {
            return ParIterableViewLike.class.slice(this, from, until);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.map(this, f, bf);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.$plus$plus(this, xs, bf);
        }

        public ParIterableView filter(Function1 p)
        {
            return ParIterableViewLike.class.filter(this, p);
        }

        public ParIterableView filterNot(Function1 p)
        {
            return ParIterableViewLike.class.filterNot(this, p);
        }

        public Tuple2 partition(Function1 p)
        {
            return ParIterableViewLike.class.partition(this, p);
        }

        public ParIterableView takeWhile(Function1 p)
        {
            return ParIterableViewLike.class.takeWhile(this, p);
        }

        public ParIterableView dropWhile(Function1 p)
        {
            return ParIterableViewLike.class.dropWhile(this, p);
        }

        public Tuple2 span(Function1 p)
        {
            return ParIterableViewLike.class.span(this, p);
        }

        public Object flatMap(Function1 f, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.flatMap(this, f, bf);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zipWithIndex(this, bf);
        }

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
        }

        public Object force(CanBuildFrom bf)
        {
            return ParIterableViewLike.class.force(this, bf);
        }

        public ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return ParIterableViewLike.class.newSliced(this, _endpoints);
        }

        public ParIterableViewLike.Transformed newMapped(Function1 f)
        {
            return ParIterableViewLike.class.newMapped(this, f);
        }

        public ParIterableViewLike.Transformed newForced(Function0 xs)
        {
            return ParIterableViewLike.class.newForced(this, xs);
        }

        public ParIterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return ParIterableViewLike.class.newAppended(this, that);
        }

        public Nothing$ newDroppedWhile(Function1 p)
        {
            return ParIterableViewLike.class.newDroppedWhile(this, p);
        }

        public Nothing$ newTakenWhile(Function1 p)
        {
            return ParIterableViewLike.class.newTakenWhile(this, p);
        }

        public Nothing$ newFlatMapped(Function1 f)
        {
            return ParIterableViewLike.class.newFlatMapped(this, f);
        }

        public Nothing$ newFiltered(Function1 p)
        {
            return ParIterableViewLike.class.newFiltered(this, p);
        }

        public ParIterableViewLike.Transformed newZipped(GenIterable that)
        {
            return ParIterableViewLike.class.newZipped(this, that);
        }

        public ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return ParIterableViewLike.class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public ParIterableViewLike.Transformed newForcedTryParIterable(Function0 xs)
        {
            return ParIterableViewLike.class.newForcedTryParIterable(this, xs);
        }

        public ParIterableViewLike.Transformed newAppendedTryParIterable(GenTraversable that)
        {
            return ParIterableViewLike.class.newAppendedTryParIterable(this, that);
        }

        public ParIterableViewLike.Transformed newZippedTryParSeq(GenIterable that)
        {
            return ParIterableViewLike.class.newZippedTryParSeq(this, that);
        }

        public ParIterableViewLike.Transformed newZippedAllTryParSeq(GenIterable that, Object thisElem, Object thatElem)
        {
            return ParIterableViewLike.class.newZippedAllTryParSeq(this, that, thisElem, thatElem);
        }

        public GenericCompanion companion()
        {
            return ParIterable.class.companion(this);
        }

        public String stringPrefix()
        {
            return ParIterable.class.stringPrefix(this);
        }

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ScanNode. ScanNode$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ScanNode.();
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ScanLeaf. ScanLeaf$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ScanLeaf.();
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            class.tasksupport_.eq(this, ts);
        }

        public ParIterable repr()
        {
            return class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return class.nonEmpty(this);
        }

        public Object head()
        {
            return class.head(this);
        }

        public Option headOption()
        {
            return class.headOption(this);
        }

        public ParIterable tail()
        {
            return class.tail(this);
        }

        public Object last()
        {
            return class.last(this);
        }

        public Option lastOption()
        {
            return class.lastOption(this);
        }

        public ParIterable init()
        {
            return class.init(this);
        }

        public Splitter iterator()
        {
            return class.iterator(this);
        }

        public ParIterable par()
        {
            return class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return class.reuse(this, oldc, newc);
        }

        public TaskOps task2ops(StrictSplitterCheckTask tsk)
        {
            return class.task2ops(this, tsk);
        }

        public NonDivisible wrap(Function0 body)
        {
            return class.wrap(this, body);
        }

        public SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return class.delegatedSignalling2ops(this, it);
        }

        public BuilderOps builder2ops(Builder cb)
        {
            return class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return class.mkString(this, sep);
        }

        public String mkString()
        {
            return class.mkString(this);
        }

        public String toString()
        {
            return class.toString(this);
        }

        public boolean canEqual(Object other)
        {
            return class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return class.minBy(this, f, cmp);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return class.collect(this, pf, bf);
        }

        public boolean forall(Function1 pred)
        {
            return class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return class.combinerFactory(this, cbf);
        }

        public ParMap groupBy(Function1 f)
        {
            return class.groupBy(this, f);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scan(this, z, op, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanRight(this, z, op, bf);
        }

        public void copyToArray(Object xs)
        {
            class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            class.copyToArray(this, xs, start, len);
        }

        public boolean sameElements(GenIterable that)
        {
            return class.sameElements(this, that);
        }

        public Object toParCollection(Function0 cbf)
        {
            return class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return class.toParMap(this, cbf, ev);
        }

        public ParIterableView view()
        {
            return class.view(this);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return class.toStream(this);
        }

        public Iterator toIterator()
        {
            return class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return class.toIterable(this);
        }

        public ParSeq toSeq()
        {
            return class.toSeq(this);
        }

        public ParSet toSet()
        {
            return class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return class..div.colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return class..colon.bslash(this, z, op);
        }

        public String debugInformation()
        {
            return class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return class.debugBuffer(this);
        }

        public void debugclear()
        {
            class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            class.printDebugBuffer(this);
        }

        public Combiner parCombiner()
        {
            return scala.collection.CustomParallelizable.class.parCombiner(this);
        }

        public Builder newBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.newBuilder(this);
        }

        public Combiner genericBuilder()
        {
            return scala.collection.generic.GenericParTemplate.class.genericBuilder(this);
        }

        public Combiner genericCombiner()
        {
            return scala.collection.generic.GenericParTemplate.class.genericCombiner(this);
        }

        public String viewToString()
        {
            return scala.collection.GenTraversableViewLike.class.viewToString(this);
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

        /**
         * @deprecated Method $div$colon$bslash is deprecated
         */

        public Object $div$colon$bslash(Object z, Function2 op)
        {
            return scala.collection.GenTraversableOnce.class.$div$colon$bslash(this, z, op);
        }

        public ParIterable underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public String viewIdentifier()
        {
            return "";
        }

        public String viewIdString()
        {
            return "";
        }

        public IterableView seq()
        {
            return $outer.seq().view();
        }

        public IterableSplitter splitter()
        {
            return $outer.splitter();
        }

        public int size()
        {
            return splitter().remaining();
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

        public volatile GenSeq toSeq()
        {
            return toSeq();
        }

        public volatile GenIterable toIterable()
        {
            return toIterable();
        }

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Parallel par()
        {
            return par();
        }

        public volatile Iterator iterator()
        {
            return iterator();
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

        public volatile Object dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile ParIterable dropWhile(Function1 pred)
        {
            return dropWhile(pred);
        }

        public volatile Object takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile ParIterable takeWhile(Function1 pred)
        {
            return takeWhile(pred);
        }

        public volatile Object filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile ParIterable filterNot(Function1 pred)
        {
            return filterNot(pred);
        }

        public volatile Object filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile ParIterable filter(Function1 pred)
        {
            return filter(pred);
        }

        public volatile Object slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterable slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterable drop(int n)
        {
            return drop(n);
        }

        public volatile Object take(int n)
        {
            return take(n);
        }

        public volatile ParIterable take(int n)
        {
            return take(n);
        }

        public volatile TraversableOnce seq()
        {
            return seq();
        }

        public volatile Traversable seq()
        {
            return seq();
        }

        public volatile Iterable seq()
        {
            return seq();
        }

        public volatile Object underlying()
        {
            return underlying();
        }

        public volatile Parallel underlying()
        {
            return underlying();
        }

        private ParIterable underlying;
        private final ParIterableLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private volatile boolean bitmap$0;
        private volatile ScanNode. ScanNode$module;
        private volatile ScanLeaf. ScanLeaf$module;

            public 
            {
                if(ParIterableLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParIterableLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    class..init.(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    return;
                }
            }
    }

}
