// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.scala

package scala.collection.immutable;

import scala.Function1;
import scala.collection.*;
import scala.collection.generic.Growable;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.immutable:
//            VectorPointer, Vector$, Vector

public final class VectorBuilder
    implements Builder, VectorPointer
{

    public int depth()
    {
        return depth;
    }

    public void depth_$eq(int x$1)
    {
        depth = x$1;
    }

    public Object[] display0()
    {
        return display0;
    }

    public void display0_$eq(Object x$1[])
    {
        display0 = x$1;
    }

    public Object[] display1()
    {
        return display1;
    }

    public void display1_$eq(Object x$1[])
    {
        display1 = x$1;
    }

    public Object[] display2()
    {
        return display2;
    }

    public void display2_$eq(Object x$1[])
    {
        display2 = x$1;
    }

    public Object[] display3()
    {
        return display3;
    }

    public void display3_$eq(Object x$1[])
    {
        display3 = x$1;
    }

    public Object[] display4()
    {
        return display4;
    }

    public void display4_$eq(Object x$1[])
    {
        display4 = x$1;
    }

    public Object[] display5()
    {
        return display5;
    }

    public void display5_$eq(Object x$1[])
    {
        display5 = x$1;
    }

    public final void initFrom(VectorPointer that)
    {
        VectorPointer.class.initFrom(this, that);
    }

    public final void initFrom(VectorPointer that, int depth)
    {
        VectorPointer.class.initFrom(this, that, depth);
    }

    public final Object getElem(int index, int xor)
    {
        return VectorPointer.class.getElem(this, index, xor);
    }

    public final void gotoPos(int index, int xor)
    {
        VectorPointer.class.gotoPos(this, index, xor);
    }

    public final void gotoNextBlockStart(int index, int xor)
    {
        VectorPointer.class.gotoNextBlockStart(this, index, xor);
    }

    public final void gotoNextBlockStartWritable(int index, int xor)
    {
        VectorPointer.class.gotoNextBlockStartWritable(this, index, xor);
    }

    public final Object[] copyOf(Object a[])
    {
        return VectorPointer.class.copyOf(this, a);
    }

    public final Object[] nullSlotAndCopy(Object array[], int index)
    {
        return VectorPointer.class.nullSlotAndCopy(this, array, index);
    }

    public final void stabilize(int index)
    {
        VectorPointer.class.stabilize(this, index);
    }

    public final void gotoPosWritable0(int newIndex, int xor)
    {
        VectorPointer.class.gotoPosWritable0(this, newIndex, xor);
    }

    public final void gotoPosWritable1(int oldIndex, int newIndex, int xor)
    {
        VectorPointer.class.gotoPosWritable1(this, oldIndex, newIndex, xor);
    }

    public final Object[] copyRange(Object array[], int oldLeft, int newLeft)
    {
        return VectorPointer.class.copyRange(this, array, oldLeft, newLeft);
    }

    public final void gotoFreshPosWritable0(int oldIndex, int newIndex, int xor)
    {
        VectorPointer.class.gotoFreshPosWritable0(this, oldIndex, newIndex, xor);
    }

    public final void gotoFreshPosWritable1(int oldIndex, int newIndex, int xor)
    {
        VectorPointer.class.gotoFreshPosWritable1(this, oldIndex, newIndex, xor);
    }

    public void debug()
    {
        VectorPointer.class.debug(this);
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

    private int blockIndex()
    {
        return blockIndex;
    }

    private void blockIndex_$eq(int x$1)
    {
        blockIndex = x$1;
    }

    private int lo()
    {
        return lo;
    }

    private void lo_$eq(int x$1)
    {
        lo = x$1;
    }

    public VectorBuilder $plus$eq(Object elem)
    {
        if(lo() >= display0().length)
        {
            int newBlockIndex = blockIndex() + 32;
            gotoNextBlockStartWritable(newBlockIndex, blockIndex() ^ newBlockIndex);
            blockIndex_$eq(newBlockIndex);
            lo_$eq(0);
        }
        display0()[lo()] = elem;
        lo_$eq(lo() + 1);
        return this;
    }

    public VectorBuilder $plus$plus$eq(TraversableOnce xs)
    {
        return (VectorBuilder)scala.collection.generic.Growable.class.$plus$plus$eq(this, xs);
    }

    public Vector result()
    {
        int size = blockIndex() + lo();
        if(size == 0)
            return Vector$.MODULE$.empty();
        Vector s = new Vector(0, size, 0);
        s.initFrom(this);
        if(depth() > 1)
            s.gotoPos(0, size - 1);
        return s;
    }

    public void clear()
    {
        display0_$eq(new Object[32]);
        depth_$eq(1);
        blockIndex_$eq(0);
        lo_$eq(0);
    }

    public volatile Object result()
    {
        return result();
    }

    public volatile Growable $plus$plus$eq(TraversableOnce xs)
    {
        return $plus$plus$eq(xs);
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq(elem);
    }

    public VectorBuilder()
    {
        scala.collection.generic.Growable.class.$init$(this);
        scala.collection.mutable.Builder.class.$init$(this);
        VectorPointer.class.$init$(this);
        display0_$eq(new Object[32]);
        depth_$eq(1);
        blockIndex = 0;
        lo = 0;
    }

    private int blockIndex;
    private int lo;
    private int depth;
    private Object display0[];
    private Object display1[];
    private Object display2[];
    private Object display3[];
    private Object display4[];
    private Object display5[];
}
