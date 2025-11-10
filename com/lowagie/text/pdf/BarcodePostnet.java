// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.awt.*;
import java.awt.image.MemoryImageSource;

// Referenced classes of package com.lowagie.text.pdf:
//            Barcode, PdfContentByte

public class BarcodePostnet extends Barcode
{

    public BarcodePostnet()
    {
        n = 3.272727F;
        x = 1.44F;
        barHeight = 9F;
        size = 3.6F;
        codeType = 7;
    }

    public static byte[] getBarsPostnet(String s)
    {
        int i = 0;
        for(int j = s.length() - 1; j >= 0; j--)
        {
            int k = s.charAt(j) - 48;
            i += k;
        }

        s = s + (char)((10 - i % 10) % 10 + 48);
        byte abyte0[] = new byte[s.length() * 5 + 2];
        abyte0[0] = 1;
        abyte0[abyte0.length - 1] = 1;
        for(int l = 0; l < s.length(); l++)
        {
            int i1 = s.charAt(l) - 48;
            System.arraycopy(BARS[i1], 0, abyte0, l * 5 + 1, 5);
        }

        return abyte0;
    }

    public Rectangle getBarcodeSize()
    {
        float f = (float)((code.length() + 1) * 5 + 1) * n + x;
        return new Rectangle(f, barHeight);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        if(color != null)
            pdfcontentbyte.setColorFill(color);
        byte abyte0[] = getBarsPostnet(code);
        int i = 1;
        if(codeType == 8)
        {
            i = 0;
            abyte0[0] = 0;
            abyte0[abyte0.length - 1] = 0;
        }
        float f = 0.0F;
        for(int j = 0; j < abyte0.length; j++)
        {
            pdfcontentbyte.rectangle(f, 0.0F, x - inkSpreading, abyte0[j] != i ? size : barHeight);
            f += n;
        }

        pdfcontentbyte.fill();
        return getBarcodeSize();
    }

    public Image createAwtImage(Color color, Color color1)
    {
        int i = color.getRGB();
        int j = color1.getRGB();
        Canvas canvas = new Canvas();
        int k = (int)x;
        if(k <= 0)
            k = 1;
        int l = (int)n;
        if(l <= k)
            l = k + 1;
        int i1 = (int)size;
        if(i1 <= 0)
            i1 = 1;
        int j1 = (int)barHeight;
        if(j1 <= i1)
            j1 = i1 + 1;
        int k1 = ((code.length() + 1) * 5 + 1) * l + k;
        int ai[] = new int[k1 * j1];
        byte abyte0[] = getBarsPostnet(code);
        int l1 = 1;
        if(codeType == 8)
        {
            l1 = 0;
            abyte0[0] = 0;
            abyte0[abyte0.length - 1] = 0;
        }
        int i2 = 0;
        for(int j2 = 0; j2 < abyte0.length; j2++)
        {
            boolean flag = abyte0[j2] == l1;
            for(int k3 = 0; k3 < l; k3++)
                ai[i2 + k3] = !flag || k3 >= k ? j : i;

            i2 += l;
        }

        int k2 = k1 * (j1 - i1);
        for(int l2 = k1; l2 < k2; l2 += k1)
            System.arraycopy(ai, 0, ai, l2, k1);

        i2 = k2;
        for(int i3 = 0; i3 < abyte0.length; i3++)
        {
            for(int l3 = 0; l3 < l; l3++)
                ai[i2 + l3] = l3 >= k ? j : i;

            i2 += l;
        }

        for(int j3 = k2 + k1; j3 < ai.length; j3 += k1)
            System.arraycopy(ai, k2, ai, j3, k1);

        Image image = canvas.createImage(new MemoryImageSource(k1, j1, ai, 0, k1));
        return image;
    }

    private static final byte BARS[][] = {
        {
            1, 1, 0, 0, 0
        }, {
            0, 0, 0, 1, 1
        }, {
            0, 0, 1, 0, 1
        }, {
            0, 0, 1, 1, 0
        }, {
            0, 1, 0, 0, 1
        }, {
            0, 1, 0, 1, 0
        }, {
            0, 1, 1, 0, 0
        }, {
            1, 0, 0, 0, 1
        }, {
            1, 0, 0, 1, 0
        }, {
            1, 0, 1, 0, 0
        }
    };

}
