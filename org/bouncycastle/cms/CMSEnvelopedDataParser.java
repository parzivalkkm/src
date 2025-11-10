// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.AlgorithmParameters;
import java.security.NoSuchProviderException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            CMSContentInfoParser, KeyTransRecipientInformation, KEKRecipientInformation, KeyAgreeRecipientInformation, 
//            PasswordRecipientInformation, RecipientInformationStore, CMSException, CMSEnvelopedHelper

public class CMSEnvelopedDataParser extends CMSContentInfoParser
{

    public CMSEnvelopedDataParser(byte abyte0[])
        throws CMSException, IOException
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    public CMSEnvelopedDataParser(InputStream inputstream)
        throws CMSException, IOException
    {
        super(inputstream);
        _attrNotRead = true;
        _envelopedData = new EnvelopedDataParser((ASN1SequenceParser)_contentInfo.getContent(16));
        ASN1SetParser asn1setparser = _envelopedData.getRecipientInfos();
        ArrayList arraylist = new ArrayList();
        ASN1Set asn1set = ASN1Set.getInstance(asn1setparser.getDERObject());
        for(Enumeration enumeration = asn1set.getObjects(); enumeration.hasMoreElements(); arraylist.add(RecipientInfo.getInstance(enumeration.nextElement())));
        EncryptedContentInfoParser encryptedcontentinfoparser = _envelopedData.getEncryptedContentInfo();
        _encAlg = encryptedcontentinfoparser.getContentEncryptionAlgorithm();
        ArrayList arraylist1 = new ArrayList();
        Iterator iterator = arraylist.iterator();
        InputStream inputstream1 = ((ASN1OctetStringParser)encryptedcontentinfoparser.getEncryptedContent(4)).getOctetStream();
        do
        {
            if(!iterator.hasNext())
                break;
            RecipientInfo recipientinfo = (RecipientInfo)iterator.next();
            if(recipientinfo.getInfo() instanceof KeyTransRecipientInfo)
                arraylist1.add(new KeyTransRecipientInformation((KeyTransRecipientInfo)recipientinfo.getInfo(), _encAlg, inputstream1));
            else
            if(recipientinfo.getInfo() instanceof KEKRecipientInfo)
                arraylist1.add(new KEKRecipientInformation((KEKRecipientInfo)recipientinfo.getInfo(), _encAlg, inputstream1));
            else
            if(recipientinfo.getInfo() instanceof KeyAgreeRecipientInfo)
                arraylist1.add(new KeyAgreeRecipientInformation((KeyAgreeRecipientInfo)recipientinfo.getInfo(), _encAlg, inputstream1));
            else
            if(recipientinfo.getInfo() instanceof PasswordRecipientInfo)
                arraylist1.add(new PasswordRecipientInformation((PasswordRecipientInfo)recipientinfo.getInfo(), _encAlg, inputstream1));
        } while(true);
        _recipientInfoStore = new RecipientInformationStore(arraylist1);
    }

    public String getEncryptionAlgOID()
    {
        return _encAlg.getObjectId().toString();
    }

    public byte[] getEncryptionAlgParams()
    {
        return encodeObj(_encAlg.getParameters());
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
        return _recipientInfoStore;
    }

    public AttributeTable getUnprotectedAttributes()
        throws IOException
    {
        if(_unprotectedAttributes == null && _attrNotRead)
        {
            ASN1SetParser asn1setparser = _envelopedData.getUnprotectedAttrs();
            _attrNotRead = false;
            if(asn1setparser != null)
            {
                ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                DEREncodable derencodable;
                while((derencodable = asn1setparser.readObject()) != null) 
                {
                    ASN1SequenceParser asn1sequenceparser = (ASN1SequenceParser)derencodable;
                    asn1encodablevector.add(asn1sequenceparser.getDERObject());
                }
                _unprotectedAttributes = new AttributeTable(new DERSet(asn1encodablevector));
            }
        }
        return _unprotectedAttributes;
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

    RecipientInformationStore _recipientInfoStore;
    EnvelopedDataParser _envelopedData;
    private AlgorithmIdentifier _encAlg;
    private AttributeTable _unprotectedAttributes;
    private boolean _attrNotRead;
}
