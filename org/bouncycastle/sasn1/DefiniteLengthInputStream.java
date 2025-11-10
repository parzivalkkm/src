// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            LimitedInputStream

class DefiniteLengthInputStream extends LimitedInputStream
{

    DefiniteLengthInputStream(InputStream inputstream, int i)
    {
        super(inputstream);
        _length = i;
    }

    public int read()
        throws IOException
    {
        if(_length-- > 0)
        {
            return _in.read();
        } else
        {
            setParentEofDetect(true);
            return -1;
        }
    }

    private int _length;
}
