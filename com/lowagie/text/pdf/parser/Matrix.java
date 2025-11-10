// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import java.util.Arrays;

public class Matrix
{

    public Matrix()
    {
    }

    public Matrix(float f, float f1)
    {
        vals[6] = f;
        vals[7] = f1;
    }

    public Matrix(float f, float f1, float f2, float f3, float f4, float f5)
    {
        vals[0] = f;
        vals[1] = f1;
        vals[2] = 0.0F;
        vals[3] = f2;
        vals[4] = f3;
        vals[5] = 0.0F;
        vals[6] = f4;
        vals[7] = f5;
        vals[8] = 1.0F;
    }

    public float get(int i)
    {
        return vals[i];
    }

    public Matrix multiply(Matrix matrix)
    {
        Matrix matrix1 = new Matrix();
        float af[] = vals;
        float af1[] = matrix.vals;
        float af2[] = matrix1.vals;
        af2[0] = af[0] * af1[0] + af[1] * af1[3] + af[2] * af1[6];
        af2[1] = af[0] * af1[1] + af[1] * af1[4] + af[2] * af1[7];
        af2[2] = af[0] * af1[2] + af[1] * af1[5] + af[2] * af1[8];
        af2[3] = af[3] * af1[0] + af[4] * af1[3] + af[5] * af1[6];
        af2[4] = af[3] * af1[1] + af[4] * af1[4] + af[5] * af1[7];
        af2[5] = af[3] * af1[2] + af[4] * af1[5] + af[5] * af1[8];
        af2[6] = af[6] * af1[0] + af[7] * af1[3] + af[8] * af1[6];
        af2[7] = af[6] * af1[1] + af[7] * af1[4] + af[8] * af1[7];
        af2[8] = af[6] * af1[2] + af[7] * af1[5] + af[8] * af1[8];
        return matrix1;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof Matrix))
            return false;
        else
            return Arrays.equals(vals, ((Matrix)obj).vals);
    }

    public int hashCode()
    {
        int i = 1;
        for(int j = 0; j < vals.length; j++)
            i = 31 * i + Float.floatToIntBits(vals[j]);

        return i;
    }

    public String toString()
    {
        return vals[0] + "\t" + vals[1] + "\t" + vals[2] + "\n" + vals[3] + "\t" + vals[4] + "\t" + vals[2] + "\n" + vals[6] + "\t" + vals[7] + "\t" + vals[8];
    }

    public static final int I11 = 0;
    public static final int I12 = 1;
    public static final int I13 = 2;
    public static final int I21 = 3;
    public static final int I22 = 4;
    public static final int I23 = 5;
    public static final int I31 = 6;
    public static final int I32 = 7;
    public static final int I33 = 8;
    private final float vals[] = {
        1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F
    };
}
