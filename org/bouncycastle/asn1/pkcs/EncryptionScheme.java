// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptionScheme extends AlgorithmIdentifier
{

    EncryptionScheme(ASN1Sequence asn1sequence)
    {
        super(asn1sequence);
        objectId = (DERObject)asn1sequence.getObjectAt(0);
        obj = (DERObject)asn1sequence.getObjectAt(1);
    }

    public DERObject getObject()
    {
        return obj;
    }

    public DERObject getDERObject()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(objectId);
        asn1encodablevector.add(obj);
        return new DERSequence(asn1encodablevector);
    }

    DERObject objectId;
    DERObject obj;
}
