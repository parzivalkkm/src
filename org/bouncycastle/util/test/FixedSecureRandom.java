// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util.test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;

public class FixedSecureRandom extends SecureRandom
{

    public FixedSecureRandom(byte abyte0[])
    {
        this(false, new byte[][] {
            abyte0
        });
    }

    public FixedSecureRandom(byte abyte0[][])
    {
        this(false, abyte0);
    }

    public FixedSecureRandom(boolean flag, byte abyte0[])
    {
        this(flag, new byte[][] {
            abyte0
        });
    }

    public FixedSecureRandom(boolean flag, byte abyte0[][])
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        for(int i = 0; i != abyte0.length; i++)
            try
            {
                bytearrayoutputstream.write(abyte0[i]);
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("can't save value array.");
            }

        _data = bytearrayoutputstream.toByteArray();
        if(flag)
            _intPad = _data.length % 4;
    }

    public void nextBytes(byte abyte0[])
    {
        System.arraycopy(_data, _index, abyte0, 0, abyte0.length);
        _index += abyte0.length;
    }

    public int nextInt()
    {
        int i = 0;
        i |= nextValue() << 24;
        i |= nextValue() << 16;
        if(_intPad == 2)
            _intPad--;
        else
            i |= nextValue() << 8;
        if(_intPad == 1)
            _intPad--;
        else
            i |= nextValue();
        return i;
    }

    public long nextLong()
    {
        long l = 0L;
        l |= (long)nextValue() << 56;
        l |= (long)nextValue() << 48;
        l |= (long)nextValue() << 40;
        l |= (long)nextValue() << 32;
        l |= (long)nextValue() << 24;
        l |= (long)nextValue() << 16;
        l |= (long)nextValue() << 8;
        l |= nextValue();
        return l;
    }

    public boolean isExhausted()
    {
        return _index == _data.length;
    }

    private int nextValue()
    {
        return _data[_index++] & 0xff;
    }

    private byte _data[];
    private int _index;
    private int _intPad;
}
