// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERInteger;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.DEROutputStream;
import org.bouncycastle.asn1.ocsp.OCSPRequest;
import org.bouncycastle.asn1.ocsp.Request;
import org.bouncycastle.asn1.ocsp.Signature;
import org.bouncycastle.asn1.ocsp.TBSRequest;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPException, Req

public class OCSPReq
    implements X509Extension
{

    public OCSPReq(OCSPRequest ocsprequest)
    {
        req = ocsprequest;
    }

    public OCSPReq(byte abyte0[])
        throws IOException
    {
        this(new ASN1InputStream(abyte0));
    }

    public OCSPReq(InputStream inputstream)
        throws IOException
    {
        this(new ASN1InputStream(inputstream));
    }

    private OCSPReq(ASN1InputStream asn1inputstream)
        throws IOException
    {
        try
        {
            req = OCSPRequest.getInstance(asn1inputstream.readObject());
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw new IOException("malformed request: " + illegalargumentexception.getMessage());
        }
        catch(ClassCastException classcastexception)
        {
            throw new IOException("malformed request: " + classcastexception.getMessage());
        }
    }

    public byte[] getTBSRequest()
        throws OCSPException
    {
        return req.getTbsRequest().getEncoded();
        IOException ioexception;
        ioexception;
        throw new OCSPException("problem encoding tbsRequest", ioexception);
    }

    public int getVersion()
    {
        return req.getTbsRequest().getVersion().getValue().intValue() + 1;
    }

    public GeneralName getRequestorName()
    {
        return GeneralName.getInstance(req.getTbsRequest().getRequestorName());
    }

    public Req[] getRequestList()
    {
        ASN1Sequence asn1sequence = req.getTbsRequest().getRequestList();
        Req areq[] = new Req[asn1sequence.size()];
        for(int i = 0; i != areq.length; i++)
            areq[i] = new Req(Request.getInstance(asn1sequence.getObjectAt(i)));

        return areq;
    }

    public X509Extensions getRequestExtensions()
    {
        return X509Extensions.getInstance(req.getTbsRequest().getRequestExtensions());
    }

    public String getSignatureAlgOID()
    {
        if(!isSigned())
            return null;
        else
            return req.getOptionalSignature().getSignatureAlgorithm().getObjectId().getId();
    }

    public byte[] getSignature()
    {
        if(!isSigned())
            return null;
        else
            return req.getOptionalSignature().getSignature().getBytes();
    }

    private List getCertList(String s)
        throws OCSPException, NoSuchProviderException
    {
        ArrayList arraylist = new ArrayList();
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        CertificateFactory certificatefactory;
        try
        {
            certificatefactory = CertificateFactory.getInstance("X.509", s);
        }
        catch(CertificateException certificateexception)
        {
            throw new OCSPException("can't get certificate factory.", certificateexception);
        }
        ASN1Sequence asn1sequence = req.getOptionalSignature().getCerts();
        if(asn1sequence != null)
        {
            for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements(); bytearrayoutputstream.reset())
                try
                {
                    asn1outputstream.writeObject(enumeration.nextElement());
                    arraylist.add(certificatefactory.generateCertificate(new ByteArrayInputStream(bytearrayoutputstream.toByteArray())));
                }
                catch(IOException ioexception)
                {
                    throw new OCSPException("can't re-encode certificate!", ioexception);
                }
                catch(CertificateException certificateexception1)
                {
                    throw new OCSPException("can't re-encode certificate!", certificateexception1);
                }

        }
        return arraylist;
    }

    public X509Certificate[] getCerts(String s)
        throws OCSPException, NoSuchProviderException
    {
        if(!isSigned())
        {
            return null;
        } else
        {
            List list = getCertList(s);
            return (X509Certificate[])list.toArray(new X509Certificate[list.size()]);
        }
    }

    public CertStore getCertificates(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, OCSPException
    {
        if(!isSigned())
            return null;
        return CertStore.getInstance(s, new CollectionCertStoreParameters(getCertList(s1)), s1);
        InvalidAlgorithmParameterException invalidalgorithmparameterexception;
        invalidalgorithmparameterexception;
        throw new OCSPException("can't setup the CertStore", invalidalgorithmparameterexception);
    }

    public boolean isSigned()
    {
        return req.getOptionalSignature() != null;
    }

    public boolean verify(PublicKey publickey, String s)
        throws OCSPException, NoSuchProviderException
    {
        if(!isSigned())
            throw new OCSPException("attempt to verify signature on unsigned object");
        java.security.Signature signature;
        signature = java.security.Signature.getInstance(getSignatureAlgOID(), s);
        signature.initVerify(publickey);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(req.getTbsRequest());
        signature.update(bytearrayoutputstream.toByteArray());
        return signature.verify(getSignature());
        Object obj;
        obj;
        throw obj;
        obj;
        throw new OCSPException("exception processing sig: " + obj, ((Exception) (obj)));
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(req);
        return bytearrayoutputstream.toByteArray();
    }

    public boolean hasUnsupportedCriticalExtension()
    {
        Set set = getCriticalExtensionOIDs();
        return set != null && !set.isEmpty();
    }

    private Set getExtensionOIDs(boolean flag)
    {
        HashSet hashset = new HashSet();
        X509Extensions x509extensions = getRequestExtensions();
        if(x509extensions != null)
        {
            Enumeration enumeration = x509extensions.oids();
            do
            {
                if(!enumeration.hasMoreElements())
                    break;
                DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)enumeration.nextElement();
                org.bouncycastle.asn1.x509.X509Extension x509extension = x509extensions.getExtension(derobjectidentifier);
                if(flag == x509extension.isCritical())
                    hashset.add(derobjectidentifier.getId());
            } while(true);
        }
        return hashset;
    }

    public Set getCriticalExtensionOIDs()
    {
        return getExtensionOIDs(true);
    }

    public Set getNonCriticalExtensionOIDs()
    {
        return getExtensionOIDs(false);
    }

    public byte[] getExtensionValue(String s)
    {
        org.bouncycastle.asn1.x509.X509Extension x509extension;
        ByteArrayOutputStream bytearrayoutputstream;
        DEROutputStream deroutputstream;
        X509Extensions x509extensions = getRequestExtensions();
        if(x509extensions == null)
            break MISSING_BLOCK_LABEL_94;
        x509extension = x509extensions.getExtension(new DERObjectIdentifier(s));
        if(x509extension == null)
            break MISSING_BLOCK_LABEL_94;
        bytearrayoutputstream = new ByteArrayOutputStream();
        deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(x509extension.getValue());
        return bytearrayoutputstream.toByteArray();
        Exception exception;
        exception;
        throw new RuntimeException("error encoding " + exception.toString());
        return null;
    }

    private OCSPRequest req;
}
