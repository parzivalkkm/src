// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.TBSCertificateStructure;

// Referenced classes of package org.bouncycastle.cms:
//            CMSSignedGenerator, DefaultSignedAttributeTableGenerator, CMSAttributeTableGenerator, SimpleAttributeTableGenerator, 
//            SignerInformation, CMSSignedHelper, CMSUtils

public class CMSSignedDataStreamGenerator extends CMSSignedGenerator
{
    private class CmsSignedDataOutputStream extends OutputStream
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
            _digests.clear();
            if(_certs.size() != 0)
            {
                org.bouncycastle.asn1.ASN1Set asn1set = CMSUtils.createBerSetFromList(_certs);
                _sigGen.getRawOutputStream().write((new BERTaggedObject(false, 0, asn1set)).getEncoded());
            }
            if(_crls.size() != 0)
            {
                org.bouncycastle.asn1.ASN1Set asn1set1 = CMSUtils.createBerSetFromList(_crls);
                _sigGen.getRawOutputStream().write((new BERTaggedObject(false, 1, asn1set1)).getEncoded());
            }
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            SignerInformation signerinformation;
            for(Iterator iterator = _signers.iterator(); iterator.hasNext(); asn1encodablevector.add(signerinformation.toSignerInfo()))
                signerinformation = (SignerInformation)iterator.next();

            for(Iterator iterator1 = _signerInfs.iterator(); iterator1.hasNext();)
            {
                SignerInf signerinf = (SignerInf)iterator1.next();
                try
                {
                    asn1encodablevector.add(signerinf.toSignerInfo(_contentOID));
                }
                catch(IOException ioexception)
                {
                    throw new IOException("encoding error." + ioexception);
                }
                catch(SignatureException signatureexception)
                {
                    throw new IOException("error creating signature." + signatureexception);
                }
                catch(CertificateEncodingException certificateencodingexception)
                {
                    throw new IOException("error creating sid." + certificateencodingexception);
                }
            }

            _sigGen.getRawOutputStream().write((new DERSet(asn1encodablevector)).getEncoded());
            _sigGen.close();
            _sGen.close();
        }

        private OutputStream _out;
        private DERObjectIdentifier _contentOID;
        private BERSequenceGenerator _sGen;
        private BERSequenceGenerator _sigGen;
        private BERSequenceGenerator _eiGen;

        public CmsSignedDataOutputStream(OutputStream outputstream, String s, BERSequenceGenerator bersequencegenerator, BERSequenceGenerator bersequencegenerator1, BERSequenceGenerator bersequencegenerator2)
        {
            _out = outputstream;
            _contentOID = new DERObjectIdentifier(s);
            _sGen = bersequencegenerator;
            _sigGen = bersequencegenerator1;
            _eiGen = bersequencegenerator2;
        }
    }

    private class TeeOutputStream extends OutputStream
    {

        public void write(byte abyte0[])
            throws IOException
        {
            s1.write(abyte0);
            s2.write(abyte0);
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
            s1.write(abyte0, i, j);
            s2.write(abyte0, i, j);
        }

        public void write(int i)
            throws IOException
        {
            s1.write(i);
            s2.write(i);
        }

        public void close()
            throws IOException
        {
            s1.close();
            s2.close();
        }

        private OutputStream s1;
        private OutputStream s2;

        public TeeOutputStream(OutputStream outputstream, OutputStream outputstream1)
        {
            s1 = outputstream;
            s2 = outputstream1;
        }
    }

    private class NullOutputStream extends OutputStream
    {

        public void write(byte abyte0[])
            throws IOException
        {
        }

        public void write(byte abyte0[], int i, int j)
            throws IOException
        {
        }

        public void write(int i)
            throws IOException
        {
        }

        private NullOutputStream()
        {
        }

    }

    private class SignerInf
    {

        PrivateKey getKey()
        {
            return _key;
        }

        X509Certificate getCertificate()
        {
            return _cert;
        }

        String getDigestAlgOID()
        {
            return _digestOID;
        }

        byte[] getDigestAlgParams()
        {
            return null;
        }

        String getEncryptionAlgOID()
        {
            return _encOID;
        }

        SignerInfo toSignerInfo(DERObjectIdentifier derobjectidentifier)
            throws IOException, SignatureException, CertificateEncodingException
        {
            AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier(getDigestAlgOID()), new DERNull());
            AlgorithmIdentifier algorithmidentifier1 = getEncAlgorithmIdentifier(getEncryptionAlgOID());
            byte abyte0[] = _digest.digest();
            _digests.put(_digestOID, abyte0.clone());
            Map map = getBaseParameters(derobjectidentifier, algorithmidentifier, abyte0);
            AttributeTable attributetable = _sAttr == null ? null : _sAttr.getAttributes(Collections.unmodifiableMap(map));
            org.bouncycastle.asn1.ASN1Set asn1set = getAttributeSet(attributetable);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            if(asn1set != null)
            {
                DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
                deroutputstream.writeObject(asn1set);
            } else
            {
                throw new RuntimeException("signatures without signed attributes not implemented.");
            }
            _signature.update(bytearrayoutputstream.toByteArray());
            DEROctetString deroctetstring = new DEROctetString(_signature.sign());
            map = getBaseParameters(derobjectidentifier, algorithmidentifier, abyte0);
            map.put("encryptedDigest", deroctetstring.getOctets().clone());
            AttributeTable attributetable1 = _unsAttr == null ? null : _unsAttr.getAttributes(Collections.unmodifiableMap(map));
            org.bouncycastle.asn1.ASN1Set asn1set1 = getAttributeSet(attributetable1);
            X509Certificate x509certificate = getCertificate();
            ASN1InputStream asn1inputstream = new ASN1InputStream(x509certificate.getTBSCertificate());
            TBSCertificateStructure tbscertificatestructure = TBSCertificateStructure.getInstance(asn1inputstream.readObject());
            IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(tbscertificatestructure.getIssuer(), tbscertificatestructure.getSerialNumber().getValue());
            return new SignerInfo(new SignerIdentifier(issuerandserialnumber), algorithmidentifier, asn1set, algorithmidentifier1, deroctetstring, asn1set1);
        }

        PrivateKey _key;
        X509Certificate _cert;
        String _digestOID;
        String _encOID;
        CMSAttributeTableGenerator _sAttr;
        CMSAttributeTableGenerator _unsAttr;
        MessageDigest _digest;
        Signature _signature;

        SignerInf(PrivateKey privatekey, X509Certificate x509certificate, String s, String s1, CMSAttributeTableGenerator cmsattributetablegenerator, CMSAttributeTableGenerator cmsattributetablegenerator1, 
                MessageDigest messagedigest, Signature signature)
        {
            _key = privatekey;
            _cert = x509certificate;
            _digestOID = s;
            _encOID = s1;
            _sAttr = cmsattributetablegenerator;
            _unsAttr = cmsattributetablegenerator1;
            _digest = messagedigest;
            _signature = signature;
        }
    }


    public CMSSignedDataStreamGenerator()
    {
        _signerInfs = new ArrayList();
        _messageDigests = new ArrayList();
    }

    public void setBufferSize(int i)
    {
        _bufferSize = i;
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        addSigner(privatekey, x509certificate, s, ((CMSAttributeTableGenerator) (new DefaultSignedAttributeTableGenerator())), (CMSAttributeTableGenerator)null, s1);
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, AttributeTable attributetable, AttributeTable attributetable1, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        addSigner(privatekey, x509certificate, s, ((CMSAttributeTableGenerator) (new DefaultSignedAttributeTableGenerator(attributetable))), ((CMSAttributeTableGenerator) (new SimpleAttributeTableGenerator(attributetable1))), s1);
    }

    public void addSigner(PrivateKey privatekey, X509Certificate x509certificate, String s, CMSAttributeTableGenerator cmsattributetablegenerator, CMSAttributeTableGenerator cmsattributetablegenerator1, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        String s2 = getEncOID(privatekey, s);
        String s3 = CMSSignedHelper.INSTANCE.getDigestAlgName(s);
        String s4 = s3 + "with" + CMSSignedHelper.INSTANCE.getEncryptionAlgName(s2);
        Signature signature = CMSSignedHelper.INSTANCE.getSignatureInstance(s4, s1);
        MessageDigest messagedigest = CMSSignedHelper.INSTANCE.getDigestInstance(s3, s1);
        signature.initSign(privatekey);
        _signerInfs.add(new SignerInf(privatekey, x509certificate, s, s2, cmsattributetablegenerator, cmsattributetablegenerator1, messagedigest, signature));
        _messageDigests.add(messagedigest);
    }

    private DERObject makeObj(byte abyte0[])
        throws IOException
    {
        if(abyte0 == null)
        {
            return null;
        } else
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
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

    public OutputStream open(OutputStream outputstream)
        throws IOException
    {
        return open(outputstream, false);
    }

    public OutputStream open(OutputStream outputstream, boolean flag)
        throws IOException
    {
        return open(outputstream, DATA, flag);
    }

    public OutputStream open(OutputStream outputstream, boolean flag, OutputStream outputstream1)
        throws IOException
    {
        return open(outputstream, DATA, flag, outputstream1);
    }

    public OutputStream open(OutputStream outputstream, String s, boolean flag)
        throws IOException
    {
        return open(outputstream, s, flag, null);
    }

    public OutputStream open(OutputStream outputstream, String s, boolean flag, OutputStream outputstream1)
        throws IOException
    {
        BERSequenceGenerator bersequencegenerator = new BERSequenceGenerator(outputstream);
        bersequencegenerator.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bersequencegenerator1 = new BERSequenceGenerator(bersequencegenerator.getRawOutputStream(), 0, true);
        bersequencegenerator1.addObject(calculateVersion(s));
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmidentifier;
        for(Iterator iterator = _signers.iterator(); iterator.hasNext(); asn1encodablevector.add(algorithmidentifier))
        {
            SignerInformation signerinformation = (SignerInformation)iterator.next();
            algorithmidentifier = makeAlgId(signerinformation.getDigestAlgOID(), signerinformation.getDigestAlgParams());
        }

        AlgorithmIdentifier algorithmidentifier1;
        for(Iterator iterator1 = _signerInfs.iterator(); iterator1.hasNext(); asn1encodablevector.add(algorithmidentifier1))
        {
            SignerInf signerinf = (SignerInf)iterator1.next();
            algorithmidentifier1 = makeAlgId(signerinf.getDigestAlgOID(), signerinf.getDigestAlgParams());
        }

        bersequencegenerator1.getRawOutputStream().write((new DERSet(asn1encodablevector)).getEncoded());
        BERSequenceGenerator bersequencegenerator2 = new BERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        bersequencegenerator2.addObject(new DERObjectIdentifier(s));
        Object obj;
        if(flag)
        {
            BEROctetStringGenerator beroctetstringgenerator = new BEROctetStringGenerator(bersequencegenerator2.getRawOutputStream(), 0, true);
            if(_bufferSize != 0)
                obj = beroctetstringgenerator.getOctetOutputStream(new byte[_bufferSize]);
            else
                obj = beroctetstringgenerator.getOctetOutputStream();
            if(outputstream1 != null)
                obj = new TeeOutputStream(outputstream1, ((OutputStream) (obj)));
        } else
        if(outputstream1 != null)
            obj = outputstream1;
        else
            obj = new NullOutputStream();
        for(Iterator iterator2 = _messageDigests.iterator(); iterator2.hasNext();)
            obj = new DigestOutputStream(((OutputStream) (obj)), (MessageDigest)iterator2.next());

        return new CmsSignedDataOutputStream(((OutputStream) (obj)), s, bersequencegenerator, bersequencegenerator1, bersequencegenerator2);
    }

    private DERInteger calculateVersion(String s)
    {
        boolean flag = false;
        boolean flag1 = false;
        boolean flag2 = false;
        boolean flag3 = false;
        if(_certs != null)
        {
            Iterator iterator = _certs.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj = iterator.next();
                if(obj instanceof ASN1TaggedObject)
                {
                    ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)obj;
                    if(asn1taggedobject.getTagNo() == 1)
                        flag2 = true;
                    else
                    if(asn1taggedobject.getTagNo() == 2)
                        flag3 = true;
                    else
                    if(asn1taggedobject.getTagNo() == 3)
                        flag = true;
                }
            } while(true);
        }
        if(flag)
            return new DERInteger(5);
        if(_crls != null && !flag)
        {
            Iterator iterator1 = _crls.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Object obj1 = iterator1.next();
                if(obj1 instanceof ASN1TaggedObject)
                    flag1 = true;
            } while(true);
        }
        if(flag1)
            return new DERInteger(5);
        if(flag3)
            return new DERInteger(4);
        if(flag2)
            return new DERInteger(3);
        if(s.equals(DATA))
        {
            if(checkForVersion3(_signers))
                return new DERInteger(3);
            else
                return new DERInteger(1);
        } else
        {
            return new DERInteger(3);
        }
    }

    private boolean checkForVersion3(List list)
    {
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            SignerInfo signerinfo = SignerInfo.getInstance(((SignerInformation)iterator.next()).toSignerInfo());
            if(signerinfo.getVersion().getValue().intValue() == 3)
                return true;
        }

        return false;
    }

    private List _signerInfs;
    private List _messageDigests;
    private int _bufferSize;

}
