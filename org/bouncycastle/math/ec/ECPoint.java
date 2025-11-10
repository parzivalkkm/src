// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.asn1.x9.X9IntegerConverter;

// Referenced classes of package org.bouncycastle.math.ec:
//            FpNafMultiplier, ECCurve, ECMultiplier, ECFieldElement, 
//            PreCompInfo, ECConstants

public abstract class ECPoint
{
    public static class F2m extends ECPoint
    {

        public byte[] getEncoded()
        {
            if(isInfinity())
                return new byte[1];
            int i = ECPoint.converter.getByteLength(x);
            byte abyte0[] = ECPoint.converter.integerToBytes(getX().toBigInteger(), i);
            byte abyte1[];
            if(withCompression)
            {
                abyte1 = new byte[i + 1];
                abyte1[0] = 2;
                if(!getX().toBigInteger().equals(ECConstants.ZERO) && getY().multiply(getX().invert()).toBigInteger().testBit(0))
                    abyte1[0] = 3;
                System.arraycopy(abyte0, 0, abyte1, 1, i);
            } else
            {
                byte abyte2[] = ECPoint.converter.integerToBytes(getY().toBigInteger(), i);
                abyte1 = new byte[i + i + 1];
                abyte1[0] = 4;
                System.arraycopy(abyte0, 0, abyte1, 1, i);
                System.arraycopy(abyte2, 0, abyte1, i + 1, i);
            }
            return abyte1;
        }

        private static void checkPoints(ECPoint ecpoint, ECPoint ecpoint1)
        {
            if(!ecpoint.curve.equals(ecpoint1.curve))
                throw new IllegalArgumentException("Only points on the same curve can be added or subtracted");
            else
                return;
        }

        public ECPoint add(ECPoint ecpoint)
        {
            checkPoints(this, ecpoint);
            return addSimple((F2m)ecpoint);
        }

        public F2m addSimple(F2m f2m)
        {
            F2m f2m1 = f2m;
            if(isInfinity())
                return f2m1;
            if(f2m1.isInfinity())
                return this;
            ECFieldElement.F2m f2m2 = (ECFieldElement.F2m)f2m1.getX();
            ECFieldElement.F2m f2m3 = (ECFieldElement.F2m)f2m1.getY();
            if(x.equals(f2m2))
            {
                if(y.equals(f2m3))
                    return (F2m)twice();
                else
                    return (F2m)curve.getInfinity();
            } else
            {
                ECFieldElement.F2m f2m4 = (ECFieldElement.F2m)y.add(f2m3).divide(x.add(f2m2));
                ECFieldElement.F2m f2m5 = (ECFieldElement.F2m)f2m4.square().add(f2m4).add(x).add(f2m2).add(curve.getA());
                ECFieldElement.F2m f2m6 = (ECFieldElement.F2m)f2m4.multiply(x.add(f2m5)).add(f2m5).add(y);
                return new F2m(curve, f2m5, f2m6, withCompression);
            }
        }

        public ECPoint subtract(ECPoint ecpoint)
        {
            checkPoints(this, ecpoint);
            return subtractSimple((F2m)ecpoint);
        }

        public F2m subtractSimple(F2m f2m)
        {
            if(f2m.isInfinity())
                return this;
            else
                return addSimple((F2m)f2m.negate());
        }

        public ECPoint twice()
        {
            if(isInfinity())
                return this;
            if(x.toBigInteger().signum() == 0)
            {
                return curve.getInfinity();
            } else
            {
                ECFieldElement.F2m f2m = (ECFieldElement.F2m)x.add(y.divide(x));
                ECFieldElement.F2m f2m1 = (ECFieldElement.F2m)f2m.square().add(f2m).add(curve.getA());
                ECFieldElement ecfieldelement = curve.fromBigInteger(ECConstants.ONE);
                ECFieldElement.F2m f2m2 = (ECFieldElement.F2m)x.square().add(f2m1.multiply(f2m.add(ecfieldelement)));
                return new F2m(curve, f2m1, f2m2, withCompression);
            }
        }

        public ECPoint negate()
        {
            return new F2m(curve, getX(), getY().add(getX()), withCompression);
        }

        public F2m(ECCurve eccurve, ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1)
        {
            this(eccurve, ecfieldelement, ecfieldelement1, false);
        }

        public F2m(ECCurve eccurve, ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1, boolean flag)
        {
            super(eccurve, ecfieldelement, ecfieldelement1);
            if(ecfieldelement != null && ecfieldelement1 == null || ecfieldelement == null && ecfieldelement1 != null)
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            if(ecfieldelement != null)
            {
                ECFieldElement.F2m.checkFieldElements(x, y);
                if(eccurve != null)
                    ECFieldElement.F2m.checkFieldElements(x, curve.getA());
            }
            withCompression = flag;
        }

        /**
         * @deprecated Method F2m is deprecated
         */

        public F2m(ECCurve eccurve)
        {
            super(eccurve, null, null);
        }
    }

    public static class Fp extends ECPoint
    {

        public byte[] getEncoded()
        {
            if(isInfinity())
                return new byte[1];
            int i = ECPoint.converter.getByteLength(x);
            if(withCompression)
            {
                byte byte0;
                if(getY().toBigInteger().testBit(0))
                    byte0 = 3;
                else
                    byte0 = 2;
                byte abyte1[] = ECPoint.converter.integerToBytes(getX().toBigInteger(), i);
                byte abyte3[] = new byte[abyte1.length + 1];
                abyte3[0] = byte0;
                System.arraycopy(abyte1, 0, abyte3, 1, abyte1.length);
                return abyte3;
            } else
            {
                byte abyte0[] = ECPoint.converter.integerToBytes(getX().toBigInteger(), i);
                byte abyte2[] = ECPoint.converter.integerToBytes(getY().toBigInteger(), i);
                byte abyte4[] = new byte[abyte0.length + abyte2.length + 1];
                abyte4[0] = 4;
                System.arraycopy(abyte0, 0, abyte4, 1, abyte0.length);
                System.arraycopy(abyte2, 0, abyte4, abyte0.length + 1, abyte2.length);
                return abyte4;
            }
        }

        public ECPoint add(ECPoint ecpoint)
        {
            if(isInfinity())
                return ecpoint;
            if(ecpoint.isInfinity())
                return this;
            if(x.equals(ecpoint.x))
            {
                if(y.equals(ecpoint.y))
                    return twice();
                else
                    return curve.getInfinity();
            } else
            {
                ECFieldElement ecfieldelement = ecpoint.y.subtract(y).divide(ecpoint.x.subtract(x));
                ECFieldElement ecfieldelement1 = ecfieldelement.square().subtract(x).subtract(ecpoint.x);
                ECFieldElement ecfieldelement2 = ecfieldelement.multiply(x.subtract(ecfieldelement1)).subtract(y);
                return new Fp(curve, ecfieldelement1, ecfieldelement2);
            }
        }

        public ECPoint twice()
        {
            if(isInfinity())
                return this;
            if(y.toBigInteger().signum() == 0)
            {
                return curve.getInfinity();
            } else
            {
                ECFieldElement ecfieldelement = curve.fromBigInteger(BigInteger.valueOf(2L));
                ECFieldElement ecfieldelement1 = curve.fromBigInteger(BigInteger.valueOf(3L));
                ECFieldElement ecfieldelement2 = x.square().multiply(ecfieldelement1).add(curve.a).divide(y.multiply(ecfieldelement));
                ECFieldElement ecfieldelement3 = ecfieldelement2.square().subtract(x.multiply(ecfieldelement));
                ECFieldElement ecfieldelement4 = ecfieldelement2.multiply(x.subtract(ecfieldelement3)).subtract(y);
                return new Fp(curve, ecfieldelement3, ecfieldelement4, withCompression);
            }
        }

        public ECPoint subtract(ECPoint ecpoint)
        {
            if(ecpoint.isInfinity())
                return this;
            else
                return add(ecpoint.negate());
        }

        public ECPoint negate()
        {
            return new Fp(curve, x, y.negate(), withCompression);
        }

        public Fp(ECCurve eccurve, ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1)
        {
            this(eccurve, ecfieldelement, ecfieldelement1, false);
        }

        public Fp(ECCurve eccurve, ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1, boolean flag)
        {
            super(eccurve, ecfieldelement, ecfieldelement1);
            if(ecfieldelement != null && ecfieldelement1 == null || ecfieldelement == null && ecfieldelement1 != null)
            {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            } else
            {
                withCompression = flag;
                return;
            }
        }
    }


    protected ECPoint(ECCurve eccurve, ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1)
    {
        multiplier = null;
        preCompInfo = null;
        curve = eccurve;
        x = ecfieldelement;
        y = ecfieldelement1;
    }

    public ECCurve getCurve()
    {
        return curve;
    }

    public ECFieldElement getX()
    {
        return x;
    }

    public ECFieldElement getY()
    {
        return y;
    }

    public boolean isInfinity()
    {
        return x == null && y == null;
    }

    public boolean isCompressed()
    {
        return withCompression;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ECPoint))
            return false;
        ECPoint ecpoint = (ECPoint)obj;
        if(isInfinity())
            return ecpoint.isInfinity();
        else
            return x.equals(ecpoint.x) && y.equals(ecpoint.y);
    }

    public int hashCode()
    {
        if(isInfinity())
            return 0;
        else
            return x.hashCode() ^ y.hashCode();
    }

    void setPreCompInfo(PreCompInfo precompinfo)
    {
        preCompInfo = precompinfo;
    }

    public abstract byte[] getEncoded();

    public abstract ECPoint add(ECPoint ecpoint);

    public abstract ECPoint subtract(ECPoint ecpoint);

    public abstract ECPoint negate();

    public abstract ECPoint twice();

    synchronized void assertECMultiplier()
    {
        if(multiplier == null)
            multiplier = new FpNafMultiplier();
    }

    public ECPoint multiply(BigInteger biginteger)
    {
        if(isInfinity())
            return this;
        if(biginteger.signum() == 0)
        {
            return curve.getInfinity();
        } else
        {
            assertECMultiplier();
            return multiplier.multiply(this, biginteger, preCompInfo);
        }
    }

    ECCurve curve;
    ECFieldElement x;
    ECFieldElement y;
    protected boolean withCompression;
    protected ECMultiplier multiplier;
    protected PreCompInfo preCompInfo;
    private static X9IntegerConverter converter = new X9IntegerConverter();


}
