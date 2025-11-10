// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.InputStream;
import java.security.*;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cms.KEKIdentifier;
import org.bouncycastle.asn1.cms.KEKRecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientInformation, RecipientId, CMSException, CMSTypedStream

public class KEKRecipientInformation extends RecipientInformation
{

    public KEKRecipientInformation(KEKRecipientInfo kekrecipientinfo, AlgorithmIdentifier algorithmidentifier, InputStream inputstream)
    {
        super(algorithmidentifier, AlgorithmIdentifier.getInstance(kekrecipientinfo.getKeyEncryptionAlgorithm()), inputstream);
        _info = kekrecipientinfo;
        _encAlg = algorithmidentifier;
        _rid = new RecipientId();
        KEKIdentifier kekidentifier = kekrecipientinfo.getKekid();
        _rid.setKeyIdentifier(kekidentifier.getKeyIdentifier().getOctets());
    }

    public CMSTypedStream getContentStream(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        Key key1;
        byte abyte0[] = _info.getEncryptedKey().getOctets();
        Cipher cipher = Cipher.getInstance(_keyEncAlg.getObjectId().getId(), s);
        cipher.init(4, key);
        AlgorithmIdentifier algorithmidentifier = _encAlg;
        String s1 = algorithmidentifier.getObjectId().getId();
        key1 = cipher.unwrap(abyte0, s1, 3);
        return getContentFromSessionKey(key1, s);
        Object obj;
        obj;
        throw new CMSException("can't find algorithm.", ((Exception) (obj)));
        obj;
        throw new CMSException("key invalid in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("required padding not supported.", ((Exception) (obj)));
    }

    private KEKRecipientInfo _info;
    private AlgorithmIdentifier _encAlg;
}
