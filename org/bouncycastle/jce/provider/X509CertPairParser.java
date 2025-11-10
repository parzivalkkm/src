// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.security.cert.CertificateParsingException;
import java.util.*;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.CertificatePair;
import org.bouncycastle.util.StreamParsingException;
import org.bouncycastle.x509.X509CertificatePair;
import org.bouncycastle.x509.X509StreamParserSpi;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ProviderUtil

public class X509CertPairParser extends X509StreamParserSpi
{

    public X509CertPairParser()
    {
        currentStream = null;
    }

    private X509CertificatePair readDERCrossCertificatePair(InputStream inputstream)
        throws IOException, CertificateParsingException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(inputstream, ProviderUtil.getReadLimit(inputstream));
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        CertificatePair certificatepair = CertificatePair.getInstance(asn1sequence);
        return new X509CertificatePair(certificatepair);
    }

    public void engineInit(InputStream inputstream)
    {
        currentStream = inputstream;
        if(!currentStream.markSupported())
            currentStream = new BufferedInputStream(currentStream);
    }

    public Object engineRead()
        throws StreamParsingException
    {
        int i;
        currentStream.mark(10);
        i = currentStream.read();
        if(i == -1)
            return null;
        currentStream.reset();
        return readDERCrossCertificatePair(currentStream);
        Exception exception;
        exception;
        throw new StreamParsingException(exception.toString(), exception);
    }

    public Collection engineReadAll()
        throws StreamParsingException
    {
        ArrayList arraylist = new ArrayList();
        X509CertificatePair x509certificatepair;
        while((x509certificatepair = (X509CertificatePair)engineRead()) != null) 
            arraylist.add(x509certificatepair);
        return arraylist;
    }

    private InputStream currentStream;
}
