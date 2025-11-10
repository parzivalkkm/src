// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitVector.java

package soot.util;


// Referenced classes of package soot.util:
//            BitSetIterator

public class BitVector
{

    public BitVector()
    {
        this(64);
    }

    public BitVector(BitVector other)
    {
        long otherBits[] = other.bits;
        bits = new long[otherBits.length];
        System.arraycopy(otherBits, 0, bits, 0, otherBits.length);
    }

    public BitVector(int numBits)
    {
        int lastIndex = indexOf(numBits - 1);
        bits = new long[lastIndex + 1];
    }

    private int indexOf(int bit)
    {
        return bit >> 6;
    }

    private long mask(int bit)
    {
        return 1L << (bit & 0x3f);
    }

    public void and(BitVector other)
    {
        if(this == other)
            return;
        long otherBits[] = other.bits;
        int numToAnd = otherBits.length;
        if(bits.length < numToAnd)
            numToAnd = bits.length;
        int i;
        for(i = 0; i < numToAnd; i++)
            bits[i] = bits[i] & otherBits[i];

        for(; i < bits.length; i++)
            bits[i] = 0L;

    }

    public void andNot(BitVector other)
    {
        long otherBits[] = other.bits;
        int numToAnd = otherBits.length;
        if(bits.length < numToAnd)
            numToAnd = bits.length;
        for(int i = 0; i < numToAnd; i++)
            bits[i] = bits[i] & ~otherBits[i];

    }

    public void clear(int bit)
    {
        if(indexOf(bit) < bits.length)
            bits[indexOf(bit)] &= ~mask(bit);
    }

    public Object clone()
    {
        try
        {
            BitVector ret = (BitVector)super.clone();
            System.arraycopy(bits, 0, ret.bits, 0, ret.bits.length);
            return ret;
        }
        catch(CloneNotSupportedException e)
        {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object o)
    {
        if(!(o instanceof BitVector))
            return false;
        long otherBits[] = ((BitVector)o).bits;
        long longer[] = otherBits;
        int min = bits.length;
        if(otherBits.length < min)
        {
            min = otherBits.length;
            longer = bits;
        }
        int i;
        for(i = 0; i < min; i++)
            if(bits[i] != otherBits[i])
                return false;

        for(; i < longer.length; i++)
            if(longer[i] != 0L)
                return false;

        return true;
    }

    public boolean get(int bit)
    {
        if(indexOf(bit) >= bits.length)
            return false;
        else
            return (bits[indexOf(bit)] & mask(bit)) != 0L;
    }

    public int hashCode()
    {
        long ret = 0L;
        long al[] = bits;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            long element = al[j];
            ret ^= element;
        }

        return (int)(ret >> 32 ^ ret);
    }

    public int length()
    {
        int i;
        for(i = bits.length - 1; i >= 0 && bits[i] == 0L; i--);
        if(i < 0)
            return 0;
        long j = bits[i];
        i = ++i << 6;
        for(long k = 0x8000000000000000L; (k & j) == 0L;)
        {
            k >>= 1;
            i--;
        }

        return i;
    }

    public void copyFrom(BitVector other)
    {
        if(this == other)
            return;
        long otherBits[] = other.bits;
        int j;
        for(j = otherBits.length - 1; j >= 0 && otherBits[j] == 0L; j--);
        expand(j << 6);
        int i = j + 1;
        for(; j >= 0; j--)
            bits[j] = otherBits[j];

        for(; i < bits.length; i++)
            bits[i] = 0L;

    }

    public void or(BitVector other)
    {
        if(this == other)
            return;
        long otherBits[] = other.bits;
        int j;
        for(j = otherBits.length - 1; j >= 0 && otherBits[j] == 0L; j--);
        expand(j << 6);
        for(; j >= 0; j--)
            bits[j] |= otherBits[j];

    }

    public int cardinality()
    {
        int c = 0;
        long al[] = bits;
        int i = al.length;
        for(int j = 0; j < i; j++)
        {
            for(long v = al[j]; v != 0L;)
            {
                v &= v - 1L;
                c++;
            }

        }

        return c;
    }

    public boolean intersects(BitVector other)
    {
        long otherBits[] = other.bits;
        int numToCheck = otherBits.length;
        if(bits.length < numToCheck)
            numToCheck = bits.length;
        for(int i = 0; i < numToCheck; i++)
            if((bits[i] & otherBits[i]) != 0L)
                return true;

        return false;
    }

    private void expand(int bit)
    {
        int n = indexOf(bit) + 1;
        if(n <= bits.length)
            return;
        if(bits.length * 2 > n)
            n = bits.length * 2;
        long newBits[] = new long[n];
        System.arraycopy(bits, 0, newBits, 0, bits.length);
        bits = newBits;
    }

    public void xor(BitVector other)
    {
        if(this == other)
            return;
        long otherBits[] = other.bits;
        int j;
        for(j = otherBits.length - 1; j >= 0 && otherBits[j] == 0L; j--);
        expand(j << 6);
        for(; j >= 0; j--)
            bits[j] ^= otherBits[j];

    }

    public boolean set(int bit)
    {
        expand(bit);
        boolean ret = !get(bit);
        bits[indexOf(bit)] |= mask(bit);
        return ret;
    }

    public int size()
    {
        return bits.length << 6;
    }

    public String toString()
    {
        StringBuilder ret = new StringBuilder();
        ret.append('{');
        boolean start = true;
        int bit;
        for(BitSetIterator it = new BitSetIterator(bits); it.hasNext(); ret.append(bit))
        {
            bit = it.next();
            if(start)
                start = false;
            else
                ret.append(", ");
        }

        ret.append('}');
        return ret.toString();
    }

    public boolean orAndAndNot(BitVector orset, BitVector andset, BitVector andnotset)
    {
        long a[] = bits;
        int al = a.length;
        long b[];
        int bl;
        if(orset == null)
        {
            b = null;
            bl = 0;
        } else
        {
            b = orset.bits;
            bl = b.length;
        }
        long c[];
        int cl;
        if(andset == null)
        {
            c = null;
            cl = 0;
        } else
        {
            c = andset.bits;
            cl = c.length;
        }
        long d[];
        int dl;
        if(andnotset == null)
        {
            d = null;
            dl = 0;
        } else
        {
            d = andnotset.bits;
            dl = d.length;
        }
        long e[];
        if(al < bl)
        {
            e = new long[bl];
            System.arraycopy(a, 0, e, 0, al);
            bits = e;
        } else
        {
            e = a;
        }
        boolean ret = false;
        if(c == null)
        {
            if(dl <= bl)
            {
                int i;
                for(i = 0; i < dl; i++)
                {
                    long l = b[i] & ~d[i];
                    if((l & ~e[i]) != 0L)
                        ret = true;
                    e[i] |= l;
                }

                for(; i < bl; i++)
                {
                    long l = b[i];
                    if((l & ~e[i]) != 0L)
                        ret = true;
                    e[i] |= l;
                }

            } else
            {
                for(int i = 0; i < bl; i++)
                {
                    long l = b[i] & ~d[i];
                    if((l & ~e[i]) != 0L)
                        ret = true;
                    e[i] |= l;
                }

            }
        } else
        if(bl <= cl && bl <= dl)
        {
            for(int i = 0; i < bl; i++)
            {
                long l = b[i] & c[i] & ~d[i];
                if((l & ~e[i]) != 0L)
                    ret = true;
                e[i] |= l;
            }

        } else
        if(cl <= bl && cl <= dl)
        {
            for(int i = 0; i < cl; i++)
            {
                long l = b[i] & c[i] & ~d[i];
                if((l & ~e[i]) != 0L)
                    ret = true;
                e[i] |= l;
            }

        } else
        {
            int i;
            for(i = 0; i < dl; i++)
            {
                long l = b[i] & c[i] & ~d[i];
                if((l & ~e[i]) != 0L)
                    ret = true;
                e[i] |= l;
            }

            for(int shorter = bl >= cl ? cl : bl; i < shorter; i++)
            {
                long l = b[i] & c[i];
                if((l & ~e[i]) != 0L)
                    ret = true;
                e[i] |= l;
            }

        }
        return ret;
    }

    public static BitVector and(BitVector set1, BitVector set2)
    {
        int min = set1.size();
        int max = set2.size();
        if(min > max)
            min = max;
        BitVector ret = new BitVector(min);
        long retbits[] = ret.bits;
        long bits1[] = set1.bits;
        long bits2[] = set2.bits;
        min >>= 6;
        for(int i = 0; i < min; i++)
            retbits[i] = bits1[i] & bits2[i];

        return ret;
    }

    public static BitVector or(BitVector set1, BitVector set2)
    {
        int min = set1.size();
        int max = set2.size();
        if(min > max)
        {
            min = max;
            max = set1.size();
        }
        BitVector ret = new BitVector(max);
        long retbits[] = ret.bits;
        long bits1[] = set1.bits;
        long bits2[] = set2.bits;
        min >>= 6;
        max >>= 6;
        for(int i = 0; i < min; i++)
            retbits[i] = bits1[i] | bits2[i];

        if(bits1.length == min)
            System.arraycopy(bits2, min, retbits, min, max - min);
        else
            System.arraycopy(bits1, min, retbits, min, max - min);
        return ret;
    }

    public BitSetIterator iterator()
    {
        return new BitSetIterator(bits);
    }

    private long bits[];
}
