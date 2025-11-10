// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            LimitedInputStream

class IndefiniteLengthInputStream extends LimitedInputStream
{

    IndefiniteLengthInputStream(InputStream inputstream)
        throws IOException
    {
        super(inputstream);
        _eofReached = false;
        _eofOn00 = true;
        _b1 = inputstream.read();
        _b2 = inputstream.read();
        _eofReached = _b2 < 0;
    }

    void setEofOn00(boolean flag)
    {
        _eofOn00 = flag;
    }

    boolean checkForEof()
    {
        if(_eofOn00 && _b1 == 0 && _b2 == 0)
        {
            _eofReached = true;
            setParentEofDetect(true);
        }
        return _eofReached;
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        if(_eofOn00 || j < 3)
            return super.read(abyte0, i, j);
        if(_eofReached)
            return -1;
        int k = _in.read(abyte0, i + 2, j - 2);
        if(k < 0)
        {
            _eofReached = true;
            return -1;
        }
        abyte0[i] = (byte)_b1;
        abyte0[i + 1] = (byte)_b2;
        _b1 = _in.read();
        _b2 = _in.read();
        if(_b2 < 0)
            _eofReached = true;
        return k + 2;
    }

    public int read()
        throws IOException
    {
        if(checkForEof())
            return -1;
        int i = _in.read();
        if(i < 0)
        {
            _eofReached = true;
            return -1;
        } else
        {
            int j = _b1;
            _b1 = _b2;
            _b2 = i;
            return j;
        }
    }

    private int _b1;
    private int _b2;
    private boolean _eofReached;
    private boolean _eofOn00;
}
