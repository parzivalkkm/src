// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubHyperplane.java

package org.apache.commons.math3.geometry.partitioning;


// Referenced classes of package org.apache.commons.math3.geometry.partitioning:
//            Hyperplane, Side

public interface SubHyperplane
{
    public static class SplitSubHyperplane
    {

        public SubHyperplane getPlus()
        {
            return plus;
        }

        public SubHyperplane getMinus()
        {
            return minus;
        }

        private final SubHyperplane plus;
        private final SubHyperplane minus;

        public SplitSubHyperplane(SubHyperplane plus, SubHyperplane minus)
        {
            this.plus = plus;
            this.minus = minus;
        }
    }


    public abstract SubHyperplane copySelf();

    public abstract Hyperplane getHyperplane();

    public abstract boolean isEmpty();

    public abstract double getSize();

    public abstract Side side(Hyperplane hyperplane);

    public abstract SplitSubHyperplane split(Hyperplane hyperplane);

    public abstract SubHyperplane reunite(SubHyperplane subhyperplane);
}
