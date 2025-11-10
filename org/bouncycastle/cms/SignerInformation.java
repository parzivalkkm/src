// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DigestInfo;

// Referenced classes of package org.bouncycastle.cms:
//            SignerId, CMSException, CMSSignedHelper, CMSSignedDataGenerator, 
//            CMSProcessable

public class SignerInformation
{

    SignerInformation(SignerInfo signerinfo, DERObjectIdentifier derobjectidentifier, CMSProcessable cmsprocessable, byte abyte0[])
    {
        info = signerinfo;
        sid = new SignerId();
        contentType = derobjectidentifier;
        try
        {
            SignerIdentifier signeridentifier = signerinfo.getSID();
            if(signeridentifier.isTagged())
            {
                ASN1OctetString asn1octetstring = ASN1OctetString.getInstance(signeridentifier.getId());
                sid.setSubjectKeyIdentifier(asn1octetstring.getOctets());
            } else
            {
                IssuerAndSerialNumber issuerandserialnumber = IssuerAndSerialNumber.getInstance(signeridentifier.getId());
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
                asn1outputstream.writeObject(issuerandserialnumber.getName());
                sid.setIssuer(bytearrayoutputstream.toByteArray());
                sid.setSerialNumber(issuerandserialnumber.getSerialNumber().getValue());
            }
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid sid in SignerInfo");
        }
        digestAlgorithm = signerinfo.getDigestAlgorithm();
        signedAttributes = signerinfo.getAuthenticatedAttributes();
        unsignedAttributes = signerinfo.getUnauthenticatedAttributes();
        encryptionAlgorithm = signerinfo.getDigestEncryptionAlgorithm();
        signature = signerinfo.getEncryptedDigest().getOctets();
        content = cmsprocessable;
        hash = abyte0;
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

    public SignerId getSID()
    {
        return sid;
    }

    public int getVersion()
    {
        return info.getVersion().getValue().intValue();
    }

    public String getDigestAlgOID()
    {
        return digestAlgorithm.getObjectId().getId();
    }

    public byte[] getDigestAlgParams()
    {
        return encodeObj(digestAlgorithm.getParameters());
        Exception exception;
        exception;
        throw new RuntimeException("exception getting digest parameters " + exception);
    }

    public byte[] getContentDigest()
    {
        if(resultDigest == null)
            throw new IllegalStateException("method can only be called after verify.");
        else
            return (byte[])resultDigest.clone();
    }

    public String getEncryptionAlgOID()
    {
        return encryptionAlgorithm.getObjectId().getId();
    }

    public byte[] getEncryptionAlgParams()
    {
        return encodeObj(encryptionAlgorithm.getParameters());
        Exception exception;
        exception;
        throw new RuntimeException("exception getting encryption parameters " + exception);
    }

    public AttributeTable getSignedAttributes()
    {
        if(signedAttributes == null)
            return null;
        else
            return new AttributeTable(signedAttributes);
    }

    public AttributeTable getUnsignedAttributes()
    {
        if(unsignedAttributes == null)
            return null;
        else
            return new AttributeTable(unsignedAttributes);
    }

    public byte[] getSignature()
    {
        return (byte[])signature.clone();
    }

    public byte[] getEncodedSignedAttributes()
        throws IOException
    {
        if(signedAttributes != null)
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(signedAttributes);
            return bytearrayoutputstream.toByteArray();
        } else
        {
            return null;
        }
    }

    private boolean doVerify(PublicKey publickey, AttributeTable attributetable, String s)
        throws CMSException, NoSuchAlgorithmException, NoSuchProviderException
    {
        Signature signature1;
        MessageDigest messagedigest;
        String s1 = CMSSignedHelper.INSTANCE.getDigestAlgName(getDigestAlgOID());
        String s2 = s1 + "with" + CMSSignedHelper.INSTANCE.getEncryptionAlgName(getEncryptionAlgOID());
        signature1 = CMSSignedHelper.INSTANCE.getSignatureInstance(s2, s);
        messagedigest = CMSSignedHelper.INSTANCE.getDigestInstance(s1, s);
        signature1.initVerify(publickey);
        if(signedAttributes != null)
            break MISSING_BLOCK_LABEL_160;
        if(content != null)
        {
            content.write(new CMSSignedDataGenerator.SigOutputStream(signature1));
            content.write(new CMSSignedDataGenerator.DigOutputStream(messagedigest));
            resultDigest = messagedigest.digest();
            break MISSING_BLOCK_LABEL_377;
        }
        resultDigest = hash;
        return verifyDigest(hash, publickey, getSignature(), s);
        byte abyte0[];
        if(content != null)
        {
            content.write(new CMSSignedDataGenerator.DigOutputStream(messagedigest));
            abyte0 = messagedigest.digest();
        } else
        {
            abyte0 = hash;
        }
        resultDigest = abyte0;
        Attribute attribute = attributetable.get(CMSAttributes.messageDigest);
        Attribute attribute1 = attributetable.get(CMSAttributes.contentType);
        if(attribute == null)
            throw new SignatureException("no hash for content found in signed attributes");
        if(attribute1 == null)
            throw new SignatureException("no content type id found in signed attributes");
        org.bouncycastle.asn1.DERObject derobject = attribute.getAttrValues().getObjectAt(0).getDERObject();
        if(derobject instanceof ASN1OctetString)
        {
            byte abyte1[] = ((ASN1OctetString)derobject).getOctets();
            if(!MessageDigest.isEqual(abyte0, abyte1))
                throw new SignatureException("content hash found in signed attributes different");
        } else
        if((derobject instanceof DERNull) && abyte0 != null)
            throw new SignatureException("NULL hash found in signed attributes when one expected");
        DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)attribute1.getAttrValues().getObjectAt(0);
        if(!derobjectidentifier.equals(contentType))
            throw new SignatureException("contentType in signed attributes different");
        signature1.update(getEncodedSignedAttributes());
        return signature1.verify(getSignature());
        Object obj;
        obj;
        throw new CMSException("key not appropriate to signature in message.", ((Exception) (obj)));
        obj;
        throw new CMSException("can't process mime object to create signature.", ((Exception) (obj)));
        obj;
        throw new CMSException("invalid signature format in message: " + ((SignatureException) (obj)).getMessage(), ((Exception) (obj)));
    }

    private boolean isNull(DEREncodable derencodable)
    {
        return (derencodable instanceof ASN1Null) || derencodable == null;
    }

    private DigestInfo derDecode(byte abyte0[])
        throws IOException, CMSException
    {
        if(abyte0[0] != 48)
            throw new IOException("not a digest info object");
        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        DigestInfo digestinfo = new DigestInfo((ASN1Sequence)asn1inputstream.readObject());
        if(digestinfo.getEncoded().length != abyte0.length)
            throw new CMSException("malformed RSA signature");
        else
            return digestinfo;
    }

    private boolean verifyDigest(byte abyte0[], PublicKey publickey, byte abyte1[], String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        String s1 = CMSSignedHelper.INSTANCE.getEncryptionAlgName(getEncryptionAlgOID());
        DigestInfo digestinfo;
        if(!s1.equals("RSA"))
            break MISSING_BLOCK_LABEL_119;
        Cipher cipher;
        if(s != null)
            cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding", s);
        else
            cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publickey);
        digestinfo = derDecode(cipher.doFinal(abyte1));
        if(!digestinfo.getAlgorithmId().getObjectId().equals(digestAlgorithm.getObjectId()))
            return false;
        if(!isNull(digestinfo.getAlgorithmId().getParameters()))
            return false;
        byte abyte2[] = digestinfo.getDigest();
        return MessageDigest.isEqual(abyte0, abyte2);
        Signature signature1;
        if(!s1.equals("DSA"))
            break MISSING_BLOCK_LABEL_174;
        if(s != null)
            signature1 = Signature.getInstance("NONEwithDSA", s);
        else
            signature1 = Signature.getInstance("NONEwithDSA", s);
        signature1.initVerify(publickey);
        signature1.update(abyte0);
        return signature1.verify(abyte1);
        try
        {
            throw new CMSException("algorithm: " + s1 + " not supported in base signatures.");
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            throw nosuchalgorithmexception;
        }
        catch(NoSuchProviderException nosuchproviderexception)
        {
            throw nosuchproviderexception;
        }
        catch(GeneralSecurityException generalsecurityexception)
        {
            throw new CMSException("Exception processing signature: " + generalsecurityexception, generalsecurityexception);
        }
        catch(IOException ioexception)
        {
            throw new CMSException("Exception decoding signature: " + ioexception, ioexception);
        }
    }

    public boolean verify(PublicKey publickey, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        return doVerify(publickey, getSignedAttributes(), s);
    }

    public boolean verify(X509Certificate x509certificate, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, CertificateExpiredException, CertificateNotYetValidException, CMSException
    {
        AttributeTable attributetable = getSignedAttributes();
        if(attributetable != null)
        {
            Attribute attribute = attributetable.get(CMSAttributes.signingTime);
            if(attribute != null)
            {
                Time time = Time.getInstance(attribute.getAttrValues().getObjectAt(0).getDERObject());
                x509certificate.checkValidity(time.getDate());
            }
        }
        return doVerify(x509certificate.getPublicKey(), attributetable, s);
    }

    public SignerInfo toSignerInfo()
    {
        return info;
    }

    public static SignerInformation replaceUnsignedAttributes(SignerInformation signerinformation, AttributeTable attributetable)
    {
        SignerInfo signerinfo = signerinformation.info;
        DERSet derset = null;
        if(attributetable != null)
            derset = new DERSet(attributetable.toASN1EncodableVector());
        return new SignerInformation(new SignerInfo(signerinfo.getSID(), signerinfo.getDigestAlgorithm(), signerinfo.getAuthenticatedAttributes(), signerinfo.getDigestEncryptionAlgorithm(), signerinfo.getEncryptedDigest(), derset), signerinformation.contentType, signerinformation.content, null);
    }

    private SignerId sid;
    private SignerInfo info;
    private AlgorithmIdentifier digestAlgorithm;
    private AlgorithmIdentifier encryptionAlgorithm;
    private ASN1Set signedAttributes;
    private ASN1Set unsignedAttributes;
    private CMSProcessable content;
    private byte signature[];
    private DERObjectIdentifier contentType;
    private byte hash[];
    private byte resultDigest[];
}
