// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComposableFunction.java

package org.apache.commons.math.analysis;

import org.apache.commons.math.FunctionEvaluationException;

// Referenced classes of package org.apache.commons.math.analysis:
//            UnivariateRealFunction, BinaryFunction, BivariateRealFunction, MultivariateRealFunction

public abstract class ComposableFunction
    implements UnivariateRealFunction
{

    public ComposableFunction()
    {
    }

    public ComposableFunction of(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(f.value(x));
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction postCompose(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return f.value(ComposableFunction.this.value(x));
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction combine(final UnivariateRealFunction f, final BivariateRealFunction combiner)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return combiner.value(ComposableFunction.this.value(x), f.value(x));
            }

            final BivariateRealFunction val$combiner;
            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                combiner = bivariaterealfunction;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction add(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) + f.value(x);
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction add(final double a)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) + a;
            }

            final double val$a;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                a = d;
                super();
            }
        }
;
    }

    public ComposableFunction subtract(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) - f.value(x);
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction multiply(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) * f.value(x);
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public ComposableFunction multiply(final double scaleFactor)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) * scaleFactor;
            }

            final double val$scaleFactor;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                scaleFactor = d;
                super();
            }
        }
;
    }

    public ComposableFunction divide(final UnivariateRealFunction f)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return ComposableFunction.this.value(x) / f.value(x);
            }

            final UnivariateRealFunction val$f;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                f = univariaterealfunction;
                super();
            }
        }
;
    }

    public MultivariateRealFunction asCollector(final BivariateRealFunction combiner, final double initialValue)
    {
        return new MultivariateRealFunction() {

            public double value(double point[])
                throws FunctionEvaluationException, IllegalArgumentException
            {
                double result = initialValue;
                double arr$[] = point;
                int len$ = arr$.length;
                for(int i$ = 0; i$ < len$; i$++)
                {
                    double entry = arr$[i$];
                    result = combiner.value(result, ComposableFunction.this.value(entry));
                }

                return result;
            }

            final double val$initialValue;
            final BivariateRealFunction val$combiner;
            final ComposableFunction this$0;

            
            {
                this$0 = ComposableFunction.this;
                initialValue = d;
                combiner = bivariaterealfunction;
                super();
            }
        }
;
    }

    public MultivariateRealFunction asCollector(BivariateRealFunction combiner)
    {
        return asCollector(combiner, 0.0D);
    }

    public MultivariateRealFunction asCollector(double initialValue)
    {
        return asCollector(((BivariateRealFunction) (BinaryFunction.ADD)), initialValue);
    }

    public MultivariateRealFunction asCollector()
    {
        return asCollector(((BivariateRealFunction) (BinaryFunction.ADD)), 0.0D);
    }

    public abstract double value(double d)
        throws FunctionEvaluationException;

    public static final ComposableFunction ZERO = new ComposableFunction() {

        public double value(double d)
        {
            return 0.0D;
        }

    }
;
    public static final ComposableFunction ONE = new ComposableFunction() {

        public double value(double d)
        {
            return 1.0D;
        }

    }
;
    public static final ComposableFunction IDENTITY = new ComposableFunction() {

        public double value(double d)
        {
            return d;
        }

    }
;
    public static final ComposableFunction ABS = new ComposableFunction() {

        public double value(double d)
        {
            return Math.abs(d);
        }

    }
;
    public static final ComposableFunction NEGATE = new ComposableFunction() {

        public double value(double d)
        {
            return -d;
        }

    }
;
    public static final ComposableFunction INVERT = new ComposableFunction() {

        public double value(double d)
        {
            return 1.0D / d;
        }

    }
;
    public static final ComposableFunction SIN = new ComposableFunction() {

        public double value(double d)
        {
            return Math.sin(d);
        }

    }
;
    public static final ComposableFunction SQRT = new ComposableFunction() {

        public double value(double d)
        {
            return Math.sqrt(d);
        }

    }
;
    public static final ComposableFunction SINH = new ComposableFunction() {

        public double value(double d)
        {
            return Math.sinh(d);
        }

    }
;
    public static final ComposableFunction EXP = new ComposableFunction() {

        public double value(double d)
        {
            return Math.exp(d);
        }

    }
;
    public static final ComposableFunction EXPM1 = new ComposableFunction() {

        public double value(double d)
        {
            return Math.expm1(d);
        }

    }
;
    public static final ComposableFunction ASIN = new ComposableFunction() {

        public double value(double d)
        {
            return Math.asin(d);
        }

    }
;
    public static final ComposableFunction ATAN = new ComposableFunction() {

        public double value(double d)
        {
            return Math.atan(d);
        }

    }
;
    public static final ComposableFunction TAN = new ComposableFunction() {

        public double value(double d)
        {
            return Math.tan(d);
        }

    }
;
    public static final ComposableFunction TANH = new ComposableFunction() {

        public double value(double d)
        {
            return Math.tanh(d);
        }

    }
;
    public static final ComposableFunction CBRT = new ComposableFunction() {

        public double value(double d)
        {
            return Math.cbrt(d);
        }

    }
;
    public static final ComposableFunction CEIL = new ComposableFunction() {

        public double value(double d)
        {
            return Math.ceil(d);
        }

    }
;
    public static final ComposableFunction FLOOR = new ComposableFunction() {

        public double value(double d)
        {
            return Math.floor(d);
        }

    }
;
    public static final ComposableFunction LOG = new ComposableFunction() {

        public double value(double d)
        {
            return Math.log(d);
        }

    }
;
    public static final ComposableFunction LOG10 = new ComposableFunction() {

        public double value(double d)
        {
            return Math.log10(d);
        }

    }
;
    public static final ComposableFunction LOG1P = new ComposableFunction() {

        public double value(double d)
        {
            return Math.log1p(d);
        }

    }
;
    public static final ComposableFunction COS = new ComposableFunction() {

        public double value(double d)
        {
            return Math.cos(d);
        }

    }
;
    public static final ComposableFunction ACOS = new ComposableFunction() {

        public double value(double d)
        {
            return Math.acos(d);
        }

    }
;
    public static final ComposableFunction COSH = new ComposableFunction() {

        public double value(double d)
        {
            return Math.cosh(d);
        }

    }
;
    public static final ComposableFunction RINT = new ComposableFunction() {

        public double value(double d)
        {
            return Math.rint(d);
        }

    }
;
    public static final ComposableFunction SIGNUM = new ComposableFunction() {

        public double value(double d)
        {
            return Math.signum(d);
        }

    }
;
    public static final ComposableFunction ULP = new ComposableFunction() {

        public double value(double d)
        {
            return Math.ulp(d);
        }

    }
;

}
