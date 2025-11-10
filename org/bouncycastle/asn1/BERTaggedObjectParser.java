// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            IndefiniteLengthInputStream, ASN1StreamParser, BERSetParser, ASN1ObjectParser, 
//            DERSet, BERSequenceParser, DERSequence, BEROctetStringParser, 
//            DEROctetString, DefiniteLengthInputStream, ASN1EncodableVector, BERTaggedObject, 
//            BERSequence, DERTaggedObject, ASN1TaggedObjectParser, DEREncodable, 
//            DERObject

public class BERTaggedObjectParser
    implements ASN1TaggedObjectParser
{

    protected BERTaggedObjectParser(int i, int j, InputStream inputstream)
    {
        _baseTag = i;
        _tagNumber = j;
        _contentStream = inputstream;
        _indefiniteLength = inputstream instanceof IndefiniteLengthInputStream;
    }

    public boolean isConstructed()
    {
        return (_baseTag & 0x20) != 0;
    }

    public int getTagNo()
    {
        return _tagNumber;
    }

    public DEREncodable getObjectParser(int i, boolean flag)
        throws IOException
    {
        if(flag)
            return (new ASN1StreamParser(_contentStream)).readObject();
        switch(i)
        {
        case 17: // '\021'
            if(_indefiniteLength)
                return new BERSetParser(new ASN1ObjectParser(_baseTag, _tagNumber, _contentStream));
            else
                return (new DERSet(loadVector(_contentStream))).parser();

        case 16: // '\020'
            if(_indefiniteLength)
                return new BERSequenceParser(new ASN1ObjectParser(_baseTag, _tagNumber, _contentStream));
            else
                return (new DERSequence(loadVector(_contentStream))).parser();

        case 4: // '\004'
            if(_indefiniteLength || isConstructed())
                return new BEROctetStringParser(new ASN1ObjectParser(_baseTag, _tagNumber, _contentStream));
            else
                return (new DEROctetString(((DefiniteLengthInputStream)_contentStream).toByteArray())).parser();
        }
        throw new RuntimeException("implicit tagging not implemented");
    }

    private ASN1EncodableVector loadVector(InputStream inputstream)
        throws IOException
    {
        ASN1StreamParser asn1streamparser = new ASN1StreamParser(inputstream);
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(DEREncodable derencodable = asn1streamparser.readObject(); derencodable != null; derencodable = asn1streamparser.readObject())
            asn1encodablevector.add(derencodable.getDERObject());

        return asn1encodablevector;
    }

    private ASN1EncodableVector rLoadVector(InputStream inputstream)
    {
        return loadVector(inputstream);
        IOException ioexception;
        ioexception;
        throw new IllegalStateException(ioexception.getMessage());
    }

    public DERObject getDERObject()
    {
        if(_indefiniteLength)
        {
            ASN1EncodableVector asn1encodablevector = rLoadVector(_contentStream);
            if(asn1encodablevector.size() > 1)
                return new BERTaggedObject(false, _tagNumber, new BERSequence(asn1encodablevector));
            if(asn1encodablevector.size() == 1)
                return new BERTaggedObject(true, _tagNumber, asn1encodablevector.get(0));
            else
                return new BERTaggedObject(false, _tagNumber, new BERSequence());
        }
        if(isConstructed())
        {
            ASN1EncodableVector asn1encodablevector1 = rLoadVector(_contentStream);
            if(asn1encodablevector1.size() == 1)
                return new DERTaggedObject(true, _tagNumber, asn1encodablevector1.get(0));
            else
                return new DERTaggedObject(false, _tagNumber, new DERSequence(asn1encodablevector1));
        }
        return new DERTaggedObject(false, _tagNumber, new DEROctetString(((DefiniteLengthInputStream)_contentStream).toByteArray()));
        IOException ioexception;
        ioexception;
        throw new IllegalStateException(ioexception.getMessage());
    }

    private int _baseTag;
    private int _tagNumber;
    private InputStream _contentStream;
    private boolean _indefiniteLength;
}
