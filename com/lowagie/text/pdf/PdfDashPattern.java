// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfNumber, PdfWriter

public class PdfDashPattern extends PdfArray
{

    public PdfDashPattern()
    {
        dash = -1F;
        gap = -1F;
        phase = -1F;
    }

    public PdfDashPattern(float f)
    {
        super(new PdfNumber(f));
        dash = -1F;
        gap = -1F;
        phase = -1F;
        dash = f;
    }

    public PdfDashPattern(float f, float f1)
    {
        super(new PdfNumber(f));
        dash = -1F;
        gap = -1F;
        phase = -1F;
        add(new PdfNumber(f1));
        dash = f;
        gap = f1;
    }

    public PdfDashPattern(float f, float f1, float f2)
    {
        super(new PdfNumber(f));
        dash = -1F;
        gap = -1F;
        phase = -1F;
        add(new PdfNumber(f1));
        dash = f;
        gap = f1;
        phase = f2;
    }

    public void add(float f)
    {
        add(((PdfObject) (new PdfNumber(f))));
    }

    public void toPdf(PdfWriter pdfwriter, OutputStream outputstream)
        throws IOException
    {
        outputstream.write(91);
        if(dash >= 0.0F)
        {
            (new PdfNumber(dash)).toPdf(pdfwriter, outputstream);
            if(gap >= 0.0F)
            {
                outputstream.write(32);
                (new PdfNumber(gap)).toPdf(pdfwriter, outputstream);
            }
        }
        outputstream.write(93);
        if(phase >= 0.0F)
        {
            outputstream.write(32);
            (new PdfNumber(phase)).toPdf(pdfwriter, outputstream);
        }
    }

    private float dash;
    private float gap;
    private float phase;
}
