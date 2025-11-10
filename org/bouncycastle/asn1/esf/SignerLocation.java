// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class SignerLocation extends ASN1Encodable
{

    public SignerLocation(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            DERTaggedObject dertaggedobject = (DERTaggedObject)enumeration.nextElement();
            switch(dertaggedobject.getTagNo())
            {
            case 0: // '\0'
                countryName = DERUTF8String.getInstance(dertaggedobject, true);
                break;

            case 1: // '\001'
                localityName = DERUTF8String.getInstance(dertaggedobject, true);
                break;

            case 2: // '\002'
                if(dertaggedobject.isExplicit())
                    postalAddress = ASN1Sequence.getInstance(dertaggedobject, true);
                else
                    postalAddress = ASN1Sequence.getInstance(dertaggedobject, false);
                if(postalAddress != null && postalAddress.size() > 6)
                    throw new IllegalArgumentException("postal address must contain less than 6 strings");
                break;

            default:
                throw new IllegalArgumentException("illegal tag");
            }
        } while(true);
    }

    public SignerLocation(DERUTF8String derutf8string, DERUTF8String derutf8string1, ASN1Sequence asn1sequence)
    {
        if(asn1sequence != null && asn1sequence.size() > 6)
            throw new IllegalArgumentException("postal address must contain less than 6 strings");
        if(derutf8string != null)
            countryName = DERUTF8String.getInstance(derutf8string.toASN1Object());
        if(derutf8string1 != null)
            localityName = DERUTF8String.getInstance(derutf8string1.toASN1Object());
        if(asn1sequence != null)
            postalAddress = ASN1Sequence.getInstance(asn1sequence.toASN1Object());
    }

    public static SignerLocation getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SignerLocation))
            return (SignerLocation)obj;
        else
            return new SignerLocation(ASN1Sequence.getInstance(obj));
    }

    public DERUTF8String getCountryName()
    {
        return countryName;
    }

    public DERUTF8String getLocalityName()
    {
        return localityName;
    }

    public ASN1Sequence getPostalAddress()
    {
        return postalAddress;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(countryName != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, countryName));
        if(localityName != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, localityName));
        if(postalAddress != null)
            asn1encodablevector.add(new DERTaggedObject(true, 2, postalAddress));
        return new DERSequence(asn1encodablevector);
    }

    private DERUTF8String countryName;
    private DERUTF8String localityName;
    private ASN1Sequence postalAddress;
}
