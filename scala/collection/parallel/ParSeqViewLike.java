// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeqViewLike.scala

package scala.collection.parallel;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.*;
import scala.collection.mutable.*;
import scala.collection.parallel.immutable.ParMap;
import scala.collection.parallel.immutable.ParMap$;
import scala.collection.parallel.immutable.ParRange$;
import scala.collection.parallel.immutable.ParSet;
import scala.collection.parallel.mutable.ParArray;
import scala.collection.parallel.mutable.ParArray$;
import scala.math.Numeric;
import scala.math.Ordering;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.parallel:
//            ParIterableView, ParSeq, ParSeqView, SeqSplitter, 
//            Combiner, ParSeqLike, ParIterableLike, Task, 
//            IterableSplitter, ParIterableViewLike, package$, TraversableOps, 
//            TaskSupport, ParIterable, CombinerFactory, Splitter, 
//            PreciseSplitter, FactoryOps, ParSeq$

public interface ParSeqViewLike
    extends GenSeqView, ParIterableView, ParSeq
{
    public class Force
        implements ParSeqLike.Transformer
    {

        public String scala$collection$parallel$ParIterableLike$Accessor$$super$toString()
        {
            return super.toString();
        }

        public boolean shouldSplitFurther()
        {
            return ParIterableLike.Accessor.class.shouldSplitFurther(this);
        }

        public Seq split()
        {
            return ParIterableLike.Accessor.class.split(this);
        }

        public void signalAbort()
        {
            ParIterableLike.Accessor.class.signalAbort(this);
        }

        public String toString()
        {
            return ParIterableLike.Accessor.class.toString(this);
        }

        public boolean requiresStrictSplitters()
        {
            return ParIterableLike.StrictSplitterCheckTask.class.requiresStrictSplitters(this);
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

        public SeqSplitter pit()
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
            result_$eq((Combiner)pit().copy2builder(scala$collection$parallel$ParSeqViewLike$Force$$$outer().reuse(prev, cbf.apply(scala$collection$parallel$ParSeqViewLike$Force$$$outer().underlying()))));
        }

        public Force newSubtask(IterableSplitter p)
        {
            return scala$collection$parallel$ParSeqViewLike$Force$$$outer(). new Force(cbf, scala$collection$parallel$ParSeqViewLike$Force$$$outer().down(p));
        }

        public void merge(Force that)
        {
            result_$eq(result().combine(that.result()));
        }

        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Force$$$outer()
        {
            return $outer;
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$Accessor$$$outer()
        {
            return scala$collection$parallel$ParSeqViewLike$Force$$$outer();
        }

        public ParIterableLike scala$collection$parallel$ParIterableLike$StrictSplitterCheckTask$$$outer()
        {
            return scala$collection$parallel$ParSeqViewLike$Force$$$outer();
        }

        public volatile void merge(Object that)
        {
            merge((Force)that);
        }

        public volatile ParIterableLike.Accessor newSubtask(IterableSplitter p)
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

        public volatile IterableSplitter pit()
        {
            return pit();
        }

        private final CanCombineFrom cbf;
        private final SeqSplitter pit;
        private Combiner result;
        public final ParSeqViewLike $outer;
        private volatile Throwable throwable;

        public Force(CanCombineFrom cbf, SeqSplitter pit)
        {
            this.cbf = cbf;
            this.pit = pit;
            if(ParSeqViewLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSeqViewLike.this;
                super();
                Task.class.$init$(this);
                ParIterableLike.StrictSplitterCheckTask.class.$init$(this);
                ParIterableLike.Accessor.class.$init$(this);
                result = null;
                return;
            }
        }
    }

    public interface Sliced
        extends scala.collection.GenSeqViewLike.Sliced, ParIterableViewLike.Sliced, Transformed
    {

        public abstract SeqSplitter splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Sliced$$$outer();
    }

    public interface Mapped
        extends scala.collection.GenSeqViewLike.Mapped, ParIterableViewLike.Mapped, Transformed
    {

        public abstract SeqSplitter.Mapped splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Mapped$$$outer();
    }

    public interface Forced
        extends scala.collection.GenSeqViewLike.Forced, ParIterableViewLike.Forced, Transformed
    {

        public abstract ParSeq forcedPar();

        public abstract SeqSplitter splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Forced$$$outer();
    }

    public interface Zipped
        extends scala.collection.GenSeqViewLike.Zipped, ParIterableViewLike.Zipped, Transformed
    {

        public abstract SeqSplitter.Zipped splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Zipped$$$outer();
    }

    public interface Patched
        extends scala.collection.GenSeqViewLike.Patched, Transformed
    {

        public abstract ParSeq patchPar();

        public abstract SeqSplitter splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Patched$$$outer();
    }

    public interface Appended
        extends scala.collection.GenSeqViewLike.Appended, ParIterableViewLike.Appended, Transformed
    {

        public abstract ParSeq restPar();

        public abstract SeqSplitter.Appended splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Appended$$$outer();
    }

    public interface Reversed
        extends scala.collection.GenSeqViewLike.Reversed, Transformed
    {

        public abstract SeqSplitter splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Reversed$$$outer();
    }

    public interface ZippedAll
        extends scala.collection.GenSeqViewLike.ZippedAll, ParIterableViewLike.ZippedAll, Transformed
    {

        public abstract SeqSplitter splitter();

        public abstract SeqView seq();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$ZippedAll$$$outer();
    }

    public interface Prepended
        extends scala.collection.GenSeqViewLike.Prepended, Transformed
    {

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Prepended$$$outer();
    }

    public interface Transformed
        extends ParSeqView, ParIterableViewLike.Transformed, scala.collection.GenSeqViewLike.Transformed
    {

        public abstract SeqSplitter splitter();

        public abstract SeqSplitter iterator();

        public abstract int size();

        public abstract ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer();
    }

    public abstract class Sliced.class
    {

        public static SeqSplitter splitter(Sliced $this)
        {
            return (SeqSplitter)$this.outer().splitter().psplit(Predef$.MODULE$.wrapIntArray(new int[] {
                $this.from(), $this.until() - $this.from()
            })).apply(1);
        }

        public static SeqView seq(Sliced $this)
        {
            return (SeqView)((TraversableViewLike)$this.outer().seq()).slice($this.from(), $this.until());
        }

        public static void $init$(Sliced sliced)
        {
        }
    }

    public abstract class Mapped.class
    {

        public static SeqSplitter.Mapped splitter(Mapped $this)
        {
            return $this.outer().splitter().map($this.mapping());
        }

        public static SeqView seq(Mapped $this)
        {
            return (SeqView)((TraversableViewLike)$this.outer().seq()).map($this.mapping(), Seq$.MODULE$.canBuildFrom());
        }

        public static void $init$(Mapped mapped)
        {
        }
    }

    public abstract class Forced.class
    {

        public static ParSeq forcedPar(Forced $this)
        {
            return package$.MODULE$.traversable2ops($this.forced()).asParSeq();
        }

        public static SeqSplitter splitter(Forced $this)
        {
            return $this.forcedPar().splitter();
        }

        public static SeqView seq(Forced $this)
        {
            return ((SeqLike)$this.forcedPar().seq()).view();
        }

        public static void $init$(Forced forced)
        {
        }
    }

    public abstract class Zipped.class
    {

        public static SeqSplitter.Zipped splitter(Zipped $this)
        {
            return $this.outer().splitter().zipParSeq($this.otherPar().splitter());
        }

        public static SeqView seq(Zipped $this)
        {
            return (SeqView)((IterableViewLike)$this.outer().seq()).zip($this.other(), Seq$.MODULE$.canBuildFrom());
        }

        public static void $init$(Zipped zipped)
        {
        }
    }

    public abstract class Patched.class
    {

        public static ParSeq patchPar(Patched $this)
        {
            return (ParSeq)$this.patch();
        }

        public static SeqSplitter splitter(Patched $this)
        {
            return $this.outer().splitter().patchParSeq($this.from(), $this.patchPar().splitter(), $this.replaced());
        }

        public static SeqView seq(Patched $this)
        {
            return (SeqView)((SeqViewLike)$this.outer().seq()).patch($this.from(), $this.patch(), $this.replaced(), Seq$.MODULE$.canBuildFrom());
        }

        public static void $init$(Patched patched)
        {
        }
    }

    public abstract class Appended.class
    {

        public static ParSeq restPar(Appended $this)
        {
            return package$.MODULE$.traversable2ops($this.rest()).asParSeq();
        }

        public static SeqSplitter.Appended splitter(Appended $this)
        {
            return $this.outer().splitter().appendParSeq($this.restPar().splitter());
        }

        public static SeqView seq(Appended $this)
        {
            return (SeqView)((TraversableViewLike)$this.outer().seq()).$plus$plus($this.rest(), Seq$.MODULE$.canBuildFrom());
        }

        public static void $init$(Appended appended)
        {
        }
    }

    public abstract class Reversed.class
    {

        public static SeqSplitter splitter(Reversed $this)
        {
            return $this.outer().splitter().reverse();
        }

        public static SeqView seq(Reversed $this)
        {
            return ((SeqViewLike)$this.outer().seq()).reverse();
        }

        public static void $init$(Reversed reversed)
        {
        }
    }

    public abstract class ZippedAll.class
    {

        public static SeqSplitter splitter(ZippedAll $this)
        {
            return $this.outer().splitter().zipAllParSeq($this.otherPar().splitter(), $this.thisElem(), $this.thatElem());
        }

        public static SeqView seq(ZippedAll $this)
        {
            return (SeqView)((IterableViewLike)$this.outer().seq()).zipAll($this.other(), $this.thisElem(), $this.thatElem(), Seq$.MODULE$.canBuildFrom());
        }

        public static void $init$(ZippedAll zippedall)
        {
        }
    }

    public abstract class Prepended.class
    {

        public static void $init$(Prepended $this)
        {
            throw package$.MODULE$.unsupported();
        }
    }

    public abstract class Transformed.class
    {

        public static SeqSplitter iterator(Transformed $this)
        {
            return $this.splitter();
        }

        public static int size(Transformed $this)
        {
            return $this.length();
        }

        public static void $init$(Transformed transformed)
        {
        }
    }


    public abstract Transformed newPrepended(Object obj);

    public abstract Transformed newSliced(SliceInterval sliceinterval);

    public abstract Transformed newAppended(GenTraversable gentraversable);

    public abstract Transformed newForced(Function0 function0);

    public abstract Transformed newMapped(Function1 function1);

    public abstract Transformed newZipped(GenIterable geniterable);

    public abstract Transformed newZippedAll(GenIterable geniterable, Object obj, Object obj1);

    public abstract Transformed newReversed();

    public abstract Transformed newPatched(int i, GenSeq genseq, int j);

    public abstract ParSeqView slice(int i, int j);

    public abstract ParSeqView take(int i);

    public abstract ParSeqView drop(int i);

    public abstract Tuple2 splitAt(int i);

    public abstract Object $plus$plus(GenTraversableOnce gentraversableonce, CanBuildFrom canbuildfrom);

    public abstract Object $colon$plus(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object zip(GenIterable geniterable, CanBuildFrom canbuildfrom);

    public abstract Object zipWithIndex(CanBuildFrom canbuildfrom);

    public abstract ParSeqView reverse();

    public abstract Object reverseMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object updated(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object padTo(int i, Object obj, CanBuildFrom canbuildfrom);

    public abstract Object $plus$colon(Object obj, CanBuildFrom canbuildfrom);

    public abstract Object patch(int i, GenSeq genseq, int j, CanBuildFrom canbuildfrom);

    public abstract Object collect(PartialFunction partialfunction, CanBuildFrom canbuildfrom);

    public abstract Object scanLeft(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract Object scanRight(Object obj, Function2 function2, CanBuildFrom canbuildfrom);

    public abstract ParMap groupBy(Function1 function1);

    public abstract Object force(CanBuildFrom canbuildfrom);

    // Unreferenced inner class scala/collection/parallel/ParSeqViewLike$$anon$1

/* anonymous class */
    public class .anon._cls1
        implements Sliced
    {
            private class class
            {

                public static Transformed newPrepended(ParSeqViewLike $this, Object elem)
                {
                    throw package$.MODULE$.unsupported();
                }

                public static Transformed newSliced(ParSeqViewLike $this, SliceInterval _endpoints)
                {
                    return $this. new Sliced(_endpoints)     public class .anon._cls1
        implements Sliced
    {;
                }

                public static Transformed newAppended(ParSeqViewLike $this, GenTraversable that)
                {
                    return ((Transformed) (package$.MODULE$.traversable2ops(that).isParSeq() ? $this. new Appended(that) {

                        public ParSeq restPar()
                        {
                            return Appended.class.restPar(this);
                        }

                        public SeqSplitter.Appended splitter()
                        {
                            return Appended.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Appended.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        private GenSeq restSeq$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 1) == 0)
                            {
                                restSeq = scala.collection.GenSeqViewLike.Appended.class.restSeq(this);
                                bitmap$0 = (byte)(bitmap$0 | 1);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return restSeq;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public GenSeq restSeq()
                        {
                            return (byte)(bitmap$0 & 1) != 0 ? restSeq : restSeq$lzycompute();
                        }

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Appended.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Appended.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Appended.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls2 _lcls2 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 2) == 0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = (byte)(bitmap$0 | 2);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls2;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return (byte)(bitmap$0 & 2) != 0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public GenTraversable rest()
                        {
                            return rest;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Appended$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile SeqSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile ParIterable restPar()
                        {
                            return restPar();
                        }

                        private final GenTraversable rest;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final GenSeq restSeq;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile byte bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Appended.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Appended.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Appended.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Appended.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Appended.class..init.(this);
                    rest = that$1;
                    return;
                }
            }
                    }
 : $this.newForced($this. new Serializable(that) {

                        public final ParArray apply()
                        {
                            return ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                                $outer, that$1
                            }));
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;
                        private final GenTraversable that$1;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    this.that$1 = that$1;
                    super();
                    return;
                }
            }
                    }
)));
                }

                public static Transformed newForced(ParSeqViewLike $this, Function0 xs)
                {
                    return package$.MODULE$.traversable2ops((GenTraversableOnce)xs.apply()).isParSeq() ? $this. new Forced(xs) {

                        public ParSeq forcedPar()
                        {
                            return Forced.class.forcedPar(this);
                        }

                        public SeqSplitter splitter()
                        {
                            return Forced.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Forced.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Forced.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Forced.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Forced.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls3 _lcls3 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls3;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public GenSeq forced()
                        {
                            return forced;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile ParIterable forcedPar()
                        {
                            return forcedPar();
                        }

                        private final GenSeq forced;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Forced.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Forced.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Forced.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Forced.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Forced.class..init.(this);
                    forced = (GenSeq)xs$1.apply();
                    return;
                }
            }
                    }
 : $this. new Forced(xs) {

                        public ParSeq forcedPar()
                        {
                            return Forced.class.forcedPar(this);
                        }

                        public SeqSplitter splitter()
                        {
                            return Forced.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Forced.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Forced.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Forced.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Forced.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls4 _lcls4 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls4;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public ParArray forced()
                        {
                            return forced;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Forced$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile ParIterable forcedPar()
                        {
                            return forcedPar();
                        }

                        public volatile GenSeq forced()
                        {
                            return forced();
                        }

                        private final ParArray forced;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Forced.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Forced.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Forced.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Forced.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Forced.class..init.(this);
                    forced = ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        (GenTraversableOnce)xs$1.apply()
                    }));
                    return;
                }
            }
                    }
;
                }

                public static Transformed newMapped(ParSeqViewLike $this, Function1 f)
                {
                    return $this. new Mapped(f) {

                        public SeqSplitter.Mapped splitter()
                        {
                            return Mapped.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Mapped.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Mapped.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Mapped.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenTraversableViewLike.Mapped.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls5 _lcls5 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls5;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public Function1 mapping()
                        {
                            return mapping;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Mapped$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile SeqSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final Function1 mapping;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Mapped.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Mapped.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Mapped.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Mapped.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Mapped.class..init.(this);
                    mapping = f$1;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newZipped(ParSeqViewLike $this, GenIterable that)
                {
                    return $this. new Zipped(that) {

                        public SeqSplitter.Zipped splitter()
                        {
                            return Zipped.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Zipped.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
                        }

                        public ParSeq otherPar()
                        {
                            return ParIterableViewLike.Zipped.class.otherPar(this);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        private Seq thatSeq$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 1) == 0)
                            {
                                thatSeq = scala.collection.GenSeqViewLike.Zipped.class.thatSeq(this);
                                bitmap$0 = (byte)(bitmap$0 | 1);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return thatSeq;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Seq thatSeq()
                        {
                            return (byte)(bitmap$0 & 1) != 0 ? thatSeq : thatSeq$lzycompute();
                        }

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Zipped.class.length(this);
                        }

                        public Tuple2 apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Zipped.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenIterableViewLike.Zipped.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls6 _lcls6 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 2) == 0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = (byte)(bitmap$0 | 2);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls6;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return (byte)(bitmap$0 & 2) != 0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public GenIterable other()
                        {
                            return other;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Zipped$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Object apply(int i)
                        {
                            return apply(i);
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile SeqSplitter splitter()
                        {
                            return splitter();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final GenIterable other;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Seq thatSeq;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile byte bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Zipped.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Zipped.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Zipped.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Zipped.class..init.(this);
                    other = that$2;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newZippedAll(ParSeqViewLike $this, GenIterable that, Object _thisElem, Object _thatElem)
                {
                    return $this. new ZippedAll(that, _thisElem, _thatElem) {

                        public SeqSplitter splitter()
                        {
                            return ZippedAll.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return ZippedAll.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
                        }

                        public ParSeq otherPar()
                        {
                            return ParIterableViewLike.ZippedAll.class.otherPar(this);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls7 _lcls7 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls7;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls7 _lcls7 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls7;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        private Seq thatSeq$lzycompute()
                        {
                            .anon._cls7 _lcls7 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 1) == 0)
                            {
                                thatSeq = scala.collection.GenSeqViewLike.ZippedAll.class.thatSeq(this);
                                bitmap$0 = (byte)(bitmap$0 | 1);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return thatSeq;
                            _lcls7;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Seq thatSeq()
                        {
                            return (byte)(bitmap$0 & 1) != 0 ? thatSeq : thatSeq$lzycompute();
                        }

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.ZippedAll.class.length(this);
                        }

                        public Tuple2 apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.ZippedAll.class.apply(this, idx);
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

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenIterableViewLike.ZippedAll.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls7 _lcls7 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 2) == 0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = (byte)(bitmap$0 | 2);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls7;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return (byte)(bitmap$0 & 2) != 0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public GenIterable other()
                        {
                            return other;
                        }

                        public Object thisElem()
                        {
                            return thisElem;
                        }

                        public Object thatElem()
                        {
                            return thatElem;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$ZippedAll$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
                        }

                        public volatile Object apply(int i)
                        {
                            return apply(i);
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableView seq()
                        {
                            return seq();
                        }

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final GenIterable other;
                        private final Object thisElem;
                        private final Object thatElem;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Seq thatSeq;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile byte bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.ZippedAll.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.ZippedAll.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.ZippedAll.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    ZippedAll.class..init.(this);
                    other = that$3;
                    thisElem = _thisElem$1;
                    thatElem = _thatElem$1;
                    return;
                }
            }
                    }
;
                }

                public static Transformed newReversed(ParSeqViewLike $this)
                {
                    return $this. new Reversed() {

                        public SeqSplitter splitter()
                        {
                            return Reversed.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Reversed.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls8 _lcls8 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls8;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls8 _lcls8 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls8;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Reversed.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Reversed.class.apply(this, idx);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenSeqViewLike.Reversed.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls8 _lcls8 = this;
                            JVM INSTR monitorenter ;
                            if(!bitmap$0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = true;
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls8;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return bitmap$0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Reversed$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Reversed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile boolean bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Reversed.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    Transformed.class..init.(this);
                    Reversed.class..init.(this);
                    return;
                }
            }
                    }
;
                }

                public static Transformed newPatched(ParSeqViewLike $this, int _from, GenSeq _patch, int _replaced)
                {
                    return $this. new Patched(_from, _patch, _replaced) {

                        public ParSeq patchPar()
                        {
                            return Patched.class.patchPar(this);
                        }

                        public SeqSplitter splitter()
                        {
                            return Patched.class.splitter(this);
                        }

                        public SeqView seq()
                        {
                            return Patched.class.seq(this);
                        }

                        public SeqSplitter iterator()
                        {
                            return Transformed.class.iterator(this);
                        }

                        public int size()
                        {
                            return Transformed.class.size(this);
                        }

                        public Transformed newPrepended(Object elem)
                        {
                            return class.newPrepended(this, elem);
                        }

                        public Transformed newSliced(SliceInterval _endpoints)
                        {
                            return class.newSliced(this, _endpoints);
                        }

                        public Transformed newAppended(GenTraversable that)
                        {
                            return class.newAppended(this, that);
                        }

                        public Transformed newForced(Function0 xs)
                        {
                            return class.newForced(this, xs);
                        }

                        public Transformed newMapped(Function1 f)
                        {
                            return class.newMapped(this, f);
                        }

                        public Transformed newZipped(GenIterable that)
                        {
                            return class.newZipped(this, that);
                        }

                        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return class.newZippedAll(this, that, _thisElem, _thatElem);
                        }

                        public Transformed newReversed()
                        {
                            return class.newReversed(this);
                        }

                        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
                        {
                            return class.newPatched(this, _from, _patch, _replaced);
                        }

                        public ParSeqView slice(int from, int until)
                        {
                            return class.slice(this, from, until);
                        }

                        public ParSeqView take(int n)
                        {
                            return class.take(this, n);
                        }

                        public ParSeqView drop(int n)
                        {
                            return class.drop(this, n);
                        }

                        public Tuple2 splitAt(int n)
                        {
                            return class.splitAt(this, n);
                        }

                        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
                        {
                            return class..plus.plus(this, xs, bf);
                        }

                        public Object $colon$plus(Object elem, CanBuildFrom bf)
                        {
                            return class..colon.plus(this, elem, bf);
                        }

                        public Object map(Function1 f, CanBuildFrom bf)
                        {
                            return class.map(this, f, bf);
                        }

                        public Object zip(GenIterable that, CanBuildFrom bf)
                        {
                            return class.zip(this, that, bf);
                        }

                        public Object zipWithIndex(CanBuildFrom bf)
                        {
                            return class.zipWithIndex(this, bf);
                        }

                        public ParSeqView reverse()
                        {
                            return class.reverse(this);
                        }

                        public Object reverseMap(Function1 f, CanBuildFrom bf)
                        {
                            return class.reverseMap(this, f, bf);
                        }

                        public Object updated(int index, Object elem, CanBuildFrom bf)
                        {
                            return class.updated(this, index, elem, bf);
                        }

                        public Object padTo(int len, Object elem, CanBuildFrom bf)
                        {
                            return class.padTo(this, len, elem, bf);
                        }

                        public Object $plus$colon(Object elem, CanBuildFrom bf)
                        {
                            return class..plus.colon(this, elem, bf);
                        }

                        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
                        {
                            return class.patch(this, from, patch, replace, bf);
                        }

                        public Object collect(PartialFunction pf, CanBuildFrom bf)
                        {
                            return class.collect(this, pf, bf);
                        }

                        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanLeft(this, z, op, bf);
                        }

                        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return class.scanRight(this, z, op, bf);
                        }

                        public ParMap groupBy(Function1 f)
                        {
                            return class.groupBy(this, f);
                        }

                        public Object force(CanBuildFrom bf)
                        {
                            return class.force(this, bf);
                        }

                        public GenericCompanion companion()
                        {
                            return ParSeq.class.companion(this);
                        }

                        public String toString()
                        {
                            return ParSeq.class.toString(this);
                        }

                        public String stringPrefix()
                        {
                            return ParSeq.class.stringPrefix(this);
                        }

                        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zip(this, that, bf);
                        }

                        public int segmentLength(Function1 p, int from)
                        {
                            return ParSeqLike.class.segmentLength(this, p, from);
                        }

                        public int indexWhere(Function1 p, int from)
                        {
                            return ParSeqLike.class.indexWhere(this, p, from);
                        }

                        public int lastIndexWhere(Function1 p, int end)
                        {
                            return ParSeqLike.class.lastIndexWhere(this, p, end);
                        }

                        public boolean startsWith(GenSeq that, int offset)
                        {
                            return ParSeqLike.class.startsWith(this, that, offset);
                        }

                        public boolean sameElements(GenIterable that)
                        {
                            return ParSeqLike.class.sameElements(this, that);
                        }

                        public boolean endsWith(GenSeq that)
                        {
                            return ParSeqLike.class.endsWith(this, that);
                        }

                        public boolean corresponds(GenSeq that, Function2 p)
                        {
                            return ParSeqLike.class.corresponds(this, that, p);
                        }

                        public ParSeq diff(GenSeq that)
                        {
                            return ParSeqLike.class.diff(this, that);
                        }

                        public ParSeq intersect(GenSeq that)
                        {
                            return ParSeqLike.class.intersect(this, that);
                        }

                        public ParSeq distinct()
                        {
                            return ParSeqLike.class.distinct(this);
                        }

                        public ParSeq toSeq()
                        {
                            return ParSeqLike.class.toSeq(this);
                        }

                        public ParSeqView view()
                        {
                            return ParSeqLike.class.view(this);
                        }

                        public SeqSplitter down(IterableSplitter p)
                        {
                            return ParSeqLike.class.down(this, p);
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

                        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
                        {
                            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

                        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
                        {
                            return scala$collection$parallel$ParIterableLike$$_tasksupport;
                        }

                        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
                        {
                            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
                        }

                        private ParIterableLike.ScanNode. ScanNode$lzycompute()
                        {
                            .anon._cls9 _lcls9 = this;
                            JVM INSTR monitorenter ;
                            if(ScanNode$module == null)
                                ScanNode$module = new ParIterableLike.ScanNode.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanNode$module;
                            _lcls9;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanNode. ScanNode()
                        {
                            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
                        }

                        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
                        {
                            .anon._cls9 _lcls9 = this;
                            JVM INSTR monitorenter ;
                            if(ScanLeaf$module == null)
                                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
                            this;
                            JVM INSTR monitorexit ;
                            return ScanLeaf$module;
                            _lcls9;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public ParIterableLike.ScanLeaf. ScanLeaf()
                        {
                            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
                        }

                        public void initTaskSupport()
                        {
                            ParIterableLike.class.initTaskSupport(this);
                        }

                        public TaskSupport tasksupport()
                        {
                            return ParIterableLike.class.tasksupport(this);
                        }

                        public void tasksupport_$eq(TaskSupport ts)
                        {
                            ParIterableLike.class.tasksupport_$eq(this, ts);
                        }

                        public ParIterable repr()
                        {
                            return ParIterableLike.class.repr(this);
                        }

                        public final boolean isTraversableAgain()
                        {
                            return ParIterableLike.class.isTraversableAgain(this);
                        }

                        public boolean hasDefiniteSize()
                        {
                            return ParIterableLike.class.hasDefiniteSize(this);
                        }

                        public boolean isEmpty()
                        {
                            return ParIterableLike.class.isEmpty(this);
                        }

                        public boolean nonEmpty()
                        {
                            return ParIterableLike.class.nonEmpty(this);
                        }

                        public Object head()
                        {
                            return ParIterableLike.class.head(this);
                        }

                        public Option headOption()
                        {
                            return ParIterableLike.class.headOption(this);
                        }

                        public ParIterable tail()
                        {
                            return ParIterableLike.class.tail(this);
                        }

                        public Object last()
                        {
                            return ParIterableLike.class.last(this);
                        }

                        public Option lastOption()
                        {
                            return ParIterableLike.class.lastOption(this);
                        }

                        public ParIterable init()
                        {
                            return ParIterableLike.class.init(this);
                        }

                        public ParIterable par()
                        {
                            return ParIterableLike.class.par(this);
                        }

                        public boolean isStrictSplitterCollection()
                        {
                            return ParIterableLike.class.isStrictSplitterCollection(this);
                        }

                        public Combiner reuse(Option oldc, Combiner newc)
                        {
                            return ParIterableLike.class.reuse(this, oldc, newc);
                        }

                        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
                        {
                            return ParIterableLike.class.task2ops(this, tsk);
                        }

                        public ParIterableLike.NonDivisible wrap(Function0 body)
                        {
                            return ParIterableLike.class.wrap(this, body);
                        }

                        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
                        {
                            return ParIterableLike.class.delegatedSignalling2ops(this, it);
                        }

                        public ParIterableLike.BuilderOps builder2ops(Builder cb)
                        {
                            return ParIterableLike.class.builder2ops(this, cb);
                        }

                        public CanBuildFrom bf2seq(CanBuildFrom bf)
                        {
                            return ParIterableLike.class.bf2seq(this, bf);
                        }

                        public ParIterable sequentially(Function1 b)
                        {
                            return ParIterableLike.class.sequentially(this, b);
                        }

                        public String mkString(String start, String sep, String end)
                        {
                            return ParIterableLike.class.mkString(this, start, sep, end);
                        }

                        public String mkString(String sep)
                        {
                            return ParIterableLike.class.mkString(this, sep);
                        }

                        public String mkString()
                        {
                            return ParIterableLike.class.mkString(this);
                        }

                        public boolean canEqual(Object other)
                        {
                            return ParIterableLike.class.canEqual(this, other);
                        }

                        public Object reduce(Function2 op)
                        {
                            return ParIterableLike.class.reduce(this, op);
                        }

                        public Option reduceOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceOption(this, op);
                        }

                        public Object fold(Object z, Function2 op)
                        {
                            return ParIterableLike.class.fold(this, z, op);
                        }

                        public Object aggregate(Object z, Function2 seqop, Function2 combop)
                        {
                            return ParIterableLike.class.aggregate(this, z, seqop, combop);
                        }

                        public Object foldLeft(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldLeft(this, z, op);
                        }

                        public Object foldRight(Object z, Function2 op)
                        {
                            return ParIterableLike.class.foldRight(this, z, op);
                        }

                        public Object reduceLeft(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeft(this, op);
                        }

                        public Object reduceRight(Function2 op)
                        {
                            return ParIterableLike.class.reduceRight(this, op);
                        }

                        public Option reduceLeftOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceLeftOption(this, op);
                        }

                        public Option reduceRightOption(Function2 op)
                        {
                            return ParIterableLike.class.reduceRightOption(this, op);
                        }

                        public int count(Function1 p)
                        {
                            return ParIterableLike.class.count(this, p);
                        }

                        public Object sum(Numeric num)
                        {
                            return ParIterableLike.class.sum(this, num);
                        }

                        public Object product(Numeric num)
                        {
                            return ParIterableLike.class.product(this, num);
                        }

                        public Object min(Ordering ord)
                        {
                            return ParIterableLike.class.min(this, ord);
                        }

                        public Object max(Ordering ord)
                        {
                            return ParIterableLike.class.max(this, ord);
                        }

                        public Object maxBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.maxBy(this, f, cmp);
                        }

                        public Object minBy(Function1 f, Ordering cmp)
                        {
                            return ParIterableLike.class.minBy(this, f, cmp);
                        }

                        public boolean forall(Function1 pred)
                        {
                            return ParIterableLike.class.forall(this, pred);
                        }

                        public boolean exists(Function1 pred)
                        {
                            return ParIterableLike.class.exists(this, pred);
                        }

                        public Option find(Function1 pred)
                        {
                            return ParIterableLike.class.find(this, pred);
                        }

                        public CombinerFactory combinerFactory()
                        {
                            return ParIterableLike.class.combinerFactory(this);
                        }

                        public CombinerFactory combinerFactory(Function0 cbf)
                        {
                            return ParIterableLike.class.combinerFactory(this, cbf);
                        }

                        public Object scan(Object z, Function2 op, CanBuildFrom bf)
                        {
                            return ParIterableLike.class.scan(this, z, op, bf);
                        }

                        public void copyToArray(Object xs)
                        {
                            ParIterableLike.class.copyToArray(this, xs);
                        }

                        public void copyToArray(Object xs, int start)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start);
                        }

                        public void copyToArray(Object xs, int start, int len)
                        {
                            ParIterableLike.class.copyToArray(this, xs, start, len);
                        }

                        public Object toParCollection(Function0 cbf)
                        {
                            return ParIterableLike.class.toParCollection(this, cbf);
                        }

                        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toParMap(this, cbf, ev);
                        }

                        public Object toArray(ClassTag evidence$1)
                        {
                            return ParIterableLike.class.toArray(this, evidence$1);
                        }

                        public List toList()
                        {
                            return ParIterableLike.class.toList(this);
                        }

                        public IndexedSeq toIndexedSeq()
                        {
                            return ParIterableLike.class.toIndexedSeq(this);
                        }

                        public Stream toStream()
                        {
                            return ParIterableLike.class.toStream(this);
                        }

                        public Iterator toIterator()
                        {
                            return ParIterableLike.class.toIterator(this);
                        }

                        public Buffer toBuffer()
                        {
                            return ParIterableLike.class.toBuffer(this);
                        }

                        public GenTraversable toTraversable()
                        {
                            return ParIterableLike.class.toTraversable(this);
                        }

                        public ParIterable toIterable()
                        {
                            return ParIterableLike.class.toIterable(this);
                        }

                        public ParSet toSet()
                        {
                            return ParIterableLike.class.toSet(this);
                        }

                        public ParMap toMap(scala.Predef..less.colon.less ev)
                        {
                            return ParIterableLike.class.toMap(this, ev);
                        }

                        public Vector toVector()
                        {
                            return ParIterableLike.class.toVector(this);
                        }

                        public Object to(CanBuildFrom cbf)
                        {
                            return ParIterableLike.class.to(this, cbf);
                        }

                        public int scanBlockSize()
                        {
                            return ParIterableLike.class.scanBlockSize(this);
                        }

                        public Object $div$colon(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$div$colon(this, z, op);
                        }

                        public Object $colon$bslash(Object z, Function2 op)
                        {
                            return ParIterableLike.class.$colon$bslash(this, z, op);
                        }

                        public String debugInformation()
                        {
                            return ParIterableLike.class.debugInformation(this);
                        }

                        public Seq brokenInvariants()
                        {
                            return ParIterableLike.class.brokenInvariants(this);
                        }

                        public ArrayBuffer debugBuffer()
                        {
                            return ParIterableLike.class.debugBuffer(this);
                        }

                        public void debugclear()
                        {
                            ParIterableLike.class.debugclear(this);
                        }

                        public ArrayBuffer debuglog(String s)
                        {
                            return ParIterableLike.class.debuglog(this, s);
                        }

                        public void printDebugBuffer()
                        {
                            ParIterableLike.class.printDebugBuffer(this);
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

                        private int scala$collection$GenSeqViewLike$Patched$$plen$lzycompute()
                        {
                            .anon._cls9 _lcls9 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 1) == 0)
                            {
                                scala$collection$GenSeqViewLike$Patched$$plen = scala.collection.GenSeqViewLike.Patched.class.scala$collection$GenSeqViewLike$Patched$$plen(this);
                                bitmap$0 = (byte)(bitmap$0 | 1);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return scala$collection$GenSeqViewLike$Patched$$plen;
                            _lcls9;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public int scala$collection$GenSeqViewLike$Patched$$plen()
                        {
                            return (byte)(bitmap$0 & 1) != 0 ? scala$collection$GenSeqViewLike$Patched$$plen : scala$collection$GenSeqViewLike$Patched$$plen$lzycompute();
                        }

                        public int length()
                        {
                            return scala.collection.GenSeqViewLike.Patched.class.length(this);
                        }

                        public Object apply(int idx)
                        {
                            return scala.collection.GenSeqViewLike.Patched.class.apply(this, idx);
                        }

                        public final String viewIdentifier()
                        {
                            return scala.collection.GenSeqViewLike.Patched.class.viewIdentifier(this);
                        }

                        private Object underlying$lzycompute()
                        {
                            .anon._cls9 _lcls9 = this;
                            JVM INSTR monitorenter ;
                            if((byte)(bitmap$0 & 2) == 0)
                            {
                                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                                bitmap$0 = (byte)(bitmap$0 | 2);
                            }
                            this;
                            JVM INSTR monitorexit ;
                            return underlying;
                            _lcls9;
                            JVM INSTR monitorexit ;
                            throw ;
                        }

                        public Object underlying()
                        {
                            return (byte)(bitmap$0 & 2) != 0 ? underlying : underlying$lzycompute();
                        }

                        public final String viewIdString()
                        {
                            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

                        public int from()
                        {
                            return from;
                        }

                        public GenSeq patch()
                        {
                            return patch;
                        }

                        public int replaced()
                        {
                            return replaced;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Patched$$$outer()
                        {
                            return $outer;
                        }

                        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Patched$$$outer()
                        {
                            return $outer;
                        }

                        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
                        {
                            return $outer;
                        }

                        public volatile Parallel underlying()
                        {
                            return (Parallel)underlying();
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

                        public volatile GenIterable toIterable()
                        {
                            return toIterable();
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

                        public volatile ParIterableView view()
                        {
                            return view();
                        }

                        public volatile GenSeq toSeq()
                        {
                            return toSeq();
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

                        public volatile GenMap groupBy(Function1 f)
                        {
                            return groupBy(f);
                        }

                        public volatile Object reverse()
                        {
                            return reverse();
                        }

                        public volatile ParSeq reverse()
                        {
                            return reverse();
                        }

                        public volatile Object drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterable drop(int n)
                        {
                            return drop(n);
                        }

                        public volatile ParIterableView drop(int n)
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

                        public volatile ParIterableView take(int n)
                        {
                            return take(n);
                        }

                        public volatile Object slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterable slice(int unc_from, int unc_until)
                        {
                            return slice(unc_from, unc_until);
                        }

                        public volatile ParIterableView slice(int from, int until)
                        {
                            return slice(from, until);
                        }

                        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
                        {
                            return newZippedAll(that, _thisElem, _thatElem);
                        }

                        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
                        {
                            return newZipped(that);
                        }

                        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
                        {
                            return newMapped(f);
                        }

                        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
                        {
                            return newForced(xs);
                        }

                        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
                        {
                            return newAppended(that);
                        }

                        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
                        {
                            return newSliced(_endpoints);
                        }

                        public volatile Iterator iterator()
                        {
                            return iterator();
                        }

                        public volatile Splitter iterator()
                        {
                            return iterator();
                        }

                        public volatile PreciseSplitter iterator()
                        {
                            return iterator();
                        }

                        public volatile IterableSplitter iterator()
                        {
                            return iterator();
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

                        public volatile IterableSplitter splitter()
                        {
                            return splitter();
                        }

                        private final int from;
                        private final GenSeq patch;
                        private final int replaced;
                        private final ParSeqViewLike $outer;
                        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
                        private final int scala$collection$GenSeqViewLike$Patched$$plen;
                        private final Object underlying;
                        private volatile ParIterableLike.ScanNode. ScanNode$module;
                        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
                        private volatile byte bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    from = _from$1;
                    patch = _patch$1;
                    replaced = _replaced$1;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Patched.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    Transformed.class..init.(this);
                    Patched.class..init.(this);
                    return;
                }
            }
                    }
;
                }

                public static ParSeqView slice(ParSeqViewLike $this, int from, int until)
                {
                    return $this.newSliced(SliceInterval$.MODULE$.apply(from, until));
                }

                public static ParSeqView take(ParSeqViewLike $this, int n)
                {
                    return $this.newSliced(SliceInterval$.MODULE$.apply(0, n));
                }

                public static ParSeqView drop(ParSeqViewLike $this, int n)
                {
                    return $this.newSliced(SliceInterval$.MODULE$.apply(n, $this.length()));
                }

                public static Tuple2 splitAt(ParSeqViewLike $this, int n)
                {
                    return new Tuple2($this.take(n), $this.drop(n));
                }

                public static Object $plus$plus(ParSeqViewLike $this, GenTraversableOnce xs, CanBuildFrom bf)
                {
                    return $this.newAppended(xs.toTraversable());
                }

                public static Object $colon$plus(ParSeqViewLike $this, Object elem, CanBuildFrom bf)
                {
                    return $this.$plus$plus(Iterator$.MODULE$.single(elem), bf);
                }

                public static Object map(ParSeqViewLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.newMapped(f);
                }

                public static Object zip(ParSeqViewLike $this, GenIterable that, CanBuildFrom bf)
                {
                    return $this.newZippedTryParSeq(that);
                }

                public static Object zipWithIndex(ParSeqViewLike $this, CanBuildFrom bf)
                {
                    return $this.newZipped(ParRange$.MODULE$.apply(0, $this.splitter().remaining(), 1, false));
                }

                public static ParSeqView reverse(ParSeqViewLike $this)
                {
                    return $this.newReversed();
                }

                public static Object reverseMap(ParSeqViewLike $this, Function1 f, CanBuildFrom bf)
                {
                    return $this.reverse().map(f, bf);
                }

                public static Object updated(ParSeqViewLike $this, int index, Object elem, CanBuildFrom bf)
                {
                    Predef$.MODULE$.require(0 <= index && index < $this.length());
                    return $this.patch(index, List$.MODULE$.apply(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        elem
                    })))), 1, bf);
                }

                public static Object padTo(ParSeqViewLike $this, int len, Object elem, CanBuildFrom bf)
                {
                    return $this.patch($this.length(), (GenSeq)Seq$.MODULE$.fill(len - $this.length(), $this. new Serializable(elem) {

                        public final Object apply()
                        {
                            return elem$1;
                        }

                        public static final long serialVersionUID = 0L;
                        private final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
            }
                    }
), 0, bf);
                }

                public static Object $plus$colon(ParSeqViewLike $this, Object elem, CanBuildFrom bf)
                {
                    return $this.patch(0, ParArray$.MODULE$.fromTraversables(Predef$.MODULE$.genericWrapArray(new GenTraversableOnce[] {
                        Iterator$.MODULE$.single(elem)
                    })), 0, bf);
                }

                public static Object patch(ParSeqViewLike $this, int from, GenSeq patch, int replace, CanBuildFrom bf)
                {
                    return $this.newPatched(from, patch, replace);
                }

                public static Object collect(ParSeqViewLike $this, PartialFunction pf, CanBuildFrom bf)
                {
                    return ((ParSeqViewLike)$this.filter($this. new Serializable(pf) {

                        public final boolean apply(Object x)
                        {
                            return pf$1.isDefinedAt(x);
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return BoxesRunTime.boxToBoolean(apply(v1));
                        }

                        public static final long serialVersionUID = 0L;
                        private final PartialFunction pf$1;

            public 
            {
                this.pf$1 = pf$1;
                super();
            }
                    }
)).map(pf, bf);
                }

                public static Object scanLeft(ParSeqViewLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    return $this.newForced($this. new Serializable(z, op) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().scanLeft(z$1, op$1, ParSeq$.MODULE$.canBuildFrom());
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;
                        private final Object z$1;
                        private final Function2 op$1;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    this.z$1 = z$1;
                    this.op$1 = op$1;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static Object scanRight(ParSeqViewLike $this, Object z, Function2 op, CanBuildFrom bf)
                {
                    return $this.newForced($this. new Serializable(z, op) {

                        public final ParSeq apply()
                        {
                            return (ParSeq)$outer.thisParSeq().scanRight(z$2, op$2, ParSeq$.MODULE$.canBuildFrom());
                        }

                        public final volatile Object apply()
                        {
                            return apply();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;
                        private final Object z$2;
                        private final Function2 op$2;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    this.z$2 = z$2;
                    this.op$2 = op$2;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static ParMap groupBy(ParSeqViewLike $this, Function1 f)
                {
                    return (ParMap)$this.thisParSeq().groupBy(f).map($this. new Serializable() {

                        public final Tuple2 apply(Tuple2 kv)
                        {
                            return new Tuple2(kv._1(), $outer.newForced(new Serializable(kv) {

                                public final ParSeq apply()
                                {
                                    return (ParSeq)kv$1._2();
                                }

                                public final volatile Object apply()
                                {
                                    return apply();
                                }

                                public static final long serialVersionUID = 0L;
                                private final Tuple2 kv$1;

                    public 
                    {
                        this.kv$1 = kv$1;
                        super();
                    }
                            }
));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((Tuple2)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    return;
                }
            }
                    }
, ParMap$.MODULE$.canBuildFrom());
                }

                public static Object force(ParSeqViewLike $this, CanBuildFrom bf)
                {
                    return package$.MODULE$.factory2ops(bf).ifParallel($this. new Serializable() {

                        public final Object apply(CanCombineFrom pbf)
                        {
                            return $outer.tasksupport().executeAndWaitResult($outer.task2ops($outer. new Force(pbf, $outer.splitter())).mapResult(new Serializable() {

                                public final Object apply(Combiner x$1)
                                {
                                    return x$1.result();
                                }

                                public final volatile Object apply(Object v1)
                                {
                                    return apply((Combiner)v1);
                                }

                                public static final long serialVersionUID = 0L;

                            }
));
                        }

                        public final volatile Object apply(Object v1)
                        {
                            return apply((CanCombineFrom)v1);
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    super();
                    return;
                }
            }
                    }
).otherwise($this. new Serializable(bf) {

                        public final Object apply()
                        {
                            Builder b = bf$1.apply($outer.underlying());
                            b.$plus$plus$eq($outer.iterator());
                            return b.result();
                        }

                        public static final long serialVersionUID = 0L;
                        private final ParSeqViewLike $outer;
                        private final CanBuildFrom bf$1;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    this.bf$1 = bf$1;
                    super();
                    return;
                }
            }
                    }
);
                }

                public static void $init$(ParSeqViewLike parseqviewlike)
                {
                }
            }


        public SeqSplitter splitter()
        {
            return Sliced.class.splitter(this);
        }

        public SeqView seq()
        {
            return Sliced.class.seq(this);
        }

        public SeqSplitter iterator()
        {
            return Transformed.class.iterator(this);
        }

        public int size()
        {
            return Transformed.class.size(this);
        }

        public Transformed newPrepended(Object elem)
        {
            return class.newPrepended(this, elem);
        }

        public Transformed newSliced(SliceInterval _endpoints)
        {
            return class.newSliced(this, _endpoints);
        }

        public Transformed newAppended(GenTraversable that)
        {
            return class.newAppended(this, that);
        }

        public Transformed newForced(Function0 xs)
        {
            return class.newForced(this, xs);
        }

        public Transformed newMapped(Function1 f)
        {
            return class.newMapped(this, f);
        }

        public Transformed newZipped(GenIterable that)
        {
            return class.newZipped(this, that);
        }

        public Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return class.newZippedAll(this, that, _thisElem, _thatElem);
        }

        public Transformed newReversed()
        {
            return class.newReversed(this);
        }

        public Transformed newPatched(int _from, GenSeq _patch, int _replaced)
        {
            return class.newPatched(this, _from, _patch, _replaced);
        }

        public ParSeqView slice(int from, int until)
        {
            return class.slice(this, from, until);
        }

        public ParSeqView take(int n)
        {
            return class.take(this, n);
        }

        public ParSeqView drop(int n)
        {
            return class.drop(this, n);
        }

        public Tuple2 splitAt(int n)
        {
            return class.splitAt(this, n);
        }

        public Object $plus$plus(GenTraversableOnce xs, CanBuildFrom bf)
        {
            return class..plus.plus(this, xs, bf);
        }

        public Object $colon$plus(Object elem, CanBuildFrom bf)
        {
            return class..colon.plus(this, elem, bf);
        }

        public Object map(Function1 f, CanBuildFrom bf)
        {
            return class.map(this, f, bf);
        }

        public Object zip(GenIterable that, CanBuildFrom bf)
        {
            return class.zip(this, that, bf);
        }

        public Object zipWithIndex(CanBuildFrom bf)
        {
            return class.zipWithIndex(this, bf);
        }

        public ParSeqView reverse()
        {
            return class.reverse(this);
        }

        public Object reverseMap(Function1 f, CanBuildFrom bf)
        {
            return class.reverseMap(this, f, bf);
        }

        public Object updated(int index, Object elem, CanBuildFrom bf)
        {
            return class.updated(this, index, elem, bf);
        }

        public Object padTo(int len, Object elem, CanBuildFrom bf)
        {
            return class.padTo(this, len, elem, bf);
        }

        public Object $plus$colon(Object elem, CanBuildFrom bf)
        {
            return class..plus.colon(this, elem, bf);
        }

        public Object patch(int from, GenSeq patch, int replace, CanBuildFrom bf)
        {
            return class.patch(this, from, patch, replace, bf);
        }

        public Object collect(PartialFunction pf, CanBuildFrom bf)
        {
            return class.collect(this, pf, bf);
        }

        public Object scanLeft(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanLeft(this, z, op, bf);
        }

        public Object scanRight(Object z, Function2 op, CanBuildFrom bf)
        {
            return class.scanRight(this, z, op, bf);
        }

        public ParMap groupBy(Function1 f)
        {
            return class.groupBy(this, f);
        }

        public Object force(CanBuildFrom bf)
        {
            return class.force(this, bf);
        }

        public GenericCompanion companion()
        {
            return ParSeq.class.companion(this);
        }

        public String toString()
        {
            return ParSeq.class.toString(this);
        }

        public String stringPrefix()
        {
            return ParSeq.class.stringPrefix(this);
        }

        public Object scala$collection$parallel$ParSeqLike$$super$zip(GenIterable that, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zip(this, that, bf);
        }

        public int segmentLength(Function1 p, int from)
        {
            return ParSeqLike.class.segmentLength(this, p, from);
        }

        public int indexWhere(Function1 p, int from)
        {
            return ParSeqLike.class.indexWhere(this, p, from);
        }

        public int lastIndexWhere(Function1 p, int end)
        {
            return ParSeqLike.class.lastIndexWhere(this, p, end);
        }

        public boolean startsWith(GenSeq that, int offset)
        {
            return ParSeqLike.class.startsWith(this, that, offset);
        }

        public boolean sameElements(GenIterable that)
        {
            return ParSeqLike.class.sameElements(this, that);
        }

        public boolean endsWith(GenSeq that)
        {
            return ParSeqLike.class.endsWith(this, that);
        }

        public boolean corresponds(GenSeq that, Function2 p)
        {
            return ParSeqLike.class.corresponds(this, that, p);
        }

        public ParSeq diff(GenSeq that)
        {
            return ParSeqLike.class.diff(this, that);
        }

        public ParSeq intersect(GenSeq that)
        {
            return ParSeqLike.class.intersect(this, that);
        }

        public ParSeq distinct()
        {
            return ParSeqLike.class.distinct(this);
        }

        public ParSeq toSeq()
        {
            return ParSeqLike.class.toSeq(this);
        }

        public ParSeqView view()
        {
            return ParSeqLike.class.view(this);
        }

        public SeqSplitter down(IterableSplitter p)
        {
            return ParSeqLike.class.down(this, p);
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

        public Object zipAll(GenIterable that, Object thisElem, Object thatElem, CanBuildFrom bf)
        {
            return ParIterableViewLike.class.zipAll(this, that, thisElem, thatElem, bf);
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

        public TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport()
        {
            return scala$collection$parallel$ParIterableLike$$_tasksupport;
        }

        public void scala$collection$parallel$ParIterableLike$$_tasksupport_$eq(TaskSupport x$1)
        {
            scala$collection$parallel$ParIterableLike$$_tasksupport = x$1;
        }

        private ParIterableLike.ScanNode. ScanNode$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanNode$module == null)
                ScanNode$module = new ParIterableLike.ScanNode.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanNode$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanNode. ScanNode()
        {
            return ScanNode$module != null ? ScanNode$module : ScanNode$lzycompute();
        }

        private ParIterableLike.ScanLeaf. ScanLeaf$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(ScanLeaf$module == null)
                ScanLeaf$module = new ParIterableLike.ScanLeaf.(this);
            this;
            JVM INSTR monitorexit ;
            return ScanLeaf$module;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public ParIterableLike.ScanLeaf. ScanLeaf()
        {
            return ScanLeaf$module != null ? ScanLeaf$module : ScanLeaf$lzycompute();
        }

        public void initTaskSupport()
        {
            ParIterableLike.class.initTaskSupport(this);
        }

        public TaskSupport tasksupport()
        {
            return ParIterableLike.class.tasksupport(this);
        }

        public void tasksupport_$eq(TaskSupport ts)
        {
            ParIterableLike.class.tasksupport_$eq(this, ts);
        }

        public ParIterable repr()
        {
            return ParIterableLike.class.repr(this);
        }

        public final boolean isTraversableAgain()
        {
            return ParIterableLike.class.isTraversableAgain(this);
        }

        public boolean hasDefiniteSize()
        {
            return ParIterableLike.class.hasDefiniteSize(this);
        }

        public boolean isEmpty()
        {
            return ParIterableLike.class.isEmpty(this);
        }

        public boolean nonEmpty()
        {
            return ParIterableLike.class.nonEmpty(this);
        }

        public Object head()
        {
            return ParIterableLike.class.head(this);
        }

        public Option headOption()
        {
            return ParIterableLike.class.headOption(this);
        }

        public ParIterable tail()
        {
            return ParIterableLike.class.tail(this);
        }

        public Object last()
        {
            return ParIterableLike.class.last(this);
        }

        public Option lastOption()
        {
            return ParIterableLike.class.lastOption(this);
        }

        public ParIterable init()
        {
            return ParIterableLike.class.init(this);
        }

        public ParIterable par()
        {
            return ParIterableLike.class.par(this);
        }

        public boolean isStrictSplitterCollection()
        {
            return ParIterableLike.class.isStrictSplitterCollection(this);
        }

        public Combiner reuse(Option oldc, Combiner newc)
        {
            return ParIterableLike.class.reuse(this, oldc, newc);
        }

        public ParIterableLike.TaskOps task2ops(ParIterableLike.StrictSplitterCheckTask tsk)
        {
            return ParIterableLike.class.task2ops(this, tsk);
        }

        public ParIterableLike.NonDivisible wrap(Function0 body)
        {
            return ParIterableLike.class.wrap(this, body);
        }

        public ParIterableLike.SignallingOps delegatedSignalling2ops(DelegatedSignalling it)
        {
            return ParIterableLike.class.delegatedSignalling2ops(this, it);
        }

        public ParIterableLike.BuilderOps builder2ops(Builder cb)
        {
            return ParIterableLike.class.builder2ops(this, cb);
        }

        public CanBuildFrom bf2seq(CanBuildFrom bf)
        {
            return ParIterableLike.class.bf2seq(this, bf);
        }

        public ParIterable sequentially(Function1 b)
        {
            return ParIterableLike.class.sequentially(this, b);
        }

        public String mkString(String start, String sep, String end)
        {
            return ParIterableLike.class.mkString(this, start, sep, end);
        }

        public String mkString(String sep)
        {
            return ParIterableLike.class.mkString(this, sep);
        }

        public String mkString()
        {
            return ParIterableLike.class.mkString(this);
        }

        public boolean canEqual(Object other)
        {
            return ParIterableLike.class.canEqual(this, other);
        }

        public Object reduce(Function2 op)
        {
            return ParIterableLike.class.reduce(this, op);
        }

        public Option reduceOption(Function2 op)
        {
            return ParIterableLike.class.reduceOption(this, op);
        }

        public Object fold(Object z, Function2 op)
        {
            return ParIterableLike.class.fold(this, z, op);
        }

        public Object aggregate(Object z, Function2 seqop, Function2 combop)
        {
            return ParIterableLike.class.aggregate(this, z, seqop, combop);
        }

        public Object foldLeft(Object z, Function2 op)
        {
            return ParIterableLike.class.foldLeft(this, z, op);
        }

        public Object foldRight(Object z, Function2 op)
        {
            return ParIterableLike.class.foldRight(this, z, op);
        }

        public Object reduceLeft(Function2 op)
        {
            return ParIterableLike.class.reduceLeft(this, op);
        }

        public Object reduceRight(Function2 op)
        {
            return ParIterableLike.class.reduceRight(this, op);
        }

        public Option reduceLeftOption(Function2 op)
        {
            return ParIterableLike.class.reduceLeftOption(this, op);
        }

        public Option reduceRightOption(Function2 op)
        {
            return ParIterableLike.class.reduceRightOption(this, op);
        }

        public int count(Function1 p)
        {
            return ParIterableLike.class.count(this, p);
        }

        public Object sum(Numeric num)
        {
            return ParIterableLike.class.sum(this, num);
        }

        public Object product(Numeric num)
        {
            return ParIterableLike.class.product(this, num);
        }

        public Object min(Ordering ord)
        {
            return ParIterableLike.class.min(this, ord);
        }

        public Object max(Ordering ord)
        {
            return ParIterableLike.class.max(this, ord);
        }

        public Object maxBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.maxBy(this, f, cmp);
        }

        public Object minBy(Function1 f, Ordering cmp)
        {
            return ParIterableLike.class.minBy(this, f, cmp);
        }

        public boolean forall(Function1 pred)
        {
            return ParIterableLike.class.forall(this, pred);
        }

        public boolean exists(Function1 pred)
        {
            return ParIterableLike.class.exists(this, pred);
        }

        public Option find(Function1 pred)
        {
            return ParIterableLike.class.find(this, pred);
        }

        public CombinerFactory combinerFactory()
        {
            return ParIterableLike.class.combinerFactory(this);
        }

        public CombinerFactory combinerFactory(Function0 cbf)
        {
            return ParIterableLike.class.combinerFactory(this, cbf);
        }

        public Object scan(Object z, Function2 op, CanBuildFrom bf)
        {
            return ParIterableLike.class.scan(this, z, op, bf);
        }

        public void copyToArray(Object xs)
        {
            ParIterableLike.class.copyToArray(this, xs);
        }

        public void copyToArray(Object xs, int start)
        {
            ParIterableLike.class.copyToArray(this, xs, start);
        }

        public void copyToArray(Object xs, int start, int len)
        {
            ParIterableLike.class.copyToArray(this, xs, start, len);
        }

        public Object toParCollection(Function0 cbf)
        {
            return ParIterableLike.class.toParCollection(this, cbf);
        }

        public Object toParMap(Function0 cbf, scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toParMap(this, cbf, ev);
        }

        public Object toArray(ClassTag evidence$1)
        {
            return ParIterableLike.class.toArray(this, evidence$1);
        }

        public List toList()
        {
            return ParIterableLike.class.toList(this);
        }

        public IndexedSeq toIndexedSeq()
        {
            return ParIterableLike.class.toIndexedSeq(this);
        }

        public Stream toStream()
        {
            return ParIterableLike.class.toStream(this);
        }

        public Iterator toIterator()
        {
            return ParIterableLike.class.toIterator(this);
        }

        public Buffer toBuffer()
        {
            return ParIterableLike.class.toBuffer(this);
        }

        public GenTraversable toTraversable()
        {
            return ParIterableLike.class.toTraversable(this);
        }

        public ParIterable toIterable()
        {
            return ParIterableLike.class.toIterable(this);
        }

        public ParSet toSet()
        {
            return ParIterableLike.class.toSet(this);
        }

        public ParMap toMap(scala.Predef..less.colon.less ev)
        {
            return ParIterableLike.class.toMap(this, ev);
        }

        public Vector toVector()
        {
            return ParIterableLike.class.toVector(this);
        }

        public Object to(CanBuildFrom cbf)
        {
            return ParIterableLike.class.to(this, cbf);
        }

        public int scanBlockSize()
        {
            return ParIterableLike.class.scanBlockSize(this);
        }

        public Object $div$colon(Object z, Function2 op)
        {
            return ParIterableLike.class.$div$colon(this, z, op);
        }

        public Object $colon$bslash(Object z, Function2 op)
        {
            return ParIterableLike.class.$colon$bslash(this, z, op);
        }

        public String debugInformation()
        {
            return ParIterableLike.class.debugInformation(this);
        }

        public Seq brokenInvariants()
        {
            return ParIterableLike.class.brokenInvariants(this);
        }

        public ArrayBuffer debugBuffer()
        {
            return ParIterableLike.class.debugBuffer(this);
        }

        public void debugclear()
        {
            ParIterableLike.class.debugclear(this);
        }

        public ArrayBuffer debuglog(String s)
        {
            return ParIterableLike.class.debuglog(this, s);
        }

        public void printDebugBuffer()
        {
            ParIterableLike.class.printDebugBuffer(this);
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

        public int length()
        {
            return scala.collection.GenSeqViewLike.Sliced.class.length(this);
        }

        public Object apply(int idx)
        {
            return scala.collection.GenSeqViewLike.Sliced.class.apply(this, idx);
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

        public int from()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.from(this);
        }

        public int until()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.until(this);
        }

        public final String viewIdentifier()
        {
            return scala.collection.GenTraversableViewLike.Sliced.class.viewIdentifier(this);
        }

        private Object underlying$lzycompute()
        {
            .anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                underlying = scala.collection.GenTraversableViewLike.Transformed.class.underlying(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return underlying;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public Object underlying()
        {
            return bitmap$0 ? underlying : underlying$lzycompute();
        }

        public final String viewIdString()
        {
            return scala.collection.GenTraversableViewLike.Transformed.class.viewIdString(this);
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

        public SliceInterval endpoints()
        {
            return endpoints;
        }

        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public ParSeqViewLike scala$collection$parallel$ParSeqViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public ParIterableViewLike scala$collection$parallel$ParIterableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Transformed$$$outer()
        {
            return $outer;
        }

        public volatile Parallel underlying()
        {
            return (Parallel)underlying();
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

        public volatile GenIterable toIterable()
        {
            return toIterable();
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

        public volatile ParIterableView view()
        {
            return view();
        }

        public volatile GenSeq toSeq()
        {
            return toSeq();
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

        public volatile GenMap groupBy(Function1 f)
        {
            return groupBy(f);
        }

        public volatile Object reverse()
        {
            return reverse();
        }

        public volatile ParSeq reverse()
        {
            return reverse();
        }

        public volatile Object drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterable drop(int n)
        {
            return drop(n);
        }

        public volatile ParIterableView drop(int n)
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

        public volatile ParIterableView take(int n)
        {
            return take(n);
        }

        public volatile Object slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterable slice(int unc_from, int unc_until)
        {
            return slice(unc_from, unc_until);
        }

        public volatile ParIterableView slice(int from, int until)
        {
            return slice(from, until);
        }

        public volatile ParIterableViewLike.Transformed newZippedAll(GenIterable that, Object _thisElem, Object _thatElem)
        {
            return newZippedAll(that, _thisElem, _thatElem);
        }

        public volatile ParIterableViewLike.Transformed newZipped(GenIterable that)
        {
            return newZipped(that);
        }

        public volatile ParIterableViewLike.Transformed newMapped(Function1 f)
        {
            return newMapped(f);
        }

        public volatile ParIterableViewLike.Transformed newForced(Function0 xs)
        {
            return newForced(xs);
        }

        public volatile ParIterableViewLike.Transformed newAppended(GenTraversable that)
        {
            return newAppended(that);
        }

        public volatile ParIterableViewLike.Transformed newSliced(SliceInterval _endpoints)
        {
            return newSliced(_endpoints);
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        public volatile Splitter iterator()
        {
            return iterator();
        }

        public volatile IterableSplitter iterator()
        {
            return iterator();
        }

        public volatile PreciseSplitter iterator()
        {
            return iterator();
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

        public volatile IterableView seq()
        {
            return seq();
        }

        public volatile IterableSplitter splitter()
        {
            return splitter();
        }

        private final SliceInterval endpoints;
        private final ParSeqViewLike $outer;
        private volatile transient TaskSupport scala$collection$parallel$ParIterableLike$$_tasksupport;
        private final Object underlying;
        private volatile ParIterableLike.ScanNode. ScanNode$module;
        private volatile ParIterableLike.ScanLeaf. ScanLeaf$module;
        private volatile boolean bitmap$0;

            public 
            {
                if(ParSeqViewLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ParSeqViewLike.this;
                    endpoints = _endpoints$1;
                    super();
                    scala.collection.GenTraversableOnce.class.$init$(this);
                    scala.collection.Parallelizable.class.$init$(this);
                    scala.collection.generic.GenericTraversableTemplate.class.$init$(this);
                    scala.collection.GenTraversable.class.$init$(this);
                    scala.collection.GenTraversableViewLike.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenTraversableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenIterable.class.$init$(this);
                    scala.collection.GenIterableViewLike.class.$init$(this);
                    scala.collection.GenIterableViewLike.Transformed.class.$init$(this);
                    scala.collection.GenIterableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenSeqLike.class.$init$(this);
                    scala.collection.GenSeq.class.$init$(this);
                    scala.collection.GenSeqViewLike.class.$init$(this);
                    scala.collection.GenSeqViewLike.Transformed.class.$init$(this);
                    scala.collection.GenSeqViewLike.Sliced.class.$init$(this);
                    scala.collection.generic.GenericParTemplate.class.$init$(this);
                    scala.collection.CustomParallelizable.class.$init$(this);
                    ParIterableLike.class.$init$(this);
                    ParIterable.class.$init$(this);
                    ParIterableViewLike.class.$init$(this);
                    ParIterableViewLike.Transformed.class.$init$(this);
                    ParIterableViewLike.Sliced.class.$init$(this);
                    ParSeqLike.class.$init$(this);
                    ParSeq.class.$init$(this);
                    class..init.(this);
                    Transformed.class..init.(this);
                    Sliced.class..init.(this);
                    return;
                }
            }
    }

}
