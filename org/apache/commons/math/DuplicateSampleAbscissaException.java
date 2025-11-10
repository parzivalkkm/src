// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DuplicateSampleAbscissaException.java

package org.apache.commons.math;


// Referenced classes of package org.apache.commons.math:
//            MathException

public class DuplicateSampleAbscissaException extends MathException
{

    public DuplicateSampleAbscissaException(double abscissa, int i1, int i2)
    {
        super("Abscissa {0} is duplicated at both indices {1} and {2}", new Object[] {
            Double.valueOf(abscissa), Integer.valueOf(i1), Integer.valueOf(i2)
        });
    }

    public double getDuplicateAbscissa()
    {
        return ((Double)getArguments()[0]).doubleValue();
    }

    private static final long serialVersionUID = 0xe07bc2ab0cb0dbf0L;
}
