// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, IntHashtable, PdfDictionary, PRStream, 
//            PdfArray, PdfNumber, PdfContentParser, PRTokeniser, 
//            PdfString, PdfName, PdfReader, PdfObject, 
//            PdfEncodings, GlyphList, PRIndirectReference, PdfWriter, 
//            PdfIndirectReference, PdfStream

public class DocumentFont extends BaseFont
{

    DocumentFont(PRIndirectReference prindirectreference)
    {
        metrics = new HashMap();
        uni2byte = new IntHashtable();
        Ascender = 800F;
        CapHeight = 700F;
        Descender = -200F;
        ItalicAngle = 0.0F;
        llx = -50F;
        lly = -200F;
        urx = 100F;
        ury = 900F;
        isType0 = false;
        encoding = "";
        fontSpecific = false;
        refFont = prindirectreference;
        fontType = 4;
        font = (PdfDictionary)PdfReader.getPdfObject(prindirectreference);
        fontName = PdfName.decodeName(font.getAsName(PdfName.BASEFONT).toString());
        PdfName pdfname = font.getAsName(PdfName.SUBTYPE);
        if(PdfName.TYPE1.equals(pdfname) || PdfName.TRUETYPE.equals(pdfname))
        {
            doType1TT();
        } else
        {
            for(int i = 0; i < cjkNames.length; i++)
                if(fontName.startsWith(cjkNames[i]))
                {
                    fontName = cjkNames[i];
                    try
                    {
                        cjkMirror = BaseFont.createFont(fontName, cjkEncs[i], false);
                    }
                    catch(Exception exception)
                    {
                        throw new ExceptionConverter(exception);
                    }
                    return;
                }

            String s = PdfName.decodeName(font.getAsName(PdfName.ENCODING).toString());
            for(int j = 0; j < cjkEncs2.length; j++)
                if(s.startsWith(cjkEncs2[j]))
                {
                    try
                    {
                        if(j > 3)
                            j -= 4;
                        cjkMirror = BaseFont.createFont(cjkNames2[j], cjkEncs2[j], false);
                    }
                    catch(Exception exception1)
                    {
                        throw new ExceptionConverter(exception1);
                    }
                    return;
                }

            if(PdfName.TYPE0.equals(pdfname) && s.equals("Identity-H"))
            {
                processType0(font);
                isType0 = true;
            }
        }
    }

    private void processType0(PdfDictionary pdfdictionary)
    {
        try
        {
            byte abyte0[] = PdfReader.getStreamBytes((PRStream)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.TOUNICODE)));
            PdfArray pdfarray = (PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary.get(PdfName.DESCENDANTFONTS));
            PdfDictionary pdfdictionary1 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(0));
            PdfNumber pdfnumber = (PdfNumber)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.DW));
            int i = 1000;
            if(pdfnumber != null)
                i = pdfnumber.intValue();
            IntHashtable inthashtable = readWidths((PdfArray)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.W)));
            PdfDictionary pdfdictionary2 = (PdfDictionary)PdfReader.getPdfObjectRelease(pdfdictionary1.get(PdfName.FONTDESCRIPTOR));
            fillFontDesc(pdfdictionary2);
            fillMetrics(abyte0, inthashtable, i);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    private IntHashtable readWidths(PdfArray pdfarray)
    {
        IntHashtable inthashtable = new IntHashtable();
        if(pdfarray == null)
            return inthashtable;
        for(int i = 0; i < pdfarray.size(); i++)
        {
            int j = ((PdfNumber)PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(i))).intValue();
            PdfObject pdfobject = PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(++i));
            if(pdfobject.isArray())
            {
                PdfArray pdfarray1 = (PdfArray)pdfobject;
                for(int l = 0; l < pdfarray1.size(); l++)
                {
                    int j1 = ((PdfNumber)PdfReader.getPdfObjectRelease(pdfarray1.getPdfObject(l))).intValue();
                    inthashtable.put(j++, j1);
                }

                continue;
            }
            int k = ((PdfNumber)pdfobject).intValue();
            int i1 = ((PdfNumber)PdfReader.getPdfObjectRelease(pdfarray.getPdfObject(++i))).intValue();
            for(; j <= k; j++)
                inthashtable.put(j, i1);

        }

        return inthashtable;
    }

    private String decodeString(PdfString pdfstring)
    {
        if(pdfstring.isHexWriting())
            return PdfEncodings.convertToString(pdfstring.getBytes(), "UnicodeBigUnmarked");
        else
            return pdfstring.toUnicodeString();
    }

    private void fillMetrics(byte abyte0[], IntHashtable inthashtable, int i)
    {
        try
        {
            PdfContentParser pdfcontentparser = new PdfContentParser(new PRTokeniser(abyte0));
            Object obj = null;
            PdfObject pdfobject1 = null;
            do
            {
                PdfObject pdfobject;
                if((pdfobject = pdfcontentparser.readPRObject()) == null)
                    break;
                if(pdfobject.type() == 200)
                {
                    if(pdfobject.toString().equals("beginbfchar"))
                    {
                        int j = ((PdfNumber)pdfobject1).intValue();
                        int l = 0;
                        while(l < j) 
                        {
                            String s = decodeString((PdfString)pdfcontentparser.readPRObject());
                            String s2 = decodeString((PdfString)pdfcontentparser.readPRObject());
                            if(s2.length() == 1)
                            {
                                char c = s.charAt(0);
                                char c1 = s2.charAt(s2.length() - 1);
                                int k1 = i;
                                if(inthashtable.containsKey(c))
                                    k1 = inthashtable.get(c);
                                metrics.put(new Integer(c1), new int[] {
                                    c, k1
                                });
                            }
                            l++;
                        }
                    } else
                    if(pdfobject.toString().equals("beginbfrange"))
                    {
                        int k = ((PdfNumber)pdfobject1).intValue();
                        int i1 = 0;
                        while(i1 < k) 
                        {
                            String s1 = decodeString((PdfString)pdfcontentparser.readPRObject());
                            String s3 = decodeString((PdfString)pdfcontentparser.readPRObject());
                            int j1 = s1.charAt(0);
                            char c2 = s3.charAt(0);
                            PdfObject pdfobject2 = pdfcontentparser.readPRObject();
                            if(pdfobject2.isString())
                            {
                                String s4 = decodeString((PdfString)pdfobject2);
                                if(s4.length() == 1)
                                {
                                    for(int l1 = s4.charAt(s4.length() - 1); j1 <= c2; l1++)
                                    {
                                        int j2 = i;
                                        if(inthashtable.containsKey(j1))
                                            j2 = inthashtable.get(j1);
                                        metrics.put(new Integer(l1), new int[] {
                                            j1, j2
                                        });
                                        j1++;
                                    }

                                }
                            } else
                            {
                                PdfArray pdfarray = (PdfArray)pdfobject2;
                                for(int i2 = 0; i2 < pdfarray.size();)
                                {
                                    String s5 = decodeString(pdfarray.getAsString(i2));
                                    if(s5.length() == 1)
                                    {
                                        char c3 = s5.charAt(s5.length() - 1);
                                        int k2 = i;
                                        if(inthashtable.containsKey(j1))
                                            k2 = inthashtable.get(j1);
                                        metrics.put(new Integer(c3), new int[] {
                                            j1, k2
                                        });
                                    }
                                    i2++;
                                    j1++;
                                }

                            }
                            i1++;
                        }
                    }
                } else
                {
                    pdfobject1 = pdfobject;
                }
            } while(true);
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    private void doType1TT()
    {
        PdfObject pdfobject = PdfReader.getPdfObject(font.get(PdfName.ENCODING));
        if(pdfobject == null)
            fillEncoding(null);
        else
        if(pdfobject.isName())
        {
            fillEncoding((PdfName)pdfobject);
        } else
        {
            PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
            pdfobject = PdfReader.getPdfObject(pdfdictionary.get(PdfName.BASEENCODING));
            if(pdfobject == null)
                fillEncoding(null);
            else
                fillEncoding((PdfName)pdfobject);
            PdfArray pdfarray1 = pdfdictionary.getAsArray(PdfName.DIFFERENCES);
            if(pdfarray1 != null)
            {
                diffmap = new IntHashtable();
                int i = 0;
                for(int j = 0; j < pdfarray1.size(); j++)
                {
                    PdfObject pdfobject1 = pdfarray1.getPdfObject(j);
                    if(pdfobject1.isNumber())
                    {
                        i = ((PdfNumber)pdfobject1).intValue();
                        continue;
                    }
                    int ai2[] = GlyphList.nameToUnicode(PdfName.decodeName(((PdfName)pdfobject1).toString()));
                    if(ai2 != null && ai2.length > 0)
                    {
                        uni2byte.put(ai2[0], i);
                        diffmap.put(ai2[0], i);
                    }
                    i++;
                }

            }
        }
        PdfArray pdfarray = font.getAsArray(PdfName.WIDTHS);
        PdfNumber pdfnumber = font.getAsNumber(PdfName.FIRSTCHAR);
        PdfNumber pdfnumber1 = font.getAsNumber(PdfName.LASTCHAR);
        if(BuiltinFonts14.containsKey(fontName))
        {
            BaseFont basefont;
            try
            {
                basefont = BaseFont.createFont(fontName, "Cp1252", false);
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
            int ai[] = uni2byte.toOrderedKeys();
            for(int i1 = 0; i1 < ai.length; i1++)
            {
                int k1 = uni2byte.get(ai[i1]);
                widths[k1] = basefont.getRawWidth(k1, GlyphList.unicodeToName(ai[i1]));
            }

            if(diffmap != null)
            {
                int ai1[] = diffmap.toOrderedKeys();
                for(int j1 = 0; j1 < ai1.length; j1++)
                {
                    int l1 = diffmap.get(ai1[j1]);
                    widths[l1] = basefont.getRawWidth(l1, GlyphList.unicodeToName(ai1[j1]));
                }

                diffmap = null;
            }
            Ascender = basefont.getFontDescriptor(1, 1000F);
            CapHeight = basefont.getFontDescriptor(2, 1000F);
            Descender = basefont.getFontDescriptor(3, 1000F);
            ItalicAngle = basefont.getFontDescriptor(4, 1000F);
            llx = basefont.getFontDescriptor(5, 1000F);
            lly = basefont.getFontDescriptor(6, 1000F);
            urx = basefont.getFontDescriptor(7, 1000F);
            ury = basefont.getFontDescriptor(8, 1000F);
        }
        if(pdfnumber != null && pdfnumber1 != null && pdfarray != null)
        {
            int k = pdfnumber.intValue();
            for(int l = 0; l < pdfarray.size(); l++)
                widths[k + l] = pdfarray.getAsNumber(l).intValue();

        }
        fillFontDesc(font.getAsDict(PdfName.FONTDESCRIPTOR));
    }

    private void fillFontDesc(PdfDictionary pdfdictionary)
    {
        if(pdfdictionary == null)
            return;
        PdfNumber pdfnumber = pdfdictionary.getAsNumber(PdfName.ASCENT);
        if(pdfnumber != null)
            Ascender = pdfnumber.floatValue();
        pdfnumber = pdfdictionary.getAsNumber(PdfName.CAPHEIGHT);
        if(pdfnumber != null)
            CapHeight = pdfnumber.floatValue();
        pdfnumber = pdfdictionary.getAsNumber(PdfName.DESCENT);
        if(pdfnumber != null)
            Descender = pdfnumber.floatValue();
        pdfnumber = pdfdictionary.getAsNumber(PdfName.ITALICANGLE);
        if(pdfnumber != null)
            ItalicAngle = pdfnumber.floatValue();
        PdfArray pdfarray = pdfdictionary.getAsArray(PdfName.FONTBBOX);
        if(pdfarray != null)
        {
            llx = pdfarray.getAsNumber(0).floatValue();
            lly = pdfarray.getAsNumber(1).floatValue();
            urx = pdfarray.getAsNumber(2).floatValue();
            ury = pdfarray.getAsNumber(3).floatValue();
            if(llx > urx)
            {
                float f = llx;
                llx = urx;
                urx = f;
            }
            if(lly > ury)
            {
                float f1 = lly;
                lly = ury;
                ury = f1;
            }
        }
    }

    private void fillEncoding(PdfName pdfname)
    {
        if(PdfName.MAC_ROMAN_ENCODING.equals(pdfname) || PdfName.WIN_ANSI_ENCODING.equals(pdfname))
        {
            byte abyte0[] = new byte[256];
            for(int j = 0; j < 256; j++)
                abyte0[j] = (byte)j;

            String s = "Cp1252";
            if(PdfName.MAC_ROMAN_ENCODING.equals(pdfname))
                s = "MacRoman";
            String s1 = PdfEncodings.convertToString(abyte0, s);
            char ac[] = s1.toCharArray();
            for(int k = 0; k < 256; k++)
                uni2byte.put(ac[k], k);

        } else
        {
            for(int i = 0; i < 256; i++)
                uni2byte.put(stdEnc[i], i);

        }
    }

    public String[][] getFamilyFontName()
    {
        return getFullFontName();
    }

    public float getFontDescriptor(int i, float f)
    {
        if(cjkMirror != null)
            return cjkMirror.getFontDescriptor(i, f);
        switch(i)
        {
        case 1: // '\001'
        case 9: // '\t'
            return (Ascender * f) / 1000F;

        case 2: // '\002'
            return (CapHeight * f) / 1000F;

        case 3: // '\003'
        case 10: // '\n'
            return (Descender * f) / 1000F;

        case 4: // '\004'
            return ItalicAngle;

        case 5: // '\005'
            return (llx * f) / 1000F;

        case 6: // '\006'
            return (lly * f) / 1000F;

        case 7: // '\007'
            return (urx * f) / 1000F;

        case 8: // '\b'
            return (ury * f) / 1000F;

        case 11: // '\013'
            return 0.0F;

        case 12: // '\f'
            return ((urx - llx) * f) / 1000F;
        }
        return 0.0F;
    }

    public String[][] getFullFontName()
    {
        return (new String[][] {
            new String[] {
                "", "", "", fontName
            }
        });
    }

    public String[][] getAllNameEntries()
    {
        return (new String[][] {
            new String[] {
                "4", "", "", "", fontName
            }
        });
    }

    public int getKerning(int i, int j)
    {
        return 0;
    }

    public String getPostscriptFontName()
    {
        return fontName;
    }

    int getRawWidth(int i, String s)
    {
        return 0;
    }

    public boolean hasKernPairs()
    {
        return false;
    }

    void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException
    {
    }

    public PdfStream getFullFontStream()
    {
        return null;
    }

    public int getWidth(int i)
    {
        if(cjkMirror != null)
            return cjkMirror.getWidth(i);
        if(isType0)
        {
            int ai[] = (int[])metrics.get(new Integer(i));
            if(ai != null)
                return ai[1];
            else
                return 0;
        } else
        {
            return super.getWidth(i);
        }
    }

    public int getWidth(String s)
    {
        if(cjkMirror != null)
            return cjkMirror.getWidth(s);
        if(isType0)
        {
            char ac[] = s.toCharArray();
            int i = ac.length;
            int j = 0;
            for(int k = 0; k < i; k++)
            {
                int ai[] = (int[])metrics.get(new Integer(ac[k]));
                if(ai != null)
                    j += ai[1];
            }

            return j;
        } else
        {
            return super.getWidth(s);
        }
    }

    byte[] convertToBytes(String s)
    {
        if(cjkMirror != null)
            return PdfEncodings.convertToBytes(s, "UnicodeBigUnmarked");
        if(isType0)
        {
            char ac[] = s.toCharArray();
            int i = ac.length;
            byte abyte1[] = new byte[i * 2];
            int k = 0;
            for(int i1 = 0; i1 < i; i1++)
            {
                int ai[] = (int[])metrics.get(new Integer(ac[i1]));
                if(ai != null)
                {
                    int j1 = ai[0];
                    abyte1[k++] = (byte)(j1 / 256);
                    abyte1[k++] = (byte)j1;
                }
            }

            if(k == abyte1.length)
            {
                return abyte1;
            } else
            {
                byte abyte3[] = new byte[k];
                System.arraycopy(abyte1, 0, abyte3, 0, k);
                return abyte3;
            }
        }
        char ac1[] = s.toCharArray();
        byte abyte0[] = new byte[ac1.length];
        int j = 0;
        for(int l = 0; l < ac1.length; l++)
            if(uni2byte.containsKey(ac1[l]))
                abyte0[j++] = (byte)uni2byte.get(ac1[l]);

        if(j == abyte0.length)
        {
            return abyte0;
        } else
        {
            byte abyte2[] = new byte[j];
            System.arraycopy(abyte0, 0, abyte2, 0, j);
            return abyte2;
        }
    }

    byte[] convertToBytes(int i)
    {
        if(cjkMirror != null)
            return PdfEncodings.convertToBytes((char)i, "UnicodeBigUnmarked");
        if(isType0)
        {
            int ai[] = (int[])metrics.get(new Integer(i));
            if(ai != null)
            {
                int j = ai[0];
                return (new byte[] {
                    (byte)(j / 256), (byte)j
                });
            } else
            {
                return new byte[0];
            }
        }
        if(uni2byte.containsKey(i))
            return (new byte[] {
                (byte)uni2byte.get(i)
            });
        else
            return new byte[0];
    }

    PdfIndirectReference getIndirectReference()
    {
        return refFont;
    }

    public boolean charExists(int i)
    {
        if(cjkMirror != null)
            return cjkMirror.charExists(i);
        if(isType0)
            return metrics.containsKey(new Integer(i));
        else
            return super.charExists(i);
    }

    public void setPostscriptFontName(String s)
    {
    }

    public boolean setKerning(int i, int j, int k)
    {
        return false;
    }

    public int[] getCharBBox(int i)
    {
        return null;
    }

    protected int[] getRawCharBBox(int i, String s)
    {
        return null;
    }

    private HashMap metrics;
    private String fontName;
    private PRIndirectReference refFont;
    private PdfDictionary font;
    private IntHashtable uni2byte;
    private IntHashtable diffmap;
    private float Ascender;
    private float CapHeight;
    private float Descender;
    private float ItalicAngle;
    private float llx;
    private float lly;
    private float urx;
    private float ury;
    private boolean isType0;
    private BaseFont cjkMirror;
    private static String cjkNames[] = {
        "HeiseiMin-W3", "HeiseiKakuGo-W5", "STSong-Light", "MHei-Medium", "MSung-Light", "HYGoThic-Medium", "HYSMyeongJo-Medium", "MSungStd-Light", "STSongStd-Light", "HYSMyeongJoStd-Medium", 
        "KozMinPro-Regular"
    };
    private static String cjkEncs[] = {
        "UniJIS-UCS2-H", "UniJIS-UCS2-H", "UniGB-UCS2-H", "UniCNS-UCS2-H", "UniCNS-UCS2-H", "UniKS-UCS2-H", "UniKS-UCS2-H", "UniCNS-UCS2-H", "UniGB-UCS2-H", "UniKS-UCS2-H", 
        "UniJIS-UCS2-H"
    };
    private static String cjkNames2[] = {
        "MSungStd-Light", "STSongStd-Light", "HYSMyeongJoStd-Medium", "KozMinPro-Regular"
    };
    private static String cjkEncs2[] = {
        "UniCNS-UCS2-H", "UniGB-UCS2-H", "UniKS-UCS2-H", "UniJIS-UCS2-H", "UniCNS-UTF16-H", "UniGB-UTF16-H", "UniKS-UTF16-H", "UniJIS-UTF16-H"
    };
    private static final int stdEnc[] = {
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 32, 33, 34, 35, 36, 37, 38, 8217, 
        40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 
        50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 
        60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 
        70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 
        80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 
        90, 91, 92, 93, 94, 95, 8216, 97, 98, 99, 
        100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 
        110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 
        120, 121, 122, 123, 124, 125, 126, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 161, 162, 163, 8260, 165, 402, 167, 164, 39, 
        8220, 171, 8249, 8250, 64257, 64258, 0, 8211, 8224, 8225, 
        183, 0, 182, 8226, 8218, 8222, 8221, 187, 8230, 8240, 
        0, 191, 0, 96, 180, 710, 732, 175, 728, 729, 
        168, 0, 730, 184, 0, 733, 731, 711, 8212, 0, 
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
        0, 0, 0, 0, 0, 198, 0, 170, 0, 0, 
        0, 0, 321, 216, 338, 186, 0, 0, 0, 0, 
        0, 230, 0, 0, 0, 305, 0, 0, 322, 248, 
        339, 223, 0, 0, 0, 0
    };

}
