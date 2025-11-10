// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.Utilities;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            IntHashtable, CJKFont, TrueTypeFontUnicode, BaseFont, 
//            PdfEncodings, PdfIndirectReference, PdfName, PdfWriter

class FontDetails
{

    FontDetails(PdfName pdfname, PdfIndirectReference pdfindirectreference, BaseFont basefont)
    {
        subset = true;
        fontName = pdfname;
        indirectReference = pdfindirectreference;
        baseFont = basefont;
        fontType = basefont.getFontType();
        switch(fontType)
        {
        case 0: // '\0'
        case 1: // '\001'
            shortTag = new byte[256];
            break;

        case 2: // '\002'
            cjkTag = new IntHashtable();
            cjkFont = (CJKFont)basefont;
            break;

        case 3: // '\003'
            longTag = new HashMap();
            ttu = (TrueTypeFontUnicode)basefont;
            symbolic = basefont.isFontSpecific();
            break;
        }
    }

    PdfIndirectReference getIndirectReference()
    {
        return indirectReference;
    }

    PdfName getFontName()
    {
        return fontName;
    }

    BaseFont getBaseFont()
    {
        return baseFont;
    }

    byte[] convertToBytes(String s)
    {
        byte abyte0[] = null;
        switch(fontType)
        {
        default:
            break;

        case 5: // '\005'
            return baseFont.convertToBytes(s);

        case 0: // '\0'
        case 1: // '\001'
            abyte0 = baseFont.convertToBytes(s);
            int i = abyte0.length;
            for(int l = 0; l < i; l++)
                shortTag[abyte0[l] & 0xff] = 1;

            break;

        case 2: // '\002'
            int j = s.length();
            for(int i1 = 0; i1 < j; i1++)
                cjkTag.put(cjkFont.getCidCode(s.charAt(i1)), 0);

            abyte0 = baseFont.convertToBytes(s);
            break;

        case 4: // '\004'
            abyte0 = baseFont.convertToBytes(s);
            break;

        case 3: // '\003'
            try
            {
                int k = s.length();
                Object obj = null;
                char ac[] = new char[k];
                int j1 = 0;
                if(symbolic)
                {
                    abyte0 = PdfEncodings.convertToBytes(s, "symboltt");
                    k = abyte0.length;
                    for(int k1 = 0; k1 < k; k1++)
                    {
                        int ai[] = ttu.getMetricsTT(abyte0[k1] & 0xff);
                        if(ai != null)
                        {
                            longTag.put(new Integer(ai[0]), new int[] {
                                ai[0], ai[1], ttu.getUnicodeDifferences(abyte0[k1] & 0xff)
                            });
                            ac[j1++] = (char)ai[0];
                        }
                    }

                } else
                {
                    for(int l1 = 0; l1 < k; l1++)
                    {
                        int i2;
                        if(Utilities.isSurrogatePair(s, l1))
                        {
                            i2 = Utilities.convertToUtf32(s, l1);
                            l1++;
                        } else
                        {
                            i2 = s.charAt(l1);
                        }
                        int ai1[] = ttu.getMetricsTT(i2);
                        if(ai1 == null)
                            continue;
                        int j2 = ai1[0];
                        Integer integer = new Integer(j2);
                        if(!longTag.containsKey(integer))
                            longTag.put(integer, new int[] {
                                j2, ai1[1], i2
                            });
                        ac[j1++] = (char)j2;
                    }

                }
                String s1 = new String(ac, 0, j1);
                abyte0 = s1.getBytes("UnicodeBigUnmarked");
            }
            catch(UnsupportedEncodingException unsupportedencodingexception)
            {
                throw new ExceptionConverter(unsupportedencodingexception);
            }
            break;
        }
        return abyte0;
    }

    void writeFont(PdfWriter pdfwriter)
    {
        try
        {
            switch(fontType)
            {
            case 4: // '\004'
            default:
                break;

            case 5: // '\005'
                baseFont.writeFont(pdfwriter, indirectReference, null);
                break;

            case 0: // '\0'
            case 1: // '\001'
                int i;
                for(i = 0; i < 256 && shortTag[i] == 0; i++);
                int j;
                for(j = 255; j >= i && shortTag[j] == 0; j--);
                if(i > 255)
                {
                    i = 255;
                    j = 255;
                }
                baseFont.writeFont(pdfwriter, indirectReference, new Object[] {
                    new Integer(i), new Integer(j), shortTag, Boolean.valueOf(subset)
                });
                break;

            case 2: // '\002'
                baseFont.writeFont(pdfwriter, indirectReference, new Object[] {
                    cjkTag
                });
                break;

            case 3: // '\003'
                baseFont.writeFont(pdfwriter, indirectReference, new Object[] {
                    longTag, Boolean.valueOf(subset)
                });
                break;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public boolean isSubset()
    {
        return subset;
    }

    public void setSubset(boolean flag)
    {
        subset = flag;
    }

    PdfIndirectReference indirectReference;
    PdfName fontName;
    BaseFont baseFont;
    TrueTypeFontUnicode ttu;
    CJKFont cjkFont;
    byte shortTag[];
    HashMap longTag;
    IntHashtable cjkTag;
    int fontType;
    boolean symbolic;
    protected boolean subset;
}
