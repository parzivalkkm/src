// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mozilla;

import java.io.ByteArrayInputStream;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.mozilla.PublicKeyAndChallenge;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class SignedPublicKeyAndChallenge extends ASN1Encodable
{

    private static ASN1Sequence toDERSequence(byte abyte0[])
    {
        ASN1InputStream asn1inputstream;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        return (ASN1Sequence)asn1inputstream.readObject();
        Exception exception;
        exception;
        throw new IllegalArgumentException("badly encoded request");
    }

    public SignedPublicKeyAndChallenge(byte abyte0[])
    {
        spkacSeq = toDERSequence(abyte0);
        pkac = PublicKeyAndChallenge.getInstance(spkacSeq.getObjectAt(0));
        signatureAlgorithm = AlgorithmIdentifier.getInstance(spkacSeq.getObjectAt(1));
        signature = (DERBitString)spkacSeq.getObjectAt(2);
    }

    public DERObject toASN1Object()
    {
        return spkacSeq;
    }

    public PublicKeyAndChallenge getPublicKeyAndChallenge()
    {
        return pkac;
    }

    public boolean verify(String s)
        throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException
    {
        Signature signature1 = null;
        signature1 = Signature.getInstance(signatureAlgorithm.getObjectId().getId(), s);
        PublicKey publickey = getPublicKey(s);
        signature1.initVerify(publickey);
        DERBitString derbitstring = new DERBitString(pkac);
        signature1.update(derbitstring.getBytes());
        return signature1.verify(signature.getBytes());
    }

    public PublicKey getPublicKey(String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = pkac.getSubjectPublicKeyInfo();
        X509EncodedKeySpec x509encodedkeyspec;
        KeyFactory keyfactory;
        DERBitString derbitstring = new DERBitString(subjectpublickeyinfo);
        x509encodedkeyspec = new X509EncodedKeySpec(derbitstring.getBytes());
        AlgorithmIdentifier algorithmidentifier = subjectpublickeyinfo.getAlgorithmId();
        keyfactory = KeyFactory.getInstance(algorithmidentifier.getObjectId().getId(), s);
        return keyfactory.generatePublic(x509encodedkeyspec);
        InvalidKeySpecException invalidkeyspecexception;
        invalidkeyspecexception;
        throw new InvalidKeyException("error encoding public key");
    }

    private ASN1Sequence spkacSeq;
    private PublicKeyAndChallenge pkac;
    private AlgorithmIdentifier signatureAlgorithm;
    private DERBitString signature;
}
