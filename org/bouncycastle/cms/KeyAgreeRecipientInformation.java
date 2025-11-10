// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientInformation, RecipientId, CMSException, CMSTypedStream

public class KeyAgreeRecipientInformation extends RecipientInformation
{

    public KeyAgreeRecipientInformation(KeyAgreeRecipientInfo keyagreerecipientinfo, AlgorithmIdentifier algorithmidentifier, InputStream inputstream)
    {
        super(algorithmidentifier, AlgorithmIdentifier.getInstance(keyagreerecipientinfo.getKeyEncryptionAlgorithm()), inputstream);
        _info = keyagreerecipientinfo;
        _encAlg = algorithmidentifier;
        try
        {
            ASN1Sequence asn1sequence = _info.getRecipientEncryptedKeys();
            RecipientEncryptedKey recipientencryptedkey = RecipientEncryptedKey.getInstance(asn1sequence.getObjectAt(0));
            IssuerAndSerialNumber issuerandserialnumber = recipientencryptedkey.getIdentifier().getIssuerAndSerialNumber();
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            asn1outputstream.writeObject(issuerandserialnumber.getName());
            _rid = new RecipientId();
            _rid.setIssuer(bytearrayoutputstream.toByteArray());
            _rid.setSerialNumber(issuerandserialnumber.getSerialNumber().getValue());
            _encryptedKey = recipientencryptedkey.getEncryptedKey();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid rid in KeyAgreeRecipientInformation");
        }
    }

    public CMSTypedStream getContentStream(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        Key key1;
        OriginatorPublicKey originatorpublickey = _info.getOriginator().getOriginatorKey();
        PrivateKeyInfo privatekeyinfo = PrivateKeyInfo.getInstance(ASN1Object.fromByteArray(key.getEncoded()));
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo(privatekeyinfo.getAlgorithmId(), originatorpublickey.getPublicKey().getBytes());
        X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(subjectpublickeyinfo.getEncoded());
        KeyFactory keyfactory = KeyFactory.getInstance(_keyEncAlg.getObjectId().getId(), s);
        KeyAgreement keyagreement = KeyAgreement.getInstance(_keyEncAlg.getObjectId().getId(), s);
        keyagreement.init(key);
        keyagreement.doPhase(keyfactory.generatePublic(x509encodedkeyspec), true);
        String s1 = DERObjectIdentifier.getInstance(ASN1Sequence.getInstance(_keyEncAlg.getParameters()).getObjectAt(0)).getId();
        javax.crypto.SecretKey secretkey = keyagreement.generateSecret(s1);
        Cipher cipher = Cipher.getInstance(s1, s);
        cipher.init(4, secretkey);
        AlgorithmIdentifier algorithmidentifier = _encAlg;
        String s2 = algorithmidentifier.getObjectId().getId();
        byte abyte0[] = _encryptedKey.getOctets();
        key1 = cipher.unwrap(abyte0, s2, 3);
        return getContentFromSessionKey(key1, s);
        Object obj;
        obj;
        throw new CMSException("can't find algorithm.", ((Exception) (obj)));
        obj;
        throw new CMSException("key invalid in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("originator key spec invalid.", ((Exception) (obj)));
        obj;
        throw new CMSException("required padding not supported.", ((Exception) (obj)));
        obj;
        throw new CMSException("originator key invalid.", ((Exception) (obj)));
    }

    private KeyAgreeRecipientInfo _info;
    private AlgorithmIdentifier _encAlg;
    private ASN1OctetString _encryptedKey;
}
