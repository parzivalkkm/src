// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonSquareMatrixException.java

package org.apache.commons.math.linear;


// Referenced classes of package org.apache.commons.math.linear:
//            InvalidMatrixException

public class NonSquareMatrixException extends InvalidMatrixException
{

    public NonSquareMatrixException(int rows, int columns)
    {
        super("a {0}x{1} matrix was provided instead of a square matrix", new Object[] {
            Integer.valueOf(rows), Integer.valueOf(columns)
        });
    }

    private static final long serialVersionUID = 0x7cd8f314dedfdac2L;
}
