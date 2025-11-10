// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            ZTauElement, SimpleBigDecimal, ECConstants, ECPoint, 
//            ECFieldElement, ECCurve

class Tnaf
{

    Tnaf()
    {
    }

    public static BigInteger norm(byte byte0, ZTauElement ztauelement)
    {
        BigInteger biginteger1 = ztauelement.u.multiply(ztauelement.u);
        BigInteger biginteger2 = ztauelement.u.multiply(ztauelement.v);
        BigInteger biginteger3 = ztauelement.v.multiply(ztauelement.v).shiftLeft(1);
        BigInteger biginteger;
        if(byte0 == 1)
            biginteger = biginteger1.add(biginteger2).add(biginteger3);
        else
        if(byte0 == -1)
            biginteger = biginteger1.subtract(biginteger2).add(biginteger3);
        else
            throw new IllegalArgumentException("mu must be 1 or -1");
        return biginteger;
    }

    public static SimpleBigDecimal norm(byte byte0, SimpleBigDecimal simplebigdecimal, SimpleBigDecimal simplebigdecimal1)
    {
        SimpleBigDecimal simplebigdecimal3 = simplebigdecimal.multiply(simplebigdecimal);
        SimpleBigDecimal simplebigdecimal4 = simplebigdecimal.multiply(simplebigdecimal1);
        SimpleBigDecimal simplebigdecimal5 = simplebigdecimal1.multiply(simplebigdecimal1).shiftLeft(1);
        SimpleBigDecimal simplebigdecimal2;
        if(byte0 == 1)
            simplebigdecimal2 = simplebigdecimal3.add(simplebigdecimal4).add(simplebigdecimal5);
        else
        if(byte0 == -1)
            simplebigdecimal2 = simplebigdecimal3.subtract(simplebigdecimal4).add(simplebigdecimal5);
        else
            throw new IllegalArgumentException("mu must be 1 or -1");
        return simplebigdecimal2;
    }

    public static ZTauElement round(SimpleBigDecimal simplebigdecimal, SimpleBigDecimal simplebigdecimal1, byte byte0)
    {
        int i = simplebigdecimal.getScale();
        if(simplebigdecimal1.getScale() != i)
            throw new IllegalArgumentException("lambda0 and lambda1 do not have same scale");
        if(byte0 != 1 && byte0 != -1)
            throw new IllegalArgumentException("mu must be 1 or -1");
        BigInteger biginteger = simplebigdecimal.round();
        BigInteger biginteger1 = simplebigdecimal1.round();
        SimpleBigDecimal simplebigdecimal2 = simplebigdecimal.subtract(biginteger);
        SimpleBigDecimal simplebigdecimal3 = simplebigdecimal1.subtract(biginteger1);
        SimpleBigDecimal simplebigdecimal4 = simplebigdecimal2.add(simplebigdecimal2);
        if(byte0 == 1)
            simplebigdecimal4 = simplebigdecimal4.add(simplebigdecimal3);
        else
            simplebigdecimal4 = simplebigdecimal4.subtract(simplebigdecimal3);
        SimpleBigDecimal simplebigdecimal5 = simplebigdecimal3.add(simplebigdecimal3).add(simplebigdecimal3);
        SimpleBigDecimal simplebigdecimal6 = simplebigdecimal5.add(simplebigdecimal3);
        SimpleBigDecimal simplebigdecimal7;
        SimpleBigDecimal simplebigdecimal8;
        if(byte0 == 1)
        {
            simplebigdecimal7 = simplebigdecimal2.subtract(simplebigdecimal5);
            simplebigdecimal8 = simplebigdecimal2.add(simplebigdecimal6);
        } else
        {
            simplebigdecimal7 = simplebigdecimal2.add(simplebigdecimal5);
            simplebigdecimal8 = simplebigdecimal2.subtract(simplebigdecimal6);
        }
        int j = 0;
        int k = 0;
        if(simplebigdecimal4.compareTo(ECConstants.ONE) >= 0)
        {
            if(simplebigdecimal7.compareTo(MINUS_ONE) < 0)
                k = byte0;
            else
                j = 1;
        } else
        if(simplebigdecimal8.compareTo(ECConstants.TWO) >= 0)
            k = byte0;
        if(simplebigdecimal4.compareTo(MINUS_ONE) < 0)
        {
            if(simplebigdecimal7.compareTo(ECConstants.ONE) >= 0)
                k = (byte)(-byte0);
            else
                j = -1;
        } else
        if(simplebigdecimal8.compareTo(MINUS_TWO) < 0)
            k = (byte)(-byte0);
        BigInteger biginteger2 = biginteger.add(BigInteger.valueOf(j));
        BigInteger biginteger3 = biginteger1.add(BigInteger.valueOf(k));
        return new ZTauElement(biginteger2, biginteger3);
    }

    public static SimpleBigDecimal approximateDivisionByN(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, byte byte0, int i, int j)
    {
        int k = (i + 5) / 2 + j;
        BigInteger biginteger3 = biginteger.shiftRight((i - k - 2) + byte0);
        BigInteger biginteger4 = biginteger1.multiply(biginteger3);
        BigInteger biginteger5 = biginteger4.shiftRight(i);
        BigInteger biginteger6 = biginteger2.multiply(biginteger5);
        BigInteger biginteger7 = biginteger4.add(biginteger6);
        BigInteger biginteger8 = biginteger7.shiftRight(k - j);
        if(biginteger7.testBit(k - j - 1))
            biginteger8 = biginteger8.add(ECConstants.ONE);
        return new SimpleBigDecimal(biginteger8, j);
    }

    public static byte[] tauAdicNaf(byte byte0, ZTauElement ztauelement)
    {
        if(byte0 != 1 && byte0 != -1)
            throw new IllegalArgumentException("mu must be 1 or -1");
        BigInteger biginteger = norm(byte0, ztauelement);
        int i = biginteger.bitLength();
        int j = i <= 30 ? 34 : i + 4;
        byte abyte0[] = new byte[j];
        int k = 0;
        int l = 0;
        BigInteger biginteger1 = ztauelement.u;
        for(BigInteger biginteger2 = ztauelement.v; !biginteger1.equals(ECConstants.ZERO) || !biginteger2.equals(ECConstants.ZERO);)
        {
            if(biginteger1.testBit(0))
            {
                abyte0[k] = (byte)ECConstants.TWO.subtract(biginteger1.subtract(biginteger2.shiftLeft(1)).mod(ECConstants.FOUR)).intValue();
                if(abyte0[k] == 1)
                    biginteger1 = biginteger1.clearBit(0);
                else
                    biginteger1 = biginteger1.add(ECConstants.ONE);
                l = k;
            } else
            {
                abyte0[k] = 0;
            }
            BigInteger biginteger3 = biginteger1;
            BigInteger biginteger4 = biginteger1.shiftRight(1);
            if(byte0 == 1)
                biginteger1 = biginteger2.add(biginteger4);
            else
                biginteger1 = biginteger2.subtract(biginteger4);
            biginteger2 = biginteger3.shiftRight(1).negate();
            k++;
        }

        byte abyte1[] = new byte[++l];
        System.arraycopy(abyte0, 0, abyte1, 0, l);
        return abyte1;
    }

    public static ECPoint.F2m tau(ECPoint.F2m f2m)
    {
        if(f2m.isInfinity())
        {
            return f2m;
        } else
        {
            ECFieldElement ecfieldelement = f2m.getX();
            ECFieldElement ecfieldelement1 = f2m.getY();
            return new ECPoint.F2m(f2m.getCurve(), ecfieldelement.square(), ecfieldelement1.square(), f2m.isCompressed());
        }
    }

    public static byte getMu(ECCurve.F2m f2m)
    {
        BigInteger biginteger = f2m.getA().toBigInteger();
        byte byte0;
        if(biginteger.equals(ECConstants.ZERO))
            byte0 = -1;
        else
        if(biginteger.equals(ECConstants.ONE))
            byte0 = 1;
        else
            throw new IllegalArgumentException("No Koblitz curve (ABC), TNAF multiplication not possible");
        return byte0;
    }

    public static BigInteger[] getLucas(byte byte0, int i, boolean flag)
    {
        if(byte0 != 1 && byte0 != -1)
            throw new IllegalArgumentException("mu must be 1 or -1");
        BigInteger biginteger;
        BigInteger biginteger1;
        if(flag)
        {
            biginteger = ECConstants.TWO;
            biginteger1 = BigInteger.valueOf(byte0);
        } else
        {
            biginteger = ECConstants.ZERO;
            biginteger1 = ECConstants.ONE;
        }
        for(int j = 1; j < i; j++)
        {
            BigInteger biginteger3 = null;
            if(byte0 == 1)
                biginteger3 = biginteger1;
            else
                biginteger3 = biginteger1.negate();
            BigInteger biginteger2 = biginteger3.subtract(biginteger.shiftLeft(1));
            biginteger = biginteger1;
            biginteger1 = biginteger2;
        }

        BigInteger abiginteger[] = {
            biginteger, biginteger1
        };
        return abiginteger;
    }

    public static BigInteger getTw(byte byte0, int i)
    {
        if(i == 4)
        {
            if(byte0 == 1)
                return BigInteger.valueOf(6L);
            else
                return BigInteger.valueOf(10L);
        } else
        {
            BigInteger abiginteger[] = getLucas(byte0, i, false);
            BigInteger biginteger = ECConstants.ZERO.setBit(i);
            BigInteger biginteger1 = abiginteger[1].modInverse(biginteger);
            BigInteger biginteger2 = ECConstants.TWO.multiply(abiginteger[0]).multiply(biginteger1).mod(biginteger);
            return biginteger2;
        }
    }

    public static BigInteger[] getSi(ECCurve.F2m f2m)
    {
        if(!f2m.isKoblitz())
            throw new IllegalArgumentException("si is defined for Koblitz curves only");
        int i = f2m.getM();
        int j = f2m.getA().toBigInteger().intValue();
        byte byte0 = f2m.getMu();
        int k = f2m.getH().intValue();
        int l = (i + 3) - j;
        BigInteger abiginteger[] = getLucas(byte0, l, false);
        BigInteger biginteger;
        BigInteger biginteger1;
        if(byte0 == 1)
        {
            biginteger = ECConstants.ONE.subtract(abiginteger[1]);
            biginteger1 = ECConstants.ONE.subtract(abiginteger[0]);
        } else
        if(byte0 == -1)
        {
            biginteger = ECConstants.ONE.add(abiginteger[1]);
            biginteger1 = ECConstants.ONE.add(abiginteger[0]);
        } else
        {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        BigInteger abiginteger1[] = new BigInteger[2];
        if(k == 2)
        {
            abiginteger1[0] = biginteger.shiftRight(1);
            abiginteger1[1] = biginteger1.shiftRight(1).negate();
        } else
        if(k == 4)
        {
            abiginteger1[0] = biginteger.shiftRight(2);
            abiginteger1[1] = biginteger1.shiftRight(2).negate();
        } else
        {
            throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
        }
        return abiginteger1;
    }

    public static ZTauElement partModReduction(BigInteger biginteger, int i, byte byte0, BigInteger abiginteger[], byte byte1, byte byte2)
    {
        BigInteger biginteger1;
        if(byte1 == 1)
            biginteger1 = abiginteger[0].add(abiginteger[1]);
        else
            biginteger1 = abiginteger[0].subtract(abiginteger[1]);
        BigInteger abiginteger1[] = getLucas(byte1, i, true);
        BigInteger biginteger2 = abiginteger1[1];
        SimpleBigDecimal simplebigdecimal = approximateDivisionByN(biginteger, abiginteger[0], biginteger2, byte0, i, byte2);
        SimpleBigDecimal simplebigdecimal1 = approximateDivisionByN(biginteger, abiginteger[1], biginteger2, byte0, i, byte2);
        ZTauElement ztauelement = round(simplebigdecimal, simplebigdecimal1, byte1);
        BigInteger biginteger3 = biginteger.subtract(biginteger1.multiply(ztauelement.u)).subtract(BigInteger.valueOf(2L).multiply(abiginteger[1]).multiply(ztauelement.v));
        BigInteger biginteger4 = abiginteger[1].multiply(ztauelement.u).subtract(abiginteger[0].multiply(ztauelement.v));
        return new ZTauElement(biginteger3, biginteger4);
    }

    public static ECPoint.F2m multiplyRTnaf(ECPoint.F2m f2m, BigInteger biginteger)
    {
        ECCurve.F2m f2m1 = (ECCurve.F2m)f2m.getCurve();
        int i = f2m1.getM();
        byte byte0 = (byte)f2m1.getA().toBigInteger().intValue();
        byte byte1 = f2m1.getMu();
        BigInteger abiginteger[] = f2m1.getSi();
        ZTauElement ztauelement = partModReduction(biginteger, i, byte0, abiginteger, byte1, (byte)10);
        return multiplyTnaf(f2m, ztauelement);
    }

    public static ECPoint.F2m multiplyTnaf(ECPoint.F2m f2m, ZTauElement ztauelement)
    {
        ECCurve.F2m f2m1 = (ECCurve.F2m)f2m.getCurve();
        byte byte0 = f2m1.getMu();
        byte abyte0[] = tauAdicNaf(byte0, ztauelement);
        ECPoint.F2m f2m2 = multiplyFromTnaf(f2m, abyte0);
        return f2m2;
    }

    public static ECPoint.F2m multiplyFromTnaf(ECPoint.F2m f2m, byte abyte0[])
    {
        ECCurve.F2m f2m1 = (ECCurve.F2m)f2m.getCurve();
        ECPoint.F2m f2m2 = (ECPoint.F2m)f2m1.getInfinity();
        for(int i = abyte0.length - 1; i >= 0; i--)
        {
            f2m2 = tau(f2m2);
            if(abyte0[i] == 1)
            {
                f2m2 = f2m2.addSimple(f2m);
                continue;
            }
            if(abyte0[i] == -1)
                f2m2 = f2m2.subtractSimple(f2m);
        }

        return f2m2;
    }

    public static byte[] tauAdicWNaf(byte byte0, ZTauElement ztauelement, byte byte1, BigInteger biginteger, BigInteger biginteger1, ZTauElement aztauelement[])
    {
        if(byte0 != 1 && byte0 != -1)
            throw new IllegalArgumentException("mu must be 1 or -1");
        BigInteger biginteger2 = norm(byte0, ztauelement);
        int i = biginteger2.bitLength();
        int j = i <= 30 ? 34 + byte1 : i + 4 + byte1;
        byte abyte0[] = new byte[j];
        BigInteger biginteger3 = biginteger.shiftRight(1);
        BigInteger biginteger4 = ztauelement.u;
        BigInteger biginteger5 = ztauelement.v;
        for(int k = 0; !biginteger4.equals(ECConstants.ZERO) || !biginteger5.equals(ECConstants.ZERO); k++)
        {
            if(biginteger4.testBit(0))
            {
                BigInteger biginteger6 = biginteger4.add(biginteger5.multiply(biginteger1)).mod(biginteger);
                byte byte2;
                if(biginteger6.compareTo(biginteger3) >= 0)
                    byte2 = (byte)biginteger6.subtract(biginteger).intValue();
                else
                    byte2 = (byte)biginteger6.intValue();
                abyte0[k] = byte2;
                boolean flag = true;
                if(byte2 < 0)
                {
                    flag = false;
                    byte2 = (byte)(-byte2);
                }
                if(flag)
                {
                    biginteger4 = biginteger4.subtract(aztauelement[byte2].u);
                    biginteger5 = biginteger5.subtract(aztauelement[byte2].v);
                } else
                {
                    biginteger4 = biginteger4.add(aztauelement[byte2].u);
                    biginteger5 = biginteger5.add(aztauelement[byte2].v);
                }
            } else
            {
                abyte0[k] = 0;
            }
            BigInteger biginteger7 = biginteger4;
            if(byte0 == 1)
                biginteger4 = biginteger5.add(biginteger4.shiftRight(1));
            else
                biginteger4 = biginteger5.subtract(biginteger4.shiftRight(1));
            biginteger5 = biginteger7.shiftRight(1).negate();
        }

        return abyte0;
    }

    public static ECPoint.F2m[] getPreComp(ECPoint.F2m f2m, byte byte0)
    {
        ECPoint.F2m af2m[] = new ECPoint.F2m[16];
        af2m[1] = f2m;
        byte abyte0[][];
        if(byte0 == 0)
            abyte0 = alpha0Tnaf;
        else
            abyte0 = alpha1Tnaf;
        int i = abyte0.length;
        for(int j = 3; j < i; j += 2)
            af2m[j] = multiplyFromTnaf(f2m, abyte0[j]);

        return af2m;
    }

    private static final BigInteger MINUS_ONE;
    private static final BigInteger MINUS_TWO;
    private static final BigInteger MINUS_THREE;
    public static final byte WIDTH = 4;
    public static final byte POW_2_WIDTH = 16;
    public static final ZTauElement alpha0[];
    public static final byte alpha0Tnaf[][] = {
        null, {
            1
        }, null, {
            -1, 0, 1
        }, null, {
            1, 0, 1
        }, null, {
            -1, 0, 0, 1
        }
    };
    public static final ZTauElement alpha1[];
    public static final byte alpha1Tnaf[][] = {
        null, {
            1
        }, null, {
            -1, 0, 1
        }, null, {
            1, 0, 1
        }, null, {
            -1, 0, 0, -1
        }
    };

    static 
    {
        MINUS_ONE = ECConstants.ONE.negate();
        MINUS_TWO = ECConstants.TWO.negate();
        MINUS_THREE = ECConstants.THREE.negate();
        alpha0 = (new ZTauElement[] {
            null, new ZTauElement(ECConstants.ONE, ECConstants.ZERO), null, new ZTauElement(MINUS_THREE, MINUS_ONE), null, new ZTauElement(MINUS_ONE, MINUS_ONE), null, new ZTauElement(ECConstants.ONE, MINUS_ONE), null
        });
        alpha1 = (new ZTauElement[] {
            null, new ZTauElement(ECConstants.ONE, ECConstants.ZERO), null, new ZTauElement(MINUS_THREE, ECConstants.ONE), null, new ZTauElement(MINUS_ONE, ECConstants.ONE), null, new ZTauElement(ECConstants.ONE, ECConstants.ONE), null
        });
    }
}
