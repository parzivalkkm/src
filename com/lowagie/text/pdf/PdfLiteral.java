// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfObject, OutputStreamCounter, PdfWriter

public class PdfLiteral extends PdfObject
{

    public PdfLiteral(String s)
    {
        super(0, s);
    }

    public PdfLiteral(byte abyte0[])
    {
        super(0, abyte0);
    }

    public PdfLiteral(int i)
    {
        super(0, (byte[])null);
        bytes = new byte[i];
        Arrays.fill(bytes, (byte)32);
    }

    public PdfLiteral(int i, String s)
    {
        super(i, s);
    }

    public PdfLiteral(int i, byte abyte0[])
    {
        super(i, abyte0);
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        if(outputstream instanceof OutputStreamCounter)
            position = ((OutputStreamCounter)outputstream).getCounter();
        super.toPdf(pdfwriter, outputstream);
    }

    public int getPosition()
    {
        return position;
    }

    public int getPosLength()
    {
        if(bytes != null)
            return bytes.length;
        else
            return 0;
    }

    private int position;
}
