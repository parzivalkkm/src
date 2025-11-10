// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.crypto.ARCFOUREncryption;
import java.io.*;
import java.security.MessageDigest;
import java.security.cert.Certificate;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfPublicKeySecurityHandler, ByteBuffer, PdfLiteral, PdfDictionary, 
//            PdfNumber, OutputStreamEncryption, StandardDecryption, PdfPublicKeyRecipient, 
//            PdfName, PdfBoolean, PdfContentByte, PdfObject

public class PdfEncryption
{

    public PdfEncryption()
    {
        extra = new byte[5];
        ownerKey = new byte[32];
        userKey = new byte[32];
        publicKeyHandler = null;
        arcfour = new ARCFOUREncryption();
        try
        {
            md5 = MessageDigest.getInstance("MD5");
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        publicKeyHandler = new PdfPublicKeySecurityHandler();
    }

    public PdfEncryption(PdfEncryption pdfencryption)
    {
        this();
        mkey = (byte[])pdfencryption.mkey.clone();
        ownerKey = (byte[])pdfencryption.ownerKey.clone();
        userKey = (byte[])pdfencryption.userKey.clone();
        permissions = pdfencryption.permissions;
        if(pdfencryption.documentID != null)
            documentID = (byte[])pdfencryption.documentID.clone();
        revision = pdfencryption.revision;
        keyLength = pdfencryption.keyLength;
        encryptMetadata = pdfencryption.encryptMetadata;
        embeddedFilesOnly = pdfencryption.embeddedFilesOnly;
        publicKeyHandler = pdfencryption.publicKeyHandler;
    }

    public void setCryptoMode(int i, int j)
    {
        cryptoMode = i;
        encryptMetadata = (i & 8) == 0;
        embeddedFilesOnly = (i & 0x18) != 0;
        i &= 7;
        switch(i)
        {
        case 0: // '\0'
            encryptMetadata = true;
            embeddedFilesOnly = false;
            keyLength = 40;
            revision = 2;
            break;

        case 1: // '\001'
            embeddedFilesOnly = false;
            if(j > 0)
                keyLength = j;
            else
                keyLength = 128;
            revision = 3;
            break;

        case 2: // '\002'
            keyLength = 128;
            revision = 4;
            break;

        default:
            throw new IllegalArgumentException("No valid encryption mode");
        }
    }

    public int getCryptoMode()
    {
        return cryptoMode;
    }

    public boolean isMetadataEncrypted()
    {
        return encryptMetadata;
    }

    public boolean isEmbeddedFilesOnly()
    {
        return embeddedFilesOnly;
    }

    private byte[] padPassword(byte abyte0[])
    {
        byte abyte1[] = new byte[32];
        if(abyte0 == null)
        {
            System.arraycopy(pad, 0, abyte1, 0, 32);
        } else
        {
            System.arraycopy(abyte0, 0, abyte1, 0, Math.min(abyte0.length, 32));
            if(abyte0.length < 32)
                System.arraycopy(pad, 0, abyte1, abyte0.length, 32 - abyte0.length);
        }
        return abyte1;
    }

    private byte[] computeOwnerKey(byte abyte0[], byte abyte1[])
    {
        byte abyte2[] = new byte[32];
        byte abyte3[] = md5.digest(abyte1);
        if(revision == 3 || revision == 4)
        {
            byte abyte4[] = new byte[keyLength / 8];
            for(int i = 0; i < 50; i++)
                System.arraycopy(md5.digest(abyte3), 0, abyte3, 0, abyte4.length);

            System.arraycopy(abyte0, 0, abyte2, 0, 32);
            for(int j = 0; j < 20; j++)
            {
                for(int k = 0; k < abyte4.length; k++)
                    abyte4[k] = (byte)(abyte3[k] ^ j);

                arcfour.prepareARCFOURKey(abyte4);
                arcfour.encryptARCFOUR(abyte2);
            }

        } else
        {
            arcfour.prepareARCFOURKey(abyte3, 0, 5);
            arcfour.encryptARCFOUR(abyte0, abyte2);
        }
        return abyte2;
    }

    private void setupGlobalEncryptionKey(byte abyte0[], byte abyte1[], byte abyte2[], int i)
    {
        documentID = abyte0;
        ownerKey = abyte2;
        permissions = i;
        mkey = new byte[keyLength / 8];
        md5.reset();
        md5.update(abyte1);
        md5.update(abyte2);
        byte abyte3[] = new byte[4];
        abyte3[0] = (byte)i;
        abyte3[1] = (byte)(i >> 8);
        abyte3[2] = (byte)(i >> 16);
        abyte3[3] = (byte)(i >> 24);
        md5.update(abyte3, 0, 4);
        if(abyte0 != null)
            md5.update(abyte0);
        if(!encryptMetadata)
            md5.update(metadataPad);
        byte abyte4[] = new byte[mkey.length];
        System.arraycopy(md5.digest(), 0, abyte4, 0, mkey.length);
        if(revision == 3 || revision == 4)
        {
            for(int j = 0; j < 50; j++)
                System.arraycopy(md5.digest(abyte4), 0, abyte4, 0, mkey.length);

        }
        System.arraycopy(abyte4, 0, mkey, 0, mkey.length);
    }

    private void setupUserKey()
    {
        if(revision == 3 || revision == 4)
        {
            md5.update(pad);
            byte abyte0[] = md5.digest(documentID);
            System.arraycopy(abyte0, 0, userKey, 0, 16);
            for(int i = 16; i < 32; i++)
                userKey[i] = 0;

            for(int j = 0; j < 20; j++)
            {
                for(int k = 0; k < mkey.length; k++)
                    abyte0[k] = (byte)(mkey[k] ^ j);

                arcfour.prepareARCFOURKey(abyte0, 0, mkey.length);
                arcfour.encryptARCFOUR(userKey, 0, 16);
            }

        } else
        {
            arcfour.prepareARCFOURKey(mkey);
            arcfour.encryptARCFOUR(pad, userKey);
        }
    }

    public void setupAllKeys(byte abyte0[], byte abyte1[], int i)
    {
        if(abyte1 == null || abyte1.length == 0)
            abyte1 = md5.digest(createDocumentId());
        i |= revision != 3 && revision != 4 ? -64 : 0xfffff0c0;
        i &= -4;
        byte abyte2[] = padPassword(abyte0);
        byte abyte3[] = padPassword(abyte1);
        ownerKey = computeOwnerKey(abyte2, abyte3);
        documentID = createDocumentId();
        setupByUserPad(documentID, abyte2, ownerKey, i);
    }

    public static byte[] createDocumentId()
    {
        MessageDigest messagedigest;
        try
        {
            messagedigest = MessageDigest.getInstance("MD5");
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        long l = System.currentTimeMillis();
        long l1 = Runtime.getRuntime().freeMemory();
        String s = l + "+" + l1 + "+" + seq++;
        return messagedigest.digest(s.getBytes());
    }

    public void setupByUserPassword(byte abyte0[], byte abyte1[], byte abyte2[], int i)
    {
        setupByUserPad(abyte0, padPassword(abyte1), abyte2, i);
    }

    private void setupByUserPad(byte abyte0[], byte abyte1[], byte abyte2[], int i)
    {
        setupGlobalEncryptionKey(abyte0, abyte1, abyte2, i);
        setupUserKey();
    }

    public void setupByOwnerPassword(byte abyte0[], byte abyte1[], byte abyte2[], byte abyte3[], int i)
    {
        setupByOwnerPad(abyte0, padPassword(abyte1), abyte2, abyte3, i);
    }

    private void setupByOwnerPad(byte abyte0[], byte abyte1[], byte abyte2[], byte abyte3[], int i)
    {
        byte abyte4[] = computeOwnerKey(abyte3, abyte1);
        setupGlobalEncryptionKey(abyte0, abyte4, abyte3, i);
        setupUserKey();
    }

    public void setupByEncryptionKey(byte abyte0[], int i)
    {
        mkey = new byte[i / 8];
        System.arraycopy(abyte0, 0, mkey, 0, mkey.length);
    }

    public void setHashKey(int i, int j)
    {
        md5.reset();
        extra[0] = (byte)i;
        extra[1] = (byte)(i >> 8);
        extra[2] = (byte)(i >> 16);
        extra[3] = (byte)j;
        extra[4] = (byte)(j >> 8);
        md5.update(mkey);
        md5.update(extra);
        if(revision == 4)
            md5.update(salt);
        key = md5.digest();
        keySize = mkey.length + 5;
        if(keySize > 16)
            keySize = 16;
    }

    public static PdfObject createInfoId(byte abyte0[])
    {
        ByteBuffer bytebuffer = new ByteBuffer(90);
        bytebuffer.append('[').append('<');
        for(int i = 0; i < 16; i++)
            bytebuffer.appendHex(abyte0[i]);

        bytebuffer.append('>').append('<');
        abyte0 = createDocumentId();
        for(int j = 0; j < 16; j++)
            bytebuffer.appendHex(abyte0[j]);

        bytebuffer.append('>').append(']');
        return new PdfLiteral(bytebuffer.toByteArray());
    }

    public PdfDictionary getEncryptionDictionary()
    {
        PdfDictionary pdfdictionary = new PdfDictionary();
        if(publicKeyHandler.getRecipientsSize() > 0)
        {
            PdfArray pdfarray = null;
            pdfdictionary.put(PdfName.FILTER, PdfName.PUBSEC);
            pdfdictionary.put(PdfName.R, new PdfNumber(revision));
            try
            {
                pdfarray = publicKeyHandler.getEncodedRecipients();
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            if(revision == 2)
            {
                pdfdictionary.put(PdfName.V, new PdfNumber(1));
                pdfdictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S4);
                pdfdictionary.put(PdfName.RECIPIENTS, pdfarray);
            } else
            if(revision == 3 && encryptMetadata)
            {
                pdfdictionary.put(PdfName.V, new PdfNumber(2));
                pdfdictionary.put(PdfName.LENGTH, new PdfNumber(128));
                pdfdictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S4);
                pdfdictionary.put(PdfName.RECIPIENTS, pdfarray);
            } else
            {
                pdfdictionary.put(PdfName.R, new PdfNumber(4));
                pdfdictionary.put(PdfName.V, new PdfNumber(4));
                pdfdictionary.put(PdfName.SUBFILTER, PdfName.ADBE_PKCS7_S5);
                PdfDictionary pdfdictionary2 = new PdfDictionary();
                pdfdictionary2.put(PdfName.RECIPIENTS, pdfarray);
                if(!encryptMetadata)
                    pdfdictionary2.put(PdfName.ENCRYPTMETADATA, PdfBoolean.PDFFALSE);
                if(revision == 4)
                    pdfdictionary2.put(PdfName.CFM, PdfName.AESV2);
                else
                    pdfdictionary2.put(PdfName.CFM, PdfName.V2);
                PdfDictionary pdfdictionary4 = new PdfDictionary();
                pdfdictionary4.put(PdfName.DEFAULTCRYPTFILTER, pdfdictionary2);
                pdfdictionary.put(PdfName.CF, pdfdictionary4);
                if(embeddedFilesOnly)
                {
                    pdfdictionary.put(PdfName.EFF, PdfName.DEFAULTCRYPTFILTER);
                    pdfdictionary.put(PdfName.STRF, PdfName.IDENTITY);
                    pdfdictionary.put(PdfName.STMF, PdfName.IDENTITY);
                } else
                {
                    pdfdictionary.put(PdfName.STRF, PdfName.DEFAULTCRYPTFILTER);
                    pdfdictionary.put(PdfName.STMF, PdfName.DEFAULTCRYPTFILTER);
                }
            }
            MessageDigest messagedigest = null;
            Object obj = null;
            try
            {
                messagedigest = MessageDigest.getInstance("SHA-1");
                messagedigest.update(publicKeyHandler.getSeed());
                for(int i = 0; i < publicKeyHandler.getRecipientsSize(); i++)
                {
                    byte abyte0[] = publicKeyHandler.getEncodedRecipient(i);
                    messagedigest.update(abyte0);
                }

                if(!encryptMetadata)
                    messagedigest.update(new byte[] {
                        -1, -1, -1, -1
                    });
            }
            catch(Exception exception1)
            {
                throw new ExceptionConverter(exception1);
            }
            byte abyte1[] = messagedigest.digest();
            setupByEncryptionKey(abyte1, keyLength);
        } else
        {
            pdfdictionary.put(PdfName.FILTER, PdfName.STANDARD);
            pdfdictionary.put(PdfName.O, new PdfLiteral(PdfContentByte.escapeString(ownerKey)));
            pdfdictionary.put(PdfName.U, new PdfLiteral(PdfContentByte.escapeString(userKey)));
            pdfdictionary.put(PdfName.P, new PdfNumber(permissions));
            pdfdictionary.put(PdfName.R, new PdfNumber(revision));
            if(revision == 2)
                pdfdictionary.put(PdfName.V, new PdfNumber(1));
            else
            if(revision == 3 && encryptMetadata)
            {
                pdfdictionary.put(PdfName.V, new PdfNumber(2));
                pdfdictionary.put(PdfName.LENGTH, new PdfNumber(128));
            } else
            {
                if(!encryptMetadata)
                    pdfdictionary.put(PdfName.ENCRYPTMETADATA, PdfBoolean.PDFFALSE);
                pdfdictionary.put(PdfName.R, new PdfNumber(4));
                pdfdictionary.put(PdfName.V, new PdfNumber(4));
                pdfdictionary.put(PdfName.LENGTH, new PdfNumber(128));
                PdfDictionary pdfdictionary1 = new PdfDictionary();
                pdfdictionary1.put(PdfName.LENGTH, new PdfNumber(16));
                if(embeddedFilesOnly)
                {
                    pdfdictionary1.put(PdfName.AUTHEVENT, PdfName.EFOPEN);
                    pdfdictionary.put(PdfName.EFF, PdfName.STDCF);
                    pdfdictionary.put(PdfName.STRF, PdfName.IDENTITY);
                    pdfdictionary.put(PdfName.STMF, PdfName.IDENTITY);
                } else
                {
                    pdfdictionary1.put(PdfName.AUTHEVENT, PdfName.DOCOPEN);
                    pdfdictionary.put(PdfName.STRF, PdfName.STDCF);
                    pdfdictionary.put(PdfName.STMF, PdfName.STDCF);
                }
                if(revision == 4)
                    pdfdictionary1.put(PdfName.CFM, PdfName.AESV2);
                else
                    pdfdictionary1.put(PdfName.CFM, PdfName.V2);
                PdfDictionary pdfdictionary3 = new PdfDictionary();
                pdfdictionary3.put(PdfName.STDCF, pdfdictionary1);
                pdfdictionary.put(PdfName.CF, pdfdictionary3);
            }
        }
        return pdfdictionary;
    }

    public PdfObject getFileID()
    {
        return createInfoId(documentID);
    }

    public OutputStreamEncryption getEncryptionStream(OutputStream outputstream)
    {
        return new OutputStreamEncryption(outputstream, key, 0, keySize, revision);
    }

    public int calculateStreamSize(int i)
    {
        if(revision == 4)
            return (i & 0x7ffffff0) + 32;
        else
            return i;
    }

    public byte[] encryptByteArray(byte abyte0[])
    {
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            OutputStreamEncryption outputstreamencryption = getEncryptionStream(bytearrayoutputstream);
            outputstreamencryption.write(abyte0);
            outputstreamencryption.finish();
            return bytearrayoutputstream.toByteArray();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public StandardDecryption getDecryptor()
    {
        return new StandardDecryption(key, 0, keySize, revision);
    }

    public byte[] decryptByteArray(byte abyte0[])
    {
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            StandardDecryption standarddecryption = getDecryptor();
            byte abyte1[] = standarddecryption.update(abyte0, 0, abyte0.length);
            if(abyte1 != null)
                bytearrayoutputstream.write(abyte1);
            abyte1 = standarddecryption.finish();
            if(abyte1 != null)
                bytearrayoutputstream.write(abyte1);
            return bytearrayoutputstream.toByteArray();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void addRecipient(Certificate certificate, int i)
    {
        documentID = createDocumentId();
        publicKeyHandler.addRecipient(new PdfPublicKeyRecipient(certificate, i));
    }

    public byte[] computeUserPassword(byte abyte0[])
    {
        byte abyte1[] = computeOwnerKey(ownerKey, padPassword(abyte0));
        for(int i = 0; i < abyte1.length; i++)
        {
            boolean flag = true;
            int j = 0;
            do
            {
                if(j >= abyte1.length - i)
                    break;
                if(abyte1[i + j] != pad[j])
                {
                    flag = false;
                    break;
                }
                j++;
            } while(true);
            if(flag)
            {
                byte abyte2[] = new byte[i];
                System.arraycopy(abyte1, 0, abyte2, 0, i);
                return abyte2;
            }
        }

        return abyte1;
    }

    public static final int STANDARD_ENCRYPTION_40 = 2;
    public static final int STANDARD_ENCRYPTION_128 = 3;
    public static final int AES_128 = 4;
    private static final byte pad[] = {
        40, -65, 78, 94, 78, 117, -118, 65, 100, 0, 
        78, 86, -1, -6, 1, 8, 46, 46, 0, -74, 
        -48, 104, 62, -128, 47, 12, -87, -2, 100, 83, 
        105, 122
    };
    private static final byte salt[] = {
        115, 65, 108, 84
    };
    private static final byte metadataPad[] = {
        -1, -1, -1, -1
    };
    byte key[];
    int keySize;
    byte mkey[];
    byte extra[];
    MessageDigest md5;
    byte ownerKey[];
    byte userKey[];
    protected PdfPublicKeySecurityHandler publicKeyHandler;
    int permissions;
    byte documentID[];
    static long seq = System.currentTimeMillis();
    private int revision;
    private ARCFOUREncryption arcfour;
    private int keyLength;
    private boolean encryptMetadata;
    private boolean embeddedFilesOnly;
    private int cryptoMode;

}
