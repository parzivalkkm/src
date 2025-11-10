// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastFourierTransformer.java

package org.apache.commons.math3.transform;

import java.io.Serializable;
import java.lang.reflect.Array;
import org.apache.commons.math3.analysis.FunctionUtils;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.complex.Complex;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.transform:
//            DftNormalization, TransformType, TransformUtils

public class FastFourierTransformer
    implements Serializable
{
    /**
     * @deprecated Class MultiDimensionalComplexMatrix is deprecated
     */

    private static class MultiDimensionalComplexMatrix
        implements Cloneable
    {

        public transient Complex get(int vector[])
            throws DimensionMismatchException
        {
            if(vector == null)
                if(dimensionSize.length > 0)
                    throw new DimensionMismatchException(0, dimensionSize.length);
                else
                    return null;
            if(vector.length != dimensionSize.length)
                throw new DimensionMismatchException(vector.length, dimensionSize.length);
            Object lastDimension = multiDimensionalComplexArray;
            for(int i = 0; i < dimensionSize.length; i++)
                lastDimension = ((Object[])(Object[])lastDimension)[vector[i]];

            return (Complex)lastDimension;
        }

        public transient Complex set(Complex magnitude, int vector[])
            throws DimensionMismatchException
        {
            if(vector == null)
                if(dimensionSize.length > 0)
                    throw new DimensionMismatchException(0, dimensionSize.length);
                else
                    return null;
            if(vector.length != dimensionSize.length)
                throw new DimensionMismatchException(vector.length, dimensionSize.length);
            Object lastDimension[] = (Object[])(Object[])multiDimensionalComplexArray;
            for(int i = 0; i < dimensionSize.length - 1; i++)
                lastDimension = (Object[])(Object[])lastDimension[vector[i]];

            Complex lastValue = (Complex)lastDimension[vector[dimensionSize.length - 1]];
            lastDimension[vector[dimensionSize.length - 1]] = magnitude;
            return lastValue;
        }

        public int[] getDimensionSizes()
        {
            return (int[])dimensionSize.clone();
        }

        public Object getArray()
        {
            return multiDimensionalComplexArray;
        }

        public Object clone()
        {
            MultiDimensionalComplexMatrix mdcm = new MultiDimensionalComplexMatrix(Array.newInstance(org/apache/commons/math3/complex/Complex, dimensionSize));
            clone(mdcm);
            return mdcm;
        }

        private void clone(MultiDimensionalComplexMatrix mdcm)
        {
            int vector[] = new int[dimensionSize.length];
            int size = 1;
            for(int i = 0; i < dimensionSize.length; i++)
                size *= dimensionSize[i];

            int vectorList[][] = new int[size][dimensionSize.length];
            int arr$[][] = vectorList;
            int len$ = arr$.length;
label0:
            for(int i$ = 0; i$ < len$; i$++)
            {
                int nextVector[] = arr$[i$];
                System.arraycopy(vector, 0, nextVector, 0, dimensionSize.length);
                int i = 0;
                do
                {
                    if(i >= dimensionSize.length)
                        continue label0;
                    vector[i]++;
                    if(vector[i] < dimensionSize[i])
                        continue label0;
                    vector[i] = 0;
                    i++;
                } while(true);
            }

            arr$ = vectorList;
            len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                int nextVector[] = arr$[i$];
                mdcm.set(get(nextVector), nextVector);
            }

        }

        protected int dimensionSize[];
        protected Object multiDimensionalComplexArray;

        public MultiDimensionalComplexMatrix(Object multiDimensionalComplexArray)
        {
            this.multiDimensionalComplexArray = multiDimensionalComplexArray;
            int numOfDimensions = 0;
            Object array[];
            for(Object lastDimension = multiDimensionalComplexArray; lastDimension instanceof Object[]; lastDimension = array[0])
            {
                array = (Object[])(Object[])lastDimension;
                numOfDimensions++;
            }

            dimensionSize = new int[numOfDimensions];
            numOfDimensions = 0;
            Object array[];
            for(Object lastDimension = multiDimensionalComplexArray; lastDimension instanceof Object[]; lastDimension = array[0])
            {
                array = (Object[])(Object[])lastDimension;
                dimensionSize[numOfDimensions++] = array.length;
            }

        }
    }


    public FastFourierTransformer(DftNormalization normalization)
    {
        this.normalization = normalization;
    }

    private static void bitReversalShuffle2(double a[], double b[])
    {
        int n = a.length;
        if(!$assertionsDisabled && b.length != n)
            throw new AssertionError();
        int halfOfN = n >> 1;
        int j = 0;
        for(int i = 0; i < n; i++)
        {
            if(i < j)
            {
                double temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                temp = b[i];
                b[i] = b[j];
                b[j] = temp;
            }
            int k;
            for(k = halfOfN; k <= j && k > 0; k >>= 1)
                j -= k;

            j += k;
        }

    }

    private static void normalizeTransformedData(double dataRI[][], DftNormalization normalization, TransformType type)
    {
        double dataR[] = dataRI[0];
        double dataI[] = dataRI[1];
        int n = dataR.length;
        if(!$assertionsDisabled && dataI.length != n)
            throw new AssertionError();
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$transform$DftNormalization[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$transform$DftNormalization = new int[DftNormalization.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$transform$DftNormalization[DftNormalization.STANDARD.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$transform$DftNormalization[DftNormalization.UNITARY.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.transform.DftNormalization[normalization.ordinal()])
        {
        case 1: // '\001'
            if(type == TransformType.INVERSE)
            {
                double scaleFactor = 1.0D / (double)n;
                for(int i = 0; i < n; i++)
                {
                    dataR[i] *= scaleFactor;
                    dataI[i] *= scaleFactor;
                }

            }
            break;

        case 2: // '\002'
            double scaleFactor = 1.0D / FastMath.sqrt(n);
            for(int i = 0; i < n; i++)
            {
                dataR[i] *= scaleFactor;
                dataI[i] *= scaleFactor;
            }

            break;

        default:
            throw new MathIllegalStateException();
        }
    }

    public static void transformInPlace(double dataRI[][], DftNormalization normalization, TransformType type)
    {
        if(dataRI.length != 2)
            throw new DimensionMismatchException(dataRI.length, 2);
        double dataR[] = dataRI[0];
        double dataI[] = dataRI[1];
        if(dataR.length != dataI.length)
            throw new DimensionMismatchException(dataI.length, dataR.length);
        int n = dataR.length;
        if(!ArithmeticUtils.isPowerOfTwo(n))
            throw new MathIllegalArgumentException(LocalizedFormats.NOT_POWER_OF_TWO_CONSIDER_PADDING, new Object[] {
                Integer.valueOf(n)
            });
        if(n == 1)
            return;
        if(n == 2)
        {
            double srcR0 = dataR[0];
            double srcI0 = dataI[0];
            double srcR1 = dataR[1];
            double srcI1 = dataI[1];
            dataR[0] = srcR0 + srcR1;
            dataI[0] = srcI0 + srcI1;
            dataR[1] = srcR0 - srcR1;
            dataI[1] = srcI0 - srcI1;
            normalizeTransformedData(dataRI, normalization, type);
            return;
        }
        bitReversalShuffle2(dataR, dataI);
        if(type == TransformType.INVERSE)
        {
            for(int i0 = 0; i0 < n; i0 += 4)
            {
                int i1 = i0 + 1;
                int i2 = i0 + 2;
                int i3 = i0 + 3;
                double srcR0 = dataR[i0];
                double srcI0 = dataI[i0];
                double srcR1 = dataR[i2];
                double srcI1 = dataI[i2];
                double srcR2 = dataR[i1];
                double srcI2 = dataI[i1];
                double srcR3 = dataR[i3];
                double srcI3 = dataI[i3];
                dataR[i0] = srcR0 + srcR1 + srcR2 + srcR3;
                dataI[i0] = srcI0 + srcI1 + srcI2 + srcI3;
                dataR[i1] = (srcR0 - srcR2) + (srcI3 - srcI1);
                dataI[i1] = (srcI0 - srcI2) + (srcR1 - srcR3);
                dataR[i2] = ((srcR0 - srcR1) + srcR2) - srcR3;
                dataI[i2] = ((srcI0 - srcI1) + srcI2) - srcI3;
                dataR[i3] = (srcR0 - srcR2) + (srcI1 - srcI3);
                dataI[i3] = (srcI0 - srcI2) + (srcR3 - srcR1);
            }

        } else
        {
            for(int i0 = 0; i0 < n; i0 += 4)
            {
                int i1 = i0 + 1;
                int i2 = i0 + 2;
                int i3 = i0 + 3;
                double srcR0 = dataR[i0];
                double srcI0 = dataI[i0];
                double srcR1 = dataR[i2];
                double srcI1 = dataI[i2];
                double srcR2 = dataR[i1];
                double srcI2 = dataI[i1];
                double srcR3 = dataR[i3];
                double srcI3 = dataI[i3];
                dataR[i0] = srcR0 + srcR1 + srcR2 + srcR3;
                dataI[i0] = srcI0 + srcI1 + srcI2 + srcI3;
                dataR[i1] = (srcR0 - srcR2) + (srcI1 - srcI3);
                dataI[i1] = (srcI0 - srcI2) + (srcR3 - srcR1);
                dataR[i2] = ((srcR0 - srcR1) + srcR2) - srcR3;
                dataI[i2] = ((srcI0 - srcI1) + srcI2) - srcI3;
                dataR[i3] = (srcR0 - srcR2) + (srcI3 - srcI1);
                dataI[i3] = (srcI0 - srcI2) + (srcR1 - srcR3);
            }

        }
        int lastN0 = 4;
        int logN0;
        for(int lastLogN0 = 2; lastN0 < n; lastLogN0 = logN0)
        {
            int n0 = lastN0 << 1;
            logN0 = lastLogN0 + 1;
            double wSubN0R = W_SUB_N_R[logN0];
            double wSubN0I = W_SUB_N_I[logN0];
            if(type == TransformType.INVERSE)
                wSubN0I = -wSubN0I;
            for(int destEvenStartIndex = 0; destEvenStartIndex < n; destEvenStartIndex += n0)
            {
                int destOddStartIndex = destEvenStartIndex + lastN0;
                double wSubN0ToRR = 1.0D;
                double wSubN0ToRI = 0.0D;
                for(int r = 0; r < lastN0; r++)
                {
                    double grR = dataR[destEvenStartIndex + r];
                    double grI = dataI[destEvenStartIndex + r];
                    double hrR = dataR[destOddStartIndex + r];
                    double hrI = dataI[destOddStartIndex + r];
                    dataR[destEvenStartIndex + r] = (grR + wSubN0ToRR * hrR) - wSubN0ToRI * hrI;
                    dataI[destEvenStartIndex + r] = grI + wSubN0ToRR * hrI + wSubN0ToRI * hrR;
                    dataR[destOddStartIndex + r] = grR - (wSubN0ToRR * hrR - wSubN0ToRI * hrI);
                    dataI[destOddStartIndex + r] = grI - (wSubN0ToRR * hrI + wSubN0ToRI * hrR);
                    double nextWsubN0ToRR = wSubN0ToRR * wSubN0R - wSubN0ToRI * wSubN0I;
                    double nextWsubN0ToRI = wSubN0ToRR * wSubN0I + wSubN0ToRI * wSubN0R;
                    wSubN0ToRR = nextWsubN0ToRR;
                    wSubN0ToRI = nextWsubN0ToRI;
                }

            }

            lastN0 = n0;
        }

        normalizeTransformedData(dataRI, normalization, type);
    }

    public Complex[] transform(double f[], TransformType type)
    {
        double dataRI[][] = {
            MathArrays.copyOf(f, f.length), new double[f.length]
        };
        transformInPlace(dataRI, normalization, type);
        return TransformUtils.createComplexArray(dataRI);
    }

    public Complex[] transform(UnivariateFunction f, double min, double max, int n, TransformType type)
    {
        double data[] = FunctionUtils.sample(f, min, max, n);
        return transform(data, type);
    }

    public Complex[] transform(Complex f[], TransformType type)
    {
        double dataRI[][] = TransformUtils.createRealImaginaryArray(f);
        transformInPlace(dataRI, normalization, type);
        return TransformUtils.createComplexArray(dataRI);
    }

    /**
     * @deprecated Method mdfft is deprecated
     */

    public Object mdfft(Object mdca, TransformType type)
    {
        MultiDimensionalComplexMatrix mdcm = (MultiDimensionalComplexMatrix)(new MultiDimensionalComplexMatrix(mdca)).clone();
        int dimensionSize[] = mdcm.getDimensionSizes();
        for(int i = 0; i < dimensionSize.length; i++)
            mdfft(mdcm, type, i, new int[0]);

        return mdcm.getArray();
    }

    /**
     * @deprecated Method mdfft is deprecated
     */

    private void mdfft(MultiDimensionalComplexMatrix mdcm, TransformType type, int d, int subVector[])
    {
        int dimensionSize[] = mdcm.getDimensionSizes();
        if(subVector.length == dimensionSize.length)
        {
            Complex temp[] = new Complex[dimensionSize[d]];
            for(int i = 0; i < dimensionSize[d]; i++)
            {
                subVector[d] = i;
                temp[i] = mdcm.get(subVector);
            }

            temp = transform(temp, type);
            for(int i = 0; i < dimensionSize[d]; i++)
            {
                subVector[d] = i;
                mdcm.set(temp[i], subVector);
            }

        } else
        {
            int vector[] = new int[subVector.length + 1];
            System.arraycopy(subVector, 0, vector, 0, subVector.length);
            if(subVector.length == d)
            {
                vector[d] = 0;
                mdfft(mdcm, type, d, vector);
            } else
            {
                for(int i = 0; i < dimensionSize[subVector.length]; i++)
                {
                    vector[subVector.length] = i;
                    mdfft(mdcm, type, d, vector);
                }

            }
        }
    }

    static final long serialVersionUID = 0x1330292L;
    private static final double W_SUB_N_R[] = {
        1.0D, -1D, 6.123233995736766E-017D, 0.70710678118654757D, 0.92387953251128674D, 0.98078528040323043D, 0.99518472667219693D, 0.99879545620517241D, 0.99969881869620425D, 0.9999247018391445D, 
        0.99998117528260111D, 0.99999529380957619D, 0.99999882345170188D, 0.99999970586288223D, 0.99999992646571789D, 0.99999998161642933D, 0.99999999540410733D, 0.99999999885102686D, 0.99999999971275666D, 0.99999999992818922D, 
        0.99999999998204725D, 0.99999999999551181D, 0.99999999999887801D, 0.99999999999971945D, 0.99999999999992983D, 0.99999999999998246D, 0.99999999999999567D, 0.99999999999999889D, 0.99999999999999978D, 0.99999999999999989D, 
        1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 
        1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 
        1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 1.0D, 
        1.0D, 1.0D, 1.0D
    };
    private static final double W_SUB_N_I[] = {
        2.4492935982947064E-016D, -1.2246467991473532E-016D, -1D, -0.70710678118654746D, -0.38268343236508978D, -0.19509032201612825D, -0.098017140329560604D, -0.049067674327418015D, -0.024541228522912288D, -0.012271538285719925D, 
        -0.0061358846491544753D, -0.0030679567629659761D, -0.0015339801862847655D, -0.00076699031874270449D, -0.00038349518757139556D, -0.00019174759731070329D, -9.5873799095977345E-005D, -4.7936899603066881E-005D, -2.3968449808418219E-005D, -1.1984224905069705E-005D, 
        -5.9921124526424275E-006D, -2.9960562263346608E-006D, -1.4980281131690111E-006D, -7.4901405658471574E-007D, -3.7450702829238413E-007D, -1.8725351414619535E-007D, -9.3626757073098084E-008D, -4.6813378536549088E-008D, -2.3406689268274551E-008D, -1.1703344634137277E-008D, 
        -5.8516723170686385E-009D, -2.9258361585343192E-009D, -1.4629180792671596E-009D, -7.3145903963357981E-010D, -3.6572951981678991E-010D, -1.8286475990839495E-010D, -9.1432379954197477E-011D, -4.5716189977098738E-011D, -2.2858094988549369E-011D, -1.1429047494274685E-011D, 
        -5.7145237471373423E-012D, -2.8572618735686711E-012D, -1.4286309367843356E-012D, -7.1431546839216779E-013D, -3.5715773419608389E-013D, -1.7857886709804195E-013D, -8.9289433549020973E-014D, -4.4644716774510487E-014D, -2.2322358387255243E-014D, -1.1161179193627622E-014D, 
        -5.5805895968138108E-015D, -2.7902947984069054E-015D, -1.3951473992034527E-015D, -6.9757369960172635E-016D, -3.4878684980086318E-016D, -1.7439342490043159E-016D, -8.7196712450215794E-017D, -4.3598356225107897E-017D, -2.1799178112553949E-017D, -1.0899589056276974E-017D, 
        -5.4497945281384871E-018D, -2.7248972640692436E-018D, -1.3624486320346218E-018D
    };
    private final DftNormalization normalization;
    static final boolean $assertionsDisabled = !org/apache/commons/math3/transform/FastFourierTransformer.desiredAssertionStatus();

}
