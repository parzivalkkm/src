// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FiniteDifferencesDifferentiator.java

package org.apache.commons.math3.analysis.differentiation;

import java.io.Serializable;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DerivativeStructure, UnivariateFunctionDifferentiator, UnivariateVectorFunctionDifferentiator, UnivariateMatrixFunctionDifferentiator, 
//            UnivariateDifferentiableFunction, UnivariateDifferentiableVectorFunction, UnivariateDifferentiableMatrixFunction

public class FiniteDifferencesDifferentiator
    implements UnivariateFunctionDifferentiator, UnivariateVectorFunctionDifferentiator, UnivariateMatrixFunctionDifferentiator, Serializable
{

    public FiniteDifferencesDifferentiator(int nbPoints, double stepSize)
        throws NotPositiveException, NumberIsTooSmallException
    {
        this(nbPoints, stepSize, (-1.0D / 0.0D), (1.0D / 0.0D));
    }

    public FiniteDifferencesDifferentiator(int nbPoints, double stepSize, double tLower, double tUpper)
        throws NotPositiveException, NumberIsTooSmallException, NumberIsTooLargeException
    {
        if(nbPoints <= 1)
            throw new NumberIsTooSmallException(Double.valueOf(stepSize), Integer.valueOf(1), false);
        this.nbPoints = nbPoints;
        if(stepSize <= 0.0D)
            throw new NotPositiveException(Double.valueOf(stepSize));
        this.stepSize = stepSize;
        halfSampleSpan = 0.5D * stepSize * (double)(nbPoints - 1);
        if(2D * halfSampleSpan >= tUpper - tLower)
        {
            throw new NumberIsTooLargeException(Double.valueOf(2D * halfSampleSpan), Double.valueOf(tUpper - tLower), false);
        } else
        {
            double safety = FastMath.ulp(halfSampleSpan);
            tMin = tLower + halfSampleSpan + safety;
            tMax = tUpper - halfSampleSpan - safety;
            return;
        }
    }

    public int getNbPoints()
    {
        return nbPoints;
    }

    public double getStepSize()
    {
        return stepSize;
    }

    private DerivativeStructure evaluate(DerivativeStructure t, double t0, double y[])
        throws NumberIsTooLargeException
    {
        double top[] = new double[nbPoints];
        double bottom[] = new double[nbPoints];
        for(int i = 0; i < nbPoints; i++)
        {
            bottom[i] = y[i];
            for(int j = 1; j <= i; j++)
                bottom[i - j] = (bottom[(i - j) + 1] - bottom[i - j]) / ((double)j * stepSize);

            top[i] = bottom[0];
        }

        int order = t.getOrder();
        int parameters = t.getFreeParameters();
        double derivatives[] = t.getAllDerivatives();
        double dt0 = t.getValue() - t0;
        DerivativeStructure interpolation = new DerivativeStructure(parameters, order, 0.0D);
        DerivativeStructure monomial = null;
        for(int i = 0; i < nbPoints; i++)
        {
            if(i == 0)
            {
                monomial = new DerivativeStructure(parameters, order, 1.0D);
            } else
            {
                derivatives[0] = dt0 - (double)(i - 1) * stepSize;
                DerivativeStructure deltaX = new DerivativeStructure(parameters, order, derivatives);
                monomial = monomial.multiply(deltaX);
            }
            interpolation = interpolation.add(monomial.multiply(top[i]));
        }

        return interpolation;
    }

    public UnivariateDifferentiableFunction differentiate(final UnivariateFunction function)
    {
        return new UnivariateDifferentiableFunction() {

            public double value(double x)
                throws MathIllegalArgumentException
            {
                return function.value(x);
            }

            public DerivativeStructure value(DerivativeStructure t)
                throws MathIllegalArgumentException
            {
                if(t.getOrder() >= nbPoints)
                    throw new NumberIsTooLargeException(Integer.valueOf(t.getOrder()), Integer.valueOf(nbPoints), false);
                double t0 = FastMath.max(FastMath.min(t.getValue(), tMax), tMin) - halfSampleSpan;
                double y[] = new double[nbPoints];
                for(int i = 0; i < nbPoints; i++)
                    y[i] = function.value(t0 + (double)i * stepSize);

                return evaluate(t, t0, y);
            }

            final UnivariateFunction val$function;
            final FiniteDifferencesDifferentiator this$0;

            
            {
                this$0 = FiniteDifferencesDifferentiator.this;
                function = univariatefunction;
                super();
            }
        }
;
    }

    public UnivariateDifferentiableVectorFunction differentiate(final UnivariateVectorFunction function)
    {
        return new UnivariateDifferentiableVectorFunction() {

            public double[] value(double x)
                throws MathIllegalArgumentException
            {
                return function.value(x);
            }

            public DerivativeStructure[] value(DerivativeStructure t)
                throws MathIllegalArgumentException
            {
                if(t.getOrder() >= nbPoints)
                    throw new NumberIsTooLargeException(Integer.valueOf(t.getOrder()), Integer.valueOf(nbPoints), false);
                double t0 = FastMath.max(FastMath.min(t.getValue(), tMax), tMin) - halfSampleSpan;
                double y[][] = (double[][])null;
                for(int i = 0; i < nbPoints; i++)
                {
                    double v[] = function.value(t0 + (double)i * stepSize);
                    if(i == 0)
                        y = new double[v.length][nbPoints];
                    for(int j = 0; j < v.length; j++)
                        y[j][i] = v[j];

                }

                DerivativeStructure value[] = new DerivativeStructure[y.length];
                for(int j = 0; j < value.length; j++)
                    value[j] = evaluate(t, t0, y[j]);

                return value;
            }

            final UnivariateVectorFunction val$function;
            final FiniteDifferencesDifferentiator this$0;

            
            {
                this$0 = FiniteDifferencesDifferentiator.this;
                function = univariatevectorfunction;
                super();
            }
        }
;
    }

    public UnivariateDifferentiableMatrixFunction differentiate(final UnivariateMatrixFunction function)
    {
        return new UnivariateDifferentiableMatrixFunction() {

            public double[][] value(double x)
                throws MathIllegalArgumentException
            {
                return function.value(x);
            }

            public DerivativeStructure[][] value(DerivativeStructure t)
                throws MathIllegalArgumentException
            {
                if(t.getOrder() >= nbPoints)
                    throw new NumberIsTooLargeException(Integer.valueOf(t.getOrder()), Integer.valueOf(nbPoints), false);
                double t0 = FastMath.max(FastMath.min(t.getValue(), tMax), tMin) - halfSampleSpan;
                double y[][][] = (double[][][])null;
                for(int i = 0; i < nbPoints; i++)
                {
                    double v[][] = function.value(t0 + (double)i * stepSize);
                    if(i == 0)
                        y = new double[v.length][v[0].length][nbPoints];
                    for(int j = 0; j < v.length; j++)
                    {
                        for(int k = 0; k < v[j].length; k++)
                            y[j][k][i] = v[j][k];

                    }

                }

                DerivativeStructure value[][] = new DerivativeStructure[y.length][y[0].length];
                for(int j = 0; j < value.length; j++)
                {
                    for(int k = 0; k < y[j].length; k++)
                        value[j][k] = evaluate(t, t0, y[j][k]);

                }

                return value;
            }

            final UnivariateMatrixFunction val$function;
            final FiniteDifferencesDifferentiator this$0;

            
            {
                this$0 = FiniteDifferencesDifferentiator.this;
                function = univariatematrixfunction;
                super();
            }
        }
;
    }

    private static final long serialVersionUID = 0x1330555L;
    private final int nbPoints;
    private final double stepSize;
    private final double halfSampleSpan;
    private final double tMin;
    private final double tMax;






}
