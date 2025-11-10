// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.*;
import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.ocsp.*;

// Referenced classes of package org.bouncycastle.ocsp:
//            BasicOCSPResp, OCSPException

public class OCSPResp
{

    public OCSPResp(OCSPResponse ocspresponse)
    {
        resp = ocspresponse;
    }

    public OCSPResp(byte abyte0[])
        throws IOException
    {
        this(new ASN1InputStream(abyte0));
    }

    public OCSPResp(InputStream inputstream)
        throws IOException
    {
        this(new ASN1InputStream(inputstream));
    }

    private OCSPResp(ASN1InputStream asn1inputstream)
        throws IOException
    {
        try
        {
            resp = OCSPResponse.getInstance(asn1inputstream.readObject());
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            throw new IOException("malformed response: " + illegalargumentexception.getMessage());
        }
        catch(ClassCastException classcastexception)
        {
            throw new IOException("malformed response: " + classcastexception.getMessage());
        }
    }

    public int getStatus()
    {
        return resp.getResponseStatus().getValue().intValue();
    }

    public Object getResponseObject()
        throws OCSPException
    {
        ResponseBytes responsebytes;
        responsebytes = resp.getResponseBytes();
        if(responsebytes == null)
            return null;
        if(!responsebytes.getResponseType().equals(OCSPObjectIdentifiers.id_pkix_ocsp_basic))
            break MISSING_BLOCK_LABEL_86;
        ASN1InputStream asn1inputstream = new ASN1InputStream(responsebytes.getResponse().getOctets());
        return new BasicOCSPResp(BasicOCSPResponse.getInstance(asn1inputstream.readObject()));
        Exception exception;
        exception;
        throw new OCSPException("problem decoding object: " + exception, exception);
        return responsebytes.getResponse();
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
        if(!(obj instanceof OCSPResp))
        {
            return false;
        } else
        {
            OCSPResp ocspresp = (OCSPResp)obj;
            return resp.equals(ocspresp.resp);
        }
    }

    public int hashCode()
    {
        return resp.hashCode();
    }

    private OCSPResponse resp;
}
