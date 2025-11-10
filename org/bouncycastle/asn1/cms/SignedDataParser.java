// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.io.IOException;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            ContentInfoParser

public class SignedDataParser
{

    public static SignedDataParser getInstance(Object obj)
        throws IOException
    {
        if(obj instanceof ASN1Sequence)
            return new SignedDataParser(((ASN1Sequence)obj).parser());
        if(obj instanceof ASN1SequenceParser)
            return new SignedDataParser((ASN1SequenceParser)obj);
        else
            throw new IOException("unknown object encountered: " + obj.getClass().getName());
    }

    private SignedDataParser(ASN1SequenceParser asn1sequenceparser)
        throws IOException
    {
        _seq = asn1sequenceparser;
        _version = (DERInteger)asn1sequenceparser.readObject();
    }

    public DERInteger getVersion()
    {
        return _version;
    }

    public ASN1SetParser getDigestAlgorithms()
        throws IOException
    {
        org.bouncycastle.asn1.DEREncodable derencodable = _seq.readObject();
        if(derencodable instanceof ASN1Set)
            return ((ASN1Set)derencodable).parser();
        else
            return (ASN1SetParser)derencodable;
    }

    public ContentInfoParser getEncapContentInfo()
        throws IOException
    {
        return new ContentInfoParser((ASN1SequenceParser)_seq.readObject());
    }

    public ASN1SetParser getCertificates()
        throws IOException
    {
        _certsCalled = true;
        _nextObject = _seq.readObject();
        if((_nextObject instanceof ASN1TaggedObjectParser) && ((ASN1TaggedObjectParser)_nextObject).getTagNo() == 0)
        {
            ASN1SetParser asn1setparser = (ASN1SetParser)((ASN1TaggedObjectParser)_nextObject).getObjectParser(17, false);
            _nextObject = null;
            return asn1setparser;
        } else
        {
            return null;
        }
    }

    public ASN1SetParser getCrls()
        throws IOException
    {
        if(!_certsCalled)
            throw new IOException("getCerts() has not been called.");
        _crlsCalled = true;
        if(_nextObject == null)
            _nextObject = _seq.readObject();
        if((_nextObject instanceof ASN1TaggedObjectParser) && ((ASN1TaggedObjectParser)_nextObject).getTagNo() == 1)
        {
            ASN1SetParser asn1setparser = (ASN1SetParser)((ASN1TaggedObjectParser)_nextObject).getObjectParser(17, false);
            _nextObject = null;
            return asn1setparser;
        } else
        {
            return null;
        }
    }

    public ASN1SetParser getSignerInfos()
        throws IOException
    {
        if(!_certsCalled || !_crlsCalled)
            throw new IOException("getCerts() and/or getCrls() has not been called.");
        if(_nextObject == null)
            _nextObject = _seq.readObject();
        return (ASN1SetParser)_nextObject;
    }

    private ASN1SequenceParser _seq;
    private DERInteger _version;
    private Object _nextObject;
    private boolean _certsCalled;
    private boolean _crlsCalled;
}
