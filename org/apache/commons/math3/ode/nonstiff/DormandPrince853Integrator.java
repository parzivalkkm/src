// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DormandPrince853Integrator.java

package org.apache.commons.math3.ode.nonstiff;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ode.nonstiff:
//            EmbeddedRungeKuttaIntegrator, DormandPrince853StepInterpolator

public class DormandPrince853Integrator extends EmbeddedRungeKuttaIntegrator
{

    public DormandPrince853Integrator(double minStep, double maxStep, double scalAbsoluteTolerance, double scalRelativeTolerance)
    {
        super("Dormand-Prince 8 (5, 3)", true, STATIC_C, STATIC_A, STATIC_B, new DormandPrince853StepInterpolator(), minStep, maxStep, scalAbsoluteTolerance, scalRelativeTolerance);
    }

    public DormandPrince853Integrator(double minStep, double maxStep, double vecAbsoluteTolerance[], double vecRelativeTolerance[])
    {
        super("Dormand-Prince 8 (5, 3)", true, STATIC_C, STATIC_A, STATIC_B, new DormandPrince853StepInterpolator(), minStep, maxStep, vecAbsoluteTolerance, vecRelativeTolerance);
    }

    public int getOrder()
    {
        return 8;
    }

    protected double estimateError(double yDotK[][], double y0[], double y1[], double h)
    {
        double error1 = 0.0D;
        double error2 = 0.0D;
        for(int j = 0; j < mainSetDimension; j++)
        {
            double errSum1 = 0.01312004499419488D * yDotK[0][j] + -1.2251564463762044D * yDotK[5][j] + -0.4957589496572502D * yDotK[6][j] + 1.6643771824549864D * yDotK[7][j] + -0.35032884874997366D * yDotK[8][j] + 0.33417911871301748D * yDotK[9][j] + 0.08192320648511571D * yDotK[10][j] + -0.022355307863886294D * yDotK[11][j];
            double errSum2 = -0.18980075407240762D * yDotK[0][j] + 4.4503128927524092D * yDotK[5][j] + 1.8915178993145003D * yDotK[6][j] + -5.8012039600105849D * yDotK[7][j] + -0.42268232132379197D * yDotK[8][j] + -0.15216094966251609D * yDotK[9][j] + 0.20136540080403034D * yDotK[10][j] + 0.022651792198360825D * yDotK[11][j];
            double yScale = FastMath.max(FastMath.abs(y0[j]), FastMath.abs(y1[j]));
            double tol = vecAbsoluteTolerance != null ? vecAbsoluteTolerance[j] + vecRelativeTolerance[j] * yScale : scalAbsoluteTolerance + scalRelativeTolerance * yScale;
            double ratio1 = errSum1 / tol;
            error1 += ratio1 * ratio1;
            double ratio2 = errSum2 / tol;
            error2 += ratio2 * ratio2;
        }

        double den = error1 + 0.01D * error2;
        if(den <= 0.0D)
            den = 1.0D;
        return (FastMath.abs(h) * error1) / FastMath.sqrt((double)mainSetDimension * den);
    }

    private static final String METHOD_NAME = "Dormand-Prince 8 (5, 3)";
    private static final double STATIC_C[] = {
        (12D - 2D * FastMath.sqrt(6D)) / 135D, (6D - FastMath.sqrt(6D)) / 45D, (6D - FastMath.sqrt(6D)) / 30D, (6D + FastMath.sqrt(6D)) / 30D, 0.33333333333333331D, 0.25D, 0.30769230769230771D, 0.6512820512820513D, 0.59999999999999998D, 0.8571428571428571D, 
        1.0D, 1.0D
    };
    private static final double STATIC_A[][] = {
        {
            (12D - 2D * FastMath.sqrt(6D)) / 135D
        }, {
            (6D - FastMath.sqrt(6D)) / 180D, (6D - FastMath.sqrt(6D)) / 60D
        }, {
            (6D - FastMath.sqrt(6D)) / 120D, 0.0D, (6D - FastMath.sqrt(6D)) / 40D
        }, {
            (462D + 107D * FastMath.sqrt(6D)) / 3000D, 0.0D, (-402D - 197D * FastMath.sqrt(6D)) / 1000D, (168D + 73D * FastMath.sqrt(6D)) / 375D
        }, {
            0.037037037037037035D, 0.0D, 0.0D, (16D + FastMath.sqrt(6D)) / 108D, (16D - FastMath.sqrt(6D)) / 108D
        }, {
            0.037109375D, 0.0D, 0.0D, (118D + 23D * FastMath.sqrt(6D)) / 1024D, (118D - 23D * FastMath.sqrt(6D)) / 1024D, -0.017578125D
        }, {
            0.037092000118504789D, 0.0D, 0.0D, (51544D + 4784D * FastMath.sqrt(6D)) / 371293D, (51544D - 4784D * FastMath.sqrt(6D)) / 371293D, -0.015319437748624402D, 0.0082737891638140233D
        }, {
            0.62411095871607569D, 0.0D, 0.0D, (-1324889724104D - 318801444819D * FastMath.sqrt(6D)) / 626556937500D, (-1324889724104D + 318801444819D * FastMath.sqrt(6D)) / 626556937500D, 27.59209969944671D, 20.154067550477894D, -43.489884181069961D
        }, {
            0.47766253643826434D, 0.0D, 0.0D, (-4521408D - 1137963D * FastMath.sqrt(6D)) / 2937500D, (-4521408D + 1137963D * FastMath.sqrt(6D)) / 2937500D, 21.230051448181193D, 15.279233632882423D, -33.288210968984863D, -0.020331201708508627D
        }, {
            -0.9371424300859873D, 0.0D, 0.0D, (354216D + 94326D * FastMath.sqrt(6D)) / 112847D, (354216D - 94326D * FastMath.sqrt(6D)) / 112847D, -8.1497870107469268D, -18.520065659996959D, 22.739487099350505D, 2.4936055526796523D, -3.0467644718982196D
        }, {
            2.273310147516538D, 0.0D, 0.0D, (-3457480D - 960905D * FastMath.sqrt(6D)) / 551636D, (-3457480D + 960905D * FastMath.sqrt(6D)) / 551636D, -17.958931863118799D, 27.94888452941996D, -2.8589982771350235D, -8.8728569335306293D, 12.360567175794303D, 
            0.64339274601576357D
        }, {
            0.054293734116568765D, 0.0D, 0.0D, 0.0D, 0.0D, 4.4503128927524092D, 1.8915178993145003D, -5.8012039600105849D, 0.3111643669578199D, -0.15216094966251609D, 
            0.20136540080403034D, 0.044710615727772587D
        }
    };
    private static final double STATIC_B[] = {
        0.054293734116568765D, 0.0D, 0.0D, 0.0D, 0.0D, 4.4503128927524092D, 1.8915178993145003D, -5.8012039600105849D, 0.3111643669578199D, -0.15216094966251609D, 
        0.20136540080403034D, 0.044710615727772587D, 0.0D
    };
    private static final double E1_01 = 0.01312004499419488D;
    private static final double E1_06 = -1.2251564463762044D;
    private static final double E1_07 = -0.4957589496572502D;
    private static final double E1_08 = 1.6643771824549864D;
    private static final double E1_09 = -0.35032884874997366D;
    private static final double E1_10 = 0.33417911871301748D;
    private static final double E1_11 = 0.08192320648511571D;
    private static final double E1_12 = -0.022355307863886294D;
    private static final double E2_01 = -0.18980075407240762D;
    private static final double E2_06 = 4.4503128927524092D;
    private static final double E2_07 = 1.8915178993145003D;
    private static final double E2_08 = -5.8012039600105849D;
    private static final double E2_09 = -0.42268232132379197D;
    private static final double E2_10 = -0.15216094966251609D;
    private static final double E2_11 = 0.20136540080403034D;
    private static final double E2_12 = 0.022651792198360825D;

}
