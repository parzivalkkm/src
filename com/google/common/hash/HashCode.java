// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashCode.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.common.primitives.UnsignedInts;
import java.io.Serializable;

public abstract class HashCode
{
    private static final class BytesHashCode extends HashCode
        implements Serializable
    {

        public int bits()
        {
            return bytes.length * 8;
        }

        public byte[] asBytes()
        {
            return (byte[])bytes.clone();
        }

        public int asInt()
        {
            Preconditions.checkState(bytes.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bytes.length);
            return bytes[0] & 0xff | (bytes[1] & 0xff) << 8 | (bytes[2] & 0xff) << 16 | (bytes[3] & 0xff) << 24;
        }

        public long asLong()
        {
            Preconditions.checkState(bytes.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bytes.length);
            return padToLong();
        }

        public long padToLong()
        {
            long retVal = bytes[0] & 0xff;
            for(int i = 1; i < Math.min(bytes.length, 8); i++)
                retVal |= ((long)bytes[i] & 255L) << i * 8;

            return retVal;
        }

        void writeBytesToImpl(byte dest[], int offset, int maxLength)
        {
            System.arraycopy(bytes, 0, dest, offset, maxLength);
        }

        byte[] getBytesInternal()
        {
            return bytes;
        }

        boolean equalsSameBits(HashCode that)
        {
            if(bytes.length != that.getBytesInternal().length)
                return false;
            boolean areEqual = true;
            for(int i = 0; i < bytes.length; i++)
                areEqual &= bytes[i] == that.getBytesInternal()[i];

            return areEqual;
        }

        final byte bytes[];
        private static final long serialVersionUID = 0L;

        BytesHashCode(byte bytes[])
        {
            this.bytes = (byte[])Preconditions.checkNotNull(bytes);
        }
    }

    private static final class LongHashCode extends HashCode
        implements Serializable
    {

        public int bits()
        {
            return 64;
        }

        public byte[] asBytes()
        {
            return (new byte[] {
                (byte)(int)hash, (byte)(int)(hash >> 8), (byte)(int)(hash >> 16), (byte)(int)(hash >> 24), (byte)(int)(hash >> 32), (byte)(int)(hash >> 40), (byte)(int)(hash >> 48), (byte)(int)(hash >> 56)
            });
        }

        public int asInt()
        {
            return (int)hash;
        }

        public long asLong()
        {
            return hash;
        }

        public long padToLong()
        {
            return hash;
        }

        void writeBytesToImpl(byte dest[], int offset, int maxLength)
        {
            for(int i = 0; i < maxLength; i++)
                dest[offset + i] = (byte)(int)(hash >> i * 8);

        }

        boolean equalsSameBits(HashCode that)
        {
            return hash == that.asLong();
        }

        final long hash;
        private static final long serialVersionUID = 0L;

        LongHashCode(long hash)
        {
            this.hash = hash;
        }
    }

    private static final class IntHashCode extends HashCode
        implements Serializable
    {

        public int bits()
        {
            return 32;
        }

        public byte[] asBytes()
        {
            return (new byte[] {
                (byte)hash, (byte)(hash >> 8), (byte)(hash >> 16), (byte)(hash >> 24)
            });
        }

        public int asInt()
        {
            return hash;
        }

        public long asLong()
        {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        public long padToLong()
        {
            return UnsignedInts.toLong(hash);
        }

        void writeBytesToImpl(byte dest[], int offset, int maxLength)
        {
            for(int i = 0; i < maxLength; i++)
                dest[offset + i] = (byte)(hash >> i * 8);

        }

        boolean equalsSameBits(HashCode that)
        {
            return hash == that.asInt();
        }

        final int hash;
        private static final long serialVersionUID = 0L;

        IntHashCode(int hash)
        {
            this.hash = hash;
        }
    }


    HashCode()
    {
    }

    public abstract int bits();

    public abstract int asInt();

    public abstract long asLong();

    public abstract long padToLong();

    public abstract byte[] asBytes();

    public int writeBytesTo(byte dest[], int offset, int maxLength)
    {
        maxLength = Ints.min(new int[] {
            maxLength, bits() / 8
        });
        Preconditions.checkPositionIndexes(offset, offset + maxLength, dest.length);
        writeBytesToImpl(dest, offset, maxLength);
        return maxLength;
    }

    abstract void writeBytesToImpl(byte abyte0[], int i, int j);

    byte[] getBytesInternal()
    {
        return asBytes();
    }

    abstract boolean equalsSameBits(HashCode hashcode);

    public static HashCode fromInt(int hash)
    {
        return new IntHashCode(hash);
    }

    public static HashCode fromLong(long hash)
    {
        return new LongHashCode(hash);
    }

    public static HashCode fromBytes(byte bytes[])
    {
        Preconditions.checkArgument(bytes.length >= 1, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[])bytes.clone());
    }

    static HashCode fromBytesNoCopy(byte bytes[])
    {
        return new BytesHashCode(bytes);
    }

    public static HashCode fromString(String string)
    {
        Preconditions.checkArgument(string.length() >= 2, "input string (%s) must have at least 2 characters", string);
        Preconditions.checkArgument(string.length() % 2 == 0, "input string (%s) must have an even number of characters", string);
        byte bytes[] = new byte[string.length() / 2];
        for(int i = 0; i < string.length(); i += 2)
        {
            int ch1 = decode(string.charAt(i)) << 4;
            int ch2 = decode(string.charAt(i + 1));
            bytes[i / 2] = (byte)(ch1 + ch2);
        }

        return fromBytesNoCopy(bytes);
    }

    private static int decode(char ch)
    {
        if(ch >= '0' && ch <= '9')
            return ch - 48;
        if(ch >= 'a' && ch <= 'f')
            return (ch - 97) + 10;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("Illegal hexadecimal character: ").append(ch).toString());
    }

    public final boolean equals(Object object)
    {
        if(object instanceof HashCode)
        {
            HashCode that = (HashCode)object;
            return bits() == that.bits() && equalsSameBits(that);
        } else
        {
            return false;
        }
    }

    public final int hashCode()
    {
        if(bits() >= 32)
            return asInt();
        byte bytes[] = getBytesInternal();
        int val = bytes[0] & 0xff;
        for(int i = 1; i < bytes.length; i++)
            val |= (bytes[i] & 0xff) << i * 8;

        return val;
    }

    public final String toString()
    {
        byte bytes[] = getBytesInternal();
        StringBuilder sb = new StringBuilder(2 * bytes.length);
        byte abyte0[] = bytes;
        int i = abyte0.length;
        for(int j = 0; j < i; j++)
        {
            byte b = abyte0[j];
            sb.append(hexDigits[b >> 4 & 0xf]).append(hexDigits[b & 0xf]);
        }

        return sb.toString();
    }

    private static final char hexDigits[] = "0123456789abcdef".toCharArray();

}
