// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KolmogorovSmirnovDistribution.java

package org.apache.commons.math3.distribution;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.fraction.*;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.util.FastMath;

/**
 * @deprecated Class KolmogorovSmirnovDistribution is deprecated
 */

public class KolmogorovSmirnovDistribution
    implements Serializable
{

    public KolmogorovSmirnovDistribution(int n)
        throws NotStrictlyPositiveException
    {
        if(n <= 0)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.NOT_POSITIVE_NUMBER_OF_SAMPLES, Integer.valueOf(n));
        } else
        {
            this.n = n;
            return;
        }
    }

    public double cdf(double d)
        throws MathArithmeticException
    {
        return cdf(d, false);
    }

    public double cdfExact(double d)
        throws MathArithmeticException
    {
        return cdf(d, true);
    }

    public double cdf(double d, boolean exact)
        throws MathArithmeticException
    {
        double ninv = 1.0D / (double)n;
        double ninvhalf = 0.5D * ninv;
        if(d <= ninvhalf)
            return 0.0D;
        if(ninvhalf < d && d <= ninv)
        {
            double res = 1.0D;
            double f = 2D * d - ninv;
            for(int i = 1; i <= n; i++)
                res *= (double)i * f;

            return res;
        }
        if(1.0D - ninv <= d && d < 1.0D)
            return 1.0D - 2D * FastMath.pow(1.0D - d, n);
        if(1.0D <= d)
            return 1.0D;
        else
            return exact ? exactK(d) : roundedK(d);
    }

    private double exactK(double d)
        throws MathArithmeticException
    {
        int k = (int)FastMath.ceil((double)n * d);
        FieldMatrix H = createH(d);
        FieldMatrix Hpower = H.power(n);
        BigFraction pFrac = (BigFraction)Hpower.getEntry(k - 1, k - 1);
        for(int i = 1; i <= n; i++)
            pFrac = pFrac.multiply(i).divide(n);

        return pFrac.bigDecimalValue(20, 4).doubleValue();
    }

    private double roundedK(double d)
        throws MathArithmeticException
    {
        int k = (int)FastMath.ceil((double)n * d);
        FieldMatrix HBigFraction = createH(d);
        int m = HBigFraction.getRowDimension();
        RealMatrix H = new Array2DRowRealMatrix(m, m);
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < m; j++)
                H.setEntry(i, j, ((BigFraction)HBigFraction.getEntry(i, j)).doubleValue());

        }

        RealMatrix Hpower = H.power(n);
        double pFrac = Hpower.getEntry(k - 1, k - 1);
        for(int i = 1; i <= n; i++)
            pFrac *= (double)i / (double)n;

        return pFrac;
    }

    private FieldMatrix createH(double d)
        throws NumberIsTooLargeException, FractionConversionException
    {
        int k = (int)FastMath.ceil((double)n * d);
        int m = 2 * k - 1;
        double hDouble = (double)k - (double)n * d;
        if(hDouble >= 1.0D)
            throw new NumberIsTooLargeException(Double.valueOf(hDouble), Double.valueOf(1.0D), false);
        BigFraction h = null;
        try
        {
            h = new BigFraction(hDouble, 9.9999999999999995E-021D, 10000);
        }
        catch(FractionConversionException e1)
        {
            try
            {
                h = new BigFraction(hDouble, 1E-010D, 10000);
            }
            catch(FractionConversionException e2)
            {
                h = new BigFraction(hDouble, 1.0000000000000001E-005D, 10000);
            }
        }
        BigFraction Hdata[][] = new BigFraction[m][m];
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < m; j++)
                if((i - j) + 1 < 0)
                    Hdata[i][j] = BigFraction.ZERO;
                else
                    Hdata[i][j] = BigFraction.ONE;

        }

        BigFraction hPowers[] = new BigFraction[m];
        hPowers[0] = h;
        for(int i = 1; i < m; i++)
            hPowers[i] = h.multiply(hPowers[i - 1]);

        for(int i = 0; i < m; i++)
        {
            Hdata[i][0] = Hdata[i][0].subtract(hPowers[i]);
            Hdata[m - 1][i] = Hdata[m - 1][i].subtract(hPowers[m - i - 1]);
        }

        if(h.compareTo(BigFraction.ONE_HALF) == 1)
            Hdata[m - 1][0] = Hdata[m - 1][0].add(h.multiply(2).subtract(1).pow(m));
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < i + 1; j++)
            {
                if((i - j) + 1 <= 0)
                    continue;
                for(int g = 2; g <= (i - j) + 1; g++)
                    Hdata[i][j] = Hdata[i][j].divide(g);

            }

        }

        return new Array2DRowFieldMatrix(BigFractionField.getInstance(), Hdata);
    }

    private static final long serialVersionUID = 0xbf2e6c331652d26dL;
    private int n;
}
