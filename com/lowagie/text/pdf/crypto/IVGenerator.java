// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.crypto;


// Referenced classes of package com.lowagie.text.pdf.crypto:
//            ARCFOUREncryption

public final class IVGenerator
{

    private IVGenerator()
    {
    }

    public static byte[] getIV()
    {
        return getIV(16);
    }

    public static byte[] getIV(int i)
    {
        byte abyte0[] = new byte[i];
        synchronized(arcfour)
        {
            arcfour.encryptARCFOUR(abyte0);
        }
        return abyte0;
    }

    private static ARCFOUREncryption arcfour;

    static 
    {
        arcfour = new ARCFOUREncryption();
        long l = System.currentTimeMillis();
        long l1 = Runtime.getRuntime().freeMemory();
        String s = l + "+" + l1;
        arcfour.prepareARCFOURKey(s.getBytes());
    }
}
