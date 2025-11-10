// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinaryFunction.java

package org.apache.commons.math.analysis;

import org.apache.commons.math.FunctionEvaluationException;

// Referenced classes of package org.apache.commons.math.analysis:
//            BivariateRealFunction, ComposableFunction

public abstract class BinaryFunction
    implements BivariateRealFunction
{

    public BinaryFunction()
    {
    }

    public abstract double value(double d, double d1)
        throws FunctionEvaluationException;

    public ComposableFunction fix1stArgument(final double fixedX)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return BinaryFunction.this.value(fixedX, x);
            }

            final double val$fixedX;
            final BinaryFunction this$0;

            
            {
                this$0 = BinaryFunction.this;
                fixedX = d;
                super();
            }
        }
;
    }

    public ComposableFunction fix2ndArgument(final double fixedY)
    {
        return new ComposableFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                return BinaryFunction.this.value(x, fixedY);
            }

            final double val$fixedY;
            final BinaryFunction this$0;

            
            {
                this$0 = BinaryFunction.this;
                fixedY = d;
                super();
            }
        }
;
    }

    public static final BinaryFunction ADD = new BinaryFunction() {

        public double value(double x, double y)
        {
            return x + y;
        }

    }
;
    public static final BinaryFunction SUBTRACT = new BinaryFunction() {

        public double value(double x, double y)
        {
            return x - y;
        }

    }
;
    public static final BinaryFunction MULTIPLY = new BinaryFunction() {

        public double value(double x, double y)
        {
            return x * y;
        }

    }
;
    public static final BinaryFunction DIVIDE = new BinaryFunction() {

        public double value(double x, double y)
        {
            return x / y;
        }

    }
;
    public static final BinaryFunction POW = new BinaryFunction() {

        public double value(double x, double y)
        {
            return Math.pow(x, y);
        }

    }
;
    public static final BinaryFunction ATAN2 = new BinaryFunction() {

        public double value(double x, double y)
        {
            return Math.atan2(x, y);
        }

    }
;

}
