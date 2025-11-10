// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.*;
import java.security.*;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.crypto.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package com.lowagie.text.pdf:
//            BadPdfFormatException, PdfPublicKeyRecipient, PdfArray, PdfLiteral, 
//            PdfContentByte

public class PdfPublicKeySecurityHandler
{

    public PdfPublicKeySecurityHandler()
    {
        recipients = null;
        seed = new byte[20];
        try
        {
            KeyGenerator keygenerator = KeyGenerator.getInstance("AES");
            keygenerator.init(192, new SecureRandom());
            SecretKey secretkey = keygenerator.generateKey();
            System.arraycopy(secretkey.getEncoded(), 0, seed, 0, 20);
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            seed = SecureRandom.getSeed(20);
        }
        recipients = new ArrayList();
    }

    public static byte[] unescapedString(byte abyte0[])
        throws BadPdfFormatException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        int i = 0;
        if(abyte0[0] != 40 && abyte0[abyte0.length - 1] != 41)
            throw new BadPdfFormatException("Expect '(' and ')' at begin and end of the string.");
        for(; i < abyte0.length; i++)
            if(abyte0[i] == 92)
            {
                i++;
                switch(abyte0[i])
                {
                case 98: // 'b'
                    bytearrayoutputstream.write(8);
                    break;

                case 102: // 'f'
                    bytearrayoutputstream.write(12);
                    break;

                case 116: // 't'
                    bytearrayoutputstream.write(9);
                    break;

                case 110: // 'n'
                    bytearrayoutputstream.write(10);
                    break;

                case 114: // 'r'
                    bytearrayoutputstream.write(13);
                    break;

                case 40: // '('
                    bytearrayoutputstream.write(40);
                    break;

                case 41: // ')'
                    bytearrayoutputstream.write(41);
                    break;

                case 92: // '\\'
                    bytearrayoutputstream.write(92);
                    break;
                }
            } else
            {
                bytearrayoutputstream.write(abyte0[i]);
            }

        return bytearrayoutputstream.toByteArray();
    }

    public void addRecipient(PdfPublicKeyRecipient pdfpublickeyrecipient)
    {
        recipients.add(pdfpublickeyrecipient);
    }

    protected byte[] getSeed()
    {
        return (byte[])seed.clone();
    }

    public int getRecipientsSize()
    {
        return recipients.size();
    }

    public byte[] getEncodedRecipient(int i)
        throws IOException, GeneralSecurityException
    {
        PdfPublicKeyRecipient pdfpublickeyrecipient = (PdfPublicKeyRecipient)recipients.get(i);
        byte abyte0[] = pdfpublickeyrecipient.getCms();
        if(abyte0 != null)
        {
            return abyte0;
        } else
        {
            java.security.cert.Certificate certificate = pdfpublickeyrecipient.getCertificate();
            int j = pdfpublickeyrecipient.getPermission();
            byte byte0 = 3;
            j |= byte0 != 3 ? -64 : 0xfffff0c0;
            j &= -4;
            j++;
            byte abyte2[] = new byte[24];
            byte byte1 = (byte)j;
            byte byte2 = (byte)(j >> 8);
            byte byte3 = (byte)(j >> 16);
            byte byte4 = (byte)(j >> 24);
            System.arraycopy(seed, 0, abyte2, 0, 20);
            abyte2[20] = byte4;
            abyte2[21] = byte3;
            abyte2[22] = byte2;
            abyte2[23] = byte1;
            DERObject derobject = createDERForRecipient(abyte2, (X509Certificate)certificate);
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(derobject);
            byte abyte1[] = bytearrayoutputstream.toByteArray();
            pdfpublickeyrecipient.setCms(abyte1);
            return abyte1;
        }
    }

    public PdfArray getEncodedRecipients()
        throws IOException, GeneralSecurityException
    {
        PdfArray pdfarray = new PdfArray();
        Object obj = null;
        for(int i = 0; i < recipients.size(); i++)
            try
            {
                byte abyte0[] = getEncodedRecipient(i);
                pdfarray.add(new PdfLiteral(PdfContentByte.escapeString(abyte0)));
            }
            catch(GeneralSecurityException generalsecurityexception)
            {
                pdfarray = null;
            }
            catch(IOException ioexception)
            {
                pdfarray = null;
            }

        return pdfarray;
    }

    private DERObject createDERForRecipient(byte abyte0[], X509Certificate x509certificate)
        throws IOException, GeneralSecurityException
    {
        String s = "1.2.840.113549.3.2";
        AlgorithmParameterGenerator algorithmparametergenerator = AlgorithmParameterGenerator.getInstance(s);
        AlgorithmParameters algorithmparameters = algorithmparametergenerator.generateParameters();
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(algorithmparameters.getEncoded("ASN.1"));
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        DERObject derobject = asn1inputstream.readObject();
        KeyGenerator keygenerator = KeyGenerator.getInstance(s);
        keygenerator.init(128);
        SecretKey secretkey = keygenerator.generateKey();
        Cipher cipher = Cipher.getInstance(s);
        cipher.init(1, secretkey, algorithmparameters);
        byte abyte1[] = cipher.doFinal(abyte0);
        DEROctetString deroctetstring = new DEROctetString(abyte1);
        KeyTransRecipientInfo keytransrecipientinfo = computeRecipientInfo(x509certificate, secretkey.getEncoded());
        DERSet derset = new DERSet(new RecipientInfo(keytransrecipientinfo));
        AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier(s), derobject);
        EncryptedContentInfo encryptedcontentinfo = new EncryptedContentInfo(PKCSObjectIdentifiers.data, algorithmidentifier, deroctetstring);
        EnvelopedData envelopeddata = new EnvelopedData(null, derset, encryptedcontentinfo, null);
        ContentInfo contentinfo = new ContentInfo(PKCSObjectIdentifiers.envelopedData, envelopeddata);
        return contentinfo.getDERObject();
    }

    private KeyTransRecipientInfo computeRecipientInfo(X509Certificate x509certificate, byte abyte0[])
        throws GeneralSecurityException, IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(x509certificate.getTBSCertificate()));
        TBSCertificateStructure tbscertificatestructure = TBSCertificateStructure.getInstance(asn1inputstream.readObject());
        AlgorithmIdentifier algorithmidentifier = tbscertificatestructure.getSubjectPublicKeyInfo().getAlgorithmId();
        IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(tbscertificatestructure.getIssuer(), tbscertificatestructure.getSerialNumber().getValue());
        Cipher cipher = Cipher.getInstance(algorithmidentifier.getObjectId().getId());
        cipher.init(1, x509certificate);
        DEROctetString deroctetstring = new DEROctetString(cipher.doFinal(abyte0));
        RecipientIdentifier recipientidentifier = new RecipientIdentifier(issuerandserialnumber);
        return new KeyTransRecipientInfo(recipientidentifier, algorithmidentifier, deroctetstring);
    }

    static final int SEED_LENGTH = 20;
    private ArrayList recipients;
    private byte seed[];
}
