// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import java.security.*;
import java.util.Iterator;
import java.util.List;
import javax.crypto.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.cms:
//            CMSEnvelopedGenerator, CMSException, CMSEnvelopedHelper

public class CMSEnvelopedDataStreamGenerator extends CMSEnvelopedGenerator
{
    private class CmsEnvelopedDataOutputStream extends OutputStream
    {

        public void write(int i)
            throws IOException
        {
            _out.write(i);
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            _out.write(abyte0, i, j);
        }

        public void write(byte abyte0[])
            throws IOException
        {
            _out.write(abyte0);
        }

        public void close()
            throws IOException
        {
            _out.close();
            _eiGen.close();
            _envGen.close();
            _cGen.close();
        }

        private CipherOutputStream _out;
        private BERSequenceGenerator _cGen;
        private BERSequenceGenerator _envGen;
        private BERSequenceGenerator _eiGen;

        public CmsEnvelopedDataOutputStream(CipherOutputStream cipheroutputstream, BERSequenceGenerator bersequencegenerator, BERSequenceGenerator bersequencegenerator1, BERSequenceGenerator bersequencegenerator2)
        {
            _out = cipheroutputstream;
            _cGen = bersequencegenerator;
            _envGen = bersequencegenerator1;
            _eiGen = bersequencegenerator2;
        }
    }


    public CMSEnvelopedDataStreamGenerator()
    {
        _originatorInfo = null;
        _unprotectedAttributes = null;
    }

    public void setBufferSize(int i)
    {
        _bufferSize = i;
    }

    public void setBEREncodeRecipients(boolean flag)
    {
        _berEncodeRecipientSet = flag;
    }

    private DERInteger getVersion()
    {
        if(_originatorInfo != null || _unprotectedAttributes != null)
            return new DERInteger(2);
        else
            return new DERInteger(0);
    }

    private OutputStream open(OutputStream outputstream, String s, KeyGenerator keygenerator, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        String s2 = keygenerator.getProvider().getName();
        SecretKey secretkey = keygenerator.generateKey();
        AlgorithmParameters algorithmparameters = generateParameters(s, secretkey, s2);
        Iterator iterator = recipientInfs.iterator();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        while(iterator.hasNext()) 
        {
            CMSEnvelopedGenerator.RecipientInf recipientinf = (CMSEnvelopedGenerator.RecipientInf)iterator.next();
            try
            {
                asn1encodablevector.add(recipientinf.toRecipientInfo(secretkey, s1));
            }
            catch(IOException ioexception)
            {
                throw new CMSException("encoding error.", ioexception);
            }
            catch(InvalidKeyException invalidkeyexception)
            {
                throw new CMSException("key inappropriate for algorithm.", invalidkeyexception);
            }
            catch(GeneralSecurityException generalsecurityexception)
            {
                throw new CMSException("error making encrypted content.", generalsecurityexception);
            }
        }
        return open(outputstream, s, secretkey, algorithmparameters, asn1encodablevector, s2);
    }

    protected OutputStream open(OutputStream outputstream, String s, SecretKey secretkey, AlgorithmParameters algorithmparameters, ASN1EncodableVector asn1encodablevector, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        BERSequenceGenerator bersequencegenerator;
        BERSequenceGenerator bersequencegenerator1;
        BERSequenceGenerator bersequencegenerator2;
        CipherOutputStream cipheroutputstream;
        bersequencegenerator = new BERSequenceGenerator(outputstream);
        bersequencegenerator.addObject(CMSObjectIdentifiers.envelopedData);
        bersequencegenerator1 = new BERSequenceGenerator(bersequencegenerator.getRawOutputStream(), 0, true);
        bersequencegenerator1.addObject(getVersion());
        if(_berEncodeRecipientSet)
            bersequencegenerator1.getRawOutputStream().write((new BERSet(asn1encodablevector)).getEncoded());
        else
            bersequencegenerator1.getRawOutputStream().write((new DERSet(asn1encodablevector)).getEncoded());
        Cipher cipher = CMSEnvelopedHelper.INSTANCE.getSymmetricCipher(s, s1);
        cipher.init(1, secretkey, algorithmparameters);
        bersequencegenerator2 = new BERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        bersequencegenerator2.addObject(PKCSObjectIdentifiers.data);
        if(algorithmparameters == null)
            algorithmparameters = cipher.getParameters();
        AlgorithmIdentifier algorithmidentifier = getAlgorithmIdentifier(s, algorithmparameters);
        bersequencegenerator2.getRawOutputStream().write(algorithmidentifier.getEncoded());
        BEROctetStringGenerator beroctetstringgenerator = new BEROctetStringGenerator(bersequencegenerator2.getRawOutputStream(), 0, false);
        if(_bufferSize != 0)
            cipheroutputstream = new CipherOutputStream(beroctetstringgenerator.getOctetOutputStream(new byte[_bufferSize]), cipher);
        else
            cipheroutputstream = new CipherOutputStream(beroctetstringgenerator.getOctetOutputStream(), cipher);
        return new CmsEnvelopedDataOutputStream(cipheroutputstream, bersequencegenerator, bersequencegenerator1, bersequencegenerator2);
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
        throw new CMSException("exception decoding algorithm parameters.", ((Exception) (obj)));
    }

    public OutputStream open(OutputStream outputstream, String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException, IOException
    {
        KeyGenerator keygenerator = CMSEnvelopedHelper.INSTANCE.createSymmetricKeyGenerator(s, s1);
        return open(outputstream, s, keygenerator, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new CMSException("can't find key generation algorithm.", nosuchalgorithmexception);
    }

    public OutputStream open(OutputStream outputstream, String s, int i, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException, IOException
    {
        KeyGenerator keygenerator;
        keygenerator = CMSEnvelopedHelper.INSTANCE.createSymmetricKeyGenerator(s, s1);
        keygenerator.init(i);
        return open(outputstream, s, keygenerator, s1);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new CMSException("can't find key generation algorithm.", nosuchalgorithmexception);
    }

    private Object _originatorInfo;
    private Object _unprotectedAttributes;
    private int _bufferSize;
    private boolean _berEncodeRecipientSet;
}
