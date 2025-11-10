// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FunctionUtils.java

package org.apache.commons.math3.analysis;

import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableFunction;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableVectorFunction;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.analysis.function.Identity;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.analysis:
//            UnivariateFunction, DifferentiableUnivariateFunction, BivariateFunction, MultivariateFunction, 
//            DifferentiableMultivariateFunction, DifferentiableMultivariateVectorFunction, MultivariateMatrixFunction, MultivariateVectorFunction

public class FunctionUtils
{

    private FunctionUtils()
    {
    }

    public static transient UnivariateFunction compose(UnivariateFunction f[])
    {
        return new UnivariateFunction(f) {

            public double value(double x)
            {
                double r = x;
                for(int i = f.length - 1; i >= 0; i--)
                    r = f[i].value(r);

                return r;
            }

            final UnivariateFunction val$f[];

            
            {
                f = aunivariatefunction;
                super();
            }
        }
;
    }

    public static transient UnivariateDifferentiableFunction compose(UnivariateDifferentiableFunction f[])
    {
        return new UnivariateDifferentiableFunction(f) {

            public double value(double t)
            {
                double r = t;
                for(int i = f.length - 1; i >= 0; i--)
                    r = f[i].value(r);

                return r;
            }

            public DerivativeStructure value(DerivativeStructure t)
            {
                DerivativeStructure r = t;
                for(int i = f.length - 1; i >= 0; i--)
                    r = f[i].value(r);

                return r;
            }

            final UnivariateDifferentiableFunction val$f[];

            
            {
                f = aunivariatedifferentiablefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method compose is deprecated
     */

    public static transient DifferentiableUnivariateFunction compose(DifferentiableUnivariateFunction f[])
    {
        return new DifferentiableUnivariateFunction(f) {

            public double value(double x)
            {
                double r = x;
                for(int i = f.length - 1; i >= 0; i--)
                    r = f[i].value(r);

                return r;
            }

            public UnivariateFunction derivative()
            {
                return new UnivariateFunction() {

                    public double value(double x)
                    {
                        double p = 1.0D;
                        double r = x;
                        for(int i = f.length - 1; i >= 0; i--)
                        {
                            p *= f[i].derivative().value(r);
                            r = f[i].value(r);
                        }

                        return p;
                    }

                    final _cls3 this$0;

                    
                    {
                        this$0 = _cls3.this;
                        super();
                    }
                }
;
            }

            final DifferentiableUnivariateFunction val$f[];

            
            {
                f = adifferentiableunivariatefunction;
                super();
            }
        }
;
    }

    public static transient UnivariateFunction add(UnivariateFunction f[])
    {
        return new UnivariateFunction(f) {

            public double value(double x)
            {
                double r = f[0].value(x);
                for(int i = 1; i < f.length; i++)
                    r += f[i].value(x);

                return r;
            }

            final UnivariateFunction val$f[];

            
            {
                f = aunivariatefunction;
                super();
            }
        }
;
    }

    public static transient UnivariateDifferentiableFunction add(UnivariateDifferentiableFunction f[])
    {
        return new UnivariateDifferentiableFunction(f) {

            public double value(double t)
            {
                double r = f[0].value(t);
                for(int i = 1; i < f.length; i++)
                    r += f[i].value(t);

                return r;
            }

            public DerivativeStructure value(DerivativeStructure t)
                throws DimensionMismatchException
            {
                DerivativeStructure r = f[0].value(t);
                for(int i = 1; i < f.length; i++)
                    r = r.add(f[i].value(t));

                return r;
            }

            final UnivariateDifferentiableFunction val$f[];

            
            {
                f = aunivariatedifferentiablefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method add is deprecated
     */

    public static transient DifferentiableUnivariateFunction add(DifferentiableUnivariateFunction f[])
    {
        return new DifferentiableUnivariateFunction(f) {

            public double value(double x)
            {
                double r = f[0].value(x);
                for(int i = 1; i < f.length; i++)
                    r += f[i].value(x);

                return r;
            }

            public UnivariateFunction derivative()
            {
                return new UnivariateFunction() {

                    public double value(double x)
                    {
                        double r = f[0].derivative().value(x);
                        for(int i = 1; i < f.length; i++)
                            r += f[i].derivative().value(x);

                        return r;
                    }

                    final _cls6 this$0;

                    
                    {
                        this$0 = _cls6.this;
                        super();
                    }
                }
;
            }

            final DifferentiableUnivariateFunction val$f[];

            
            {
                f = adifferentiableunivariatefunction;
                super();
            }
        }
;
    }

    public static transient UnivariateFunction multiply(UnivariateFunction f[])
    {
        return new UnivariateFunction(f) {

            public double value(double x)
            {
                double r = f[0].value(x);
                for(int i = 1; i < f.length; i++)
                    r *= f[i].value(x);

                return r;
            }

            final UnivariateFunction val$f[];

            
            {
                f = aunivariatefunction;
                super();
            }
        }
;
    }

    public static transient UnivariateDifferentiableFunction multiply(UnivariateDifferentiableFunction f[])
    {
        return new UnivariateDifferentiableFunction(f) {

            public double value(double t)
            {
                double r = f[0].value(t);
                for(int i = 1; i < f.length; i++)
                    r *= f[i].value(t);

                return r;
            }

            public DerivativeStructure value(DerivativeStructure t)
            {
                DerivativeStructure r = f[0].value(t);
                for(int i = 1; i < f.length; i++)
                    r = r.multiply(f[i].value(t));

                return r;
            }

            final UnivariateDifferentiableFunction val$f[];

            
            {
                f = aunivariatedifferentiablefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method multiply is deprecated
     */

    public static transient DifferentiableUnivariateFunction multiply(DifferentiableUnivariateFunction f[])
    {
        return new DifferentiableUnivariateFunction(f) {

            public double value(double x)
            {
                double r = f[0].value(x);
                for(int i = 1; i < f.length; i++)
                    r *= f[i].value(x);

                return r;
            }

            public UnivariateFunction derivative()
            {
                return new UnivariateFunction() {

                    public double value(double x)
                    {
                        double sum = 0.0D;
                        for(int i = 0; i < f.length; i++)
                        {
                            double prod = f[i].derivative().value(x);
                            for(int j = 0; j < f.length; j++)
                                if(i != j)
                                    prod *= f[j].value(x);

                            sum += prod;
                        }

                        return sum;
                    }

                    final _cls9 this$0;

                    
                    {
                        this$0 = _cls9.this;
                        super();
                    }
                }
;
            }

            final DifferentiableUnivariateFunction val$f[];

            
            {
                f = adifferentiableunivariatefunction;
                super();
            }
        }
;
    }

    public static UnivariateFunction combine(BivariateFunction combiner, UnivariateFunction f, UnivariateFunction g)
    {
        return new UnivariateFunction(combiner, f, g) {

            public double value(double x)
            {
                return combiner.value(f.value(x), g.value(x));
            }

            final BivariateFunction val$combiner;
            final UnivariateFunction val$f;
            final UnivariateFunction val$g;

            
            {
                combiner = bivariatefunction;
                f = univariatefunction;
                g = univariatefunction1;
                super();
            }
        }
;
    }

    public static MultivariateFunction collector(BivariateFunction combiner, UnivariateFunction f, double initialValue)
    {
        return new MultivariateFunction(combiner, initialValue, f) {

            public double value(double point[])
            {
                double result = combiner.value(initialValue, f.value(point[0]));
                for(int i = 1; i < point.length; i++)
                    result = combiner.value(result, f.value(point[i]));

                return result;
            }

            final BivariateFunction val$combiner;
            final double val$initialValue;
            final UnivariateFunction val$f;

            
            {
                combiner = bivariatefunction;
                initialValue = d;
                f = univariatefunction;
                super();
            }
        }
;
    }

    public static MultivariateFunction collector(BivariateFunction combiner, double initialValue)
    {
        return collector(combiner, ((UnivariateFunction) (new Identity())), initialValue);
    }

    public static UnivariateFunction fix1stArgument(BivariateFunction f, double fixed)
    {
        return new UnivariateFunction(f, fixed) {

            public double value(double x)
            {
                return f.value(fixed, x);
            }

            final BivariateFunction val$f;
            final double val$fixed;

            
            {
                f = bivariatefunction;
                fixed = d;
                super();
            }
        }
;
    }

    public static UnivariateFunction fix2ndArgument(BivariateFunction f, double fixed)
    {
        return new UnivariateFunction(f, fixed) {

            public double value(double x)
            {
                return f.value(x, fixed);
            }

            final BivariateFunction val$f;
            final double val$fixed;

            
            {
                f = bivariatefunction;
                fixed = d;
                super();
            }
        }
;
    }

    public static double[] sample(UnivariateFunction f, double min, double max, int n)
        throws NumberIsTooLargeException, NotStrictlyPositiveException
    {
        if(n <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NOT_POSITIVE_NUMBER_OF_SAMPLES, Integer.valueOf(n));
        if(min >= max)
            throw new NumberIsTooLargeException(Double.valueOf(min), Double.valueOf(max), false);
        double s[] = new double[n];
        double h = (max - min) / (double)n;
        for(int i = 0; i < n; i++)
            s[i] = f.value(min + (double)i * h);

        return s;
    }

    /**
     * @deprecated Method toDifferentiableUnivariateFunction is deprecated
     */

    public static DifferentiableUnivariateFunction toDifferentiableUnivariateFunction(UnivariateDifferentiableFunction f)
    {
        return new DifferentiableUnivariateFunction(f) {

            public double value(double x)
            {
                return f.value(x);
            }

            public UnivariateFunction derivative()
            {
                return new UnivariateFunction() {

                    public double value(double x)
                    {
                        return f.value(new DerivativeStructure(1, 1, 0, x)).getPartialDerivative(new int[] {
                            1
                        });
                    }

                    final _cls14 this$0;

                    
                    {
                        this$0 = _cls14.this;
                        super();
                    }
                }
;
            }

            final UnivariateDifferentiableFunction val$f;

            
            {
                f = univariatedifferentiablefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method toUnivariateDifferential is deprecated
     */

    public static UnivariateDifferentiableFunction toUnivariateDifferential(DifferentiableUnivariateFunction f)
    {
        return new UnivariateDifferentiableFunction(f) {

            public double value(double x)
            {
                return f.value(x);
            }

            public DerivativeStructure value(DerivativeStructure t)
                throws NumberIsTooLargeException
            {
                switch(t.getOrder())
                {
                case 0: // '\0'
                    return new DerivativeStructure(t.getFreeParameters(), 0, f.value(t.getValue()));

                case 1: // '\001'
                    int parameters = t.getFreeParameters();
                    double derivatives[] = new double[parameters + 1];
                    derivatives[0] = f.value(t.getValue());
                    double fPrime = f.derivative().value(t.getValue());
                    int orders[] = new int[parameters];
                    for(int i = 0; i < parameters; i++)
                    {
                        orders[i] = 1;
                        derivatives[i + 1] = fPrime * t.getPartialDerivative(orders);
                        orders[i] = 0;
                    }

                    return new DerivativeStructure(parameters, 1, derivatives);
                }
                throw new NumberIsTooLargeException(Integer.valueOf(t.getOrder()), Integer.valueOf(1), true);
            }

            final DifferentiableUnivariateFunction val$f;

            
            {
                f = differentiableunivariatefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method toDifferentiableMultivariateFunction is deprecated
     */

    public static DifferentiableMultivariateFunction toDifferentiableMultivariateFunction(MultivariateDifferentiableFunction f)
    {
        return new DifferentiableMultivariateFunction(f) {

            public double value(double x[])
            {
                return f.value(x);
            }

            public MultivariateFunction partialDerivative(final int k)
            {
                return new MultivariateFunction() {

                    public double value(double x[])
                    {
                        int n = x.length;
                        DerivativeStructure dsX[] = new DerivativeStructure[n];
                        for(int i = 0; i < n; i++)
                            if(i == k)
                                dsX[i] = new DerivativeStructure(1, 1, 0, x[i]);
                            else
                                dsX[i] = new DerivativeStructure(1, 1, x[i]);

                        DerivativeStructure y = f.value(dsX);
                        return y.getPartialDerivative(new int[] {
                            1
                        });
                    }

                    final int val$k;
                    final _cls16 this$0;

                    
                    {
                        this$0 = _cls16.this;
                        k = i;
                        super();
                    }
                }
;
            }

            public MultivariateVectorFunction gradient()
            {
                return new MultivariateVectorFunction() {

                    public double[] value(double x[])
                    {
                        int n = x.length;
                        DerivativeStructure dsX[] = new DerivativeStructure[n];
                        for(int i = 0; i < n; i++)
                            dsX[i] = new DerivativeStructure(n, 1, i, x[i]);

                        DerivativeStructure y = f.value(dsX);
                        double gradient[] = new double[n];
                        int orders[] = new int[n];
                        for(int i = 0; i < n; i++)
                        {
                            orders[i] = 1;
                            gradient[i] = y.getPartialDerivative(orders);
                            orders[i] = 0;
                        }

                        return gradient;
                    }

                    final _cls16 this$0;

                    
                    {
                        this$0 = _cls16.this;
                        super();
                    }
                }
;
            }

            final MultivariateDifferentiableFunction val$f;

            
            {
                f = multivariatedifferentiablefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method toMultivariateDifferentiableFunction is deprecated
     */

    public static MultivariateDifferentiableFunction toMultivariateDifferentiableFunction(DifferentiableMultivariateFunction f)
    {
        return new MultivariateDifferentiableFunction(f) {

            public double value(double x[])
            {
                return f.value(x);
            }

            public DerivativeStructure value(DerivativeStructure t[])
                throws DimensionMismatchException, NumberIsTooLargeException
            {
                int parameters = t[0].getFreeParameters();
                int order = t[0].getOrder();
                int n = t.length;
                if(order > 1)
                    throw new NumberIsTooLargeException(Integer.valueOf(order), Integer.valueOf(1), true);
                for(int i = 0; i < n; i++)
                {
                    if(t[i].getFreeParameters() != parameters)
                        throw new DimensionMismatchException(t[i].getFreeParameters(), parameters);
                    if(t[i].getOrder() != order)
                        throw new DimensionMismatchException(t[i].getOrder(), order);
                }

                double point[] = new double[n];
                for(int i = 0; i < n; i++)
                    point[i] = t[i].getValue();

                double value = f.value(point);
                double gradient[] = f.gradient().value(point);
                double derivatives[] = new double[parameters + 1];
                derivatives[0] = value;
                int orders[] = new int[parameters];
                for(int i = 0; i < parameters; i++)
                {
                    orders[i] = 1;
                    for(int j = 0; j < n; j++)
                        derivatives[i + 1] += gradient[j] * t[j].getPartialDerivative(orders);

                    orders[i] = 0;
                }

                return new DerivativeStructure(parameters, order, derivatives);
            }

            final DifferentiableMultivariateFunction val$f;

            
            {
                f = differentiablemultivariatefunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method toDifferentiableMultivariateVectorFunction is deprecated
     */

    public static DifferentiableMultivariateVectorFunction toDifferentiableMultivariateVectorFunction(MultivariateDifferentiableVectorFunction f)
    {
        return new DifferentiableMultivariateVectorFunction(f) {

            public double[] value(double x[])
            {
                return f.value(x);
            }

            public MultivariateMatrixFunction jacobian()
            {
                return new MultivariateMatrixFunction() {

                    public double[][] value(double x[])
                    {
                        int n = x.length;
                        DerivativeStructure dsX[] = new DerivativeStructure[n];
                        for(int i = 0; i < n; i++)
                            dsX[i] = new DerivativeStructure(n, 1, i, x[i]);

                        DerivativeStructure y[] = f.value(dsX);
                        double jacobian[][] = new double[y.length][n];
                        int orders[] = new int[n];
                        for(int i = 0; i < y.length; i++)
                        {
                            for(int j = 0; j < n; j++)
                            {
                                orders[j] = 1;
                                jacobian[i][j] = y[i].getPartialDerivative(orders);
                                orders[j] = 0;
                            }

                        }

                        return jacobian;
                    }

                    final _cls18 this$0;

                    
                    {
                        this$0 = _cls18.this;
                        super();
                    }
                }
;
            }

            final MultivariateDifferentiableVectorFunction val$f;

            
            {
                f = multivariatedifferentiablevectorfunction;
                super();
            }
        }
;
    }

    /**
     * @deprecated Method toMultivariateDifferentiableVectorFunction is deprecated
     */

    public static MultivariateDifferentiableVectorFunction toMultivariateDifferentiableVectorFunction(DifferentiableMultivariateVectorFunction f)
    {
        return new MultivariateDifferentiableVectorFunction(f) {

            public double[] value(double x[])
            {
                return f.value(x);
            }

            public DerivativeStructure[] value(DerivativeStructure t[])
                throws DimensionMismatchException, NumberIsTooLargeException
            {
                int parameters = t[0].getFreeParameters();
                int order = t[0].getOrder();
                int n = t.length;
                if(order > 1)
                    throw new NumberIsTooLargeException(Integer.valueOf(order), Integer.valueOf(1), true);
                for(int i = 0; i < n; i++)
                {
                    if(t[i].getFreeParameters() != parameters)
                        throw new DimensionMismatchException(t[i].getFreeParameters(), parameters);
                    if(t[i].getOrder() != order)
                        throw new DimensionMismatchException(t[i].getOrder(), order);
                }

                double point[] = new double[n];
                for(int i = 0; i < n; i++)
                    point[i] = t[i].getValue();

                double value[] = f.value(point);
                double jacobian[][] = f.jacobian().value(point);
                DerivativeStructure merged[] = new DerivativeStructure[value.length];
                for(int k = 0; k < merged.length; k++)
                {
                    double derivatives[] = new double[parameters + 1];
                    derivatives[0] = value[k];
                    int orders[] = new int[parameters];
                    for(int i = 0; i < parameters; i++)
                    {
                        orders[i] = 1;
                        for(int j = 0; j < n; j++)
                            derivatives[i + 1] += jacobian[k][j] * t[j].getPartialDerivative(orders);

                        orders[i] = 0;
                    }

                    merged[k] = new DerivativeStructure(parameters, order, derivatives);
                }

                return merged;
            }

            final DifferentiableMultivariateVectorFunction val$f;

            
            {
                f = differentiablemultivariatevectorfunction;
                super();
            }
        }
;
    }
}
