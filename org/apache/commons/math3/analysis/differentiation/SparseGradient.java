// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparseGradient.java

package org.apache.commons.math3.analysis.differentiation;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.RealFieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.*;

public class SparseGradient
    implements RealFieldElement, Serializable
{

    private SparseGradient(double value, Map derivatives)
    {
        this.value = value;
        this.derivatives = new HashMap();
        if(derivatives != null)
            this.derivatives.putAll(derivatives);
    }

    private SparseGradient(double value, double scale, Map derivatives)
    {
        this.value = value;
        this.derivatives = new HashMap();
        if(derivatives != null)
        {
            java.util.Map.Entry entry;
            for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext(); this.derivatives.put(entry.getKey(), Double.valueOf(scale * ((Double)entry.getValue()).doubleValue())))
                entry = (java.util.Map.Entry)i$.next();

        }
    }

    public static SparseGradient createConstant(double value)
    {
        return new SparseGradient(value, Collections.emptyMap());
    }

    public static SparseGradient createVariable(int idx, double value)
    {
        return new SparseGradient(value, Collections.singletonMap(Integer.valueOf(idx), Double.valueOf(1.0D)));
    }

    public int numVars()
    {
        return derivatives.size();
    }

    public double getDerivative(int index)
    {
        Double out = (Double)derivatives.get(Integer.valueOf(index));
        return out != null ? out.doubleValue() : 0.0D;
    }

    public double getValue()
    {
        return value;
    }

    public double getReal()
    {
        return value;
    }

    public SparseGradient add(SparseGradient a)
    {
        SparseGradient out = new SparseGradient(value + a.value, derivatives);
        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)out.derivatives.get(Integer.valueOf(id));
            if(old == null)
                out.derivatives.put(Integer.valueOf(id), entry.getValue());
            else
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() + ((Double)entry.getValue()).doubleValue()));
        }

        return out;
    }

    public void addInPlace(SparseGradient a)
    {
        value += a.value;
        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)derivatives.get(Integer.valueOf(id));
            if(old == null)
                derivatives.put(Integer.valueOf(id), entry.getValue());
            else
                derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() + ((Double)entry.getValue()).doubleValue()));
        }

    }

    public SparseGradient add(double c)
    {
        SparseGradient out = new SparseGradient(value + c, derivatives);
        return out;
    }

    public SparseGradient subtract(SparseGradient a)
    {
        SparseGradient out = new SparseGradient(value - a.value, derivatives);
        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)out.derivatives.get(Integer.valueOf(id));
            if(old == null)
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(-((Double)entry.getValue()).doubleValue()));
            else
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() - ((Double)entry.getValue()).doubleValue()));
        }

        return out;
    }

    public SparseGradient subtract(double c)
    {
        return new SparseGradient(value - c, derivatives);
    }

    public SparseGradient multiply(SparseGradient a)
    {
        SparseGradient out = new SparseGradient(value * a.value, Collections.emptyMap());
        java.util.Map.Entry entry;
        for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext(); out.derivatives.put(entry.getKey(), Double.valueOf(a.value * ((Double)entry.getValue()).doubleValue())))
            entry = (java.util.Map.Entry)i$.next();

        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)out.derivatives.get(Integer.valueOf(id));
            if(old == null)
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(value * ((Double)entry.getValue()).doubleValue()));
            else
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() + value * ((Double)entry.getValue()).doubleValue()));
        }

        return out;
    }

    public void multiplyInPlace(SparseGradient a)
    {
        java.util.Map.Entry entry;
        for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext(); derivatives.put(entry.getKey(), Double.valueOf(a.value * ((Double)entry.getValue()).doubleValue())))
            entry = (java.util.Map.Entry)i$.next();

        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)derivatives.get(Integer.valueOf(id));
            if(old == null)
                derivatives.put(Integer.valueOf(id), Double.valueOf(value * ((Double)entry.getValue()).doubleValue()));
            else
                derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() + value * ((Double)entry.getValue()).doubleValue()));
        }

        value *= a.value;
    }

    public SparseGradient multiply(double c)
    {
        return new SparseGradient(value * c, c, derivatives);
    }

    public SparseGradient multiply(int n)
    {
        return new SparseGradient(value * (double)n, n, derivatives);
    }

    public SparseGradient divide(SparseGradient a)
    {
        SparseGradient out = new SparseGradient(value / a.value, Collections.emptyMap());
        java.util.Map.Entry entry;
        for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext(); out.derivatives.put(entry.getKey(), Double.valueOf(((Double)entry.getValue()).doubleValue() / a.value)))
            entry = (java.util.Map.Entry)i$.next();

        for(Iterator i$ = a.derivatives.entrySet().iterator(); i$.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
            int id = ((Integer)entry.getKey()).intValue();
            Double old = (Double)out.derivatives.get(Integer.valueOf(id));
            if(old == null)
                out.derivatives.put(Integer.valueOf(id), Double.valueOf((-out.value / a.value) * ((Double)entry.getValue()).doubleValue()));
            else
                out.derivatives.put(Integer.valueOf(id), Double.valueOf(old.doubleValue() - (out.value / a.value) * ((Double)entry.getValue()).doubleValue()));
        }

        return out;
    }

    public SparseGradient divide(double c)
    {
        return new SparseGradient(value / c, 1.0D / c, derivatives);
    }

    public SparseGradient negate()
    {
        return new SparseGradient(-value, -1D, derivatives);
    }

    public Field getField()
    {
        return new Field() {

            public SparseGradient getZero()
            {
                return SparseGradient.createConstant(0.0D);
            }

            public SparseGradient getOne()
            {
                return SparseGradient.createConstant(1.0D);
            }

            public Class getRuntimeClass()
            {
                return org/apache/commons/math3/analysis/differentiation/SparseGradient;
            }

            public volatile Object getOne()
            {
                return getOne();
            }

            public volatile Object getZero()
            {
                return getZero();
            }

            final SparseGradient this$0;

            
            {
                this$0 = SparseGradient.this;
                super();
            }
        }
;
    }

    public SparseGradient remainder(double a)
    {
        return new SparseGradient(FastMath.IEEEremainder(value, a), derivatives);
    }

    public SparseGradient remainder(SparseGradient a)
    {
        double rem = FastMath.IEEEremainder(value, a.value);
        double k = FastMath.rint((value - rem) / a.value);
        return subtract(a.multiply(k));
    }

    public SparseGradient abs()
    {
        if(Double.doubleToLongBits(value) < 0L)
            return negate();
        else
            return this;
    }

    public SparseGradient ceil()
    {
        return createConstant(FastMath.ceil(value));
    }

    public SparseGradient floor()
    {
        return createConstant(FastMath.floor(value));
    }

    public SparseGradient rint()
    {
        return createConstant(FastMath.rint(value));
    }

    public long round()
    {
        return FastMath.round(value);
    }

    public SparseGradient signum()
    {
        return createConstant(FastMath.signum(value));
    }

    public SparseGradient copySign(SparseGradient sign)
    {
        long m = Double.doubleToLongBits(value);
        long s = Double.doubleToLongBits(sign.value);
        if(m >= 0L && s >= 0L || m < 0L && s < 0L)
            return this;
        else
            return negate();
    }

    public SparseGradient copySign(double sign)
    {
        long m = Double.doubleToLongBits(value);
        long s = Double.doubleToLongBits(sign);
        if(m >= 0L && s >= 0L || m < 0L && s < 0L)
            return this;
        else
            return negate();
    }

    public SparseGradient scalb(int n)
    {
        SparseGradient out = new SparseGradient(FastMath.scalb(value, n), Collections.emptyMap());
        java.util.Map.Entry entry;
        for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext(); out.derivatives.put(entry.getKey(), Double.valueOf(FastMath.scalb(((Double)entry.getValue()).doubleValue(), n))))
            entry = (java.util.Map.Entry)i$.next();

        return out;
    }

    public SparseGradient hypot(SparseGradient y)
    {
        if(Double.isInfinite(value) || Double.isInfinite(y.value))
            return createConstant((1.0D / 0.0D));
        if(Double.isNaN(value) || Double.isNaN(y.value))
            return createConstant((0.0D / 0.0D));
        int expX = FastMath.getExponent(value);
        int expY = FastMath.getExponent(y.value);
        if(expX > expY + 27)
            return abs();
        if(expY > expX + 27)
        {
            return y.abs();
        } else
        {
            int middleExp = (expX + expY) / 2;
            SparseGradient scaledX = scalb(-middleExp);
            SparseGradient scaledY = y.scalb(-middleExp);
            SparseGradient scaledH = scaledX.multiply(scaledX).add(scaledY.multiply(scaledY)).sqrt();
            return scaledH.scalb(middleExp);
        }
    }

    public static SparseGradient hypot(SparseGradient x, SparseGradient y)
    {
        return x.hypot(y);
    }

    public SparseGradient reciprocal()
    {
        return new SparseGradient(1.0D / value, -1D / (value * value), derivatives);
    }

    public SparseGradient sqrt()
    {
        double sqrt = FastMath.sqrt(value);
        return new SparseGradient(sqrt, 0.5D / sqrt, derivatives);
    }

    public SparseGradient cbrt()
    {
        double cbrt = FastMath.cbrt(value);
        return new SparseGradient(cbrt, 1.0D / (3D * cbrt * cbrt), derivatives);
    }

    public SparseGradient rootN(int n)
    {
        if(n == 2)
            return sqrt();
        if(n == 3)
        {
            return cbrt();
        } else
        {
            double root = FastMath.pow(value, 1.0D / (double)n);
            return new SparseGradient(root, 1.0D / ((double)n * FastMath.pow(root, n - 1)), derivatives);
        }
    }

    public SparseGradient pow(double p)
    {
        return new SparseGradient(FastMath.pow(value, p), p * FastMath.pow(value, p - 1.0D), derivatives);
    }

    public SparseGradient pow(int n)
    {
        if(n == 0)
        {
            return (SparseGradient)getField().getOne();
        } else
        {
            double valueNm1 = FastMath.pow(value, n - 1);
            return new SparseGradient(value * valueNm1, (double)n * valueNm1, derivatives);
        }
    }

    public SparseGradient pow(SparseGradient e)
    {
        return log().multiply(e).exp();
    }

    public static SparseGradient pow(double a, SparseGradient x)
    {
        if(a == 0.0D)
        {
            if(x.value == 0.0D)
                return x.compose(1.0D, (-1.0D / 0.0D));
            if(x.value < 0.0D)
                return x.compose((0.0D / 0.0D), (0.0D / 0.0D));
            else
                return (SparseGradient)x.getField().getZero();
        } else
        {
            double ax = FastMath.pow(a, x.value);
            return new SparseGradient(ax, ax * FastMath.log(a), x.derivatives);
        }
    }

    public SparseGradient exp()
    {
        double e = FastMath.exp(value);
        return new SparseGradient(e, e, derivatives);
    }

    public SparseGradient expm1()
    {
        return new SparseGradient(FastMath.expm1(value), FastMath.exp(value), derivatives);
    }

    public SparseGradient log()
    {
        return new SparseGradient(FastMath.log(value), 1.0D / value, derivatives);
    }

    public SparseGradient log10()
    {
        return new SparseGradient(FastMath.log10(value), 1.0D / (FastMath.log(10D) * value), derivatives);
    }

    public SparseGradient log1p()
    {
        return new SparseGradient(FastMath.log1p(value), 1.0D / (1.0D + value), derivatives);
    }

    public SparseGradient cos()
    {
        return new SparseGradient(FastMath.cos(value), -FastMath.sin(value), derivatives);
    }

    public SparseGradient sin()
    {
        return new SparseGradient(FastMath.sin(value), FastMath.cos(value), derivatives);
    }

    public SparseGradient tan()
    {
        double t = FastMath.tan(value);
        return new SparseGradient(t, 1.0D + t * t, derivatives);
    }

    public SparseGradient acos()
    {
        return new SparseGradient(FastMath.acos(value), -1D / FastMath.sqrt(1.0D - value * value), derivatives);
    }

    public SparseGradient asin()
    {
        return new SparseGradient(FastMath.asin(value), 1.0D / FastMath.sqrt(1.0D - value * value), derivatives);
    }

    public SparseGradient atan()
    {
        return new SparseGradient(FastMath.atan(value), 1.0D / (1.0D + value * value), derivatives);
    }

    public SparseGradient atan2(SparseGradient x)
    {
        SparseGradient r = multiply(this).add(x.multiply(x)).sqrt();
        SparseGradient a;
        if(x.value >= 0.0D)
        {
            a = divide(r.add(x)).atan().multiply(2);
        } else
        {
            SparseGradient tmp = divide(r.subtract(x)).atan().multiply(-2);
            a = tmp.add(tmp.value > 0.0D ? 3.1415926535897931D : -3.1415926535897931D);
        }
        a.value = FastMath.atan2(value, x.value);
        return a;
    }

    public static SparseGradient atan2(SparseGradient y, SparseGradient x)
    {
        return y.atan2(x);
    }

    public SparseGradient cosh()
    {
        return new SparseGradient(FastMath.cosh(value), FastMath.sinh(value), derivatives);
    }

    public SparseGradient sinh()
    {
        return new SparseGradient(FastMath.sinh(value), FastMath.cosh(value), derivatives);
    }

    public SparseGradient tanh()
    {
        double t = FastMath.tanh(value);
        return new SparseGradient(t, 1.0D - t * t, derivatives);
    }

    public SparseGradient acosh()
    {
        return new SparseGradient(FastMath.acosh(value), 1.0D / FastMath.sqrt(value * value - 1.0D), derivatives);
    }

    public SparseGradient asinh()
    {
        return new SparseGradient(FastMath.asinh(value), 1.0D / FastMath.sqrt(value * value + 1.0D), derivatives);
    }

    public SparseGradient atanh()
    {
        return new SparseGradient(FastMath.atanh(value), 1.0D / (1.0D - value * value), derivatives);
    }

    public SparseGradient toDegrees()
    {
        return new SparseGradient(FastMath.toDegrees(value), FastMath.toDegrees(1.0D), derivatives);
    }

    public SparseGradient toRadians()
    {
        return new SparseGradient(FastMath.toRadians(value), FastMath.toRadians(1.0D), derivatives);
    }

    public transient double taylor(double delta[])
    {
        double y = value;
        for(int i = 0; i < delta.length; i++)
            y += delta[i] * getDerivative(i);

        return y;
    }

    public SparseGradient compose(double f0, double f1)
    {
        return new SparseGradient(f0, f1, derivatives);
    }

    public SparseGradient linearCombination(SparseGradient a[], SparseGradient b[])
        throws DimensionMismatchException
    {
        SparseGradient out = (SparseGradient)a[0].getField().getZero();
        for(int i = 0; i < a.length; i++)
            out = out.add(a[i].multiply(b[i]));

        double aDouble[] = new double[a.length];
        for(int i = 0; i < a.length; i++)
            aDouble[i] = a[i].getValue();

        double bDouble[] = new double[b.length];
        for(int i = 0; i < b.length; i++)
            bDouble[i] = b[i].getValue();

        out.value = MathArrays.linearCombination(aDouble, bDouble);
        return out;
    }

    public SparseGradient linearCombination(double a[], SparseGradient b[])
    {
        SparseGradient out = (SparseGradient)b[0].getField().getZero();
        for(int i = 0; i < a.length; i++)
            out = out.add(b[i].multiply(a[i]));

        double bDouble[] = new double[b.length];
        for(int i = 0; i < b.length; i++)
            bDouble[i] = b[i].getValue();

        out.value = MathArrays.linearCombination(a, bDouble);
        return out;
    }

    public SparseGradient linearCombination(SparseGradient a1, SparseGradient b1, SparseGradient a2, SparseGradient b2)
    {
        SparseGradient out = a1.multiply(b1).add(a2.multiply(b2));
        out.value = MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value);
        return out;
    }

    public SparseGradient linearCombination(double a1, SparseGradient b1, double a2, SparseGradient b2)
    {
        SparseGradient out = b1.multiply(a1).add(b2.multiply(a2));
        out.value = MathArrays.linearCombination(a1, b1.value, a2, b2.value);
        return out;
    }

    public SparseGradient linearCombination(SparseGradient a1, SparseGradient b1, SparseGradient a2, SparseGradient b2, SparseGradient a3, SparseGradient b3)
    {
        SparseGradient out = a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3));
        out.value = MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value, a3.value, b3.value);
        return out;
    }

    public SparseGradient linearCombination(double a1, SparseGradient b1, double a2, SparseGradient b2, double a3, SparseGradient b3)
    {
        SparseGradient out = b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3));
        out.value = MathArrays.linearCombination(a1, b1.value, a2, b2.value, a3, b3.value);
        return out;
    }

    public SparseGradient linearCombination(SparseGradient a1, SparseGradient b1, SparseGradient a2, SparseGradient b2, SparseGradient a3, SparseGradient b3, SparseGradient a4, 
            SparseGradient b4)
    {
        SparseGradient out = a1.multiply(b1).add(a2.multiply(b2)).add(a3.multiply(b3)).add(a4.multiply(b4));
        out.value = MathArrays.linearCombination(a1.value, b1.value, a2.value, b2.value, a3.value, b3.value, a4.value, b4.value);
        return out;
    }

    public SparseGradient linearCombination(double a1, SparseGradient b1, double a2, SparseGradient b2, double a3, SparseGradient b3, double a4, SparseGradient b4)
    {
        SparseGradient out = b1.multiply(a1).add(b2.multiply(a2)).add(b3.multiply(a3)).add(b4.multiply(a4));
        out.value = MathArrays.linearCombination(a1, b1.value, a2, b2.value, a3, b3.value, a4, b4.value);
        return out;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof SparseGradient)
        {
            SparseGradient rhs = (SparseGradient)other;
            if(!Precision.equals(value, rhs.value, 1))
                return false;
            if(derivatives.size() != rhs.derivatives.size())
                return false;
            for(Iterator i$ = derivatives.entrySet().iterator(); i$.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
                if(!rhs.derivatives.containsKey(entry.getKey()))
                    return false;
                if(!Precision.equals(((Double)entry.getValue()).doubleValue(), ((Double)rhs.derivatives.get(entry.getKey())).doubleValue(), 1))
                    return false;
            }

            return true;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return 743 + 809 * MathUtils.hash(value) + 167 * derivatives.hashCode();
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5, double x6, Object x7)
    {
        return linearCombination(x0, (SparseGradient)x1, x2, (SparseGradient)x3, x4, (SparseGradient)x5, x6, (SparseGradient)x7);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5, Object x6, 
            Object x7)
    {
        return linearCombination((SparseGradient)x0, (SparseGradient)x1, (SparseGradient)x2, (SparseGradient)x3, (SparseGradient)x4, (SparseGradient)x5, (SparseGradient)x6, (SparseGradient)x7);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3, double x4, Object x5)
    {
        return linearCombination(x0, (SparseGradient)x1, x2, (SparseGradient)x3, x4, (SparseGradient)x5);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3, Object x4, Object x5)
    {
        return linearCombination((SparseGradient)x0, (SparseGradient)x1, (SparseGradient)x2, (SparseGradient)x3, (SparseGradient)x4, (SparseGradient)x5);
    }

    public volatile Object linearCombination(double x0, Object x1, double x2, Object x3)
    {
        return linearCombination(x0, (SparseGradient)x1, x2, (SparseGradient)x3);
    }

    public volatile Object linearCombination(Object x0, Object x1, Object x2, Object x3)
    {
        return linearCombination((SparseGradient)x0, (SparseGradient)x1, (SparseGradient)x2, (SparseGradient)x3);
    }

    public volatile Object linearCombination(double x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination(x0, (SparseGradient[])x1);
    }

    public volatile Object linearCombination(Object x0[], Object x1[])
        throws DimensionMismatchException
    {
        return linearCombination((SparseGradient[])x0, (SparseGradient[])x1);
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
        return atan2((SparseGradient)x0);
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
        return pow((SparseGradient)x0);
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
        return hypot((SparseGradient)x0);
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
        return copySign((SparseGradient)x0);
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
        return remainder((SparseGradient)x0);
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
        return divide((SparseGradient)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((SparseGradient)x0);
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
        return subtract((SparseGradient)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
    {
        return add((SparseGradient)x0);
    }

    private static final long serialVersionUID = 0x1332cd1L;
    private double value;
    private final Map derivatives;
}
