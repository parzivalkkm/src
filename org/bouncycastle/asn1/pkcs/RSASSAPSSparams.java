// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            PKCSObjectIdentifiers

public class RSASSAPSSparams extends ASN1Encodable
{

    public static RSASSAPSSparams getInstance(Object obj)
    {
        if(obj instanceof RSASSAPSSparams)
            return (RSASSAPSSparams)obj;
        if(obj instanceof ASN1Sequence)
            return new RSASSAPSSparams((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public RSASSAPSSparams()
    {
        hashAlgorithm = DEFAULT_HASH_ALGORITHM;
        maskGenAlgorithm = DEFAULT_MASK_GEN_FUNCTION;
        saltLength = DEFAULT_SALT_LENGTH;
        trailerField = DEFAULT_TRAILER_FIELD;
    }

    public RSASSAPSSparams(AlgorithmIdentifier algorithmidentifier, AlgorithmIdentifier algorithmidentifier1, DERInteger derinteger, DERInteger derinteger1)
    {
        hashAlgorithm = algorithmidentifier;
        maskGenAlgorithm = algorithmidentifier1;
        saltLength = derinteger;
        trailerField = derinteger1;
    }

    public RSASSAPSSparams(ASN1Sequence asn1sequence)
    {
        hashAlgorithm = DEFAULT_HASH_ALGORITHM;
        maskGenAlgorithm = DEFAULT_MASK_GEN_FUNCTION;
        saltLength = DEFAULT_SALT_LENGTH;
        trailerField = DEFAULT_TRAILER_FIELD;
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
                saltLength = DERInteger.getInstance(asn1taggedobject, true);
                break;

            case 3: // '\003'
                trailerField = DERInteger.getInstance(asn1taggedobject, true);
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

    public DERInteger getSaltLength()
    {
        return saltLength;
    }

    public DERInteger getTrailerField()
    {
        return trailerField;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(!hashAlgorithm.equals(DEFAULT_HASH_ALGORITHM))
            asn1encodablevector.add(new DERTaggedObject(true, 0, hashAlgorithm));
        if(!maskGenAlgorithm.equals(DEFAULT_MASK_GEN_FUNCTION))
            asn1encodablevector.add(new DERTaggedObject(true, 1, maskGenAlgorithm));
        if(!saltLength.equals(DEFAULT_SALT_LENGTH))
            asn1encodablevector.add(new DERTaggedObject(true, 2, saltLength));
        if(!trailerField.equals(DEFAULT_TRAILER_FIELD))
            asn1encodablevector.add(new DERTaggedObject(true, 3, trailerField));
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier hashAlgorithm;
    private AlgorithmIdentifier maskGenAlgorithm;
    private DERInteger saltLength;
    private DERInteger trailerField;
    public static final AlgorithmIdentifier DEFAULT_HASH_ALGORITHM;
    public static final AlgorithmIdentifier DEFAULT_MASK_GEN_FUNCTION;
    public static final DERInteger DEFAULT_SALT_LENGTH = new DERInteger(20);
    public static final DERInteger DEFAULT_TRAILER_FIELD = new DERInteger(1);

    static 
    {
        DEFAULT_HASH_ALGORITHM = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, new DERNull());
        DEFAULT_MASK_GEN_FUNCTION = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, DEFAULT_HASH_ALGORITHM);
    }
}
