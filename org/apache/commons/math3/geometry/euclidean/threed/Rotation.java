// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rotation.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.io.Serializable;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            NotARotationMatrixException, Vector3D, CardanEulerSingularityException, RotationOrder

public class Rotation
    implements Serializable
{

    public Rotation(double q0, double q1, double q2, double q3, boolean needsNormalization)
    {
        if(needsNormalization)
        {
            double inv = 1.0D / FastMath.sqrt(q0 * q0 + q1 * q1 + q2 * q2 + q3 * q3);
            q0 *= inv;
            q1 *= inv;
            q2 *= inv;
            q3 *= inv;
        }
        this.q0 = q0;
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
    }

    public Rotation(Vector3D axis, double angle)
        throws MathIllegalArgumentException
    {
        double norm = axis.getNorm();
        if(norm == 0.0D)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.ZERO_NORM_FOR_ROTATION_AXIS, new Object[0]);
        } else
        {
            double halfAngle = -0.5D * angle;
            double coeff = FastMath.sin(halfAngle) / norm;
            q0 = FastMath.cos(halfAngle);
            q1 = coeff * axis.getX();
            q2 = coeff * axis.getY();
            q3 = coeff * axis.getZ();
            return;
        }
    }

    public Rotation(double m[][], double threshold)
        throws NotARotationMatrixException
    {
        if(m.length != 3 || m[0].length != 3 || m[1].length != 3 || m[2].length != 3)
            throw new NotARotationMatrixException(LocalizedFormats.ROTATION_MATRIX_DIMENSIONS, new Object[] {
                Integer.valueOf(m.length), Integer.valueOf(m[0].length)
            });
        double ort[][] = orthogonalizeMatrix(m, threshold);
        double det = (ort[0][0] * (ort[1][1] * ort[2][2] - ort[2][1] * ort[1][2]) - ort[1][0] * (ort[0][1] * ort[2][2] - ort[2][1] * ort[0][2])) + ort[2][0] * (ort[0][1] * ort[1][2] - ort[1][1] * ort[0][2]);
        if(det < 0.0D)
        {
            throw new NotARotationMatrixException(LocalizedFormats.CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT, new Object[] {
                Double.valueOf(det)
            });
        } else
        {
            double quat[] = mat2quat(ort);
            q0 = quat[0];
            q1 = quat[1];
            q2 = quat[2];
            q3 = quat[3];
            return;
        }
    }

    public Rotation(Vector3D u1, Vector3D u2, Vector3D v1, Vector3D v2)
        throws MathArithmeticException
    {
        Vector3D u3 = u1.crossProduct(u2).normalize();
        u2 = u3.crossProduct(u1).normalize();
        u1 = u1.normalize();
        Vector3D v3 = v1.crossProduct(v2).normalize();
        v2 = v3.crossProduct(v1).normalize();
        v1 = v1.normalize();
        double m[][] = {
            {
                MathArrays.linearCombination(u1.getX(), v1.getX(), u2.getX(), v2.getX(), u3.getX(), v3.getX()), MathArrays.linearCombination(u1.getY(), v1.getX(), u2.getY(), v2.getX(), u3.getY(), v3.getX()), MathArrays.linearCombination(u1.getZ(), v1.getX(), u2.getZ(), v2.getX(), u3.getZ(), v3.getX())
            }, {
                MathArrays.linearCombination(u1.getX(), v1.getY(), u2.getX(), v2.getY(), u3.getX(), v3.getY()), MathArrays.linearCombination(u1.getY(), v1.getY(), u2.getY(), v2.getY(), u3.getY(), v3.getY()), MathArrays.linearCombination(u1.getZ(), v1.getY(), u2.getZ(), v2.getY(), u3.getZ(), v3.getY())
            }, {
                MathArrays.linearCombination(u1.getX(), v1.getZ(), u2.getX(), v2.getZ(), u3.getX(), v3.getZ()), MathArrays.linearCombination(u1.getY(), v1.getZ(), u2.getY(), v2.getZ(), u3.getY(), v3.getZ()), MathArrays.linearCombination(u1.getZ(), v1.getZ(), u2.getZ(), v2.getZ(), u3.getZ(), v3.getZ())
            }
        };
        double quat[] = mat2quat(m);
        q0 = quat[0];
        q1 = quat[1];
        q2 = quat[2];
        q3 = quat[3];
    }

    public Rotation(Vector3D u, Vector3D v)
        throws MathArithmeticException
    {
        double normProduct = u.getNorm() * v.getNorm();
        if(normProduct == 0.0D)
            throw new MathArithmeticException(LocalizedFormats.ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR, new Object[0]);
        double dot = u.dotProduct(v);
        if(dot < -0.999999999999998D * normProduct)
        {
            Vector3D w = u.orthogonal();
            q0 = 0.0D;
            q1 = -w.getX();
            q2 = -w.getY();
            q3 = -w.getZ();
        } else
        {
            q0 = FastMath.sqrt(0.5D * (1.0D + dot / normProduct));
            double coeff = 1.0D / (2D * q0 * normProduct);
            Vector3D q = v.crossProduct(u);
            q1 = coeff * q.getX();
            q2 = coeff * q.getY();
            q3 = coeff * q.getZ();
        }
    }

    public Rotation(RotationOrder order, double alpha1, double alpha2, double alpha3)
    {
        Rotation r1 = new Rotation(order.getA1(), alpha1);
        Rotation r2 = new Rotation(order.getA2(), alpha2);
        Rotation r3 = new Rotation(order.getA3(), alpha3);
        Rotation composed = r1.applyTo(r2.applyTo(r3));
        q0 = composed.q0;
        q1 = composed.q1;
        q2 = composed.q2;
        q3 = composed.q3;
    }

    private static double[] mat2quat(double ort[][])
    {
        double quat[] = new double[4];
        double s = ort[0][0] + ort[1][1] + ort[2][2];
        if(s > -0.19D)
        {
            quat[0] = 0.5D * FastMath.sqrt(s + 1.0D);
            double inv = 0.25D / quat[0];
            quat[1] = inv * (ort[1][2] - ort[2][1]);
            quat[2] = inv * (ort[2][0] - ort[0][2]);
            quat[3] = inv * (ort[0][1] - ort[1][0]);
        } else
        {
            s = ort[0][0] - ort[1][1] - ort[2][2];
            if(s > -0.19D)
            {
                quat[1] = 0.5D * FastMath.sqrt(s + 1.0D);
                double inv = 0.25D / quat[1];
                quat[0] = inv * (ort[1][2] - ort[2][1]);
                quat[2] = inv * (ort[0][1] + ort[1][0]);
                quat[3] = inv * (ort[0][2] + ort[2][0]);
            } else
            {
                s = ort[1][1] - ort[0][0] - ort[2][2];
                if(s > -0.19D)
                {
                    quat[2] = 0.5D * FastMath.sqrt(s + 1.0D);
                    double inv = 0.25D / quat[2];
                    quat[0] = inv * (ort[2][0] - ort[0][2]);
                    quat[1] = inv * (ort[0][1] + ort[1][0]);
                    quat[3] = inv * (ort[2][1] + ort[1][2]);
                } else
                {
                    s = ort[2][2] - ort[0][0] - ort[1][1];
                    quat[3] = 0.5D * FastMath.sqrt(s + 1.0D);
                    double inv = 0.25D / quat[3];
                    quat[0] = inv * (ort[0][1] - ort[1][0]);
                    quat[1] = inv * (ort[0][2] + ort[2][0]);
                    quat[2] = inv * (ort[2][1] + ort[1][2]);
                }
            }
        }
        return quat;
    }

    public Rotation revert()
    {
        return new Rotation(-q0, q1, q2, q3, false);
    }

    public double getQ0()
    {
        return q0;
    }

    public double getQ1()
    {
        return q1;
    }

    public double getQ2()
    {
        return q2;
    }

    public double getQ3()
    {
        return q3;
    }

    public Vector3D getAxis()
    {
        double squaredSine = q1 * q1 + q2 * q2 + q3 * q3;
        if(squaredSine == 0.0D)
            return new Vector3D(1.0D, 0.0D, 0.0D);
        if(q0 < 0.0D)
        {
            double inverse = 1.0D / FastMath.sqrt(squaredSine);
            return new Vector3D(q1 * inverse, q2 * inverse, q3 * inverse);
        } else
        {
            double inverse = -1D / FastMath.sqrt(squaredSine);
            return new Vector3D(q1 * inverse, q2 * inverse, q3 * inverse);
        }
    }

    public double getAngle()
    {
        if(q0 < -0.10000000000000001D || q0 > 0.10000000000000001D)
            return 2D * FastMath.asin(FastMath.sqrt(q1 * q1 + q2 * q2 + q3 * q3));
        if(q0 < 0.0D)
            return 2D * FastMath.acos(-q0);
        else
            return 2D * FastMath.acos(q0);
    }

    public double[] getAngles(RotationOrder order)
        throws CardanEulerSingularityException
    {
        Vector3D v1;
        Vector3D v2;
        if(order == RotationOrder.XYZ)
        {
            v1 = applyTo(Vector3D.PLUS_K);
            v2 = applyInverseTo(Vector3D.PLUS_I);
            if(v2.getZ() < -0.99999999989999999D || v2.getZ() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(-v1.getY(), v1.getZ()), FastMath.asin(v2.getZ()), FastMath.atan2(-v2.getY(), v2.getX())
                });
        }
        if(order == RotationOrder.XZY)
        {
            v1 = applyTo(Vector3D.PLUS_J);
            v2 = applyInverseTo(Vector3D.PLUS_I);
            if(v2.getY() < -0.99999999989999999D || v2.getY() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(v1.getZ(), v1.getY()), -FastMath.asin(v2.getY()), FastMath.atan2(v2.getZ(), v2.getX())
                });
        }
        if(order == RotationOrder.YXZ)
        {
            v1 = applyTo(Vector3D.PLUS_K);
            v2 = applyInverseTo(Vector3D.PLUS_J);
            if(v2.getZ() < -0.99999999989999999D || v2.getZ() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(v1.getX(), v1.getZ()), -FastMath.asin(v2.getZ()), FastMath.atan2(v2.getX(), v2.getY())
                });
        }
        if(order == RotationOrder.YZX)
        {
            v1 = applyTo(Vector3D.PLUS_I);
            v2 = applyInverseTo(Vector3D.PLUS_J);
            if(v2.getX() < -0.99999999989999999D || v2.getX() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(-v1.getZ(), v1.getX()), FastMath.asin(v2.getX()), FastMath.atan2(-v2.getZ(), v2.getY())
                });
        }
        if(order == RotationOrder.ZXY)
        {
            v1 = applyTo(Vector3D.PLUS_J);
            v2 = applyInverseTo(Vector3D.PLUS_K);
            if(v2.getY() < -0.99999999989999999D || v2.getY() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(-v1.getX(), v1.getY()), FastMath.asin(v2.getY()), FastMath.atan2(-v2.getX(), v2.getZ())
                });
        }
        if(order == RotationOrder.ZYX)
        {
            v1 = applyTo(Vector3D.PLUS_I);
            v2 = applyInverseTo(Vector3D.PLUS_K);
            if(v2.getX() < -0.99999999989999999D || v2.getX() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(true);
            else
                return (new double[] {
                    FastMath.atan2(v1.getY(), v1.getX()), -FastMath.asin(v2.getX()), FastMath.atan2(v2.getY(), v2.getZ())
                });
        }
        if(order == RotationOrder.XYX)
        {
            v1 = applyTo(Vector3D.PLUS_I);
            v2 = applyInverseTo(Vector3D.PLUS_I);
            if(v2.getX() < -0.99999999989999999D || v2.getX() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(false);
            else
                return (new double[] {
                    FastMath.atan2(v1.getY(), -v1.getZ()), FastMath.acos(v2.getX()), FastMath.atan2(v2.getY(), v2.getZ())
                });
        }
        if(order == RotationOrder.XZX)
        {
            v1 = applyTo(Vector3D.PLUS_I);
            v2 = applyInverseTo(Vector3D.PLUS_I);
            if(v2.getX() < -0.99999999989999999D || v2.getX() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(false);
            else
                return (new double[] {
                    FastMath.atan2(v1.getZ(), v1.getY()), FastMath.acos(v2.getX()), FastMath.atan2(v2.getZ(), -v2.getY())
                });
        }
        if(order == RotationOrder.YXY)
        {
            v1 = applyTo(Vector3D.PLUS_J);
            v2 = applyInverseTo(Vector3D.PLUS_J);
            if(v2.getY() < -0.99999999989999999D || v2.getY() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(false);
            else
                return (new double[] {
                    FastMath.atan2(v1.getX(), v1.getZ()), FastMath.acos(v2.getY()), FastMath.atan2(v2.getX(), -v2.getZ())
                });
        }
        if(order == RotationOrder.YZY)
        {
            v1 = applyTo(Vector3D.PLUS_J);
            v2 = applyInverseTo(Vector3D.PLUS_J);
            if(v2.getY() < -0.99999999989999999D || v2.getY() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(false);
            else
                return (new double[] {
                    FastMath.atan2(v1.getZ(), -v1.getX()), FastMath.acos(v2.getY()), FastMath.atan2(v2.getZ(), v2.getX())
                });
        }
        if(order == RotationOrder.ZXZ)
        {
            v1 = applyTo(Vector3D.PLUS_K);
            v2 = applyInverseTo(Vector3D.PLUS_K);
            if(v2.getZ() < -0.99999999989999999D || v2.getZ() > 0.99999999989999999D)
                throw new CardanEulerSingularityException(false);
            else
                return (new double[] {
                    FastMath.atan2(v1.getX(), -v1.getY()), FastMath.acos(v2.getZ()), FastMath.atan2(v2.getX(), v2.getY())
                });
        }
        v1 = applyTo(Vector3D.PLUS_K);
        v2 = applyInverseTo(Vector3D.PLUS_K);
        if(v2.getZ() < -0.99999999989999999D || v2.getZ() > 0.99999999989999999D)
            throw new CardanEulerSingularityException(false);
        else
            return (new double[] {
                FastMath.atan2(v1.getY(), v1.getX()), FastMath.acos(v2.getZ()), FastMath.atan2(v2.getY(), -v2.getX())
            });
    }

    public double[][] getMatrix()
    {
        double q0q0 = q0 * q0;
        double q0q1 = q0 * q1;
        double q0q2 = q0 * q2;
        double q0q3 = q0 * q3;
        double q1q1 = q1 * q1;
        double q1q2 = q1 * q2;
        double q1q3 = q1 * q3;
        double q2q2 = q2 * q2;
        double q2q3 = q2 * q3;
        double q3q3 = q3 * q3;
        double m[][] = new double[3][];
        m[0] = new double[3];
        m[1] = new double[3];
        m[2] = new double[3];
        m[0][0] = 2D * (q0q0 + q1q1) - 1.0D;
        m[1][0] = 2D * (q1q2 - q0q3);
        m[2][0] = 2D * (q1q3 + q0q2);
        m[0][1] = 2D * (q1q2 + q0q3);
        m[1][1] = 2D * (q0q0 + q2q2) - 1.0D;
        m[2][1] = 2D * (q2q3 - q0q1);
        m[0][2] = 2D * (q1q3 - q0q2);
        m[1][2] = 2D * (q2q3 + q0q1);
        m[2][2] = 2D * (q0q0 + q3q3) - 1.0D;
        return m;
    }

    public Vector3D applyTo(Vector3D u)
    {
        double x = u.getX();
        double y = u.getY();
        double z = u.getZ();
        double s = q1 * x + q2 * y + q3 * z;
        return new Vector3D(2D * (q0 * (x * q0 - (q2 * z - q3 * y)) + s * q1) - x, 2D * (q0 * (y * q0 - (q3 * x - q1 * z)) + s * q2) - y, 2D * (q0 * (z * q0 - (q1 * y - q2 * x)) + s * q3) - z);
    }

    public void applyTo(double in[], double out[])
    {
        double x = in[0];
        double y = in[1];
        double z = in[2];
        double s = q1 * x + q2 * y + q3 * z;
        out[0] = 2D * (q0 * (x * q0 - (q2 * z - q3 * y)) + s * q1) - x;
        out[1] = 2D * (q0 * (y * q0 - (q3 * x - q1 * z)) + s * q2) - y;
        out[2] = 2D * (q0 * (z * q0 - (q1 * y - q2 * x)) + s * q3) - z;
    }

    public Vector3D applyInverseTo(Vector3D u)
    {
        double x = u.getX();
        double y = u.getY();
        double z = u.getZ();
        double s = q1 * x + q2 * y + q3 * z;
        double m0 = -q0;
        return new Vector3D(2D * (m0 * (x * m0 - (q2 * z - q3 * y)) + s * q1) - x, 2D * (m0 * (y * m0 - (q3 * x - q1 * z)) + s * q2) - y, 2D * (m0 * (z * m0 - (q1 * y - q2 * x)) + s * q3) - z);
    }

    public void applyInverseTo(double in[], double out[])
    {
        double x = in[0];
        double y = in[1];
        double z = in[2];
        double s = q1 * x + q2 * y + q3 * z;
        double m0 = -q0;
        out[0] = 2D * (m0 * (x * m0 - (q2 * z - q3 * y)) + s * q1) - x;
        out[1] = 2D * (m0 * (y * m0 - (q3 * x - q1 * z)) + s * q2) - y;
        out[2] = 2D * (m0 * (z * m0 - (q1 * y - q2 * x)) + s * q3) - z;
    }

    public Rotation applyTo(Rotation r)
    {
        return new Rotation(r.q0 * q0 - (r.q1 * q1 + r.q2 * q2 + r.q3 * q3), r.q1 * q0 + r.q0 * q1 + (r.q2 * q3 - r.q3 * q2), r.q2 * q0 + r.q0 * q2 + (r.q3 * q1 - r.q1 * q3), r.q3 * q0 + r.q0 * q3 + (r.q1 * q2 - r.q2 * q1), false);
    }

    public Rotation applyInverseTo(Rotation r)
    {
        return new Rotation(-r.q0 * q0 - (r.q1 * q1 + r.q2 * q2 + r.q3 * q3), -r.q1 * q0 + r.q0 * q1 + (r.q2 * q3 - r.q3 * q2), -r.q2 * q0 + r.q0 * q2 + (r.q3 * q1 - r.q1 * q3), -r.q3 * q0 + r.q0 * q3 + (r.q1 * q2 - r.q2 * q1), false);
    }

    private double[][] orthogonalizeMatrix(double m[][], double threshold)
        throws NotARotationMatrixException
    {
        double m0[] = m[0];
        double m1[] = m[1];
        double m2[] = m[2];
        double x00 = m0[0];
        double x01 = m0[1];
        double x02 = m0[2];
        double x10 = m1[0];
        double x11 = m1[1];
        double x12 = m1[2];
        double x20 = m2[0];
        double x21 = m2[1];
        double x22 = m2[2];
        double fn = 0.0D;
        double o[][] = new double[3][3];
        double o0[] = o[0];
        double o1[] = o[1];
        double o2[] = o[2];
        int i;
        for(i = 0; ++i < 11;)
        {
            double mx00 = m0[0] * x00 + m1[0] * x10 + m2[0] * x20;
            double mx10 = m0[1] * x00 + m1[1] * x10 + m2[1] * x20;
            double mx20 = m0[2] * x00 + m1[2] * x10 + m2[2] * x20;
            double mx01 = m0[0] * x01 + m1[0] * x11 + m2[0] * x21;
            double mx11 = m0[1] * x01 + m1[1] * x11 + m2[1] * x21;
            double mx21 = m0[2] * x01 + m1[2] * x11 + m2[2] * x21;
            double mx02 = m0[0] * x02 + m1[0] * x12 + m2[0] * x22;
            double mx12 = m0[1] * x02 + m1[1] * x12 + m2[1] * x22;
            double mx22 = m0[2] * x02 + m1[2] * x12 + m2[2] * x22;
            o0[0] = x00 - 0.5D * ((x00 * mx00 + x01 * mx10 + x02 * mx20) - m0[0]);
            o0[1] = x01 - 0.5D * ((x00 * mx01 + x01 * mx11 + x02 * mx21) - m0[1]);
            o0[2] = x02 - 0.5D * ((x00 * mx02 + x01 * mx12 + x02 * mx22) - m0[2]);
            o1[0] = x10 - 0.5D * ((x10 * mx00 + x11 * mx10 + x12 * mx20) - m1[0]);
            o1[1] = x11 - 0.5D * ((x10 * mx01 + x11 * mx11 + x12 * mx21) - m1[1]);
            o1[2] = x12 - 0.5D * ((x10 * mx02 + x11 * mx12 + x12 * mx22) - m1[2]);
            o2[0] = x20 - 0.5D * ((x20 * mx00 + x21 * mx10 + x22 * mx20) - m2[0]);
            o2[1] = x21 - 0.5D * ((x20 * mx01 + x21 * mx11 + x22 * mx21) - m2[1]);
            o2[2] = x22 - 0.5D * ((x20 * mx02 + x21 * mx12 + x22 * mx22) - m2[2]);
            double corr00 = o0[0] - m0[0];
            double corr01 = o0[1] - m0[1];
            double corr02 = o0[2] - m0[2];
            double corr10 = o1[0] - m1[0];
            double corr11 = o1[1] - m1[1];
            double corr12 = o1[2] - m1[2];
            double corr20 = o2[0] - m2[0];
            double corr21 = o2[1] - m2[1];
            double corr22 = o2[2] - m2[2];
            double fn1 = corr00 * corr00 + corr01 * corr01 + corr02 * corr02 + corr10 * corr10 + corr11 * corr11 + corr12 * corr12 + corr20 * corr20 + corr21 * corr21 + corr22 * corr22;
            if(FastMath.abs(fn1 - fn) <= threshold)
                return o;
            x00 = o0[0];
            x01 = o0[1];
            x02 = o0[2];
            x10 = o1[0];
            x11 = o1[1];
            x12 = o1[2];
            x20 = o2[0];
            x21 = o2[1];
            x22 = o2[2];
            fn = fn1;
        }

        throw new NotARotationMatrixException(LocalizedFormats.UNABLE_TO_ORTHOGONOLIZE_MATRIX, new Object[] {
            Integer.valueOf(i - 1)
        });
    }

    public static double distance(Rotation r1, Rotation r2)
    {
        return r1.applyInverseTo(r2).getAngle();
    }

    public static final Rotation IDENTITY = new Rotation(1.0D, 0.0D, 0.0D, 0.0D, false);
    private static final long serialVersionUID = 0xe21ccbe6bd7ce487L;
    private final double q0;
    private final double q1;
    private final double q2;
    private final double q3;

}
