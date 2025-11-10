// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Name;

public class ServiceLocator extends ASN1Encodable
{

    public ServiceLocator()
    {
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(issuer);
        if(locator != null)
            asn1encodablevector.add(locator);
        return new DERSequence(asn1encodablevector);
    }

    X509Name issuer;
    DERObject locator;
}
