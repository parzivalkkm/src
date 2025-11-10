// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            SignerIdentifier

public class SignerInfo extends ASN1Encodable
{

    public static SignerInfo getInstance(Object obj)
        throws IllegalArgumentException
    {
        if(obj == null || (obj instanceof SignerInfo))
            return (SignerInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new SignerInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public SignerInfo(SignerIdentifier signeridentifier, AlgorithmIdentifier algorithmidentifier, ASN1Set asn1set, AlgorithmIdentifier algorithmidentifier1, ASN1OctetString asn1octetstring, ASN1Set asn1set1)
    {
        if(signeridentifier.isTagged())
            version = new DERInteger(3);
        else
            version = new DERInteger(1);
        sid = signeridentifier;
        digAlgorithm = algorithmidentifier;
        authenticatedAttributes = asn1set;
        digEncryptionAlgorithm = algorithmidentifier1;
        encryptedDigest = asn1octetstring;
        unauthenticatedAttributes = asn1set1;
    }

    public SignerInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        version = (DERInteger)enumeration.nextElement();
        sid = SignerIdentifier.getInstance(enumeration.nextElement());
        digAlgorithm = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        Object obj = enumeration.nextElement();
        if(obj instanceof ASN1TaggedObject)
        {
            authenticatedAttributes = ASN1Set.getInstance((ASN1TaggedObject)obj, false);
            digEncryptionAlgorithm = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        } else
        {
            authenticatedAttributes = null;
            digEncryptionAlgorithm = AlgorithmIdentifier.getInstance(obj);
        }
        encryptedDigest = DEROctetString.getInstance(enumeration.nextElement());
        if(enumeration.hasMoreElements())
            unauthenticatedAttributes = ASN1Set.getInstance((ASN1TaggedObject)enumeration.nextElement(), false);
        else
            unauthenticatedAttributes = null;
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public SignerIdentifier getSID()
    {
        return sid;
    }

    public ASN1Set getAuthenticatedAttributes()
    {
        return authenticatedAttributes;
    }

    public AlgorithmIdentifier getDigestAlgorithm()
    {
        return digAlgorithm;
    }

    public ASN1OctetString getEncryptedDigest()
    {
        return encryptedDigest;
    }

    public AlgorithmIdentifier getDigestEncryptionAlgorithm()
    {
        return digEncryptionAlgorithm;
    }

    public ASN1Set getUnauthenticatedAttributes()
    {
        return unauthenticatedAttributes;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(sid);
        asn1encodablevector.add(digAlgorithm);
        if(authenticatedAttributes != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, authenticatedAttributes));
        asn1encodablevector.add(digEncryptionAlgorithm);
        asn1encodablevector.add(encryptedDigest);
        if(unauthenticatedAttributes != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, unauthenticatedAttributes));
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private SignerIdentifier sid;
    private AlgorithmIdentifier digAlgorithm;
    private ASN1Set authenticatedAttributes;
    private AlgorithmIdentifier digEncryptionAlgorithm;
    private ASN1OctetString encryptedDigest;
    private ASN1Set unauthenticatedAttributes;
}
