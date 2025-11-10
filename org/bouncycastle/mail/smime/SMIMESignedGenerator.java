// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.OutputStream;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.internet.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.cms.*;
import org.bouncycastle.mail.smime.util.CRLFOutputStream;
import org.bouncycastle.x509.X509Store;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEGenerator, SMIMEException, SMIMEStreamingProcessor, SMIMEUtil

public class SMIMESignedGenerator extends SMIMEGenerator
{
    private class ContentSigner
        implements SMIMEStreamingProcessor
    {

        protected CMSSignedDataStreamGenerator getGenerator()
            throws CMSException, CertStoreException, InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException
        {
            CMSSignedDataStreamGenerator cmssigneddatastreamgenerator = new CMSSignedDataStreamGenerator();
            for(Iterator iterator = _certStores.iterator(); iterator.hasNext(); cmssigneddatastreamgenerator.addCertificatesAndCRLs((CertStore)iterator.next()));
            for(Iterator iterator1 = _attributeCerts.iterator(); iterator1.hasNext(); cmssigneddatastreamgenerator.addAttributeCertificates((X509Store)iterator1.next()));
            Signer signer;
            for(Iterator iterator2 = _signers.iterator(); iterator2.hasNext(); cmssigneddatastreamgenerator.addSigner(signer.getKey(), signer.getCert(), signer.getDigestOID(), signer.getSignedAttr(), signer.getUnsignedAttr(), _provider))
                signer = (Signer)iterator2.next();

            cmssigneddatastreamgenerator.addSigners(new SignerInformationStore(_oldSigners));
            return cmssigneddatastreamgenerator;
        }

        private void writeBodyPart(OutputStream outputstream, MimeBodyPart mimebodypart)
            throws IOException, MessagingException
        {
            if(mimebodypart.getContent() instanceof Multipart)
            {
                Multipart multipart = (Multipart)mimebodypart.getContent();
                ContentType contenttype = new ContentType(multipart.getContentType());
                String s = "--" + contenttype.getParameter("boundary");
                SMIMEUtil.LineOutputStream lineoutputstream = new SMIMEUtil.LineOutputStream(outputstream);
                for(Enumeration enumeration = mimebodypart.getAllHeaderLines(); enumeration.hasMoreElements(); lineoutputstream.writeln((String)enumeration.nextElement()));
                lineoutputstream.writeln();
                SMIMEUtil.outputPreamble(lineoutputstream, mimebodypart, s);
                for(int i = 0; i < multipart.getCount(); i++)
                {
                    lineoutputstream.writeln(s);
                    writeBodyPart(outputstream, (MimeBodyPart)multipart.getBodyPart(i));
                    lineoutputstream.writeln();
                }

                lineoutputstream.writeln(s + "--");
            } else
            {
                if(SMIMEUtil.isCanonicalisationRequired(mimebodypart, _defaultContentTransferEncoding))
                    outputstream = new CRLFOutputStream(outputstream);
                mimebodypart.writeTo(outputstream);
            }
        }

        public void write(OutputStream outputstream)
            throws IOException
        {
            try
            {
                CMSSignedDataStreamGenerator cmssigneddatastreamgenerator = getGenerator();
                OutputStream outputstream1 = cmssigneddatastreamgenerator.open(outputstream, _encapsulate);
                if(_content != null)
                    if(!_encapsulate)
                        writeBodyPart(outputstream1, _content);
                    else
                        _content.writeTo(outputstream1);
                outputstream1.close();
                _digests = cmssigneddatastreamgenerator.getGeneratedDigests();
            }
            catch(MessagingException messagingexception)
            {
                throw new IOException(messagingexception.toString());
            }
            catch(NoSuchAlgorithmException nosuchalgorithmexception)
            {
                throw new IOException(nosuchalgorithmexception.toString());
            }
            catch(NoSuchProviderException nosuchproviderexception)
            {
                throw new IOException(nosuchproviderexception.toString());
            }
            catch(CMSException cmsexception)
            {
                throw new IOException(cmsexception.toString());
            }
            catch(InvalidKeyException invalidkeyexception)
            {
                throw new IOException(invalidkeyexception.toString());
            }
            catch(CertStoreException certstoreexception)
            {
                throw new IOException(certstoreexception.toString());
            }
        }

        private final MimeBodyPart _content;
        private final boolean _encapsulate;
        private final String _provider;

        ContentSigner(MimeBodyPart mimebodypart, boolean flag, String s)
        {
            _content = mimebodypart;
            _encapsulate = flag;
            _provider = s;
        }
    }

    private class Signer
    {

        public X509Certificate getCert()
        {
            return cert;
        }

        public String getDigestOID()
        {
            return digestOID;
        }

        public PrivateKey getKey()
        {
            return key;
        }

        public AttributeTable getSignedAttr()
        {
            return signedAttr;
        }

        public AttributeTable getUnsignedAttr()
        {
            return unsignedAttr;
        }

        final PrivateKey key;
        final X509Certificate cert;
        final String digestOID;
        final AttributeTable signedAttr;
        final AttributeTable unsignedAttr;

        Signer(PrivateKey privatekey, X509Certificate x509certificate, String s, AttributeTable attributetable, AttributeTable attributetable1)
        {
            key = privatekey;
            cert = x509certificate;
            digestOID = s;
            signedAttr = attributetable;
            unsignedAttr = attributetable1;
        }
    }


    public SMIMESignedGenerator()
    {
        _certStores = new ArrayList();
        _signers = new ArrayList();
        _oldSigners = new ArrayList();
        _attributeCerts = new ArrayList();
        _digests = new HashMap();
        _defaultContentTransferEncoding = "7bit";
    }

    public SMIMESignedGenerator(String s)
    {
        _certStores = new ArrayList();
        _signers = new ArrayList();
        _oldSigners = new ArrayList();
        _attributeCerts = new ArrayList();
        _digests = new HashMap();
        _defaultContentTransferEncoding = s;
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s)
        throws IllegalArgumentException
    {
        _signers.add(new Signer(privatekey, x509certificate, s, null, null));
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, AttributeTable attributetable, AttributeTable attributetable1)
        throws IllegalArgumentException
    {
        _signers.add(new Signer(privatekey, x509certificate, s, attributetable, attributetable1));
    }

    public void addSigners(SignerInformationStore signerinformationstore)
    {
        for(Iterator iterator = signerinformationstore.getSigners().iterator(); iterator.hasNext(); _oldSigners.add(iterator.next()));
    }

    public void addCertificatesAndCRLs(CertStore certstore)
        throws CertStoreException, SMIMEException
    {
        _certStores.add(certstore);
    }

    public void addAttributeCertificates(X509Store x509store)
        throws CMSException
    {
        _attributeCerts.add(x509store);
    }

    private void addHashHeader(StringBuffer stringbuffer, List list)
    {
        int i = 0;
        Iterator iterator = list.iterator();
        HashSet hashset = new HashSet();
        while(iterator.hasNext()) 
        {
            Signer signer = (Signer)iterator.next();
            if(signer.getDigestOID().equals(DIGEST_SHA1))
                hashset.add("sha1");
            else
            if(signer.getDigestOID().equals(DIGEST_MD5))
                hashset.add("md5");
            else
            if(signer.getDigestOID().equals(DIGEST_SHA224))
                hashset.add("sha224");
            else
            if(signer.getDigestOID().equals(DIGEST_SHA256))
                hashset.add("sha256");
            else
            if(signer.getDigestOID().equals(DIGEST_SHA384))
                hashset.add("sha384");
            else
            if(signer.getDigestOID().equals(DIGEST_SHA512))
                hashset.add("sha512");
            else
            if(signer.getDigestOID().equals(DIGEST_GOST3411))
                hashset.add("gostr3411-94");
            else
                hashset.add("unknown");
        }
        for(Iterator iterator1 = hashset.iterator(); iterator1.hasNext();)
        {
            String s = (String)iterator1.next();
            if(i == 0)
            {
                if(hashset.size() != 1)
                    stringbuffer.append("; micalg=\"");
                else
                    stringbuffer.append("; micalg=");
            } else
            {
                stringbuffer.append(',');
            }
            stringbuffer.append(s);
            i++;
        }

        if(i != 0 && hashset.size() != 1)
            stringbuffer.append('"');
    }

    private MimeMultipart make(MimeBodyPart mimebodypart, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        MimeMultipart mimemultipart;
        MimeBodyPart mimebodypart1 = new MimeBodyPart();
        mimebodypart1.setContent(new ContentSigner(mimebodypart, false, s), "application/pkcs7-signature; name=smime.p7s; smime-type=signed-data");
        mimebodypart1.addHeader("Content-Type", "application/pkcs7-signature; name=smime.p7s; smime-type=signed-data");
        mimebodypart1.addHeader("Content-Disposition", "attachment; filename=\"smime.p7s\"");
        mimebodypart1.addHeader("Content-Description", "S/MIME Cryptographic Signature");
        mimebodypart1.addHeader("Content-Transfer-Encoding", encoding);
        StringBuffer stringbuffer = new StringBuffer("signed; protocol=\"application/pkcs7-signature\"");
        addHashHeader(stringbuffer, _signers);
        mimemultipart = new MimeMultipart(stringbuffer.toString());
        mimemultipart.addBodyPart(mimebodypart);
        mimemultipart.addBodyPart(mimebodypart1);
        return mimemultipart;
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception putting multi-part together.", messagingexception);
    }

    private MimeBodyPart makeEncapsulated(MimeBodyPart mimebodypart, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        MimeBodyPart mimebodypart1;
        mimebodypart1 = new MimeBodyPart();
        mimebodypart1.setContent(new ContentSigner(mimebodypart, true, s), "application/pkcs7-mime; name=smime.p7m; smime-type=signed-data");
        mimebodypart1.addHeader("Content-Type", "application/pkcs7-mime; name=smime.p7m; smime-type=signed-data");
        mimebodypart1.addHeader("Content-Disposition", "attachment; filename=\"smime.p7m\"");
        mimebodypart1.addHeader("Content-Description", "S/MIME Cryptographic Signed Data");
        mimebodypart1.addHeader("Content-Transfer-Encoding", encoding);
        return mimebodypart1;
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception putting body part together.", messagingexception);
    }

    public Map getGeneratedDigests()
    {
        return new HashMap(_digests);
    }

    public MimeMultipart generate(MimeBodyPart mimebodypart, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        return make(makeContentBodyPart(mimebodypart), s);
    }

    public MimeMultipart generate(MimeMessage mimemessage, String s)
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
        return make(makeContentBodyPart(mimemessage), s);
    }

    public MimeBodyPart generateEncapsulated(MimeBodyPart mimebodypart, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, SMIMEException
    {
        return makeEncapsulated(makeContentBodyPart(mimebodypart), s);
    }

    public MimeBodyPart generateEncapsulated(MimeMessage mimemessage, String s)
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
        return makeEncapsulated(makeContentBodyPart(mimemessage), s);
    }

    public MimeBodyPart generateCertificateManagement(String s)
        throws SMIMEException, NoSuchProviderException
    {
        MimeBodyPart mimebodypart;
        mimebodypart = new MimeBodyPart();
        mimebodypart.setContent(new ContentSigner(null, true, s), "application/pkcs7-mime; name=smime.p7c; smime-type=certs-only");
        mimebodypart.addHeader("Content-Type", "application/pkcs7-mime; name=smime.p7c; smime-type=certs-only");
        mimebodypart.addHeader("Content-Disposition", "attachment; filename=\"smime.p7c\"");
        mimebodypart.addHeader("Content-Description", "S/MIME Certificate Management Message");
        mimebodypart.addHeader("Content-Transfer-Encoding", encoding);
        return mimebodypart;
        MessagingException messagingexception;
        messagingexception;
        throw new SMIMEException("exception putting body part together.", messagingexception);
    }

    public static final String DIGEST_SHA1;
    public static final String DIGEST_MD5;
    public static final String DIGEST_SHA224;
    public static final String DIGEST_SHA256;
    public static final String DIGEST_SHA384;
    public static final String DIGEST_SHA512;
    public static final String DIGEST_GOST3411;
    public static final String DIGEST_RIPEMD128;
    public static final String DIGEST_RIPEMD160;
    public static final String DIGEST_RIPEMD256;
    public static final String ENCRYPTION_RSA;
    public static final String ENCRYPTION_DSA;
    public static final String ENCRYPTION_ECDSA;
    public static final String ENCRYPTION_RSA_PSS;
    public static final String ENCRYPTION_GOST3410;
    public static final String ENCRYPTION_ECGOST3410;
    private static final String CERTIFICATE_MANAGEMENT_CONTENT = "application/pkcs7-mime; name=smime.p7c; smime-type=certs-only";
    private static final String DETACHED_SIGNATURE_TYPE = "application/pkcs7-signature; name=smime.p7s; smime-type=signed-data";
    private static final String ENCAPSULATED_SIGNED_CONTENT_TYPE = "application/pkcs7-mime; name=smime.p7m; smime-type=signed-data";
    private final String _defaultContentTransferEncoding;
    private List _certStores;
    private List _signers;
    private List _oldSigners;
    private List _attributeCerts;
    private Map _digests;

    static 
    {
        DIGEST_SHA1 = OIWObjectIdentifiers.idSHA1.getId();
        DIGEST_MD5 = PKCSObjectIdentifiers.md5.getId();
        DIGEST_SHA224 = NISTObjectIdentifiers.id_sha224.getId();
        DIGEST_SHA256 = NISTObjectIdentifiers.id_sha256.getId();
        DIGEST_SHA384 = NISTObjectIdentifiers.id_sha384.getId();
        DIGEST_SHA512 = NISTObjectIdentifiers.id_sha512.getId();
        DIGEST_GOST3411 = CryptoProObjectIdentifiers.gostR3411.getId();
        DIGEST_RIPEMD128 = TeleTrusTObjectIdentifiers.ripemd128.getId();
        DIGEST_RIPEMD160 = TeleTrusTObjectIdentifiers.ripemd160.getId();
        DIGEST_RIPEMD256 = TeleTrusTObjectIdentifiers.ripemd256.getId();
        ENCRYPTION_RSA = PKCSObjectIdentifiers.rsaEncryption.getId();
        ENCRYPTION_DSA = X9ObjectIdentifiers.id_dsa_with_sha1.getId();
        ENCRYPTION_ECDSA = X9ObjectIdentifiers.ecdsa_with_SHA1.getId();
        ENCRYPTION_RSA_PSS = PKCSObjectIdentifiers.id_RSASSA_PSS.getId();
        ENCRYPTION_GOST3410 = CryptoProObjectIdentifiers.gostR3410_94.getId();
        ENCRYPTION_ECGOST3410 = CryptoProObjectIdentifiers.gostR3410_2001.getId();
        MailcapCommandMap mailcapcommandmap = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
        mailcapcommandmap.addMailcap("application/pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_signature");
        mailcapcommandmap.addMailcap("application/pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_mime");
        mailcapcommandmap.addMailcap("application/x-pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_signature");
        mailcapcommandmap.addMailcap("application/x-pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_mime");
        mailcapcommandmap.addMailcap("multipart/signed;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.multipart_signed");
        CommandMap.setDefaultCommandMap(mailcapcommandmap);
    }






}
