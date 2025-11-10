// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.awt.color.ICC_Profile;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfStream, PdfException, PdfNumber, PdfName

public class PdfICCBased extends PdfStream
{

    public PdfICCBased(ICC_Profile icc_profile)
    {
        this(icc_profile, -1);
    }

    public PdfICCBased(ICC_Profile icc_profile, int i)
    {
        try
        {
            int j = icc_profile.getNumComponents();
            switch(j)
            {
            case 1: // '\001'
                put(PdfName.ALTERNATE, PdfName.DEVICEGRAY);
                break;

            case 3: // '\003'
                put(PdfName.ALTERNATE, PdfName.DEVICERGB);
                break;

            case 4: // '\004'
                put(PdfName.ALTERNATE, PdfName.DEVICECMYK);
                break;

            case 2: // '\002'
            default:
                throw new PdfException(j + " component(s) is not supported in PDF1.4");
            }
            put(PdfName.N, new PdfNumber(j));
            bytes = icc_profile.getData();
            flateCompress(i);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }
}
