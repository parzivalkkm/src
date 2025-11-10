// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.InputStream;
import java.security.*;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.PasswordRecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientInformation, RecipientId, CMSPBEKey, CMSException, 
//            CMSEnvelopedHelper, CMSTypedStream

public class PasswordRecipientInformation extends RecipientInformation
{

    public PasswordRecipientInformation(PasswordRecipientInfo passwordrecipientinfo, AlgorithmIdentifier algorithmidentifier, InputStream inputstream)
    {
        super(algorithmidentifier, AlgorithmIdentifier.getInstance(passwordrecipientinfo.getKeyEncryptionAlgorithm()), inputstream);
        _info = passwordrecipientinfo;
        _encAlg = algorithmidentifier;
        _rid = new RecipientId();
    }

    public CMSTypedStream getContentStream(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        Key key1;
        AlgorithmIdentifier algorithmidentifier = AlgorithmIdentifier.getInstance(_info.getKeyEncryptionAlgorithm());
        ASN1Sequence asn1sequence = (ASN1Sequence)algorithmidentifier.getParameters();
        byte abyte0[] = _info.getEncryptedKey().getOctets();
        String s1 = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0)).getId();
        Cipher cipher = Cipher.getInstance(CMSEnvelopedHelper.INSTANCE.getRFC3211WrapperName(s1), s);
        IvParameterSpec ivparameterspec = new IvParameterSpec(ASN1OctetString.getInstance(asn1sequence.getObjectAt(1)).getOctets());
        cipher.init(4, new SecretKeySpec(((CMSPBEKey)key).getEncoded(s1), s1), ivparameterspec);
        AlgorithmIdentifier algorithmidentifier1 = _encAlg;
        String s2 = algorithmidentifier1.getObjectId().getId();
        key1 = cipher.unwrap(abyte0, s2, 3);
        return getContentFromSessionKey(key1, s);
        Object obj;
        obj;
        throw new CMSException("can't find algorithm.", ((Exception) (obj)));
        obj;
        throw new CMSException("key invalid in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("required padding not supported.", ((Exception) (obj)));
        obj;
        throw new CMSException("invalid iv.", ((Exception) (obj)));
    }

    private PasswordRecipientInfo _info;
    private AlgorithmIdentifier _encAlg;
}
