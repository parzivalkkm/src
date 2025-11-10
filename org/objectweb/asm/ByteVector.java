// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteVector.java

package org.objectweb.asm;


public class ByteVector
{

    public ByteVector()
    {
        data = new byte[64];
    }

    public ByteVector(int initialCapacity)
    {
        data = new byte[initialCapacity];
    }

    ByteVector(byte data[])
    {
        this.data = data;
        length = data.length;
    }

    public int size()
    {
        return length;
    }

    public ByteVector putByte(int byteValue)
    {
        int currentLength = length;
        if(currentLength + 1 > data.length)
            enlarge(1);
        data[currentLength++] = (byte)byteValue;
        length = currentLength;
        return this;
    }

    final ByteVector put11(int byteValue1, int byteValue2)
    {
        int currentLength = length;
        if(currentLength + 2 > data.length)
            enlarge(2);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)byteValue1;
        currentData[currentLength++] = (byte)byteValue2;
        length = currentLength;
        return this;
    }

    public ByteVector putShort(int shortValue)
    {
        int currentLength = length;
        if(currentLength + 2 > data.length)
            enlarge(2);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)(shortValue >>> 8);
        currentData[currentLength++] = (byte)shortValue;
        length = currentLength;
        return this;
    }

    final ByteVector put12(int byteValue, int shortValue)
    {
        int currentLength = length;
        if(currentLength + 3 > data.length)
            enlarge(3);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)byteValue;
        currentData[currentLength++] = (byte)(shortValue >>> 8);
        currentData[currentLength++] = (byte)shortValue;
        length = currentLength;
        return this;
    }

    final ByteVector put112(int byteValue1, int byteValue2, int shortValue)
    {
        int currentLength = length;
        if(currentLength + 4 > data.length)
            enlarge(4);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)byteValue1;
        currentData[currentLength++] = (byte)byteValue2;
        currentData[currentLength++] = (byte)(shortValue >>> 8);
        currentData[currentLength++] = (byte)shortValue;
        length = currentLength;
        return this;
    }

    public ByteVector putInt(int intValue)
    {
        int currentLength = length;
        if(currentLength + 4 > data.length)
            enlarge(4);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)(intValue >>> 24);
        currentData[currentLength++] = (byte)(intValue >>> 16);
        currentData[currentLength++] = (byte)(intValue >>> 8);
        currentData[currentLength++] = (byte)intValue;
        length = currentLength;
        return this;
    }

    final ByteVector put122(int byteValue, int shortValue1, int shortValue2)
    {
        int currentLength = length;
        if(currentLength + 5 > data.length)
            enlarge(5);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)byteValue;
        currentData[currentLength++] = (byte)(shortValue1 >>> 8);
        currentData[currentLength++] = (byte)shortValue1;
        currentData[currentLength++] = (byte)(shortValue2 >>> 8);
        currentData[currentLength++] = (byte)shortValue2;
        length = currentLength;
        return this;
    }

    public ByteVector putLong(long longValue)
    {
        int currentLength = length;
        if(currentLength + 8 > data.length)
            enlarge(8);
        byte currentData[] = data;
        int intValue = (int)(longValue >>> 32);
        currentData[currentLength++] = (byte)(intValue >>> 24);
        currentData[currentLength++] = (byte)(intValue >>> 16);
        currentData[currentLength++] = (byte)(intValue >>> 8);
        currentData[currentLength++] = (byte)intValue;
        intValue = (int)longValue;
        currentData[currentLength++] = (byte)(intValue >>> 24);
        currentData[currentLength++] = (byte)(intValue >>> 16);
        currentData[currentLength++] = (byte)(intValue >>> 8);
        currentData[currentLength++] = (byte)intValue;
        length = currentLength;
        return this;
    }

    public ByteVector putUTF8(String stringValue)
    {
        int charLength = stringValue.length();
        if(charLength > 65535)
            throw new IllegalArgumentException("UTF8 string too large");
        int currentLength = length;
        if(currentLength + 2 + charLength > data.length)
            enlarge(2 + charLength);
        byte currentData[] = data;
        currentData[currentLength++] = (byte)(charLength >>> 8);
        currentData[currentLength++] = (byte)charLength;
        for(int i = 0; i < charLength; i++)
        {
            char charValue = stringValue.charAt(i);
            if(charValue >= '\001' && charValue <= '\177')
            {
                currentData[currentLength++] = (byte)charValue;
            } else
            {
                length = currentLength;
                return encodeUtf8(stringValue, i, 65535);
            }
        }

        length = currentLength;
        return this;
    }

    final ByteVector encodeUtf8(String stringValue, int offset, int maxByteLength)
    {
        int charLength = stringValue.length();
        int byteLength = offset;
        for(int i = offset; i < charLength; i++)
        {
            char charValue = stringValue.charAt(i);
            if(charValue >= '\001' && charValue <= '\177')
            {
                byteLength++;
                continue;
            }
            if(charValue <= '\u07FF')
                byteLength += 2;
            else
                byteLength += 3;
        }

        if(byteLength > maxByteLength)
            throw new IllegalArgumentException("UTF8 string too large");
        int byteLengthOffset = length - offset - 2;
        if(byteLengthOffset >= 0)
        {
            data[byteLengthOffset] = (byte)(byteLength >>> 8);
            data[byteLengthOffset + 1] = (byte)byteLength;
        }
        if((length + byteLength) - offset > data.length)
            enlarge(byteLength - offset);
        int currentLength = length;
        for(int i = offset; i < charLength; i++)
        {
            char charValue = stringValue.charAt(i);
            if(charValue >= '\001' && charValue <= '\177')
            {
                data[currentLength++] = (byte)charValue;
                continue;
            }
            if(charValue <= '\u07FF')
            {
                data[currentLength++] = (byte)(0xc0 | charValue >> 6 & 0x1f);
                data[currentLength++] = (byte)(0x80 | charValue & 0x3f);
            } else
            {
                data[currentLength++] = (byte)(0xe0 | charValue >> 12 & 0xf);
                data[currentLength++] = (byte)(0x80 | charValue >> 6 & 0x3f);
                data[currentLength++] = (byte)(0x80 | charValue & 0x3f);
            }
        }

        length = currentLength;
        return this;
    }

    public ByteVector putByteArray(byte byteArrayValue[], int byteOffset, int byteLength)
    {
        if(length + byteLength > data.length)
            enlarge(byteLength);
        if(byteArrayValue != null)
            System.arraycopy(byteArrayValue, byteOffset, data, length, byteLength);
        length += byteLength;
        return this;
    }

    private void enlarge(int size)
    {
        if(length > data.length)
        {
            throw new AssertionError("Internal error");
        } else
        {
            int doubleCapacity = 2 * data.length;
            int minimalCapacity = length + size;
            byte newData[] = new byte[doubleCapacity <= minimalCapacity ? minimalCapacity : doubleCapacity];
            System.arraycopy(data, 0, newData, 0, length);
            data = newData;
            return;
        }
    }

    byte data[];
    int length;
}
