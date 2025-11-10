// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldHermiteInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.MathUtils;

public class FieldHermiteInterpolator
{

    public FieldHermiteInterpolator()
    {
    }

    public transient void addSamplePoint(FieldElement x, FieldElement value[][])
        throws ZeroException, MathArithmeticException, DimensionMismatchException, NullArgumentException
    {
        MathUtils.checkNotNull(x);
        FieldElement factorial = (FieldElement)x.getField().getOne();
        for(int i = 0; i < value.length; i++)
        {
            FieldElement y[] = (FieldElement[])value[i].clone();
            if(i > 1)
            {
                factorial = (FieldElement)factorial.multiply(i);
                FieldElement inv = (FieldElement)factorial.reciprocal();
                for(int j = 0; j < y.length; j++)
                    y[j] = (FieldElement)y[j].multiply(inv);

            }
            int n = abscissae.size();
            bottomDiagonal.add(n - i, y);
            FieldElement bottom0[] = y;
            for(int j = i; j < n; j++)
            {
                FieldElement bottom1[] = (FieldElement[])bottomDiagonal.get(n - (j + 1));
                if(x.equals(abscissae.get(n - (j + 1))))
                    throw new ZeroException(LocalizedFormats.DUPLICATED_ABSCISSA_DIVISION_BY_ZERO, new Object[] {
                        x
                    });
                FieldElement inv = (FieldElement)((FieldElement)x.subtract(abscissae.get(n - (j + 1)))).reciprocal();
                for(int k = 0; k < y.length; k++)
                    bottom1[k] = (FieldElement)inv.multiply(bottom0[k].subtract(bottom1[k]));

                bottom0 = bottom1;
            }

            topDiagonal.add(bottom0.clone());
            abscissae.add(x);
        }

    }

    public FieldElement[] value(FieldElement x)
        throws NoDataException, NullArgumentException
    {
        MathUtils.checkNotNull(x);
        if(abscissae.isEmpty())
            throw new NoDataException(LocalizedFormats.EMPTY_INTERPOLATION_SAMPLE);
        FieldElement value[] = (FieldElement[])MathArrays.buildArray(x.getField(), ((FieldElement[])topDiagonal.get(0)).length);
        FieldElement valueCoeff = (FieldElement)x.getField().getOne();
        for(int i = 0; i < topDiagonal.size(); i++)
        {
            FieldElement dividedDifference[] = (FieldElement[])topDiagonal.get(i);
            for(int k = 0; k < value.length; k++)
                value[k] = (FieldElement)value[k].add(dividedDifference[k].multiply(valueCoeff));

            FieldElement deltaX = (FieldElement)x.subtract(abscissae.get(i));
            valueCoeff = (FieldElement)valueCoeff.multiply(deltaX);
        }

        return value;
    }

    public FieldElement[][] derivatives(FieldElement x, int order)
        throws NoDataException, NullArgumentException
    {
        MathUtils.checkNotNull(x);
        if(abscissae.isEmpty())
            throw new NoDataException(LocalizedFormats.EMPTY_INTERPOLATION_SAMPLE);
        FieldElement zero = (FieldElement)x.getField().getZero();
        FieldElement one = (FieldElement)x.getField().getOne();
        FieldElement tj[] = (FieldElement[])MathArrays.buildArray(x.getField(), order + 1);
        tj[0] = zero;
        for(int i = 0; i < order; i++)
            tj[i + 1] = (FieldElement)tj[i].add(one);

        FieldElement derivatives[][] = (FieldElement[][])MathArrays.buildArray(x.getField(), order + 1, ((FieldElement[])topDiagonal.get(0)).length);
        FieldElement valueCoeff[] = (FieldElement[])MathArrays.buildArray(x.getField(), order + 1);
        valueCoeff[0] = (FieldElement)x.getField().getOne();
        for(int i = 0; i < topDiagonal.size(); i++)
        {
            FieldElement dividedDifference[] = (FieldElement[])topDiagonal.get(i);
            FieldElement deltaX = (FieldElement)x.subtract(abscissae.get(i));
            for(int j = order; j >= 0; j--)
            {
                for(int k = 0; k < derivatives[j].length; k++)
                    derivatives[j][k] = (FieldElement)derivatives[j][k].add(dividedDifference[k].multiply(valueCoeff[j]));

                valueCoeff[j] = (FieldElement)valueCoeff[j].multiply(deltaX);
                if(j > 0)
                    valueCoeff[j] = (FieldElement)valueCoeff[j].add(tj[j].multiply(valueCoeff[j - 1]));
            }

        }

        return derivatives;
    }

    private final List abscissae = new ArrayList();
    private final List topDiagonal = new ArrayList();
    private final List bottomDiagonal = new ArrayList();
}
