// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1InputStream, Asn1OctetString

/**
 * @deprecated Class ConstructedOctetStream is deprecated
 */

class ConstructedOctetStream extends InputStream
{

    ConstructedOctetStream(InputStream inputstream)
    {
        _first = true;
        _aIn = new Asn1InputStream(inputstream);
    }

    public int read()
        throws IOException
    {
        if(_first)
        {
            Asn1OctetString asn1octetstring = (Asn1OctetString)_aIn.readObject();
            if(asn1octetstring == null)
                return -1;
            _first = false;
            _currentStream = asn1octetstring.getOctetStream();
        } else
        if(_currentStream == null)
            return -1;
        int i = _currentStream.read();
        if(i < 0)
        {
            Asn1OctetString asn1octetstring1 = (Asn1OctetString)_aIn.readObject();
            if(asn1octetstring1 == null)
            {
                _currentStream = null;
                return -1;
            } else
            {
                _currentStream = asn1octetstring1.getOctetStream();
                return _currentStream.read();
            }
        } else
        {
            return i;
        }
    }

    private final Asn1InputStream _aIn;
    private boolean _first;
    private InputStream _currentStream;
}
