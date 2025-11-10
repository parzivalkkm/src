// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DimensionMismatchException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            MathException

public class DimensionMismatchException extends MathException
{

    public DimensionMismatchException(int dimension1, int dimension2)
    {
        super("dimension mismatch {0} != {1}", new Object[] {
            Integer.valueOf(dimension1), Integer.valueOf(dimension2)
        });
        this.dimension1 = dimension1;
        this.dimension2 = dimension2;
    }

    public int getDimension1()
    {
        return dimension1;
    }

    public int getDimension2()
    {
        return dimension2;
    }

    private static final long serialVersionUID = 0xedbc4f87d0fa41d5L;
    private final int dimension1;
    private final int dimension2;
}
