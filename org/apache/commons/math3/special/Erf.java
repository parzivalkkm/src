// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Erf.java

package org.apache.commons.math3.special;

import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.special:
//            Gamma

public class Erf
{

    private Erf()
    {
    }

    public static double erf(double x)
    {
        if(FastMath.abs(x) > 40D)
        {
            return x <= 0.0D ? -1D : 1.0D;
        } else
        {
            double ret = Gamma.regularizedGammaP(0.5D, x * x, 1.0000000000000001E-015D, 10000);
            return x >= 0.0D ? ret : -ret;
        }
    }

    public static double erfc(double x)
    {
        if(FastMath.abs(x) > 40D)
        {
            return x <= 0.0D ? 2D : 0.0D;
        } else
        {
            double ret = Gamma.regularizedGammaQ(0.5D, x * x, 1.0000000000000001E-015D, 10000);
            return x >= 0.0D ? ret : 2D - ret;
        }
    }

    public static double erf(double x1, double x2)
    {
        if(x1 > x2)
            return -erf(x2, x1);
        else
            return x1 >= -0.47693627620446971D ? x2 <= 0.47693627620446971D || x1 <= 0.0D ? erf(x2) - erf(x1) : erfc(x1) - erfc(x2) : x2 >= 0.0D ? erf(x2) - erf(x1) : erfc(-x2) - erfc(-x1);
    }

    public static double erfInv(double x)
    {
        double w = -FastMath.log((1.0D - x) * (1.0D + x));
        double p;
        if(w < 6.25D)
        {
            w -= 3.125D;
            p = -3.6444120640178197E-021D;
            p = -1.6850591381820166E-019D + p * w;
            p = 1.28584807152564E-018D + p * w;
            p = 1.1157877678025181E-017D + p * w;
            p = -1.3331716628546209E-016D + p * w;
            p = 2.0972767875968562E-017D + p * w;
            p = 6.6376381343583238E-015D + p * w;
            p = -4.0545662729752069E-014D + p * w;
            p = -8.1519341976054722E-014D + p * w;
            p = 2.6335093153082323E-012D + p * w;
            p = -1.2975133253453532E-011D + p * w;
            p = -5.4154120542946279E-011D + p * w;
            p = 1.0512122733215323E-009D + p * w;
            p = -4.1126339803469837E-009D + p * w;
            p = -2.9070369957882005E-008D + p * w;
            p = 4.2347877827932404E-007D + p * w;
            p = -1.3654692000834679E-006D + p * w;
            p = -1.3882523362786469E-005D + p * w;
            p = 0.00018673420803405714D + p * w;
            p = -0.00074070253416626698D + p * w;
            p = -0.0060336708714301491D + p * w;
            p = 0.24015818242558962D + p * w;
            p = 1.6536545626831027D + p * w;
        } else
        if(w < 16D)
        {
            w = FastMath.sqrt(w) - 3.25D;
            p = 2.2137376921775787E-009D;
            p = 9.0756561938885391E-008D + p * w;
            p = -2.7517406297064545E-007D + p * w;
            p = 1.8239629214389228E-008D + p * w;
            p = 1.5027403968909828E-006D + p * w;
            p = -4.013867526981546E-006D + p * w;
            p = 2.9234449089955446E-006D + p * w;
            p = 1.2475304481671779E-005D + p * w;
            p = -4.7318229009055734E-005D + p * w;
            p = 6.8284851459573175E-005D + p * w;
            p = 2.4031110387097894E-005D + p * w;
            p = -0.00035503752036284748D + p * w;
            p = 0.0009532893797373805D + p * w;
            p = -0.0016882755560235047D + p * w;
            p = 0.0024914420961078508D + p * w;
            p = -0.0037512085075692412D + p * w;
            p = 0.0053709145535900636D + p * w;
            p = 1.0052589676941592D + p * w;
            p = 3.0838856104922208D + p * w;
        } else
        if(!Double.isInfinite(w))
        {
            w = FastMath.sqrt(w) - 5D;
            p = -2.7109920616438573E-011D;
            p = -2.5556418169965252E-010D + p * w;
            p = 1.5076572693500548E-009D + p * w;
            p = -3.789465440126737E-009D + p * w;
            p = 7.6157012080783394E-009D + p * w;
            p = -1.496002662714924E-008D + p * w;
            p = 2.9147953450901081E-008D + p * w;
            p = -6.7711997758452339E-008D + p * w;
            p = 2.2900482228026655E-007D + p * w;
            p = -9.9298272942317003E-007D + p * w;
            p = 4.5260625972231537E-006D + p * w;
            p = -1.9681778105531671E-005D + p * w;
            p = 7.5995277030017761E-005D + p * w;
            p = -0.00021503011930044477D + p * w;
            p = -0.00013871931833623122D + p * w;
            p = 1.0103004648645344D + p * w;
            p = 4.8499064014085844D + p * w;
        } else
        {
            p = (1.0D / 0.0D);
        }
        return p * x;
    }

    public static double erfcInv(double x)
    {
        return erfInv(1.0D - x);
    }

    private static final double X_CRIT = 0.47693627620446971D;
}
