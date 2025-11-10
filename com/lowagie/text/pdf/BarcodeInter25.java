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

public class BarcodeInter25 extends Barcode
{

    public BarcodeInter25()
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
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static String keepNumbers(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c >= '0' && c <= '9')
                stringbuffer.append(c);
        }

        return stringbuffer.toString();
    }

    public static char getChecksum(String s)
    {
        int i = 3;
        int j = 0;
        for(int k = s.length() - 1; k >= 0; k--)
        {
            int l = s.charAt(k) - 48;
            j += i * l;
            i ^= 2;
        }

        return (char)((10 - j % 10) % 10 + 48);
    }

    public static byte[] getBarsInter25(String s)
    {
        s = keepNumbers(s);
        if((s.length() & 1) != 0)
            throw new IllegalArgumentException("The text length must be even.");
        byte abyte0[] = new byte[s.length() * 5 + 7];
        int i = 0;
        abyte0[i++] = 0;
        abyte0[i++] = 0;
        abyte0[i++] = 0;
        abyte0[i++] = 0;
        int j = s.length() / 2;
        for(int k = 0; k < j; k++)
        {
            int l = s.charAt(k * 2) - 48;
            int i1 = s.charAt(k * 2 + 1) - 48;
            byte abyte1[] = BARS[l];
            byte abyte2[] = BARS[i1];
            for(int j1 = 0; j1 < 5; j1++)
            {
                abyte0[i++] = abyte1[j1];
                abyte0[i++] = abyte2[j1];
            }

        }

        abyte0[i++] = 1;
        abyte0[i++] = 0;
        abyte0[i++] = 0;
        return abyte0;
    }

    public Rectangle getBarcodeSize()
    {
        float f = 0.0F;
        float f1 = 0.0F;
        if(font != null)
        {
            if(baseline > 0.0F)
                f1 = baseline - font.getFontDescriptor(3, size);
            else
                f1 = -baseline + size;
            String s = code;
            if(generateChecksum && checksumText)
                s = s + getChecksum(s);
            f = font.getWidthPoint(altText == null ? s : altText, size);
        }
        String s1 = keepNumbers(code);
        int i = s1.length();
        if(generateChecksum)
            i++;
        float f2 = (float)i * (3F * x + 2.0F * x * n) + (6F + n) * x;
        f2 = Math.max(f2, f);
        float f3 = barHeight + f1;
        return new Rectangle(f2, f3);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        String s = code;
        float f = 0.0F;
        if(font != null)
        {
            if(generateChecksum && checksumText)
                s = s + getChecksum(s);
            f = font.getWidthPoint(s = altText == null ? s : altText, size);
        }
        String s1 = keepNumbers(code);
        if(generateChecksum)
            s1 = s1 + getChecksum(s1);
        int i = s1.length();
        float f1 = (float)i * (3F * x + 2.0F * x * n) + (6F + n) * x;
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
        byte abyte0[] = getBarsInter25(s1);
        boolean flag = true;
        if(color != null)
            pdfcontentbyte.setColorFill(color);
        for(int j = 0; j < abyte0.length; j++)
        {
            float f6 = abyte0[j] != 0 ? x * n : x;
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
        String s = keepNumbers(code);
        if(generateChecksum)
            s = s + getChecksum(s);
        int k = s.length();
        int l = (int)n;
        int i1 = k * (3 + 2 * l) + (6 + l);
        byte abyte0[] = getBarsInter25(s);
        boolean flag = true;
        int j1 = 0;
        int k1 = (int)barHeight;
        int ai[] = new int[i1 * k1];
        for(int l1 = 0; l1 < abyte0.length; l1++)
        {
            int j2 = abyte0[l1] != 0 ? l : 1;
            int k2 = j;
            if(flag)
                k2 = i;
            flag = !flag;
            for(int l2 = 0; l2 < j2; l2++)
                ai[j1++] = k2;

        }

        for(int i2 = i1; i2 < ai.length; i2 += i1)
            System.arraycopy(ai, 0, ai, i2, i1);

        Image image = canvas.createImage(new MemoryImageSource(i1, k1, ai, 0, i1));
        return image;
    }

    private static final byte BARS[][] = {
        {
            0, 0, 1, 1, 0
        }, {
            1, 0, 0, 0, 1
        }, {
            0, 1, 0, 0, 1
        }, {
            1, 1, 0, 0, 0
        }, {
            0, 0, 1, 0, 1
        }, {
            1, 0, 1, 0, 0
        }, {
            0, 1, 1, 0, 0
        }, {
            0, 0, 0, 1, 1
        }, {
            1, 0, 0, 1, 0
        }, {
            0, 1, 0, 1, 0
        }
    };

}
