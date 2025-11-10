// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, IntHashtable, PdfDictionary, PdfLiteral, 
//            PdfName, PdfString, PdfNumber, PdfArray, 
//            PdfWriter, PdfIndirectObject, PdfIndirectReference, PdfStream

class CJKFont extends BaseFont
{

    private static void loadProperties()
    {
label0:
        {
            if(propertiesLoaded)
                return;
            synchronized(allFonts)
            {
                if(!propertiesLoaded)
                    break label0;
            }
            return;
        }
        try
        {
            InputStream inputstream = getResourceStream("com/lowagie/text/pdf/fonts/cjkfonts.properties");
            cjkFonts.load(inputstream);
            inputstream.close();
            inputstream = getResourceStream("com/lowagie/text/pdf/fonts/cjkencodings.properties");
            cjkEncodings.load(inputstream);
            inputstream.close();
        }
        catch(Exception exception)
        {
            cjkFonts = new Properties();
            cjkEncodings = new Properties();
        }
        propertiesLoaded = true;
        hashtable;
        JVM INSTR monitorexit ;
          goto _L1
        exception1;
        throw exception1;
_L1:
    }

    CJKFont(String s, String s1, boolean flag)
        throws DocumentException
    {
        style = "";
        cidDirect = false;
        vertical = false;
        loadProperties();
        fontType = 2;
        String s2 = getBaseName(s);
        if(!isCJKFont(s2, s1))
            throw new DocumentException("Font '" + s + "' with '" + s1 + "' encoding is not a CJK font.");
        if(s2.length() < s.length())
        {
            style = s.substring(s2.length());
            s = s2;
        }
        fontName = s;
        encoding = "UnicodeBigUnmarked";
        vertical = s1.endsWith("V");
        CMap = s1;
        if(s1.startsWith("Identity-"))
        {
            cidDirect = true;
            String s3 = cjkFonts.getProperty(s);
            s3 = s3.substring(0, s3.indexOf('_'));
            char ac1[] = (char[])allCMaps.get(s3);
            if(ac1 == null)
            {
                ac1 = readCMap(s3);
                if(ac1 == null)
                    throw new DocumentException("The cmap " + s3 + " does not exist as a resource.");
                ac1[32767] = '\n';
                allCMaps.put(s3, ac1);
            }
            translationMap = ac1;
        } else
        {
            char ac[] = (char[])allCMaps.get(s1);
            if(ac == null)
            {
                String s4 = cjkEncodings.getProperty(s1);
                if(s4 == null)
                    throw new DocumentException("The resource cjkencodings.properties does not contain the encoding " + s1);
                StringTokenizer stringtokenizer = new StringTokenizer(s4);
                String s5 = stringtokenizer.nextToken();
                ac = (char[])allCMaps.get(s5);
                if(ac == null)
                {
                    ac = readCMap(s5);
                    allCMaps.put(s5, ac);
                }
                if(stringtokenizer.hasMoreTokens())
                {
                    String s6 = stringtokenizer.nextToken();
                    char ac2[] = readCMap(s6);
                    for(int i = 0; i < 0x10000; i++)
                        if(ac2[i] == 0)
                            ac2[i] = ac[i];

                    allCMaps.put(s1, ac2);
                    ac = ac2;
                }
            }
            translationMap = ac;
        }
        fontDesc = (HashMap)allFonts.get(s);
        if(fontDesc == null)
        {
            fontDesc = readFontProperties(s);
            allFonts.put(s, fontDesc);
        }
        hMetrics = (IntHashtable)fontDesc.get("W");
        vMetrics = (IntHashtable)fontDesc.get("W2");
    }

    public static boolean isCJKFont(String s, String s1)
    {
        loadProperties();
        String s2 = cjkFonts.getProperty(s);
        return s2 != null && (s1.equals("Identity-H") || s1.equals("Identity-V") || s2.indexOf("_" + s1 + "_") >= 0);
    }

    public int getWidth(int i)
    {
        int j = i;
        if(!cidDirect)
            j = translationMap[j];
        int k;
        if(vertical)
            k = vMetrics.get(j);
        else
            k = hMetrics.get(j);
        if(k > 0)
            return k;
        else
            return 1000;
    }

    public int getWidth(String s)
    {
        int i = 0;
        for(int j = 0; j < s.length(); j++)
        {
            char c = s.charAt(j);
            if(!cidDirect)
                c = translationMap[c];
            int k;
            if(vertical)
                k = vMetrics.get(c);
            else
                k = hMetrics.get(c);
            if(k > 0)
                i += k;
            else
                i += 1000;
        }

        return i;
    }

    int getRawWidth(int i, String s)
    {
        return 0;
    }

    public int getKerning(int i, int j)
    {
        return 0;
    }

    private PdfDictionary getFontDescriptor()
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONTDESCRIPTOR);
        pdfdictionary.put(PdfName.ASCENT, new PdfLiteral((String)fontDesc.get("Ascent")));
        pdfdictionary.put(PdfName.CAPHEIGHT, new PdfLiteral((String)fontDesc.get("CapHeight")));
        pdfdictionary.put(PdfName.DESCENT, new PdfLiteral((String)fontDesc.get("Descent")));
        pdfdictionary.put(PdfName.FLAGS, new PdfLiteral((String)fontDesc.get("Flags")));
        pdfdictionary.put(PdfName.FONTBBOX, new PdfLiteral((String)fontDesc.get("FontBBox")));
        pdfdictionary.put(PdfName.FONTNAME, new PdfName(fontName + style));
        pdfdictionary.put(PdfName.ITALICANGLE, new PdfLiteral((String)fontDesc.get("ItalicAngle")));
        pdfdictionary.put(PdfName.STEMV, new PdfLiteral((String)fontDesc.get("StemV")));
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.PANOSE, new PdfString((String)fontDesc.get("Panose"), null));
        pdfdictionary.put(PdfName.STYLE, pdfdictionary1);
        return pdfdictionary;
    }

    private PdfDictionary getCIDFont(PdfIndirectReference pdfindirectreference, IntHashtable inthashtable)
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        pdfdictionary.put(PdfName.SUBTYPE, PdfName.CIDFONTTYPE0);
        pdfdictionary.put(PdfName.BASEFONT, new PdfName(fontName + style));
        pdfdictionary.put(PdfName.FONTDESCRIPTOR, pdfindirectreference);
        int ai[] = inthashtable.toOrderedKeys();
        String s = convertToHCIDMetrics(ai, hMetrics);
        if(s != null)
            pdfdictionary.put(PdfName.W, new PdfLiteral(s));
        if(vertical)
        {
            String s1 = convertToVCIDMetrics(ai, vMetrics, hMetrics);
            if(s1 != null)
                pdfdictionary.put(PdfName.W2, new PdfLiteral(s1));
        } else
        {
            pdfdictionary.put(PdfName.DW, new PdfNumber(1000));
        }
        PdfDictionary pdfdictionary1 = new PdfDictionary();
        pdfdictionary1.put(PdfName.REGISTRY, new PdfString((String)fontDesc.get("Registry"), null));
        pdfdictionary1.put(PdfName.ORDERING, new PdfString((String)fontDesc.get("Ordering"), null));
        pdfdictionary1.put(PdfName.SUPPLEMENT, new PdfLiteral((String)fontDesc.get("Supplement")));
        pdfdictionary.put(PdfName.CIDSYSTEMINFO, pdfdictionary1);
        return pdfdictionary;
    }

    private PdfDictionary getFontBaseType(PdfIndirectReference pdfindirectreference)
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        pdfdictionary.put(PdfName.SUBTYPE, PdfName.TYPE0);
        String s = fontName;
        if(style.length() > 0)
            s = s + "-" + style.substring(1);
        s = s + "-" + CMap;
        pdfdictionary.put(PdfName.BASEFONT, new PdfName(s));
        pdfdictionary.put(PdfName.ENCODING, new PdfName(CMap));
        pdfdictionary.put(PdfName.DESCENDANTFONTS, new PdfArray(pdfindirectreference));
        return pdfdictionary;
    }

    void writeFont(PdfWriter pdfwriter, PdfIndirectReference pdfindirectreference, Object aobj[])
        throws DocumentException, IOException
    {
        IntHashtable inthashtable = (IntHashtable)aobj[0];
        PdfIndirectReference pdfindirectreference1 = null;
        PdfDictionary pdfdictionary = null;
        Object obj = null;
        pdfdictionary = getFontDescriptor();
        if(pdfdictionary != null)
        {
            PdfIndirectObject pdfindirectobject = pdfwriter.addToBody(pdfdictionary);
            pdfindirectreference1 = pdfindirectobject.getIndirectReference();
        }
        pdfdictionary = getCIDFont(pdfindirectreference1, inthashtable);
        if(pdfdictionary != null)
        {
            PdfIndirectObject pdfindirectobject1 = pdfwriter.addToBody(pdfdictionary);
            pdfindirectreference1 = pdfindirectobject1.getIndirectReference();
        }
        pdfdictionary = getFontBaseType(pdfindirectreference1);
        pdfwriter.addToBody(pdfdictionary, pdfindirectreference);
    }

    public PdfStream getFullFontStream()
    {
        return null;
    }

    private float getDescNumber(String s)
    {
        return (float)Integer.parseInt((String)fontDesc.get(s));
    }

    private float getBBox(int i)
    {
        String s = (String)fontDesc.get("FontBBox");
        StringTokenizer stringtokenizer = new StringTokenizer(s, " []\r\n\t\f");
        String s1 = stringtokenizer.nextToken();
        for(int j = 0; j < i; j++)
            s1 = stringtokenizer.nextToken();

        return (float)Integer.parseInt(s1);
    }

    public float getFontDescriptor(int i, float f)
    {
        switch(i)
        {
        case 1: // '\001'
        case 9: // '\t'
            return (getDescNumber("Ascent") * f) / 1000F;

        case 2: // '\002'
            return (getDescNumber("CapHeight") * f) / 1000F;

        case 3: // '\003'
        case 10: // '\n'
            return (getDescNumber("Descent") * f) / 1000F;

        case 4: // '\004'
            return getDescNumber("ItalicAngle");

        case 5: // '\005'
            return (f * getBBox(0)) / 1000F;

        case 6: // '\006'
            return (f * getBBox(1)) / 1000F;

        case 7: // '\007'
            return (f * getBBox(2)) / 1000F;

        case 8: // '\b'
            return (f * getBBox(3)) / 1000F;

        case 11: // '\013'
            return 0.0F;

        case 12: // '\f'
            return (f * (getBBox(2) - getBBox(0))) / 1000F;
        }
        return 0.0F;
    }

    public String getPostscriptFontName()
    {
        return fontName;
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

    public String[][] getFamilyFontName()
    {
        return getFullFontName();
    }

    static char[] readCMap(String s)
    {
        try
        {
            s = s + ".cmap";
            InputStream inputstream = getResourceStream("com/lowagie/text/pdf/fonts/" + s);
            char ac[] = new char[0x10000];
            for(int i = 0; i < 0x10000; i++)
                ac[i] = (char)((inputstream.read() << 8) + inputstream.read());

            inputstream.close();
            return ac;
        }
        catch(Exception exception)
        {
            return null;
        }
    }

    static IntHashtable createMetric(String s)
    {
        IntHashtable inthashtable = new IntHashtable();
        int i;
        for(StringTokenizer stringtokenizer = new StringTokenizer(s); stringtokenizer.hasMoreTokens(); inthashtable.put(i, Integer.parseInt(stringtokenizer.nextToken())))
            i = Integer.parseInt(stringtokenizer.nextToken());

        return inthashtable;
    }

    static String convertToHCIDMetrics(int ai[], IntHashtable inthashtable)
    {
        if(ai.length == 0)
            return null;
        int i = 0;
        int j = 0;
        int k = 0;
        do
        {
            if(k >= ai.length)
                break;
            i = ai[k];
            j = inthashtable.get(i);
            if(j != 0)
            {
                k++;
                break;
            }
            k++;
        } while(true);
        if(j == 0)
            return null;
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append('[');
        stringbuffer.append(i);
        int l = 0;
        for(int i1 = k; i1 < ai.length; i1++)
        {
            int j1 = ai[i1];
            int k1 = inthashtable.get(j1);
            if(k1 == 0)
                continue;
            switch(l)
            {
            default:
                break;

            case 0: // '\0'
                if(j1 == i + 1 && k1 == j)
                {
                    l = 2;
                    break;
                }
                if(j1 == i + 1)
                {
                    l = 1;
                    stringbuffer.append('[').append(j);
                } else
                {
                    stringbuffer.append('[').append(j).append(']').append(j1);
                }
                break;

            case 1: // '\001'
                if(j1 == i + 1 && k1 == j)
                {
                    l = 2;
                    stringbuffer.append(']').append(i);
                    break;
                }
                if(j1 == i + 1)
                {
                    stringbuffer.append(' ').append(j);
                } else
                {
                    l = 0;
                    stringbuffer.append(' ').append(j).append(']').append(j1);
                }
                break;

            case 2: // '\002'
                if(j1 != i + 1 || k1 != j)
                {
                    stringbuffer.append(' ').append(i).append(' ').append(j).append(' ').append(j1);
                    l = 0;
                }
                break;
            }
            j = k1;
            i = j1;
        }

        switch(l)
        {
        case 0: // '\0'
            stringbuffer.append('[').append(j).append("]]");
            break;

        case 1: // '\001'
            stringbuffer.append(' ').append(j).append("]]");
            break;

        case 2: // '\002'
            stringbuffer.append(' ').append(i).append(' ').append(j).append(']');
            break;
        }
        return stringbuffer.toString();
    }

    static String convertToVCIDMetrics(int ai[], IntHashtable inthashtable, IntHashtable inthashtable1)
    {
        if(ai.length == 0)
            return null;
        int i = 0;
        int j = 0;
        int k = 0;
        int l = 0;
        do
        {
            if(l >= ai.length)
                break;
            i = ai[l];
            j = inthashtable.get(i);
            if(j != 0)
            {
                l++;
                break;
            }
            k = inthashtable1.get(i);
            l++;
        } while(true);
        if(j == 0)
            return null;
        if(k == 0)
            k = 1000;
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append('[');
        stringbuffer.append(i);
        int i1 = 0;
        for(int j1 = l; j1 < ai.length; j1++)
        {
            int k1 = ai[j1];
            int l1 = inthashtable.get(k1);
            if(l1 == 0)
                continue;
            int i2 = inthashtable1.get(i);
            if(i2 == 0)
                i2 = 1000;
            switch(i1)
            {
            default:
                break;

            case 0: // '\0'
                if(k1 == i + 1 && l1 == j && i2 == k)
                    i1 = 2;
                else
                    stringbuffer.append(' ').append(i).append(' ').append(-j).append(' ').append(k / 2).append(' ').append(880).append(' ').append(k1);
                break;

            case 2: // '\002'
                if(k1 != i + 1 || l1 != j || i2 != k)
                {
                    stringbuffer.append(' ').append(i).append(' ').append(-j).append(' ').append(k / 2).append(' ').append(880).append(' ').append(k1);
                    i1 = 0;
                }
                break;
            }
            j = l1;
            i = k1;
            k = i2;
        }

        stringbuffer.append(' ').append(i).append(' ').append(-j).append(' ').append(k / 2).append(' ').append(880).append(" ]");
        return stringbuffer.toString();
    }

    static HashMap readFontProperties(String s)
    {
        try
        {
            s = s + ".properties";
            InputStream inputstream = getResourceStream("com/lowagie/text/pdf/fonts/" + s);
            Properties properties = new Properties();
            properties.load(inputstream);
            inputstream.close();
            IntHashtable inthashtable = createMetric(properties.getProperty("W"));
            properties.remove("W");
            IntHashtable inthashtable1 = createMetric(properties.getProperty("W2"));
            properties.remove("W2");
            HashMap hashmap = new HashMap();
            Object obj;
            for(Enumeration enumeration = properties.keys(); enumeration.hasMoreElements(); hashmap.put(obj, properties.getProperty((String)obj)))
                obj = enumeration.nextElement();

            hashmap.put("W", inthashtable);
            hashmap.put("W2", inthashtable1);
            return hashmap;
        }
        catch(Exception exception)
        {
            return null;
        }
    }

    public int getUnicodeEquivalent(int i)
    {
        if(cidDirect)
            return translationMap[i];
        else
            return i;
    }

    public int getCidCode(int i)
    {
        if(cidDirect)
            return i;
        else
            return translationMap[i];
    }

    public boolean hasKernPairs()
    {
        return false;
    }

    public boolean charExists(int i)
    {
        return translationMap[i] != 0;
    }

    public boolean setCharAdvance(int i, int j)
    {
        return false;
    }

    public void setPostscriptFontName(String s)
    {
        fontName = s;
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

    static final String CJK_ENCODING = "UnicodeBigUnmarked";
    private static final int FIRST = 0;
    private static final int BRACKET = 1;
    private static final int SERIAL = 2;
    private static final int V1Y = 880;
    static Properties cjkFonts = new Properties();
    static Properties cjkEncodings = new Properties();
    static Hashtable allCMaps = new Hashtable();
    static Hashtable allFonts = new Hashtable();
    private static boolean propertiesLoaded = false;
    private String fontName;
    private String style;
    private String CMap;
    private boolean cidDirect;
    private char translationMap[];
    private IntHashtable vMetrics;
    private IntHashtable hMetrics;
    private HashMap fontDesc;
    private boolean vertical;

}
