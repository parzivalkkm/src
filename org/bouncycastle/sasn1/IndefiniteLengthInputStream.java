// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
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

    void checkForEof()
        throws IOException
    {
        if(_eofOn00 && _b1 == 0 && _b2 == 0)
        {
            _eofReached = true;
            setParentEofDetect(true);
        }
    }

    public int read()
        throws IOException
    {
        checkForEof();
        if(_eofReached)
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
