// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;
import scala.collection.mutable.UnrolledBuffer;
import scala.runtime.BoxedUnit;
import scala.sys.package$;

// Referenced classes of package scala.collection.parallel:
//            Combiner, TaskSupport

public abstract class BucketCombiner
    implements Combiner
{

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
        return Combiner.class.combinerTaskSupport(this);
    }

    public void combinerTaskSupport_$eq(TaskSupport cts)
    {
        Combiner.class.combinerTaskSupport_$eq(this, cts);
    }

    public boolean canBeShared()
    {
        return Combiner.class.canBeShared(this);
    }

    public Object resultWithTaskSupport()
    {
        return Combiner.class.resultWithTaskSupport(this);
    }

    public void sizeHint(int size)
    {
        scala.collection.mutable.Builder.class.sizeHint(this, size);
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

    private int bucketnumber()
    {
        return bucketnumber;
    }

    public UnrolledBuffer[] buckets()
    {
        return buckets;
    }

    public void buckets_$eq(UnrolledBuffer x$1[])
    {
        buckets = x$1;
    }

    public int sz()
    {
        return sz;
    }

    public void sz_$eq(int x$1)
    {
        sz = x$1;
    }

    public int size()
    {
        return sz();
    }

    public void clear()
    {
        buckets_$eq(new UnrolledBuffer[bucketnumber()]);
        sz_$eq(0);
    }

    public void beforeCombine(Combiner combiner)
    {
    }

    public void afterCombine(Combiner combiner)
    {
    }

    public Combiner combine(Combiner other)
    {
        if(this != other) goto _L2; else goto _L1
_L1:
        this;
          goto _L3
_L2:
        if(!(other instanceof BucketCombiner)) goto _L5; else goto _L4
_L4:
        int i;
        BucketCombiner that;
        beforeCombine(other);
        that = (BucketCombiner)other;
        i = 0;
_L10:
        if(i >= bucketnumber())
            break; /* Loop/switch isn't completed */
        if(buckets()[i] != null) goto _L7; else goto _L6
_L6:
        buckets()[i] = that.buckets()[i];
        BoxedUnit.UNIT;
          goto _L8
_L7:
        that.buckets()[i] == null ? BoxedUnit.UNIT : buckets()[i].concat(that.buckets()[i]);
_L8:
        JVM INSTR pop ;
        i++;
        if(true) goto _L10; else goto _L9
_L9:
        sz_$eq(sz() + that.size());
        afterCombine(other);
        this;
_L3:
        return;
_L5:
        throw package$.MODULE$.error("Unexpected combiner type.");
    }

    public BucketCombiner(int bucketnumber)
    {
        this.bucketnumber = bucketnumber;
        super();
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.mutable.Builder.class.$init$(this);
        Combiner.class.$init$(this);
        buckets = new UnrolledBuffer[bucketnumber];
        sz = 0;
    }

    private final int bucketnumber;
    private UnrolledBuffer buckets[];
    private int sz;
    private volatile transient TaskSupport _combinerTaskSupport;
}
