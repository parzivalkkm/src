// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.netscape;

import java.io.*;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class NetscapeCertRequest extends ASN1Encodable
{

    private static ASN1Sequence getReq(byte abyte0[])
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
        return ASN1Sequence.getInstance(asn1inputstream.readObject());
    }

    public NetscapeCertRequest(byte abyte0[])
        throws IOException
    {
        this(getReq(abyte0));
    }

    public NetscapeCertRequest(ASN1Sequence asn1sequence)
    {
        try
        {
            if(asn1sequence.size() != 3)
                throw new IllegalArgumentException("invalid SPKAC (size):" + asn1sequence.size());
            sigAlg = new AlgorithmIdentifier((ASN1Sequence)asn1sequence.getObjectAt(1));
            sigBits = ((DERBitString)asn1sequence.getObjectAt(2)).getBytes();
            ASN1Sequence asn1sequence1 = (ASN1Sequence)asn1sequence.getObjectAt(0);
            if(asn1sequence1.size() != 2)
                throw new IllegalArgumentException("invalid PKAC (len): " + asn1sequence1.size());
            challenge = ((DERIA5String)asn1sequence1.getObjectAt(1)).getString();
            content = new DERBitString(asn1sequence1);
            SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)asn1sequence1.getObjectAt(0));
            X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec((new DERBitString(subjectpublickeyinfo)).getBytes());
            keyAlg = subjectpublickeyinfo.getAlgorithmId();
            pubkey = KeyFactory.getInstance(keyAlg.getObjectId().getId(), "BC").generatePublic(x509encodedkeyspec);
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException(exception.toString());
        }
    }

    public NetscapeCertRequest(String s, AlgorithmIdentifier algorithmidentifier, PublicKey publickey)
        throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException
    {
        challenge = s;
        sigAlg = algorithmidentifier;
        pubkey = publickey;
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(getKeySpec());
        asn1encodablevector.add(new DERIA5String(s));
        content = new DERBitString(new DERSequence(asn1encodablevector));
    }

    public String getChallenge()
    {
        return challenge;
    }

    public void setChallenge(String s)
    {
        challenge = s;
    }

    public AlgorithmIdentifier getSigningAlgorithm()
    {
        return sigAlg;
    }

    public void setSigningAlgorithm(AlgorithmIdentifier algorithmidentifier)
    {
        sigAlg = algorithmidentifier;
    }

    public AlgorithmIdentifier getKeyAlgorithm()
    {
        return keyAlg;
    }

    public void setKeyAlgorithm(AlgorithmIdentifier algorithmidentifier)
    {
        keyAlg = algorithmidentifier;
    }

    public PublicKey getPublicKey()
    {
        return pubkey;
    }

    public void setPublicKey(PublicKey publickey)
    {
        pubkey = publickey;
    }

    public boolean verify(String s)
        throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException
    {
        if(!s.equals(challenge))
        {
            return false;
        } else
        {
            Signature signature = Signature.getInstance(sigAlg.getObjectId().getId(), "BC");
            signature.initVerify(pubkey);
            signature.update(content.getBytes());
            return signature.verify(sigBits);
        }
    }

    public void sign(PrivateKey privatekey)
        throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException
    {
        sign(privatekey, null);
    }

    public void sign(PrivateKey privatekey, SecureRandom securerandom)
        throws NoSuchAlgorithmException, InvalidKeyException, SignatureException, NoSuchProviderException, InvalidKeySpecException
    {
        Signature signature = Signature.getInstance(sigAlg.getObjectId().getId(), "BC");
        if(securerandom != null)
            signature.initSign(privatekey, securerandom);
        else
            signature.initSign(privatekey);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(getKeySpec());
        asn1encodablevector.add(new DERIA5String(challenge));
        try
        {
            deroutputstream.writeObject(new DERSequence(asn1encodablevector));
            deroutputstream.close();
        }
        catch(IOException ioexception)
        {
            throw new SignatureException(ioexception.getMessage());
        }
        signature.update(bytearrayoutputstream.toByteArray());
        sigBits = signature.sign();
    }

    private DERObject getKeySpec()
        throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchProviderException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DERObject derobject = null;
        try
        {
            bytearrayoutputstream.write(pubkey.getEncoded());
            bytearrayoutputstream.close();
            ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(bytearrayoutputstream.toByteArray()));
            derobject = asn1inputstream.readObject();
        }
        catch(IOException ioexception)
        {
            throw new InvalidKeySpecException(ioexception.getMessage());
        }
        return derobject;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        try
        {
            asn1encodablevector1.add(getKeySpec());
        }
        catch(Exception exception) { }
        asn1encodablevector1.add(new DERIA5String(challenge));
        asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        asn1encodablevector.add(sigAlg);
        asn1encodablevector.add(new DERBitString(sigBits));
        return new DERSequence(asn1encodablevector);
    }

    AlgorithmIdentifier sigAlg;
    AlgorithmIdentifier keyAlg;
    byte sigBits[];
    String challenge;
    DERBitString content;
    PublicKey pubkey;
}
