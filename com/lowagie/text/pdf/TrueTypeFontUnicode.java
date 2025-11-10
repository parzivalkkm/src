// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.Utilities;
import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            TrueTypeFont, PdfStream, PdfDictionary, PdfName, 
//            PdfString, PdfNumber, PdfLiteral, PdfArray, 
//            CFFFontSubset, RandomAccessFileOrArray, TrueTypeFontSubSet, PdfEncodings, 
//            PdfWriter, PdfIndirectObject, BaseFont, PdfIndirectReference

class TrueTypeFontUnicode extends TrueTypeFont
    implements Comparator
{

    TrueTypeFontUnicode(String s, String s1, boolean flag, byte abyte0[], boolean flag1)
        throws DocumentException, IOException
    {
        vertical = false;
        String s2 = getBaseName(s);
        String s3 = getTTCName(s2);
        if(s2.length() < s.length())
            style = s.substring(s2.length());
        encoding = s1;
        embedded = flag;
        fileName = s3;
        ttcIndex = "";
        if(s3.length() < s2.length())
            ttcIndex = s2.substring(s3.length() + 1);
        fontType = 3;
        if((fileName.toLowerCase().endsWith(".ttf") || fileName.toLowerCase().endsWith(".otf") || fileName.toLowerCase().endsWith(".ttc")) && (s1.equals("Identity-H") || s1.equals("Identity-V")) && flag)
        {
            process(abyte0, flag1);
            if(os_2.fsType == 2)
                throw new DocumentException(fileName + style + " cannot be embedded due to licensing restrictions.");
            if(cmap31 == null && !fontSpecific || cmap10 == null && fontSpecific)
                directTextToByte = true;
            if(fontSpecific)
            {
                fontSpecific = false;
                String s4 = encoding;
                encoding = "";
                createEncoding();
                encoding = s4;
                fontSpecific = true;
            }
        } else
        {
            throw new DocumentException(fileName + " " + style + " is not a TTF font file.");
        }
        vertical = s1.endsWith("V");
    }

    public int getWidth(int i)
    {
        if(vertical)
            return 1000;
        if(fontSpecific)
        {
            if((i & 0xff00) == 0 || (i & 0xff00) == 61440)
                return getRawWidth(i & 0xff, null);
            else
                return 0;
        } else
        {
            return getRawWidth(i, encoding);
        }
    }

    public int getWidth(String s)
    {
        if(vertical)
            return s.length() * 1000;
        int i = 0;
        if(fontSpecific)
        {
            char ac[] = s.toCharArray();
            int k = ac.length;
            for(int i1 = 0; i1 < k; i1++)
            {
                char c = ac[i1];
                if((c & 0xff00) == 0 || (c & 0xff00) == 61440)
                    i += getRawWidth(c & 0xff, null);
            }

        } else
        {
            int j = s.length();
            for(int l = 0; l < j; l++)
                if(Utilities.isSurrogatePair(s, l))
                {
                    i += getRawWidth(Utilities.convertToUtf32(s, l), encoding);
                    l++;
                } else
                {
                    i += getRawWidth(s.charAt(l), encoding);
                }

        }
        return i;
    }

    private PdfStream getToUnicode(Object aobj[])
    {
        if(aobj.length == 0)
            return null;
        StringBuffer stringbuffer = new StringBuffer("/CIDInit /ProcSet findresource begin\n12 dict begin\nbegincmap\n/CIDSystemInfo\n<< /Registry (TTX+0)\n/Ordering (T42UV)\n/Supplement 0\n>> def\n/CMapName /TTX+0 def\n/CMapType 2 def\n1 begincodespacerange\n<0000><FFFF>\nendcodespacerange\n");
        int i = 0;
        for(int j = 0; j < aobj.length; j++)
        {
            if(i == 0)
            {
                if(j != 0)
                    stringbuffer.append("endbfrange\n");
                i = Math.min(100, aobj.length - j);
                stringbuffer.append(i).append(" beginbfrange\n");
            }
            i--;
            int ai[] = (int[])aobj[j];
            String s1 = toHex(ai[0]);
            stringbuffer.append(s1).append(s1).append(toHex(ai[2])).append('\n');
        }

        stringbuffer.append("endbfrange\nendcmap\nCMapName currentdict /CMap defineresource pop\nend end\n");
        String s = stringbuffer.toString();
        PdfStream pdfstream = new PdfStream(PdfEncodings.convertToBytes(s, null));
        pdfstream.flateCompress(compressionLevel);
        return pdfstream;
    }

    private static String toHex4(int i)
    {
        String s = "0000" + Integer.toHexString(i);
        return s.substring(s.length() - 4);
    }

    static String toHex(int i)
    {
        if(i < 0x10000)
        {
            return "<" + toHex4(i) + ">";
        } else
        {
            i -= 0x10000;
            int j = i / 1024 + 55296;
            int k = i % 1024 + 56320;
            return "[<" + toHex4(j) + toHex4(k) + ">]";
        }
    }

    private PdfDictionary getCIDFontType2(PdfIndirectReference pdfindirectreference, String s, Object aobj[])
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        if(cff)
        {
            pdfdictionary.put(PdfName.SUBTYPE, PdfName.CIDFONTTYPE0);
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName + "-" + encoding));
        } else
        {
            pdfdictionary.put(PdfName.SUBTYPE, PdfName.CIDFONTTYPE2);
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName));
        }
        pdfdictionary.put(PdfName.FONTDESCRIPTOR, pdfindirectreference);
        if(!cff)
            pdfdictionary.put(PdfName.CIDTOGIDMAP, PdfName.IDENTITY);
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.REGISTRY, new PdfString("Adobe"));
        pdfdictionary1.put(PdfName.ORDERING, new PdfString("Identity"));
        pdfdictionary1.put(PdfName.SUPPLEMENT, new PdfNumber(0));
        pdfdictionary.put(PdfName.CIDSYSTEMINFO, pdfdictionary1);
        if(!vertical)
        {
            pdfdictionary.put(PdfName.DW, new PdfNumber(1000));
            StringBuffer stringbuffer = new StringBuffer("[");
            int i = -10;
            boolean flag = true;
            for(int j = 0; j < aobj.length; j++)
            {
                int ai[] = (int[])aobj[j];
                if(ai[1] == 1000)
                    continue;
                int k = ai[0];
                if(k == i + 1)
                {
                    stringbuffer.append(' ').append(ai[1]);
                } else
                {
                    if(!flag)
                        stringbuffer.append(']');
                    flag = false;
                    stringbuffer.append(k).append('[').append(ai[1]);
                }
                i = k;
            }

            if(stringbuffer.length() > 1)
            {
                stringbuffer.append("]]");
                pdfdictionary.put(PdfName.W, new PdfLiteral(stringbuffer.toString()));
            }
        }
        return pdfdictionary;
    }

    private PdfDictionary getFontBaseType(PdfIndirectReference pdfindirectreference, String s, PdfIndirectReference pdfindirectreference1)
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        pdfdictionary.put(PdfName.SUBTYPE, PdfName.TYPE0);
        if(cff)
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName + "-" + encoding));
        else
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName));
        pdfdictionary.put(PdfName.ENCODING, new PdfName(encoding));
        pdfdictionary.put(PdfName.DESCENDANTFONTS, new PdfArray(pdfindirectreference));
        if(pdfindirectreference1 != null)
            pdfdictionary.put(PdfName.TOUNICODE, pdfindirectreference1);
        return pdfdictionary;
    }

    public int compare(Object obj, Object obj1)
    {
        int i = ((int[])obj)[0];
        int j = ((int[])obj1)[0];
        if(i < j)
            return -1;
        return i != j ? 1 : 0;
    }

    void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException
    {
        HashMap hashmap = (HashMap)aobj[0];
        addRangeUni(hashmap, true, subset);
        Object aobj1[] = hashmap.values().toArray();
        Arrays.sort(aobj1, this);
        PdfIndirectReference pdfindirectreference1 = null;
        Object obj = null;
        PdfIndirectObject pdfindirectobject = null;
        PdfIndirectReference pdfindirectreference2 = null;
        if(pdfwriter.getPDFXConformance() == 3 || pdfwriter.getPDFXConformance() == 4)
        {
            PdfStream pdfstream;
            if(aobj1.length == 0)
            {
                pdfstream = new PdfStream(new byte[] {
                    -128
                });
            } else
            {
                int i = ((int[])aobj1[aobj1.length - 1])[0];
                byte abyte2[] = new byte[i / 8 + 1];
                for(int j = 0; j < aobj1.length; j++)
                {
                    int k = ((int[])aobj1[j])[0];
                    abyte2[k / 8] |= rotbits[k % 8];
                }

                pdfstream = new PdfStream(abyte2);
                pdfstream.flateCompress(compressionLevel);
            }
            pdfindirectreference2 = pdfwriter.addToBody(pdfstream).getIndirectReference();
        }
        if(cff)
        {
            byte abyte0[] = readCffFont();
            if(subset || subsetRanges != null)
            {
                CFFFontSubset cfffontsubset = new CFFFontSubset(new RandomAccessFileOrArray(abyte0), hashmap);
                abyte0 = cfffontsubset.Process(cfffontsubset.getNames()[0]);
            }
            obj = new BaseFont.StreamFont(abyte0, "CIDFontType0C", compressionLevel);
            pdfindirectobject = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        } else
        {
            byte abyte1[];
            if(subset || directoryOffset != 0)
            {
                TrueTypeFontSubSet truetypefontsubset = new TrueTypeFontSubSet(fileName, new RandomAccessFileOrArray(rf), hashmap, directoryOffset, false, false);
                abyte1 = truetypefontsubset.process();
            } else
            {
                abyte1 = getFullFont();
            }
            int ai[] = {
                abyte1.length
            };
            obj = new BaseFont.StreamFont(abyte1, ai, compressionLevel);
            pdfindirectobject = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        }
        String s = "";
        if(subset)
            s = createSubsetPrefix();
        PdfDictionary pdfdictionary = getFontDescriptor(pdfindirectreference1, s, pdfindirectreference2);
        pdfindirectobject = pdfwriter.addToBody(pdfdictionary);
        pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        obj = getCIDFontType2(pdfindirectreference1, s, aobj1);
        pdfindirectobject = pdfwriter.addToBody(((PdfObject) (obj)));
        pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        obj = getToUnicode(aobj1);
        PdfIndirectReference pdfindirectreference3 = null;
        if(obj != null)
        {
            PdfIndirectObject pdfindirectobject1 = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference3 = pdfindirectobject1.getIndirectReference();
        }
        obj = getFontBaseType(pdfindirectreference1, s, pdfindirectreference3);
        pdfwriter.addToBody(((PdfObject) (obj)), pdfindirectreference);
    }

    public PdfStream getFullFontStream()
        throws IOException, DocumentException
    {
        if(cff)
            return new BaseFont.StreamFont(readCffFont(), "CIDFontType0C", compressionLevel);
        else
            return super.getFullFontStream();
    }

    byte[] convertToBytes(String s)
    {
        return null;
    }

    byte[] convertToBytes(int i)
    {
        return null;
    }

    public int[] getMetricsTT(int i)
    {
        if(cmapExt != null)
            return (int[])cmapExt.get(new Integer(i));
        HashMap hashmap = null;
        if(fontSpecific)
            hashmap = cmap10;
        else
            hashmap = cmap31;
        if(hashmap == null)
            return null;
        if(fontSpecific)
        {
            if((i & 0xffffff00) == 0 || (i & 0xffffff00) == 61440)
                return (int[])hashmap.get(new Integer(i & 0xff));
            else
                return null;
        } else
        {
            return (int[])hashmap.get(new Integer(i));
        }
    }

    public boolean charExists(int i)
    {
        return getMetricsTT(i) != null;
    }

    public boolean setCharAdvance(int i, int j)
    {
        int ai[] = getMetricsTT(i);
        if(ai == null)
        {
            return false;
        } else
        {
            ai[1] = j;
            return true;
        }
    }

    public int[] getCharBBox(int i)
    {
        if(bboxes == null)
            return null;
        int ai[] = getMetricsTT(i);
        if(ai == null)
            return null;
        else
            return bboxes[ai[0]];
    }

    boolean vertical;
    private static final byte rotbits[] = {
        -128, 64, 32, 16, 8, 4, 2, 1
    };

}
