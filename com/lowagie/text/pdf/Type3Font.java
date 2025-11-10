// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.IOException;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, IntHashtable, PageResources, Type3Glyph, 
//            PdfArray, PdfDictionary, PdfNumber, PdfName, 
//            PdfStream, PdfRectangle, GlyphList, PdfWriter, 
//            PdfIndirectObject, PdfContentByte, PdfIndirectReference

public class Type3Font extends BaseFont
{

    public Type3Font(PdfWriter pdfwriter, char ac[], boolean flag)
    {
        this(pdfwriter, flag);
    }

    public Type3Font(PdfWriter pdfwriter, boolean flag)
    {
        widths3 = new IntHashtable();
        char2glyph = new HashMap();
        llx = (0.0F / 0.0F);
        pageResources = new PageResources();
        writer = pdfwriter;
        colorized = flag;
        fontType = 5;
        usedSlot = new boolean[256];
    }

    public PdfContentByte defineGlyph(char c, float f, float f1, float f2, float f3, float f4)
    {
        if(c == 0 || c > '\377')
            throw new IllegalArgumentException("The char " + (int)c + " doesn't belong in this Type3 font");
        usedSlot[c] = true;
        Integer integer = new Integer(c);
        Type3Glyph type3glyph = (Type3Glyph)char2glyph.get(integer);
        if(type3glyph != null)
            return type3glyph;
        widths3.put(c, (int)f);
        if(!colorized)
            if(Float.isNaN(llx))
            {
                llx = f1;
                lly = f2;
                urx = f3;
                ury = f4;
            } else
            {
                llx = Math.min(llx, f1);
                lly = Math.min(lly, f2);
                urx = Math.max(urx, f3);
                ury = Math.max(ury, f4);
            }
        type3glyph = new Type3Glyph(writer, pageResources, f, f1, f2, f3, f4, colorized);
        char2glyph.put(integer, type3glyph);
        return type3glyph;
    }

    public String[][] getFamilyFontName()
    {
        return getFullFontName();
    }

    public float getFontDescriptor(int i, float f)
    {
        return 0.0F;
    }

    public String[][] getFullFontName()
    {
        return (new String[][] {
            new String[] {
                "", "", "", ""
            }
        });
    }

    public String[][] getAllNameEntries()
    {
        return (new String[][] {
            new String[] {
                "4", "", "", "", ""
            }
        });
    }

    public int getKerning(int i, int j)
    {
        return 0;
    }

    public String getPostscriptFontName()
    {
        return "";
    }

    protected int[] getRawCharBBox(int i, String s)
    {
        return null;
    }

    int getRawWidth(int i, String s)
    {
        return 0;
    }

    public boolean hasKernPairs()
    {
        return false;
    }

    public boolean setKerning(int i, int j, int k)
    {
        return false;
    }

    public void setPostscriptFontName(String s)
    {
    }

    void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException
    {
        if(writer != pdfwriter)
            throw new IllegalArgumentException("Type3 font used with the wrong PdfWriter");
        int i;
        for(i = 0; i < usedSlot.length && !usedSlot[i]; i++);
        if(i == usedSlot.length)
            throw new DocumentException("No glyphs defined for Type3 font");
        int j;
        for(j = usedSlot.length - 1; j >= i && !usedSlot[j]; j--);
        int ai[] = new int[(j - i) + 1];
        int ai1[] = new int[(j - i) + 1];
        int k = 0;
        int l = 0;
        for(int i1 = i; i1 <= j;)
        {
            if(usedSlot[i1])
            {
                ai1[k++] = i1;
                ai[l] = widths3.get(i1);
            }
            i1++;
            l++;
        }

        PdfArray pdfarray = new PdfArray();
        PdfDictionary pdfdictionary = new PdfDictionary();
        int j1 = -1;
        for(int k1 = 0; k1 < k; k1++)
        {
            int l1 = ai1[k1];
            if(l1 > j1)
            {
                j1 = l1;
                pdfarray.add(new PdfNumber(j1));
            }
            j1++;
            int i2 = ai1[k1];
            String s = GlyphList.unicodeToName(i2);
            if(s == null)
                s = "a" + i2;
            PdfName pdfname = new PdfName(s);
            pdfarray.add(pdfname);
            Type3Glyph type3glyph = (Type3Glyph)char2glyph.get(new Integer(i2));
            PdfStream pdfstream = new PdfStream(type3glyph.toPdf(null));
            pdfstream.flateCompress(compressionLevel);
            PdfIndirectReference pdfindirectreference1 = pdfwriter.addToBody(pdfstream).getIndirectReference();
            pdfdictionary.put(pdfname, pdfindirectreference1);
        }

        PdfDictionary pdfdictionary1 = new PdfDictionary(PdfName.FONT);
        pdfdictionary1.put(PdfName.SUBTYPE, PdfName.TYPE3);
        if(colorized)
            pdfdictionary1.put(PdfName.FONTBBOX, new PdfRectangle(0.0F, 0.0F, 0.0F, 0.0F));
        else
            pdfdictionary1.put(PdfName.FONTBBOX, new PdfRectangle(llx, lly, urx, ury));
        pdfdictionary1.put(PdfName.FONTMATRIX, new PdfArray(new float[] {
            0.001F, 0.0F, 0.0F, 0.001F, 0.0F, 0.0F
        }));
        pdfdictionary1.put(PdfName.CHARPROCS, pdfwriter.addToBody(pdfdictionary).getIndirectReference());
        PdfDictionary pdfdictionary2 = new PdfDictionary();
        pdfdictionary2.put(PdfName.DIFFERENCES, pdfarray);
        pdfdictionary1.put(PdfName.ENCODING, pdfwriter.addToBody(pdfdictionary2).getIndirectReference());
        pdfdictionary1.put(PdfName.FIRSTCHAR, new PdfNumber(i));
        pdfdictionary1.put(PdfName.LASTCHAR, new PdfNumber(j));
        pdfdictionary1.put(PdfName.WIDTHS, pdfwriter.addToBody(new PdfArray(ai)).getIndirectReference());
        if(pageResources.hasResources())
            pdfdictionary1.put(PdfName.RESOURCES, pdfwriter.addToBody(pageResources.getResources()).getIndirectReference());
        pdfwriter.addToBody(pdfdictionary1, pdfindirectreference);
    }

    public PdfStream getFullFontStream()
    {
        return null;
    }

    byte[] convertToBytes(String s)
    {
        char ac[] = s.toCharArray();
        byte abyte0[] = new byte[ac.length];
        int i = 0;
        for(int j = 0; j < ac.length; j++)
        {
            char c = ac[j];
            if(charExists(c))
                abyte0[i++] = (byte)c;
        }

        if(abyte0.length == i)
        {
            return abyte0;
        } else
        {
            byte abyte1[] = new byte[i];
            System.arraycopy(abyte0, 0, abyte1, 0, i);
            return abyte1;
        }
    }

    byte[] convertToBytes(int i)
    {
        if(charExists(i))
            return (new byte[] {
                (byte)i
            });
        else
            return new byte[0];
    }

    public int getWidth(int i)
    {
        if(!widths3.containsKey(i))
            throw new IllegalArgumentException("The char " + i + " is not defined in a Type3 font");
        else
            return widths3.get(i);
    }

    public int getWidth(String s)
    {
        char ac[] = s.toCharArray();
        int i = 0;
        for(int j = 0; j < ac.length; j++)
            i += getWidth(ac[j]);

        return i;
    }

    public int[] getCharBBox(int i)
    {
        return null;
    }

    public boolean charExists(int i)
    {
        if(i > 0 && i < 256)
            return usedSlot[i];
        else
            return false;
    }

    public boolean setCharAdvance(int i, int j)
    {
        return false;
    }

    private boolean usedSlot[];
    private IntHashtable widths3;
    private HashMap char2glyph;
    private PdfWriter writer;
    private float llx;
    private float lly;
    private float urx;
    private float ury;
    private PageResources pageResources;
    private boolean colorized;
}
