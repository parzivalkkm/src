// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.SignedData;
import org.bouncycastle.util.StreamParsingException;
import org.bouncycastle.x509.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PEMUtil, ProviderUtil

public class X509AttrCertParser extends X509StreamParserSpi
{

    public X509AttrCertParser()
    {
        sData = null;
        sDataObjectCount = 0;
        currentStream = null;
    }

    private X509AttributeCertificate readDERCertificate(InputStream inputstream)
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(inputstream, ProviderUtil.getReadLimit(inputstream));
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        if(asn1sequence.size() > 1 && (asn1sequence.getObjectAt(0) instanceof DERObjectIdentifier) && asn1sequence.getObjectAt(0).equals(PKCSObjectIdentifiers.signedData))
        {
            sData = (new SignedData(ASN1Sequence.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true))).getCertificates();
            return getCertificate();
        } else
        {
            return new X509V2AttributeCertificate(asn1sequence.getEncoded());
        }
    }

    private X509AttributeCertificate getCertificate()
        throws IOException
    {
        if(sData != null)
            while(sDataObjectCount < sData.size()) 
            {
                org.bouncycastle.asn1.DEREncodable derencodable = sData.getObjectAt(sDataObjectCount++);
                if((derencodable instanceof ASN1TaggedObject) && ((ASN1TaggedObject)derencodable).getTagNo() == 2)
                    return new X509V2AttributeCertificate(ASN1Sequence.getInstance((ASN1TaggedObject)derencodable, false).getEncoded());
            }
        return null;
    }

    private X509AttributeCertificate readPEMCertificate(InputStream inputstream)
        throws IOException
    {
        ASN1Sequence asn1sequence = PEM_PARSER.readPEMObject(inputstream);
        if(asn1sequence != null)
            return new X509V2AttributeCertificate(asn1sequence.getEncoded());
        else
            return null;
    }

    public void engineInit(InputStream inputstream)
    {
        currentStream = inputstream;
        sData = null;
        sDataObjectCount = 0;
        if(!currentStream.markSupported())
            currentStream = new BufferedInputStream(currentStream);
    }

    public Object engineRead()
        throws StreamParsingException
    {
        if(sData == null)
            break MISSING_BLOCK_LABEL_38;
        if(sDataObjectCount != sData.size())
            return getCertificate();
        sData = null;
        sDataObjectCount = 0;
        return null;
        int i;
        currentStream.mark(10);
        i = currentStream.read();
        if(i == -1)
            return null;
        if(i == 48)
            break MISSING_BLOCK_LABEL_84;
        currentStream.reset();
        return readPEMCertificate(currentStream);
        currentStream.reset();
        return readDERCertificate(currentStream);
        Exception exception;
        exception;
        throw new StreamParsingException(exception.toString(), exception);
    }

    public Collection engineReadAll()
        throws StreamParsingException
    {
        ArrayList arraylist = new ArrayList();
        X509AttributeCertificate x509attributecertificate;
        while((x509attributecertificate = (X509AttributeCertificate)engineRead()) != null) 
            arraylist.add(x509attributecertificate);
        return arraylist;
    }

    private static final PEMUtil PEM_PARSER = new PEMUtil("ATTRIBUTE CERTIFICATE");
    private ASN1Set sData;
    private int sDataObjectCount;
    private InputStream currentStream;

}
