// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            OtherKeyAttribute

public class KEKIdentifier extends ASN1Encodable
{

    public KEKIdentifier(byte abyte0[], DERGeneralizedTime dergeneralizedtime, OtherKeyAttribute otherkeyattribute)
    {
        keyIdentifier = new DEROctetString(abyte0);
        date = dergeneralizedtime;
        other = otherkeyattribute;
    }

    public KEKIdentifier(ASN1Sequence asn1sequence)
    {
        keyIdentifier = (ASN1OctetString)asn1sequence.getObjectAt(0);
        switch(asn1sequence.size())
        {
        case 1: // '\001'
            break;

        case 2: // '\002'
            if(asn1sequence.getObjectAt(1) instanceof DERGeneralizedTime)
                date = (DERGeneralizedTime)asn1sequence.getObjectAt(1);
            else
                other = OtherKeyAttribute.getInstance(asn1sequence.getObjectAt(1));
            break;

        case 3: // '\003'
            date = (DERGeneralizedTime)asn1sequence.getObjectAt(1);
            other = OtherKeyAttribute.getInstance(asn1sequence.getObjectAt(2));
            break;

        default:
            throw new IllegalArgumentException("Invalid KEKIdentifier");
        }
    }

    public static KEKIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static KEKIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof KEKIdentifier))
            return (KEKIdentifier)obj;
        if(obj instanceof ASN1Sequence)
            return new KEKIdentifier((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid KEKIdentifier: " + obj.getClass().getName());
    }

    public ASN1OctetString getKeyIdentifier()
    {
        return keyIdentifier;
    }

    public DERGeneralizedTime getDate()
    {
        return date;
    }

    public OtherKeyAttribute getOther()
    {
        return other;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(keyIdentifier);
        if(date != null)
            asn1encodablevector.add(date);
        if(other != null)
            asn1encodablevector.add(other);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1OctetString keyIdentifier;
    private DERGeneralizedTime date;
    private OtherKeyAttribute other;
}
