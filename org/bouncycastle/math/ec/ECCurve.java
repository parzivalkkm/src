// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECFieldElement, ECPoint, ECConstants, Tnaf

public abstract class ECCurve
{
    public static class F2m extends ECCurve
    {

        public int getFieldSize()
        {
            return m;
        }

        public ECFieldElement fromBigInteger(BigInteger biginteger)
        {
            return new ECFieldElement.F2m(m, k1, k2, k3, biginteger);
        }

        public ECPoint createPoint(BigInteger biginteger, BigInteger biginteger1, boolean flag)
        {
            return new ECPoint.F2m(this, fromBigInteger(biginteger), fromBigInteger(biginteger1), flag);
        }

        public ECPoint decodePoint(byte abyte0[])
        {
            Object obj = null;
            switch(abyte0[0])
            {
            case 0: // '\0'
                obj = getInfinity();
                break;

            case 2: // '\002'
            case 3: // '\003'
                byte abyte1[] = new byte[abyte0.length - 1];
                System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
                if(abyte0[0] == 2)
                    obj = decompressPoint(abyte1, 0);
                else
                    obj = decompressPoint(abyte1, 1);
                break;

            case 4: // '\004'
            case 6: // '\006'
            case 7: // '\007'
                byte abyte2[] = new byte[(abyte0.length - 1) / 2];
                byte abyte3[] = new byte[(abyte0.length - 1) / 2];
                System.arraycopy(abyte0, 1, abyte2, 0, abyte2.length);
                System.arraycopy(abyte0, abyte2.length + 1, abyte3, 0, abyte3.length);
                obj = new ECPoint.F2m(this, new ECFieldElement.F2m(m, k1, k2, k3, new BigInteger(1, abyte2)), new ECFieldElement.F2m(m, k1, k2, k3, new BigInteger(1, abyte3)), false);
                break;

            case 1: // '\001'
            case 5: // '\005'
            default:
                throw new RuntimeException("Invalid point encoding 0x" + Integer.toString(abyte0[0], 16));
            }
            return ((ECPoint) (obj));
        }

        public ECPoint getInfinity()
        {
            return infinity;
        }

        public boolean isKoblitz()
        {
            return n != null && h != null && (a.toBigInteger().equals(ECConstants.ZERO) || a.toBigInteger().equals(ECConstants.ONE)) && b.toBigInteger().equals(ECConstants.ONE);
        }

        synchronized byte getMu()
        {
            if(mu == 0)
                mu = Tnaf.getMu(this);
            return mu;
        }

        synchronized BigInteger[] getSi()
        {
            if(si == null)
                si = Tnaf.getSi(this);
            return si;
        }

        private ECPoint decompressPoint(byte abyte0[], int i)
        {
            ECFieldElement.F2m f2m = new ECFieldElement.F2m(m, k1, k2, k3, new BigInteger(1, abyte0));
            Object obj = null;
            if(f2m.toBigInteger().equals(ECConstants.ZERO))
            {
                obj = (ECFieldElement.F2m)b;
                for(int j = 0; j < m - 1; j++)
                    obj = ((ECFieldElement) (obj)).square();

            } else
            {
                ECFieldElement ecfieldelement = f2m.add(a).add(b.multiply(f2m.square().invert()));
                ECFieldElement ecfieldelement1 = solveQuadradicEquation(ecfieldelement);
                if(ecfieldelement1 == null)
                    throw new RuntimeException("Invalid point compression");
                int k = 0;
                if(ecfieldelement1.toBigInteger().testBit(0))
                    k = 1;
                if(k != i)
                    ecfieldelement1 = ecfieldelement1.add(new ECFieldElement.F2m(m, k1, k2, k3, ECConstants.ONE));
                obj = f2m.multiply(ecfieldelement1);
            }
            return new ECPoint.F2m(this, f2m, ((ECFieldElement) (obj)));
        }

        private ECFieldElement solveQuadradicEquation(ECFieldElement ecfieldelement)
        {
            ECFieldElement.F2m f2m = new ECFieldElement.F2m(m, k1, k2, k3, ECConstants.ZERO);
            if(ecfieldelement.toBigInteger().equals(ECConstants.ZERO))
                return f2m;
            Object obj = null;
            Object obj1 = f2m;
            Random random = new Random();
            do
            {
                ECFieldElement.F2m f2m1 = new ECFieldElement.F2m(m, k1, k2, k3, new BigInteger(m, random));
                obj = f2m;
                ECFieldElement ecfieldelement1 = ecfieldelement;
                for(int i = 1; i <= m - 1; i++)
                {
                    ECFieldElement ecfieldelement2 = ecfieldelement1.square();
                    obj = ((ECFieldElement) (obj)).square().add(ecfieldelement2.multiply(f2m1));
                    ecfieldelement1 = ecfieldelement2.add(ecfieldelement);
                }

                if(!ecfieldelement1.toBigInteger().equals(ECConstants.ZERO))
                    return null;
                obj1 = ((ECFieldElement) (obj)).square().add(((ECFieldElement) (obj)));
            } while(((ECFieldElement) (obj1)).toBigInteger().equals(ECConstants.ZERO));
            return ((ECFieldElement) (obj));
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof F2m))
            {
                return false;
            } else
            {
                F2m f2m = (F2m)obj;
                return m == f2m.m && k1 == f2m.k1 && k2 == f2m.k2 && k3 == f2m.k3 && a.equals(f2m.a) && b.equals(f2m.b);
            }
        }

        public int hashCode()
        {
            return a.hashCode() ^ b.hashCode() ^ m ^ k1 ^ k2 ^ k3;
        }

        public int getM()
        {
            return m;
        }

        public boolean isTrinomial()
        {
            return k2 == 0 && k3 == 0;
        }

        public int getK1()
        {
            return k1;
        }

        public int getK2()
        {
            return k2;
        }

        public int getK3()
        {
            return k3;
        }

        public BigInteger getN()
        {
            return n;
        }

        public BigInteger getH()
        {
            return h;
        }

        private int m;
        private int k1;
        private int k2;
        private int k3;
        private BigInteger n;
        private BigInteger h;
        private ECPoint.F2m infinity;
        private byte mu;
        private BigInteger si[];

        public F2m(int i, int j, BigInteger biginteger, BigInteger biginteger1)
        {
            this(i, j, 0, 0, biginteger, biginteger1, null, null);
        }

        public F2m(int i, int j, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3)
        {
            this(i, j, 0, 0, biginteger, biginteger1, biginteger2, biginteger3);
        }

        public F2m(int i, int j, int k, int l, BigInteger biginteger, BigInteger biginteger1)
        {
            this(i, j, k, l, biginteger, biginteger1, null, null);
        }

        public F2m(int i, int j, int k, int l, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, 
                BigInteger biginteger3)
        {
            mu = 0;
            si = null;
            m = i;
            k1 = j;
            k2 = k;
            k3 = l;
            n = biginteger2;
            h = biginteger3;
            if(j == 0)
                throw new IllegalArgumentException("k1 must be > 0");
            if(k == 0)
            {
                if(l != 0)
                    throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            } else
            {
                if(k <= j)
                    throw new IllegalArgumentException("k2 must be > k1");
                if(l <= k)
                    throw new IllegalArgumentException("k3 must be > k2");
            }
            a = fromBigInteger(biginteger);
            b = fromBigInteger(biginteger1);
            infinity = new ECPoint.F2m(this, null, null);
        }
    }

    public static class Fp extends ECCurve
    {

        public BigInteger getQ()
        {
            return q;
        }

        public int getFieldSize()
        {
            return q.bitLength();
        }

        public ECFieldElement fromBigInteger(BigInteger biginteger)
        {
            return new ECFieldElement.Fp(q, biginteger);
        }

        public ECPoint createPoint(BigInteger biginteger, BigInteger biginteger1, boolean flag)
        {
            return new ECPoint.Fp(this, fromBigInteger(biginteger), fromBigInteger(biginteger1), flag);
        }

        public ECPoint decodePoint(byte abyte0[])
        {
            Object obj = null;
            switch(abyte0[0])
            {
            case 0: // '\0'
                obj = getInfinity();
                break;

            case 2: // '\002'
            case 3: // '\003'
                int i = abyte0[0] & 1;
                byte abyte1[] = new byte[abyte0.length - 1];
                System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
                ECFieldElement.Fp fp = new ECFieldElement.Fp(q, new BigInteger(1, abyte1));
                ECFieldElement ecfieldelement = fp.multiply(fp.square().add(a)).add(b);
                ECFieldElement ecfieldelement1 = ecfieldelement.sqrt();
                if(ecfieldelement1 == null)
                    throw new RuntimeException("Invalid point compression");
                int j = ecfieldelement1.toBigInteger().testBit(0) ? 1 : 0;
                if(j == i)
                    obj = new ECPoint.Fp(this, fp, ecfieldelement1, true);
                else
                    obj = new ECPoint.Fp(this, fp, new ECFieldElement.Fp(q, q.subtract(ecfieldelement1.toBigInteger())), true);
                break;

            case 4: // '\004'
            case 6: // '\006'
            case 7: // '\007'
                byte abyte2[] = new byte[(abyte0.length - 1) / 2];
                byte abyte3[] = new byte[(abyte0.length - 1) / 2];
                System.arraycopy(abyte0, 1, abyte2, 0, abyte2.length);
                System.arraycopy(abyte0, abyte2.length + 1, abyte3, 0, abyte3.length);
                obj = new ECPoint.Fp(this, new ECFieldElement.Fp(q, new BigInteger(1, abyte2)), new ECFieldElement.Fp(q, new BigInteger(1, abyte3)));
                break;

            case 1: // '\001'
            case 5: // '\005'
            default:
                throw new RuntimeException("Invalid point encoding 0x" + Integer.toString(abyte0[0], 16));
            }
            return ((ECPoint) (obj));
        }

        public ECPoint getInfinity()
        {
            return infinity;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof Fp))
            {
                return false;
            } else
            {
                Fp fp = (Fp)obj;
                return q.equals(fp.q) && a.equals(fp.a) && b.equals(fp.b);
            }
        }

        public int hashCode()
        {
            return a.hashCode() ^ b.hashCode() ^ q.hashCode();
        }

        BigInteger q;
        ECPoint.Fp infinity;

        public Fp(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
        {
            q = biginteger;
            a = fromBigInteger(biginteger1);
            b = fromBigInteger(biginteger2);
            infinity = new ECPoint.Fp(this, null, null);
        }
    }


    public ECCurve()
    {
    }

    public abstract int getFieldSize();

    public abstract ECFieldElement fromBigInteger(BigInteger biginteger);

    public abstract ECPoint createPoint(BigInteger biginteger, BigInteger biginteger1, boolean flag);

    public abstract ECPoint decodePoint(byte abyte0[]);

    public abstract ECPoint getInfinity();

    public ECFieldElement getA()
    {
        return a;
    }

    public ECFieldElement getB()
    {
        return b;
    }

    ECFieldElement a;
    ECFieldElement b;
}
