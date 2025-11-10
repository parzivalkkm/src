// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.security.PrivateKey;
import java.security.cert.CRL;
import java.security.cert.Certificate;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfSignature, PdfPKCS7, PdfString, PdfName, 
//            PdfNumber

public abstract class PdfSigGenericPKCS extends PdfSignature
{
    public static class PPKMS extends PdfSigGenericPKCS
    {

        public PPKMS()
        {
            super(PdfName.ADOBE_PPKMS, PdfName.ADBE_PKCS7_SHA1);
            hashAlgorithm = "SHA1";
        }

        public PPKMS(String s)
        {
            this();
            provider = s;
        }
    }

    public static class PPKLite extends PdfSigGenericPKCS
    {

        public PPKLite()
        {
            super(PdfName.ADOBE_PPKLITE, PdfName.ADBE_X509_RSA_SHA1);
            hashAlgorithm = "SHA1";
            put(PdfName.R, new PdfNumber(0x10005));
        }

        public PPKLite(String s)
        {
            this();
            provider = s;
        }
    }

    public static class VeriSign extends PdfSigGenericPKCS
    {

        public VeriSign()
        {
            super(PdfName.VERISIGN_PPKVS, PdfName.ADBE_PKCS7_DETACHED);
            hashAlgorithm = "MD5";
            put(PdfName.R, new PdfNumber(0x10001));
        }

        public VeriSign(String s)
        {
            this();
            provider = s;
        }
    }


    public PdfSigGenericPKCS(PdfName pdfname, PdfName pdfname1)
    {
        super(pdfname, pdfname1);
        provider = null;
    }

    public void setSignInfo(PrivateKey privatekey, Certificate acertificate[], CRL acrl[])
    {
        try
        {
            pkcs = new PdfPKCS7(privatekey, acertificate, acrl, hashAlgorithm, provider, PdfName.ADBE_PKCS7_SHA1.equals(get(PdfName.SUBFILTER)));
            pkcs.setExternalDigest(externalDigest, externalRSAdata, digestEncryptionAlgorithm);
            if(PdfName.ADBE_X509_RSA_SHA1.equals(get(PdfName.SUBFILTER)))
            {
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                for(int i = 0; i < acertificate.length; i++)
                    bytearrayoutputstream.write(acertificate[i].getEncoded());

                bytearrayoutputstream.close();
                setCert(bytearrayoutputstream.toByteArray());
                setContents(pkcs.getEncodedPKCS1());
            } else
            {
                setContents(pkcs.getEncodedPKCS7());
            }
            name = PdfPKCS7.getSubjectFields(pkcs.getSigningCertificate()).getField("CN");
            if(name != null)
                put(PdfName.NAME, new PdfString(name, "UnicodeBig"));
            pkcs = new PdfPKCS7(privatekey, acertificate, acrl, hashAlgorithm, provider, PdfName.ADBE_PKCS7_SHA1.equals(get(PdfName.SUBFILTER)));
            pkcs.setExternalDigest(externalDigest, externalRSAdata, digestEncryptionAlgorithm);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public void setExternalDigest(byte abyte0[], byte abyte1[], String s)
    {
        externalDigest = abyte0;
        externalRSAdata = abyte1;
        digestEncryptionAlgorithm = s;
    }

    public String getName()
    {
        return name;
    }

    public PdfPKCS7 getSigner()
    {
        return pkcs;
    }

    public byte[] getSignerContents()
    {
        if(PdfName.ADBE_X509_RSA_SHA1.equals(get(PdfName.SUBFILTER)))
            return pkcs.getEncodedPKCS1();
        else
            return pkcs.getEncodedPKCS7();
    }

    protected String hashAlgorithm;
    protected String provider;
    protected PdfPKCS7 pkcs;
    protected String name;
    private byte externalDigest[];
    private byte externalRSAdata[];
    private String digestEncryptionAlgorithm;
}
