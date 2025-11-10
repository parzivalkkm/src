// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1OutputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DERObject;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.ocsp.OCSPRequest;
import org.bouncycastle.asn1.ocsp.Request;
import org.bouncycastle.asn1.ocsp.Signature;
import org.bouncycastle.asn1.ocsp.TBSRequest;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.X509CertificateStructure;
import org.bouncycastle.asn1.x509.X509Extensions;
import org.bouncycastle.jce.X509Principal;

// Referenced classes of package org.bouncycastle.ocsp:
//            OCSPException, OCSPReq, OCSPUtil, CertificateID

public class OCSPReqGenerator
{
    private class RequestObject
    {

        public Request toRequest()
            throws Exception
        {
            return new Request(certId.toASN1Object(), extensions);
        }

        CertificateID certId;
        X509Extensions extensions;

        public RequestObject(CertificateID certificateid, X509Extensions x509extensions)
        {
            certId = certificateid;
            extensions = x509extensions;
        }
    }


    public OCSPReqGenerator()
    {
        list = new ArrayList();
        requestorName = null;
        requestExtensions = null;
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

    public void addRequest(CertificateID certificateid)
    {
        list.add(new RequestObject(certificateid, null));
    }

    public void addRequest(CertificateID certificateid, X509Extensions x509extensions)
    {
        list.add(new RequestObject(certificateid, x509extensions));
    }

    public void setRequestorName(X500Principal x500principal)
    {
        try
        {
            requestorName = new GeneralName(4, new X509Principal(x500principal.getEncoded()));
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("cannot encode principal: " + ioexception);
        }
    }

    public void setRequestorName(GeneralName generalname)
    {
        requestorName = generalname;
    }

    public void setRequestExtensions(X509Extensions x509extensions)
    {
        requestExtensions = x509extensions;
    }

    private OCSPReq generateRequest(DERObjectIdentifier derobjectidentifier, PrivateKey privatekey, X509Certificate ax509certificate[], String s, SecureRandom securerandom)
        throws OCSPException, NoSuchProviderException
    {
        Iterator iterator = list.iterator();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        while(iterator.hasNext()) 
            try
            {
                asn1encodablevector.add(((RequestObject)iterator.next()).toRequest());
            }
            catch(Exception exception)
            {
                throw new OCSPException("exception creating Request", exception);
            }
        TBSRequest tbsrequest = new TBSRequest(requestorName, new DERSequence(asn1encodablevector), requestExtensions);
        Object obj = null;
        Signature signature1 = null;
        if(derobjectidentifier != null)
        {
            if(requestorName == null)
                throw new OCSPException("requestorName must be specified if request is signed.");
            java.security.Signature signature;
            try
            {
                signature = java.security.Signature.getInstance(derobjectidentifier.getId(), s);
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
                ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
                asn1outputstream.writeObject(tbsrequest);
                signature.update(bytearrayoutputstream.toByteArray());
                derbitstring = new DERBitString(signature.sign());
            }
            catch(Exception exception1)
            {
                throw new OCSPException("exception processing TBSRequest: " + exception1, exception1);
            }
            AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(derobjectidentifier, new DERNull());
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
                signature1 = new Signature(algorithmidentifier, derbitstring, new DERSequence(asn1encodablevector1));
            } else
            {
                signature1 = new Signature(algorithmidentifier, derbitstring);
            }
        }
        return new OCSPReq(new OCSPRequest(tbsrequest, signature1));
    }

    public OCSPReq generate()
        throws OCSPException
    {
        return generateRequest(null, null, null, null, null);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new OCSPException("no provider! - " + nosuchproviderexception, nosuchproviderexception);
    }

    public OCSPReq generate(String s, PrivateKey privatekey, X509Certificate ax509certificate[], String s1)
        throws OCSPException, NoSuchProviderException, IllegalArgumentException
    {
        return generate(s, privatekey, ax509certificate, s1, null);
    }

    public OCSPReq generate(String s, PrivateKey privatekey, X509Certificate ax509certificate[], String s1, SecureRandom securerandom)
        throws OCSPException, NoSuchProviderException, IllegalArgumentException
    {
        if(s == null)
            throw new IllegalArgumentException("no signing algorithm specified");
        DERObjectIdentifier derobjectidentifier = OCSPUtil.getAlgorithmOID(s);
        return generateRequest(derobjectidentifier, privatekey, ax509certificate, s1, securerandom);
        IllegalArgumentException illegalargumentexception;
        illegalargumentexception;
        throw new IllegalArgumentException("unknown signing algorithm specified: " + s);
    }

    public Iterator getSignatureAlgNames()
    {
        return OCSPUtil.getAlgNames();
    }

    private List list;
    private GeneralName requestorName;
    private X509Extensions requestExtensions;
}
