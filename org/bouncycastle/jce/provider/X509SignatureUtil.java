// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

class X509SignatureUtil
{

    X509SignatureUtil()
    {
    }

    static void setSignatureParameters(Signature signature, DEREncodable derencodable)
        throws NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        if(derencodable != null)
            if(derNull.equals(derencodable));
    }

    static String getSignatureName(AlgorithmIdentifier algorithmidentifier)
    {
        DEREncodable derencodable = algorithmidentifier.getParameters();
        if(derencodable != null && !derNull.equals(derencodable) && algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.id_RSASSA_PSS))
        {
            RSASSAPSSparams rsassapssparams = RSASSAPSSparams.getInstance(derencodable);
            return getDigestAlgName(rsassapssparams.getHashAlgorithm().getObjectId()) + "withRSAandMGF1";
        } else
        {
            return algorithmidentifier.getObjectId().getId();
        }
    }

    private static String getDigestAlgName(DERObjectIdentifier derobjectidentifier)
    {
        if(PKCSObjectIdentifiers.md5.equals(derobjectidentifier))
            return "MD5";
        if(OIWObjectIdentifiers.idSHA1.equals(derobjectidentifier))
            return "SHA1";
        if(NISTObjectIdentifiers.id_sha224.equals(derobjectidentifier))
            return "SHA224";
        if(NISTObjectIdentifiers.id_sha256.equals(derobjectidentifier))
            return "SHA256";
        if(NISTObjectIdentifiers.id_sha384.equals(derobjectidentifier))
            return "SHA384";
        if(NISTObjectIdentifiers.id_sha512.equals(derobjectidentifier))
            return "SHA512";
        if(TeleTrusTObjectIdentifiers.ripemd128.equals(derobjectidentifier))
            return "RIPEMD128";
        if(TeleTrusTObjectIdentifiers.ripemd160.equals(derobjectidentifier))
            return "RIPEMD160";
        if(TeleTrusTObjectIdentifiers.ripemd256.equals(derobjectidentifier))
            return "RIPEMD256";
        if(CryptoProObjectIdentifiers.gostR3411.equals(derobjectidentifier))
            return "GOST3411";
        else
            return derobjectidentifier.getId();
    }

    private static final ASN1Null derNull = new DERNull();

}
