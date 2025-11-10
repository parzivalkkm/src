// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.Time;

public class OptionalValidity extends ASN1Encodable
{

    private OptionalValidity(ASN1Sequence asn1sequence)
    {
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)enumeration.nextElement();
            if(asn1taggedobject.getTagNo() == 0)
                notBefore = Time.getInstance(asn1taggedobject, false);
            else
                notAfter = Time.getInstance(asn1taggedobject, false);
        }

    }

    public static OptionalValidity getInstance(Object obj)
    {
        if(obj instanceof OptionalValidity)
            return (OptionalValidity)obj;
        if(obj instanceof ASN1Sequence)
            return new OptionalValidity((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(notBefore);
        asn1encodablevector.add(notAfter);
        return new DERSequence(asn1encodablevector);
    }

    private Time notBefore;
    private Time notAfter;
}
