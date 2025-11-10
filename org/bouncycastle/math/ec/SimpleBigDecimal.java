// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECConstants

class SimpleBigDecimal
{

    public static SimpleBigDecimal getInstance(BigInteger biginteger, int i)
    {
        return new SimpleBigDecimal(biginteger.shiftLeft(i), i);
    }

    public SimpleBigDecimal(BigInteger biginteger, int i)
    {
        if(i < 0)
        {
            throw new IllegalArgumentException("scale may not be negative");
        } else
        {
            bigInt = biginteger;
            scale = i;
            return;
        }
    }

    private SimpleBigDecimal(SimpleBigDecimal simplebigdecimal)
    {
        bigInt = simplebigdecimal.bigInt;
        scale = simplebigdecimal.scale;
    }

    private void checkScale(SimpleBigDecimal simplebigdecimal)
    {
        if(scale != simplebigdecimal.scale)
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        else
            return;
    }

    public SimpleBigDecimal adjustScale(int i)
    {
        if(i < 0)
            throw new IllegalArgumentException("scale may not be negative");
        if(i == scale)
            return new SimpleBigDecimal(this);
        else
            return new SimpleBigDecimal(bigInt.shiftLeft(i - scale), i);
    }

    public SimpleBigDecimal add(SimpleBigDecimal simplebigdecimal)
    {
        checkScale(simplebigdecimal);
        return new SimpleBigDecimal(bigInt.add(simplebigdecimal.bigInt), scale);
    }

    public SimpleBigDecimal add(BigInteger biginteger)
    {
        return new SimpleBigDecimal(bigInt.add(biginteger.shiftLeft(scale)), scale);
    }

    public SimpleBigDecimal negate()
    {
        return new SimpleBigDecimal(bigInt.negate(), scale);
    }

    public SimpleBigDecimal subtract(SimpleBigDecimal simplebigdecimal)
    {
        return add(simplebigdecimal.negate());
    }

    public SimpleBigDecimal subtract(BigInteger biginteger)
    {
        return new SimpleBigDecimal(bigInt.subtract(biginteger.shiftLeft(scale)), scale);
    }

    public SimpleBigDecimal multiply(SimpleBigDecimal simplebigdecimal)
    {
        checkScale(simplebigdecimal);
        return new SimpleBigDecimal(bigInt.multiply(simplebigdecimal.bigInt), scale + scale);
    }

    public SimpleBigDecimal multiply(BigInteger biginteger)
    {
        return new SimpleBigDecimal(bigInt.multiply(biginteger), scale);
    }

    public SimpleBigDecimal divide(SimpleBigDecimal simplebigdecimal)
    {
        checkScale(simplebigdecimal);
        BigInteger biginteger = bigInt.shiftLeft(scale);
        return new SimpleBigDecimal(biginteger.divide(simplebigdecimal.bigInt), scale);
    }

    public SimpleBigDecimal divide(BigInteger biginteger)
    {
        return new SimpleBigDecimal(bigInt.divide(biginteger), scale);
    }

    public SimpleBigDecimal shiftLeft(int i)
    {
        return new SimpleBigDecimal(bigInt.shiftLeft(i), scale);
    }

    public int compareTo(SimpleBigDecimal simplebigdecimal)
    {
        checkScale(simplebigdecimal);
        return bigInt.compareTo(simplebigdecimal.bigInt);
    }

    public int compareTo(BigInteger biginteger)
    {
        return bigInt.compareTo(biginteger.shiftLeft(scale));
    }

    public BigInteger floor()
    {
        return bigInt.shiftRight(scale);
    }

    public BigInteger round()
    {
        SimpleBigDecimal simplebigdecimal = new SimpleBigDecimal(ECConstants.ONE, 1);
        return add(simplebigdecimal.adjustScale(scale)).floor();
    }

    public int intValue()
    {
        return floor().intValue();
    }

    public long longValue()
    {
        return floor().longValue();
    }

    public double doubleValue()
    {
        return Double.valueOf(toString()).doubleValue();
    }

    public float floatValue()
    {
        return Float.valueOf(toString()).floatValue();
    }

    public int getScale()
    {
        return scale;
    }

    public String toString()
    {
        if(scale == 0)
            return bigInt.toString();
        BigInteger biginteger = floor();
        BigInteger biginteger1 = bigInt.subtract(biginteger.shiftLeft(scale));
        if(bigInt.signum() == -1)
            biginteger1 = ECConstants.ONE.shiftLeft(scale).subtract(biginteger1);
        if(biginteger.signum() == -1 && !biginteger1.equals(ECConstants.ZERO))
            biginteger = biginteger.add(ECConstants.ONE);
        String s = biginteger.toString();
        char ac[] = new char[scale];
        String s1 = biginteger1.toString(2);
        int i = s1.length();
        int j = scale - i;
        for(int k = 0; k < j; k++)
            ac[k] = '0';

        for(int l = 0; l < i; l++)
            ac[j + l] = s1.charAt(l);

        String s2 = new String(ac);
        StringBuffer stringbuffer = new StringBuffer(s);
        stringbuffer.append(".");
        stringbuffer.append(s2);
        return stringbuffer.toString();
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof SimpleBigDecimal))
        {
            return false;
        } else
        {
            SimpleBigDecimal simplebigdecimal = (SimpleBigDecimal)obj;
            return bigInt.equals(simplebigdecimal.bigInt) && scale == simplebigdecimal.scale;
        }
    }

    public int hashCode()
    {
        return bigInt.hashCode() ^ scale;
    }

    private static final long serialVersionUID = 1L;
    private final BigInteger bigInt;
    private final int scale;
}
