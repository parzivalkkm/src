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

public class Barcode39 extends Barcode
{

    public Barcode39()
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
            startStopText = true;
            extended = false;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static byte[] getBarsCode39(String s)
    {
        s = "*" + s + "*";
        byte abyte0[] = new byte[s.length() * 10 - 1];
        for(int i = 0; i < s.length(); i++)
        {
            int j = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%*".indexOf(s.charAt(i));
            if(j < 0)
                throw new IllegalArgumentException("The character '" + s.charAt(i) + "' is illegal in code 39.");
            System.arraycopy(BARS[j], 0, abyte0, i * 10, 9);
        }

        return abyte0;
    }

    public static String getCode39Ex(String s)
    {
        String s1 = "";
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if(c > '\177')
                throw new IllegalArgumentException("The character '" + c + "' is illegal in code 39 extended.");
            char c1 = "%U$A$B$C$D$E$F$G$H$I$J$K$L$M$N$O$P$Q$R$S$T$U$V$W$X$Y$Z%A%B%C%D%E  /A/B/C/D/E/F/G/H/I/J/K/L - ./O 0 1 2 3 4 5 6 7 8 9/Z%F%G%H%I%J%V A B C D E F G H I J K L M N O P Q R S T U V W X Y Z%K%L%M%N%O%W+A+B+C+D+E+F+G+H+I+J+K+L+M+N+O+P+Q+R+S+T+U+V+W+X+Y+Z%P%Q%R%S%T".charAt(c * 2);
            char c2 = "%U$A$B$C$D$E$F$G$H$I$J$K$L$M$N$O$P$Q$R$S$T$U$V$W$X$Y$Z%A%B%C%D%E  /A/B/C/D/E/F/G/H/I/J/K/L - ./O 0 1 2 3 4 5 6 7 8 9/Z%F%G%H%I%J%V A B C D E F G H I J K L M N O P Q R S T U V W X Y Z%K%L%M%N%O%W+A+B+C+D+E+F+G+H+I+J+K+L+M+N+O+P+Q+R+S+T+U+V+W+X+Y+Z%P%Q%R%S%T".charAt(c * 2 + 1);
            if(c1 != ' ')
                s1 = s1 + c1;
            s1 = s1 + c2;
        }

        return s1;
    }

    static char getChecksum(String s)
    {
        int i = 0;
        for(int j = 0; j < s.length(); j++)
        {
            int k = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%*".indexOf(s.charAt(j));
            if(k < 0)
                throw new IllegalArgumentException("The character '" + s.charAt(j) + "' is illegal in code 39.");
            i += k;
        }

        return "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%*".charAt(i % 43);
    }

    public Rectangle getBarcodeSize()
    {
        float f = 0.0F;
        float f1 = 0.0F;
        String s = code;
        if(extended)
            s = getCode39Ex(code);
        if(font != null)
        {
            if(baseline > 0.0F)
                f1 = baseline - font.getFontDescriptor(3, size);
            else
                f1 = -baseline + size;
            String s1 = code;
            if(generateChecksum && checksumText)
                s1 = s1 + getChecksum(s);
            if(startStopText)
                s1 = "*" + s1 + "*";
            f = font.getWidthPoint(altText == null ? s1 : altText, size);
        }
        int i = s.length() + 2;
        if(generateChecksum)
            i++;
        float f2 = (float)i * (6F * x + 3F * x * n) + (float)(i - 1) * x;
        f2 = Math.max(f2, f);
        float f3 = barHeight + f1;
        return new Rectangle(f2, f3);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        String s = code;
        float f = 0.0F;
        String s1 = code;
        if(extended)
            s1 = getCode39Ex(code);
        if(font != null)
        {
            if(generateChecksum && checksumText)
                s = s + getChecksum(s1);
            if(startStopText)
                s = "*" + s + "*";
            f = font.getWidthPoint(s = altText == null ? s : altText, size);
        }
        if(generateChecksum)
            s1 = s1 + getChecksum(s1);
        int i = s1.length() + 2;
        float f1 = (float)i * (6F * x + 3F * x * n) + (float)(i - 1) * x;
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
        byte abyte0[] = getBarsCode39(s1);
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
        String s = code;
        if(extended)
            s = getCode39Ex(code);
        if(generateChecksum)
            s = s + getChecksum(s);
        int k = s.length() + 2;
        int l = (int)n;
        int i1 = k * (6 + 3 * l) + (k - 1);
        byte abyte0[] = getBarsCode39(s);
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
            0, 0, 0, 1, 1, 0, 1, 0, 0
        }, {
            1, 0, 0, 1, 0, 0, 0, 0, 1
        }, {
            0, 0, 1, 1, 0, 0, 0, 0, 1
        }, {
            1, 0, 1, 1, 0, 0, 0, 0, 0
        }, {
            0, 0, 0, 1, 1, 0, 0, 0, 1
        }, {
            1, 0, 0, 1, 1, 0, 0, 0, 0
        }, {
            0, 0, 1, 1, 1, 0, 0, 0, 0
        }, {
            0, 0, 0, 1, 0, 0, 1, 0, 1
        }, {
            1, 0, 0, 1, 0, 0, 1, 0, 0
        }, {
            0, 0, 1, 1, 0, 0, 1, 0, 0
        }, {
            1, 0, 0, 0, 0, 1, 0, 0, 1
        }, {
            0, 0, 1, 0, 0, 1, 0, 0, 1
        }, {
            1, 0, 1, 0, 0, 1, 0, 0, 0
        }, {
            0, 0, 0, 0, 1, 1, 0, 0, 1
        }, {
            1, 0, 0, 0, 1, 1, 0, 0, 0
        }, {
            0, 0, 1, 0, 1, 1, 0, 0, 0
        }, {
            0, 0, 0, 0, 0, 1, 1, 0, 1
        }, {
            1, 0, 0, 0, 0, 1, 1, 0, 0
        }, {
            0, 0, 1, 0, 0, 1, 1, 0, 0
        }, {
            0, 0, 0, 0, 1, 1, 1, 0, 0
        }, {
            1, 0, 0, 0, 0, 0, 0, 1, 1
        }, {
            0, 0, 1, 0, 0, 0, 0, 1, 1
        }, {
            1, 0, 1, 0, 0, 0, 0, 1, 0
        }, {
            0, 0, 0, 0, 1, 0, 0, 1, 1
        }, {
            1, 0, 0, 0, 1, 0, 0, 1, 0
        }, {
            0, 0, 1, 0, 1, 0, 0, 1, 0
        }, {
            0, 0, 0, 0, 0, 0, 1, 1, 1
        }, {
            1, 0, 0, 0, 0, 0, 1, 1, 0
        }, {
            0, 0, 1, 0, 0, 0, 1, 1, 0
        }, {
            0, 0, 0, 0, 1, 0, 1, 1, 0
        }, {
            1, 1, 0, 0, 0, 0, 0, 0, 1
        }, {
            0, 1, 1, 0, 0, 0, 0, 0, 1
        }, {
            1, 1, 1, 0, 0, 0, 0, 0, 0
        }, {
            0, 1, 0, 0, 1, 0, 0, 0, 1
        }, {
            1, 1, 0, 0, 1, 0, 0, 0, 0
        }, {
            0, 1, 1, 0, 1, 0, 0, 0, 0
        }, {
            0, 1, 0, 0, 0, 0, 1, 0, 1
        }, {
            1, 1, 0, 0, 0, 0, 1, 0, 0
        }, {
            0, 1, 1, 0, 0, 0, 1, 0, 0
        }, {
            0, 1, 0, 1, 0, 1, 0, 0, 0
        }, {
            0, 1, 0, 1, 0, 0, 0, 1, 0
        }, {
            0, 1, 0, 0, 0, 1, 0, 1, 0
        }, {
            0, 0, 0, 1, 0, 1, 0, 1, 0
        }, {
            0, 1, 0, 0, 1, 0, 1, 0, 0
        }
    };
    private static final String CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%*";
    private static final String EXTENDED = "%U$A$B$C$D$E$F$G$H$I$J$K$L$M$N$O$P$Q$R$S$T$U$V$W$X$Y$Z%A%B%C%D%E  /A/B/C/D/E/F/G/H/I/J/K/L - ./O 0 1 2 3 4 5 6 7 8 9/Z%F%G%H%I%J%V A B C D E F G H I J K L M N O P Q R S T U V W X Y Z%K%L%M%N%O%W+A+B+C+D+E+F+G+H+I+J+K+L+M+N+O+P+Q+R+S+T+U+V+W+X+Y+Z%P%Q%R%S%T";

}
