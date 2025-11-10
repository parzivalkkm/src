// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.ocsp;

import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.cert.X509Extension;
import java.text.ParseException;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERGeneralizedTime;
import org.bouncycastle.asn1.DERInteger;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.DEROutputStream;
import org.bouncycastle.asn1.ocsp.ResponseData;
import org.bouncycastle.asn1.ocsp.SingleResponse;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.ocsp:
//            RespID, SingleResp

public class RespData
    implements X509Extension
{

    public RespData(ResponseData responsedata)
    {
        data = responsedata;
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

    ResponseData data;
}
