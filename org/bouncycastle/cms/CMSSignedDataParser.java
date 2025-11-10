// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.x509.NoSuchStoreException;
import org.bouncycastle.x509.X509Store;

// Referenced classes of package org.bouncycastle.cms:
//            CMSContentInfoParser, CMSTypedStream, CMSException, SignerInformation, 
//            SignerInformationStore, CMSSignedHelper, CMSUtils

public class CMSSignedDataParser extends CMSContentInfoParser
{

    public CMSSignedDataParser(byte abyte0[])
        throws CMSException
    {
        this(((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    public CMSSignedDataParser(CMSTypedStream cmstypedstream, byte abyte0[])
        throws CMSException
    {
        this(cmstypedstream, ((InputStream) (new ByteArrayInputStream(abyte0))));
    }

    public CMSSignedDataParser(InputStream inputstream)
        throws CMSException
    {
        this(null, inputstream);
    }

    public CMSSignedDataParser(CMSTypedStream cmstypedstream, InputStream inputstream)
        throws CMSException
    {
        super(inputstream);
        try
        {
            _signedContent = cmstypedstream;
            _signedData = SignedDataParser.getInstance(_contentInfo.getContent(16));
            _digests = new HashMap();
            ASN1SetParser asn1setparser = _signedData.getDigestAlgorithms();
            DEREncodable derencodable;
            while((derencodable = asn1setparser.readObject()) != null) 
            {
                AlgorithmIdentifier algorithmidentifier = AlgorithmIdentifier.getInstance(derencodable.getDERObject());
                try
                {
                    String s = CMSSignedHelper.INSTANCE.getDigestAlgName(algorithmidentifier.getObjectId().toString());
                    MessageDigest messagedigest = CMSSignedHelper.INSTANCE.getDigestInstance(s, null);
                    _digests.put(s, messagedigest);
                }
                catch(NoSuchAlgorithmException nosuchalgorithmexception) { }
                catch(NoSuchProviderException nosuchproviderexception) { }
            }
            if(_signedContent == null)
            {
                ContentInfoParser contentinfoparser = _signedData.getEncapContentInfo();
                ASN1OctetStringParser asn1octetstringparser1 = (ASN1OctetStringParser)contentinfoparser.getContent(4);
                if(asn1octetstringparser1 != null)
                    _signedContent = new CMSTypedStream(contentinfoparser.getContentType().getId(), asn1octetstringparser1.getOctetStream());
            } else
            {
                ASN1OctetStringParser asn1octetstringparser = (ASN1OctetStringParser)_signedData.getEncapContentInfo().getContent(4);
                if(asn1octetstringparser != null)
                {
                    for(InputStream inputstream1 = asn1octetstringparser.getOctetStream(); inputstream1.read() >= 0;);
                }
            }
        }
        catch(IOException ioexception)
        {
            throw new CMSException("io exception: " + ioexception.getMessage(), ioexception);
        }
        if(_digests.isEmpty())
            throw new CMSException("no digests could be created for message.");
        else
            return;
    }

    public int getVersion()
    {
        return _signedData.getVersion().getValue().intValue();
    }

    public SignerInformationStore getSignerInfos()
        throws CMSException
    {
        if(_signerInfoStore == null)
        {
            populateCertCrlSets();
            ArrayList arraylist = new ArrayList();
            HashMap hashmap = new HashMap();
            Object obj;
            for(Iterator iterator = _digests.keySet().iterator(); iterator.hasNext(); hashmap.put(obj, ((MessageDigest)_digests.get(obj)).digest()))
                obj = iterator.next();

            try
            {
                ASN1SetParser asn1setparser = _signedData.getSignerInfos();
                DEREncodable derencodable;
                while((derencodable = asn1setparser.readObject()) != null) 
                {
                    SignerInfo signerinfo = SignerInfo.getInstance(derencodable.getDERObject());
                    String s = CMSSignedHelper.INSTANCE.getDigestAlgName(signerinfo.getDigestAlgorithm().getObjectId().getId());
                    byte abyte0[] = (byte[])hashmap.get(s);
                    arraylist.add(new SignerInformation(signerinfo, new DERObjectIdentifier(_signedContent.getContentType()), null, abyte0));
                }
            }
            catch(IOException ioexception)
            {
                throw new CMSException("io exception: " + ioexception.getMessage(), ioexception);
            }
            _signerInfoStore = new SignerInformationStore(arraylist);
        }
        return _signerInfoStore;
    }

    public X509Store getAttributeCertificates(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(_attributeStore == null)
        {
            populateCertCrlSets();
            _attributeStore = HELPER.createAttributeStore(s, s1, _certSet);
        }
        return _attributeStore;
    }

    public X509Store getCertificates(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(_certificateStore == null)
        {
            populateCertCrlSets();
            _certificateStore = HELPER.createCertificateStore(s, s1, _certSet);
        }
        return _certificateStore;
    }

    public X509Store getCRLs(String s, String s1)
        throws NoSuchStoreException, NoSuchProviderException, CMSException
    {
        if(_crlStore == null)
        {
            populateCertCrlSets();
            _crlStore = HELPER.createCRLsStore(s, s1, _crlSet);
        }
        return _crlStore;
    }

    public CertStore getCertificatesAndCRLs(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, CMSException
    {
        if(_certStore == null)
        {
            populateCertCrlSets();
            _certStore = HELPER.createCertStore(s, s1, _certSet, _crlSet);
        }
        return _certStore;
    }

    private void populateCertCrlSets()
        throws CMSException
    {
        if(_isCertCrlParsed)
            return;
        _isCertCrlParsed = true;
        try
        {
            ASN1SetParser asn1setparser = _signedData.getCertificates();
            if(asn1setparser != null)
                _certSet = ASN1Set.getInstance(asn1setparser.getDERObject());
            ASN1SetParser asn1setparser1 = _signedData.getCrls();
            if(asn1setparser1 != null)
                _crlSet = ASN1Set.getInstance(asn1setparser1.getDERObject());
        }
        catch(IOException ioexception)
        {
            throw new CMSException("problem parsing cert/crl sets", ioexception);
        }
    }

    public CMSTypedStream getSignedContent()
    {
        if(_signedContent != null)
        {
            Object obj = _signedContent.getContentStream();
            for(Iterator iterator = _digests.values().iterator(); iterator.hasNext();)
                obj = new DigestInputStream(((InputStream) (obj)), (MessageDigest)iterator.next());

            return new CMSTypedStream(_signedContent.getContentType(), ((InputStream) (obj)));
        } else
        {
            return null;
        }
    }

    public static OutputStream replaceSigners(InputStream inputstream, SignerInformationStore signerinformationstore, OutputStream outputstream)
        throws CMSException, IOException
    {
        ASN1StreamParser asn1streamparser = new ASN1StreamParser(inputstream, CMSUtils.getMaximumMemory());
        ContentInfoParser contentinfoparser = new ContentInfoParser((ASN1SequenceParser)asn1streamparser.readObject());
        SignedDataParser signeddataparser = SignedDataParser.getInstance(contentinfoparser.getContent(16));
        BERSequenceGenerator bersequencegenerator = new BERSequenceGenerator(outputstream);
        bersequencegenerator.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bersequencegenerator1 = new BERSequenceGenerator(bersequencegenerator.getRawOutputStream(), 0, true);
        bersequencegenerator1.addObject(signeddataparser.getVersion());
        signeddataparser.getDigestAlgorithms().getDERObject();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmidentifier;
        for(Iterator iterator = signerinformationstore.getSigners().iterator(); iterator.hasNext(); asn1encodablevector.add(algorithmidentifier))
        {
            SignerInformation signerinformation = (SignerInformation)iterator.next();
            algorithmidentifier = makeAlgId(signerinformation.getDigestAlgOID(), signerinformation.getDigestAlgParams());
        }

        bersequencegenerator1.getRawOutputStream().write((new DERSet(asn1encodablevector)).getEncoded());
        ContentInfoParser contentinfoparser1 = signeddataparser.getEncapContentInfo();
        BERSequenceGenerator bersequencegenerator2 = new BERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        bersequencegenerator2.addObject(contentinfoparser1.getContentType());
        ASN1OctetStringParser asn1octetstringparser = (ASN1OctetStringParser)contentinfoparser1.getContent(4);
        if(asn1octetstringparser != null)
        {
            BEROctetStringGenerator beroctetstringgenerator = new BEROctetStringGenerator(bersequencegenerator2.getRawOutputStream(), 0, true);
            byte abyte0[] = new byte[4096];
            InputStream inputstream1 = asn1octetstringparser.getOctetStream();
            OutputStream outputstream1 = beroctetstringgenerator.getOctetOutputStream();
            int i;
            while((i = inputstream1.read(abyte0, 0, abyte0.length)) >= 0) 
                outputstream1.write(abyte0, 0, i);
            outputstream1.close();
        }
        bersequencegenerator2.close();
        ASN1SetParser asn1setparser = signeddataparser.getCertificates();
        if(asn1setparser instanceof BERSetParser)
            bersequencegenerator1.getRawOutputStream().write((new BERTaggedObject(false, 0, asn1setparser.getDERObject())).getEncoded());
        else
        if(asn1setparser != null)
            bersequencegenerator1.getRawOutputStream().write((new DERTaggedObject(false, 0, asn1setparser.getDERObject())).getEncoded());
        asn1setparser = signeddataparser.getCrls();
        if(asn1setparser instanceof BERSetParser)
            bersequencegenerator1.getRawOutputStream().write((new BERTaggedObject(false, 1, asn1setparser.getDERObject())).getEncoded());
        else
        if(asn1setparser != null)
            bersequencegenerator1.getRawOutputStream().write((new DERTaggedObject(false, 1, asn1setparser.getDERObject())).getEncoded());
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        SignerInformation signerinformation1;
        for(Iterator iterator1 = signerinformationstore.getSigners().iterator(); iterator1.hasNext(); asn1encodablevector1.add(signerinformation1.toSignerInfo()))
            signerinformation1 = (SignerInformation)iterator1.next();

        bersequencegenerator1.getRawOutputStream().write((new DERSet(asn1encodablevector1)).getEncoded());
        bersequencegenerator1.close();
        bersequencegenerator.close();
        return outputstream;
    }

    public static OutputStream replaceCertificatesAndCRLs(InputStream inputstream, CertStore certstore, OutputStream outputstream)
        throws CMSException, IOException
    {
        ASN1StreamParser asn1streamparser = new ASN1StreamParser(inputstream, CMSUtils.getMaximumMemory());
        ContentInfoParser contentinfoparser = new ContentInfoParser((ASN1SequenceParser)asn1streamparser.readObject());
        SignedDataParser signeddataparser = SignedDataParser.getInstance(contentinfoparser.getContent(16));
        BERSequenceGenerator bersequencegenerator = new BERSequenceGenerator(outputstream);
        bersequencegenerator.addObject(CMSObjectIdentifiers.signedData);
        BERSequenceGenerator bersequencegenerator1 = new BERSequenceGenerator(bersequencegenerator.getRawOutputStream(), 0, true);
        bersequencegenerator1.addObject(signeddataparser.getVersion());
        bersequencegenerator1.getRawOutputStream().write(signeddataparser.getDigestAlgorithms().getDERObject().getEncoded());
        ContentInfoParser contentinfoparser1 = signeddataparser.getEncapContentInfo();
        BERSequenceGenerator bersequencegenerator2 = new BERSequenceGenerator(bersequencegenerator1.getRawOutputStream());
        bersequencegenerator2.addObject(contentinfoparser1.getContentType());
        ASN1OctetStringParser asn1octetstringparser = (ASN1OctetStringParser)contentinfoparser1.getContent(4);
        if(asn1octetstringparser != null)
        {
            BEROctetStringGenerator beroctetstringgenerator = new BEROctetStringGenerator(bersequencegenerator2.getRawOutputStream(), 0, true);
            byte abyte0[] = new byte[4096];
            InputStream inputstream1 = asn1octetstringparser.getOctetStream();
            OutputStream outputstream1 = beroctetstringgenerator.getOctetOutputStream();
            int i;
            while((i = inputstream1.read(abyte0, 0, abyte0.length)) >= 0) 
                outputstream1.write(abyte0, 0, i);
            outputstream1.close();
        }
        bersequencegenerator2.close();
        ASN1SetParser asn1setparser = signeddataparser.getCertificates();
        if(asn1setparser != null)
            asn1setparser.getDERObject();
        asn1setparser = signeddataparser.getCrls();
        if(asn1setparser != null)
            asn1setparser.getDERObject();
        ASN1Set asn1set;
        try
        {
            asn1set = CMSUtils.createBerSetFromList(CMSUtils.getCertificatesFromStore(certstore));
        }
        catch(CertStoreException certstoreexception)
        {
            throw new CMSException("error getting certs from certStore", certstoreexception);
        }
        if(asn1set.size() > 0)
            bersequencegenerator1.getRawOutputStream().write((new DERTaggedObject(false, 0, asn1set)).getEncoded());
        ASN1Set asn1set1;
        try
        {
            asn1set1 = CMSUtils.createBerSetFromList(CMSUtils.getCRLsFromStore(certstore));
        }
        catch(CertStoreException certstoreexception1)
        {
            throw new CMSException("error getting crls from certStore", certstoreexception1);
        }
        if(asn1set1.size() > 0)
            bersequencegenerator1.getRawOutputStream().write((new DERTaggedObject(false, 1, asn1set1)).getEncoded());
        bersequencegenerator1.getRawOutputStream().write(signeddataparser.getSignerInfos().getDERObject().getEncoded());
        bersequencegenerator1.close();
        bersequencegenerator.close();
        return outputstream;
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
    private SignedDataParser _signedData;
    private CMSTypedStream _signedContent;
    private Map _digests;
    private CertStore _certStore;
    private SignerInformationStore _signerInfoStore;
    private X509Store _attributeStore;
    private ASN1Set _certSet;
    private ASN1Set _crlSet;
    private boolean _isCertCrlParsed;
    private X509Store _certificateStore;
    private X509Store _crlStore;

    static 
    {
        HELPER = CMSSignedHelper.INSTANCE;
    }
}
