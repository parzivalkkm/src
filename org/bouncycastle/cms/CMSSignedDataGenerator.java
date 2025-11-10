// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.*;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.TBSCertificateStructure;

// Referenced classes of package org.bouncycastle.cms:
//            CMSSignedGenerator, DefaultSignedAttributeTableGenerator, SimpleAttributeTableGenerator, SignerInformation, 
//            CMSException, CMSSignedData, CMSUtils, CMSProcessable, 
//            CMSAttributeTableGenerator, CMSSignedHelper

public class CMSSignedDataGenerator extends CMSSignedGenerator
{
    private class SignerInf
    {

        PrivateKey getKey()
        {
            return key;
        }

        X509Certificate getCertificate()
        {
            return cert;
        }

        String getDigestAlgOID()
        {
            return digestOID;
        }

        byte[] getDigestAlgParams()
        {
            return null;
        }

        String getEncryptionAlgOID()
        {
            return encOID;
        }

        CMSAttributeTableGenerator getSignedAttributes()
        {
            return sAttr;
        }

        CMSAttributeTableGenerator getUnsignedAttributes()
        {
            return unsAttr;
        }

        SignerInfo toSignerInfo(DERObjectIdentifier derobjectidentifier, CMSProcessable cmsprocessable, String s, boolean flag)
            throws IOException, SignatureException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException, CertificateEncodingException, CMSException
        {
            AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier(getDigestAlgOID()), new DERNull());
            AlgorithmIdentifier algorithmidentifier1 = getEncAlgorithmIdentifier(getEncryptionAlgOID());
            String s1 = CMSSignedHelper.INSTANCE.getDigestAlgName(digestOID);
            String s2 = s1 + "with" + CMSSignedHelper.INSTANCE.getEncryptionAlgName(encOID);
            Signature signature = CMSSignedHelper.INSTANCE.getSignatureInstance(s2, s);
            MessageDigest messagedigest = CMSSignedHelper.INSTANCE.getDigestInstance(s1, s);
            byte abyte0[] = null;
            if(cmsprocessable != null)
            {
                cmsprocessable.write(new DigOutputStream(messagedigest));
                abyte0 = messagedigest.digest();
                _digests.put(digestOID, abyte0.clone());
            }
            AttributeTable attributetable;
            if(flag)
            {
                Map map = getBaseParameters(derobjectidentifier, algorithmidentifier, abyte0);
                attributetable = sAttr == null ? null : sAttr.getAttributes(Collections.unmodifiableMap(map));
            } else
            {
                attributetable = baseSignedTable;
            }
            org.bouncycastle.asn1.ASN1Set asn1set = getAttributeSet(attributetable);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            if(asn1set != null)
            {
                DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
                deroutputstream.writeObject(asn1set);
            } else
            {
                cmsprocessable.write(bytearrayoutputstream);
            }
            signature.initSign(key);
            signature.update(bytearrayoutputstream.toByteArray());
            DEROctetString deroctetstring = new DEROctetString(signature.sign());
            Map map1 = getBaseParameters(derobjectidentifier, algorithmidentifier, abyte0);
            map1.put("encryptedDigest", deroctetstring.getOctets().clone());
            AttributeTable attributetable1 = unsAttr == null ? null : unsAttr.getAttributes(Collections.unmodifiableMap(map1));
            org.bouncycastle.asn1.ASN1Set asn1set1 = getAttributeSet(attributetable1);
            X509Certificate x509certificate = getCertificate();
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(x509certificate.getTBSCertificate());
            ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
            TBSCertificateStructure tbscertificatestructure = TBSCertificateStructure.getInstance(asn1inputstream.readObject());
            IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(tbscertificatestructure.getIssuer(), tbscertificatestructure.getSerialNumber().getValue());
            return new SignerInfo(new SignerIdentifier(issuerandserialnumber), algorithmidentifier, asn1set, algorithmidentifier1, deroctetstring, asn1set1);
        }

        PrivateKey key;
        X509Certificate cert;
        String digestOID;
        String encOID;
        CMSAttributeTableGenerator sAttr;
        CMSAttributeTableGenerator unsAttr;
        AttributeTable baseSignedTable;

        SignerInf(PrivateKey privatekey, X509Certificate x509certificate, String s, String s1)
        {
            key = privatekey;
            cert = x509certificate;
            digestOID = s;
            encOID = s1;
        }

        SignerInf(PrivateKey privatekey, X509Certificate x509certificate, String s, String s1, CMSAttributeTableGenerator cmsattributetablegenerator, CMSAttributeTableGenerator cmsattributetablegenerator1, 
                AttributeTable attributetable)
        {
            key = privatekey;
            cert = x509certificate;
            digestOID = s;
            encOID = s1;
            sAttr = cmsattributetablegenerator;
            unsAttr = cmsattributetablegenerator1;
            baseSignedTable = attributetable;
        }
    }

    static class SigOutputStream extends OutputStream
    {

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            try
            {
                sig.update(abyte0, i, j);
            }
            catch(SignatureException signatureexception)
            {
                throw new IOException("signature problem: " + signatureexception);
            }
        }

        public void write(int i)
            throws IOException
        {
            try
            {
                sig.update((byte)i);
            }
            catch(SignatureException signatureexception)
            {
                throw new IOException("signature problem: " + signatureexception);
            }
        }

        Signature sig;

        public SigOutputStream(Signature signature)
        {
            sig = signature;
        }
    }

    static class DigOutputStream extends OutputStream
    {

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            dig.update(abyte0, i, j);
        }

        public void write(int i)
            throws IOException
        {
            dig.update((byte)i);
        }

        MessageDigest dig;

        public DigOutputStream(MessageDigest messagedigest)
        {
            dig = messagedigest;
        }
    }


    public CMSSignedDataGenerator()
    {
        signerInfs = new ArrayList();
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s)
        throws IllegalArgumentException
    {
        String s1 = getEncOID(privatekey, s);
        signerInfs.add(new SignerInf(privatekey, x509certificate, s, s1, new DefaultSignedAttributeTableGenerator(), null, null));
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, AttributeTable attributetable, AttributeTable attributetable1)
        throws IllegalArgumentException
    {
        String s1 = getEncOID(privatekey, s);
        signerInfs.add(new SignerInf(privatekey, x509certificate, s, s1, new DefaultSignedAttributeTableGenerator(attributetable), new SimpleAttributeTableGenerator(attributetable1), attributetable));
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, CMSAttributeTableGenerator cmsattributetablegenerator, CMSAttributeTableGenerator cmsattributetablegenerator1)
        throws IllegalArgumentException
    {
        String s1 = getEncOID(privatekey, s);
        signerInfs.add(new SignerInf(privatekey, x509certificate, s, s1, cmsattributetablegenerator, cmsattributetablegenerator1, null));
    }

    private DERObject makeObj(byte abyte0[])
        throws IOException
    {
        if(abyte0 == null)
        {
            return null;
        } else
        {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
            return asn1inputstream.readObject();
        }
    }

    private AlgorithmIdentifier makeAlgId(String s, byte abyte0[])
        throws IOException
    {
        if(abyte0 != null)
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), makeObj(abyte0));
        else
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), new DERNull());
    }

    public CMSSignedData generate(CMSProcessable cmsprocessable, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        return generate(cmsprocessable, false, s);
    }

    public CMSSignedData generate(String s, CMSProcessable cmsprocessable, boolean flag, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        return generate(s, cmsprocessable, flag, s1, true);
    }

    public CMSSignedData generate(String s, CMSProcessable cmsprocessable, boolean flag, String s1, boolean flag1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        DERObjectIdentifier derobjectidentifier = new DERObjectIdentifier(s);
        _digests.clear();
        SignerInformation signerinformation;
        for(Iterator iterator = _signers.iterator(); iterator.hasNext(); asn1encodablevector1.add(signerinformation.toSignerInfo()))
        {
            signerinformation = (SignerInformation)iterator.next();
            AlgorithmIdentifier algorithmidentifier;
            try
            {
                algorithmidentifier = makeAlgId(signerinformation.getDigestAlgOID(), signerinformation.getDigestAlgParams());
            }
            catch(IOException ioexception)
            {
                throw new CMSException("encoding error.", ioexception);
            }
            asn1encodablevector.add(algorithmidentifier);
        }

        for(Iterator iterator1 = signerInfs.iterator(); iterator1.hasNext();)
        {
            SignerInf signerinf = (SignerInf)iterator1.next();
            try
            {
                AlgorithmIdentifier algorithmidentifier1 = makeAlgId(signerinf.getDigestAlgOID(), signerinf.getDigestAlgParams());
                asn1encodablevector.add(algorithmidentifier1);
                asn1encodablevector1.add(signerinf.toSignerInfo(derobjectidentifier, cmsprocessable, s1, flag1));
            }
            catch(IOException ioexception1)
            {
                throw new CMSException("encoding error.", ioexception1);
            }
            catch(InvalidKeyException invalidkeyexception)
            {
                throw new CMSException("key inappropriate for signature.", invalidkeyexception);
            }
            catch(SignatureException signatureexception)
            {
                throw new CMSException("error creating signature.", signatureexception);
            }
            catch(CertificateEncodingException certificateencodingexception)
            {
                throw new CMSException("error creating sid.", certificateencodingexception);
            }
        }

        org.bouncycastle.asn1.ASN1Set asn1set = null;
        if(_certs.size() != 0)
            asn1set = CMSUtils.createBerSetFromList(_certs);
        org.bouncycastle.asn1.ASN1Set asn1set1 = null;
        if(_crls.size() != 0)
            asn1set1 = CMSUtils.createBerSetFromList(_crls);
        ContentInfo contentinfo;
        if(flag)
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            try
            {
                cmsprocessable.write(bytearrayoutputstream);
            }
            catch(IOException ioexception2)
            {
                throw new CMSException("encapsulation error.", ioexception2);
            }
            BERConstructedOctetString berconstructedoctetstring = new BERConstructedOctetString(bytearrayoutputstream.toByteArray());
            contentinfo = new ContentInfo(derobjectidentifier, berconstructedoctetstring);
        } else
        {
            contentinfo = new ContentInfo(derobjectidentifier, null);
        }
        SignedData signeddata = new SignedData(new DERSet(asn1encodablevector), contentinfo, asn1set, asn1set1, new DERSet(asn1encodablevector1));
        ContentInfo contentinfo1 = new ContentInfo(PKCSObjectIdentifiers.signedData, signeddata);
        return new CMSSignedData(cmsprocessable, contentinfo1);
    }

    public CMSSignedData generate(CMSProcessable cmsprocessable, boolean flag, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        return generate(DATA, cmsprocessable, flag, s);
    }

    List signerInfs;
}
