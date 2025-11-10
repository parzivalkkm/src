// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            LimitedInputStream

class DefiniteLengthInputStream extends LimitedInputStream
{

    DefiniteLengthInputStream(InputStream inputstream, int i)
    {
        super(inputstream);
        if(i < 0)
        {
            throw new IllegalArgumentException("negative lengths not allowed");
        } else
        {
            _length = i;
            return;
        }
    }

    public int read()
        throws IOException
    {
        if(_length > 0)
        {
            int i = _in.read();
            if(i < 0)
            {
                throw new EOFException();
            } else
            {
                _length--;
                return i;
            }
        } else
        {
            setParentEofDetect(true);
            return -1;
        }
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        if(_length > 0)
        {
            int k = Math.min(j, _length);
            int l = _in.read(abyte0, i, k);
            if(l < 0)
            {
                throw new EOFException();
            } else
            {
                _length -= l;
                return l;
            }
        } else
        {
            setParentEofDetect(true);
            return -1;
        }
    }

    byte[] toByteArray()
        throws IOException
    {
        byte abyte0[] = new byte[_length];
        if(_length > 0)
        {
            int i = 0;
            do
            {
                int j = _in.read(abyte0, i, _length - i);
                if(j < 0)
                    throw new EOFException();
                i += j;
            } while(i < _length);
            _length = 0;
        }
        setParentEofDetect(true);
        return abyte0;
    }

    private int _length;
}
