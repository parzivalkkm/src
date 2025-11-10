// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.*;
import javax.crypto.*;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            RecipientId, CMSException, CMSTypedStream, CMSEnvelopedHelper, 
//            CMSEnvelopedDataGenerator, CMSUtils

public abstract class RecipientInformation
{

    protected RecipientInformation(AlgorithmIdentifier algorithmidentifier, AlgorithmIdentifier algorithmidentifier1, InputStream inputstream)
    {
        _rid = new RecipientId();
        _encAlg = algorithmidentifier;
        _keyEncAlg = algorithmidentifier1;
        _data = inputstream;
    }

    public RecipientId getRID()
    {
        return _rid;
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

    public String getKeyEncryptionAlgOID()
    {
        return _keyEncAlg.getObjectId().getId();
    }

    public byte[] getKeyEncryptionAlgParams()
    {
        return encodeObj(_keyEncAlg.getParameters());
        Exception exception;
        exception;
        throw new RuntimeException("exception getting encryption parameters " + exception);
    }

    public AlgorithmParameters getKeyEncryptionAlgorithmParameters(String s)
        throws CMSException, NoSuchProviderException
    {
        byte abyte0[] = encodeObj(_keyEncAlg.getParameters());
        if(abyte0 == null)
            return null;
        AlgorithmParameters algorithmparameters;
        algorithmparameters = CMSEnvelopedHelper.INSTANCE.createAlgorithmParameters(getKeyEncryptionAlgOID(), s);
        algorithmparameters.init(abyte0, "ASN.1");
        return algorithmparameters;
        Object obj;
        obj;
        throw new CMSException("can't find parameters for algorithm", ((Exception) (obj)));
        obj;
        throw new CMSException("can't find parse parameters", ((Exception) (obj)));
    }

    protected CMSTypedStream getContentFromSessionKey(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        String s1 = _encAlg.getObjectId().getId();
        Cipher cipher;
        cipher = CMSEnvelopedHelper.INSTANCE.getSymmetricCipher(s1, s);
        ASN1Object asn1object = (ASN1Object)_encAlg.getParameters();
        if(asn1object != null && !asn1Null.equals(asn1object))
        {
            AlgorithmParameters algorithmparameters = CMSEnvelopedHelper.INSTANCE.createAlgorithmParameters(s1, cipher.getProvider().getName());
            algorithmparameters.init(asn1object.getEncoded(), "ASN.1");
            cipher.init(2, key, algorithmparameters);
        } else
        if(s1.equals(CMSEnvelopedDataGenerator.DES_EDE3_CBC) || s1.equals("1.3.6.1.4.1.188.7.1.1.2") || s1.equals("1.2.840.113533.7.66.10"))
            cipher.init(2, key, new IvParameterSpec(new byte[8]));
        else
            cipher.init(2, key);
        return new CMSTypedStream(new CipherInputStream(_data, cipher));
        Object obj;
        obj;
        throw new CMSException("can't find algorithm.", ((Exception) (obj)));
        obj;
        throw new CMSException("key invalid in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("required padding not supported.", ((Exception) (obj)));
        obj;
        throw new CMSException("algorithm parameters invalid.", ((Exception) (obj)));
        obj;
        throw new CMSException("error decoding algorithm parameters.", ((Exception) (obj)));
    }

    public byte[] getContent(Key key, String s)
        throws CMSException, NoSuchProviderException
    {
        if(_data instanceof ByteArrayInputStream)
            _data.reset();
        return CMSUtils.streamToByteArray(getContentStream(key, s).getContentStream());
        IOException ioexception;
        ioexception;
        throw new RuntimeException("unable to parse internal stream: " + ioexception);
    }

    public abstract CMSTypedStream getContentStream(Key key, String s)
        throws CMSException, NoSuchProviderException;

    private static final ASN1Null asn1Null = new DERNull();
    protected RecipientId _rid;
    protected AlgorithmIdentifier _encAlg;
    protected AlgorithmIdentifier _keyEncAlg;
    protected InputStream _data;

}
