// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.OutputStream;
import java.security.*;
import java.security.cert.X509Certificate;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.crypto.SecretKey;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.cms.*;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEGenerator, SMIMEException, SMIMEStreamingProcessor

public class SMIMEEnvelopedGenerator extends SMIMEGenerator
{
    private static class WrappingIOException extends IOException
    {

        public Throwable getCause()
        {
            return cause;
        }

        private Throwable cause;

        WrappingIOException(String s, Throwable throwable)
        {
            super(s);
            cause = throwable;
        }
    }

    private class EnvelopedGenerator extends CMSEnvelopedDataStreamGenerator
    {

        protected OutputStream open(OutputStream outputstream, String s, SecretKey secretkey, AlgorithmParameters algorithmparameters, ASN1EncodableVector asn1encodablevector, String s1)
            throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
        {
            _encryptionOID = s;
            _encKey = secretkey;
            _params = algorithmparameters;
            _recipientInfos = asn1encodablevector;
            return super.open(outputstream, s, secretkey, algorithmparameters, asn1encodablevector, s1);
        }

        OutputStream regenerate(OutputStream outputstream, String s)
            throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
        {
            return super.open(outputstream, _encryptionOID, _encKey, _params, _recipientInfos, s);
        }

        private String _encryptionOID;
        private SecretKey _encKey;
        private AlgorithmParameters _params;
        private ASN1EncodableVector _recipientInfos;

        private EnvelopedGenerator()
        {
        }

    }

    private class ContentEncryptor
        implements SMIMEStreamingProcessor
    {

        public void write(OutputStream outputstream)
            throws IOException
        {
            try
            {
                OutputStream outputstream1;
                if(_firstTime)
                {
                    if(_keySize == 0)
                        outputstream1 = fact.open(outputstream, _encryptionOid, _provider);
                    else
                        outputstream1 = fact.open(outputstream, _encryptionOid, _keySize, _provider);
                    _firstTime = false;
                } else
                {
                    outputstream1 = fact.regenerate(outputstream, _provider);
                }
                _content.writeTo(outputstream1);
                outputstream1.close();
            }
            catch(MessagingException messagingexception)
            {
                throw new WrappingIOException(messagingexception.toString(), messagingexception);
            }
            catch(NoSuchAlgorithmException nosuchalgorithmexception)
            {
                throw new WrappingIOException(nosuchalgorithmexception.toString(), nosuchalgorithmexception);
            }
            catch(NoSuchProviderException nosuchproviderexception)
            {
                throw new WrappingIOException(nosuchproviderexception.toString(), nosuchproviderexception);
            }
            catch(CMSException cmsexception)
            {
                throw new WrappingIOException(cmsexception.toString(), cmsexception);
            }
        }

        private final MimeBodyPart _content;
        private final String _encryptionOid;
        private final int _keySize;
        private final String _provider;
        private boolean _firstTime;

        ContentEncryptor(MimeBodyPart mimebodypart, String s, int i, String s1)
        {
            _firstTime = true;
            _content = mimebodypart;
            _encryptionOid = s;
            _keySize = i;
            _provider = s1;
        }
    }


    public SMIMEEnvelopedGenerator()
    {
        fact = new EnvelopedGenerator();
    }

    public void addKeyTransRecipient(X509Certificate x509certificate)
        throws IllegalArgumentException
    {
        fact.addKeyTransRecipient(x509certificate);
    }

    public void addKeyTransRecipient(PublicKey publickey, byte abyte0[])
        throws IllegalArgumentException
    {
        fact.addKeyTransRecipient(publickey, abyte0);
    }

    public void addKEKRecipient(SecretKey secretkey, byte abyte0[])
        throws IllegalArgumentException
    {
        fact.addKEKRecipient(secretkey, abyte0);
    }

    public void addKeyAgreementRecipient(String s, PrivateKey privatekey, PublicKey publickey, X509Certificate x509certificate, String s1, String s2)
        throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException
    {
        fact.addKeyAgreementRecipient(s, privatekey, publickey, x509certificate, s1, s2);
    }

    public void setBerEncodeRecipients(boolean flag)
    {
        fact.setBEREncodeRecipients(flag);
    }

    private MimeBodyPart make(MimeBodyPart mimebodypart, String s, int i, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        createSymmetricKeyGenerator(s, s1);
        MimeBodyPart mimebodypart1;
        mimebodypart1 = new MimeBodyPart();
        mimebodypart1.setContent(new ContentEncryptor(mimebodypart, s, i, s1), "application/pkcs7-mime; name=\"smime.p7m\"; smime-type=enveloped-data");
        mimebodypart1.addHeader("Content-Type", "application/pkcs7-mime; name=\"smime.p7m\"; smime-type=enveloped-data");
        mimebodypart1.addHeader("Content-Disposition", "attachment; filename=\"smime.p7m\"");
        mimebodypart1.addHeader("Content-Description", "S/MIME Encrypted Message");
        mimebodypart1.addHeader("Content-Transfer-Encoding", encoding);
        return mimebodypart1;
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception putting multi-part together.", messagingexception);
    }

    public MimeBodyPart generate(MimeBodyPart mimebodypart, String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        return make(makeContentBodyPart(mimebodypart), s, 0, s1);
    }

    public MimeBodyPart generate(MimeMessage mimemessage, String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        try
        {
            mimemessage.saveChanges();
        }
        catch(MessagingException messagingexception)
        {
            throw new SMIMEException("unable to save message", messagingexception);
        }
        return make(makeContentBodyPart(mimemessage), s, 0, s1);
    }

    public MimeBodyPart generate(MimeBodyPart mimebodypart, String s, int i, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        return make(makeContentBodyPart(mimebodypart), s, i, s1);
    }

    public MimeBodyPart generate(MimeMessage mimemessage, String s, int i, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        try
        {
            mimemessage.saveChanges();
        }
        catch(MessagingException messagingexception)
        {
            throw new SMIMEException("unable to save message", messagingexception);
        }
        return make(makeContentBodyPart(mimemessage), s, i, s1);
    }

    public static final String DES_EDE3_CBC;
    public static final String RC2_CBC;
    public static final String IDEA_CBC = "1.3.6.1.4.1.188.7.1.1.2";
    public static final String CAST5_CBC = "1.2.840.113533.7.66.10";
    public static final String AES128_CBC;
    public static final String AES192_CBC;
    public static final String AES256_CBC;
    public static final String CAMELLIA128_CBC;
    public static final String CAMELLIA192_CBC;
    public static final String CAMELLIA256_CBC;
    public static final String SEED_CBC;
    public static final String DES_EDE3_WRAP;
    public static final String AES128_WRAP;
    public static final String AES256_WRAP;
    public static final String CAMELLIA128_WRAP;
    public static final String CAMELLIA192_WRAP;
    public static final String CAMELLIA256_WRAP;
    public static final String SEED_WRAP;
    public static final String ECDH_SHA1KDF;
    private static final String ENCRYPTED_CONTENT_TYPE = "application/pkcs7-mime; name=\"smime.p7m\"; smime-type=enveloped-data";
    private EnvelopedGenerator fact;

    static 
    {
        DES_EDE3_CBC = CMSEnvelopedDataGenerator.DES_EDE3_CBC;
        RC2_CBC = CMSEnvelopedDataGenerator.RC2_CBC;
        AES128_CBC = CMSEnvelopedDataGenerator.AES128_CBC;
        AES192_CBC = CMSEnvelopedDataGenerator.AES192_CBC;
        AES256_CBC = CMSEnvelopedDataGenerator.AES256_CBC;
        CAMELLIA128_CBC = CMSEnvelopedDataGenerator.CAMELLIA128_CBC;
        CAMELLIA192_CBC = CMSEnvelopedDataGenerator.CAMELLIA192_CBC;
        CAMELLIA256_CBC = CMSEnvelopedDataGenerator.CAMELLIA256_CBC;
        SEED_CBC = CMSEnvelopedDataGenerator.SEED_CBC;
        DES_EDE3_WRAP = CMSEnvelopedDataGenerator.DES_EDE3_WRAP;
        AES128_WRAP = CMSEnvelopedDataGenerator.AES128_WRAP;
        AES256_WRAP = CMSEnvelopedDataGenerator.AES256_WRAP;
        CAMELLIA128_WRAP = CMSEnvelopedDataGenerator.CAMELLIA128_WRAP;
        CAMELLIA192_WRAP = CMSEnvelopedDataGenerator.CAMELLIA192_WRAP;
        CAMELLIA256_WRAP = CMSEnvelopedDataGenerator.CAMELLIA256_WRAP;
        SEED_WRAP = CMSEnvelopedDataGenerator.SEED_WRAP;
        ECDH_SHA1KDF = CMSEnvelopedDataGenerator.ECDH_SHA1KDF;
        MailcapCommandMap mailcapcommandmap = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
        mailcapcommandmap.addMailcap("application/pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_mime");
        mailcapcommandmap.addMailcap("application/x-pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_mime");
        CommandMap.setDefaultCommandMap(mailcapcommandmap);
    }

}
