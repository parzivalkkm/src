// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Rectangle;
import java.awt.*;
import java.awt.image.MemoryImageSource;

// Referenced classes of package com.lowagie.text.pdf:
//            Barcode, BaseFont, PdfContentByte

public class BarcodeCodabar extends Barcode
{

    public BarcodeCodabar()
    {
        try
        {
            x = 0.8F;
            n = 2.0F;
            font = BaseFont.createFont("Helvetica", "winansi", false);
            size = 8F;
            baseline = size;
            barHeight = size * 3F;
            textAlignment = 1;
            generateChecksum = false;
            checksumText = false;
            startStopText = false;
            codeType = 12;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static byte[] getBarsCodabar(String s)
    {
        s = s.toUpperCase();
        int i = s.length();
        if(i < 2)
            throw new IllegalArgumentException("Codabar must have at least a start and stop character.");
        if("0123456789-$:/.+ABCD".indexOf(s.charAt(0)) < 16 || "0123456789-$:/.+ABCD".indexOf(s.charAt(i - 1)) < 16)
            throw new IllegalArgumentException("Codabar must have one of 'ABCD' as start/stop character.");
        byte abyte0[] = new byte[s.length() * 8 - 1];
        for(int j = 0; j < i; j++)
        {
            int k = "0123456789-$:/.+ABCD".indexOf(s.charAt(j));
            if(k >= 16 && j > 0 && j < i - 1)
                throw new IllegalArgumentException("In codabar, start/stop characters are only allowed at the extremes.");
            if(k < 0)
                throw new IllegalArgumentException("The character '" + s.charAt(j) + "' is illegal in codabar.");
            System.arraycopy(BARS[k], 0, abyte0, j * 8, 7);
        }

        return abyte0;
    }

    public static String calculateChecksum(String s)
    {
        if(s.length() < 2)
            return s;
        String s1 = s.toUpperCase();
        int i = 0;
        int j = s1.length();
        for(int k = 0; k < j; k++)
            i += "0123456789-$:/.+ABCD".indexOf(s1.charAt(k));

        i = ((i + 15) / 16) * 16 - i;
        return s.substring(0, j - 1) + "0123456789-$:/.+ABCD".charAt(i) + s.substring(j - 1);
    }

    public Rectangle getBarcodeSize()
    {
        float f = 0.0F;
        float f1 = 0.0F;
        String s = code;
        if(generateChecksum && checksumText)
            s = calculateChecksum(code);
        if(!startStopText)
            s = s.substring(1, s.length() - 1);
        if(font != null)
        {
            if(baseline > 0.0F)
                f1 = baseline - font.getFontDescriptor(3, size);
            else
                f1 = -baseline + size;
            f = font.getWidthPoint(altText == null ? s : altText, size);
        }
        s = code;
        if(generateChecksum)
            s = calculateChecksum(code);
        byte abyte0[] = getBarsCodabar(s);
        int i = 0;
        for(int j = 0; j < abyte0.length; j++)
            i += abyte0[j];

        int k = abyte0.length - i;
        float f2 = x * ((float)k + (float)i * n);
        f2 = Math.max(f2, f);
        float f3 = barHeight + f1;
        return new Rectangle(f2, f3);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        String s = code;
        if(generateChecksum && checksumText)
            s = calculateChecksum(code);
        if(!startStopText)
            s = s.substring(1, s.length() - 1);
        float f = 0.0F;
        if(font != null)
            f = font.getWidthPoint(s = altText == null ? s : altText, size);
        byte abyte0[] = getBarsCodabar(generateChecksum ? calculateChecksum(code) : code);
        int i = 0;
        for(int j = 0; j < abyte0.length; j++)
            i += abyte0[j];

        int k = abyte0.length - i;
        float f1 = x * ((float)k + (float)i * n);
        float f2 = 0.0F;
        float f3 = 0.0F;
        switch(textAlignment)
        {
        case 0: // '\0'
            break;

        case 2: // '\002'
            if(f > f1)
                f2 = f - f1;
            else
                f3 = f1 - f;
            break;

        default:
            if(f > f1)
                f2 = (f - f1) / 2.0F;
            else
                f3 = (f1 - f) / 2.0F;
            break;
        }
        float f4 = 0.0F;
        float f5 = 0.0F;
        if(font != null)
            if(baseline <= 0.0F)
            {
                f5 = barHeight - baseline;
            } else
            {
                f5 = -font.getFontDescriptor(3, size);
                f4 = f5 + baseline;
            }
        boolean flag = true;
        if(color != null)
            pdfcontentbyte.setColorFill(color);
        for(int l = 0; l < abyte0.length; l++)
        {
            float f6 = abyte0[l] != 0 ? x * n : x;
            if(flag)
                pdfcontentbyte.rectangle(f2, f4, f6 - inkSpreading, barHeight);
            flag = !flag;
            f2 += f6;
        }

        pdfcontentbyte.fill();
        if(font != null)
        {
            if(color1 != null)
                pdfcontentbyte.setColorFill(color1);
            pdfcontentbyte.beginText();
            pdfcontentbyte.setFontAndSize(font, size);
            pdfcontentbyte.setTextMatrix(f3, f5);
            pdfcontentbyte.showText(s);
            pdfcontentbyte.endText();
        }
        return getBarcodeSize();
    }

    public Image createAwtImage(Color color, Color color1)
    {
        int i = color.getRGB();
        int j = color1.getRGB();
        Canvas canvas = new Canvas();
        String s = code;
        if(generateChecksum && checksumText)
            s = calculateChecksum(code);
        if(!startStopText)
            s = s.substring(1, s.length() - 1);
        byte abyte0[] = getBarsCodabar(generateChecksum ? calculateChecksum(code) : code);
        int k = 0;
        for(int l = 0; l < abyte0.length; l++)
            k += abyte0[l];

        int i1 = abyte0.length - k;
        int j1 = i1 + k * (int)n;
        boolean flag = true;
        int k1 = 0;
        int l1 = (int)barHeight;
        int ai[] = new int[j1 * l1];
        for(int i2 = 0; i2 < abyte0.length; i2++)
        {
            int k2 = abyte0[i2] != 0 ? (int)n : 1;
            int l2 = j;
            if(flag)
                l2 = i;
            flag = !flag;
            for(int i3 = 0; i3 < k2; i3++)
                ai[k1++] = l2;

        }

        for(int j2 = j1; j2 < ai.length; j2 += j1)
            System.arraycopy(ai, 0, ai, j2, j1);

        Image image = canvas.createImage(new MemoryImageSource(j1, l1, ai, 0, j1));
        return image;
    }

    private static final byte BARS[][] = {
        {
            0, 0, 0, 0, 0, 1, 1
        }, {
            0, 0, 0, 0, 1, 1, 0
        }, {
            0, 0, 0, 1, 0, 0, 1
        }, {
            1, 1, 0, 0, 0, 0, 0
        }, {
            0, 0, 1, 0, 0, 1, 0
        }, {
            1, 0, 0, 0, 0, 1, 0
        }, {
            0, 1, 0, 0, 0, 0, 1
        }, {
            0, 1, 0, 0, 1, 0, 0
        }, {
            0, 1, 1, 0, 0, 0, 0
        }, {
            1, 0, 0, 1, 0, 0, 0
        }, {
            0, 0, 0, 1, 1, 0, 0
        }, {
            0, 0, 1, 1, 0, 0, 0
        }, {
            1, 0, 0, 0, 1, 0, 1
        }, {
            1, 0, 1, 0, 0, 0, 1
        }, {
            1, 0, 1, 0, 1, 0, 0
        }, {
            0, 0, 1, 0, 1, 0, 1
        }, {
            0, 0, 1, 1, 0, 1, 0
        }, {
            0, 1, 0, 1, 0, 0, 1
        }, {
            0, 0, 0, 1, 0, 1, 1
        }, {
            0, 0, 0, 1, 1, 1, 0
        }
    };
    private static final String CHARS = "0123456789-$:/.+ABCD";
    private static final int START_STOP_IDX = 16;

}
