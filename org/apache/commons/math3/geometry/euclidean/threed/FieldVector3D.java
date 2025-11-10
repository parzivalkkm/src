// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldVector3D.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.io.Serializable;
import java.text.NumberFormat;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.RealFieldElement;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D, Vector3DFormat

public class FieldVector3D
    implements Serializable
{

    public FieldVector3D(RealFieldElement x, RealFieldElement y, RealFieldElement z)
    {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public FieldVector3D(RealFieldElement v[])
        throws DimensionMismatchException
    {
        if(v.length != 3)
        {
            throw new DimensionMismatchException(v.length, 3);
        } else
        {
            x = v[0];
            y = v[1];
            z = v[2];
            return;
        }
    }

    public FieldVector3D(RealFieldElement alpha, RealFieldElement delta)
    {
        RealFieldElement cosDelta = (RealFieldElement)delta.cos();
        x = (RealFieldElement)((RealFieldElement)alpha.cos()).multiply(cosDelta);
        y = (RealFieldElement)((RealFieldElement)alpha.sin()).multiply(cosDelta);
        z = (RealFieldElement)delta.sin();
    }

    public FieldVector3D(RealFieldElement a, FieldVector3D u)
    {
        x = (RealFieldElement)a.multiply(u.x);
        y = (RealFieldElement)a.multiply(u.y);
        z = (RealFieldElement)a.multiply(u.z);
    }

    public FieldVector3D(RealFieldElement a, Vector3D u)
    {
        x = (RealFieldElement)a.multiply(u.getX());
        y = (RealFieldElement)a.multiply(u.getY());
        z = (RealFieldElement)a.multiply(u.getZ());
    }

    public FieldVector3D(double a, FieldVector3D u)
    {
        x = (RealFieldElement)u.x.multiply(a);
        y = (RealFieldElement)u.y.multiply(a);
        z = (RealFieldElement)u.z.multiply(a);
    }

    public FieldVector3D(RealFieldElement a1, FieldVector3D u1, RealFieldElement a2, FieldVector3D u2)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ());
    }

    public FieldVector3D(RealFieldElement a1, Vector3D u1, RealFieldElement a2, Vector3D u2)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(u1.getX(), a1, u2.getX(), a2);
        y = (RealFieldElement)prototype.linearCombination(u1.getY(), a1, u2.getY(), a2);
        z = (RealFieldElement)prototype.linearCombination(u1.getZ(), a1, u2.getZ(), a2);
    }

    public FieldVector3D(double a1, FieldVector3D u1, double a2, FieldVector3D u2)
    {
        RealFieldElement prototype = u1.getX();
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ());
    }

    public FieldVector3D(RealFieldElement a1, FieldVector3D u1, RealFieldElement a2, FieldVector3D u2, RealFieldElement a3, FieldVector3D u3)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX(), a3, u3.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY(), a3, u3.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ(), a3, u3.getZ());
    }

    public FieldVector3D(RealFieldElement a1, Vector3D u1, RealFieldElement a2, Vector3D u2, RealFieldElement a3, Vector3D u3)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(u1.getX(), a1, u2.getX(), a2, u3.getX(), a3);
        y = (RealFieldElement)prototype.linearCombination(u1.getY(), a1, u2.getY(), a2, u3.getY(), a3);
        z = (RealFieldElement)prototype.linearCombination(u1.getZ(), a1, u2.getZ(), a2, u3.getZ(), a3);
    }

    public FieldVector3D(double a1, FieldVector3D u1, double a2, FieldVector3D u2, double a3, FieldVector3D u3)
    {
        RealFieldElement prototype = u1.getX();
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX(), a3, u3.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY(), a3, u3.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ(), a3, u3.getZ());
    }

    public FieldVector3D(RealFieldElement a1, FieldVector3D u1, RealFieldElement a2, FieldVector3D u2, RealFieldElement a3, FieldVector3D u3, RealFieldElement a4, 
            FieldVector3D u4)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX(), a3, u3.getX(), a4, u4.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY(), a3, u3.getY(), a4, u4.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ(), a3, u3.getZ(), a4, u4.getZ());
    }

    public FieldVector3D(RealFieldElement a1, Vector3D u1, RealFieldElement a2, Vector3D u2, RealFieldElement a3, Vector3D u3, RealFieldElement a4, 
            Vector3D u4)
    {
        RealFieldElement prototype = a1;
        x = (RealFieldElement)prototype.linearCombination(u1.getX(), a1, u2.getX(), a2, u3.getX(), a3, u4.getX(), a4);
        y = (RealFieldElement)prototype.linearCombination(u1.getY(), a1, u2.getY(), a2, u3.getY(), a3, u4.getY(), a4);
        z = (RealFieldElement)prototype.linearCombination(u1.getZ(), a1, u2.getZ(), a2, u3.getZ(), a3, u4.getZ(), a4);
    }

    public FieldVector3D(double a1, FieldVector3D u1, double a2, FieldVector3D u2, double a3, FieldVector3D u3, double a4, FieldVector3D u4)
    {
        RealFieldElement prototype = u1.getX();
        x = (RealFieldElement)prototype.linearCombination(a1, u1.getX(), a2, u2.getX(), a3, u3.getX(), a4, u4.getX());
        y = (RealFieldElement)prototype.linearCombination(a1, u1.getY(), a2, u2.getY(), a3, u3.getY(), a4, u4.getY());
        z = (RealFieldElement)prototype.linearCombination(a1, u1.getZ(), a2, u2.getZ(), a3, u3.getZ(), a4, u4.getZ());
    }

    public RealFieldElement getX()
    {
        return x;
    }

    public RealFieldElement getY()
    {
        return y;
    }

    public RealFieldElement getZ()
    {
        return z;
    }

    public RealFieldElement[] toArray()
    {
        RealFieldElement array[] = (RealFieldElement[])MathArrays.buildArray(x.getField(), 3);
        array[0] = x;
        array[1] = y;
        array[2] = z;
        return array;
    }

    public Vector3D toVector3D()
    {
        return new Vector3D(x.getReal(), y.getReal(), z.getReal());
    }

    public RealFieldElement getNorm1()
    {
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)x.abs()).add(y.abs())).add(z.abs());
    }

    public RealFieldElement getNorm()
    {
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)x.multiply(x)).add(y.multiply(y))).add(z.multiply(z))).sqrt();
    }

    public RealFieldElement getNormSq()
    {
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)x.multiply(x)).add(y.multiply(y))).add(z.multiply(z));
    }

    public RealFieldElement getNormInf()
    {
        RealFieldElement xAbs = (RealFieldElement)x.abs();
        RealFieldElement yAbs = (RealFieldElement)y.abs();
        RealFieldElement zAbs = (RealFieldElement)z.abs();
        if(xAbs.getReal() <= yAbs.getReal())
            if(yAbs.getReal() <= zAbs.getReal())
                return zAbs;
            else
                return yAbs;
        if(xAbs.getReal() <= zAbs.getReal())
            return zAbs;
        else
            return xAbs;
    }

    public RealFieldElement getAlpha()
    {
        return (RealFieldElement)y.atan2(x);
    }

    public RealFieldElement getDelta()
    {
        return (RealFieldElement)((RealFieldElement)z.divide(getNorm())).asin();
    }

    public FieldVector3D add(FieldVector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.add(v.x), (RealFieldElement)y.add(v.y), (RealFieldElement)z.add(v.z));
    }

    public FieldVector3D add(Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.add(v.getX()), (RealFieldElement)y.add(v.getY()), (RealFieldElement)z.add(v.getZ()));
    }

    public FieldVector3D add(RealFieldElement factor, FieldVector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.getField().getOne(), this, factor, v);
    }

    public FieldVector3D add(RealFieldElement factor, Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.add(factor.multiply(v.getX())), (RealFieldElement)y.add(factor.multiply(v.getY())), (RealFieldElement)z.add(factor.multiply(v.getZ())));
    }

    public FieldVector3D add(double factor, FieldVector3D v)
    {
        return new FieldVector3D(1.0D, this, factor, v);
    }

    public FieldVector3D add(double factor, Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.add(factor * v.getX()), (RealFieldElement)y.add(factor * v.getY()), (RealFieldElement)z.add(factor * v.getZ()));
    }

    public FieldVector3D subtract(FieldVector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.subtract(v.x), (RealFieldElement)y.subtract(v.y), (RealFieldElement)z.subtract(v.z));
    }

    public FieldVector3D subtract(Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.subtract(v.getX()), (RealFieldElement)y.subtract(v.getY()), (RealFieldElement)z.subtract(v.getZ()));
    }

    public FieldVector3D subtract(RealFieldElement factor, FieldVector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.getField().getOne(), this, (RealFieldElement)factor.negate(), v);
    }

    public FieldVector3D subtract(RealFieldElement factor, Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.subtract(factor.multiply(v.getX())), (RealFieldElement)y.subtract(factor.multiply(v.getY())), (RealFieldElement)z.subtract(factor.multiply(v.getZ())));
    }

    public FieldVector3D subtract(double factor, FieldVector3D v)
    {
        return new FieldVector3D(1.0D, this, -factor, v);
    }

    public FieldVector3D subtract(double factor, Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.subtract(factor * v.getX()), (RealFieldElement)y.subtract(factor * v.getY()), (RealFieldElement)z.subtract(factor * v.getZ()));
    }

    public FieldVector3D normalize()
        throws MathArithmeticException
    {
        RealFieldElement s = getNorm();
        if(s.getReal() == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR, new Object[0]);
        else
            return scalarMultiply((RealFieldElement)s.reciprocal());
    }

    public FieldVector3D orthogonal()
        throws MathArithmeticException
    {
        double threshold = 0.59999999999999998D * getNorm().getReal();
        if(threshold == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        if(FastMath.abs(x.getReal()) <= threshold)
        {
            RealFieldElement inverse = (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)y.multiply(y)).add(z.multiply(z))).sqrt()).reciprocal();
            return new FieldVector3D((RealFieldElement)inverse.getField().getZero(), (RealFieldElement)inverse.multiply(z), (RealFieldElement)((RealFieldElement)inverse.multiply(y)).negate());
        }
        if(FastMath.abs(y.getReal()) <= threshold)
        {
            RealFieldElement inverse = (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)x.multiply(x)).add(z.multiply(z))).sqrt()).reciprocal();
            return new FieldVector3D((RealFieldElement)((RealFieldElement)inverse.multiply(z)).negate(), (RealFieldElement)inverse.getField().getZero(), (RealFieldElement)inverse.multiply(x));
        } else
        {
            RealFieldElement inverse = (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)x.multiply(x)).add(y.multiply(y))).sqrt()).reciprocal();
            return new FieldVector3D((RealFieldElement)inverse.multiply(y), (RealFieldElement)((RealFieldElement)inverse.multiply(x)).negate(), (RealFieldElement)inverse.getField().getZero());
        }
    }

    public static RealFieldElement angle(FieldVector3D v1, FieldVector3D v2)
        throws MathArithmeticException
    {
        RealFieldElement normProduct = (RealFieldElement)v1.getNorm().multiply(v2.getNorm());
        if(normProduct.getReal() == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        RealFieldElement dot = dotProduct(v1, v2);
        double threshold = normProduct.getReal() * 0.99990000000000001D;
        if(dot.getReal() < -threshold || dot.getReal() > threshold)
        {
            FieldVector3D v3 = crossProduct(v1, v2);
            if(dot.getReal() >= 0.0D)
                return (RealFieldElement)((RealFieldElement)v3.getNorm().divide(normProduct)).asin();
            else
                return (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)v3.getNorm().divide(normProduct)).asin()).subtract(3.1415926535897931D)).negate();
        } else
        {
            return (RealFieldElement)((RealFieldElement)dot.divide(normProduct)).acos();
        }
    }

    public static RealFieldElement angle(FieldVector3D v1, Vector3D v2)
        throws MathArithmeticException
    {
        RealFieldElement normProduct = (RealFieldElement)v1.getNorm().multiply(v2.getNorm());
        if(normProduct.getReal() == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM, new Object[0]);
        RealFieldElement dot = dotProduct(v1, v2);
        double threshold = normProduct.getReal() * 0.99990000000000001D;
        if(dot.getReal() < -threshold || dot.getReal() > threshold)
        {
            FieldVector3D v3 = crossProduct(v1, v2);
            if(dot.getReal() >= 0.0D)
                return (RealFieldElement)((RealFieldElement)v3.getNorm().divide(normProduct)).asin();
            else
                return (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)v3.getNorm().divide(normProduct)).asin()).subtract(3.1415926535897931D)).negate();
        } else
        {
            return (RealFieldElement)((RealFieldElement)dot.divide(normProduct)).acos();
        }
    }

    public static RealFieldElement angle(Vector3D v1, FieldVector3D v2)
        throws MathArithmeticException
    {
        return angle(v2, v1);
    }

    public FieldVector3D negate()
    {
        return new FieldVector3D((RealFieldElement)x.negate(), (RealFieldElement)y.negate(), (RealFieldElement)z.negate());
    }

    public FieldVector3D scalarMultiply(RealFieldElement a)
    {
        return new FieldVector3D((RealFieldElement)x.multiply(a), (RealFieldElement)y.multiply(a), (RealFieldElement)z.multiply(a));
    }

    public FieldVector3D scalarMultiply(double a)
    {
        return new FieldVector3D((RealFieldElement)x.multiply(a), (RealFieldElement)y.multiply(a), (RealFieldElement)z.multiply(a));
    }

    public boolean isNaN()
    {
        return Double.isNaN(x.getReal()) || Double.isNaN(y.getReal()) || Double.isNaN(z.getReal());
    }

    public boolean isInfinite()
    {
        return !isNaN() && (Double.isInfinite(x.getReal()) || Double.isInfinite(y.getReal()) || Double.isInfinite(z.getReal()));
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof FieldVector3D)
        {
            FieldVector3D rhs = (FieldVector3D)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return x.equals(rhs.x) && y.equals(rhs.y) && z.equals(rhs.z);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        if(isNaN())
            return 409;
        else
            return 311 * (107 * x.hashCode() + 83 * y.hashCode() + z.hashCode());
    }

    public RealFieldElement dotProduct(FieldVector3D v)
    {
        return (RealFieldElement)x.linearCombination(x, v.x, y, v.y, z, v.z);
    }

    public RealFieldElement dotProduct(Vector3D v)
    {
        return (RealFieldElement)x.linearCombination(v.getX(), x, v.getY(), y, v.getZ(), z);
    }

    public FieldVector3D crossProduct(FieldVector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.linearCombination(y, v.z, z.negate(), v.y), (RealFieldElement)y.linearCombination(z, v.x, x.negate(), v.z), (RealFieldElement)z.linearCombination(x, v.y, y.negate(), v.x));
    }

    public FieldVector3D crossProduct(Vector3D v)
    {
        return new FieldVector3D((RealFieldElement)x.linearCombination(v.getZ(), y, -v.getY(), z), (RealFieldElement)y.linearCombination(v.getX(), z, -v.getZ(), x), (RealFieldElement)z.linearCombination(v.getY(), x, -v.getX(), y));
    }

    public RealFieldElement distance1(FieldVector3D v)
    {
        RealFieldElement dx = (RealFieldElement)((RealFieldElement)v.x.subtract(x)).abs();
        RealFieldElement dy = (RealFieldElement)((RealFieldElement)v.y.subtract(y)).abs();
        RealFieldElement dz = (RealFieldElement)((RealFieldElement)v.z.subtract(z)).abs();
        return (RealFieldElement)((RealFieldElement)dx.add(dy)).add(dz);
    }

    public RealFieldElement distance1(Vector3D v)
    {
        RealFieldElement dx = (RealFieldElement)((RealFieldElement)x.subtract(v.getX())).abs();
        RealFieldElement dy = (RealFieldElement)((RealFieldElement)y.subtract(v.getY())).abs();
        RealFieldElement dz = (RealFieldElement)((RealFieldElement)z.subtract(v.getZ())).abs();
        return (RealFieldElement)((RealFieldElement)dx.add(dy)).add(dz);
    }

    public RealFieldElement distance(FieldVector3D v)
    {
        RealFieldElement dx = (RealFieldElement)v.x.subtract(x);
        RealFieldElement dy = (RealFieldElement)v.y.subtract(y);
        RealFieldElement dz = (RealFieldElement)v.z.subtract(z);
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)dx.multiply(dx)).add(dy.multiply(dy))).add(dz.multiply(dz))).sqrt();
    }

    public RealFieldElement distance(Vector3D v)
    {
        RealFieldElement dx = (RealFieldElement)x.subtract(v.getX());
        RealFieldElement dy = (RealFieldElement)y.subtract(v.getY());
        RealFieldElement dz = (RealFieldElement)z.subtract(v.getZ());
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)((RealFieldElement)dx.multiply(dx)).add(dy.multiply(dy))).add(dz.multiply(dz))).sqrt();
    }

    public RealFieldElement distanceInf(FieldVector3D v)
    {
        RealFieldElement dx = (RealFieldElement)((RealFieldElement)v.x.subtract(x)).abs();
        RealFieldElement dy = (RealFieldElement)((RealFieldElement)v.y.subtract(y)).abs();
        RealFieldElement dz = (RealFieldElement)((RealFieldElement)v.z.subtract(z)).abs();
        if(dx.getReal() <= dy.getReal())
            if(dy.getReal() <= dz.getReal())
                return dz;
            else
                return dy;
        if(dx.getReal() <= dz.getReal())
            return dz;
        else
            return dx;
    }

    public RealFieldElement distanceInf(Vector3D v)
    {
        RealFieldElement dx = (RealFieldElement)((RealFieldElement)x.subtract(v.getX())).abs();
        RealFieldElement dy = (RealFieldElement)((RealFieldElement)y.subtract(v.getY())).abs();
        RealFieldElement dz = (RealFieldElement)((RealFieldElement)z.subtract(v.getZ())).abs();
        if(dx.getReal() <= dy.getReal())
            if(dy.getReal() <= dz.getReal())
                return dz;
            else
                return dy;
        if(dx.getReal() <= dz.getReal())
            return dz;
        else
            return dx;
    }

    public RealFieldElement distanceSq(FieldVector3D v)
    {
        RealFieldElement dx = (RealFieldElement)v.x.subtract(x);
        RealFieldElement dy = (RealFieldElement)v.y.subtract(y);
        RealFieldElement dz = (RealFieldElement)v.z.subtract(z);
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)dx.multiply(dx)).add(dy.multiply(dy))).add(dz.multiply(dz));
    }

    public RealFieldElement distanceSq(Vector3D v)
    {
        RealFieldElement dx = (RealFieldElement)x.subtract(v.getX());
        RealFieldElement dy = (RealFieldElement)y.subtract(v.getY());
        RealFieldElement dz = (RealFieldElement)z.subtract(v.getZ());
        return (RealFieldElement)((RealFieldElement)((RealFieldElement)dx.multiply(dx)).add(dy.multiply(dy))).add(dz.multiply(dz));
    }

    public static RealFieldElement dotProduct(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.dotProduct(v2);
    }

    public static RealFieldElement dotProduct(FieldVector3D v1, Vector3D v2)
    {
        return v1.dotProduct(v2);
    }

    public static RealFieldElement dotProduct(Vector3D v1, FieldVector3D v2)
    {
        return v2.dotProduct(v1);
    }

    public static FieldVector3D crossProduct(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.crossProduct(v2);
    }

    public static FieldVector3D crossProduct(FieldVector3D v1, Vector3D v2)
    {
        return v1.crossProduct(v2);
    }

    public static FieldVector3D crossProduct(Vector3D v1, FieldVector3D v2)
    {
        return new FieldVector3D((RealFieldElement)v2.x.linearCombination(v1.getY(), v2.z, -v1.getZ(), v2.y), (RealFieldElement)v2.y.linearCombination(v1.getZ(), v2.x, -v1.getX(), v2.z), (RealFieldElement)v2.z.linearCombination(v1.getX(), v2.y, -v1.getY(), v2.x));
    }

    public static RealFieldElement distance1(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.distance1(v2);
    }

    public static RealFieldElement distance1(FieldVector3D v1, Vector3D v2)
    {
        return v1.distance1(v2);
    }

    public static RealFieldElement distance1(Vector3D v1, FieldVector3D v2)
    {
        return v2.distance1(v1);
    }

    public static RealFieldElement distance(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.distance(v2);
    }

    public static RealFieldElement distance(FieldVector3D v1, Vector3D v2)
    {
        return v1.distance(v2);
    }

    public static RealFieldElement distance(Vector3D v1, FieldVector3D v2)
    {
        return v2.distance(v1);
    }

    public static RealFieldElement distanceInf(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.distanceInf(v2);
    }

    public static RealFieldElement distanceInf(FieldVector3D v1, Vector3D v2)
    {
        return v1.distanceInf(v2);
    }

    public static RealFieldElement distanceInf(Vector3D v1, FieldVector3D v2)
    {
        return v2.distanceInf(v1);
    }

    public static RealFieldElement distanceSq(FieldVector3D v1, FieldVector3D v2)
    {
        return v1.distanceSq(v2);
    }

    public static RealFieldElement distanceSq(FieldVector3D v1, Vector3D v2)
    {
        return v1.distanceSq(v2);
    }

    public static RealFieldElement distanceSq(Vector3D v1, FieldVector3D v2)
    {
        return v2.distanceSq(v1);
    }

    public String toString()
    {
        return Vector3DFormat.getInstance().format(toVector3D());
    }

    public String toString(NumberFormat format)
    {
        return (new Vector3DFormat(format)).format(toVector3D());
    }

    private static final long serialVersionUID = 0x13329b0L;
    private final RealFieldElement x;
    private final RealFieldElement y;
    private final RealFieldElement z;
}
