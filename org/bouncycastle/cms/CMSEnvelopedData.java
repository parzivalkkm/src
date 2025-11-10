// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.AlgorithmParameters;
import java.security.NoSuchProviderException;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            KeyTransRecipientInformation, KEKRecipientInformation, KeyAgreeRecipientInformation, PasswordRecipientInformation, 
//            RecipientInformationStore, CMSException, CMSUtils, CMSEnvelopedHelper

public class CMSEnvelopedData
{

    public CMSEnvelopedData(byte abyte0[])
        throws CMSException
    {
        this(CMSUtils.readContentInfo(abyte0));
    }

    public CMSEnvelopedData(InputStream inputstream)
        throws CMSException
    {
        this(CMSUtils.readContentInfo(inputstream));
    }

    public CMSEnvelopedData(ContentInfo contentinfo)
        throws CMSException
    {
        contentInfo = contentinfo;
        EnvelopedData envelopeddata = EnvelopedData.getInstance(contentinfo.getContent());
        EncryptedContentInfo encryptedcontentinfo = envelopeddata.getEncryptedContentInfo();
        _encAlg = encryptedcontentinfo.getContentEncryptionAlgorithm();
        ASN1Set asn1set = envelopeddata.getRecipientInfos();
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i != asn1set.size(); i++)
        {
            RecipientInfo recipientinfo = RecipientInfo.getInstance(asn1set.getObjectAt(i));
            DEREncodable derencodable = recipientinfo.getInfo();
            if(derencodable instanceof KeyTransRecipientInfo)
            {
                arraylist.add(new KeyTransRecipientInformation((KeyTransRecipientInfo)derencodable, _encAlg, new ByteArrayInputStream(encryptedcontentinfo.getEncryptedContent().getOctets())));
                continue;
            }
            if(derencodable instanceof KEKRecipientInfo)
            {
                arraylist.add(new KEKRecipientInformation((KEKRecipientInfo)derencodable, _encAlg, new ByteArrayInputStream(encryptedcontentinfo.getEncryptedContent().getOctets())));
                continue;
            }
            if(derencodable instanceof KeyAgreeRecipientInfo)
            {
                arraylist.add(new KeyAgreeRecipientInformation((KeyAgreeRecipientInfo)derencodable, _encAlg, new ByteArrayInputStream(encryptedcontentinfo.getEncryptedContent().getOctets())));
                continue;
            }
            if(derencodable instanceof PasswordRecipientInfo)
                arraylist.add(new PasswordRecipientInformation((PasswordRecipientInfo)derencodable, _encAlg, new ByteArrayInputStream(encryptedcontentinfo.getEncryptedContent().getOctets())));
        }

        encAlg = envelopeddata.getEncryptedContentInfo().getContentEncryptionAlgorithm();
        recipientInfoStore = new RecipientInformationStore(arraylist);
        unprotectedAttributes = envelopeddata.getUnprotectedAttrs();
    }

    private byte[] encodeObj(DEREncodable derencodable)
        throws IOException
    {
        if(derencodable != null)
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
            asn1outputstream.writeObject(derencodable);
            return bytearrayoutputstream.toByteArray();
        } else
        {
            return null;
        }
    }

    public String getEncryptionAlgOID()
    {
        return encAlg.getObjectId().getId();
    }

    public byte[] getEncryptionAlgParams()
    {
        return encodeObj(encAlg.getParameters());
        Exception exception;
        exception;
        throw new RuntimeException("exception getting encryption parameters " + exception);
    }

    public AlgorithmParameters getEncryptionAlgorithmParameters(String s)
        throws CMSException, NoSuchProviderException
    {
        return CMSEnvelopedHelper.INSTANCE.getEncryptionAlgorithmParameters(getEncryptionAlgOID(), getEncryptionAlgParams(), s);
    }

    public RecipientInformationStore getRecipientInfos()
    {
        return recipientInfoStore;
    }

    public AttributeTable getUnprotectedAttributes()
    {
        if(unprotectedAttributes == null)
            return null;
        else
            return new AttributeTable(unprotectedAttributes);
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(contentInfo);
        return bytearrayoutputstream.toByteArray();
    }

    RecipientInformationStore recipientInfoStore;
    ContentInfo contentInfo;
    private AlgorithmIdentifier encAlg;
    private ASN1Set unprotectedAttributes;
    private AlgorithmIdentifier _encAlg;
}
