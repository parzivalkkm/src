// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.smime;

import org.bouncycastle.asn1.*;

public class SMIMECapabilityVector
{

    public SMIMECapabilityVector()
    {
        capabilities = new ASN1EncodableVector();
    }

    public void addCapability(DERObjectIdentifier derobjectidentifier)
    {
        capabilities.add(new DERSequence(derobjectidentifier));
    }

    public void addCapability(DERObjectIdentifier derobjectidentifier, int i)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(derobjectidentifier);
        asn1encodablevector.add(new DERInteger(i));
        capabilities.add(new DERSequence(asn1encodablevector));
    }

    public void addCapability(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(derobjectidentifier);
        asn1encodablevector.add(derencodable);
        capabilities.add(new DERSequence(asn1encodablevector));
    }

    public DEREncodableVector toDEREncodableVector()
    {
        return capabilities;
    }

    private ASN1EncodableVector capabilities;
}
