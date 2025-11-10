// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;
import org.bouncycastle.util.Arrays;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECConstants

class IntArray
{

    public IntArray(int i)
    {
        m_ints = new int[i];
    }

    public IntArray(int ai[])
    {
        m_ints = ai;
    }

    public IntArray(BigInteger biginteger)
    {
        this(biginteger, 0);
    }

    public IntArray(BigInteger biginteger, int i)
    {
        if(biginteger.signum() == -1)
            throw new IllegalArgumentException("Only positive Integers allowed");
        if(biginteger.equals(ECConstants.ZERO))
        {
            m_ints = (new int[] {
                0
            });
            return;
        }
        byte abyte0[] = biginteger.toByteArray();
        int j = abyte0.length;
        int k = 0;
        if(abyte0[0] == 0)
        {
            j--;
            k = 1;
        }
        int l = (j + 3) / 4;
        if(l < i)
            m_ints = new int[i];
        else
            m_ints = new int[l];
        int i1 = l - 1;
        int j1 = j % 4 + k;
        int k1 = 0;
        int i2 = k;
        if(k < j1)
        {
            for(; i2 < j1; i2++)
            {
                k1 <<= 8;
                int j2 = abyte0[i2];
                if(j2 < 0)
                    j2 += 256;
                k1 |= j2;
            }

            m_ints[i1--] = k1;
        }
        for(; i1 >= 0; i1--)
        {
            int l1 = 0;
            for(int k2 = 0; k2 < 4; k2++)
            {
                l1 <<= 8;
                int l2 = abyte0[i2++];
                if(l2 < 0)
                    l2 += 256;
                l1 |= l2;
            }

            m_ints[i1] = l1;
        }

    }

    public boolean isZero()
    {
        return m_ints.length == 0 || m_ints[0] == 0 && getUsedLength() == 0;
    }

    public int getUsedLength()
    {
        int i = m_ints.length;
        if(i < 1)
            return 0;
        if(m_ints[0] != 0)
        {
            while(m_ints[--i] == 0) ;
            return i + 1;
        }
        do
            if(m_ints[--i] != 0)
                return i + 1;
        while(i > 0);
        return 0;
    }

    public int bitLength()
    {
        int i = getUsedLength();
        if(i == 0)
            return 0;
        int j = i - 1;
        int k = m_ints[j];
        int l = (j << 5) + 1;
        if((k & 0xffff0000) != 0)
        {
            if((k & 0xff000000) != 0)
            {
                l += 24;
                k >>>= 24;
            } else
            {
                l += 16;
                k >>>= 16;
            }
        } else
        if(k > 255)
        {
            l += 8;
            k >>>= 8;
        }
        for(; k != 1; k >>>= 1)
            l++;

        return l;
    }

    private int[] resizedInts(int i)
    {
        int ai[] = new int[i];
        int j = m_ints.length;
        int k = j >= i ? i : j;
        System.arraycopy(m_ints, 0, ai, 0, k);
        return ai;
    }

    public BigInteger toBigInteger()
    {
        int i = getUsedLength();
        if(i == 0)
            return ECConstants.ZERO;
        int j = m_ints[i - 1];
        byte abyte0[] = new byte[4];
        int k = 0;
        boolean flag = false;
        for(int l = 3; l >= 0; l--)
        {
            byte byte0 = (byte)(j >>> 8 * l);
            if(flag || byte0 != 0)
            {
                flag = true;
                abyte0[k++] = byte0;
            }
        }

        int i1 = 4 * (i - 1) + k;
        byte abyte1[] = new byte[i1];
        for(int j1 = 0; j1 < k; j1++)
            abyte1[j1] = abyte0[j1];

        for(int k1 = i - 2; k1 >= 0; k1--)
        {
            for(int l1 = 3; l1 >= 0; l1--)
                abyte1[k++] = (byte)(m_ints[k1] >>> 8 * l1);

        }

        return new BigInteger(1, abyte1);
    }

    public void shiftLeft()
    {
        int i = getUsedLength();
        if(i == 0)
            return;
        if(m_ints[i - 1] < 0 && ++i > m_ints.length)
            m_ints = resizedInts(m_ints.length + 1);
        boolean flag = false;
        for(int j = 0; j < i; j++)
        {
            boolean flag1 = m_ints[j] < 0;
            m_ints[j] <<= 1;
            if(flag)
                m_ints[j] |= 1;
            flag = flag1;
        }

    }

    public IntArray shiftLeft(int i)
    {
        int j = getUsedLength();
        if(j == 0)
            return this;
        if(i == 0)
            return this;
        if(i > 31)
            throw new IllegalArgumentException("shiftLeft() for max 31 bits , " + i + "bit shift is not possible");
        int ai[] = new int[j + 1];
        int k = 32 - i;
        ai[0] = m_ints[0] << i;
        for(int l = 1; l < j; l++)
            ai[l] = m_ints[l] << i | m_ints[l - 1] >>> k;

        ai[j] = m_ints[j - 1] >>> k;
        return new IntArray(ai);
    }

    public void addShifted(IntArray intarray, int i)
    {
        int j = intarray.getUsedLength();
        int k = j + i;
        if(k > m_ints.length)
            m_ints = resizedInts(k);
        for(int l = 0; l < j; l++)
            m_ints[l + i] ^= intarray.m_ints[l];

    }

    public int getLength()
    {
        return m_ints.length;
    }

    public boolean testBit(int i)
    {
        int j = i >> 5;
        int k = i & 0x1f;
        int l = 1 << k;
        return (m_ints[j] & l) != 0;
    }

    public void flipBit(int i)
    {
        int j = i >> 5;
        int k = i & 0x1f;
        int l = 1 << k;
        m_ints[j] ^= l;
    }

    public void setBit(int i)
    {
        int j = i >> 5;
        int k = i & 0x1f;
        int l = 1 << k;
        m_ints[j] |= l;
    }

    public IntArray multiply(IntArray intarray, int i)
    {
        int j = i + 31 >> 5;
        if(m_ints.length < j)
            m_ints = resizedInts(j);
        IntArray intarray1 = new IntArray(intarray.resizedInts(intarray.getLength() + 1));
        IntArray intarray2 = new IntArray(i + i + 31 >> 5);
        int k = 1;
        for(int l = 0; l < 32; l++)
        {
            for(int i1 = 0; i1 < j; i1++)
                if((m_ints[i1] & k) != 0)
                    intarray2.addShifted(intarray1, i1);

            k <<= 1;
            intarray1.shiftLeft();
        }

        return intarray2;
    }

    public void reduce(int i, int ai[])
    {
        for(int j = (i + i) - 2; j >= i; j--)
        {
            if(!testBit(j))
                continue;
            int k = j - i;
            flipBit(k);
            flipBit(j);
            for(int l = ai.length; --l >= 0;)
                flipBit(ai[l] + k);

        }

        m_ints = resizedInts(i + 31 >> 5);
    }

    public IntArray square(int i)
    {
        int ai[] = {
            0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 
            68, 69, 80, 81, 84, 85
        };
        int j = i + 31 >> 5;
        if(m_ints.length < j)
            m_ints = resizedInts(j);
        IntArray intarray = new IntArray(j + j);
        for(int k = 0; k < j; k++)
        {
            int l = 0;
            for(int i1 = 0; i1 < 4; i1++)
            {
                l >>>= 8;
                int k1 = m_ints[k] >>> i1 * 4 & 0xf;
                int i2 = ai[k1] << 24;
                l |= i2;
            }

            intarray.m_ints[k + k] = l;
            l = 0;
            int j1 = m_ints[k] >>> 16;
            for(int l1 = 0; l1 < 4; l1++)
            {
                l >>>= 8;
                int j2 = j1 >>> l1 * 4 & 0xf;
                int k2 = ai[j2] << 24;
                l |= k2;
            }

            intarray.m_ints[k + k + 1] = l;
        }

        return intarray;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof IntArray))
            return false;
        IntArray intarray = (IntArray)obj;
        int i = getUsedLength();
        if(intarray.getUsedLength() != i)
            return false;
        for(int j = 0; j < i; j++)
            if(m_ints[j] != intarray.m_ints[j])
                return false;

        return true;
    }

    public int hashCode()
    {
        int i = getUsedLength();
        int j = 0;
        for(int k = 0; k < i; k++)
            j ^= m_ints[k];

        return j;
    }

    public Object clone()
    {
        return new IntArray(Arrays.clone(m_ints));
    }

    public String toString()
    {
        int i = getUsedLength();
        if(i == 0)
            return "0";
        StringBuffer stringbuffer = new StringBuffer(Integer.toBinaryString(m_ints[i - 1]));
        for(int j = i - 2; j >= 0; j--)
        {
            String s = Integer.toBinaryString(m_ints[j]);
            for(int k = s.length(); k < 8; k++)
                s = "0" + s;

            stringbuffer.append(s);
        }

        return stringbuffer.toString();
    }

    private int m_ints[];
}
