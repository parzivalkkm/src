// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1OctetStringParser, ASN1ObjectParser

class ConstructedOctetStream extends InputStream
{

    ConstructedOctetStream(ASN1ObjectParser asn1objectparser)
    {
        _first = true;
        _parser = asn1objectparser;
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        if(_currentStream == null)
        {
            if(!_first)
                return -1;
            ASN1OctetStringParser asn1octetstringparser = (ASN1OctetStringParser)_parser.readObject();
            if(asn1octetstringparser == null)
                return -1;
            _first = false;
            _currentStream = asn1octetstringparser.getOctetStream();
        }
        int k = 0;
        do
        {
            int l = _currentStream.read(abyte0, i + k, j - k);
            if(l >= 0)
            {
                k += l;
                if(k == j)
                    return k;
            } else
            {
                ASN1OctetStringParser asn1octetstringparser1 = (ASN1OctetStringParser)_parser.readObject();
                if(asn1octetstringparser1 == null)
                {
                    _currentStream = null;
                    return k >= 1 ? k : -1;
                }
                _currentStream = asn1octetstringparser1.getOctetStream();
            }
        } while(true);
    }

    public int read()
        throws IOException
    {
        if(_currentStream == null)
        {
            if(!_first)
                return -1;
            ASN1OctetStringParser asn1octetstringparser = (ASN1OctetStringParser)_parser.readObject();
            if(asn1octetstringparser == null)
                return -1;
            _first = false;
            _currentStream = asn1octetstringparser.getOctetStream();
        }
        do
        {
            int i = _currentStream.read();
            if(i >= 0)
                return i;
            ASN1OctetStringParser asn1octetstringparser1 = (ASN1OctetStringParser)_parser.readObject();
            if(asn1octetstringparser1 == null)
            {
                _currentStream = null;
                return -1;
            }
            _currentStream = asn1octetstringparser1.getOctetStream();
        } while(true);
    }

    private final ASN1ObjectParser _parser;
    private boolean _first;
    private InputStream _currentStream;
}
