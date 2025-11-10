// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            KeyDerivationFunc, EncryptionScheme, PKCSObjectIdentifiers, PBKDF2Params

/**
 * @deprecated Class PBES2Algorithms is deprecated
 */

public class PBES2Algorithms extends AlgorithmIdentifier
    implements PKCSObjectIdentifiers
{

    public PBES2Algorithms(ASN1Sequence asn1sequence)
    {
        super(asn1sequence);
        Enumeration enumeration = asn1sequence.getObjects();
        objectId = (DERObjectIdentifier)enumeration.nextElement();
        ASN1Sequence asn1sequence1 = (ASN1Sequence)enumeration.nextElement();
        enumeration = asn1sequence1.getObjects();
        ASN1Sequence asn1sequence2 = (ASN1Sequence)enumeration.nextElement();
        if(asn1sequence2.getObjectAt(0).equals(PKCSObjectIdentifiers.id_PBKDF2))
            func = new KeyDerivationFunc(PKCSObjectIdentifiers.id_PBKDF2, PBKDF2Params.getInstance(asn1sequence2.getObjectAt(1)));
        else
            func = new KeyDerivationFunc(asn1sequence2);
        scheme = new EncryptionScheme((ASN1Sequence)enumeration.nextElement());
    }

    public DERObjectIdentifier getObjectId()
    {
        return objectId;
    }

    public KeyDerivationFunc getKeyDerivationFunc()
    {
        return func;
    }

    public EncryptionScheme getEncryptionScheme()
    {
        return scheme;
    }

    public DERObject getDERObject()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        asn1encodablevector.add(objectId);
        asn1encodablevector1.add(func);
        asn1encodablevector1.add(scheme);
        asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier objectId;
    private KeyDerivationFunc func;
    private EncryptionScheme scheme;
}
