// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class CrlID extends ASN1Encodable
{

    public CrlID(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                crlUrl = DERIA5String.getInstance(asn1taggedobject, true);
                break;

            case 1: // '\001'
                crlNum = DERInteger.getInstance(asn1taggedobject, true);
                break;

            case 2: // '\002'
                crlTime = DERGeneralizedTime.getInstance(asn1taggedobject, true);
                break;

            default:
                throw new IllegalArgumentException("unknown tag number: " + asn1taggedobject.getTagNo());
            }
        } while(true);
    }

    public DERIA5String getCrlUrl()
    {
        return crlUrl;
    }

    public DERInteger getCrlNum()
    {
        return crlNum;
    }

    public DERGeneralizedTime getCrlTime()
    {
        return crlTime;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(crlUrl != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, crlUrl));
        if(crlNum != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, crlNum));
        if(crlTime != null)
            asn1encodablevector.add(new DERTaggedObject(true, 2, crlTime));
        return new DERSequence(asn1encodablevector);
    }

    DERIA5String crlUrl;
    DERInteger crlNum;
    DERGeneralizedTime crlTime;
}
