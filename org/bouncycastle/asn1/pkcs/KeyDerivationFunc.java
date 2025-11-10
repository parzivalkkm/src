// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KeyDerivationFunc extends AlgorithmIdentifier
{

    KeyDerivationFunc(ASN1Sequence asn1sequence)
    {
        super(asn1sequence);
    }

    KeyDerivationFunc(DERObjectIdentifier derobjectidentifier, ASN1Encodable asn1encodable)
    {
        super(derobjectidentifier, asn1encodable);
    }
}
