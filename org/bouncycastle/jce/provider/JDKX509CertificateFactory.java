// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.SignedData;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.X509CertificateStructure;

// Referenced classes of package org.bouncycastle.jce.provider:
//            X509CertificateObject, X509CRLObject, PKIXCertPath, PEMUtil, 
//            ProviderUtil

public class JDKX509CertificateFactory extends CertificateFactorySpi
{

    public JDKX509CertificateFactory()
    {
        sData = null;
        sDataObjectCount = 0;
        currentStream = null;
        sCrlData = null;
        sCrlDataObjectCount = 0;
        currentCrlStream = null;
    }

    private Certificate readDERCertificate(ASN1InputStream asn1inputstream)
        throws IOException, CertificateParsingException
    {
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        if(asn1sequence.size() > 1 && (asn1sequence.getObjectAt(0) instanceof DERObjectIdentifier) && asn1sequence.getObjectAt(0).equals(PKCSObjectIdentifiers.signedData))
        {
            sData = (new SignedData(ASN1Sequence.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true))).getCertificates();
            return getCertificate();
        } else
        {
            return new X509CertificateObject(X509CertificateStructure.getInstance(asn1sequence));
        }
    }

    private Certificate getCertificate()
        throws CertificateParsingException
    {
        if(sData != null)
            while(sDataObjectCount < sData.size()) 
            {
                org.bouncycastle.asn1.DEREncodable derencodable = sData.getObjectAt(sDataObjectCount++);
                if(derencodable instanceof ASN1Sequence)
                    return new X509CertificateObject(X509CertificateStructure.getInstance(derencodable));
            }
        return null;
    }

    private Certificate readPEMCertificate(InputStream inputstream)
        throws IOException, CertificateParsingException
    {
        ASN1Sequence asn1sequence = PEM_CERT_PARSER.readPEMObject(inputstream);
        if(asn1sequence != null)
            return new X509CertificateObject(X509CertificateStructure.getInstance(asn1sequence));
        else
            return null;
    }

    private CRL readPEMCRL(InputStream inputstream)
        throws IOException, CRLException
    {
        ASN1Sequence asn1sequence = PEM_CRL_PARSER.readPEMObject(inputstream);
        if(asn1sequence != null)
            return new X509CRLObject(CertificateList.getInstance(asn1sequence));
        else
            return null;
    }

    private CRL readDERCRL(ASN1InputStream asn1inputstream)
        throws IOException, CRLException
    {
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        if(asn1sequence.size() > 1 && (asn1sequence.getObjectAt(0) instanceof DERObjectIdentifier) && asn1sequence.getObjectAt(0).equals(PKCSObjectIdentifiers.signedData))
        {
            sCrlData = (new SignedData(ASN1Sequence.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true))).getCRLs();
            return getCRL();
        } else
        {
            return new X509CRLObject(CertificateList.getInstance(asn1sequence));
        }
    }

    private CRL getCRL()
        throws CRLException
    {
        if(sCrlData == null || sCrlDataObjectCount >= sCrlData.size())
            return null;
        else
            return new X509CRLObject(CertificateList.getInstance(sCrlData.getObjectAt(sCrlDataObjectCount++)));
    }

    public Certificate engineGenerateCertificate(InputStream inputstream)
        throws CertificateException
    {
        if(currentStream == null)
        {
            currentStream = inputstream;
            sData = null;
            sDataObjectCount = 0;
        } else
        if(currentStream != inputstream)
        {
            currentStream = inputstream;
            sData = null;
            sDataObjectCount = 0;
        }
        if(sData == null)
            break MISSING_BLOCK_LABEL_86;
        if(sDataObjectCount != sData.size())
            return getCertificate();
        sData = null;
        sDataObjectCount = 0;
        return null;
        int i;
        if(!inputstream.markSupported())
            inputstream = new BufferedInputStream(inputstream);
        inputstream.mark(10);
        i = inputstream.read();
        if(i == -1)
            return null;
        if(i == 48)
            break MISSING_BLOCK_LABEL_136;
        inputstream.reset();
        return readPEMCertificate(inputstream);
        inputstream.reset();
        return readDERCertificate(new ASN1InputStream(inputstream, ProviderUtil.getReadLimit(inputstream)));
        Exception exception;
        exception;
        throw new CertificateException(exception.toString());
    }

    public Collection engineGenerateCertificates(InputStream inputstream)
        throws CertificateException
    {
        ArrayList arraylist = new ArrayList();
        Certificate certificate;
        while((certificate = engineGenerateCertificate(inputstream)) != null) 
            arraylist.add(certificate);
        return arraylist;
    }

    public CRL engineGenerateCRL(InputStream inputstream)
        throws CRLException
    {
        if(currentCrlStream == null)
        {
            currentCrlStream = inputstream;
            sCrlData = null;
            sCrlDataObjectCount = 0;
        } else
        if(currentCrlStream != inputstream)
        {
            currentCrlStream = inputstream;
            sCrlData = null;
            sCrlDataObjectCount = 0;
        }
        if(sCrlData == null)
            break MISSING_BLOCK_LABEL_86;
        if(sCrlDataObjectCount != sCrlData.size())
            return getCRL();
        sCrlData = null;
        sCrlDataObjectCount = 0;
        return null;
        if(!inputstream.markSupported())
            inputstream = new BufferedInputStream(inputstream);
        inputstream.mark(10);
        if(inputstream.read() == 48)
            break MISSING_BLOCK_LABEL_127;
        inputstream.reset();
        return readPEMCRL(inputstream);
        inputstream.reset();
        return readDERCRL(new ASN1InputStream(inputstream, ProviderUtil.getReadLimit(inputstream)));
        Object obj;
        obj;
        throw obj;
        obj;
        throw new CRLException(((Exception) (obj)).toString());
    }

    public Collection engineGenerateCRLs(InputStream inputstream)
        throws CRLException
    {
        ArrayList arraylist = new ArrayList();
        CRL crl;
        while((crl = engineGenerateCRL(inputstream)) != null) 
            arraylist.add(crl);
        return arraylist;
    }

    public Iterator engineGetCertPathEncodings()
    {
        return PKIXCertPath.certPathEncodings.iterator();
    }

    public CertPath engineGenerateCertPath(InputStream inputstream)
        throws CertificateException
    {
        return engineGenerateCertPath(inputstream, "PkiPath");
    }

    public CertPath engineGenerateCertPath(InputStream inputstream, String s)
        throws CertificateException
    {
        return new PKIXCertPath(inputstream, s);
    }

    public CertPath engineGenerateCertPath(List list)
        throws CertificateException
    {
        for(Iterator iterator = list.iterator(); iterator.hasNext();)
        {
            Object obj = iterator.next();
            if(obj != null && !(obj instanceof X509Certificate))
                throw new CertificateException("list contains non X509Certificate object while creating CertPath\n" + obj.toString());
        }

        return new PKIXCertPath(list);
    }

    private static final PEMUtil PEM_CERT_PARSER = new PEMUtil("CERTIFICATE");
    private static final PEMUtil PEM_CRL_PARSER = new PEMUtil("CRL");
    private ASN1Set sData;
    private int sDataObjectCount;
    private InputStream currentStream;
    private ASN1Set sCrlData;
    private int sCrlDataObjectCount;
    private InputStream currentCrlStream;

}
