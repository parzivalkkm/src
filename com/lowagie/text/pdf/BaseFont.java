// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            Type1Font, TrueTypeFontUnicode, TrueTypeFont, CJKFont, 
//            DocumentFont, IntHashtable, EnumerateTTC, PdfDictionary, 
//            PdfName, PRIndirectReference, GlyphList, PdfEncodings, 
//            PdfReader, PdfObject, PdfWriter, PdfIndirectReference, 
//            PdfStream, PdfNumber

public abstract class BaseFont
{
    static class StreamFont extends PdfStream
    {

        public StreamFont(byte abyte0[], int ai[], int i)
            throws DocumentException
        {
            try
            {
                bytes = abyte0;
                put(PdfName.LENGTH, new PdfNumber(bytes.length));
                for(int j = 0; j < ai.length; j++)
                    put(new PdfName("Length" + (j + 1)), new PdfNumber(ai[j]));

                flateCompress(i);
            }
            catch(Exception exception)
            {
                throw new DocumentException(exception);
            }
        }

        public StreamFont(byte abyte0[], String s, int i)
            throws DocumentException
        {
            try
            {
                bytes = abyte0;
                put(PdfName.LENGTH, new PdfNumber(bytes.length));
                if(s != null)
                    put(PdfName.SUBTYPE, new PdfName(s));
                flateCompress(i);
            }
            catch(Exception exception)
            {
                throw new DocumentException(exception);
            }
        }
    }


    protected BaseFont()
    {
        widths = new int[256];
        differences = new String[256];
        unicodeDifferences = new char[256];
        charBBoxes = new int[256][];
        compressionLevel = -1;
        fontSpecific = true;
        forceWidthsOutput = false;
        directTextToByte = false;
        subset = true;
        fastWinansi = false;
    }

    public static BaseFont createFont()
        throws DocumentException, IOException
    {
        return createFont("Helvetica", "Cp1252", false);
    }

    public static BaseFont createFont(String s, String s1, boolean flag)
        throws DocumentException, IOException
    {
        return createFont(s, s1, flag, true, null, null, false);
    }

    public static BaseFont createFont(String s, String s1, boolean flag, boolean flag1)
        throws DocumentException, IOException
    {
        return createFont(s, s1, flag, true, null, null, flag1);
    }

    public static BaseFont createFont(String s, String s1, boolean flag, boolean flag1, byte abyte0[], byte abyte1[])
        throws DocumentException, IOException
    {
        return createFont(s, s1, flag, flag1, abyte0, abyte1, false);
    }

    public static BaseFont createFont(String s, String s1, boolean flag, boolean flag1, byte abyte0[], byte abyte1[], boolean flag2)
        throws DocumentException, IOException
    {
        return createFont(s, s1, flag, flag1, abyte0, abyte1, false, false);
    }

    public static BaseFont createFont(String s, String s1, boolean flag, boolean flag1, byte abyte0[], byte abyte1[], boolean flag2, boolean flag3)
        throws DocumentException, IOException
    {
        Object obj1;
        String s3;
        String s2 = getBaseName(s);
        s1 = normalizeEncoding(s1);
        boolean flag4 = BuiltinFonts14.containsKey(s);
        boolean flag5 = flag4 ? false : CJKFont.isCJKFont(s2, s1);
        if(flag4 || flag5)
            flag = false;
        else
        if(s1.equals("Identity-H") || s1.equals("Identity-V"))
            flag = true;
        Object obj = null;
        obj1 = null;
        s3 = s + "\n" + s1 + "\n" + flag;
        if(flag1)
        {
            BaseFont basefont;
            synchronized(fontCache)
            {
                basefont = (BaseFont)fontCache.get(s3);
            }
            if(basefont != null)
                return basefont;
        }
        if(flag4 || s.toLowerCase().endsWith(".afm") || s.toLowerCase().endsWith(".pfm"))
        {
            obj1 = new Type1Font(s, s1, flag, abyte0, abyte1, flag3);
            obj1.fastWinansi = s1.equals("Cp1252");
        } else
        if(s2.toLowerCase().endsWith(".ttf") || s2.toLowerCase().endsWith(".otf") || s2.toLowerCase().indexOf(".ttc,") > 0)
        {
            if(s1.equals("Identity-H") || s1.equals("Identity-V"))
            {
                obj1 = new TrueTypeFontUnicode(s, s1, flag, abyte0, flag3);
            } else
            {
                obj1 = new TrueTypeFont(s, s1, flag, abyte0, false, flag3);
                obj1.fastWinansi = s1.equals("Cp1252");
            }
        } else
        if(flag5)
            obj1 = new CJKFont(s, s1, flag);
        else
        if(flag2)
            return null;
        else
            throw new DocumentException("Font '" + s + "' with '" + s1 + "' is not recognized.");
        if(!flag1)
            break MISSING_BLOCK_LABEL_454;
        HashMap hashmap1 = fontCache;
        JVM INSTR monitorenter ;
        BaseFont basefont1 = (BaseFont)fontCache.get(s3);
        if(basefont1 != null)
            return basefont1;
        fontCache.put(s3, obj1);
        hashmap1;
        JVM INSTR monitorexit ;
        break MISSING_BLOCK_LABEL_454;
        Exception exception1;
        exception1;
        throw exception1;
        return ((BaseFont) (obj1));
    }

    public static BaseFont createFont(PRIndirectReference prindirectreference)
    {
        return new DocumentFont(prindirectreference);
    }

    protected static String getBaseName(String s)
    {
        if(s.endsWith(",Bold"))
            return s.substring(0, s.length() - 5);
        if(s.endsWith(",Italic"))
            return s.substring(0, s.length() - 7);
        if(s.endsWith(",BoldItalic"))
            return s.substring(0, s.length() - 11);
        else
            return s;
    }

    protected static String normalizeEncoding(String s)
    {
        if(s.equals("winansi") || s.equals(""))
            return "Cp1252";
        if(s.equals("macroman"))
            return "MacRoman";
        else
            return s;
    }

    protected void createEncoding()
    {
        if(encoding.startsWith("#"))
        {
            specialMap = new IntHashtable();
            StringTokenizer stringtokenizer = new StringTokenizer(encoding.substring(1), " ,\t\n\r\f");
            if(stringtokenizer.nextToken().equals("full"))
            {
                while(stringtokenizer.hasMoreTokens()) 
                {
                    String s1 = stringtokenizer.nextToken();
                    String s3 = stringtokenizer.nextToken();
                    char c1 = (char)Integer.parseInt(stringtokenizer.nextToken(), 16);
                    int i1;
                    if(s1.startsWith("'"))
                        i1 = s1.charAt(1);
                    else
                        i1 = Integer.parseInt(s1);
                    i1 %= 256;
                    specialMap.put(c1, i1);
                    differences[i1] = s3;
                    unicodeDifferences[i1] = c1;
                    widths[i1] = getRawWidth(c1, s3);
                    charBBoxes[i1] = getRawCharBBox(c1, s3);
                }
            } else
            {
                int j = 0;
                if(stringtokenizer.hasMoreTokens())
                    j = Integer.parseInt(stringtokenizer.nextToken());
                do
                {
                    if(!stringtokenizer.hasMoreTokens() || j >= 256)
                        break;
                    String s4 = stringtokenizer.nextToken();
                    int l = Integer.parseInt(s4, 16) % 0x10000;
                    String s5 = GlyphList.unicodeToName(l);
                    if(s5 != null)
                    {
                        specialMap.put(l, j);
                        differences[j] = s5;
                        unicodeDifferences[j] = (char)l;
                        widths[j] = getRawWidth(l, s5);
                        charBBoxes[j] = getRawCharBBox(l, s5);
                        j++;
                    }
                } while(true);
            }
            for(int k = 0; k < 256; k++)
                if(differences[k] == null)
                    differences[k] = ".notdef";

        } else
        if(fontSpecific)
        {
            for(int i = 0; i < 256; i++)
            {
                widths[i] = getRawWidth(i, null);
                charBBoxes[i] = getRawCharBBox(i, null);
            }

        } else
        {
            byte abyte0[] = new byte[1];
            for(int j1 = 0; j1 < 256; j1++)
            {
                abyte0[0] = (byte)j1;
                String s = PdfEncodings.convertToString(abyte0, encoding);
                char c;
                if(s.length() > 0)
                    c = s.charAt(0);
                else
                    c = '?';
                String s2 = GlyphList.unicodeToName(c);
                if(s2 == null)
                    s2 = ".notdef";
                differences[j1] = s2;
                unicodeDifferences[j1] = c;
                widths[j1] = getRawWidth(c, s2);
                charBBoxes[j1] = getRawCharBBox(c, s2);
            }

        }
    }

    abstract int getRawWidth(int i, String s);

    public abstract int getKerning(int i, int j);

    public abstract boolean setKerning(int i, int j, int k);

    public int getWidth(int i)
    {
        if(fastWinansi)
            if(i < 128 || i >= 160 && i <= 255)
                return widths[i];
            else
                return widths[PdfEncodings.winansi.get(i)];
        int j = 0;
        byte abyte0[] = convertToBytes((char)i);
        for(int k = 0; k < abyte0.length; k++)
            j += widths[0xff & abyte0[k]];

        return j;
    }

    public int getWidth(String s)
    {
        int i = 0;
        if(fastWinansi)
        {
            int j = s.length();
            for(int k = 0; k < j; k++)
            {
                char c = s.charAt(k);
                if(c < '\200' || c >= '\240' && c <= '\377')
                    i += widths[c];
                else
                    i += widths[PdfEncodings.winansi.get(c)];
            }

            return i;
        }
        byte abyte0[] = convertToBytes(s);
        for(int l = 0; l < abyte0.length; l++)
            i += widths[0xff & abyte0[l]];

        return i;
    }

    public int getDescent(String s)
    {
        int i = 0;
        char ac[] = s.toCharArray();
        for(int j = 0; j < ac.length; j++)
        {
            int ai[] = getCharBBox(ac[j]);
            if(ai != null && ai[1] < i)
                i = ai[1];
        }

        return i;
    }

    public int getAscent(String s)
    {
        int i = 0;
        char ac[] = s.toCharArray();
        for(int j = 0; j < ac.length; j++)
        {
            int ai[] = getCharBBox(ac[j]);
            if(ai != null && ai[3] > i)
                i = ai[3];
        }

        return i;
    }

    public float getDescentPoint(String s, float f)
    {
        return (float)getDescent(s) * 0.001F * f;
    }

    public float getAscentPoint(String s, float f)
    {
        return (float)getAscent(s) * 0.001F * f;
    }

    public float getWidthPointKerned(String s, float f)
    {
        float f1 = (float)getWidth(s) * 0.001F * f;
        if(!hasKernPairs())
            return f1;
        int i = s.length() - 1;
        int j = 0;
        char ac[] = s.toCharArray();
        for(int k = 0; k < i; k++)
            j += getKerning(ac[k], ac[k + 1]);

        return f1 + (float)j * 0.001F * f;
    }

    public float getWidthPoint(String s, float f)
    {
        return (float)getWidth(s) * 0.001F * f;
    }

    public float getWidthPoint(int i, float f)
    {
        return (float)getWidth(i) * 0.001F * f;
    }

    byte[] convertToBytes(String s)
    {
        if(directTextToByte)
            return PdfEncodings.convertToBytes(s, null);
        if(specialMap != null)
        {
            byte abyte0[] = new byte[s.length()];
            int i = 0;
            int j = s.length();
            for(int k = 0; k < j; k++)
            {
                char c = s.charAt(k);
                if(specialMap.containsKey(c))
                    abyte0[i++] = (byte)specialMap.get(c);
            }

            if(i < j)
            {
                byte abyte1[] = new byte[i];
                System.arraycopy(abyte0, 0, abyte1, 0, i);
                return abyte1;
            } else
            {
                return abyte0;
            }
        } else
        {
            return PdfEncodings.convertToBytes(s, encoding);
        }
    }

    byte[] convertToBytes(int i)
    {
        if(directTextToByte)
            return PdfEncodings.convertToBytes((char)i, null);
        if(specialMap != null)
        {
            if(specialMap.containsKey(i))
                return (new byte[] {
                    (byte)specialMap.get(i)
                });
            else
                return new byte[0];
        } else
        {
            return PdfEncodings.convertToBytes((char)i, encoding);
        }
    }

    abstract void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException;

    abstract PdfStream getFullFontStream()
        throws IOException, DocumentException;

    public String getEncoding()
    {
        return encoding;
    }

    public abstract float getFontDescriptor(int i, float f);

    public int getFontType()
    {
        return fontType;
    }

    public boolean isEmbedded()
    {
        return embedded;
    }

    public boolean isFontSpecific()
    {
        return fontSpecific;
    }

    public static String createSubsetPrefix()
    {
        String s = "";
        for(int i = 0; i < 6; i++)
            s = s + (char)(int)(Math.random() * 26D + 65D);

        return s + "+";
    }

    char getUnicodeDifferences(int i)
    {
        return unicodeDifferences[i];
    }

    public abstract String getPostscriptFontName();

    public abstract void setPostscriptFontName(String s);

    public abstract String[][] getFullFontName();

    public abstract String[][] getAllNameEntries();

    public static String[][] getFullFontName(String s, String s1, byte abyte0[])
        throws DocumentException, IOException
    {
        String s2 = getBaseName(s);
        Object obj = null;
        if(s2.toLowerCase().endsWith(".ttf") || s2.toLowerCase().endsWith(".otf") || s2.toLowerCase().indexOf(".ttc,") > 0)
            obj = new TrueTypeFont(s, "Cp1252", false, abyte0, true, false);
        else
            obj = createFont(s, s1, false, false, abyte0, null);
        return ((BaseFont) (obj)).getFullFontName();
    }

    public static Object[] getAllFontNames(String s, String s1, byte abyte0[])
        throws DocumentException, IOException
    {
        String s2 = getBaseName(s);
        Object obj = null;
        if(s2.toLowerCase().endsWith(".ttf") || s2.toLowerCase().endsWith(".otf") || s2.toLowerCase().indexOf(".ttc,") > 0)
            obj = new TrueTypeFont(s, "Cp1252", false, abyte0, true, false);
        else
            obj = createFont(s, s1, false, false, abyte0, null);
        return (new Object[] {
            ((BaseFont) (obj)).getPostscriptFontName(), ((BaseFont) (obj)).getFamilyFontName(), ((BaseFont) (obj)).getFullFontName()
        });
    }

    public static String[][] getAllNameEntries(String s, String s1, byte abyte0[])
        throws DocumentException, IOException
    {
        String s2 = getBaseName(s);
        Object obj = null;
        if(s2.toLowerCase().endsWith(".ttf") || s2.toLowerCase().endsWith(".otf") || s2.toLowerCase().indexOf(".ttc,") > 0)
            obj = new TrueTypeFont(s, "Cp1252", false, abyte0, true, false);
        else
            obj = createFont(s, s1, false, false, abyte0, null);
        return ((BaseFont) (obj)).getAllNameEntries();
    }

    public abstract String[][] getFamilyFontName();

    public String[] getCodePagesSupported()
    {
        return new String[0];
    }

    public static String[] enumerateTTCNames(String s)
        throws DocumentException, IOException
    {
        return (new EnumerateTTC(s)).getNames();
    }

    public static String[] enumerateTTCNames(byte abyte0[])
        throws DocumentException, IOException
    {
        return (new EnumerateTTC(abyte0)).getNames();
    }

    public int[] getWidths()
    {
        return widths;
    }

    public String[] getDifferences()
    {
        return differences;
    }

    public char[] getUnicodeDifferences()
    {
        return unicodeDifferences;
    }

    public boolean isForceWidthsOutput()
    {
        return forceWidthsOutput;
    }

    public void setForceWidthsOutput(boolean flag)
    {
        forceWidthsOutput = flag;
    }

    public boolean isDirectTextToByte()
    {
        return directTextToByte;
    }

    public void setDirectTextToByte(boolean flag)
    {
        directTextToByte = flag;
    }

    public boolean isSubset()
    {
        return subset;
    }

    public void setSubset(boolean flag)
    {
        subset = flag;
    }

    public static InputStream getResourceStream(String s)
    {
        return getResourceStream(s, null);
    }

    public static InputStream getResourceStream(String s, ClassLoader classloader)
    {
        if(s.startsWith("/"))
            s = s.substring(1);
        InputStream inputstream = null;
        if(classloader != null)
        {
            inputstream = classloader.getResourceAsStream(s);
            if(inputstream != null)
                return inputstream;
        }
        try
        {
            ClassLoader classloader1 = Thread.currentThread().getContextClassLoader();
            if(classloader1 != null)
                inputstream = classloader1.getResourceAsStream(s);
        }
        catch(Throwable throwable) { }
        if(inputstream == null)
            inputstream = (com.lowagie.text.pdf.BaseFont.class).getResourceAsStream("/" + s);
        if(inputstream == null)
            inputstream = ClassLoader.getSystemResourceAsStream(s);
        return inputstream;
    }

    public int getUnicodeEquivalent(int i)
    {
        return i;
    }

    public int getCidCode(int i)
    {
        return i;
    }

    public abstract boolean hasKernPairs();

    public boolean charExists(int i)
    {
        byte abyte0[] = convertToBytes(i);
        return abyte0.length > 0;
    }

    public boolean setCharAdvance(int i, int j)
    {
        byte abyte0[] = convertToBytes(i);
        if(abyte0.length == 0)
        {
            return false;
        } else
        {
            widths[0xff & abyte0[0]] = j;
            return true;
        }
    }

    private static void addFont(PRIndirectReference prindirectreference, IntHashtable inthashtable, ArrayList arraylist)
    {
        PdfObject pdfobject = PdfReader.getPdfObject(prindirectreference);
        if(pdfobject == null || !pdfobject.isDictionary())
            return;
        PdfDictionary pdfdictionary = (PdfDictionary)pdfobject;
        PdfName pdfname = pdfdictionary.getAsName(PdfName.SUBTYPE);
        if(!PdfName.TYPE1.equals(pdfname) && !PdfName.TRUETYPE.equals(pdfname))
        {
            return;
        } else
        {
            PdfName pdfname1 = pdfdictionary.getAsName(PdfName.BASEFONT);
            arraylist.add(((Object) (new Object[] {
                PdfName.decodeName(pdfname1.toString()), prindirectreference
            })));
            inthashtable.put(prindirectreference.getNumber(), 1);
            return;
        }
    }

    private static void recourseFonts(PdfDictionary pdfdictionary, IntHashtable inthashtable, ArrayList arraylist, int i)
    {
        if(++i > 50)
            return;
        PdfDictionary pdfdictionary1 = pdfdictionary.getAsDict(PdfName.RESOURCES);
        if(pdfdictionary1 == null)
            return;
        PdfDictionary pdfdictionary2 = pdfdictionary1.getAsDict(PdfName.FONT);
        if(pdfdictionary2 != null)
        {
            Iterator iterator = pdfdictionary2.getKeys().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                PdfObject pdfobject = pdfdictionary2.get((PdfName)iterator.next());
                if(pdfobject != null && pdfobject.isIndirect())
                {
                    int j = ((PRIndirectReference)pdfobject).getNumber();
                    if(!inthashtable.containsKey(j))
                        addFont((PRIndirectReference)pdfobject, inthashtable, arraylist);
                }
            } while(true);
        }
        PdfDictionary pdfdictionary3 = pdfdictionary1.getAsDict(PdfName.XOBJECT);
        if(pdfdictionary3 != null)
        {
            for(Iterator iterator1 = pdfdictionary3.getKeys().iterator(); iterator1.hasNext(); recourseFonts(pdfdictionary3.getAsDict((PdfName)iterator1.next()), inthashtable, arraylist, i));
        }
    }

    public static ArrayList getDocumentFonts(PdfReader pdfreader)
    {
        IntHashtable inthashtable = new IntHashtable();
        ArrayList arraylist = new ArrayList();
        int i = pdfreader.getNumberOfPages();
        for(int j = 1; j <= i; j++)
            recourseFonts(pdfreader.getPageN(j), inthashtable, arraylist, 1);

        return arraylist;
    }

    public static ArrayList getDocumentFonts(PdfReader pdfreader, int i)
    {
        IntHashtable inthashtable = new IntHashtable();
        ArrayList arraylist = new ArrayList();
        recourseFonts(pdfreader.getPageN(i), inthashtable, arraylist, 1);
        return arraylist;
    }

    public int[] getCharBBox(int i)
    {
        byte abyte0[] = convertToBytes(i);
        if(abyte0.length == 0)
            return null;
        else
            return charBBoxes[abyte0[0] & 0xff];
    }

    protected abstract int[] getRawCharBBox(int i, String s);

    public void correctArabicAdvance()
    {
        for(char c = '\u064B'; c <= '\u0658'; c++)
            setCharAdvance(c, 0);

        setCharAdvance(1648, 0);
        for(char c1 = '\u06D6'; c1 <= '\u06DC'; c1++)
            setCharAdvance(c1, 0);

        for(char c2 = '\u06DF'; c2 <= '\u06E4'; c2++)
            setCharAdvance(c2, 0);

        for(char c3 = '\u06E7'; c3 <= '\u06E8'; c3++)
            setCharAdvance(c3, 0);

        for(char c4 = '\u06EA'; c4 <= '\u06ED'; c4++)
            setCharAdvance(c4, 0);

    }

    public void addSubsetRange(int ai[])
    {
        if(subsetRanges == null)
            subsetRanges = new ArrayList();
        subsetRanges.add(ai);
    }

    public int getCompressionLevel()
    {
        return compressionLevel;
    }

    public void setCompressionLevel(int i)
    {
        if(i < 0 || i > 9)
            compressionLevel = -1;
        else
            compressionLevel = i;
    }

    public static final String COURIER = "Courier";
    public static final String COURIER_BOLD = "Courier-Bold";
    public static final String COURIER_OBLIQUE = "Courier-Oblique";
    public static final String COURIER_BOLDOBLIQUE = "Courier-BoldOblique";
    public static final String HELVETICA = "Helvetica";
    public static final String HELVETICA_BOLD = "Helvetica-Bold";
    public static final String HELVETICA_OBLIQUE = "Helvetica-Oblique";
    public static final String HELVETICA_BOLDOBLIQUE = "Helvetica-BoldOblique";
    public static final String SYMBOL = "Symbol";
    public static final String TIMES_ROMAN = "Times-Roman";
    public static final String TIMES_BOLD = "Times-Bold";
    public static final String TIMES_ITALIC = "Times-Italic";
    public static final String TIMES_BOLDITALIC = "Times-BoldItalic";
    public static final String ZAPFDINGBATS = "ZapfDingbats";
    public static final int ASCENT = 1;
    public static final int CAPHEIGHT = 2;
    public static final int DESCENT = 3;
    public static final int ITALICANGLE = 4;
    public static final int BBOXLLX = 5;
    public static final int BBOXLLY = 6;
    public static final int BBOXURX = 7;
    public static final int BBOXURY = 8;
    public static final int AWT_ASCENT = 9;
    public static final int AWT_DESCENT = 10;
    public static final int AWT_LEADING = 11;
    public static final int AWT_MAXADVANCE = 12;
    public static final int UNDERLINE_POSITION = 13;
    public static final int UNDERLINE_THICKNESS = 14;
    public static final int STRIKETHROUGH_POSITION = 15;
    public static final int STRIKETHROUGH_THICKNESS = 16;
    public static final int SUBSCRIPT_SIZE = 17;
    public static final int SUBSCRIPT_OFFSET = 18;
    public static final int SUPERSCRIPT_SIZE = 19;
    public static final int SUPERSCRIPT_OFFSET = 20;
    public static final int FONT_TYPE_T1 = 0;
    public static final int FONT_TYPE_TT = 1;
    public static final int FONT_TYPE_CJK = 2;
    public static final int FONT_TYPE_TTUNI = 3;
    public static final int FONT_TYPE_DOCUMENT = 4;
    public static final int FONT_TYPE_T3 = 5;
    public static final String IDENTITY_H = "Identity-H";
    public static final String IDENTITY_V = "Identity-V";
    public static final String CP1250 = "Cp1250";
    public static final String CP1252 = "Cp1252";
    public static final String CP1257 = "Cp1257";
    public static final String WINANSI = "Cp1252";
    public static final String MACROMAN = "MacRoman";
    public static final int CHAR_RANGE_LATIN[] = {
        0, 383, 8192, 8303, 8352, 8399, 64256, 64262
    };
    public static final int CHAR_RANGE_ARABIC[] = {
        0, 127, 1536, 1663, 8352, 8399, 64336, 64511, 65136, 65279
    };
    public static final int CHAR_RANGE_HEBREW[] = {
        0, 127, 1424, 1535, 8352, 8399, 64285, 64335
    };
    public static final int CHAR_RANGE_CYRILLIC[] = {
        0, 127, 1024, 1327, 8192, 8303, 8352, 8399
    };
    public static final boolean EMBEDDED = true;
    public static final boolean NOT_EMBEDDED = false;
    public static final boolean CACHED = true;
    public static final boolean NOT_CACHED = false;
    public static final String RESOURCE_PATH = "com/lowagie/text/pdf/fonts/";
    public static final char CID_NEWLINE = 32767;
    protected ArrayList subsetRanges;
    int fontType;
    public static final String notdef = ".notdef";
    protected int widths[];
    protected String differences[];
    protected char unicodeDifferences[];
    protected int charBBoxes[][];
    protected String encoding;
    protected boolean embedded;
    protected int compressionLevel;
    protected boolean fontSpecific;
    protected static HashMap fontCache = new HashMap();
    protected static final HashMap BuiltinFonts14;
    protected boolean forceWidthsOutput;
    protected boolean directTextToByte;
    protected boolean subset;
    protected boolean fastWinansi;
    protected IntHashtable specialMap;

    static 
    {
        BuiltinFonts14 = new HashMap();
        BuiltinFonts14.put("Courier", PdfName.COURIER);
        BuiltinFonts14.put("Courier-Bold", PdfName.COURIER_BOLD);
        BuiltinFonts14.put("Courier-BoldOblique", PdfName.COURIER_BOLDOBLIQUE);
        BuiltinFonts14.put("Courier-Oblique", PdfName.COURIER_OBLIQUE);
        BuiltinFonts14.put("Helvetica", PdfName.HELVETICA);
        BuiltinFonts14.put("Helvetica-Bold", PdfName.HELVETICA_BOLD);
        BuiltinFonts14.put("Helvetica-BoldOblique", PdfName.HELVETICA_BOLDOBLIQUE);
        BuiltinFonts14.put("Helvetica-Oblique", PdfName.HELVETICA_OBLIQUE);
        BuiltinFonts14.put("Symbol", PdfName.SYMBOL);
        BuiltinFonts14.put("Times-Roman", PdfName.TIMES_ROMAN);
        BuiltinFonts14.put("Times-Bold", PdfName.TIMES_BOLD);
        BuiltinFonts14.put("Times-BoldItalic", PdfName.TIMES_BOLDITALIC);
        BuiltinFonts14.put("Times-Italic", PdfName.TIMES_ITALIC);
        BuiltinFonts14.put("ZapfDingbats", PdfName.ZAPFDINGBATS);
    }
}
