// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStamper, PdfReader

public final class PdfEncryptor
{

    private PdfEncryptor()
    {
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, byte abyte0[], byte abyte1[], int i, boolean flag)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(abyte0, abyte1, i, flag);
        pdfstamper.close();
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, byte abyte0[], byte abyte1[], int i, boolean flag, HashMap hashmap)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(abyte0, abyte1, i, flag);
        pdfstamper.setMoreInfo(hashmap);
        pdfstamper.close();
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, boolean flag, String s, String s1, int i)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(flag, s, s1, i);
        pdfstamper.close();
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, boolean flag, String s, String s1, int i, HashMap hashmap)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(flag, s, s1, i);
        pdfstamper.setMoreInfo(hashmap);
        pdfstamper.close();
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, int i, String s, String s1, int j, HashMap hashmap)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(i, s, s1, j);
        pdfstamper.setMoreInfo(hashmap);
        pdfstamper.close();
    }

    public static void encrypt(PdfReader pdfreader, OutputStream outputstream, int i, String s, String s1, int j)
        throws DocumentException, IOException
    {
        PdfStamper pdfstamper = new PdfStamper(pdfreader, outputstream);
        pdfstamper.setEncryption(i, s, s1, j);
        pdfstamper.close();
    }

    public static String getPermissionsVerbose(int i)
    {
        StringBuffer stringbuffer = new StringBuffer("Allowed:");
        if((0x804 & i) == 2052)
            stringbuffer.append(" Printing");
        if((8 & i) == 8)
            stringbuffer.append(" Modify contents");
        if((0x10 & i) == 16)
            stringbuffer.append(" Copy");
        if((0x20 & i) == 32)
            stringbuffer.append(" Modify annotations");
        if((0x100 & i) == 256)
            stringbuffer.append(" Fill in");
        if((0x200 & i) == 512)
            stringbuffer.append(" Screen readers");
        if((0x400 & i) == 1024)
            stringbuffer.append(" Assembly");
        if((4 & i) == 4)
            stringbuffer.append(" Degraded printing");
        return stringbuffer.toString();
    }

    public static boolean isPrintingAllowed(int i)
    {
        return (0x804 & i) == 2052;
    }

    public static boolean isModifyContentsAllowed(int i)
    {
        return (8 & i) == 8;
    }

    public static boolean isCopyAllowed(int i)
    {
        return (0x10 & i) == 16;
    }

    public static boolean isModifyAnnotationsAllowed(int i)
    {
        return (0x20 & i) == 32;
    }

    public static boolean isFillInAllowed(int i)
    {
        return (0x100 & i) == 256;
    }

    public static boolean isScreenReadersAllowed(int i)
    {
        return (0x200 & i) == 512;
    }

    public static boolean isAssemblyAllowed(int i)
    {
        return (0x400 & i) == 1024;
    }

    public static boolean isDegradedPrintingAllowed(int i)
    {
        return (4 & i) == 4;
    }
}
