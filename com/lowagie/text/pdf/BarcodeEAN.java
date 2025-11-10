// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Rectangle;
import java.awt.*;
import java.awt.image.MemoryImageSource;
import java.util.Arrays;

// Referenced classes of package com.lowagie.text.pdf:
//            Barcode, BaseFont, PdfContentByte

public class BarcodeEAN extends Barcode
{

    public BarcodeEAN()
    {
        try
        {
            x = 0.8F;
            font = BaseFont.createFont("Helvetica", "winansi", false);
            size = 8F;
            baseline = size;
            barHeight = size * 3F;
            guardBars = true;
            codeType = 1;
            code = "";
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static int calculateEANParity(String s)
    {
        int i = 3;
        int j = 0;
        for(int k = s.length() - 1; k >= 0; k--)
        {
            int l = s.charAt(k) - 48;
            j += i * l;
            i ^= 2;
        }

        return (10 - j % 10) % 10;
    }

    public static String convertUPCAtoUPCE(String s)
    {
        if(s.length() != 12 || !s.startsWith("0") && !s.startsWith("1"))
            return null;
        if(s.substring(3, 6).equals("000") || s.substring(3, 6).equals("100") || s.substring(3, 6).equals("200"))
        {
            if(s.substring(6, 8).equals("00"))
                return s.substring(0, 1) + s.substring(1, 3) + s.substring(8, 11) + s.substring(3, 4) + s.substring(11);
        } else
        if(s.substring(4, 6).equals("00"))
        {
            if(s.substring(6, 9).equals("000"))
                return s.substring(0, 1) + s.substring(1, 4) + s.substring(9, 11) + "3" + s.substring(11);
        } else
        if(s.substring(5, 6).equals("0"))
        {
            if(s.substring(6, 10).equals("0000"))
                return s.substring(0, 1) + s.substring(1, 5) + s.substring(10, 11) + "4" + s.substring(11);
        } else
        if(s.charAt(10) >= '5' && s.substring(6, 10).equals("0000"))
            return s.substring(0, 1) + s.substring(1, 6) + s.substring(10, 11) + s.substring(11);
        return null;
    }

    public static byte[] getBarsEAN13(String s)
    {
        int ai[] = new int[s.length()];
        for(int i = 0; i < ai.length; i++)
            ai[i] = s.charAt(i) - 48;

        byte abyte0[] = new byte[59];
        int j = 0;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        byte abyte1[] = PARITY13[ai[0]];
        for(int k = 0; k < abyte1.length; k++)
        {
            int i1 = ai[k + 1];
            byte abyte2[] = BARS[i1];
            if(abyte1[k] == 0)
            {
                abyte0[j++] = abyte2[0];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[3];
            } else
            {
                abyte0[j++] = abyte2[3];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[0];
            }
        }

        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        for(int l = 7; l < 13; l++)
        {
            int j1 = ai[l];
            byte abyte3[] = BARS[j1];
            abyte0[j++] = abyte3[0];
            abyte0[j++] = abyte3[1];
            abyte0[j++] = abyte3[2];
            abyte0[j++] = abyte3[3];
        }

        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        return abyte0;
    }

    public static byte[] getBarsEAN8(String s)
    {
        int ai[] = new int[s.length()];
        for(int i = 0; i < ai.length; i++)
            ai[i] = s.charAt(i) - 48;

        byte abyte0[] = new byte[43];
        int j = 0;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        for(int k = 0; k < 4; k++)
        {
            int i1 = ai[k];
            byte abyte1[] = BARS[i1];
            abyte0[j++] = abyte1[0];
            abyte0[j++] = abyte1[1];
            abyte0[j++] = abyte1[2];
            abyte0[j++] = abyte1[3];
        }

        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        for(int l = 4; l < 8; l++)
        {
            int j1 = ai[l];
            byte abyte2[] = BARS[j1];
            abyte0[j++] = abyte2[0];
            abyte0[j++] = abyte2[1];
            abyte0[j++] = abyte2[2];
            abyte0[j++] = abyte2[3];
        }

        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        return abyte0;
    }

    public static byte[] getBarsUPCE(String s)
    {
        int ai[] = new int[s.length()];
        for(int i = 0; i < ai.length; i++)
            ai[i] = s.charAt(i) - 48;

        byte abyte0[] = new byte[33];
        boolean flag = ai[0] != 0;
        int j = 0;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        byte abyte1[] = PARITYE[ai[ai.length - 1]];
        for(int k = 1; k < ai.length - 1; k++)
        {
            int l = ai[k];
            byte abyte2[] = BARS[l];
            if(abyte1[k - 1] == (((byte)(flag ? 1 : 0))))
            {
                abyte0[j++] = abyte2[0];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[3];
            } else
            {
                abyte0[j++] = abyte2[3];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[0];
            }
        }

        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        return abyte0;
    }

    public static byte[] getBarsSupplemental2(String s)
    {
        int ai[] = new int[2];
        for(int i = 0; i < ai.length; i++)
            ai[i] = s.charAt(i) - 48;

        byte abyte0[] = new byte[13];
        int j = 0;
        int k = (ai[0] * 10 + ai[1]) % 4;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 2;
        byte abyte1[] = PARITY2[k];
        for(int l = 0; l < abyte1.length; l++)
        {
            if(l == 1)
            {
                abyte0[j++] = 1;
                abyte0[j++] = 1;
            }
            int i1 = ai[l];
            byte abyte2[] = BARS[i1];
            if(abyte1[l] == 0)
            {
                abyte0[j++] = abyte2[0];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[3];
            } else
            {
                abyte0[j++] = abyte2[3];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[0];
            }
        }

        return abyte0;
    }

    public static byte[] getBarsSupplemental5(String s)
    {
        int ai[] = new int[5];
        for(int i = 0; i < ai.length; i++)
            ai[i] = s.charAt(i) - 48;

        byte abyte0[] = new byte[31];
        int j = 0;
        int k = ((ai[0] + ai[2] + ai[4]) * 3 + (ai[1] + ai[3]) * 9) % 10;
        abyte0[j++] = 1;
        abyte0[j++] = 1;
        abyte0[j++] = 2;
        byte abyte1[] = PARITY5[k];
        for(int l = 0; l < abyte1.length; l++)
        {
            if(l != 0)
            {
                abyte0[j++] = 1;
                abyte0[j++] = 1;
            }
            int i1 = ai[l];
            byte abyte2[] = BARS[i1];
            if(abyte1[l] == 0)
            {
                abyte0[j++] = abyte2[0];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[3];
            } else
            {
                abyte0[j++] = abyte2[3];
                abyte0[j++] = abyte2[2];
                abyte0[j++] = abyte2[1];
                abyte0[j++] = abyte2[0];
            }
        }

        return abyte0;
    }

    public Rectangle getBarcodeSize()
    {
        float f = 0.0F;
        float f1 = barHeight;
        if(font != null)
            if(baseline <= 0.0F)
                f1 += -baseline + size;
            else
                f1 += baseline - font.getFontDescriptor(3, size);
        switch(codeType)
        {
        case 1: // '\001'
            f = x * 95F;
            if(font != null)
                f += font.getWidthPoint(code.charAt(0), size);
            break;

        case 2: // '\002'
            f = x * 67F;
            break;

        case 3: // '\003'
            f = x * 95F;
            if(font != null)
                f += font.getWidthPoint(code.charAt(0), size) + font.getWidthPoint(code.charAt(11), size);
            break;

        case 4: // '\004'
            f = x * 51F;
            if(font != null)
                f += font.getWidthPoint(code.charAt(0), size) + font.getWidthPoint(code.charAt(7), size);
            break;

        case 5: // '\005'
            f = x * 20F;
            break;

        case 6: // '\006'
            f = x * 47F;
            break;

        default:
            throw new RuntimeException("Invalid code type.");
        }
        return new Rectangle(f, f1);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        Rectangle rectangle = getBarcodeSize();
        float f = 0.0F;
        float f1 = 0.0F;
        float f2 = 0.0F;
        if(font != null)
            if(baseline <= 0.0F)
            {
                f2 = barHeight - baseline;
            } else
            {
                f2 = -font.getFontDescriptor(3, size);
                f1 = f2 + baseline;
            }
        switch(codeType)
        {
        case 2: // '\002'
        default:
            break;

        case 1: // '\001'
        case 3: // '\003'
        case 4: // '\004'
            if(font != null)
                f += font.getWidthPoint(code.charAt(0), size);
            break;
        }
        byte abyte0[] = null;
        int ai[] = GUARD_EMPTY;
        switch(codeType)
        {
        case 1: // '\001'
            abyte0 = getBarsEAN13(code);
            ai = GUARD_EAN13;
            break;

        case 2: // '\002'
            abyte0 = getBarsEAN8(code);
            ai = GUARD_EAN8;
            break;

        case 3: // '\003'
            abyte0 = getBarsEAN13("0" + code);
            ai = GUARD_UPCA;
            break;

        case 4: // '\004'
            abyte0 = getBarsUPCE(code);
            ai = GUARD_UPCE;
            break;

        case 5: // '\005'
            abyte0 = getBarsSupplemental2(code);
            break;

        case 6: // '\006'
            abyte0 = getBarsSupplemental5(code);
            break;
        }
        float f3 = f;
        boolean flag = true;
        float f4 = 0.0F;
        if(font != null && baseline > 0.0F && guardBars)
            f4 = baseline / 2.0F;
        if(color != null)
            pdfcontentbyte.setColorFill(color);
        for(int i = 0; i < abyte0.length; i++)
        {
            float f5 = (float)abyte0[i] * x;
            if(flag)
                if(Arrays.binarySearch(ai, i) >= 0)
                    pdfcontentbyte.rectangle(f, f1 - f4, f5 - inkSpreading, barHeight + f4);
                else
                    pdfcontentbyte.rectangle(f, f1, f5 - inkSpreading, barHeight);
            flag = !flag;
            f += f5;
        }

        pdfcontentbyte.fill();
        if(font != null)
        {
            if(color1 != null)
                pdfcontentbyte.setColorFill(color1);
            pdfcontentbyte.beginText();
            pdfcontentbyte.setFontAndSize(font, size);
            switch(codeType)
            {
            default:
                break;

            case 1: // '\001'
                pdfcontentbyte.setTextMatrix(0.0F, f2);
                pdfcontentbyte.showText(code.substring(0, 1));
                for(int j = 1; j < 13; j++)
                {
                    String s = code.substring(j, j + 1);
                    float f6 = font.getWidthPoint(s, size);
                    float f11 = (f3 + TEXTPOS_EAN13[j - 1] * x) - f6 / 2.0F;
                    pdfcontentbyte.setTextMatrix(f11, f2);
                    pdfcontentbyte.showText(s);
                }

                break;

            case 2: // '\002'
                for(int k = 0; k < 8; k++)
                {
                    String s1 = code.substring(k, k + 1);
                    float f7 = font.getWidthPoint(s1, size);
                    float f12 = TEXTPOS_EAN8[k] * x - f7 / 2.0F;
                    pdfcontentbyte.setTextMatrix(f12, f2);
                    pdfcontentbyte.showText(s1);
                }

                break;

            case 3: // '\003'
                pdfcontentbyte.setTextMatrix(0.0F, f2);
                pdfcontentbyte.showText(code.substring(0, 1));
                for(int l = 1; l < 11; l++)
                {
                    String s2 = code.substring(l, l + 1);
                    float f8 = font.getWidthPoint(s2, size);
                    float f13 = (f3 + TEXTPOS_EAN13[l] * x) - f8 / 2.0F;
                    pdfcontentbyte.setTextMatrix(f13, f2);
                    pdfcontentbyte.showText(s2);
                }

                pdfcontentbyte.setTextMatrix(f3 + x * 95F, f2);
                pdfcontentbyte.showText(code.substring(11, 12));
                break;

            case 4: // '\004'
                pdfcontentbyte.setTextMatrix(0.0F, f2);
                pdfcontentbyte.showText(code.substring(0, 1));
                for(int i1 = 1; i1 < 7; i1++)
                {
                    String s3 = code.substring(i1, i1 + 1);
                    float f9 = font.getWidthPoint(s3, size);
                    float f14 = (f3 + TEXTPOS_EAN13[i1 - 1] * x) - f9 / 2.0F;
                    pdfcontentbyte.setTextMatrix(f14, f2);
                    pdfcontentbyte.showText(s3);
                }

                pdfcontentbyte.setTextMatrix(f3 + x * 51F, f2);
                pdfcontentbyte.showText(code.substring(7, 8));
                break;

            case 5: // '\005'
            case 6: // '\006'
                for(int j1 = 0; j1 < code.length(); j1++)
                {
                    String s4 = code.substring(j1, j1 + 1);
                    float f10 = font.getWidthPoint(s4, size);
                    float f15 = (7.5F + (float)(9 * j1)) * x - f10 / 2.0F;
                    pdfcontentbyte.setTextMatrix(f15, f2);
                    pdfcontentbyte.showText(s4);
                }

                break;
            }
            pdfcontentbyte.endText();
        }
        return rectangle;
    }

    public Image createAwtImage(Color color, Color color1)
    {
        int i = color.getRGB();
        int j = color1.getRGB();
        Canvas canvas = new Canvas();
        byte byte0 = 0;
        byte abyte0[] = null;
        switch(codeType)
        {
        case 1: // '\001'
            abyte0 = getBarsEAN13(code);
            byte0 = 95;
            break;

        case 2: // '\002'
            abyte0 = getBarsEAN8(code);
            byte0 = 67;
            break;

        case 3: // '\003'
            abyte0 = getBarsEAN13("0" + code);
            byte0 = 95;
            break;

        case 4: // '\004'
            abyte0 = getBarsUPCE(code);
            byte0 = 51;
            break;

        case 5: // '\005'
            abyte0 = getBarsSupplemental2(code);
            byte0 = 20;
            break;

        case 6: // '\006'
            abyte0 = getBarsSupplemental5(code);
            byte0 = 47;
            break;

        default:
            throw new RuntimeException("Invalid code type.");
        }
        boolean flag = true;
        int k = 0;
        int l = (int)barHeight;
        int ai[] = new int[byte0 * l];
        for(int i1 = 0; i1 < abyte0.length; i1++)
        {
            byte byte1 = abyte0[i1];
            int k1 = j;
            if(flag)
                k1 = i;
            flag = !flag;
            for(int l1 = 0; l1 < byte1; l1++)
                ai[k++] = k1;

        }

        for(int j1 = byte0; j1 < ai.length; j1 += byte0)
            System.arraycopy(ai, 0, ai, j1, byte0);

        Image image = canvas.createImage(new MemoryImageSource(byte0, l, ai, 0, byte0));
        return image;
    }

    private static final int GUARD_EMPTY[] = new int[0];
    private static final int GUARD_UPCA[] = {
        0, 2, 4, 6, 28, 30, 52, 54, 56, 58
    };
    private static final int GUARD_EAN13[] = {
        0, 2, 28, 30, 56, 58
    };
    private static final int GUARD_EAN8[] = {
        0, 2, 20, 22, 40, 42
    };
    private static final int GUARD_UPCE[] = {
        0, 2, 28, 30, 32
    };
    private static final float TEXTPOS_EAN13[] = {
        6.5F, 13.5F, 20.5F, 27.5F, 34.5F, 41.5F, 53.5F, 60.5F, 67.5F, 74.5F, 
        81.5F, 88.5F
    };
    private static final float TEXTPOS_EAN8[] = {
        6.5F, 13.5F, 20.5F, 27.5F, 39.5F, 46.5F, 53.5F, 60.5F
    };
    private static final byte BARS[][] = {
        {
            3, 2, 1, 1
        }, {
            2, 2, 2, 1
        }, {
            2, 1, 2, 2
        }, {
            1, 4, 1, 1
        }, {
            1, 1, 3, 2
        }, {
            1, 2, 3, 1
        }, {
            1, 1, 1, 4
        }, {
            1, 3, 1, 2
        }, {
            1, 2, 1, 3
        }, {
            3, 1, 1, 2
        }
    };
    private static final int TOTALBARS_EAN13 = 59;
    private static final int TOTALBARS_EAN8 = 43;
    private static final int TOTALBARS_UPCE = 33;
    private static final int TOTALBARS_SUPP2 = 13;
    private static final int TOTALBARS_SUPP5 = 31;
    private static final int ODD = 0;
    private static final int EVEN = 1;
    private static final byte PARITY13[][] = {
        {
            0, 0, 0, 0, 0, 0
        }, {
            0, 0, 1, 0, 1, 1
        }, {
            0, 0, 1, 1, 0, 1
        }, {
            0, 0, 1, 1, 1, 0
        }, {
            0, 1, 0, 0, 1, 1
        }, {
            0, 1, 1, 0, 0, 1
        }, {
            0, 1, 1, 1, 0, 0
        }, {
            0, 1, 0, 1, 0, 1
        }, {
            0, 1, 0, 1, 1, 0
        }, {
            0, 1, 1, 0, 1, 0
        }
    };
    private static final byte PARITY2[][] = {
        {
            0, 0
        }, {
            0, 1
        }, {
            1, 0
        }, {
            1, 1
        }
    };
    private static final byte PARITY5[][] = {
        {
            1, 1, 0, 0, 0
        }, {
            1, 0, 1, 0, 0
        }, {
            1, 0, 0, 1, 0
        }, {
            1, 0, 0, 0, 1
        }, {
            0, 1, 1, 0, 0
        }, {
            0, 0, 1, 1, 0
        }, {
            0, 0, 0, 1, 1
        }, {
            0, 1, 0, 1, 0
        }, {
            0, 1, 0, 0, 1
        }, {
            0, 0, 1, 0, 1
        }
    };
    private static final byte PARITYE[][] = {
        {
            1, 1, 1, 0, 0, 0
        }, {
            1, 1, 0, 1, 0, 0
        }, {
            1, 1, 0, 0, 1, 0
        }, {
            1, 1, 0, 0, 0, 1
        }, {
            1, 0, 1, 1, 0, 0
        }, {
            1, 0, 0, 1, 1, 0
        }, {
            1, 0, 0, 0, 1, 1
        }, {
            1, 0, 1, 0, 1, 0
        }, {
            1, 0, 1, 0, 0, 1
        }, {
            1, 0, 0, 1, 0, 1
        }
    };

}
