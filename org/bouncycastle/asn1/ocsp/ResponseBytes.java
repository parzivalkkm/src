// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;

public class ResponseBytes extends ASN1Encodable
{

    public ResponseBytes(DERObjectIdentifier derobjectidentifier, ASN1OctetString asn1octetstring)
    {
        responseType = derobjectidentifier;
        response = asn1octetstring;
    }

    public ResponseBytes(ASN1Sequence asn1sequence)
    {
        responseType = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        response = (ASN1OctetString)asn1sequence.getObjectAt(1);
    }

    public static ResponseBytes getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static ResponseBytes getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ResponseBytes))
            return (ResponseBytes)obj;
        if(obj instanceof ASN1Sequence)
            return new ResponseBytes((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DERObjectIdentifier getResponseType()
    {
        return responseType;
    }

    public ASN1OctetString getResponse()
    {
        return response;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(responseType);
        asn1encodablevector.add(response);
        return new DERSequence(asn1encodablevector);
    }

    DERObjectIdentifier responseType;
    ASN1OctetString response;
}
