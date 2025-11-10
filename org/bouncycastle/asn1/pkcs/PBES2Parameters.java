// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            KeyDerivationFunc, EncryptionScheme, PKCSObjectIdentifiers, PBKDF2Params

public class PBES2Parameters extends ASN1Encodable
    implements PKCSObjectIdentifiers
{

    public PBES2Parameters(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        ASN1Sequence asn1sequence1 = (ASN1Sequence)enumeration.nextElement();
        if(asn1sequence1.getObjectAt(0).equals(PKCSObjectIdentifiers.id_PBKDF2))
            func = new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, PBKDF2Params.getInstance(asn1sequence1.getObjectAt(1)));
        else
            func = new KeyDerivationFunc(asn1sequence1);
        scheme = new EncryptionScheme((ASN1Sequence)enumeration.nextElement());
    }

    public KeyDerivationFunc getKeyDerivationFunc()
    {
        return func;
    }

    public EncryptionScheme getEncryptionScheme()
    {
        return scheme;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(func);
        asn1encodablevector.add(scheme);
        return new DERSequence(asn1encodablevector);
    }

    private KeyDerivationFunc func;
    private EncryptionScheme scheme;
}
