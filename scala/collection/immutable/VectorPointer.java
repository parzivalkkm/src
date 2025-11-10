// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.scala

package scala.collection.immutable;


public interface VectorPointer
{

    public abstract int depth();

    public abstract void depth_$eq(int i);

    public abstract Object[] display0();

    public abstract void display0_$eq(Object aobj[]);

    public abstract Object[] display1();

    public abstract void display1_$eq(Object aobj[]);

    public abstract Object[] display2();

    public abstract void display2_$eq(Object aobj[]);

    public abstract Object[] display3();

    public abstract void display3_$eq(Object aobj[]);

    public abstract Object[] display4();

    public abstract void display4_$eq(Object aobj[]);

    public abstract Object[] display5();

    public abstract void display5_$eq(Object aobj[]);

    public abstract void initFrom(VectorPointer vectorpointer);

    public abstract void initFrom(VectorPointer vectorpointer, int i);

    public abstract Object getElem(int i, int j);

    public abstract void gotoPos(int i, int j);

    public abstract void gotoNextBlockStart(int i, int j);

    public abstract void gotoNextBlockStartWritable(int i, int j);

    public abstract Object[] copyOf(Object aobj[]);

    public abstract Object[] nullSlotAndCopy(Object aobj[], int i);

    public abstract void stabilize(int i);

    public abstract void gotoPosWritable0(int i, int j);

    public abstract void gotoPosWritable1(int i, int j, int k);

    public abstract Object[] copyRange(Object aobj[], int i, int j);

    public abstract void gotoFreshPosWritable0(int i, int j, int k);

    public abstract void gotoFreshPosWritable1(int i, int j, int k);

    public abstract void debug();
}
