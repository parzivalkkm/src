// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

public class OriginatorInfo extends ASN1Encodable
{

    public OriginatorInfo(ASN1Set asn1set, ASN1Set asn1set1)
    {
        certs = asn1set;
        crls = asn1set1;
    }

    public OriginatorInfo(ASN1Sequence asn1sequence)
    {
        switch(asn1sequence.size())
        {
        case 0: // '\0'
            break;

        case 1: // '\001'
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(0);
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                certs = ASN1Set.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                crls = ASN1Set.getInstance(asn1taggedobject, false);
                break;

            default:
                throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + asn1taggedobject.getTagNo());
            }
            break;

        case 2: // '\002'
            certs = ASN1Set.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(0), false);
            crls = ASN1Set.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), false);
            break;

        default:
            throw new IllegalArgumentException("OriginatorInfo too big");
        }
    }

    public static OriginatorInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static OriginatorInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OriginatorInfo))
            return (OriginatorInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new OriginatorInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid OriginatorInfo: " + obj.getClass().getName());
    }

    public ASN1Set getCertificates()
    {
        return certs;
    }

    public ASN1Set getCRLs()
    {
        return crls;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(certs != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, certs));
        if(crls != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, crls));
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Set certs;
    private ASN1Set crls;
}
