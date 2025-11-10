// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            PKCSObjectIdentifiers

public class RSAESOAEPparams extends ASN1Encodable
{

    public static RSAESOAEPparams getInstance(Object obj)
    {
        if(obj instanceof RSAESOAEPparams)
            return (RSAESOAEPparams)obj;
        if(obj instanceof ASN1Sequence)
            return new RSAESOAEPparams((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public RSAESOAEPparams()
    {
        hashAlgorithm = DEFAULT_HASH_ALGORITHM;
        maskGenAlgorithm = DEFAULT_MASK_GEN_FUNCTION;
        pSourceAlgorithm = DEFAULT_P_SOURCE_ALGORITHM;
    }

    public RSAESOAEPparams(AlgorithmIdentifier algorithmidentifier, AlgorithmIdentifier algorithmidentifier1, AlgorithmIdentifier algorithmidentifier2)
    {
        hashAlgorithm = algorithmidentifier;
        maskGenAlgorithm = algorithmidentifier1;
        pSourceAlgorithm = algorithmidentifier2;
    }

    public RSAESOAEPparams(ASN1Sequence asn1sequence)
    {
        hashAlgorithm = DEFAULT_HASH_ALGORITHM;
        maskGenAlgorithm = DEFAULT_MASK_GEN_FUNCTION;
        pSourceAlgorithm = DEFAULT_P_SOURCE_ALGORITHM;
        for(int i = 0; i != asn1sequence.size(); i++)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(i);
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                hashAlgorithm = AlgorithmIdentifier.getInstance(asn1taggedobject, true);
                break;

            case 1: // '\001'
                maskGenAlgorithm = AlgorithmIdentifier.getInstance(asn1taggedobject, true);
                break;

            case 2: // '\002'
                pSourceAlgorithm = AlgorithmIdentifier.getInstance(asn1taggedobject, true);
                break;

            default:
                throw new IllegalArgumentException("unknown tag");
            }
        }

    }

    public AlgorithmIdentifier getHashAlgorithm()
    {
        return hashAlgorithm;
    }

    public AlgorithmIdentifier getMaskGenAlgorithm()
    {
        return maskGenAlgorithm;
    }

    public AlgorithmIdentifier getPSourceAlgorithm()
    {
        return pSourceAlgorithm;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(!hashAlgorithm.equals(DEFAULT_HASH_ALGORITHM))
            asn1encodablevector.add(new DERTaggedObject(true, 0, hashAlgorithm));
        if(!maskGenAlgorithm.equals(DEFAULT_MASK_GEN_FUNCTION))
            asn1encodablevector.add(new DERTaggedObject(true, 1, maskGenAlgorithm));
        if(!pSourceAlgorithm.equals(DEFAULT_P_SOURCE_ALGORITHM))
            asn1encodablevector.add(new DERTaggedObject(true, 2, pSourceAlgorithm));
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier hashAlgorithm;
    private AlgorithmIdentifier maskGenAlgorithm;
    private AlgorithmIdentifier pSourceAlgorithm;
    public static final AlgorithmIdentifier DEFAULT_HASH_ALGORITHM;
    public static final AlgorithmIdentifier DEFAULT_MASK_GEN_FUNCTION;
    public static final AlgorithmIdentifier DEFAULT_P_SOURCE_ALGORITHM;

    static 
    {
        DEFAULT_HASH_ALGORITHM = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, new DERNull());
        DEFAULT_MASK_GEN_FUNCTION = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, DEFAULT_HASH_ALGORITHM);
        DEFAULT_P_SOURCE_ALGORITHM = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_pSpecified, new DEROctetString(new byte[0]));
    }
}
