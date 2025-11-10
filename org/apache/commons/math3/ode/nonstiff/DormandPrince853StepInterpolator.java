// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DormandPrince853StepInterpolator.java

package org.apache.commons.math3.ode.nonstiff;

import java.io.*;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.ode.AbstractIntegrator;
import org.apache.commons.math3.ode.EquationsMapper;
import org.apache.commons.math3.ode.sampling.StepInterpolator;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            RungeKuttaStepInterpolator

class DormandPrince853StepInterpolator extends RungeKuttaStepInterpolator
{

    public DormandPrince853StepInterpolator()
    {
        yDotKLast = (double[][])null;
        v = (double[][])null;
        vectorsInitialized = false;
    }

    public DormandPrince853StepInterpolator(DormandPrince853StepInterpolator interpolator)
    {
        super(interpolator);
        if(interpolator.currentState == null)
        {
            yDotKLast = (double[][])null;
            v = (double[][])null;
            vectorsInitialized = false;
        } else
        {
            int dimension = interpolator.currentState.length;
            yDotKLast = new double[3][];
            for(int k = 0; k < yDotKLast.length; k++)
            {
                yDotKLast[k] = new double[dimension];
                System.arraycopy(interpolator.yDotKLast[k], 0, yDotKLast[k], 0, dimension);
            }

            v = new double[7][];
            for(int k = 0; k < v.length; k++)
            {
                v[k] = new double[dimension];
                System.arraycopy(interpolator.v[k], 0, v[k], 0, dimension);
            }

            vectorsInitialized = interpolator.vectorsInitialized;
        }
    }

    protected StepInterpolator doCopy()
    {
        return new DormandPrince853StepInterpolator(this);
    }

    public void reinitialize(AbstractIntegrator integrator, double y[], double yDotK[][], boolean forward, EquationsMapper primaryMapper, EquationsMapper secondaryMappers[])
    {
        super.reinitialize(integrator, y, yDotK, forward, primaryMapper, secondaryMappers);
        int dimension = currentState.length;
        yDotKLast = new double[3][];
        for(int k = 0; k < yDotKLast.length; k++)
            yDotKLast[k] = new double[dimension];

        v = new double[7][];
        for(int k = 0; k < v.length; k++)
            v[k] = new double[dimension];

        vectorsInitialized = false;
    }

    public void storeTime(double t)
    {
        super.storeTime(t);
        vectorsInitialized = false;
    }

    protected void computeInterpolatedStateAndDerivatives(double theta, double oneMinusThetaH)
        throws MaxCountExceededException
    {
        if(!vectorsInitialized)
        {
            if(v == null)
            {
                v = new double[7][];
                for(int k = 0; k < 7; k++)
                    v[k] = new double[interpolatedState.length];

            }
            finalizeStep();
            for(int i = 0; i < interpolatedState.length; i++)
            {
                double yDot1 = yDotK[0][i];
                double yDot6 = yDotK[5][i];
                double yDot7 = yDotK[6][i];
                double yDot8 = yDotK[7][i];
                double yDot9 = yDotK[8][i];
                double yDot10 = yDotK[9][i];
                double yDot11 = yDotK[10][i];
                double yDot12 = yDotK[11][i];
                double yDot13 = yDotK[12][i];
                double yDot14 = yDotKLast[0][i];
                double yDot15 = yDotKLast[1][i];
                double yDot16 = yDotKLast[2][i];
                v[0][i] = 0.054293734116568765D * yDot1 + 4.4503128927524092D * yDot6 + 1.8915178993145003D * yDot7 + -5.8012039600105849D * yDot8 + 0.3111643669578199D * yDot9 + -0.15216094966251609D * yDot10 + 0.20136540080403034D * yDot11 + 0.044710615727772587D * yDot12;
                v[1][i] = yDot1 - v[0][i];
                v[2][i] = v[0][i] - v[1][i] - yDotK[12][i];
                for(int k = 0; k < D.length; k++)
                    v[k + 3][i] = D[k][0] * yDot1 + D[k][1] * yDot6 + D[k][2] * yDot7 + D[k][3] * yDot8 + D[k][4] * yDot9 + D[k][5] * yDot10 + D[k][6] * yDot11 + D[k][7] * yDot12 + D[k][8] * yDot13 + D[k][9] * yDot14 + D[k][10] * yDot15 + D[k][11] * yDot16;

            }

            vectorsInitialized = true;
        }
        double eta = 1.0D - theta;
        double twoTheta = 2D * theta;
        double theta2 = theta * theta;
        double dot1 = 1.0D - twoTheta;
        double dot2 = theta * (2D - 3D * theta);
        double dot3 = twoTheta * (1.0D + theta * (twoTheta - 3D));
        double dot4 = theta2 * (3D + theta * (5D * theta - 8D));
        double dot5 = theta2 * (3D + theta * (-12D + theta * (15D - 6D * theta)));
        double dot6 = theta2 * theta * (4D + theta * (-15D + theta * (18D - 7D * theta)));
        if(previousState != null && theta <= 0.5D)
        {
            for(int i = 0; i < interpolatedState.length; i++)
            {
                interpolatedState[i] = previousState[i] + theta * h * (v[0][i] + eta * (v[1][i] + theta * (v[2][i] + eta * (v[3][i] + theta * (v[4][i] + eta * (v[5][i] + theta * v[6][i]))))));
                interpolatedDerivatives[i] = v[0][i] + dot1 * v[1][i] + dot2 * v[2][i] + dot3 * v[3][i] + dot4 * v[4][i] + dot5 * v[5][i] + dot6 * v[6][i];
            }

        } else
        {
            for(int i = 0; i < interpolatedState.length; i++)
            {
                interpolatedState[i] = currentState[i] - oneMinusThetaH * (v[0][i] - theta * (v[1][i] + theta * (v[2][i] + eta * (v[3][i] + theta * (v[4][i] + eta * (v[5][i] + theta * v[6][i]))))));
                interpolatedDerivatives[i] = v[0][i] + dot1 * v[1][i] + dot2 * v[2][i] + dot3 * v[3][i] + dot4 * v[4][i] + dot5 * v[5][i] + dot6 * v[6][i];
            }

        }
    }

    protected void doFinalize()
        throws MaxCountExceededException
    {
        if(currentState == null)
            return;
        double yTmp[] = new double[currentState.length];
        double pT = getGlobalPreviousTime();
        for(int j = 0; j < currentState.length; j++)
        {
            double s = 0.0018737681664791894D * yDotK[0][j] + -4.4503128927524092D * yDotK[5][j] + -1.6380176890978755D * yDotK[6][j] + 5.5549649225397824D * yDotK[7][j] + -0.43535579022163629D * yDotK[8][j] + 0.30545274794128174D * yDotK[9][j] + -0.19316434850839564D * yDotK[10][j] + -0.037142718067226889D * yDotK[11][j] + -0.0082979999999999998D * yDotK[12][j];
            yTmp[j] = currentState[j] + h * s;
        }

        integrator.computeDerivatives(pT + 0.10000000000000001D * h, yTmp, yDotKLast[0]);
        for(int j = 0; j < currentState.length; j++)
        {
            double s = -0.022459085953066622D * yDotK[0][j] + -4.4220119830800426D * yDotK[5][j] + -1.8379759110070617D * yDotK[6][j] + 5.7462802114391938D * yDotK[7][j] + -0.3111643669578199D * yDotK[8][j] + 0.15216094966251609D * yDotK[9][j] + -0.20147374813272759D * yDotK[10][j] + -0.044328044636936931D * yDotK[11][j] + -0.00034046500868740456D * yDotK[12][j] + 0.1413124436746325D * yDotKLast[0][j];
            yTmp[j] = currentState[j] + h * s;
        }

        integrator.computeDerivatives(pT + 0.20000000000000001D * h, yTmp, yDotKLast[1]);
        for(int j = 0; j < currentState.length; j++)
        {
            double s = -0.48319003570036068D * yDotK[0][j] + -9.1479343081135731D * yDotK[5][j] + 5.7919032967480986D * yDotK[6][j] + 9.8701937784076961D * yDotK[7][j] + 0.045562820497461187D * yDotK[8][j] + 0.15216094966251609D * yDotK[9][j] + -0.20136540080403034D * yDotK[10][j] + -0.044710615727772587D * yDotK[11][j] + -0.0013990241651590145D * yDotK[12][j] + 2.9475147891527724D * yDotKLast[0][j] + -9.1509584721798696D * yDotKLast[1][j];
            yTmp[j] = currentState[j] + h * s;
        }

        integrator.computeDerivatives(pT + 0.77777777777777779D * h, yTmp, yDotKLast[2]);
    }

    public void writeExternal(ObjectOutput out)
        throws IOException
    {
        try
        {
            finalizeStep();
        }
        catch(MaxCountExceededException mcee)
        {
            IOException ioe = new IOException(mcee.getLocalizedMessage());
            ioe.initCause(mcee);
            throw ioe;
        }
        int dimension = currentState != null ? currentState.length : -1;
        out.writeInt(dimension);
        for(int i = 0; i < dimension; i++)
        {
            out.writeDouble(yDotKLast[0][i]);
            out.writeDouble(yDotKLast[1][i]);
            out.writeDouble(yDotKLast[2][i]);
        }

        super.writeExternal(out);
    }

    public void readExternal(ObjectInput in)
        throws IOException, ClassNotFoundException
    {
        yDotKLast = new double[3][];
        int dimension = in.readInt();
        yDotKLast[0] = dimension >= 0 ? new double[dimension] : null;
        yDotKLast[1] = dimension >= 0 ? new double[dimension] : null;
        yDotKLast[2] = dimension >= 0 ? new double[dimension] : null;
        for(int i = 0; i < dimension; i++)
        {
            yDotKLast[0][i] = in.readDouble();
            yDotKLast[1][i] = in.readDouble();
            yDotKLast[2][i] = in.readDouble();
        }

        super.readExternal(in);
    }

    private static final long serialVersionUID = 0x132df10L;
    private static final double B_01 = 0.054293734116568765D;
    private static final double B_06 = 4.4503128927524092D;
    private static final double B_07 = 1.8915178993145003D;
    private static final double B_08 = -5.8012039600105849D;
    private static final double B_09 = 0.3111643669578199D;
    private static final double B_10 = -0.15216094966251609D;
    private static final double B_11 = 0.20136540080403034D;
    private static final double B_12 = 0.044710615727772587D;
    private static final double C14 = 0.10000000000000001D;
    private static final double K14_01 = 0.0018737681664791894D;
    private static final double K14_06 = -4.4503128927524092D;
    private static final double K14_07 = -1.6380176890978755D;
    private static final double K14_08 = 5.5549649225397824D;
    private static final double K14_09 = -0.43535579022163629D;
    private static final double K14_10 = 0.30545274794128174D;
    private static final double K14_11 = -0.19316434850839564D;
    private static final double K14_12 = -0.037142718067226889D;
    private static final double K14_13 = -0.0082979999999999998D;
    private static final double C15 = 0.20000000000000001D;
    private static final double K15_01 = -0.022459085953066622D;
    private static final double K15_06 = -4.4220119830800426D;
    private static final double K15_07 = -1.8379759110070617D;
    private static final double K15_08 = 5.7462802114391938D;
    private static final double K15_09 = -0.3111643669578199D;
    private static final double K15_10 = 0.15216094966251609D;
    private static final double K15_11 = -0.20147374813272759D;
    private static final double K15_12 = -0.044328044636936931D;
    private static final double K15_13 = -0.00034046500868740456D;
    private static final double K15_14 = 0.1413124436746325D;
    private static final double C16 = 0.77777777777777779D;
    private static final double K16_01 = -0.48319003570036068D;
    private static final double K16_06 = -9.1479343081135731D;
    private static final double K16_07 = 5.7919032967480986D;
    private static final double K16_08 = 9.8701937784076961D;
    private static final double K16_09 = 0.045562820497461187D;
    private static final double K16_10 = 0.15216094966251609D;
    private static final double K16_11 = -0.20136540080403034D;
    private static final double K16_12 = -0.044710615727772587D;
    private static final double K16_13 = -0.0013990241651590145D;
    private static final double K16_14 = 2.9475147891527724D;
    private static final double K16_15 = -9.1509584721798696D;
    private static final double D[][] = {
        {
            -8.4289382761090135D, 0.56671495351937773D, -3.0689499459498917D, 2.3846676565120699D, 2.1170345824450285D, -0.87139158377797299D, 2.2404374302607883D, 0.63157877876946877D, -0.088990336451333307D, 18.148505520854727D, 
            -9.194632392478356D, -4.4360363875948936D
        }, {
            10.427508642579134D, 242.28349177525817D, 165.20045171727028D, -374.5467547226902D, -22.113666853125302D, 7.7334326684722638D, -30.674084731089398D, -9.3321305264302286D, 15.697238121770845D, -31.139403219565178D, 
            -9.3529243588444793D, 35.816841486394082D
        }, {
            19.985053242002433D, -387.03730874935178D, -189.17813819516758D, 527.80815920542364D, -11.573902539959631D, 6.8812326946963003D, -1.0006050966910838D, 0.77771377980534429D, -2.7782057523535082D, -60.196695231264123D, 
            84.320405506677162D, 11.992291136182789D
        }, {
            -25.69393346270375D, -154.18974869023643D, -231.5293791760455D, 357.63911791061412D, 93.405324183624302D, -37.458323136451632D, 104.0996495089623D, 29.840293426660502D, -43.533456590011141D, 96.324553959188279D, 
            -39.177261675615441D, -149.72683625798564D
        }
    };
    private double yDotKLast[][];
    private double v[][];
    private boolean vectorsInitialized;

}
