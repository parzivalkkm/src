// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.X509CertificateStructure;

// Referenced classes of package org.bouncycastle.cms:
//            CMSException

class CMSUtils
{

    CMSUtils()
    {
    }

    static int getMaximumMemory()
    {
        long l = RUNTIME.maxMemory();
        if(l > 0x7fffffffL)
            return 0x7fffffff;
        else
            return (int)l;
    }

    static ContentInfo readContentInfo(byte abyte0[])
        throws CMSException
    {
        return readContentInfo(new ASN1InputStream(abyte0));
    }

    static ContentInfo readContentInfo(InputStream inputstream)
        throws CMSException
    {
        return readContentInfo(new ASN1InputStream(inputstream, getMaximumMemory()));
    }

    static List getCertificatesFromStore(CertStore certstore)
        throws CertStoreException, CMSException
    {
        ArrayList arraylist = new ArrayList();
        X509Certificate x509certificate;
        for(Iterator iterator = certstore.getCertificates(null).iterator(); iterator.hasNext(); arraylist.add(X509CertificateStructure.getInstance(ASN1Object.fromByteArray(x509certificate.getEncoded()))))
            x509certificate = (X509Certificate)iterator.next();

        return arraylist;
        Object obj;
        obj;
        throw new CMSException("error processing certs", ((Exception) (obj)));
        obj;
        throw new CMSException("error processing certs", ((Exception) (obj)));
        obj;
        throw new CMSException("error encoding certs", ((Exception) (obj)));
    }

    static List getCRLsFromStore(CertStore certstore)
        throws CertStoreException, CMSException
    {
        ArrayList arraylist = new ArrayList();
        X509CRL x509crl;
        for(Iterator iterator = certstore.getCRLs(null).iterator(); iterator.hasNext(); arraylist.add(CertificateList.getInstance(ASN1Object.fromByteArray(x509crl.getEncoded()))))
            x509crl = (X509CRL)iterator.next();

        return arraylist;
        Object obj;
        obj;
        throw new CMSException("error processing crls", ((Exception) (obj)));
        obj;
        throw new CMSException("error processing crls", ((Exception) (obj)));
        obj;
        throw new CMSException("error encoding crls", ((Exception) (obj)));
    }

    static ASN1Set createBerSetFromList(List list)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(Iterator iterator = list.iterator(); iterator.hasNext(); asn1encodablevector.add((DEREncodable)iterator.next()));
        return new BERSet(asn1encodablevector);
    }

    static ASN1Set createDerSetFromList(List list)
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(Iterator iterator = list.iterator(); iterator.hasNext(); asn1encodablevector.add((DEREncodable)iterator.next()));
        return new DERSet(asn1encodablevector);
    }

    private static ContentInfo readContentInfo(ASN1InputStream asn1inputstream)
        throws CMSException
    {
        return ContentInfo.getInstance(asn1inputstream.readObject());
        Object obj;
        obj;
        throw new CMSException("IOException reading content.", ((Exception) (obj)));
        obj;
        throw new CMSException("Malformed content.", ((Exception) (obj)));
        obj;
        throw new CMSException("Malformed content.", ((Exception) (obj)));
    }

    public static byte[] streamToByteArray(InputStream inputstream)
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        int i;
        while((i = inputstream.read()) >= 0) 
            bytearrayoutputstream.write(i);
        return bytearrayoutputstream.toByteArray();
    }

    private static final Runtime RUNTIME = Runtime.getRuntime();

}
