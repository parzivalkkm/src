// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;


// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfNumber, PdfName, PdfNull, 
//            PdfIndirectReference

public class PdfDestination extends PdfArray
{

    public PdfDestination(int i)
    {
        status = false;
        if(i == 5)
            add(PdfName.FITB);
        else
            add(PdfName.FIT);
    }

    public PdfDestination(int i, float f)
    {
        super(new PdfNumber(f));
        status = false;
        switch(i)
        {
        case 4: // '\004'
        case 5: // '\005'
        default:
            addFirst(PdfName.FITH);
            break;

        case 3: // '\003'
            addFirst(PdfName.FITV);
            break;

        case 6: // '\006'
            addFirst(PdfName.FITBH);
            break;

        case 7: // '\007'
            addFirst(PdfName.FITBV);
            break;
        }
    }

    public PdfDestination(int i, float f, float f1, float f2)
    {
        super(PdfName.XYZ);
        status = false;
        if(f < 0.0F)
            add(PdfNull.PDFNULL);
        else
            add(new PdfNumber(f));
        if(f1 < 0.0F)
            add(PdfNull.PDFNULL);
        else
            add(new PdfNumber(f1));
        add(new PdfNumber(f2));
    }

    public PdfDestination(int i, float f, float f1, float f2, float f3)
    {
        super(PdfName.FITR);
        status = false;
        add(new PdfNumber(f));
        add(new PdfNumber(f1));
        add(new PdfNumber(f2));
        add(new PdfNumber(f3));
    }

    public boolean hasPage()
    {
        return status;
    }

    public boolean addPage(PdfIndirectReference pdfindirectreference)
    {
        if(!status)
        {
            addFirst(pdfindirectreference);
            status = true;
            return true;
        } else
        {
            return false;
        }
    }

    public static final int XYZ = 0;
    public static final int FIT = 1;
    public static final int FITH = 2;
    public static final int FITV = 3;
    public static final int FITR = 4;
    public static final int FITB = 5;
    public static final int FITBH = 6;
    public static final int FITBV = 7;
    private boolean status;
}
