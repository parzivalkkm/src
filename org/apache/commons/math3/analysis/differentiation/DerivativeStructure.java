// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DerivativeStructure.java

package org.apache.commons.math3.analysis.differentiation;

import java.io.Serializable;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.RealFieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.analysis.differentiation:
//            DSCompiler

public class DerivativeStructure
    implements RealFieldElement, Serializable
{
    private static class DataTransferObject
        implements Serializable
    {

        private Object readResolve()
        {
            return new DerivativeStructure(variables, order, data);
        }

        private static final long serialVersionUID = 0x133049aL;
        private final int variables;
        private final int order;
        private final double data[];

        public DataTransferObject(int variables, int order, double data[])
        {
            this.variables = variables;
            this.order = order;
            this.data = data;
        }
    }


    private DerivativeStructure(DSCompiler compiler)
    {
        this.compiler = compiler;
        data = new double[compiler.getSize()];
    }

    public DerivativeStructure(int parameters, int order)
        throws NumberIsTooLargeException
    {
        this(DSCompiler.getCompiler(parameters, order));
    }

    public DerivativeStructure(int parameters, int order, double value)
        throws NumberIsTooLargeException
    {
        this(parameters, order);
        data[0] = value;
    }

    public DerivativeStructure(int parameters, int order, int index, double value)
        throws NumberIsTooLargeException
    {
        this(parameters, order, value);
        if(index >= parameters)
            throw new NumberIsTooLargeException(Integer.valueOf(index), Integer.valueOf(parameters), false);
        if(order > 0)
            data[DSCompiler.getCompiler(index, order).getSize()] = 1.0D;
    }

    public DerivativeStructure(double a1, DerivativeStructure ds1, double a2, DerivativeStructure ds2)
        throws DimensionMismatchException
    {
        this(ds1.compiler);
        compiler.checkCompatibility(ds2.compiler);
        compiler.linearCombination(a1, ds1.data, 0, a2, ds2.data, 0, data, 0);
    }

    public DerivativeStructure(double a1, DerivativeStructure ds1, double a2, DerivativeStructure ds2, double a3, DerivativeStructure ds3)
        throws DimensionMismatchException
    {
        this(ds1.compiler);
        compiler.checkCompatibility(ds2.compiler);
        compiler.checkCompatibility(ds3.compiler);
        compiler.linearCombination(a1, ds1.data, 0, a2, ds2.data, 0, a3, ds3.data, 0, data, 0);
    }

    public DerivativeStructure(double a1, DerivativeStructure ds1, double a2, DerivativeStructure ds2, double a3, DerivativeStructure ds3, double a4, DerivativeStructure ds4)
        throws DimensionMismatchException
    {
        this(ds1.compiler);
        compiler.checkCompatibility(ds2.compiler);
        compiler.checkCompatibility(ds3.compiler);
        compiler.checkCompatibility(ds4.compiler);
        compiler.linearCombination(a1, ds1.data, 0, a2, ds2.data, 0, a3, ds3.data, 0, a4, ds4.data, 0, data, 0);
    }

    public transient DerivativeStructure(int parameters, int order, double derivatives[])
        throws DimensionMismatchException, NumberIsTooLargeException
    {
        this(parameters, order);
        if(derivatives.length != data.length)
        {
            throw new DimensionMismatchException(derivatives.length, data.length);
        } else
        {
            System.arraycopy(derivatives, 0, data, 0, data.length);
            return;
        }
    }

    private DerivativeStructure(DerivativeStructure ds)
    {
        compiler = ds.compiler;
        data = (double[])ds.data.clone();
    }

    public int getFreeParameters()
    {
        return compiler.getFreeParameters();
    }

    public int getOrder()
    {
        return compiler.getOrder();
    }

    public DerivativeStructure createConstant(double c)
    {
        return new DerivativeStructure(getFreeParameters(), getOrder(), c);
    }

    public double getReal()
    {
        return data[0];
    }

    public double getValue()
    {
        return data[0];
    }

    public transient double getPartialDerivative(int orders[])
        throws DimensionMismatchException, NumberIsTooLargeException
    {
        return data[compiler.getPartialDerivativeIndex(orders)];
    }

    public double[] getAllDerivatives()
    {
        return (double[])data.clone();
    }

    public DerivativeStructure add(double a)
    {
        DerivativeStructure ds = new DerivativeStructure(this);
        ds.data[0] += a;
        return ds;
    }

    public DerivativeStructure add(DerivativeStructure a)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(a.compiler);
        DerivativeStructure ds = new DerivativeStructure(this);
        compiler.add(data, 0, a.data, 0, ds.data, 0);
        return ds;
    }

    public DerivativeStructure subtract(double a)
    {
        return add(-a);
    }

    public DerivativeStructure subtract(DerivativeStructure a)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(a.compiler);
        DerivativeStructure ds = new DerivativeStructure(this);
        compiler.subtract(data, 0, a.data, 0, ds.data, 0);
        return ds;
    }

    public DerivativeStructure multiply(int n)
    {
        return multiply(n);
    }

    public DerivativeStructure multiply(double a)
    {
        DerivativeStructure ds = new DerivativeStructure(this);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] *= a;

        return ds;
    }

    public DerivativeStructure multiply(DerivativeStructure a)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(a.compiler);
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.multiply(data, 0, a.data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure divide(double a)
    {
        DerivativeStructure ds = new DerivativeStructure(this);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] /= a;

        return ds;
    }

    public DerivativeStructure divide(DerivativeStructure a)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(a.compiler);
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.divide(data, 0, a.data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure remainder(double a)
    {
        DerivativeStructure ds = new DerivativeStructure(this);
        ds.data[0] = FastMath.IEEEremainder(ds.data[0], a);
        return ds;
    }

    public DerivativeStructure remainder(DerivativeStructure a)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(a.compiler);
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.remainder(data, 0, a.data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure negate()
    {
        DerivativeStructure ds = new DerivativeStructure(compiler);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] = -data[i];

        return ds;
    }

    public DerivativeStructure abs()
    {
        if(Double.doubleToLongBits(data[0]) < 0L)
            return negate();
        else
            return this;
    }

    public DerivativeStructure ceil()
    {
        return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), FastMath.ceil(data[0]));
    }

    public DerivativeStructure floor()
    {
        return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), FastMath.floor(data[0]));
    }

    public DerivativeStructure rint()
    {
        return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), FastMath.rint(data[0]));
    }

    public long round()
    {
        return FastMath.round(data[0]);
    }

    public DerivativeStructure signum()
    {
        return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), FastMath.signum(data[0]));
    }

    public DerivativeStructure copySign(DerivativeStructure sign)
    {
        long m = Double.doubleToLongBits(data[0]);
        long s = Double.doubleToLongBits(sign.data[0]);
        if(m >= 0L && s >= 0L || m < 0L && s < 0L)
            return this;
        else
            return negate();
    }

    public DerivativeStructure copySign(double sign)
    {
        long m = Double.doubleToLongBits(data[0]);
        long s = Double.doubleToLongBits(sign);
        if(m >= 0L && s >= 0L || m < 0L && s < 0L)
            return this;
        else
            return negate();
    }

    public int getExponent()
    {
        return FastMath.getExponent(data[0]);
    }

    public DerivativeStructure scalb(int n)
    {
        DerivativeStructure ds = new DerivativeStructure(compiler);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] = FastMath.scalb(data[i], n);

        return ds;
    }

    public DerivativeStructure hypot(DerivativeStructure y)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(y.compiler);
        if(Double.isInfinite(data[0]) || Double.isInfinite(y.data[0]))
            return new DerivativeStructure(compiler.getFreeParameters(), compiler.getFreeParameters(), (1.0D / 0.0D));
        if(Double.isNaN(data[0]) || Double.isNaN(y.data[0]))
            return new DerivativeStructure(compiler.getFreeParameters(), compiler.getFreeParameters(), (0.0D / 0.0D));
        int expX = getExponent();
        int expY = y.getExponent();
        if(expX > expY + 27)
            return abs();
        if(expY > expX + 27)
        {
            return y.abs();
        } else
        {
            int middleExp = (expX + expY) / 2;
            DerivativeStructure scaledX = scalb(-middleExp);
            DerivativeStructure scaledY = y.scalb(-middleExp);
            DerivativeStructure scaledH = scaledX.multiply(scaledX).add(scaledY.multiply(scaledY)).sqrt();
            return scaledH.scalb(middleExp);
        }
    }

    public static DerivativeStructure hypot(DerivativeStructure x, DerivativeStructure y)
        throws DimensionMismatchException
    {
        return x.hypot(y);
    }

    public transient DerivativeStructure compose(double f[])
        throws DimensionMismatchException
    {
        if(f.length != getOrder() + 1)
        {
            throw new DimensionMismatchException(f.length, getOrder() + 1);
        } else
        {
            DerivativeStructure result = new DerivativeStructure(compiler);
            compiler.compose(data, 0, f, result.data, 0);
            return result;
        }
    }

    public DerivativeStructure reciprocal()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.pow(data, 0, -1, result.data, 0);
        return result;
    }

    public DerivativeStructure sqrt()
    {
        return rootN(2);
    }

    public DerivativeStructure cbrt()
    {
        return rootN(3);
    }

    public DerivativeStructure rootN(int n)
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.rootN(data, 0, n, result.data, 0);
        return result;
    }

    public Field getField()
    {
        return new Field() {

            public DerivativeStructure getZero()
            {
                return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), 0.0D);
            }

            public DerivativeStructure getOne()
            {
                return new DerivativeStructure(compiler.getFreeParameters(), compiler.getOrder(), 1.0D);
            }

            public Class getRuntimeClass()
            {
                return org/apache/commons/math3/analysis/differentiation/DerivativeStructure;
            }

            public volatile Object getOne()
            {
                return getOne();
            }

            public volatile Object getZero()
            {
                return getZero();
            }

            final DerivativeStructure this$0;

            
            {
                this$0 = DerivativeStructure.this;
                super();
            }
        }
;
    }

    public static DerivativeStructure pow(double a, DerivativeStructure x)
    {
        DerivativeStructure result = new DerivativeStructure(x.compiler);
        x.compiler.pow(a, x.data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure pow(double p)
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.pow(data, 0, p, result.data, 0);
        return result;
    }

    public DerivativeStructure pow(int n)
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.pow(data, 0, n, result.data, 0);
        return result;
    }

    public DerivativeStructure pow(DerivativeStructure e)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(e.compiler);
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.pow(data, 0, e.data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure exp()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.exp(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure expm1()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.expm1(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure log()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.log(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure log1p()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.log1p(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure log10()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.log10(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure cos()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.cos(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure sin()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.sin(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure tan()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.tan(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure acos()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.acos(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure asin()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.asin(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure atan()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.atan(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure atan2(DerivativeStructure x)
        throws DimensionMismatchException
    {
        compiler.checkCompatibility(x.compiler);
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.atan2(data, 0, x.data, 0, result.data, 0);
        return result;
    }

    public static DerivativeStructure atan2(DerivativeStructure y, DerivativeStructure x)
        throws DimensionMismatchException
    {
        return y.atan2(x);
    }

    public DerivativeStructure cosh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.cosh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure sinh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.sinh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure tanh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.tanh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure acosh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.acosh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure asinh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.asinh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure atanh()
    {
        DerivativeStructure result = new DerivativeStructure(compiler);
        compiler.atanh(data, 0, result.data, 0);
        return result;
    }

    public DerivativeStructure toDegrees()
    {
        DerivativeStructure ds = new DerivativeStructure(compiler);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] = FastMath.toDegrees(data[i]);

        return ds;
    }

    public DerivativeStructure toRadians()
    {
        DerivativeStructure ds = new DerivativeStructure(compiler);
        for(int i = 0; i < ds.data.length; i++)
            ds.data[i] = FastMath.toRadians(data[i]);

        return ds;
    }

    public transient double taylor(double delta[])
        throws MathArithmeticException
    {
        return compiler.taylor(data, 0, delta);
    }

    public DerivativeStructure linearCombination(DerivativeStructure a[], DerivativeStructure b[])
        throws DimensionMismatchException
    {
        double aDouble[] = new double[a.length];
        for(int i = 0; i < a.length; i++)
            aDouble[i] = a[i].getValue();

        double bDouble[] = new double[b.length];
        for(int i = 0; i < b.length; i++)
            bDouble[i] = b[i].getValue();

        double accurateValue = MathArrays.linearCombination(aDouble, bDouble);
        DerivativeStructure simpleValue = (DerivativeStructure)a[0].getField().getZero();
        for(int i = 0; i < a.length; i++)
            simpleValue = simpleValue.add(a[i].multiply(b[i]));

        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(simpleValue.getFreeParameters(), simpleValue.getOrder(), all);
    }

    public DerivativeStructure linearCombination(double a[], DerivativeStructure b[])
        throws DimensionMismatchException
    {
        double bDouble[] = new double[b.length];
        for(int i = 0; i < b.length; i++)
            bDouble[i] = b[i].getValue();

        double accurateValue = MathArrays.linearCombination(a, bDouble);
        DerivativeStructure simpleValue = (DerivativeStructure)b[0].getField().getZero();
        for(int i = 0; i < a.length; i++)
            simpleValue = simpleValue.add(b[i].multiply(a[i]));

        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(simpleValue.getFreeParameters(), simpleValue.getOrder(), all);
    }

    public DerivativeStructure linearCombination(DerivativeStructure a1, DerivativeStructure b1, DerivativeStructure a2, DerivativeStructure b2)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1.getValue(), b1.getValue(), a2.getValue(), b2.getValue());
        DerivativeStructure simpleValue = a1.multiply(b1).add(a2.multiply(b2));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public DerivativeStructure linearCombination(double a1, DerivativeStructure b1, double a2, DerivativeStructure b2)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1, b1.getValue(), a2, b2.getValue());
        DerivativeStructure simpleValue = b1.multiply(a1).add(b2.multiply(a2));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public DerivativeStructure linearCombination(DerivativeStructure a1, DerivativeStructure b1, DerivativeStructure a2, DerivativeStructure b2, DerivativeStructure a3, DerivativeStructure b3)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1.getValue(), b1.getValue(), a2.getValue(), b2.getValue(), a3.getValue(), b3.getValue());
        DerivativeStructure simpleValue = a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public DerivativeStructure linearCombination(double a1, DerivativeStructure b1, double a2, DerivativeStructure b2, double a3, DerivativeStructure b3)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1, b1.getValue(), a2, b2.getValue(), a3, b3.getValue());
        DerivativeStructure simpleValue = b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public DerivativeStructure linearCombination(DerivativeStructure a1, DerivativeStructure b1, DerivativeStructure a2, DerivativeStructure b2, DerivativeStructure a3, DerivativeStructure b3, DerivativeStructure a4, 
            DerivativeStructure b4)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1.getValue(), b1.getValue(), a2.getValue(), b2.getValue(), a3.getValue(), b3.getValue(), a4.getValue(), b4.getValue());
        DerivativeStructure simpleValue = a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3)).add(a4.multiply(b4));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public DerivativeStructure linearCombination(double a1, DerivativeStructure b1, double a2, DerivativeStructure b2, double a3, DerivativeStructure b3, double a4, DerivativeStructure b4)
        throws DimensionMismatchException
    {
        double accurateValue = MathArrays.linearCombination(a1, b1.getValue(), a2, b2.getValue(), a3, b3.getValue(), a4, b4.getValue());
        DerivativeStructure simpleValue = b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3)).add(b4.multiply(a4));
        double all[] = simpleValue.getAllDerivatives();
        all[0] = accurateValue;
        return new DerivativeStructure(getFreeParameters(), getOrder(), all);
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof DerivativeStructure)
        {
            DerivativeStructure rhs = (DerivativeStructure)other;
            return getFreeParameters() == rhs.getFreeParameters() && getOrder() == rhs.getOrder() && MathArrays.equals(data, rhs.data);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return 227 + 229 * getFreeParameters() + 233 * getOrder() + 239 * MathUtils.hash(data);
    }

    private Object writeReplace()
    {
        return new DataTransferObject(compiler.getFreeParameters(), compiler.getOrder(), data);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5, double x6, Object x7)
    {
        return linearCombination(x0, (DerivativeStructure)x1, x2, (DerivativeStructure)x3, x4, (DerivativeStructure)x5, x6, (DerivativeStructure)x7);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5, Object x6, 
            Object x7)
    {
        return linearCombination((DerivativeStructure)x0, (DerivativeStructure)x1, (DerivativeStructure)x2, (DerivativeStructure)x3, (DerivativeStructure)x4, (DerivativeStructure)x5, (DerivativeStructure)x6, (DerivativeStructure)x7);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5)
    {
        return linearCombination(x0, (DerivativeStructure)x1, x2, (DerivativeStructure)x3, x4, (DerivativeStructure)x5);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5)
    {
        return linearCombination((DerivativeStructure)x0, (DerivativeStructure)x1, (DerivativeStructure)x2, (DerivativeStructure)x3, (DerivativeStructure)x4, (DerivativeStructure)x5);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3)
    {
        return linearCombination(x0, (DerivativeStructure)x1, x2, (DerivativeStructure)x3);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3)
    {
        return linearCombination((DerivativeStructure)x0, (DerivativeStructure)x1, (DerivativeStructure)x2, (DerivativeStructure)x3);
    }

    public volatile Object linearCombination(double x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination(x0, (DerivativeStructure[])x1);
    }

    public volatile Object linearCombination(Object x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination((DerivativeStructure[])x0, (DerivativeStructure[])x1);
    }

    public volatile Object atanh()
    {
        return atanh();
    }

    public volatile Object asinh()
    {
        return asinh();
    }

    public volatile Object acosh()
    {
        return acosh();
    }

    public volatile Object tanh()
    {
        return tanh();
    }

    public volatile Object sinh()
    {
        return sinh();
    }

    public volatile Object cosh()
    {
        return cosh();
    }

    public volatile Object atan2(Object x0)
        throws DimensionMismatchException
    {
        return atan2((DerivativeStructure)x0);
    }

    public volatile Object atan()
    {
        return atan();
    }

    public volatile Object asin()
    {
        return asin();
    }

    public volatile Object acos()
    {
        return acos();
    }

    public volatile Object tan()
    {
        return tan();
    }

    public volatile Object sin()
    {
        return sin();
    }

    public volatile Object cos()
    {
        return cos();
    }

    public volatile Object log1p()
    {
        return log1p();
    }

    public volatile Object log()
    {
        return log();
    }

    public volatile Object expm1()
    {
        return expm1();
    }

    public volatile Object exp()
    {
        return exp();
    }

    public volatile Object pow(Object x0)
        throws DimensionMismatchException
    {
        return pow((DerivativeStructure)x0);
    }

    public volatile Object pow(int x0)
    {
        return pow(x0);
    }

    public volatile Object pow(double x0)
    {
        return pow(x0);
    }

    public volatile Object rootN(int x0)
    {
        return rootN(x0);
    }

    public volatile Object cbrt()
    {
        return cbrt();
    }

    public volatile Object sqrt()
    {
        return sqrt();
    }

    public volatile Object reciprocal()
    {
        return reciprocal();
    }

    public volatile Object hypot(Object x0)
        throws DimensionMismatchException
    {
        return hypot((DerivativeStructure)x0);
    }

    public volatile Object scalb(int x0)
    {
        return scalb(x0);
    }

    public volatile Object copySign(double x0)
    {
        return copySign(x0);
    }

    public volatile Object copySign(Object x0)
    {
        return copySign((DerivativeStructure)x0);
    }

    public volatile Object signum()
    {
        return signum();
    }

    public volatile Object rint()
    {
        return rint();
    }

    public volatile Object floor()
    {
        return floor();
    }

    public volatile Object ceil()
    {
        return ceil();
    }

    public volatile Object abs()
    {
        return abs();
    }

    public volatile Object remainder(Object x0)
        throws DimensionMismatchException
    {
        return remainder((DerivativeStructure)x0);
    }

    public volatile Object remainder(double x0)
    {
        return remainder(x0);
    }

    public volatile Object divide(double x0)
    {
        return divide(x0);
    }

    public volatile Object multiply(double x0)
    {
        return multiply(x0);
    }

    public volatile Object subtract(double x0)
    {
        return subtract(x0);
    }

    public volatile Object add(double x0)
    {
        return add(x0);
    }

    public volatile Object divide(Object x0)
        throws NullArgumentException, MathArithmeticException
    {
        return divide((DerivativeStructure)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((DerivativeStructure)x0);
    }

    public volatile Object multiply(int x0)
    {
        return multiply(x0);
    }

    public volatile Object negate()
    {
        return negate();
    }

    public volatile Object subtract(Object x0)
        throws NullArgumentException
    {
        return subtract((DerivativeStructure)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
    {
        return add((DerivativeStructure)x0);
    }

    private static final long serialVersionUID = 0x133049aL;
    private transient DSCompiler compiler;
    private final double data[];

}
