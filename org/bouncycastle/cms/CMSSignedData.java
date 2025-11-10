// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.x509.NoSuchStoreException;
import org.bouncycastle.x509.X509Store;

// Referenced classes of package org.bouncycastle.cms:
//            CMSProcessableByteArray, SignerInformation, SignerInformationStore, CMSException, 
//            CMSUtils, CMSSignedHelper, CMSProcessable

public class CMSSignedData
{

    private CMSSignedData(CMSSignedData cmssigneddata)
    {
        signedData = cmssigneddata.signedData;
        contentInfo = cmssigneddata.contentInfo;
        signedContent = cmssigneddata.signedContent;
        certStore = cmssigneddata.certStore;
        signerInfoStore = cmssigneddata.signerInfoStore;
    }

    public CMSSignedData(byte abyte0[])
        throws CMSException
    {
        this(CMSUtils.readContentInfo(abyte0));
    }

    public CMSSignedData(CMSProcessable cmsprocessable, byte abyte0[])
        throws CMSException
    {
        this(cmsprocessable, CMSUtils.readContentInfo(abyte0));
    }

    public CMSSignedData(Map map, byte abyte0[])
        throws CMSException
    {
        this(map, CMSUtils.readContentInfo(abyte0));
    }

    public CMSSignedData(CMSProcessable cmsprocessable, InputStream inputstream)
        throws CMSException
    {
        this(cmsprocessable, CMSUtils.readContentInfo(new ASN1InputStream(inputstream)));
    }

    public CMSSignedData(InputStream inputstream)
        throws CMSException
    {
        this(CMSUtils.readContentInfo(inputstream));
    }

    public CMSSignedData(CMSProcessable cmsprocessable, ContentInfo contentinfo)
    {
        signedContent = cmsprocessable;
        contentInfo = contentinfo;
        signedData = SignedData.getInstance(contentInfo.getContent());
    }

    public CMSSignedData(Map map, ContentInfo contentinfo)
    {
        hashes = map;
        contentInfo = contentinfo;
        signedData = SignedData.getInstance(contentInfo.getContent());
    }

    public CMSSignedData(ContentInfo contentinfo)
    {
        contentInfo = contentinfo;
        signedData = SignedData.getInstance(contentInfo.getContent());
        if(signedData.getEncapContentInfo().getContent() != null)
            signedContent = new CMSProcessableByteArray(((ASN1OctetString)signedData.getEncapContentInfo().getContent()).getOctets());
        else
            signedContent = null;
    }

    public int getVersion()
    {
        return signedData.getVersion().getValue().intValue();
    }

    public SignerInformationStore getSignerInfos()
    {
        if(signerInfoStore == null)
        {
            ASN1Set asn1set = signedData.getSignerInfos();
            ArrayList arraylist = new ArrayList();
            for(int i = 0; i != asn1set.size(); i++)
                if(hashes == null)
                {
                    arraylist.add(new SignerInformation(SignerInfo.getInstance(asn1set.getObjectAt(i)), signedData.getEncapContentInfo().getContentType(), signedContent, null));
                } else
                {
                    SignerInfo signerinfo = SignerInfo.getInstance(asn1set.getObjectAt(i));
                    byte abyte0[] = (byte[])hashes.get(signerinfo.getDigestAlgorithm().getObjectId().getId());
                    arraylist.add(new SignerInformation(signerinfo, signedData.getEncapContentInfo().getContentType(), null, abyte0));
                }

            signerInfoStore = new SignerInformationStore(arraylist);
        }
        return signerInfoStore;
    }

    public X509Store getAttributeCertificates(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(attributeStore == null)
            attributeStore = HELPER.createAttributeStore(s, s1, signedData.getCertificates());
        return attributeStore;
    }

    public X509Store getCertificates(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(certificateStore == null)
            certificateStore = HELPER.createCertificateStore(s, s1, signedData.getCertificates());
        return certificateStore;
    }

    public X509Store getCRLs(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(crlStore == null)
            crlStore = HELPER.createCRLsStore(s, s1, signedData.getCRLs());
        return crlStore;
    }

    public CertStore getCertificatesAndCRLs(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        if(certStore == null)
        {
            ASN1Set asn1set = signedData.getCertificates();
            ASN1Set asn1set1 = signedData.getCRLs();
            certStore = HELPER.createCertStore(s, s1, asn1set, asn1set1);
        }
        return certStore;
    }

    public String getSignedContentTypeOID()
    {
        return signedData.getEncapContentInfo().getContentType().getId();
    }

    public CMSProcessable getSignedContent()
    {
        return signedContent;
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(contentInfo);
        return bytearrayoutputstream.toByteArray();
    }

    public static CMSSignedData replaceSigners(CMSSignedData cmssigneddata, SignerInformationStore signerinformationstore)
    {
        CMSSignedData cmssigneddata1 = new CMSSignedData(cmssigneddata);
        cmssigneddata1.signerInfoStore = signerinformationstore;
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        SignerInformation signerinformation;
        for(Iterator iterator = signerinformationstore.getSigners().iterator(); iterator.hasNext(); asn1encodablevector1.add(signerinformation.toSignerInfo()))
        {
            signerinformation = (SignerInformation)iterator.next();
            AlgorithmIdentifier algorithmidentifier;
            try
            {
                algorithmidentifier = makeAlgId(signerinformation.getDigestAlgOID(), signerinformation.getDigestAlgParams());
            }
            catch(IOException ioexception)
            {
                throw new RuntimeException("encoding error.", ioexception);
            }
            asn1encodablevector.add(algorithmidentifier);
        }

        DERSet derset = new DERSet(asn1encodablevector);
        DERSet derset1 = new DERSet(asn1encodablevector1);
        ASN1Sequence asn1sequence = (ASN1Sequence)cmssigneddata.signedData.getDERObject();
        asn1encodablevector1 = new ASN1EncodableVector();
        asn1encodablevector1.add(asn1sequence.getObjectAt(0));
        asn1encodablevector1.add(derset);
        for(int i = 2; i != asn1sequence.size() - 1; i++)
            asn1encodablevector1.add(asn1sequence.getObjectAt(i));

        asn1encodablevector1.add(derset1);
        cmssigneddata1.signedData = SignedData.getInstance(new BERSequence(asn1encodablevector1));
        cmssigneddata1.contentInfo = new ContentInfo(cmssigneddata1.contentInfo.getContentType(), cmssigneddata1.signedData);
        return cmssigneddata1;
    }

    public static CMSSignedData replaceCertificatesAndCRLs(CMSSignedData cmssigneddata, CertStore certstore)
        throws CMSException
    {
        CMSSignedData cmssigneddata1 = new CMSSignedData(cmssigneddata);
        cmssigneddata1.certStore = certstore;
        ASN1Set asn1set = null;
        ASN1Set asn1set1 = null;
        try
        {
            ASN1Set asn1set2 = CMSUtils.createBerSetFromList(CMSUtils.getCertificatesFromStore(certstore));
            if(asn1set2.size() != 0)
                asn1set = asn1set2;
        }
        catch(CertStoreException certstoreexception)
        {
            throw new CMSException("error getting certs from certStore", certstoreexception);
        }
        try
        {
            ASN1Set asn1set3 = CMSUtils.createBerSetFromList(CMSUtils.getCRLsFromStore(certstore));
            if(asn1set3.size() != 0)
                asn1set1 = asn1set3;
        }
        catch(CertStoreException certstoreexception1)
        {
            throw new CMSException("error getting crls from certStore", certstoreexception1);
        }
        cmssigneddata1.signedData = new SignedData(cmssigneddata.signedData.getDigestAlgorithms(), cmssigneddata.signedData.getEncapContentInfo(), asn1set, asn1set1, cmssigneddata.signedData.getSignerInfos());
        cmssigneddata1.contentInfo = new ContentInfo(cmssigneddata1.contentInfo.getContentType(), cmssigneddata1.signedData);
        return cmssigneddata1;
    }

    private static DERObject makeObj(byte abyte0[])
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

    private static AlgorithmIdentifier makeAlgId(String s, byte abyte0[])
        throws IOException
    {
        if(abyte0 != null)
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), makeObj(abyte0));
        else
            return new AlgorithmIdentifier(new DERObjectIdentifier(s), new DERNull());
    }

    private static CMSSignedHelper HELPER;
    SignedData signedData;
    ContentInfo contentInfo;
    CMSProcessable signedContent;
    CertStore certStore;
    SignerInformationStore signerInfoStore;
    X509Store attributeStore;
    X509Store certificateStore;
    X509Store crlStore;
    private Map hashes;

    static 
    {
        HELPER = CMSSignedHelper.INSTANCE;
    }
}
