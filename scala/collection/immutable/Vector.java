// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.scala

package scala.collection.immutable;

import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.immutable.ParVector;
import scala.compat.Platform$;
import scala.math.Integral;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.collection.immutable:
//            IndexedSeq, VectorPointer, Vector$, VectorIterator, 
//            IndexedSeq$, Seq, Traversable, Iterable

public final class Vector extends AbstractSeq
    implements scala.collection.immutable.IndexedSeq, VectorPointer, Serializable, CustomParallelizable
{
    public static class VectorReusableCBF extends scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom
    {

        public Builder apply()
        {
            return Vector$.MODULE$.newBuilder();
        }

        public VectorReusableCBF()
        {
            super(Vector$.MODULE$);
        }
    }


    public static Vector empty()
    {
        return Vector$.MODULE$.empty();
    }

    public static CanBuildFrom canBuildFrom()
    {
        return Vector$.MODULE$.canBuildFrom();
    }

    public static scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return Vector$.MODULE$.ReusableCBF();
    }

    public static Some unapplySeq(Seq seq1)
    {
        return Vector$.MODULE$.unapplySeq(seq1);
    }

    public static GenTraversable iterate(Object obj, int i, Function1 function1)
    {
        return Vector$.MODULE$.iterate(obj, i, function1);
    }

    public static GenTraversable range(Object obj, Object obj1, Object obj2, Integral integral)
    {
        return Vector$.MODULE$.range(obj, obj1, obj2, integral);
    }

    public static GenTraversable range(Object obj, Object obj1, Integral integral)
    {
        return Vector$.MODULE$.range(obj, obj1, integral);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, int i1, Function5 function5)
    {
        return Vector$.MODULE$.tabulate(i, j, k, l, i1, function5);
    }

    public static GenTraversable tabulate(int i, int j, int k, int l, Function4 function4)
    {
        return Vector$.MODULE$.tabulate(i, j, k, l, function4);
    }

    public static GenTraversable tabulate(int i, int j, int k, Function3 function3)
    {
        return Vector$.MODULE$.tabulate(i, j, k, function3);
    }

    public static GenTraversable tabulate(int i, int j, Function2 function2)
    {
        return Vector$.MODULE$.tabulate(i, j, function2);
    }

    public static GenTraversable tabulate(int i, Function1 function1)
    {
        return Vector$.MODULE$.tabulate(i, function1);
    }

    public static GenTraversable fill(int i, int j, int k, int l, int i1, Function0 function0)
    {
        return Vector$.MODULE$.fill(i, j, k, l, i1, function0);
    }

    public static GenTraversable fill(int i, int j, int k, int l, Function0 function0)
    {
        return Vector$.MODULE$.fill(i, j, k, l, function0);
    }

    public static GenTraversable fill(int i, int j, int k, Function0 function0)
    {
        return Vector$.MODULE$.fill(i, j, k, function0);
    }

    public static GenTraversable fill(int i, int j, Function0 function0)
    {
        return Vector$.MODULE$.fill(i, j, function0);
    }

    public static GenTraversable fill(int i, Function0 function0)
    {
        return Vector$.MODULE$.fill(i, function0);
    }

    public static GenTraversable concat(Seq seq1)
    {
        return Vector$.MODULE$.concat(seq1);
    }

    public static GenTraversable empty()
    {
        return Vector$.MODULE$.empty();
    }

    public Combiner parCombiner()
    {
        return scala.collection.CustomParallelizable.class.parCombiner(this);
    }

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

    public scala.collection.immutable.IndexedSeq toIndexedSeq()
    {
        return IndexedSeq.class.toIndexedSeq(this);
    }

    public scala.collection.immutable.IndexedSeq seq()
    {
        return IndexedSeq.class.seq(this);
    }

    public int hashCode()
    {
        return scala.collection.IndexedSeqLike.class.hashCode(this);
    }

    public IndexedSeq thisCollection()
    {
        return scala.collection.IndexedSeqLike.class.thisCollection(this);
    }

    public IndexedSeq toCollection(Object repr)
    {
        return scala.collection.IndexedSeqLike.class.toCollection(this, repr);
    }

    public Buffer toBuffer()
    {
        return scala.collection.IndexedSeqLike.class.toBuffer(this);
    }

    public scala.collection.immutable.Seq toSeq()
    {
        return Seq.class.toSeq(this);
    }

    public int startIndex()
    {
        return startIndex;
    }

    public int endIndex()
    {
        return endIndex;
    }

    public GenericCompanion companion()
    {
        return Vector$.MODULE$;
    }

    public boolean dirty()
    {
        return dirty;
    }

    public void dirty_$eq(boolean x$1)
    {
        dirty = x$1;
    }

    public int length()
    {
        return endIndex() - startIndex();
    }

    public ParVector par()
    {
        return new ParVector(this);
    }

    public Vector toVector()
    {
        return this;
    }

    public int lengthCompare(int len)
    {
        return length() - len;
    }

    public final void initIterator(VectorIterator s)
    {
        s.initFrom(this);
        if(dirty())
            s.stabilize(focus);
        if(s.depth() > 1)
            s.gotoPos(startIndex(), startIndex() ^ focus);
    }

    public VectorIterator iterator()
    {
        VectorIterator s = new VectorIterator(startIndex(), endIndex());
        initIterator(s);
        return s;
    }

    public Iterator reverseIterator()
    {
        return new AbstractIterator() {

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
                return 0 < i();
            }

            public Object next()
            {
                if(0 >= i()) goto _L2; else goto _L1
_L1:
                i_$eq(i() - 1);
                $outer.apply(i());
                  goto _L3
_L2:
                Iterator$.MODULE$.empty().next();
_L3:
                return;
            }

            private int i;
            private final Vector $outer;

            public 
            {
                if(Vector.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Vector.this;
                    super();
                    i = length();
                    return;
                }
            }
        }
;
    }

    public Object apply(int index)
    {
        int idx = checkRangeConvert(index);
        return getElem(idx, idx ^ focus);
    }

    private int checkRangeConvert(int index)
    {
        int idx = index + startIndex();
        if(0 <= index && idx < endIndex())
            return idx;
        else
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(index).toString());
    }

    public Object updated(int index, Object elem, CanBuildFrom bf)
    {
        return bf != IndexedSeq$.MODULE$.ReusableCBF() ? scala.collection.SeqLike.class.updated(this, index, elem, bf) : updateAt(index, elem);
    }

    public Object $plus$colon(Object elem, CanBuildFrom bf)
    {
        return bf != IndexedSeq$.MODULE$.ReusableCBF() ? scala.collection.SeqLike.class.$plus$colon(this, elem, bf) : appendFront(elem);
    }

    public Object $colon$plus(Object elem, CanBuildFrom bf)
    {
        return bf != IndexedSeq$.MODULE$.ReusableCBF() ? scala.collection.SeqLike.class.$colon$plus(this, elem, bf) : appendBack(elem);
    }

    public Vector take(int n)
    {
        return n > 0 ? startIndex() + n >= endIndex() ? this : dropBack0(startIndex() + n) : Vector$.MODULE$.empty();
    }

    public Vector drop(int n)
    {
        return n > 0 ? startIndex() + n >= endIndex() ? Vector$.MODULE$.empty() : dropFront0(startIndex() + n) : this;
    }

    public Vector takeRight(int n)
    {
        return n > 0 ? endIndex() - n <= startIndex() ? this : dropFront0(endIndex() - n) : Vector$.MODULE$.empty();
    }

    public Vector dropRight(int n)
    {
        return n > 0 ? endIndex() - n <= startIndex() ? Vector$.MODULE$.empty() : dropBack0(endIndex() - n) : this;
    }

    public Object head()
    {
        if(isEmpty())
            throw new UnsupportedOperationException("empty.head");
        else
            return apply(0);
    }

    public Vector tail()
    {
        if(isEmpty())
            throw new UnsupportedOperationException("empty.tail");
        else
            return drop(1);
    }

    public Object last()
    {
        if(isEmpty())
            throw new UnsupportedOperationException("empty.last");
        else
            return apply(length() - 1);
    }

    public Vector init()
    {
        if(isEmpty())
            throw new UnsupportedOperationException("empty.init");
        else
            return dropRight(1);
    }

    public Vector slice(int from, int until)
    {
        return take(until).drop(from);
    }

    public Tuple2 splitAt(int n)
    {
        return new Tuple2(take(n), drop(n));
    }

    public Object $plus$plus(GenTraversableOnce that, CanBuildFrom bf)
    {
        return scala.collection.TraversableLike.class.$plus$plus(this, that.seq(), bf);
    }

    public Vector updateAt(int index, Object elem)
    {
        int idx = checkRangeConvert(index);
        Vector s = new Vector(startIndex(), endIndex(), idx);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoPosWritable(focus, idx, focus ^ idx);
        s.display0()[idx & 0x1f] = elem;
        return s;
    }

    private void gotoPosWritable(int oldIndex, int newIndex, int xor)
    {
        if(dirty())
        {
            gotoPosWritable1(oldIndex, newIndex, xor);
        } else
        {
            gotoPosWritable0(newIndex, xor);
            dirty_$eq(true);
        }
    }

    private void gotoFreshPosWritable(int oldIndex, int newIndex, int xor)
    {
        if(dirty())
        {
            gotoFreshPosWritable1(oldIndex, newIndex, xor);
        } else
        {
            gotoFreshPosWritable0(oldIndex, newIndex, xor);
            dirty_$eq(true);
        }
    }

    public Vector appendFront(Object value)
    {
        if(endIndex() == startIndex()) goto _L2; else goto _L1
_L1:
        int blockIndex;
        int lo;
        blockIndex = startIndex() - 1 & ~0x1f;
        lo = startIndex() - 1 & 0x1f;
        if(startIndex() == blockIndex + 32) goto _L4; else goto _L3
_L3:
        Vector s;
        s = new Vector(startIndex() - 1, endIndex(), blockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoPosWritable(focus, blockIndex, focus ^ blockIndex);
        s.display0()[lo] = value;
        s;
          goto _L5
_L4:
        int shiftBlocks;
        int shift;
        int freeSpace = (1 << 5 * depth()) - endIndex();
        shift = freeSpace & ~((1 << 5 * (depth() - 1)) - 1);
        shiftBlocks = freeSpace >>> 5 * (depth() - 1);
        if(shift == 0) goto _L7; else goto _L6
_L6:
        debug();
        if(depth() <= 1) goto _L9; else goto _L8
_L8:
        Vector s;
        int newBlockIndex = blockIndex + shift;
        int newFocus = focus + shift;
        s = new Vector((startIndex() - 1) + shift, endIndex() + shift, newBlockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.shiftTopLevel(0, shiftBlocks);
        s.debug();
        s.gotoFreshPosWritable(newFocus, newBlockIndex, newFocus ^ newBlockIndex);
        s.display0()[lo] = value;
        s;
          goto _L5
_L9:
        Vector s;
        int newBlockIndex = blockIndex + 32;
        int newFocus = focus;
        s = new Vector((startIndex() - 1) + shift, endIndex() + shift, newBlockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.shiftTopLevel(0, shiftBlocks);
        s.gotoPosWritable(newFocus, newBlockIndex, newFocus ^ newBlockIndex);
        s.display0()[shift - 1] = value;
        s.debug();
        s;
          goto _L5
_L7:
        if(blockIndex >= 0) goto _L11; else goto _L10
_L10:
        Vector s;
        int move = (1 << 5 * (depth() + 1)) - (1 << 5 * depth());
        int newBlockIndex = blockIndex + move;
        int newFocus = focus + move;
        s = new Vector((startIndex() - 1) + move, endIndex() + move, newBlockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.debug();
        s.gotoFreshPosWritable(newFocus, newBlockIndex, newFocus ^ newBlockIndex);
        s.display0()[lo] = value;
        s.debug();
        s;
          goto _L5
_L11:
        Vector s;
        int newFocus = focus;
        s = new Vector(startIndex() - 1, endIndex(), blockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoFreshPosWritable(newFocus, blockIndex, newFocus ^ blockIndex);
        s.display0()[lo] = value;
        s;
          goto _L5
_L2:
        Vector s;
        Object elems[] = new Object[32];
        elems[31] = value;
        s = new Vector(31, 32, 0);
        s.depth_$eq(1);
        s.display0_$eq(elems);
        s;
_L5:
        return;
    }

    public Vector appendBack(Object value)
    {
        if(endIndex() == startIndex()) goto _L2; else goto _L1
_L1:
        int blockIndex;
        int lo;
        blockIndex = endIndex() & ~0x1f;
        lo = endIndex() & 0x1f;
        if(endIndex() == blockIndex) goto _L4; else goto _L3
_L3:
        Vector s;
        s = new Vector(startIndex(), endIndex() + 1, blockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoPosWritable(focus, blockIndex, focus ^ blockIndex);
        s.display0()[lo] = value;
        s;
          goto _L5
_L4:
        int shiftBlocks;
        int shift;
        shift = startIndex() & ~((1 << 5 * (depth() - 1)) - 1);
        shiftBlocks = startIndex() >>> 5 * (depth() - 1);
        if(shift == 0) goto _L7; else goto _L6
_L6:
        debug();
        if(depth() <= 1) goto _L9; else goto _L8
_L8:
        Vector s;
        int newBlockIndex = blockIndex - shift;
        int newFocus = focus - shift;
        s = new Vector(startIndex() - shift, (endIndex() + 1) - shift, newBlockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.shiftTopLevel(shiftBlocks, 0);
        s.debug();
        s.gotoFreshPosWritable(newFocus, newBlockIndex, newFocus ^ newBlockIndex);
        s.display0()[lo] = value;
        s.debug();
        s;
          goto _L5
_L9:
        Vector s;
        int newBlockIndex = blockIndex - 32;
        int newFocus = focus;
        s = new Vector(startIndex() - shift, (endIndex() + 1) - shift, newBlockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.shiftTopLevel(shiftBlocks, 0);
        s.gotoPosWritable(newFocus, newBlockIndex, newFocus ^ newBlockIndex);
        s.display0()[32 - shift] = value;
        s.debug();
        s;
          goto _L5
_L7:
        Vector s;
        int newFocus = focus;
        s = new Vector(startIndex(), endIndex() + 1, blockIndex);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoFreshPosWritable(newFocus, blockIndex, newFocus ^ blockIndex);
        s.display0()[lo] = value;
        if(s.depth() == depth() + 1)
            s.debug();
        s;
          goto _L5
_L2:
        Vector s;
        Object elems[] = new Object[32];
        elems[0] = value;
        s = new Vector(0, 1, 0);
        s.depth_$eq(1);
        s.display0_$eq(elems);
        s;
_L5:
        return;
    }

    private void shiftTopLevel(int oldLeft, int newLeft)
    {
        int i = depth() - 1;
        switch(i)
        {
        default:
            throw new MatchError(BoxesRunTime.boxToInteger(i));

        case 5: // '\005'
            display5_$eq(copyRange(display5(), oldLeft, newLeft));
            break;

        case 4: // '\004'
            display4_$eq(copyRange(display4(), oldLeft, newLeft));
            break;

        case 3: // '\003'
            display3_$eq(copyRange(display3(), oldLeft, newLeft));
            break;

        case 2: // '\002'
            display2_$eq(copyRange(display2(), oldLeft, newLeft));
            break;

        case 1: // '\001'
            display1_$eq(copyRange(display1(), oldLeft, newLeft));
            break;

        case 0: // '\0'
            display0_$eq(copyRange(display0(), oldLeft, newLeft));
            break;
        }
    }

    private void zeroLeft(Object array[], int index)
    {
        for(int i = 0; i < index; i++)
            array[i] = null;

    }

    private void zeroRight(Object array[], int index)
    {
        for(int i = index; i < array.length; i++)
            array[i] = null;

    }

    private Object[] copyLeft(Object array[], int right)
    {
        Object a2[] = new Object[array.length];
        Platform$ platform$ = Platform$.MODULE$;
        System.arraycopy(((Object) (array)), 0, ((Object) (a2)), 0, right);
        return a2;
    }

    private Object[] copyRight(Object array[], int left)
    {
        Object a2[] = new Object[array.length];
        int i = a2.length - left;
        Platform$ platform$ = Platform$.MODULE$;
        System.arraycopy(((Object) (array)), left, ((Object) (a2)), left, i);
        return a2;
    }

    private void preClean(int depth)
    {
        depth_$eq(depth);
        int i = depth - 1;
        switch(i)
        {
        default:
            throw new MatchError(BoxesRunTime.boxToInteger(i));

        case 4: // '\004'
            display5_$eq(null);
            break;

        case 3: // '\003'
            display4_$eq(null);
            display5_$eq(null);
            break;

        case 2: // '\002'
            display3_$eq(null);
            display4_$eq(null);
            display5_$eq(null);
            break;

        case 1: // '\001'
            display2_$eq(null);
            display3_$eq(null);
            display4_$eq(null);
            display5_$eq(null);
            break;

        case 0: // '\0'
            display1_$eq(null);
            display2_$eq(null);
            display3_$eq(null);
            display4_$eq(null);
            display5_$eq(null);
            break;

        case 5: // '\005'
            break;
        }
    }

    private void cleanLeftEdge(int cutIndex)
    {
label0:
        {
            if(cutIndex < 32)
                zeroLeft(display0(), cutIndex);
            else
            if(cutIndex < 1024)
            {
                zeroLeft(display0(), cutIndex & 0x1f);
                display1_$eq(copyRight(display1(), cutIndex >>> 5));
            } else
            if(cutIndex < 32768)
            {
                zeroLeft(display0(), cutIndex & 0x1f);
                display1_$eq(copyRight(display1(), cutIndex >>> 5 & 0x1f));
                display2_$eq(copyRight(display2(), cutIndex >>> 10));
            } else
            if(cutIndex < 0x100000)
            {
                zeroLeft(display0(), cutIndex & 0x1f);
                display1_$eq(copyRight(display1(), cutIndex >>> 5 & 0x1f));
                display2_$eq(copyRight(display2(), cutIndex >>> 10 & 0x1f));
                display3_$eq(copyRight(display3(), cutIndex >>> 15));
            } else
            if(cutIndex < 0x2000000)
            {
                zeroLeft(display0(), cutIndex & 0x1f);
                display1_$eq(copyRight(display1(), cutIndex >>> 5 & 0x1f));
                display2_$eq(copyRight(display2(), cutIndex >>> 10 & 0x1f));
                display3_$eq(copyRight(display3(), cutIndex >>> 15 & 0x1f));
                display4_$eq(copyRight(display4(), cutIndex >>> 20));
            } else
            {
                if(cutIndex >= 0x40000000)
                    break label0;
                zeroLeft(display0(), cutIndex & 0x1f);
                display1_$eq(copyRight(display1(), cutIndex >>> 5 & 0x1f));
                display2_$eq(copyRight(display2(), cutIndex >>> 10 & 0x1f));
                display3_$eq(copyRight(display3(), cutIndex >>> 15 & 0x1f));
                display4_$eq(copyRight(display4(), cutIndex >>> 20 & 0x1f));
                display5_$eq(copyRight(display5(), cutIndex >>> 25));
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private void cleanRightEdge(int cutIndex)
    {
label0:
        {
            if(cutIndex <= 32)
                zeroRight(display0(), cutIndex);
            else
            if(cutIndex <= 1024)
            {
                zeroRight(display0(), (cutIndex - 1 & 0x1f) + 1);
                display1_$eq(copyLeft(display1(), cutIndex >>> 5));
            } else
            if(cutIndex <= 32768)
            {
                zeroRight(display0(), (cutIndex - 1 & 0x1f) + 1);
                display1_$eq(copyLeft(display1(), (cutIndex - 1 >>> 5 & 0x1f) + 1));
                display2_$eq(copyLeft(display2(), cutIndex >>> 10));
            } else
            if(cutIndex <= 0x100000)
            {
                zeroRight(display0(), (cutIndex - 1 & 0x1f) + 1);
                display1_$eq(copyLeft(display1(), (cutIndex - 1 >>> 5 & 0x1f) + 1));
                display2_$eq(copyLeft(display2(), (cutIndex - 1 >>> 10 & 0x1f) + 1));
                display3_$eq(copyLeft(display3(), cutIndex >>> 15));
            } else
            if(cutIndex <= 0x2000000)
            {
                zeroRight(display0(), (cutIndex - 1 & 0x1f) + 1);
                display1_$eq(copyLeft(display1(), (cutIndex - 1 >>> 5 & 0x1f) + 1));
                display2_$eq(copyLeft(display2(), (cutIndex - 1 >>> 10 & 0x1f) + 1));
                display3_$eq(copyLeft(display3(), (cutIndex - 1 >>> 15 & 0x1f) + 1));
                display4_$eq(copyLeft(display4(), cutIndex >>> 20));
            } else
            {
                if(cutIndex > 0x40000000)
                    break label0;
                zeroRight(display0(), (cutIndex - 1 & 0x1f) + 1);
                display1_$eq(copyLeft(display1(), (cutIndex - 1 >>> 5 & 0x1f) + 1));
                display2_$eq(copyLeft(display2(), (cutIndex - 1 >>> 10 & 0x1f) + 1));
                display3_$eq(copyLeft(display3(), (cutIndex - 1 >>> 15 & 0x1f) + 1));
                display4_$eq(copyLeft(display4(), (cutIndex - 1 >>> 20 & 0x1f) + 1));
                display5_$eq(copyLeft(display5(), cutIndex >>> 25));
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    private int requiredDepth(int xor)
    {
        if(xor >= 32) goto _L2; else goto _L1
_L1:
        1;
          goto _L3
_L2:
        if(xor >= 1024) goto _L5; else goto _L4
_L4:
        2;
          goto _L3
_L5:
        if(xor >= 32768) goto _L7; else goto _L6
_L6:
        3;
          goto _L3
_L7:
        if(xor >= 0x100000) goto _L9; else goto _L8
_L8:
        4;
          goto _L3
_L9:
        if(xor >= 0x2000000) goto _L11; else goto _L10
_L10:
        5;
          goto _L3
_L11:
        if(xor >= 0x40000000) goto _L13; else goto _L12
_L12:
        6;
_L3:
        return;
_L13:
        throw new IllegalArgumentException();
    }

    private Vector dropFront0(int cutIndex)
    {
        int blockIndex = cutIndex & ~0x1f;
        int xor = cutIndex ^ endIndex() - 1;
        int d = requiredDepth(xor);
        int shift = cutIndex & ~((1 << 5 * d) - 1);
        Vector s = new Vector(cutIndex - shift, endIndex() - shift, blockIndex - shift);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoPosWritable(focus, blockIndex, focus ^ blockIndex);
        s.preClean(d);
        s.cleanLeftEdge(cutIndex - shift);
        return s;
    }

    private Vector dropBack0(int cutIndex)
    {
        int blockIndex = cutIndex - 1 & ~0x1f;
        int xor = startIndex() ^ cutIndex - 1;
        int d = requiredDepth(xor);
        int shift = startIndex() & ~((1 << 5 * d) - 1);
        Vector s = new Vector(startIndex() - shift, cutIndex - shift, blockIndex - shift);
        s.initFrom(this);
        s.dirty_$eq(dirty());
        s.gotoPosWritable(focus, blockIndex, focus ^ blockIndex);
        s.preClean(d);
        s.cleanRightEdge(cutIndex - shift);
        return s;
    }

    public volatile GenTraversable toTraversable()
    {
        return toTraversable();
    }

    public volatile GenMap groupBy(Function1 f)
    {
        return groupBy(f);
    }

    public volatile GenIterable toIterable()
    {
        return toIterable();
    }

    public volatile boolean isDefinedAt(Object x)
    {
        return isDefinedAt(BoxesRunTime.unboxToInt(x));
    }

    public volatile TraversableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile IterableView view(int from, int until)
    {
        return view(from, until);
    }

    public volatile TraversableView view()
    {
        return view();
    }

    public volatile IterableView view()
    {
        return view();
    }

    public volatile GenSeq toSeq()
    {
        return toSeq();
    }

    public volatile Seq toSeq()
    {
        return toSeq();
    }

    public volatile Traversable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Iterable toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Seq toCollection(Object repr)
    {
        return toCollection(repr);
    }

    public volatile Traversable thisCollection()
    {
        return thisCollection();
    }

    public volatile Iterable thisCollection()
    {
        return thisCollection();
    }

    public volatile Seq thisCollection()
    {
        return thisCollection();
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

    public volatile Seq seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Traversable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Iterable seq()
    {
        return seq();
    }

    public volatile scala.collection.immutable.Seq seq()
    {
        return seq();
    }

    public volatile IndexedSeq seq()
    {
        return seq();
    }

    public volatile Object slice(int from, int until)
    {
        return slice(from, until);
    }

    public volatile Object init()
    {
        return init();
    }

    public volatile Object tail()
    {
        return tail();
    }

    public volatile Object dropRight(int n)
    {
        return dropRight(n);
    }

    public volatile Object takeRight(int n)
    {
        return takeRight(n);
    }

    public volatile Object drop(int n)
    {
        return drop(n);
    }

    public volatile Object take(int n)
    {
        return take(n);
    }

    public volatile Object apply(Object v1)
    {
        return apply(BoxesRunTime.unboxToInt(v1));
    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    public volatile Parallel par()
    {
        return par();
    }

    public Vector(int startIndex, int endIndex, int focus)
    {
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.focus = focus;
        super();
        Traversable.class.$init$(this);
        Iterable.class.$init$(this);
        Seq.class.$init$(this);
        scala.collection.IndexedSeqLike.class.$init$(this);
        scala.collection.IndexedSeq.class.$init$(this);
        IndexedSeq.class.$init$(this);
        VectorPointer.class.$init$(this);
        scala.collection.CustomParallelizable.class.$init$(this);
        dirty = false;
    }

    private final int startIndex;
    private final int endIndex;
    private final int focus;
    private boolean dirty;
    private int depth;
    private Object display0[];
    private Object display1[];
    private Object display2[];
    private Object display3[];
    private Object display4[];
    private Object display5[];
}
