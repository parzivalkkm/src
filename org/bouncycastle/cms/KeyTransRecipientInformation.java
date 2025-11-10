// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientInformation, RecipientId, CMSException, CMSEnvelopedHelper, 
//            CMSTypedStream

public class KeyTransRecipientInformation extends RecipientInformation
{

    public KeyTransRecipientInformation(KeyTransRecipientInfo keytransrecipientinfo, AlgorithmIdentifier algorithmidentifier, InputStream inputstream)
    {
        super(algorithmidentifier, AlgorithmIdentifier.getInstance(keytransrecipientinfo.getKeyEncryptionAlgorithm()), inputstream);
        _info = keytransrecipientinfo;
        _encAlg = algorithmidentifier;
        _rid = new RecipientId();
        RecipientIdentifier recipientidentifier = keytransrecipientinfo.getRecipientIdentifier();
        try
        {
            if(recipientidentifier.isTagged())
            {
                ASN1OctetString asn1octetstring = ASN1OctetString.getInstance(recipientidentifier.getId());
                _rid.setSubjectKeyIdentifier(asn1octetstring.getOctets());
            } else
            {
                IssuerAndSerialNumber issuerandserialnumber = IssuerAndSerialNumber.getInstance(recipientidentifier.getId());
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
                asn1outputstream.writeObject(issuerandserialnumber.getName());
                _rid.setIssuer(bytearrayoutputstream.toByteArray());
                _rid.setSerialNumber(issuerandserialnumber.getSerialNumber().getValue());
            }
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid rid in KeyTransRecipientInformation");
        }
    }

    private String getExchangeEncryptionAlgorithmName(DERObjectIdentifier derobjectidentifier)
    {
        if(PKCSObjectIdentifiers.rsaEncryption.equals(derobjectidentifier))
            return "RSA/ECB/PKCS1Padding";
        else
            return derobjectidentifier.getId();
    }

    public CMSTypedStream getContentStream(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        byte abyte0[];
        String s1;
        String s2;
        abyte0 = _info.getEncryptedKey().getOctets();
        s1 = getExchangeEncryptionAlgorithmName(_keyEncAlg.getObjectId());
        s2 = CMSEnvelopedHelper.INSTANCE.getSymmetricCipherName(_encAlg.getObjectId().getId());
        Object obj1;
        Cipher cipher = CMSEnvelopedHelper.INSTANCE.getSymmetricCipher(s1, s);
        try
        {
            cipher.init(4, key);
            obj1 = cipher.unwrap(abyte0, s2, 3);
        }
        catch(GeneralSecurityException generalsecurityexception)
        {
            cipher.init(2, key);
            obj1 = new SecretKeySpec(cipher.doFinal(abyte0), s2);
        }
        catch(IllegalStateException illegalstateexception)
        {
            cipher.init(2, key);
            obj1 = new SecretKeySpec(cipher.doFinal(abyte0), s2);
        }
        catch(UnsupportedOperationException unsupportedoperationexception)
        {
            cipher.init(2, key);
            obj1 = new SecretKeySpec(cipher.doFinal(abyte0), s2);
        }
        return getContentFromSessionKey(((Key) (obj1)), s);
        Object obj;
        obj;
        throw new CMSException("can't find algorithm.", ((Exception) (obj)));
        obj;
        throw new CMSException("key invalid in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("required padding not supported.", ((Exception) (obj)));
        obj;
        throw new CMSException("illegal blocksize in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("bad padding in message.", ((Exception) (obj)));
    }

    private KeyTransRecipientInfo _info;
    private AlgorithmIdentifier _encAlg;
}
