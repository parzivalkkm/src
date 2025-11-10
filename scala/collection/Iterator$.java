// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Iterator.scala

package scala.collection;

import scala.*;
import scala.collection.immutable.Stream;
import scala.collection.mutable.ArrayBuffer;
import scala.collection.mutable.MutableList;
import scala.collection.mutable.Queue;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            Seq, Iterator, TraversableOnce, AbstractIterator, 
//            BufferedIterator, IndexedSeqLike, GenTraversable, GenTraversableOnce, 
//            LinearSeqLike

public final class Iterator$
{

    public TraversableOnce.BufferedCanBuildFrom IteratorCanBuildFrom()
    {
        return new TraversableOnce.BufferedCanBuildFrom() {

            public Iterator bufferToColl(ArrayBuffer coll)
            {
                return coll.iterator();
            }

            public Iterator traversableToColl(GenTraversable t)
            {
                return t.toIterator();
            }

            public volatile TraversableOnce traversableToColl(GenTraversable t)
            {
                return traversableToColl(t);
            }

            public volatile TraversableOnce bufferToColl(ArrayBuffer buff)
            {
                return bufferToColl(buff);
            }

        }
;
    }

    public Iterator empty()
    {
        return empty;
    }

    public Iterator single(Object elem)
    {
        return new AbstractIterator(elem) {

            private boolean hasnext()
            {
                return hasnext;
            }

            private void hasnext_$eq(boolean x$1)
            {
                hasnext = x$1;
            }

            public boolean hasNext()
            {
                return hasnext();
            }

            public Object next()
            {
                if(!hasnext()) goto _L2; else goto _L1
_L1:
                hasnext_$eq(false);
                elem$1;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private boolean hasnext;
            private final Object elem$1;

            public 
            {
                this.elem$1 = elem$1;
                super();
                hasnext = true;
            }
        }
;
    }

    public Iterator apply(Seq elems)
    {
        return elems.iterator();
    }

    public Iterator fill(int len, Function0 elem)
    {
        return new AbstractIterator(len, elem) {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return i() < len$1;
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                i_$eq(i() + 1);
                elem$2.apply();
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private int i;
            private final int len$1;
            private final Function0 elem$2;

            public 
            {
                this.len$1 = len$1;
                this.elem$2 = elem$2;
                super();
                i = 0;
            }
        }
;
    }

    public Iterator tabulate(int end, Function1 f)
    {
        return new AbstractIterator(end, f) {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return i() < end$1;
            }

            public Object next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                Object result;
                result = f$1.apply(BoxesRunTime.boxToInteger(i()));
                i_$eq(i() + 1);
                result;
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private int i;
            private final int end$1;
            private final Function1 f$1;

            public 
            {
                this.end$1 = end$1;
                this.f$1 = f$1;
                super();
                i = 0;
            }
        }
;
    }

    public Iterator range(int start, int end)
    {
        return range(start, end, 1);
    }

    public Iterator range(int start, int end, int step)
    {
        return new AbstractIterator(start, end, step) {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return (step$1 <= 0 || i() < end$2) && (step$1 >= 0 || i() > end$2);
            }

            public int next()
            {
                if(!hasNext()) goto _L2; else goto _L1
_L1:
                int result;
                result = i();
                i_$eq(i() + step$1);
                result;
                  goto _L3
_L2:
                BoxesRunTime.unboxToInt(Iterator$.MODULE$.empty().next());
_L3:
                return;
            }

            public volatile Object next()
            {
                return BoxesRunTime.boxToInteger(next());
            }

            private int i;
            private final int end$2;
            private final int step$1;

            public 
            {
                this.end$2 = end$2;
                this.step$1 = step$1;
                super();
                if(step$1 == 0)
                {
                    throw new IllegalArgumentException("zero step");
                } else
                {
                    i = start$1;
                    return;
                }
            }
        }
;
    }

    public Iterator iterate(Object start, Function1 f)
    {
        return new AbstractIterator(start, f) {

            public boolean hasNext()
            {
                return true;
            }

            public Object next()
            {
                if(first)
                    first = false;
                else
                    acc = f$2.apply(acc);
                return acc;
            }

            private boolean first;
            private Object acc;
            private final Function1 f$2;

            public 
            {
                this.f$2 = f$2;
                super();
                first = true;
                acc = start$2;
            }
        }
;
    }

    public Iterator from(int start)
    {
        return from(start, 1);
    }

    public Iterator from(int start, int step)
    {
        return new AbstractIterator(start, step) {

            private int i()
            {
                return i;
            }

            private void i_$eq(int x$1)
            {
                i = x$1;
            }

            public boolean hasNext()
            {
                return true;
            }

            public int next()
            {
                int result = i();
                i_$eq(i() + step$2);
                return result;
            }

            public volatile Object next()
            {
                return BoxesRunTime.boxToInteger(next());
            }

            private int i;
            private final int step$2;

            public 
            {
                this.step$2 = step$2;
                super();
                i = start$3;
            }
        }
;
    }

    public Iterator continually(Function0 elem)
    {
        return new AbstractIterator(elem) {

            public boolean hasNext()
            {
                return true;
            }

            public Object next()
            {
                return elem$3.apply();
            }

            private final Function0 elem$3;

            public 
            {
                this.elem$3 = elem$3;
                super();
            }
        }
;
    }

    private Iterator$()
    {
    }

    public static final Iterator$ MODULE$ = this;
    private final Iterator empty = new anon._cls2();

    static 
    {
        new Iterator$();
    }

    // Unreferenced inner class scala/collection/Iterator$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
        implements BufferedIterator
    {

        public BufferedIterator buffered()
        {
            return BufferedIterator.class.buffered(this);
        }

        private Object hd()
        {
            return hd;
        }

        private void hd_$eq(Object x$1)
        {
            hd = x$1;
        }

        private boolean hdDefined()
        {
            return hdDefined;
        }

        private void hdDefined_$eq(boolean x$1)
        {
            hdDefined = x$1;
        }

        public Object head()
        {
            if(!hdDefined())
            {
                hd_$eq(next());
                hdDefined_$eq(true);
            }
            return hd();
        }

        public boolean hasNext()
        {
            return hdDefined() || $outer.hasNext();
        }

        public Object next()
        {
            if(!hdDefined()) goto _L2; else goto _L1
_L1:
            hdDefined_$eq(false);
            hd();
              goto _L3
_L2:
            $outer.next();
_L3:
            return;
        }

        private Object hd;
        private boolean hdDefined;
        private final Iterator $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    BufferedIterator.class.$init$(this);
                    hdDefined = false;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$10

/* anonymous class */
    public class anon._cls10 extends AbstractIterator
    {

        private int remaining()
        {
            return remaining;
        }

        private void remaining_$eq(int x$1)
        {
            remaining = x$1;
        }

        public boolean hasNext()
        {
            return remaining() > 0 && $outer.hasNext();
        }

        public Object next()
        {
            if(remaining() <= 0) goto _L2; else goto _L1
_L1:
            remaining_$eq(remaining() - 1);
            $outer.next();
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int remaining;
        private final Iterator $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    remaining = until$1 - lo$1;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$11

/* anonymous class */
    public class anon._cls11 extends AbstractIterator
    {

        public boolean hasNext()
        {
            return $outer.hasNext();
        }

        public Object next()
        {
            return f$3.apply($outer.next());
        }

        private final Iterator $outer;
        private final Function1 f$3;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$3 = f$3;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$12

/* anonymous class */
    public class anon._cls12 extends AbstractIterator
    {

        private Iterator it$lzycompute()
        {
            anon._cls12 _lcls12 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                it = ((GenTraversableOnce)that$1.apply()).toIterator();
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            that$1 = null;
            return it;
            _lcls12;
            JVM INSTR monitorexit ;
            throw ;
        }

        private Iterator cur()
        {
            return cur;
        }

        private void cur_$eq(Iterator x$1)
        {
            cur = x$1;
        }

        private boolean selfExhausted()
        {
            return selfExhausted;
        }

        private void selfExhausted_$eq(boolean x$1)
        {
            selfExhausted = x$1;
        }

        private Iterator it()
        {
            return bitmap$0 ? it : it$lzycompute();
        }

        public boolean hasNext()
        {
            if(cur().hasNext()) goto _L2; else goto _L1
_L1:
            if(selfExhausted() || !it().hasNext()) goto _L4; else goto _L3
_L3:
            cur_$eq(it());
            selfExhausted_$eq(true);
            if(false) goto _L4; else goto _L2
_L2:
            true;
              goto _L5
_L4:
            false;
_L5:
            return;
        }

        public Object next()
        {
            hasNext();
            return cur().next();
        }

        private Iterator cur;
        private boolean selfExhausted;
        private Iterator it;
        private final Function0 that$1;
        private volatile boolean bitmap$0;

            public 
            {
                this.that$1 = that$1;
                super();
                cur = $outer;
                selfExhausted = false;
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$13

/* anonymous class */
    public class anon._cls13 extends AbstractIterator
    {

        private Iterator cur()
        {
            return cur;
        }

        private void cur_$eq(Iterator x$1)
        {
            cur = x$1;
        }

        public boolean hasNext()
        {
_L5:
            if(!cur().hasNext()) goto _L2; else goto _L1
_L1:
            true;
              goto _L3
_L2:
            if(!$outer.hasNext())
                break; /* Loop/switch isn't completed */
            cur_$eq(((GenTraversableOnce)f$4.apply($outer.next())).toIterator());
            if(true) goto _L5; else goto _L4
_L4:
            false;
_L3:
            return;
        }

        public Object next()
        {
            return (hasNext() ? cur() : Iterator$.MODULE$.empty()).next();
        }

        private Iterator cur;
        private final Iterator $outer;
        private final Function1 f$4;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$4 = f$4;
                    super();
                    cur = Iterator$.MODULE$.empty();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$14

/* anonymous class */
    public class anon._cls14 extends AbstractIterator
    {

        private Object hd()
        {
            return hd;
        }

        private void hd_$eq(Object x$1)
        {
            hd = x$1;
        }

        private boolean hdDefined()
        {
            return hdDefined;
        }

        private void hdDefined_$eq(boolean x$1)
        {
            hdDefined = x$1;
        }

        public boolean hasNext()
        {
            if(hdDefined()) goto _L2; else goto _L1
_L1:
            if(!$outer.hasNext()) goto _L4; else goto _L3
_L3:
            hd_$eq($outer.next());
            if(!BoxesRunTime.unboxToBoolean(p$1.apply(hd()))) goto _L1; else goto _L5
_L5:
            hdDefined_$eq(true);
            if(false) goto _L6; else goto _L2
_L2:
            true;
              goto _L7
_L6:
            false;
_L7:
            return;
_L4:
            return false;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            hdDefined_$eq(false);
            hd();
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private Object hd;
        private boolean hdDefined;
        private final Iterator $outer;
        private final Function1 p$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.p$1 = p$1;
                    super();
                    hdDefined = false;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$15

/* anonymous class */
    public class anon._cls15 extends AbstractIterator
    {

        private void skip()
        {
            for(; self$1.hasNext() && !pf$1.isDefinedAt(self$1.head()); self$1.next());
        }

        public boolean hasNext()
        {
            skip();
            return self$1.hasNext();
        }

        public Object next()
        {
            skip();
            return pf$1.apply(self$1.next());
        }

        private final BufferedIterator self$1;
        private final PartialFunction pf$1;

            public 
            {
                this.self$1 = self$1;
                this.pf$1 = pf$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$16

/* anonymous class */
    public class anon._cls16 extends AbstractIterator
    {

        public boolean hasNext()
        {
            return hasNext;
        }

        private void hasNext_$eq(boolean x$1)
        {
            hasNext = x$1;
        }

        private Object elem()
        {
            return elem;
        }

        private void elem_$eq(Object x$1)
        {
            elem = x$1;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Object res;
            res = elem();
            if($outer.hasNext())
                elem_$eq(op$1.apply(elem(), $outer.next()));
            else
                hasNext_$eq(false);
            res;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private boolean hasNext;
        private Object elem;
        private final Iterator $outer;
        private final Function2 op$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.op$1 = op$1;
                    super();
                    hasNext = true;
                    elem = z$1;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$17

/* anonymous class */
    public class anon._cls17 extends AbstractIterator
    {

        private Object hd()
        {
            return hd;
        }

        private void hd_$eq(Object x$1)
        {
            hd = x$1;
        }

        private boolean hdDefined()
        {
            return hdDefined;
        }

        private void hdDefined_$eq(boolean x$1)
        {
            hdDefined = x$1;
        }

        private Iterator tail()
        {
            return tail;
        }

        private void tail_$eq(Iterator x$1)
        {
            tail = x$1;
        }

        public boolean hasNext()
        {
            if(hdDefined()) goto _L2; else goto _L1
_L1:
            if(!tail().hasNext()) goto _L4; else goto _L3
_L3:
            hd_$eq(tail().next());
            if(BoxesRunTime.unboxToBoolean(p$3.apply(hd())))
                hdDefined_$eq(true);
            else
                tail_$eq(Iterator$.MODULE$.empty());
            if(!hdDefined()) goto _L4; else goto _L2
_L2:
            true;
              goto _L5
_L4:
            false;
_L5:
            return;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            hdDefined_$eq(false);
            hd();
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private Object hd;
        private boolean hdDefined;
        private Iterator tail;
        private final Function1 p$3;

            public 
            {
                this.p$3 = p$3;
                super();
                hdDefined = false;
                tail = $outer;
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$18

/* anonymous class */
    public class anon._cls18 extends AbstractIterator
    {

        private BufferedIterator it$lzycompute()
        {
            anon._cls18 _lcls18 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                leading$1.finish();
                it = self$3;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            self$3 = null;
            leading$1 = null;
            return it;
            _lcls18;
            JVM INSTR monitorexit ;
            throw ;
        }

        private BufferedIterator it()
        {
            return bitmap$0 ? it : it$lzycompute();
        }

        public boolean hasNext()
        {
            return it().hasNext();
        }

        public Object next()
        {
            return it().next();
        }

        public String toString()
        {
            return "unknown-if-empty iterator";
        }

        private BufferedIterator it;
        private final BufferedIterator self$3;
        private final Iterator.Leading._cls1 leading$1;
        private volatile boolean bitmap$0;

            public 
            {
                this.self$3 = self$3;
                this.leading$1 = leading$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$19

/* anonymous class */
    public class anon._cls19 extends AbstractIterator
    {

        private boolean dropped()
        {
            return dropped;
        }

        private void dropped_$eq(boolean x$1)
        {
            dropped = x$1;
        }

        private void skip()
        {
            if(!dropped())
            {
                for(; self$4.hasNext() && BoxesRunTime.unboxToBoolean(p$6.apply(self$4.head())); self$4.next());
                dropped_$eq(true);
            }
        }

        public boolean hasNext()
        {
            skip();
            return self$4.hasNext();
        }

        public Object next()
        {
            skip();
            return self$4.next();
        }

        private boolean dropped;
        private final BufferedIterator self$4;
        private final Function1 p$6;

            public 
            {
                this.self$4 = self$4;
                this.p$6 = p$6;
                super();
                dropped = false;
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$20

/* anonymous class */
    public class anon._cls20 extends AbstractIterator
    {

        public boolean hasNext()
        {
            return $outer.hasNext() && that$2.hasNext();
        }

        public Tuple2 next()
        {
            return new Tuple2($outer.next(), that$2.next());
        }

        public volatile Object next()
        {
            return next();
        }

        private final Iterator $outer;
        private final Iterator that$2;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.that$2 = that$2;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$21

/* anonymous class */
    public class anon._cls21 extends AbstractIterator
    {

        private int count()
        {
            return count;
        }

        private void count_$eq(int x$1)
        {
            count = x$1;
        }

        public boolean hasNext()
        {
            return $outer.hasNext() || count() < len$3;
        }

        public Object next()
        {
            count_$eq(count() + 1);
            return $outer.hasNext() ? $outer.next() : count() > len$3 ? Iterator$.MODULE$.empty().next() : elem$4;
        }

        private int count;
        private final Iterator $outer;
        private final int len$3;
        private final Object elem$4;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.len$3 = len$3;
                    this.elem$4 = elem$4;
                    super();
                    count = 0;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$22

/* anonymous class */
    public class anon._cls22 extends AbstractIterator
    {

        private int idx()
        {
            return idx;
        }

        private void idx_$eq(int x$1)
        {
            idx = x$1;
        }

        public boolean hasNext()
        {
            return $outer.hasNext();
        }

        public Tuple2 next()
        {
            Tuple2 ret = new Tuple2($outer.next(), BoxesRunTime.boxToInteger(idx()));
            idx_$eq(idx() + 1);
            return ret;
        }

        public volatile Object next()
        {
            return next();
        }

        private int idx;
        private final Iterator $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    idx = 0;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$23

/* anonymous class */
    public class anon._cls23 extends AbstractIterator
    {

        public boolean hasNext()
        {
            return $outer.hasNext() || that$3.hasNext();
        }

        public Tuple2 next()
        {
            return $outer.hasNext() ? that$3.hasNext() ? new Tuple2($outer.next(), that$3.next()) : new Tuple2($outer.next(), thatElem$1) : that$3.hasNext() ? new Tuple2(thisElem$1, that$3.next()) : (Tuple2)Iterator$.MODULE$.empty().next();
        }

        public volatile Object next()
        {
            return next();
        }

        private final Iterator $outer;
        private final Iterator that$3;
        private final Object thisElem$1;
        private final Object thatElem$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.that$3 = that$3;
                    this.thisElem$1 = thisElem$1;
                    this.thatElem$1 = thatElem$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anon$24

/* anonymous class */
    public class anon._cls24 extends AbstractIterator
    {

        private Iterator origElems()
        {
            return origElems;
        }

        private void origElems_$eq(Iterator x$1)
        {
            origElems = x$1;
        }

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            return i() >= from$1 ? patchElems$1.hasNext() || origElems().hasNext() : origElems().hasNext();
        }

        public Object next()
        {
            if(i() == from$1)
                origElems_$eq(origElems().drop(replaced$1));
            Object result = i() < from$1 || !patchElems$1.hasNext() ? origElems().next() : patchElems$1.next();
            i_$eq(i() + 1);
            return result;
        }

        private Iterator origElems;
        private int i;
        private final int from$1;
        private final Iterator patchElems$1;
        private final int replaced$1;

            public 
            {
                this.from$1 = from$1;
                this.patchElems$1 = patchElems$1;
                this.replaced$1 = replaced$1;
                super();
                origElems = $outer;
                i = 0;
            }
    }


    // Unreferenced inner class scala/collection/Iterator$Leading$1
    public class Iterator.Leading._cls1 extends AbstractIterator
    {

        private boolean isDone()
        {
            return isDone;
        }

        private void isDone_$eq(boolean x$1)
        {
            isDone = x$1;
        }

        public Queue lookahead()
        {
            return lookahead;
        }

        public boolean advance()
        {
            if(!self$3.hasNext() || !BoxesRunTime.unboxToBoolean(p$5.apply(self$3.head()))) goto _L2; else goto _L1
_L1:
            lookahead().$plus$eq(self$3.next());
            if(false) goto _L2; else goto _L3
_L3:
            true;
              goto _L4
_L2:
            false;
_L4:
            return;
        }

        public void finish()
        {
            while(advance()) ;
            isDone_$eq(true);
        }

        public boolean hasNext()
        {
            return lookahead().nonEmpty() || advance();
        }

        public Object next()
        {
            if(lookahead().isEmpty())
                advance();
            return lookahead().dequeue();
        }

        public Iterator scala$collection$Iterator$Leading$$$outer()
        {
            return $outer;
        }

        private boolean isDone;
        private final Queue lookahead;
        public final Iterator $outer;
        private final BufferedIterator self$3;
        private final Function1 p$5;

            public Iterator.Leading._cls1(Iterator $outer, BufferedIterator self$3, Function1 p$5)
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.self$3 = self$3;
                    this.p$5 = p$5;
                    super();
                    isDone = false;
                    lookahead = new Queue();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$Partner$1
    public class Iterator.Partner._cls1 extends AbstractIterator
    {

        public boolean hasNext()
        {
            boolean flag;
            synchronized(scala$collection$Iterator$Partner$$$outer())
            {
                flag = this != (Iterator)ahead$1.elem && !gap$1.isEmpty() || scala$collection$Iterator$Partner$$$outer().hasNext();
            }
            return flag;
        }

        public Object next()
        {
            Object obj;
            synchronized(scala$collection$Iterator$Partner$$$outer())
            {
                if(gap$1.isEmpty())
                    ahead$1.elem = this;
                if(this == (Iterator)ahead$1.elem)
                {
                    Object e = scala$collection$Iterator$Partner$$$outer().next();
                    gap$1.enqueue(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                        e
                    }))));
                    obj = e;
                } else
                {
                    obj = gap$1.dequeue();
                }
            }
            return obj;
        }

        private boolean compareGap(Queue queue)
        {
            return gap$1 == queue;
        }

        public int hashCode()
        {
            return gap$1.hashCode();
        }

        public boolean equals(Object other)
        {
            boolean flag;
            if(other instanceof Iterator.Partner._cls1)
            {
                Iterator.Partner._cls1 _lcls1 = (Iterator.Partner._cls1)other;
                flag = _lcls1.compareGap(gap$1) && gap$1.isEmpty();
            } else
            {
                flag = super.equals(other);
            }
            return flag;
        }

        public Iterator scala$collection$Iterator$Partner$$$outer()
        {
            return $outer;
        }

        public final Iterator $outer;
        private final Queue gap$1;
        private final ObjectRef ahead$1;

            public Iterator.Partner._cls1(Iterator $outer, Queue gap$1, ObjectRef ahead$1)
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.gap$1 = gap$1;
                    this.ahead$1 = ahead$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anonfun$1

/* anonymous class */
    public class anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$2)
        {
            return !BoxesRunTime.unboxToBoolean(p$4.apply(x$2));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 p$4;

            public 
            {
                this.p$4 = p$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/Iterator$PartitionIterator$1
    public class Iterator.PartitionIterator._cls1 extends AbstractIterator
    {

        public Iterator.PartitionIterator._cls1 other()
        {
            return other;
        }

        public void other_$eq(Iterator.PartitionIterator._cls1 x$1)
        {
            other = x$1;
        }

        public Queue lookahead()
        {
            return lookahead;
        }

        public void skip()
        {
            for(; self$2.hasNext() && !BoxesRunTime.unboxToBoolean(p.apply(self$2.head())); other().lookahead().$plus$eq(self$2.next()));
        }

        public boolean hasNext()
        {
            if(!lookahead().isEmpty()) goto _L2; else goto _L1
_L1:
            skip();
            if(self$2.hasNext()) goto _L2; else goto _L3
_L3:
            false;
              goto _L4
_L2:
            true;
_L4:
            return;
        }

        public Object next()
        {
            if(!lookahead().isEmpty()) goto _L2; else goto _L1
_L1:
            skip();
            self$2.next();
              goto _L3
_L2:
            lookahead().dequeue();
_L3:
            return;
        }

        public Iterator scala$collection$Iterator$PartitionIterator$$$outer()
        {
            return $outer;
        }

        private final Function1 p;
        private Iterator.PartitionIterator._cls1 other;
        private final Queue lookahead;
        public final Iterator $outer;
        private final BufferedIterator self$2;

            public Iterator.PartitionIterator._cls1(Iterator $outer, Function1 p, BufferedIterator self$2)
            {
                this.p = p;
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.self$2 = self$2;
                    super();
                    lookahead = new Queue();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anonfun$contains$1

/* anonymous class */
    public class anonfun.contains._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$3)
        {
            Object obj = elem$5;
            return x$3 != obj ? x$3 != null ? (x$3 instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)x$3, obj) : (x$3 instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)x$3, obj) : !x$3.equals(obj) : true : false;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Object elem$5;

            public 
            {
                this.elem$5 = elem$5;
                super();
            }
    }


    // Unreferenced inner class scala/collection/Iterator$$anonfun$toStream$1

/* anonymous class */
    public class anonfun.toStream._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Stream apply()
        {
            return $outer.toStream();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Iterator $outer;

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


    // Unreferenced inner class scala/collection/Iterator$$anonfun$filterNot$1

/* anonymous class */
    public class anonfun.filterNot._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object x$1)
        {
            return !BoxesRunTime.unboxToBoolean(p$2.apply(x$1));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;
        private final Function1 p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
    }

}
