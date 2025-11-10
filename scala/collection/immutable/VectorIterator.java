// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.scala

package scala.collection.immutable;

import java.util.NoSuchElementException;
import scala.Predef$;
import scala.collection.AbstractIterator;
import scala.math.package$;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection.immutable:
//            VectorPointer, Vector

public class VectorIterator extends AbstractIterator
    implements VectorPointer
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

    private int endIndex()
    {
        return endIndex;
    }

    private void endIndex_$eq(int x$1)
    {
        endIndex = x$1;
    }

    private int endLo()
    {
        return endLo;
    }

    private void endLo_$eq(int x$1)
    {
        endLo = x$1;
    }

    public boolean hasNext()
    {
        return _hasNext();
    }

    private boolean _hasNext()
    {
        return _hasNext;
    }

    private void _hasNext_$eq(boolean x$1)
    {
        _hasNext = x$1;
    }

    public Object next()
    {
        if(_hasNext())
        {
            Object res = display0()[lo()];
            lo_$eq(lo() + 1);
            if(lo() == endLo())
                if(blockIndex() + lo() < endIndex())
                {
                    int newBlockIndex = blockIndex() + 32;
                    gotoNextBlockStart(newBlockIndex, blockIndex() ^ newBlockIndex);
                    blockIndex_$eq(newBlockIndex);
                    endLo_$eq(package$.MODULE$.min(endIndex() - blockIndex(), 32));
                    lo_$eq(0);
                } else
                {
                    _hasNext_$eq(false);
                }
            return res;
        } else
        {
            throw new NoSuchElementException("reached iterator end");
        }
    }

    public int remainingElementCount()
    {
        int i = _endIndex - (blockIndex() + lo());
        Predef$ predef$ = Predef$.MODULE$;
        return RichInt$.MODULE$.max$extension(i, 0);
    }

    public Vector remainingVector()
    {
        Vector v = new Vector(blockIndex() + lo(), _endIndex, blockIndex() + lo());
        v.initFrom(this);
        return v;
    }

    public VectorIterator(int _startIndex, int _endIndex)
    {
        this._endIndex = _endIndex;
        super();
        VectorPointer.class.$init$(this);
        blockIndex = _startIndex & ~0x1f;
        lo = _startIndex & 0x1f;
        endIndex = _endIndex;
        endLo = package$.MODULE$.min(endIndex() - blockIndex(), 32);
        _hasNext = blockIndex() + lo() < endIndex();
    }

    private final int _endIndex;
    private int blockIndex;
    private int lo;
    private int endIndex;
    private int endLo;
    private boolean _hasNext;
    private int depth;
    private Object display0[];
    private Object display1[];
    private Object display2[];
    private Object display3[];
    private Object display4[];
    private Object display5[];
}
