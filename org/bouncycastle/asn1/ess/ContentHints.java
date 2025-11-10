// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;

public class ContentHints extends ASN1Encodable
{

    public static ContentHints getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ContentHints))
            return (ContentHints)obj;
        if(obj instanceof ASN1Sequence)
            return new ContentHints((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'ContentHints' factory : " + obj.getClass().getName() + ".");
    }

    private ContentHints(ASN1Sequence asn1sequence)
    {
        DEREncodable derencodable = asn1sequence.getObjectAt(0);
        if(derencodable.getDERObject() instanceof DERUTF8String)
        {
            contentDescription = DERUTF8String.getInstance(derencodable);
            contentType = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(1));
        } else
        {
            contentType = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        }
    }

    public ContentHints(DERObjectIdentifier derobjectidentifier)
    {
        contentType = derobjectidentifier;
        contentDescription = null;
    }

    public ContentHints(DERObjectIdentifier derobjectidentifier, DERUTF8String derutf8string)
    {
        contentType = derobjectidentifier;
        contentDescription = derutf8string;
    }

    public DERObjectIdentifier getContentType()
    {
        return contentType;
    }

    public DERUTF8String getContentDescription()
    {
        return contentDescription;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(contentDescription != null)
            asn1encodablevector.add(contentDescription);
        asn1encodablevector.add(contentType);
        return new DERSequence(asn1encodablevector);
    }

    private DERUTF8String contentDescription;
    private DERObjectIdentifier contentType;
}
