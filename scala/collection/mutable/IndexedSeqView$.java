// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeqView.scala

package scala.collection.mutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.SliceInterval;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.mutable:
//            IndexedSeqView, Builder

public final class IndexedSeqView$
{

    public CanBuildFrom canBuildFrom()
    {
        return new CanBuildFrom() {

            public scala.collection.TraversableView.NoBuilder apply(TraversableView from)
            {
                return new scala.collection.TraversableView.NoBuilder();
            }

            public scala.collection.TraversableView.NoBuilder apply()
            {
                return new scala.collection.TraversableView.NoBuilder();
            }

            public volatile Builder apply()
            {
                return apply();
            }

            public volatile Builder apply(Object from)
            {
                return apply((TraversableView)from);
            }

        }
;
    }

    public CanBuildFrom arrCanBuildFrom()
    {
        return new CanBuildFrom() {

            public scala.collection.TraversableView.NoBuilder apply(TraversableView from)
            {
                return new scala.collection.TraversableView.NoBuilder();
            }

            public scala.collection.TraversableView.NoBuilder apply()
            {
                return new scala.collection.TraversableView.NoBuilder();
            }

            public volatile Builder apply()
            {
                return apply();
            }

            public volatile Builder apply(Object from)
            {
                return apply((TraversableView)from);
            }

        }
;
    }

    private IndexedSeqView$()
    {
    }

    public static final IndexedSeqView$ MODULE$ = this;

    static 
    {
        new IndexedSeqView$();
    }

    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$1

/* anonymous class */
    public class anon._cls1 extends IndexedSeqView.AbstractTransformed
        implements IndexedSeqView.Filtered
    {

        public void update(int idx, Object elem)
        {
            IndexedSeqView.Filtered.class.update(this, idx, elem);
        }

        private int[] index$lzycompute()
        {
            anon._cls1 _lcls1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                index = scala.collection.GenSeqViewLike.Filtered.class.index(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return index;
            _lcls1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public int[] index()
        {
            return bitmap$0 ? index : index$lzycompute();
        }

        public int length()
        {
            return scala.collection.GenSeqViewLike.Filtered.class.length(this);
        }

        public Object apply(int idx)
        {
            return scala.collection.GenSeqViewLike.Filtered.class.apply(this, idx);
        }

        public Iterator iterator()
        {
            return scala.collection.GenIterableViewLike.Filtered.class.iterator(this);
        }

        public void foreach(Function1 f)
        {
            scala.collection.GenTraversableViewLike.Filtered.class.foreach(this, f);
        }

        public final String viewIdentifier()
        {
            return scala.collection.GenTraversableViewLike.Filtered.class.viewIdentifier(this);
        }

        public Function1 pred()
        {
            return pred;
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$Filtered$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$Filtered$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Filtered$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Filtered$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final Function1 pred;
        private final IndexedSeqView $outer;
        private final int index[];
        private volatile boolean bitmap$0;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    pred = p$1;
                    super($outer);
                    scala.collection.GenTraversableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenIterableViewLike.Filtered.class.$init$(this);
                    scala.collection.GenSeqViewLike.Filtered.class.$init$(this);
                    IndexedSeqView.Filtered.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$2

/* anonymous class */
    public class anon._cls2 extends IndexedSeqView.AbstractTransformed
        implements IndexedSeqView.Sliced
    {

        public int length()
        {
            return IndexedSeqView.Sliced.class.length(this);
        }

        public void update(int idx, Object elem)
        {
            IndexedSeqView.Sliced.class.update(this, idx, elem);
        }

        public Object apply(int idx)
        {
            return scala.collection.GenSeqViewLike.Sliced.class.apply(this, idx);
        }

        public void foreach(Function1 f)
        {
            scala.collection.GenSeqViewLike.Sliced.class.foreach(this, f);
        }

        public Iterator iterator()
        {
            return scala.collection.GenSeqViewLike.Sliced.class.iterator(this);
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

        public SliceInterval endpoints()
        {
            return endpoints;
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$Sliced$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$Sliced$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final SliceInterval endpoints;
        private final IndexedSeqView $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    endpoints = _endpoints$1;
                    super($outer);
                    scala.collection.GenTraversableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenIterableViewLike.Sliced.class.$init$(this);
                    scala.collection.GenSeqViewLike.Sliced.class.$init$(this);
                    IndexedSeqView.Sliced.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$3

/* anonymous class */
    public class anon._cls3 extends IndexedSeqView.AbstractTransformed
        implements IndexedSeqView.DroppedWhile
    {

        public void update(int idx, Object elem)
        {
            IndexedSeqView.DroppedWhile.class.update(this, idx, elem);
        }

        private int start$lzycompute()
        {
            anon._cls3 _lcls3 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                start = scala.collection.GenSeqViewLike.DroppedWhile.class.start(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return start;
            _lcls3;
            JVM INSTR monitorexit ;
            throw ;
        }

        public int start()
        {
            return bitmap$0 ? start : start$lzycompute();
        }

        public int length()
        {
            return scala.collection.GenSeqViewLike.DroppedWhile.class.length(this);
        }

        public Object apply(int idx)
        {
            return scala.collection.GenSeqViewLike.DroppedWhile.class.apply(this, idx);
        }

        public Iterator iterator()
        {
            return scala.collection.GenIterableViewLike.DroppedWhile.class.iterator(this);
        }

        public void foreach(Function1 f)
        {
            scala.collection.GenTraversableViewLike.DroppedWhile.class.foreach(this, f);
        }

        public final String viewIdentifier()
        {
            return scala.collection.GenTraversableViewLike.DroppedWhile.class.viewIdentifier(this);
        }

        public Function1 pred()
        {
            return pred;
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$DroppedWhile$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$DroppedWhile$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$DroppedWhile$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$DroppedWhile$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final Function1 pred;
        private final IndexedSeqView $outer;
        private final int start;
        private volatile boolean bitmap$0;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    pred = p$2;
                    super($outer);
                    scala.collection.GenTraversableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.DroppedWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.DroppedWhile.class.$init$(this);
                    IndexedSeqView.DroppedWhile.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$4

/* anonymous class */
    public class anon._cls4 extends IndexedSeqView.AbstractTransformed
        implements IndexedSeqView.TakenWhile
    {

        public void update(int idx, Object elem)
        {
            IndexedSeqView.TakenWhile.class.update(this, idx, elem);
        }

        private int len$lzycompute()
        {
            anon._cls4 _lcls4 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                len = scala.collection.GenSeqViewLike.TakenWhile.class.len(this);
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return len;
            _lcls4;
            JVM INSTR monitorexit ;
            throw ;
        }

        public int len()
        {
            return bitmap$0 ? len : len$lzycompute();
        }

        public int length()
        {
            return scala.collection.GenSeqViewLike.TakenWhile.class.length(this);
        }

        public Object apply(int idx)
        {
            return scala.collection.GenSeqViewLike.TakenWhile.class.apply(this, idx);
        }

        public Iterator iterator()
        {
            return scala.collection.GenIterableViewLike.TakenWhile.class.iterator(this);
        }

        public void foreach(Function1 f)
        {
            scala.collection.GenTraversableViewLike.TakenWhile.class.foreach(this, f);
        }

        public final String viewIdentifier()
        {
            return scala.collection.GenTraversableViewLike.TakenWhile.class.viewIdentifier(this);
        }

        public Function1 pred()
        {
            return pred;
        }

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$TakenWhile$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$TakenWhile$$$outer()
        {
            return $outer;
        }

        public GenIterableViewLike scala$collection$GenIterableViewLike$TakenWhile$$$outer()
        {
            return $outer;
        }

        public GenTraversableViewLike scala$collection$GenTraversableViewLike$TakenWhile$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final Function1 pred;
        private final IndexedSeqView $outer;
        private final int len;
        private volatile boolean bitmap$0;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    pred = p$3;
                    super($outer);
                    scala.collection.GenTraversableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenIterableViewLike.TakenWhile.class.$init$(this);
                    scala.collection.GenSeqViewLike.TakenWhile.class.$init$(this);
                    IndexedSeqView.TakenWhile.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/IndexedSeqView$$anon$5

/* anonymous class */
    public class anon._cls5 extends IndexedSeqView.AbstractTransformed
        implements IndexedSeqView.Reversed
    {

        public void update(int idx, Object elem)
        {
            IndexedSeqView.Reversed.class.update(this, idx, elem);
        }

        public Iterator iterator()
        {
            return scala.collection.GenSeqViewLike.Reversed.class.iterator(this);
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

        public IndexedSeqView scala$collection$mutable$IndexedSeqView$Reversed$$$outer()
        {
            return $outer;
        }

        public GenSeqViewLike scala$collection$GenSeqViewLike$Reversed$$$outer()
        {
            return $outer;
        }

        public volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        private final IndexedSeqView $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super($outer);
                    scala.collection.GenSeqViewLike.Reversed.class.$init$(this);
                    IndexedSeqView.Reversed.class.$init$(this);
                    return;
                }
            }
    }

}
