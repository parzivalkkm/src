// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            OtherKeyAttribute

public class RecipientKeyIdentifier extends ASN1Encodable
{

    public RecipientKeyIdentifier(ASN1OctetString asn1octetstring, DERGeneralizedTime dergeneralizedtime, OtherKeyAttribute otherkeyattribute)
    {
        subjectKeyIdentifier = asn1octetstring;
        date = dergeneralizedtime;
        other = otherkeyattribute;
    }

    public RecipientKeyIdentifier(ASN1Sequence asn1sequence)
    {
        subjectKeyIdentifier = ASN1OctetString.getInstance(asn1sequence.getObjectAt(0));
        switch(asn1sequence.size())
        {
        case 1: // '\001'
            break;

        case 2: // '\002'
            if(asn1sequence.getObjectAt(1) instanceof DERGeneralizedTime)
                date = (DERGeneralizedTime)asn1sequence.getObjectAt(1);
            else
                other = OtherKeyAttribute.getInstance(asn1sequence.getObjectAt(2));
            break;

        case 3: // '\003'
            date = (DERGeneralizedTime)asn1sequence.getObjectAt(1);
            other = OtherKeyAttribute.getInstance(asn1sequence.getObjectAt(2));
            break;

        default:
            throw new IllegalArgumentException("Invalid KEKIdentifier");
        }
    }

    public static RecipientKeyIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static RecipientKeyIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RecipientKeyIdentifier))
            return (RecipientKeyIdentifier)obj;
        if(obj instanceof ASN1Sequence)
            return new RecipientKeyIdentifier((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid RecipientKeyIdentifier: " + obj.getClass().getName());
    }

    public ASN1OctetString getSubjectKeyIdentifier()
    {
        return subjectKeyIdentifier;
    }

    public DERGeneralizedTime getDate()
    {
        return date;
    }

    public OtherKeyAttribute getOtherKeyAttribute()
    {
        return other;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(subjectKeyIdentifier);
        if(date != null)
            asn1encodablevector.add(date);
        if(other != null)
            asn1encodablevector.add(other);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1OctetString subjectKeyIdentifier;
    private DERGeneralizedTime date;
    private OtherKeyAttribute other;
}
