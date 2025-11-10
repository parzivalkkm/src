// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERGeneralizedTime;
import org.bouncycastle.asn1.DERInteger;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.DEROutputStream;
import org.bouncycastle.asn1.ocsp.BasicOCSPResponse;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.ocsp.SingleResponse;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPException, RespID, SingleResp, RespData, 
//            OCSPUtil

public class BasicOCSPResp
    implements X509Extension
{

    public BasicOCSPResp(BasicOCSPResponse basicocspresponse)
    {
        chain = null;
        resp = basicocspresponse;
        data = basicocspresponse.getTbsResponseData();
    }

    public byte[] getTBSResponseData()
        throws OCSPException
    {
        return resp.getTbsResponseData().getEncoded();
        IOException ioexception;
        ioexception;
        throw new OCSPException("problem encoding tbsResponseData", ioexception);
    }

    public int getVersion()
    {
        return data.getVersion().getValue().intValue() + 1;
    }

    public RespID getResponderId()
    {
        return new RespID(data.getResponderID());
    }

    public Date getProducedAt()
    {
        return data.getProducedAt().getDate();
        ParseException parseexception;
        parseexception;
        throw new IllegalStateException("ParseException:" + parseexception.getMessage());
    }

    public SingleResp[] getResponses()
    {
        ASN1Sequence asn1sequence = data.getResponses();
        SingleResp asingleresp[] = new SingleResp[asn1sequence.size()];
        for(int i = 0; i != asingleresp.length; i++)
            asingleresp[i] = new SingleResp(SingleResponse.getInstance(asn1sequence.getObjectAt(i)));

        return asingleresp;
    }

    public X509Extensions getResponseExtensions()
    {
        return data.getResponseExtensions();
    }

    public boolean hasUnsupportedCriticalExtension()
    {
        Set set = getCriticalExtensionOIDs();
        return set != null && !set.isEmpty();
    }

    private Set getExtensionOIDs(boolean flag)
    {
        HashSet hashset = new HashSet();
        X509Extensions x509extensions = getResponseExtensions();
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
        X509Extensions x509extensions = getResponseExtensions();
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

    public String getSignatureAlgName()
    {
        return OCSPUtil.getAlgorithmName(resp.getSignatureAlgorithm().getObjectId());
    }

    public String getSignatureAlgOID()
    {
        return resp.getSignatureAlgorithm().getObjectId().getId();
    }

    /**
     * @deprecated Method getResponseData is deprecated
     */

    public RespData getResponseData()
    {
        return new RespData(resp.getTbsResponseData());
    }

    public byte[] getSignature()
    {
        return resp.getSignature().getBytes();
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
        ASN1Sequence asn1sequence = resp.getCerts();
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
        List list = getCertList(s);
        return (X509Certificate[])list.toArray(new X509Certificate[list.size()]);
    }

    public CertStore getCertificates(String s, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, OCSPException
    {
        return CertStore.getInstance(s, new CollectionCertStoreParameters(getCertList(s1)), s1);
        InvalidAlgorithmParameterException invalidalgorithmparameterexception;
        invalidalgorithmparameterexception;
        throw new OCSPException("can't setup the CertStore", invalidalgorithmparameterexception);
    }

    public boolean verify(PublicKey publickey, String s)
        throws OCSPException, NoSuchProviderException
    {
        Signature signature;
        signature = Signature.getInstance(getSignatureAlgName(), s);
        signature.initVerify(publickey);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(resp.getTbsResponseData());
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
        asn1outputstream.writeObject(resp);
        return bytearrayoutputstream.toByteArray();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof BasicOCSPResp))
        {
            return false;
        } else
        {
            BasicOCSPResp basicocspresp = (BasicOCSPResp)obj;
            return resp.equals(basicocspresp.resp);
        }
    }

    public int hashCode()
    {
        return resp.hashCode();
    }

    BasicOCSPResponse resp;
    ResponseData data;
    X509Certificate chain[];
}
