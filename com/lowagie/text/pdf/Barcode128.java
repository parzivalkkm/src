// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Rectangle;
import java.awt.*;
import java.awt.image.MemoryImageSource;

// Referenced classes of package com.lowagie.text.pdf:
//            Barcode, IntHashtable, BaseFont, PdfContentByte

public class Barcode128 extends Barcode
{

    public Barcode128()
    {
        try
        {
            x = 0.8F;
            font = BaseFont.createFont("Helvetica", "winansi", false);
            size = 8F;
            baseline = size;
            barHeight = size * 3F;
            textAlignment = 1;
            codeType = 9;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public static String removeFNC1(String s)
    {
        int i = s.length();
        StringBuffer stringbuffer = new StringBuffer(i);
        for(int j = 0; j < i; j++)
        {
            char c = s.charAt(j);
            if(c >= ' ' && c <= '~')
                stringbuffer.append(c);
        }

        return stringbuffer.toString();
    }

    public static String getHumanReadableUCCEAN(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s1 = String.valueOf('\312');
        do
        {
            try
            {
                while(s.startsWith(s1)) 
                    s = s.substring(1);
                int i = 0;
                int j = 0;
                int k = 2;
                do
                {
                    if(k >= 5 || s.length() < k)
                        break;
                    if((i = ais.get(Integer.parseInt(s.substring(0, k)))) != 0)
                    {
                        j = k;
                        break;
                    }
                    k++;
                } while(true);
                if(j == 0)
                    break;
                stringbuffer.append('(').append(s.substring(0, j)).append(')');
                s = s.substring(j);
                if(i > 0)
                {
                    i -= j;
                    if(s.length() <= i)
                        break;
                    stringbuffer.append(removeFNC1(s.substring(0, i)));
                    s = s.substring(i);
                    continue;
                }
                k = s.indexOf('\312');
                if(k < 0)
                    break;
                stringbuffer.append(s.substring(0, k));
                s = s.substring(k + 1);
                continue;
            }
            catch(Exception exception) { }
            break;
        } while(true);
        stringbuffer.append(removeFNC1(s));
        return stringbuffer.toString();
    }

    static boolean isNextDigits(String s, int i, int j)
    {
        for(int k = s.length(); i < k && j > 0;)
            if(s.charAt(i) == '\312')
            {
                i++;
            } else
            {
                int l = Math.min(2, j);
                if(i + l > k)
                    return false;
                while(l-- > 0) 
                {
                    char c = s.charAt(i++);
                    if(c < '0' || c > '9')
                        return false;
                    j--;
                }
            }

        return j == 0;
    }

    static String getPackedRawDigits(String s, int i, int j)
    {
        String s1 = "";
        int k = i;
        while(j > 0) 
            if(s.charAt(i) == '\312')
            {
                s1 = s1 + 'f';
                i++;
            } else
            {
                j -= 2;
                int l = s.charAt(i++) - 48;
                int i1 = s.charAt(i++) - 48;
                s1 = s1 + (char)(l * 10 + i1);
            }
        return (char)(i - k) + s1;
    }

    public static String getRawText(String s, boolean flag)
    {
        String s1 = "";
        int i = s.length();
        if(i == 0)
        {
            s1 = s1 + 'h';
            if(flag)
                s1 = s1 + 'f';
            return s1;
        }
        char c = '\0';
        for(int j = 0; j < i; j++)
        {
            c = s.charAt(j);
            if(c > '\177' && c != '\312')
                throw new RuntimeException("There are illegal characters for barcode 128 in '" + s + "'.");
        }

        c = s.charAt(0);
        char c4 = 'h';
        int k = 0;
        if(isNextDigits(s, k, 2))
        {
            c4 = 'i';
            s1 = s1 + c4;
            if(flag)
                s1 = s1 + 'f';
            String s2 = getPackedRawDigits(s, k, 2);
            k += s2.charAt(0);
            s1 = s1 + s2.substring(1);
        } else
        if(c < ' ')
        {
            c4 = 'g';
            s1 = s1 + c4;
            if(flag)
                s1 = s1 + 'f';
            s1 = s1 + (char)(c + 64);
            k++;
        } else
        {
            s1 = s1 + c4;
            if(flag)
                s1 = s1 + 'f';
            if(c == '\312')
                s1 = s1 + 'f';
            else
                s1 = s1 + (char)(c - 32);
            k++;
        }
        do
            if(k < i)
                switch(c4)
                {
                case 103: // 'g'
                    if(isNextDigits(s, k, 4))
                    {
                        c4 = 'i';
                        s1 = s1 + 'c';
                        String s3 = getPackedRawDigits(s, k, 4);
                        k += s3.charAt(0);
                        s1 = s1 + s3.substring(1);
                    } else
                    {
                        char c1 = s.charAt(k++);
                        if(c1 == '\312')
                            s1 = s1 + 'f';
                        else
                        if(c1 > '_')
                        {
                            c4 = 'h';
                            s1 = s1 + 'd';
                            s1 = s1 + (char)(c1 - 32);
                        } else
                        if(c1 < ' ')
                            s1 = s1 + (char)(c1 + 64);
                        else
                            s1 = s1 + (char)(c1 - 32);
                    }
                    break;

                case 104: // 'h'
                    if(isNextDigits(s, k, 4))
                    {
                        c4 = 'i';
                        s1 = s1 + 'c';
                        String s4 = getPackedRawDigits(s, k, 4);
                        k += s4.charAt(0);
                        s1 = s1 + s4.substring(1);
                    } else
                    {
                        char c2 = s.charAt(k++);
                        if(c2 == '\312')
                            s1 = s1 + 'f';
                        else
                        if(c2 < ' ')
                        {
                            c4 = 'g';
                            s1 = s1 + 'e';
                            s1 = s1 + (char)(c2 + 64);
                        } else
                        {
                            s1 = s1 + (char)(c2 - 32);
                        }
                    }
                    break;

                case 105: // 'i'
                    if(isNextDigits(s, k, 2))
                    {
                        String s5 = getPackedRawDigits(s, k, 2);
                        k += s5.charAt(0);
                        s1 = s1 + s5.substring(1);
                    } else
                    {
                        char c3 = s.charAt(k++);
                        if(c3 == '\312')
                            s1 = s1 + 'f';
                        else
                        if(c3 < ' ')
                        {
                            c4 = 'g';
                            s1 = s1 + 'e';
                            s1 = s1 + (char)(c3 + 64);
                        } else
                        {
                            c4 = 'h';
                            s1 = s1 + 'd';
                            s1 = s1 + (char)(c3 - 32);
                        }
                    }
                    break;
                }
            else
                return s1;
        while(true);
    }

    public static byte[] getBarsCode128Raw(String s)
    {
        int i = s.indexOf('\uFFFF');
        if(i >= 0)
            s = s.substring(0, i);
        int j = s.charAt(0);
        for(int k = 1; k < s.length(); k++)
            j += k * s.charAt(k);

        j %= 103;
        s = s + (char)j;
        byte abyte0[] = new byte[(s.length() + 1) * 6 + 7];
        int l;
        for(l = 0; l < s.length(); l++)
            System.arraycopy(BARS[s.charAt(l)], 0, abyte0, l * 6, 6);

        System.arraycopy(BARS_STOP, 0, abyte0, l * 6, 7);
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
            String s;
            if(codeType == 11)
            {
                int i = code.indexOf('\uFFFF');
                if(i < 0)
                    s = "";
                else
                    s = code.substring(i + 1);
            } else
            if(codeType == 10)
                s = getHumanReadableUCCEAN(code);
            else
                s = removeFNC1(code);
            f = font.getWidthPoint(altText == null ? s : altText, size);
        }
        String s1;
        if(codeType == 11)
        {
            int j = code.indexOf('\uFFFF');
            if(j >= 0)
                s1 = code.substring(0, j);
            else
                s1 = code;
        } else
        {
            s1 = getRawText(code, codeType == 10);
        }
        int k = s1.length();
        float f2 = (float)((k + 2) * 11) * x + 2.0F * x;
        f2 = Math.max(f2, f);
        float f3 = barHeight + f1;
        return new Rectangle(f2, f3);
    }

    public Rectangle placeBarcode(PdfContentByte pdfcontentbyte, Color color, Color color1)
    {
        String s;
        if(codeType == 11)
        {
            int i = code.indexOf('\uFFFF');
            if(i < 0)
                s = "";
            else
                s = code.substring(i + 1);
        } else
        if(codeType == 10)
            s = getHumanReadableUCCEAN(code);
        else
            s = removeFNC1(code);
        float f = 0.0F;
        if(font != null)
            f = font.getWidthPoint(s = altText == null ? s : altText, size);
        String s1;
        if(codeType == 11)
        {
            int j = code.indexOf('\uFFFF');
            if(j >= 0)
                s1 = code.substring(0, j);
            else
                s1 = code;
        } else
        {
            s1 = getRawText(code, codeType == 10);
        }
        int k = s1.length();
        float f1 = (float)((k + 2) * 11) * x + 2.0F * x;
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
        byte abyte0[] = getBarsCode128Raw(s1);
        boolean flag = true;
        if(color != null)
            pdfcontentbyte.setColorFill(color);
        for(int l = 0; l < abyte0.length; l++)
        {
            float f6 = (float)abyte0[l] * x;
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
        String s;
        if(codeType == 11)
        {
            int k = code.indexOf('\uFFFF');
            if(k >= 0)
                s = code.substring(0, k);
            else
                s = code;
        } else
        {
            s = getRawText(code, codeType == 10);
        }
        int l = s.length();
        int i1 = (l + 2) * 11 + 2;
        byte abyte0[] = getBarsCode128Raw(s);
        boolean flag = true;
        int j1 = 0;
        int k1 = (int)barHeight;
        int ai[] = new int[i1 * k1];
        for(int l1 = 0; l1 < abyte0.length; l1++)
        {
            byte byte0 = abyte0[l1];
            int j2 = j;
            if(flag)
                j2 = i;
            flag = !flag;
            for(int k2 = 0; k2 < byte0; k2++)
                ai[j1++] = j2;

        }

        for(int i2 = i1; i2 < ai.length; i2 += i1)
            System.arraycopy(ai, 0, ai, i2, i1);

        Image image = canvas.createImage(new MemoryImageSource(i1, k1, ai, 0, i1));
        return image;
    }

    public void setCode(String s)
    {
label0:
        {
label1:
            {
                String s1;
label2:
                {
                    if(getCodeType() != 10 || !s.startsWith("("))
                        break label1;
                    int i = 0;
                    s1 = "";
                    int j;
                    String s2;
                    int l;
                    int i1;
label3:
                    do
                    {
                        while(i >= 0) 
                        {
                            j = s.indexOf(')', i);
                            if(j < 0)
                                throw new IllegalArgumentException("Badly formed UCC string: " + s);
                            s2 = s.substring(i + 1, j);
                            if(s2.length() < 2)
                                throw new IllegalArgumentException("AI too short: (" + s2 + ")");
                            int k = Integer.parseInt(s2);
                            l = ais.get(k);
                            if(l == 0)
                                throw new IllegalArgumentException("AI not found: (" + s2 + ")");
                            s2 = String.valueOf(k);
                            if(s2.length() == 1)
                                s2 = "0" + s2;
                            i = s.indexOf('(', j);
                            i1 = i >= 0 ? i : s.length();
                            s1 = s1 + s2 + s.substring(j + 1, i1);
                            if(l >= 0)
                                continue label3;
                            if(i >= 0)
                                s1 = s1 + '\312';
                        }
                        break label2;
                    } while((i1 - j - 1) + s2.length() == l);
                    throw new IllegalArgumentException("Invalid AI length: (" + s2 + ")");
                }
                super.setCode(s1);
                break label0;
            }
            super.setCode(s);
        }
    }

    private static final byte BARS[][] = {
        {
            2, 1, 2, 2, 2, 2
        }, {
            2, 2, 2, 1, 2, 2
        }, {
            2, 2, 2, 2, 2, 1
        }, {
            1, 2, 1, 2, 2, 3
        }, {
            1, 2, 1, 3, 2, 2
        }, {
            1, 3, 1, 2, 2, 2
        }, {
            1, 2, 2, 2, 1, 3
        }, {
            1, 2, 2, 3, 1, 2
        }, {
            1, 3, 2, 2, 1, 2
        }, {
            2, 2, 1, 2, 1, 3
        }, {
            2, 2, 1, 3, 1, 2
        }, {
            2, 3, 1, 2, 1, 2
        }, {
            1, 1, 2, 2, 3, 2
        }, {
            1, 2, 2, 1, 3, 2
        }, {
            1, 2, 2, 2, 3, 1
        }, {
            1, 1, 3, 2, 2, 2
        }, {
            1, 2, 3, 1, 2, 2
        }, {
            1, 2, 3, 2, 2, 1
        }, {
            2, 2, 3, 2, 1, 1
        }, {
            2, 2, 1, 1, 3, 2
        }, {
            2, 2, 1, 2, 3, 1
        }, {
            2, 1, 3, 2, 1, 2
        }, {
            2, 2, 3, 1, 1, 2
        }, {
            3, 1, 2, 1, 3, 1
        }, {
            3, 1, 1, 2, 2, 2
        }, {
            3, 2, 1, 1, 2, 2
        }, {
            3, 2, 1, 2, 2, 1
        }, {
            3, 1, 2, 2, 1, 2
        }, {
            3, 2, 2, 1, 1, 2
        }, {
            3, 2, 2, 2, 1, 1
        }, {
            2, 1, 2, 1, 2, 3
        }, {
            2, 1, 2, 3, 2, 1
        }, {
            2, 3, 2, 1, 2, 1
        }, {
            1, 1, 1, 3, 2, 3
        }, {
            1, 3, 1, 1, 2, 3
        }, {
            1, 3, 1, 3, 2, 1
        }, {
            1, 1, 2, 3, 1, 3
        }, {
            1, 3, 2, 1, 1, 3
        }, {
            1, 3, 2, 3, 1, 1
        }, {
            2, 1, 1, 3, 1, 3
        }, {
            2, 3, 1, 1, 1, 3
        }, {
            2, 3, 1, 3, 1, 1
        }, {
            1, 1, 2, 1, 3, 3
        }, {
            1, 1, 2, 3, 3, 1
        }, {
            1, 3, 2, 1, 3, 1
        }, {
            1, 1, 3, 1, 2, 3
        }, {
            1, 1, 3, 3, 2, 1
        }, {
            1, 3, 3, 1, 2, 1
        }, {
            3, 1, 3, 1, 2, 1
        }, {
            2, 1, 1, 3, 3, 1
        }, {
            2, 3, 1, 1, 3, 1
        }, {
            2, 1, 3, 1, 1, 3
        }, {
            2, 1, 3, 3, 1, 1
        }, {
            2, 1, 3, 1, 3, 1
        }, {
            3, 1, 1, 1, 2, 3
        }, {
            3, 1, 1, 3, 2, 1
        }, {
            3, 3, 1, 1, 2, 1
        }, {
            3, 1, 2, 1, 1, 3
        }, {
            3, 1, 2, 3, 1, 1
        }, {
            3, 3, 2, 1, 1, 1
        }, {
            3, 1, 4, 1, 1, 1
        }, {
            2, 2, 1, 4, 1, 1
        }, {
            4, 3, 1, 1, 1, 1
        }, {
            1, 1, 1, 2, 2, 4
        }, {
            1, 1, 1, 4, 2, 2
        }, {
            1, 2, 1, 1, 2, 4
        }, {
            1, 2, 1, 4, 2, 1
        }, {
            1, 4, 1, 1, 2, 2
        }, {
            1, 4, 1, 2, 2, 1
        }, {
            1, 1, 2, 2, 1, 4
        }, {
            1, 1, 2, 4, 1, 2
        }, {
            1, 2, 2, 1, 1, 4
        }, {
            1, 2, 2, 4, 1, 1
        }, {
            1, 4, 2, 1, 1, 2
        }, {
            1, 4, 2, 2, 1, 1
        }, {
            2, 4, 1, 2, 1, 1
        }, {
            2, 2, 1, 1, 1, 4
        }, {
            4, 1, 3, 1, 1, 1
        }, {
            2, 4, 1, 1, 1, 2
        }, {
            1, 3, 4, 1, 1, 1
        }, {
            1, 1, 1, 2, 4, 2
        }, {
            1, 2, 1, 1, 4, 2
        }, {
            1, 2, 1, 2, 4, 1
        }, {
            1, 1, 4, 2, 1, 2
        }, {
            1, 2, 4, 1, 1, 2
        }, {
            1, 2, 4, 2, 1, 1
        }, {
            4, 1, 1, 2, 1, 2
        }, {
            4, 2, 1, 1, 1, 2
        }, {
            4, 2, 1, 2, 1, 1
        }, {
            2, 1, 2, 1, 4, 1
        }, {
            2, 1, 4, 1, 2, 1
        }, {
            4, 1, 2, 1, 2, 1
        }, {
            1, 1, 1, 1, 4, 3
        }, {
            1, 1, 1, 3, 4, 1
        }, {
            1, 3, 1, 1, 4, 1
        }, {
            1, 1, 4, 1, 1, 3
        }, {
            1, 1, 4, 3, 1, 1
        }, {
            4, 1, 1, 1, 1, 3
        }, {
            4, 1, 1, 3, 1, 1
        }, {
            1, 1, 3, 1, 4, 1
        }, {
            1, 1, 4, 1, 3, 1
        }, {
            3, 1, 1, 1, 4, 1
        }, {
            4, 1, 1, 1, 3, 1
        }, {
            2, 1, 1, 4, 1, 2
        }, {
            2, 1, 1, 2, 1, 4
        }, {
            2, 1, 1, 2, 3, 2
        }
    };
    private static final byte BARS_STOP[] = {
        2, 3, 3, 1, 1, 1, 2
    };
    public static final char CODE_AB_TO_C = 99;
    public static final char CODE_AC_TO_B = 100;
    public static final char CODE_BC_TO_A = 101;
    public static final char FNC1_INDEX = 102;
    public static final char START_A = 103;
    public static final char START_B = 104;
    public static final char START_C = 105;
    public static final char FNC1 = 202;
    public static final char DEL = 195;
    public static final char FNC3 = 196;
    public static final char FNC2 = 197;
    public static final char SHIFT = 198;
    public static final char CODE_C = 199;
    public static final char CODE_A = 200;
    public static final char FNC4 = 200;
    public static final char STARTA = 203;
    public static final char STARTB = 204;
    public static final char STARTC = 205;
    private static final IntHashtable ais;

    static 
    {
        ais = new IntHashtable();
        ais.put(0, 20);
        ais.put(1, 16);
        ais.put(2, 16);
        ais.put(10, -1);
        ais.put(11, 9);
        ais.put(12, 8);
        ais.put(13, 8);
        ais.put(15, 8);
        ais.put(17, 8);
        ais.put(20, 4);
        ais.put(21, -1);
        ais.put(22, -1);
        ais.put(23, -1);
        ais.put(240, -1);
        ais.put(241, -1);
        ais.put(250, -1);
        ais.put(251, -1);
        ais.put(252, -1);
        ais.put(30, -1);
        for(int i = 3100; i < 3700; i++)
            ais.put(i, 10);

        ais.put(37, -1);
        for(int j = 3900; j < 3940; j++)
            ais.put(j, -1);

        ais.put(400, -1);
        ais.put(401, -1);
        ais.put(402, 20);
        ais.put(403, -1);
        for(int k = 410; k < 416; k++)
            ais.put(k, 16);

        ais.put(420, -1);
        ais.put(421, -1);
        ais.put(422, 6);
        ais.put(423, -1);
        ais.put(424, 6);
        ais.put(425, 6);
        ais.put(426, 6);
        ais.put(7001, 17);
        ais.put(7002, -1);
        for(int l = 7030; l < 7040; l++)
            ais.put(l, -1);

        ais.put(8001, 18);
        ais.put(8002, -1);
        ais.put(8003, -1);
        ais.put(8004, -1);
        ais.put(8005, 10);
        ais.put(8006, 22);
        ais.put(8007, -1);
        ais.put(8008, -1);
        ais.put(8018, 22);
        ais.put(8020, -1);
        ais.put(8100, 10);
        ais.put(8101, 14);
        ais.put(8102, 6);
        for(int i1 = 90; i1 < 100; i1++)
            ais.put(i1, -1);

    }
}
