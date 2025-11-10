// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.*;
import java.util.Iterator;
import java.util.List;
import javax.crypto.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

// Referenced classes of package org.bouncycastle.cms:
//            CMSEnvelopedGenerator, CMSException, CMSEnvelopedData, CMSEnvelopedHelper, 
//            CMSProcessable

public class CMSEnvelopedDataGenerator extends CMSEnvelopedGenerator
{

    public CMSEnvelopedDataGenerator()
    {
    }

    private CMSEnvelopedData generate(CMSProcessable cmsprocessable, String s, KeyGenerator keygenerator, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        String s2 = keygenerator.getProvider().getName();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        org.bouncycastle.asn1.x509.AlgorithmIdentifier algorithmidentifier;
        javax.crypto.SecretKey secretkey;
        BERConstructedOctetString berconstructedoctetstring;
        try
        {
            Cipher cipher = CMSEnvelopedHelper.INSTANCE.getSymmetricCipher(s, s2);
            secretkey = keygenerator.generateKey();
            java.security.AlgorithmParameters algorithmparameters = generateParameters(s, secretkey, s2);
            cipher.init(1, secretkey, algorithmparameters);
            if(algorithmparameters == null)
                algorithmparameters = cipher.getParameters();
            algorithmidentifier = getAlgorithmIdentifier(s, algorithmparameters);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            CipherOutputStream cipheroutputstream = new CipherOutputStream(bytearrayoutputstream, cipher);
            cmsprocessable.write(cipheroutputstream);
            cipheroutputstream.close();
            berconstructedoctetstring = new BERConstructedOctetString(bytearrayoutputstream.toByteArray());
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            throw new CMSException("can't find algorithm.", nosuchalgorithmexception);
        }
        catch(InvalidKeyException invalidkeyexception)
        {
            throw new CMSException("key invalid in message.", invalidkeyexception);
        }
        catch(NoSuchPaddingException nosuchpaddingexception)
        {
            throw new CMSException("required padding not supported.", nosuchpaddingexception);
        }
        catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception)
        {
            throw new CMSException("algorithm parameters invalid.", invalidalgorithmparameterexception);
        }
        catch(IOException ioexception)
        {
            throw new CMSException("exception decoding algorithm parameters.", ioexception);
        }
        for(Iterator iterator = recipientInfs.iterator(); iterator.hasNext();)
        {
            CMSEnvelopedGenerator.RecipientInf recipientinf = (CMSEnvelopedGenerator.RecipientInf)iterator.next();
            try
            {
                asn1encodablevector.add(recipientinf.toRecipientInfo(secretkey, s1));
            }
            catch(IOException ioexception1)
            {
                throw new CMSException("encoding error.", ioexception1);
            }
            catch(InvalidKeyException invalidkeyexception1)
            {
                throw new CMSException("key inappropriate for algorithm.", invalidkeyexception1);
            }
            catch(GeneralSecurityException generalsecurityexception)
            {
                throw new CMSException("error making encrypted content.", generalsecurityexception);
            }
        }

        EncryptedContentInfo encryptedcontentinfo = new EncryptedContentInfo(PKCSObjectIdentifiers.data, algorithmidentifier, berconstructedoctetstring);
        ContentInfo contentinfo = new ContentInfo(PKCSObjectIdentifiers.envelopedData, new EnvelopedData(null, new DERSet(asn1encodablevector), encryptedcontentinfo, null));
        return new CMSEnvelopedData(contentinfo);
    }

    public CMSEnvelopedData generate(CMSProcessable cmsprocessable, String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        KeyGenerator keygenerator = CMSEnvelopedHelper.INSTANCE.createSymmetricKeyGenerator(s, s1);
        return generate(cmsprocessable, s, keygenerator, s1);
    }

    public CMSEnvelopedData generate(CMSProcessable cmsprocessable, String s, int i, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        KeyGenerator keygenerator = CMSEnvelopedHelper.INSTANCE.createSymmetricKeyGenerator(s, s1);
        keygenerator.init(i);
        return generate(cmsprocessable, s, keygenerator, s1);
    }
}
