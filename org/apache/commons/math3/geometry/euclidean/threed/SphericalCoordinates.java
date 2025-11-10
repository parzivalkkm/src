// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SphericalCoordinates.java

package org.apache.commons.math3.geometry.euclidean.threed;

import java.io.Serializable;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.threed:
//            Vector3D

public class SphericalCoordinates
    implements Serializable
{
    private static class DataTransferObject
        implements Serializable
    {

        private Object readResolve()
        {
            return new SphericalCoordinates(new Vector3D(x, y, z));
        }

        private static final long serialVersionUID = 0x133299eL;
        private final double x;
        private final double y;
        private final double z;

        public DataTransferObject(double x, double y, double z)
        {
            this.x = x;
            this.y = y;
            this.z = z;
        }
    }


    public SphericalCoordinates(Vector3D v)
    {
        this.v = v;
        r = v.getNorm();
        theta = v.getAlpha();
        phi = FastMath.acos(v.getZ() / r);
    }

    public SphericalCoordinates(double r, double theta, double phi)
    {
        double cosTheta = FastMath.cos(theta);
        double sinTheta = FastMath.sin(theta);
        double cosPhi = FastMath.cos(phi);
        double sinPhi = FastMath.sin(phi);
        this.r = r;
        this.theta = theta;
        this.phi = phi;
        v = new Vector3D(r * cosTheta * sinPhi, r * sinTheta * sinPhi, r * cosPhi);
    }

    public Vector3D getCartesian()
    {
        return v;
    }

    public double getR()
    {
        return r;
    }

    public double getTheta()
    {
        return theta;
    }

    public double getPhi()
    {
        return phi;
    }

    public double[] toCartesianGradient(double sGradient[])
    {
        computeJacobian();
        return (new double[] {
            sGradient[0] * jacobian[0][0] + sGradient[1] * jacobian[1][0] + sGradient[2] * jacobian[2][0], sGradient[0] * jacobian[0][1] + sGradient[1] * jacobian[1][1] + sGradient[2] * jacobian[2][1], sGradient[0] * jacobian[0][2] + sGradient[2] * jacobian[2][2]
        });
    }

    public double[][] toCartesianHessian(double sHessian[][], double sGradient[])
    {
        computeJacobian();
        computeHessians();
        double hj[][] = new double[3][3];
        double cHessian[][] = new double[3][3];
        hj[0][0] = sHessian[0][0] * jacobian[0][0] + sHessian[1][0] * jacobian[1][0] + sHessian[2][0] * jacobian[2][0];
        hj[0][1] = sHessian[0][0] * jacobian[0][1] + sHessian[1][0] * jacobian[1][1] + sHessian[2][0] * jacobian[2][1];
        hj[0][2] = sHessian[0][0] * jacobian[0][2] + sHessian[2][0] * jacobian[2][2];
        hj[1][0] = sHessian[1][0] * jacobian[0][0] + sHessian[1][1] * jacobian[1][0] + sHessian[2][1] * jacobian[2][0];
        hj[1][1] = sHessian[1][0] * jacobian[0][1] + sHessian[1][1] * jacobian[1][1] + sHessian[2][1] * jacobian[2][1];
        hj[2][0] = sHessian[2][0] * jacobian[0][0] + sHessian[2][1] * jacobian[1][0] + sHessian[2][2] * jacobian[2][0];
        hj[2][1] = sHessian[2][0] * jacobian[0][1] + sHessian[2][1] * jacobian[1][1] + sHessian[2][2] * jacobian[2][1];
        hj[2][2] = sHessian[2][0] * jacobian[0][2] + sHessian[2][2] * jacobian[2][2];
        cHessian[0][0] = jacobian[0][0] * hj[0][0] + jacobian[1][0] * hj[1][0] + jacobian[2][0] * hj[2][0];
        cHessian[1][0] = jacobian[0][1] * hj[0][0] + jacobian[1][1] * hj[1][0] + jacobian[2][1] * hj[2][0];
        cHessian[2][0] = jacobian[0][2] * hj[0][0] + jacobian[2][2] * hj[2][0];
        cHessian[1][1] = jacobian[0][1] * hj[0][1] + jacobian[1][1] * hj[1][1] + jacobian[2][1] * hj[2][1];
        cHessian[2][1] = jacobian[0][2] * hj[0][1] + jacobian[2][2] * hj[2][1];
        cHessian[2][2] = jacobian[0][2] * hj[0][2] + jacobian[2][2] * hj[2][2];
        cHessian[0][0] += sGradient[0] * rHessian[0][0] + sGradient[1] * thetaHessian[0][0] + sGradient[2] * phiHessian[0][0];
        cHessian[1][0] += sGradient[0] * rHessian[1][0] + sGradient[1] * thetaHessian[1][0] + sGradient[2] * phiHessian[1][0];
        cHessian[2][0] += sGradient[0] * rHessian[2][0] + sGradient[2] * phiHessian[2][0];
        cHessian[1][1] += sGradient[0] * rHessian[1][1] + sGradient[1] * thetaHessian[1][1] + sGradient[2] * phiHessian[1][1];
        cHessian[2][1] += sGradient[0] * rHessian[2][1] + sGradient[2] * phiHessian[2][1];
        cHessian[2][2] += sGradient[0] * rHessian[2][2] + sGradient[2] * phiHessian[2][2];
        cHessian[0][1] = cHessian[1][0];
        cHessian[0][2] = cHessian[2][0];
        cHessian[1][2] = cHessian[2][1];
        return cHessian;
    }

    private void computeJacobian()
    {
        if(jacobian == null)
        {
            double x = v.getX();
            double y = v.getY();
            double z = v.getZ();
            double rho2 = x * x + y * y;
            double rho = FastMath.sqrt(rho2);
            double r2 = rho2 + z * z;
            jacobian = new double[3][3];
            jacobian[0][0] = x / r;
            jacobian[0][1] = y / r;
            jacobian[0][2] = z / r;
            jacobian[1][0] = -y / rho2;
            jacobian[1][1] = x / rho2;
            jacobian[2][0] = (x * z) / (rho * r2);
            jacobian[2][1] = (y * z) / (rho * r2);
            jacobian[2][2] = -rho / r2;
        }
    }

    private void computeHessians()
    {
        if(rHessian == null)
        {
            double x = v.getX();
            double y = v.getY();
            double z = v.getZ();
            double x2 = x * x;
            double y2 = y * y;
            double z2 = z * z;
            double rho2 = x2 + y2;
            double rho = FastMath.sqrt(rho2);
            double r2 = rho2 + z2;
            double xOr = x / r;
            double yOr = y / r;
            double zOr = z / r;
            double xOrho2 = x / rho2;
            double yOrho2 = y / rho2;
            double xOr3 = xOr / r2;
            double yOr3 = yOr / r2;
            double zOr3 = zOr / r2;
            rHessian = new double[3][3];
            rHessian[0][0] = y * yOr3 + z * zOr3;
            rHessian[1][0] = -x * yOr3;
            rHessian[2][0] = -z * xOr3;
            rHessian[1][1] = x * xOr3 + z * zOr3;
            rHessian[2][1] = -y * zOr3;
            rHessian[2][2] = x * xOr3 + y * yOr3;
            rHessian[0][1] = rHessian[1][0];
            rHessian[0][2] = rHessian[2][0];
            rHessian[1][2] = rHessian[2][1];
            thetaHessian = new double[2][2];
            thetaHessian[0][0] = 2D * xOrho2 * yOrho2;
            thetaHessian[1][0] = yOrho2 * yOrho2 - xOrho2 * xOrho2;
            thetaHessian[1][1] = -2D * xOrho2 * yOrho2;
            thetaHessian[0][1] = thetaHessian[1][0];
            double rhor2 = rho * r2;
            double rho2r2 = rho * rhor2;
            double rhor4 = rhor2 * r2;
            double rho3r4 = rhor4 * rho2;
            double r2P2rho2 = 3D * rho2 + z2;
            phiHessian = new double[3][3];
            phiHessian[0][0] = (z * (rho2r2 - x2 * r2P2rho2)) / rho3r4;
            phiHessian[1][0] = (-x * y * z * r2P2rho2) / rho3r4;
            phiHessian[2][0] = (x * (rho2 - z2)) / rhor4;
            phiHessian[1][1] = (z * (rho2r2 - y2 * r2P2rho2)) / rho3r4;
            phiHessian[2][1] = (y * (rho2 - z2)) / rhor4;
            phiHessian[2][2] = (2D * rho * zOr3) / r;
            phiHessian[0][1] = phiHessian[1][0];
            phiHessian[0][2] = phiHessian[2][0];
            phiHessian[1][2] = phiHessian[2][1];
        }
    }

    private Object writeReplace()
    {
        return new DataTransferObject(v.getX(), v.getY(), v.getZ());
    }

    private static final long serialVersionUID = 0x133299eL;
    private final Vector3D v;
    private final double r;
    private final double theta;
    private final double phi;
    private double jacobian[][];
    private double rHessian[][];
    private double thetaHessian[][];
    private double phiHessian[][];
}
