// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.fonts.FontsResourceAnchor;
import java.io.*;
import java.util.HashMap;
import java.util.StringTokenizer;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, RandomAccessFileOrArray, PdfDictionary, PdfNumber, 
//            PdfRectangle, PdfName, PdfArray, Pfm2afm, 
//            PdfEncodings, GlyphList, PdfWriter, PdfIndirectObject, 
//            PdfStream, PdfIndirectReference

class Type1Font extends BaseFont
{

    Type1Font(String s, String s1, boolean flag, byte abyte0[], byte abyte1[], boolean flag1)
        throws DocumentException, IOException
    {
        Weight = "";
        ItalicAngle = 0.0F;
        IsFixedPitch = false;
        llx = -50;
        lly = -200;
        urx = 1000;
        ury = 900;
        UnderlinePosition = -100;
        UnderlineThickness = 50;
        EncodingScheme = "FontSpecific";
        CapHeight = 700;
        XHeight = 480;
        Ascender = 800;
        Descender = -200;
        StdVW = 80;
        CharMetrics = new HashMap();
        KernPairs = new HashMap();
        builtinFont = false;
        if(flag && abyte0 != null && abyte1 == null)
            throw new DocumentException("Two byte arrays are needed if the Type1 font is embedded.");
        if(flag && abyte0 != null)
            pfb = abyte1;
        encoding = s1;
        embedded = flag;
        fileName = s;
        fontType = 0;
        RandomAccessFileOrArray randomaccessfileorarray = null;
        InputStream inputstream = null;
        if(BuiltinFonts14.containsKey(s))
        {
            embedded = false;
            builtinFont = true;
            byte abyte2[] = new byte[1024];
            try
            {
                if(resourceAnchor == null)
                    resourceAnchor = new FontsResourceAnchor();
                inputstream = getResourceStream("com/lowagie/text/pdf/fonts/" + s + ".afm", resourceAnchor.getClass().getClassLoader());
                if(inputstream == null)
                {
                    String s2 = s + " not found as resource. (The *.afm files must exist as resources in the package com.lowagie.text.pdf.fonts)";
                    System.err.println(s2);
                    throw new DocumentException(s2);
                }
                ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();
                do
                {
                    int i = inputstream.read(abyte2);
                    if(i < 0)
                        break;
                    bytearrayoutputstream1.write(abyte2, 0, i);
                } while(true);
                abyte2 = bytearrayoutputstream1.toByteArray();
            }
            finally
            {
                if(inputstream != null)
                    try
                    {
                        inputstream.close();
                    }
                    catch(Exception exception1) { }
            }
            try
            {
                randomaccessfileorarray = new RandomAccessFileOrArray(abyte2);
                process(randomaccessfileorarray);
            }
            finally
            {
                if(randomaccessfileorarray != null)
                    try
                    {
                        randomaccessfileorarray.close();
                    }
                    catch(Exception exception3) { }
            }
        } else
        if(s.toLowerCase().endsWith(".afm"))
            try
            {
                if(abyte0 == null)
                    randomaccessfileorarray = new RandomAccessFileOrArray(s, flag1, Document.plainRandomAccess);
                else
                    randomaccessfileorarray = new RandomAccessFileOrArray(abyte0);
                process(randomaccessfileorarray);
            }
            finally
            {
                if(randomaccessfileorarray != null)
                    try
                    {
                        randomaccessfileorarray.close();
                    }
                    catch(Exception exception5) { }
            }
        else
        if(s.toLowerCase().endsWith(".pfm"))
            try
            {
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                if(abyte0 == null)
                    randomaccessfileorarray = new RandomAccessFileOrArray(s, flag1, Document.plainRandomAccess);
                else
                    randomaccessfileorarray = new RandomAccessFileOrArray(abyte0);
                Pfm2afm.convert(randomaccessfileorarray, bytearrayoutputstream);
                randomaccessfileorarray.close();
                randomaccessfileorarray = new RandomAccessFileOrArray(bytearrayoutputstream.toByteArray());
                process(randomaccessfileorarray);
            }
            finally
            {
                if(randomaccessfileorarray != null)
                    try
                    {
                        randomaccessfileorarray.close();
                    }
                    catch(Exception exception7) { }
            }
        else
            throw new DocumentException(s + " is not an AFM or PFM font file.");
        EncodingScheme = EncodingScheme.trim();
        if(EncodingScheme.equals("AdobeStandardEncoding") || EncodingScheme.equals("StandardEncoding"))
            fontSpecific = false;
        if(!encoding.startsWith("#"))
            PdfEncodings.convertToBytes(" ", s1);
        createEncoding();
    }

    int getRawWidth(int i, String s)
    {
        Object aobj[];
        if(s == null)
        {
            aobj = (Object[])CharMetrics.get(new Integer(i));
        } else
        {
            if(s.equals(".notdef"))
                return 0;
            aobj = (Object[])CharMetrics.get(s);
        }
        if(aobj != null)
            return ((Integer)aobj[1]).intValue();
        else
            return 0;
    }

    public int getKerning(int i, int j)
    {
        String s = GlyphList.unicodeToName(i);
        if(s == null)
            return 0;
        String s1 = GlyphList.unicodeToName(j);
        if(s1 == null)
            return 0;
        Object aobj[] = (Object[])KernPairs.get(s);
        if(aobj == null)
            return 0;
        for(int k = 0; k < aobj.length; k += 2)
            if(s1.equals(aobj[k]))
                return ((Integer)aobj[k + 1]).intValue();

        return 0;
    }

    public void process(RandomAccessFileOrArray randomaccessfileorarray)
        throws DocumentException, IOException
    {
        boolean flag;
label0:
        {
            flag = false;
            String s4;
label1:
            do
            {
                String s;
                while((s = randomaccessfileorarray.readLine()) != null) 
                {
                    StringTokenizer stringtokenizer = new StringTokenizer(s, " ,\n\r\t\f");
                    if(stringtokenizer.hasMoreTokens())
                    {
                        s4 = stringtokenizer.nextToken();
                        if(s4.equals("FontName"))
                            FontName = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("FullName"))
                            FullName = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("FamilyName"))
                            FamilyName = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("Weight"))
                            Weight = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("ItalicAngle"))
                            ItalicAngle = Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("IsFixedPitch"))
                            IsFixedPitch = stringtokenizer.nextToken().equals("true");
                        else
                        if(s4.equals("CharacterSet"))
                            CharacterSet = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("FontBBox"))
                        {
                            llx = (int)Float.parseFloat(stringtokenizer.nextToken());
                            lly = (int)Float.parseFloat(stringtokenizer.nextToken());
                            urx = (int)Float.parseFloat(stringtokenizer.nextToken());
                            ury = (int)Float.parseFloat(stringtokenizer.nextToken());
                        } else
                        if(s4.equals("UnderlinePosition"))
                            UnderlinePosition = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("UnderlineThickness"))
                            UnderlineThickness = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("EncodingScheme"))
                            EncodingScheme = stringtokenizer.nextToken("\377").substring(1);
                        else
                        if(s4.equals("CapHeight"))
                            CapHeight = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("XHeight"))
                            XHeight = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("Ascender"))
                            Ascender = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("Descender"))
                            Descender = (int)Float.parseFloat(stringtokenizer.nextToken());
                        else
                        if(s4.equals("StdHW"))
                        {
                            StdHW = (int)Float.parseFloat(stringtokenizer.nextToken());
                        } else
                        {
                            if(!s4.equals("StdVW"))
                                continue label1;
                            StdVW = (int)Float.parseFloat(stringtokenizer.nextToken());
                        }
                    }
                }
                break label0;
            } while(!s4.equals("StartCharMetrics"));
            flag = true;
        }
label2:
        {
            if(!flag)
                throw new DocumentException("Missing StartCharMetrics in " + fileName);
            do
            {
                String s1;
                if((s1 = randomaccessfileorarray.readLine()) == null)
                    break;
                StringTokenizer stringtokenizer1 = new StringTokenizer(s1);
                if(!stringtokenizer1.hasMoreTokens())
                    continue;
                String s5 = stringtokenizer1.nextToken();
                if(s5.equals("EndCharMetrics"))
                {
                    flag = false;
                    break;
                }
                Integer integer = new Integer(-1);
                Integer integer1 = new Integer(250);
                String s11 = "";
                int ai[] = null;
                stringtokenizer1 = new StringTokenizer(s1, ";");
                do
                {
                    if(!stringtokenizer1.hasMoreTokens())
                        break;
                    StringTokenizer stringtokenizer4 = new StringTokenizer(stringtokenizer1.nextToken());
                    if(stringtokenizer4.hasMoreTokens())
                    {
                        String s6 = stringtokenizer4.nextToken();
                        if(s6.equals("C"))
                            integer = Integer.valueOf(stringtokenizer4.nextToken());
                        else
                        if(s6.equals("WX"))
                            integer1 = new Integer((int)Float.parseFloat(stringtokenizer4.nextToken()));
                        else
                        if(s6.equals("N"))
                            s11 = stringtokenizer4.nextToken();
                        else
                        if(s6.equals("B"))
                            ai = (new int[] {
                                Integer.parseInt(stringtokenizer4.nextToken()), Integer.parseInt(stringtokenizer4.nextToken()), Integer.parseInt(stringtokenizer4.nextToken()), Integer.parseInt(stringtokenizer4.nextToken())
                            });
                    }
                } while(true);
                Object aobj2[] = {
                    integer, integer1, s11, ai
                };
                if(integer.intValue() >= 0)
                    CharMetrics.put(integer, ((Object) (aobj2)));
                CharMetrics.put(s11, ((Object) (aobj2)));
            } while(true);
            if(flag)
                throw new DocumentException("Missing EndCharMetrics in " + fileName);
            if(!CharMetrics.containsKey("nonbreakingspace"))
            {
                Object aobj[] = (Object[])CharMetrics.get("space");
                if(aobj != null)
                    CharMetrics.put("nonbreakingspace", ((Object) (aobj)));
            }
            do
            {
                String s2;
                if((s2 = randomaccessfileorarray.readLine()) == null)
                    break;
                StringTokenizer stringtokenizer2 = new StringTokenizer(s2);
                if(!stringtokenizer2.hasMoreTokens())
                    continue;
                String s7 = stringtokenizer2.nextToken();
                if(s7.equals("EndFontMetrics"))
                    return;
                if(!s7.equals("StartKernPairs"))
                    continue;
                flag = true;
                break;
            } while(true);
            if(!flag)
                throw new DocumentException("Missing EndFontMetrics in " + fileName);
            String s8;
label3:
            do
            {
                String s3;
                while((s3 = randomaccessfileorarray.readLine()) != null) 
                {
                    StringTokenizer stringtokenizer3 = new StringTokenizer(s3);
                    if(stringtokenizer3.hasMoreTokens())
                    {
                        s8 = stringtokenizer3.nextToken();
                        if(!s8.equals("KPX"))
                            continue label3;
                        String s9 = stringtokenizer3.nextToken();
                        String s10 = stringtokenizer3.nextToken();
                        Integer integer2 = new Integer((int)Float.parseFloat(stringtokenizer3.nextToken()));
                        Object aobj1[] = (Object[])KernPairs.get(s9);
                        if(aobj1 == null)
                        {
                            KernPairs.put(s9, ((Object) (new Object[] {
                                s10, integer2
                            })));
                        } else
                        {
                            int i = aobj1.length;
                            Object aobj3[] = new Object[i + 2];
                            System.arraycopy(((Object) (aobj1)), 0, ((Object) (aobj3)), 0, i);
                            aobj3[i] = s10;
                            aobj3[i + 1] = integer2;
                            KernPairs.put(s9, ((Object) (aobj3)));
                        }
                    }
                }
                break label2;
            } while(!s8.equals("EndKernPairs"));
            flag = false;
        }
        if(flag)
        {
            throw new DocumentException("Missing EndKernPairs in " + fileName);
        } else
        {
            randomaccessfileorarray.close();
            return;
        }
    }

    public PdfStream getFullFontStream()
        throws DocumentException
    {
        if(builtinFont || !embedded)
            return null;
        RandomAccessFileOrArray randomaccessfileorarray = null;
        try
        {
            BaseFont.StreamFont streamfont;
            try
            {
                String s = fileName.substring(0, fileName.length() - 3) + "pfb";
                if(pfb == null)
                    randomaccessfileorarray = new RandomAccessFileOrArray(s, true, Document.plainRandomAccess);
                else
                    randomaccessfileorarray = new RandomAccessFileOrArray(pfb);
                int i = randomaccessfileorarray.length();
                byte abyte0[] = new byte[i - 18];
                int ai[] = new int[3];
                int j = 0;
                for(int k = 0; k < 3; k++)
                {
                    if(randomaccessfileorarray.read() != 128)
                        throw new DocumentException("Start marker missing in " + s);
                    if(randomaccessfileorarray.read() != PFB_TYPES[k])
                        throw new DocumentException("Incorrect segment type in " + s);
                    int l = randomaccessfileorarray.read();
                    l += randomaccessfileorarray.read() << 8;
                    l += randomaccessfileorarray.read() << 16;
                    l += randomaccessfileorarray.read() << 24;
                    ai[k] = l;
                    int i1;
                    for(; l != 0; l -= i1)
                    {
                        i1 = randomaccessfileorarray.read(abyte0, j, l);
                        if(i1 < 0)
                            throw new DocumentException("Premature end in " + s);
                        j += i1;
                    }

                }

                streamfont = new BaseFont.StreamFont(abyte0, ai, compressionLevel);
            }
            catch(Exception exception)
            {
                throw new DocumentException(exception);
            }
            return streamfont;
        }
        finally
        {
            if(randomaccessfileorarray != null)
                try
                {
                    randomaccessfileorarray.close();
                }
                catch(Exception exception2) { }
        }
    }

    private PdfDictionary getFontDescriptor(PdfIndirectReference pdfindirectreference)
    {
        if(builtinFont)
            return null;
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONTDESCRIPTOR);
        pdfdictionary.put(PdfName.ASCENT, new PdfNumber(Ascender));
        pdfdictionary.put(PdfName.CAPHEIGHT, new PdfNumber(CapHeight));
        pdfdictionary.put(PdfName.DESCENT, new PdfNumber(Descender));
        pdfdictionary.put(PdfName.FONTBBOX, new PdfRectangle(llx, lly, urx, ury));
        pdfdictionary.put(PdfName.FONTNAME, new PdfName(FontName));
        pdfdictionary.put(PdfName.ITALICANGLE, new PdfNumber(ItalicAngle));
        pdfdictionary.put(PdfName.STEMV, new PdfNumber(StdVW));
        if(pdfindirectreference != null)
            pdfdictionary.put(PdfName.FONTFILE, pdfindirectreference);
        int i = 0;
        if(IsFixedPitch)
            i |= 1;
        i |= fontSpecific ? 4 : 32;
        if(ItalicAngle < 0.0F)
            i |= 0x40;
        if(FontName.indexOf("Caps") >= 0 || FontName.endsWith("SC"))
            i |= 0x20000;
        if(Weight.equals("Bold"))
            i |= 0x40000;
        pdfdictionary.put(PdfName.FLAGS, new PdfNumber(i));
        return pdfdictionary;
    }

    private PdfDictionary getFontBaseType(PdfIndirectReference pdfindirectreference, int i, int j, byte abyte0[])
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        pdfdictionary.put(PdfName.SUBTYPE, PdfName.TYPE1);
        pdfdictionary.put(PdfName.BASEFONT, new PdfName(FontName));
        boolean flag = encoding.equals("Cp1252") || encoding.equals("MacRoman");
        if(!fontSpecific || specialMap != null)
        {
            int k = i;
            do
            {
                if(k > j)
                    break;
                if(!differences[k].equals(".notdef"))
                {
                    i = k;
                    break;
                }
                k++;
            } while(true);
            if(flag)
            {
                pdfdictionary.put(PdfName.ENCODING, encoding.equals("Cp1252") ? ((PdfObject) (PdfName.WIN_ANSI_ENCODING)) : ((PdfObject) (PdfName.MAC_ROMAN_ENCODING)));
            } else
            {
                PdfDictionary pdfdictionary1 = new PdfDictionary(PdfName.ENCODING);
                PdfArray pdfarray1 = new PdfArray();
                boolean flag1 = true;
                for(int i1 = i; i1 <= j; i1++)
                    if(abyte0[i1] != 0)
                    {
                        if(flag1)
                        {
                            pdfarray1.add(new PdfNumber(i1));
                            flag1 = false;
                        }
                        pdfarray1.add(new PdfName(differences[i1]));
                    } else
                    {
                        flag1 = true;
                    }

                pdfdictionary1.put(PdfName.DIFFERENCES, pdfarray1);
                pdfdictionary.put(PdfName.ENCODING, pdfdictionary1);
            }
        }
        if(specialMap != null || forceWidthsOutput || !builtinFont || !fontSpecific && !flag)
        {
            pdfdictionary.put(PdfName.FIRSTCHAR, new PdfNumber(i));
            pdfdictionary.put(PdfName.LASTCHAR, new PdfNumber(j));
            PdfArray pdfarray = new PdfArray();
            for(int l = i; l <= j; l++)
                if(abyte0[l] == 0)
                    pdfarray.add(new PdfNumber(0));
                else
                    pdfarray.add(new PdfNumber(widths[l]));

            pdfdictionary.put(PdfName.WIDTHS, pdfarray);
        }
        if(!builtinFont && pdfindirectreference != null)
            pdfdictionary.put(PdfName.FONTDESCRIPTOR, pdfindirectreference);
        return pdfdictionary;
    }

    void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException
    {
        int i = ((Integer)aobj[0]).intValue();
        int j = ((Integer)aobj[1]).intValue();
        byte abyte0[] = (byte[])aobj[2];
        boolean flag = ((Boolean)aobj[3]).booleanValue() && subset;
        if(!flag)
        {
            i = 0;
            j = abyte0.length - 1;
            for(int k = 0; k < abyte0.length; k++)
                abyte0[k] = 1;

        }
        PdfIndirectReference pdfindirectreference1 = null;
        Object obj = null;
        Object obj1 = null;
        obj = getFullFontStream();
        if(obj != null)
        {
            PdfIndirectObject pdfindirectobject = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        }
        obj = getFontDescriptor(pdfindirectreference1);
        if(obj != null)
        {
            PdfIndirectObject pdfindirectobject1 = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference1 = pdfindirectobject1.getIndirectReference();
        }
        obj = getFontBaseType(pdfindirectreference1, i, j, abyte0);
        pdfwriter.addToBody(((PdfObject) (obj)), pdfindirectreference);
    }

    public float getFontDescriptor(int i, float f)
    {
        switch(i)
        {
        case 1: // '\001'
        case 9: // '\t'
            return ((float)Ascender * f) / 1000F;

        case 2: // '\002'
            return ((float)CapHeight * f) / 1000F;

        case 3: // '\003'
        case 10: // '\n'
            return ((float)Descender * f) / 1000F;

        case 4: // '\004'
            return ItalicAngle;

        case 5: // '\005'
            return ((float)llx * f) / 1000F;

        case 6: // '\006'
            return ((float)lly * f) / 1000F;

        case 7: // '\007'
            return ((float)urx * f) / 1000F;

        case 8: // '\b'
            return ((float)ury * f) / 1000F;

        case 11: // '\013'
            return 0.0F;

        case 12: // '\f'
            return ((float)(urx - llx) * f) / 1000F;

        case 13: // '\r'
            return ((float)UnderlinePosition * f) / 1000F;

        case 14: // '\016'
            return ((float)UnderlineThickness * f) / 1000F;
        }
        return 0.0F;
    }

    public String getPostscriptFontName()
    {
        return FontName;
    }

    public String[][] getFullFontName()
    {
        return (new String[][] {
            new String[] {
                "", "", "", FullName
            }
        });
    }

    public String[][] getAllNameEntries()
    {
        return (new String[][] {
            new String[] {
                "4", "", "", "", FullName
            }
        });
    }

    public String[][] getFamilyFontName()
    {
        return (new String[][] {
            new String[] {
                "", "", "", FamilyName
            }
        });
    }

    public boolean hasKernPairs()
    {
        return !KernPairs.isEmpty();
    }

    public void setPostscriptFontName(String s)
    {
        FontName = s;
    }

    public boolean setKerning(int i, int j, int k)
    {
        String s = GlyphList.unicodeToName(i);
        if(s == null)
            return false;
        String s1 = GlyphList.unicodeToName(j);
        if(s1 == null)
            return false;
        Object aobj[] = (Object[])KernPairs.get(s);
        if(aobj == null)
        {
            aobj = (new Object[] {
                s1, new Integer(k)
            });
            KernPairs.put(s, ((Object) (aobj)));
            return true;
        }
        for(int l = 0; l < aobj.length; l += 2)
            if(s1.equals(aobj[l]))
            {
                aobj[l + 1] = new Integer(k);
                return true;
            }

        int i1 = aobj.length;
        Object aobj1[] = new Object[i1 + 2];
        System.arraycopy(((Object) (aobj)), 0, ((Object) (aobj1)), 0, i1);
        aobj1[i1] = s1;
        aobj1[i1 + 1] = new Integer(k);
        KernPairs.put(s, ((Object) (aobj1)));
        return true;
    }

    protected int[] getRawCharBBox(int i, String s)
    {
        Object aobj[];
        if(s == null)
        {
            aobj = (Object[])CharMetrics.get(new Integer(i));
        } else
        {
            if(s.equals(".notdef"))
                return null;
            aobj = (Object[])CharMetrics.get(s);
        }
        if(aobj != null)
            return (int[])aobj[3];
        else
            return null;
    }

    private static FontsResourceAnchor resourceAnchor;
    protected byte pfb[];
    private String FontName;
    private String FullName;
    private String FamilyName;
    private String Weight;
    private float ItalicAngle;
    private boolean IsFixedPitch;
    private String CharacterSet;
    private int llx;
    private int lly;
    private int urx;
    private int ury;
    private int UnderlinePosition;
    private int UnderlineThickness;
    private String EncodingScheme;
    private int CapHeight;
    private int XHeight;
    private int Ascender;
    private int Descender;
    private int StdHW;
    private int StdVW;
    private HashMap CharMetrics;
    private HashMap KernPairs;
    private String fileName;
    private boolean builtinFont;
    private static final int PFB_TYPES[] = {
        1, 2, 1
    };

}
