// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.*;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.ocsp.*;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package org.bouncycastle.ocsp:
//            RespID, OCSPException, BasicOCSPResp, OCSPUtil, 
//            CertificateID, CertificateStatus, UnknownStatus, RevokedStatus

public class BasicOCSPRespGenerator
{
    private class ResponseObject
    {

        public SingleResponse toResponse()
            throws Exception
        {
            return new SingleResponse(certId.toASN1Object(), certStatus, thisUpdate, nextUpdate, extensions);
        }

        CertificateID certId;
        CertStatus certStatus;
        DERGeneralizedTime thisUpdate;
        DERGeneralizedTime nextUpdate;
        X509Extensions extensions;

        public ResponseObject(CertificateID certificateid, CertificateStatus certificatestatus, Date date, Date date1, X509Extensions x509extensions)
        {
            certId = certificateid;
            if(certificatestatus == null)
                certStatus = new CertStatus();
            else
            if(certificatestatus instanceof UnknownStatus)
            {
                certStatus = new CertStatus(2, new DERNull());
            } else
            {
                RevokedStatus revokedstatus = (RevokedStatus)certificatestatus;
                if(revokedstatus.hasRevocationReason())
                    certStatus = new CertStatus(new RevokedInfo(new DERGeneralizedTime(revokedstatus.getRevocationTime()), new CRLReason(revokedstatus.getRevocationReason())));
                else
                    certStatus = new CertStatus(new RevokedInfo(new DERGeneralizedTime(revokedstatus.getRevocationTime()), null));
            }
            thisUpdate = new DERGeneralizedTime(date);
            if(date1 != null)
                nextUpdate = new DERGeneralizedTime(date1);
            else
                nextUpdate = null;
            extensions = x509extensions;
        }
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

    public BasicOCSPRespGenerator(RespID respid)
    {
        list = new ArrayList();
        responseExtensions = null;
        responderID = respid;
    }

    public BasicOCSPRespGenerator(PublicKey publickey)
        throws OCSPException
    {
        list = new ArrayList();
        responseExtensions = null;
        responderID = new RespID(publickey);
    }

    public void addResponse(CertificateID certificateid, CertificateStatus certificatestatus)
    {
        list.add(new ResponseObject(certificateid, certificatestatus, new Date(), null, null));
    }

    public void addResponse(CertificateID certificateid, CertificateStatus certificatestatus, X509Extensions x509extensions)
    {
        list.add(new ResponseObject(certificateid, certificatestatus, new Date(), null, x509extensions));
    }

    public void addResponse(CertificateID certificateid, CertificateStatus certificatestatus, Date date, X509Extensions x509extensions)
    {
        list.add(new ResponseObject(certificateid, certificatestatus, new Date(), date, x509extensions));
    }

    public void addResponse(CertificateID certificateid, CertificateStatus certificatestatus, Date date, Date date1, X509Extensions x509extensions)
    {
        list.add(new ResponseObject(certificateid, certificatestatus, date, date1, x509extensions));
    }

    public void setResponseExtensions(X509Extensions x509extensions)
    {
        responseExtensions = x509extensions;
    }

    private BasicOCSPResp generateResponse(String s, PrivateKey privatekey, X509Certificate ax509certificate[], Date date, String s1, SecureRandom securerandom)
        throws OCSPException, NoSuchProviderException
    {
        Iterator iterator = list.iterator();
        org.bouncycastle.asn1.DERObjectIdentifier derobjectidentifier;
        try
        {
            derobjectidentifier = OCSPUtil.getAlgorithmOID(s);
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("unknown signing algorithm specified");
        }
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        while(iterator.hasNext()) 
            try
            {
                asn1encodablevector.add(((ResponseObject)iterator.next()).toResponse());
            }
            catch(Exception exception1)
            {
                throw new OCSPException("exception creating Request", exception1);
            }
        ResponseData responsedata = new ResponseData(responderID.toASN1Object(), new DERGeneralizedTime(date), new DERSequence(asn1encodablevector), responseExtensions);
        Signature signature = null;
        try
        {
            signature = Signature.getInstance(s, s1);
            if(securerandom != null)
                signature.initSign(privatekey, securerandom);
            else
                signature.initSign(privatekey);
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            throw new OCSPException("exception creating signature: " + nosuchalgorithmexception, nosuchalgorithmexception);
        }
        catch(InvalidKeyException invalidkeyexception)
        {
            throw new OCSPException("exception creating signature: " + invalidkeyexception, invalidkeyexception);
        }
        DERBitString derbitstring = null;
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(responsedata);
            signature.update(bytearrayoutputstream.toByteArray());
            derbitstring = new DERBitString(signature.sign());
        }
        catch(Exception exception2)
        {
            throw new OCSPException("exception processing TBSRequest: " + exception2, exception2);
        }
        org.bouncycastle.asn1.x509.AlgorithmIdentifier algorithmidentifier = OCSPUtil.getSigAlgID(derobjectidentifier);
        if(ax509certificate != null && ax509certificate.length > 0)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            try
            {
                for(int i = 0; i != ax509certificate.length; i++)
                    asn1encodablevector1.add(new X509CertificateStructure((ASN1Sequence)makeObj(ax509certificate[i].getEncoded())));

            }
            catch(IOException ioexception)
            {
                throw new OCSPException("error processing certs", ioexception);
            }
            catch(CertificateEncodingException certificateencodingexception)
            {
                throw new OCSPException("error encoding certs", certificateencodingexception);
            }
            return new BasicOCSPResp(new BasicOCSPResponse(responsedata, algorithmidentifier, derbitstring, new DERSequence(asn1encodablevector1)));
        } else
        {
            return new BasicOCSPResp(new BasicOCSPResponse(responsedata, algorithmidentifier, derbitstring, null));
        }
    }

    public BasicOCSPResp generate(String s, PrivateKey privatekey, X509Certificate ax509certificate[], Date date, String s1)
        throws OCSPException, NoSuchProviderException, IllegalArgumentException
    {
        return generate(s, privatekey, ax509certificate, date, s1, null);
    }

    public BasicOCSPResp generate(String s, PrivateKey privatekey, X509Certificate ax509certificate[], Date date, String s1, SecureRandom securerandom)
        throws OCSPException, NoSuchProviderException, IllegalArgumentException
    {
        if(s == null)
            throw new IllegalArgumentException("no signing algorithm specified");
        else
            return generateResponse(s, privatekey, ax509certificate, date, s1, securerandom);
    }

    public Iterator getSignatureAlgNames()
    {
        return OCSPUtil.getAlgNames();
    }

    private List list;
    private X509Extensions responseExtensions;
    private RespID responderID;
}
