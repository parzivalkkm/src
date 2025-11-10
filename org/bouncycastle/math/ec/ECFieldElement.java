// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;
import java.util.Random;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECConstants, IntArray

public abstract class ECFieldElement
    implements ECConstants
{
    public static class F2m extends ECFieldElement
    {

        public BigInteger toBigInteger()
        {
            return x.toBigInteger();
        }

        public String getFieldName()
        {
            return "F2m";
        }

        public int getFieldSize()
        {
            return m;
        }

        public static void checkFieldElements(ECFieldElement ecfieldelement, ECFieldElement ecfieldelement1)
        {
            if(!(ecfieldelement instanceof F2m) || !(ecfieldelement1 instanceof F2m))
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            F2m f2m = (F2m)ecfieldelement;
            F2m f2m1 = (F2m)ecfieldelement1;
            if(f2m.m != f2m1.m || f2m.k1 != f2m1.k1 || f2m.k2 != f2m1.k2 || f2m.k3 != f2m1.k3)
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            if(f2m.representation != f2m1.representation)
                throw new IllegalArgumentException("One of the field elements are not elements has incorrect representation");
            else
                return;
        }

        public ECFieldElement add(ECFieldElement ecfieldelement)
        {
            IntArray intarray = (IntArray)x.clone();
            F2m f2m = (F2m)ecfieldelement;
            intarray.addShifted(f2m.x, 0);
            return new F2m(m, k1, k2, k3, intarray);
        }

        public ECFieldElement subtract(ECFieldElement ecfieldelement)
        {
            return add(ecfieldelement);
        }

        public ECFieldElement multiply(ECFieldElement ecfieldelement)
        {
            F2m f2m = (F2m)ecfieldelement;
            IntArray intarray = x.multiply(f2m.x, m);
            intarray.reduce(m, new int[] {
                k1, k2, k3
            });
            return new F2m(m, k1, k2, k3, intarray);
        }

        public ECFieldElement divide(ECFieldElement ecfieldelement)
        {
            ECFieldElement ecfieldelement1 = ecfieldelement.invert();
            return multiply(ecfieldelement1);
        }

        public ECFieldElement negate()
        {
            return this;
        }

        public ECFieldElement square()
        {
            IntArray intarray = x.square(m);
            intarray.reduce(m, new int[] {
                k1, k2, k3
            });
            return new F2m(m, k1, k2, k3, intarray);
        }

        public ECFieldElement invert()
        {
            IntArray intarray = (IntArray)x.clone();
            IntArray intarray1 = new IntArray(t);
            intarray1.setBit(m);
            intarray1.setBit(0);
            intarray1.setBit(k1);
            if(representation == 3)
            {
                intarray1.setBit(k2);
                intarray1.setBit(k3);
            }
            IntArray intarray2 = new IntArray(t);
            intarray2.setBit(0);
            IntArray intarray3 = new IntArray(t);
            int j;
            IntArray intarray7;
            for(; !intarray.isZero(); intarray2.addShifted(intarray7, j))
            {
                int i = intarray.bitLength() - intarray1.bitLength();
                if(i < 0)
                {
                    IntArray intarray4 = intarray;
                    intarray = intarray1;
                    intarray1 = intarray4;
                    IntArray intarray5 = intarray2;
                    intarray2 = intarray3;
                    intarray3 = intarray5;
                    i = -i;
                }
                j = i >> 5;
                int k = i & 0x1f;
                IntArray intarray6 = intarray1.shiftLeft(k);
                intarray.addShifted(intarray6, j);
                intarray7 = intarray3.shiftLeft(k);
            }

            return new F2m(m, k1, k2, k3, intarray3);
        }

        public ECFieldElement sqrt()
        {
            throw new RuntimeException("Not implemented");
        }

        public int getRepresentation()
        {
            return representation;
        }

        public int getM()
        {
            return m;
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
                return m == f2m.m && k1 == f2m.k1 && k2 == f2m.k2 && k3 == f2m.k3 && representation == f2m.representation && x.equals(f2m.x);
            }
        }

        public int hashCode()
        {
            return x.hashCode() ^ m ^ k1 ^ k2 ^ k3;
        }

        public static final int GNB = 1;
        public static final int TPB = 2;
        public static final int PPB = 3;
        private int representation;
        private int m;
        private int k1;
        private int k2;
        private int k3;
        private IntArray x;
        private int t;

        public F2m(int i, int j, int k, int l, BigInteger biginteger)
        {
            t = i + 31 >> 5;
            x = new IntArray(biginteger, t);
            if(k == 0 && l == 0)
            {
                representation = 2;
            } else
            {
                if(k >= l)
                    throw new IllegalArgumentException("k2 must be smaller than k3");
                if(k <= 0)
                    throw new IllegalArgumentException("k2 must be larger than 0");
                representation = 3;
            }
            if(biginteger.signum() < 0)
            {
                throw new IllegalArgumentException("x value cannot be negative");
            } else
            {
                m = i;
                k1 = j;
                k2 = k;
                k3 = l;
                return;
            }
        }

        public F2m(int i, int j, BigInteger biginteger)
        {
            this(i, j, 0, 0, biginteger);
        }

        private F2m(int i, int j, int k, int l, IntArray intarray)
        {
            t = i + 31 >> 5;
            x = intarray;
            m = i;
            k1 = j;
            k2 = k;
            k3 = l;
            if(k == 0 && l == 0)
                representation = 2;
            else
                representation = 3;
        }
    }

    public static class Fp extends ECFieldElement
    {

        public BigInteger toBigInteger()
        {
            return x;
        }

        public String getFieldName()
        {
            return "Fp";
        }

        public int getFieldSize()
        {
            return q.bitLength();
        }

        public BigInteger getQ()
        {
            return q;
        }

        public ECFieldElement add(ECFieldElement ecfieldelement)
        {
            return new Fp(q, x.add(ecfieldelement.toBigInteger()).mod(q));
        }

        public ECFieldElement subtract(ECFieldElement ecfieldelement)
        {
            return new Fp(q, x.subtract(ecfieldelement.toBigInteger()).mod(q));
        }

        public ECFieldElement multiply(ECFieldElement ecfieldelement)
        {
            return new Fp(q, x.multiply(ecfieldelement.toBigInteger()).mod(q));
        }

        public ECFieldElement divide(ECFieldElement ecfieldelement)
        {
            return new Fp(q, x.multiply(ecfieldelement.toBigInteger().modInverse(q)).mod(q));
        }

        public ECFieldElement negate()
        {
            return new Fp(q, x.negate().mod(q));
        }

        public ECFieldElement square()
        {
            return new Fp(q, x.multiply(x).mod(q));
        }

        public ECFieldElement invert()
        {
            return new Fp(q, x.modInverse(q));
        }

        public ECFieldElement sqrt()
        {
            if(!q.testBit(0))
                throw new RuntimeException("not done yet");
            if(q.testBit(1))
            {
                Fp fp = new Fp(q, x.modPow(q.shiftRight(2).add(ECConstants.ONE), q));
                return fp.square().equals(this) ? fp : null;
            }
            BigInteger biginteger = q.subtract(ECConstants.ONE);
            BigInteger biginteger1 = biginteger.shiftRight(1);
            if(!x.modPow(biginteger1, q).equals(ECConstants.ONE))
                return null;
            BigInteger biginteger2 = biginteger.shiftRight(2);
            BigInteger biginteger3 = biginteger2.shiftLeft(1).add(ECConstants.ONE);
            BigInteger biginteger4 = x;
            BigInteger biginteger5 = biginteger4.shiftLeft(2).mod(q);
            Random random = new Random();
            BigInteger biginteger6;
            do
            {
                BigInteger biginteger8;
                do
                    biginteger8 = new BigInteger(q.bitLength(), random);
                while(biginteger8.compareTo(q) >= 0 || !biginteger8.multiply(biginteger8).subtract(biginteger5).modPow(biginteger1, q).equals(biginteger));
                BigInteger abiginteger[] = lucasSequence(q, biginteger8, biginteger4, biginteger3);
                biginteger6 = abiginteger[0];
                BigInteger biginteger7 = abiginteger[1];
                if(biginteger7.multiply(biginteger7).mod(q).equals(biginteger5))
                {
                    if(biginteger7.testBit(0))
                        biginteger7 = biginteger7.add(q);
                    biginteger7 = biginteger7.shiftRight(1);
                    return new Fp(q, biginteger7);
                }
            } while(biginteger6.equals(ECConstants.ONE) || biginteger6.equals(biginteger));
            return null;
        }

        private static BigInteger[] lucasSequence(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3)
        {
            int i = biginteger3.bitLength();
            int j = biginteger3.getLowestSetBit();
            BigInteger biginteger4 = ECConstants.ONE;
            BigInteger biginteger5 = ECConstants.TWO;
            BigInteger biginteger6 = biginteger1;
            BigInteger biginteger7 = ECConstants.ONE;
            BigInteger biginteger8 = ECConstants.ONE;
            for(int k = i - 1; k >= j + 1; k--)
            {
                biginteger7 = biginteger7.multiply(biginteger8).mod(biginteger);
                if(biginteger3.testBit(k))
                {
                    biginteger8 = biginteger7.multiply(biginteger2).mod(biginteger);
                    biginteger4 = biginteger4.multiply(biginteger6).mod(biginteger);
                    biginteger5 = biginteger6.multiply(biginteger5).subtract(biginteger1.multiply(biginteger7)).mod(biginteger);
                    biginteger6 = biginteger6.multiply(biginteger6).subtract(biginteger8.shiftLeft(1)).mod(biginteger);
                } else
                {
                    biginteger8 = biginteger7;
                    biginteger4 = biginteger4.multiply(biginteger5).subtract(biginteger7).mod(biginteger);
                    biginteger6 = biginteger6.multiply(biginteger5).subtract(biginteger1.multiply(biginteger7)).mod(biginteger);
                    biginteger5 = biginteger5.multiply(biginteger5).subtract(biginteger7.shiftLeft(1)).mod(biginteger);
                }
            }

            biginteger7 = biginteger7.multiply(biginteger8).mod(biginteger);
            biginteger8 = biginteger7.multiply(biginteger2).mod(biginteger);
            biginteger4 = biginteger4.multiply(biginteger5).subtract(biginteger7).mod(biginteger);
            biginteger5 = biginteger6.multiply(biginteger5).subtract(biginteger1.multiply(biginteger7)).mod(biginteger);
            biginteger7 = biginteger7.multiply(biginteger8).mod(biginteger);
            for(int l = 1; l <= j; l++)
            {
                biginteger4 = biginteger4.multiply(biginteger5).mod(biginteger);
                biginteger5 = biginteger5.multiply(biginteger5).subtract(biginteger7.shiftLeft(1)).mod(biginteger);
                biginteger7 = biginteger7.multiply(biginteger7).mod(biginteger);
            }

            return (new BigInteger[] {
                biginteger4, biginteger5
            });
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
                return q.equals(fp.q) && x.equals(fp.x);
            }
        }

        public int hashCode()
        {
            return q.hashCode() ^ x.hashCode();
        }

        BigInteger x;
        BigInteger q;

        public Fp(BigInteger biginteger, BigInteger biginteger1)
        {
            x = biginteger1;
            if(biginteger1.compareTo(biginteger) >= 0)
            {
                throw new IllegalArgumentException("x value too large in field element");
            } else
            {
                q = biginteger;
                return;
            }
        }
    }


    public ECFieldElement()
    {
    }

    public abstract BigInteger toBigInteger();

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract ECFieldElement add(ECFieldElement ecfieldelement);

    public abstract ECFieldElement subtract(ECFieldElement ecfieldelement);

    public abstract ECFieldElement multiply(ECFieldElement ecfieldelement);

    public abstract ECFieldElement divide(ECFieldElement ecfieldelement);

    public abstract ECFieldElement negate();

    public abstract ECFieldElement square();

    public abstract ECFieldElement invert();

    public abstract ECFieldElement sqrt();

    public String toString()
    {
        return toBigInteger().toString(2);
    }
}
