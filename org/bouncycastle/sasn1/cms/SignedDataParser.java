// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1.cms;

import java.io.IOException;
import org.bouncycastle.sasn1.*;

// Referenced classes of package org.bouncycastle.sasn1.cms:
//            ContentInfoParser

/**
 * @deprecated Class SignedDataParser is deprecated
 */

public class SignedDataParser
{

    public SignedDataParser(Asn1Sequence asn1sequence)
        throws IOException
    {
        _seq = asn1sequence;
        _version = (Asn1Integer)asn1sequence.readObject();
    }

    public Asn1Integer getVersion()
    {
        return _version;
    }

    public Asn1Set getDigestAlgorithms()
        throws IOException
    {
        return (Asn1Set)_seq.readObject();
    }

    public ContentInfoParser getEncapContentInfo()
        throws IOException
    {
        return new ContentInfoParser((Asn1Sequence)_seq.readObject());
    }

    public Asn1Set getCertificates()
        throws IOException
    {
        _certsCalled = true;
        _nextObject = _seq.readObject();
        if((_nextObject instanceof Asn1TaggedObject) && ((Asn1TaggedObject)_nextObject).getTagNumber() == 0)
        {
            Asn1Set asn1set = (Asn1Set)((Asn1TaggedObject)_nextObject).getObject(17, false);
            _nextObject = null;
            return asn1set;
        } else
        {
            return null;
        }
    }

    public Asn1Set getCrls()
        throws IOException
    {
        if(!_certsCalled)
            throw new IOException("getCerts() has not been called.");
        _crlsCalled = true;
        if(_nextObject == null)
            _nextObject = _seq.readObject();
        if((_nextObject instanceof Asn1TaggedObject) && ((Asn1TaggedObject)_nextObject).getTagNumber() == 1)
        {
            Asn1Set asn1set = (Asn1Set)((Asn1TaggedObject)_nextObject).getObject(17, false);
            _nextObject = null;
            return asn1set;
        } else
        {
            return null;
        }
    }

    public Asn1Set getSignerInfos()
        throws IOException
    {
        if(!_certsCalled || !_crlsCalled)
            throw new IOException("getCerts() and/or getCrls() has not been called.");
        if(_nextObject == null)
            _nextObject = _seq.readObject();
        return (Asn1Set)_nextObject;
    }

    private Asn1Sequence _seq;
    private Asn1Integer _version;
    private Asn1Object _nextObject;
    private boolean _certsCalled;
    private boolean _crlsCalled;
}
