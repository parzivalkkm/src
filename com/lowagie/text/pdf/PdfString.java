// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, ByteBuffer, PdfEncodings, PdfWriter, 
//            PdfEncryption, PdfContentByte, PdfReader

public class PdfString extends PdfObject
{

    public PdfString()
    {
        super(3);
        value = "";
        originalValue = null;
        encoding = "PDF";
        objNum = 0;
        objGen = 0;
        hexWriting = false;
    }

    public PdfString(String s)
    {
        super(3);
        value = "";
        originalValue = null;
        encoding = "PDF";
        objNum = 0;
        objGen = 0;
        hexWriting = false;
        value = s;
    }

    public PdfString(String s, String s1)
    {
        super(3);
        value = "";
        originalValue = null;
        encoding = "PDF";
        objNum = 0;
        objGen = 0;
        hexWriting = false;
        value = s;
        encoding = s1;
    }

    public PdfString(byte abyte0[])
    {
        super(3);
        value = "";
        originalValue = null;
        encoding = "PDF";
        objNum = 0;
        objGen = 0;
        hexWriting = false;
        value = PdfEncodings.convertToString(abyte0, null);
        encoding = "";
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        byte abyte0[] = getBytes();
        PdfEncryption pdfencryption = null;
        if(pdfwriter != null)
            pdfencryption = pdfwriter.getEncryption();
        if(pdfencryption != null && !pdfencryption.isEmbeddedFilesOnly())
            abyte0 = pdfencryption.encryptByteArray(abyte0);
        if(hexWriting)
        {
            ByteBuffer bytebuffer = new ByteBuffer();
            bytebuffer.append('<');
            int i = abyte0.length;
            for(int j = 0; j < i; j++)
                bytebuffer.appendHex(abyte0[j]);

            bytebuffer.append('>');
            outputstream.write(bytebuffer.toByteArray());
        } else
        {
            outputstream.write(PdfContentByte.escapeString(abyte0));
        }
    }

    public String toString()
    {
        return value;
    }

    public byte[] getBytes()
    {
        if(bytes == null)
            if(encoding != null && encoding.equals("UnicodeBig") && PdfEncodings.isPdfDocEncoding(value))
                bytes = PdfEncodings.convertToBytes(value, "PDF");
            else
                bytes = PdfEncodings.convertToBytes(value, encoding);
        return bytes;
    }

    public String toUnicodeString()
    {
        if(encoding != null && encoding.length() != 0)
            return value;
        getBytes();
        if(bytes.length >= 2 && bytes[0] == -2 && bytes[1] == -1)
            return PdfEncodings.convertToString(bytes, "UnicodeBig");
        else
            return PdfEncodings.convertToString(bytes, "PDF");
    }

    public String getEncoding()
    {
        return encoding;
    }

    void setObjNum(int i, int j)
    {
        objNum = i;
        objGen = j;
    }

    void decrypt(PdfReader pdfreader)
    {
        PdfEncryption pdfencryption = pdfreader.getDecrypt();
        if(pdfencryption != null)
        {
            originalValue = value;
            pdfencryption.setHashKey(objNum, objGen);
            bytes = PdfEncodings.convertToBytes(value, null);
            bytes = pdfencryption.decryptByteArray(bytes);
            value = PdfEncodings.convertToString(bytes, null);
        }
    }

    public byte[] getOriginalBytes()
    {
        if(originalValue == null)
            return getBytes();
        else
            return PdfEncodings.convertToBytes(originalValue, null);
    }

    public PdfString setHexWriting(boolean flag)
    {
        hexWriting = flag;
        return this;
    }

    public boolean isHexWriting()
    {
        return hexWriting;
    }

    protected String value;
    protected String originalValue;
    protected String encoding;
    protected int objNum;
    protected int objGen;
    protected boolean hexWriting;
}
