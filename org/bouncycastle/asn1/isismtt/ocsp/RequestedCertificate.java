// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.ocsp;

import java.io.IOException;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509CertificateStructure;

public class RequestedCertificate extends ASN1Encodable
    implements ASN1Choice
{

    public static RequestedCertificate getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RequestedCertificate))
            return (RequestedCertificate)obj;
        if(obj instanceof ASN1Sequence)
            return new RequestedCertificate(X509CertificateStructure.getInstance(obj));
        if(obj instanceof ASN1TaggedObject)
            return new RequestedCertificate((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static RequestedCertificate getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(!flag)
            throw new IllegalArgumentException("choice item must be explicitly tagged");
        else
            return getInstance(asn1taggedobject.getObject());
    }

    private RequestedCertificate(ASN1TaggedObject asn1taggedobject)
    {
        if(asn1taggedobject.getTagNo() == 0)
            publicKeyCert = ASN1OctetString.getInstance(asn1taggedobject, true).getOctets();
        else
        if(asn1taggedobject.getTagNo() == 1)
            attributeCert = ASN1OctetString.getInstance(asn1taggedobject, true).getOctets();
        else
            throw new IllegalArgumentException("unknown tag number: " + asn1taggedobject.getTagNo());
    }

    public RequestedCertificate(X509CertificateStructure x509certificatestructure)
    {
        cert = x509certificatestructure;
    }

    public RequestedCertificate(int i, byte abyte0[])
    {
        this(((ASN1TaggedObject) (new DERTaggedObject(i, new DEROctetString(abyte0)))));
    }

    public int getType()
    {
        if(cert != null)
            return -1;
        return publicKeyCert == null ? 1 : 0;
    }

    public byte[] getCertificateBytes()
    {
        if(cert == null)
            break MISSING_BLOCK_LABEL_43;
        return cert.getEncoded();
        IOException ioexception;
        ioexception;
        throw new IllegalStateException("can't decode certificate: " + ioexception);
        if(publicKeyCert != null)
            return publicKeyCert;
        else
            return attributeCert;
    }

    public DERObject toASN1Object()
    {
        if(publicKeyCert != null)
            return new DERTaggedObject(0, new DEROctetString(publicKeyCert));
        if(attributeCert != null)
            return new DERTaggedObject(1, new DEROctetString(attributeCert));
        else
            return cert.getDERObject();
    }

    public static final int certificate = -1;
    public static final int publicKeyCertificate = 0;
    public static final int attributeCertificate = 1;
    private X509CertificateStructure cert;
    private byte publicKeyCert[];
    private byte attributeCert[];
}
