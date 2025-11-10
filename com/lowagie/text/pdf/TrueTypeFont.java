// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.io.File;
import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, IntHashtable, RandomAccessFileOrArray, PdfDictionary, 
//            PdfNumber, PdfRectangle, PdfName, PdfArray, 
//            TrueTypeFontSubSet, PdfEncodings, PdfWriter, PdfIndirectObject, 
//            GlyphList, PdfIndirectReference, PdfStream

class TrueTypeFont extends BaseFont
{
    protected static class WindowsMetrics
    {

        short xAvgCharWidth;
        int usWeightClass;
        int usWidthClass;
        short fsType;
        short ySubscriptXSize;
        short ySubscriptYSize;
        short ySubscriptXOffset;
        short ySubscriptYOffset;
        short ySuperscriptXSize;
        short ySuperscriptYSize;
        short ySuperscriptXOffset;
        short ySuperscriptYOffset;
        short yStrikeoutSize;
        short yStrikeoutPosition;
        short sFamilyClass;
        byte panose[];
        byte achVendID[];
        int fsSelection;
        int usFirstCharIndex;
        int usLastCharIndex;
        short sTypoAscender;
        short sTypoDescender;
        short sTypoLineGap;
        int usWinAscent;
        int usWinDescent;
        int ulCodePageRange1;
        int ulCodePageRange2;
        int sCapHeight;

        protected WindowsMetrics()
        {
            panose = new byte[10];
            achVendID = new byte[4];
        }
    }

    protected static class HorizontalHeader
    {

        short Ascender;
        short Descender;
        short LineGap;
        int advanceWidthMax;
        short minLeftSideBearing;
        short minRightSideBearing;
        short xMaxExtent;
        short caretSlopeRise;
        short caretSlopeRun;
        int numberOfHMetrics;

        protected HorizontalHeader()
        {
        }
    }

    protected static class FontHeader
    {

        int flags;
        int unitsPerEm;
        short xMin;
        short yMin;
        short xMax;
        short yMax;
        int macStyle;

        protected FontHeader()
        {
        }
    }


    protected TrueTypeFont()
    {
        justNames = false;
        cff = false;
        style = "";
        head = new FontHeader();
        hhea = new HorizontalHeader();
        os_2 = new WindowsMetrics();
        kerning = new IntHashtable();
        isFixedPitch = false;
    }

    TrueTypeFont(String s, String s1, boolean flag, byte abyte0[], boolean flag1, boolean flag2)
        throws DocumentException, IOException
    {
        justNames = false;
        cff = false;
        style = "";
        head = new FontHeader();
        hhea = new HorizontalHeader();
        os_2 = new WindowsMetrics();
        kerning = new IntHashtable();
        isFixedPitch = false;
        justNames = flag1;
        String s2 = getBaseName(s);
        String s3 = getTTCName(s2);
        if(s2.length() < s.length())
            style = s.substring(s2.length());
        encoding = s1;
        embedded = flag;
        fileName = s3;
        fontType = 1;
        ttcIndex = "";
        if(s3.length() < s2.length())
            ttcIndex = s2.substring(s3.length() + 1);
        if(fileName.toLowerCase().endsWith(".ttf") || fileName.toLowerCase().endsWith(".otf") || fileName.toLowerCase().endsWith(".ttc"))
        {
            process(abyte0, flag2);
            if(!flag1 && embedded && os_2.fsType == 2)
                throw new DocumentException(fileName + style + " cannot be embedded due to licensing restrictions.");
        } else
        {
            throw new DocumentException(fileName + style + " is not a TTF, OTF or TTC font file.");
        }
        if(!encoding.startsWith("#"))
            PdfEncodings.convertToBytes(" ", s1);
        createEncoding();
    }

    protected static String getTTCName(String s)
    {
        int i = s.toLowerCase().indexOf(".ttc,");
        if(i < 0)
            return s;
        else
            return s.substring(0, i + 4);
    }

    void fillTables()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("head");
        if(ai == null)
            throw new DocumentException("Table 'head' does not exist in " + fileName + style);
        rf.seek(ai[0] + 16);
        head.flags = rf.readUnsignedShort();
        head.unitsPerEm = rf.readUnsignedShort();
        rf.skipBytes(16);
        head.xMin = rf.readShort();
        head.yMin = rf.readShort();
        head.xMax = rf.readShort();
        head.yMax = rf.readShort();
        head.macStyle = rf.readUnsignedShort();
        ai = (int[])tables.get("hhea");
        if(ai == null)
            throw new DocumentException("Table 'hhea' does not exist " + fileName + style);
        rf.seek(ai[0] + 4);
        hhea.Ascender = rf.readShort();
        hhea.Descender = rf.readShort();
        hhea.LineGap = rf.readShort();
        hhea.advanceWidthMax = rf.readUnsignedShort();
        hhea.minLeftSideBearing = rf.readShort();
        hhea.minRightSideBearing = rf.readShort();
        hhea.xMaxExtent = rf.readShort();
        hhea.caretSlopeRise = rf.readShort();
        hhea.caretSlopeRun = rf.readShort();
        rf.skipBytes(12);
        hhea.numberOfHMetrics = rf.readUnsignedShort();
        ai = (int[])tables.get("OS/2");
        if(ai == null)
            throw new DocumentException("Table 'OS/2' does not exist in " + fileName + style);
        rf.seek(ai[0]);
        int i = rf.readUnsignedShort();
        os_2.xAvgCharWidth = rf.readShort();
        os_2.usWeightClass = rf.readUnsignedShort();
        os_2.usWidthClass = rf.readUnsignedShort();
        os_2.fsType = rf.readShort();
        os_2.ySubscriptXSize = rf.readShort();
        os_2.ySubscriptYSize = rf.readShort();
        os_2.ySubscriptXOffset = rf.readShort();
        os_2.ySubscriptYOffset = rf.readShort();
        os_2.ySuperscriptXSize = rf.readShort();
        os_2.ySuperscriptYSize = rf.readShort();
        os_2.ySuperscriptXOffset = rf.readShort();
        os_2.ySuperscriptYOffset = rf.readShort();
        os_2.yStrikeoutSize = rf.readShort();
        os_2.yStrikeoutPosition = rf.readShort();
        os_2.sFamilyClass = rf.readShort();
        rf.readFully(os_2.panose);
        rf.skipBytes(16);
        rf.readFully(os_2.achVendID);
        os_2.fsSelection = rf.readUnsignedShort();
        os_2.usFirstCharIndex = rf.readUnsignedShort();
        os_2.usLastCharIndex = rf.readUnsignedShort();
        os_2.sTypoAscender = rf.readShort();
        os_2.sTypoDescender = rf.readShort();
        if(os_2.sTypoDescender > 0)
            os_2.sTypoDescender = (short)(-os_2.sTypoDescender);
        os_2.sTypoLineGap = rf.readShort();
        os_2.usWinAscent = rf.readUnsignedShort();
        os_2.usWinDescent = rf.readUnsignedShort();
        os_2.ulCodePageRange1 = 0;
        os_2.ulCodePageRange2 = 0;
        if(i > 0)
        {
            os_2.ulCodePageRange1 = rf.readInt();
            os_2.ulCodePageRange2 = rf.readInt();
        }
        if(i > 1)
        {
            rf.skipBytes(2);
            os_2.sCapHeight = rf.readShort();
        } else
        {
            os_2.sCapHeight = (int)(0.69999999999999996D * (double)head.unitsPerEm);
        }
        ai = (int[])tables.get("post");
        if(ai == null)
        {
            italicAngle = (-Math.atan2(hhea.caretSlopeRun, hhea.caretSlopeRise) * 180D) / 3.1415926535897931D;
            return;
        } else
        {
            rf.seek(ai[0] + 4);
            int j = rf.readShort();
            int k = rf.readUnsignedShort();
            italicAngle = (double)j + (double)k / 16384D;
            underlinePosition = rf.readShort();
            underlineThickness = rf.readShort();
            isFixedPitch = rf.readInt() != 0;
            return;
        }
    }

    String getBaseFont()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("name");
        if(ai == null)
            throw new DocumentException("Table 'name' does not exist in " + fileName + style);
        rf.seek(ai[0] + 2);
        int i = rf.readUnsignedShort();
        int j = rf.readUnsignedShort();
        for(int k = 0; k < i; k++)
        {
            int l = rf.readUnsignedShort();
            int i1 = rf.readUnsignedShort();
            int j1 = rf.readUnsignedShort();
            int k1 = rf.readUnsignedShort();
            int l1 = rf.readUnsignedShort();
            int i2 = rf.readUnsignedShort();
            if(k1 == 6)
            {
                rf.seek(ai[0] + j + i2);
                if(l == 0 || l == 3)
                    return readUnicodeString(l1);
                else
                    return readStandardString(l1);
            }
        }

        File file = new File(fileName);
        return file.getName().replace(' ', '-');
    }

    String[][] getNames(int i)
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("name");
        if(ai == null)
            throw new DocumentException("Table 'name' does not exist in " + fileName + style);
        rf.seek(ai[0] + 2);
        int j = rf.readUnsignedShort();
        int k = rf.readUnsignedShort();
        ArrayList arraylist = new ArrayList();
        for(int l = 0; l < j; l++)
        {
            int i1 = rf.readUnsignedShort();
            int k1 = rf.readUnsignedShort();
            int l1 = rf.readUnsignedShort();
            int i2 = rf.readUnsignedShort();
            int j2 = rf.readUnsignedShort();
            int k2 = rf.readUnsignedShort();
            if(i2 != i)
                continue;
            int l2 = rf.getFilePointer();
            rf.seek(ai[0] + k + k2);
            String s;
            if(i1 == 0 || i1 == 3 || i1 == 2 && k1 == 1)
                s = readUnicodeString(j2);
            else
                s = readStandardString(j2);
            arraylist.add(new String[] {
                String.valueOf(i1), String.valueOf(k1), String.valueOf(l1), s
            });
            rf.seek(l2);
        }

        String as[][] = new String[arraylist.size()][];
        for(int j1 = 0; j1 < arraylist.size(); j1++)
            as[j1] = (String[])arraylist.get(j1);

        return as;
    }

    String[][] getAllNames()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("name");
        if(ai == null)
            throw new DocumentException("Table 'name' does not exist in " + fileName + style);
        rf.seek(ai[0] + 2);
        int i = rf.readUnsignedShort();
        int j = rf.readUnsignedShort();
        ArrayList arraylist = new ArrayList();
        for(int k = 0; k < i; k++)
        {
            int l = rf.readUnsignedShort();
            int j1 = rf.readUnsignedShort();
            int k1 = rf.readUnsignedShort();
            int l1 = rf.readUnsignedShort();
            int i2 = rf.readUnsignedShort();
            int j2 = rf.readUnsignedShort();
            int k2 = rf.getFilePointer();
            rf.seek(ai[0] + j + j2);
            String s;
            if(l == 0 || l == 3 || l == 2 && j1 == 1)
                s = readUnicodeString(i2);
            else
                s = readStandardString(i2);
            arraylist.add(new String[] {
                String.valueOf(l1), String.valueOf(l), String.valueOf(j1), String.valueOf(k1), s
            });
            rf.seek(k2);
        }

        String as[][] = new String[arraylist.size()][];
        for(int i1 = 0; i1 < arraylist.size(); i1++)
            as[i1] = (String[])arraylist.get(i1);

        return as;
    }

    void checkCff()
    {
        int ai[] = (int[])tables.get("CFF ");
        if(ai != null)
        {
            cff = true;
            cffOffset = ai[0];
            cffLength = ai[1];
        }
    }

    void process(byte abyte0[], boolean flag)
        throws DocumentException, IOException
    {
        tables = new HashMap();
        try
        {
            if(abyte0 == null)
                rf = new RandomAccessFileOrArray(fileName, flag, Document.plainRandomAccess);
            else
                rf = new RandomAccessFileOrArray(abyte0);
            if(ttcIndex.length() > 0)
            {
                int i = Integer.parseInt(ttcIndex);
                if(i < 0)
                    throw new DocumentException("The font index for " + fileName + " must be positive.");
                String s = readStandardString(4);
                if(!s.equals("ttcf"))
                    throw new DocumentException(fileName + " is not a valid TTC file.");
                rf.skipBytes(4);
                int l = rf.readInt();
                if(i >= l)
                    throw new DocumentException("The font index for " + fileName + " must be between 0 and " + (l - 1) + ". It was " + i + ".");
                rf.skipBytes(i * 4);
                directoryOffset = rf.readInt();
            }
            rf.seek(directoryOffset);
            int j = rf.readInt();
            if(j != 0x10000 && j != 0x4f54544f)
                throw new DocumentException(fileName + " is not a valid TTF or OTF file.");
            int k = rf.readUnsignedShort();
            rf.skipBytes(6);
            for(int i1 = 0; i1 < k; i1++)
            {
                String s1 = readStandardString(4);
                rf.skipBytes(4);
                int ai[] = new int[2];
                ai[0] = rf.readInt();
                ai[1] = rf.readInt();
                tables.put(s1, ai);
            }

            checkCff();
            fontName = getBaseFont();
            fullName = getNames(4);
            familyName = getNames(1);
            allNameEntries = getAllNames();
            if(!justNames)
            {
                fillTables();
                readGlyphWidths();
                readCMaps();
                readKerning();
                readBbox();
                GlyphWidths = null;
            }
        }
        finally
        {
            if(rf != null)
            {
                rf.close();
                if(!embedded)
                    rf = null;
            }
        }
    }

    protected String readStandardString(int i)
        throws IOException
    {
        byte abyte0[] = new byte[i];
        rf.readFully(abyte0);
        try
        {
            return new String(abyte0, "Cp1252");
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    protected String readUnicodeString(int i)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        i /= 2;
        for(int j = 0; j < i; j++)
            stringbuffer.append(rf.readChar());

        return stringbuffer.toString();
    }

    protected void readGlyphWidths()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("hmtx");
        if(ai == null)
            throw new DocumentException("Table 'hmtx' does not exist in " + fileName + style);
        rf.seek(ai[0]);
        GlyphWidths = new int[hhea.numberOfHMetrics];
        for(int i = 0; i < hhea.numberOfHMetrics; i++)
        {
            GlyphWidths[i] = (rf.readUnsignedShort() * 1000) / head.unitsPerEm;
            rf.readUnsignedShort();
        }

    }

    protected int getGlyphWidth(int i)
    {
        if(i >= GlyphWidths.length)
            i = GlyphWidths.length - 1;
        return GlyphWidths[i];
    }

    private void readBbox()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("head");
        if(ai == null)
            throw new DocumentException("Table 'head' does not exist in " + fileName + style);
        rf.seek(ai[0] + 51);
        boolean flag = rf.readUnsignedShort() == 0;
        ai = (int[])tables.get("loca");
        if(ai == null)
            return;
        rf.seek(ai[0]);
        int ai1[];
        if(flag)
        {
            int i = ai[1] / 2;
            ai1 = new int[i];
            for(int l = 0; l < i; l++)
                ai1[l] = rf.readUnsignedShort() * 2;

        } else
        {
            int j = ai[1] / 4;
            ai1 = new int[j];
            for(int i1 = 0; i1 < j; i1++)
                ai1[i1] = rf.readInt();

        }
        ai = (int[])tables.get("glyf");
        if(ai == null)
            throw new DocumentException("Table 'glyf' does not exist in " + fileName + style);
        int k = ai[0];
        bboxes = new int[ai1.length - 1][];
        for(int j1 = 0; j1 < ai1.length - 1; j1++)
        {
            int k1 = ai1[j1];
            if(k1 != ai1[j1 + 1])
            {
                rf.seek(k + k1 + 2);
                bboxes[j1] = (new int[] {
                    (rf.readShort() * 1000) / head.unitsPerEm, (rf.readShort() * 1000) / head.unitsPerEm, (rf.readShort() * 1000) / head.unitsPerEm, (rf.readShort() * 1000) / head.unitsPerEm
                });
            }
        }

    }

    void readCMaps()
        throws DocumentException, IOException
    {
        int ai[] = (int[])tables.get("cmap");
        if(ai == null)
            throw new DocumentException("Table 'cmap' does not exist in " + fileName + style);
        rf.seek(ai[0]);
        rf.skipBytes(2);
        int i = rf.readUnsignedShort();
        fontSpecific = false;
        int j = 0;
        int k = 0;
        int l = 0;
        int i1 = 0;
        for(int j1 = 0; j1 < i; j1++)
        {
            int k2 = rf.readUnsignedShort();
            int l2 = rf.readUnsignedShort();
            int i3 = rf.readInt();
            if(k2 == 3 && l2 == 0)
            {
                fontSpecific = true;
                l = i3;
            } else
            if(k2 == 3 && l2 == 1)
                k = i3;
            else
            if(k2 == 3 && l2 == 10)
                i1 = i3;
            if(k2 == 1 && l2 == 0)
                j = i3;
        }

        if(j > 0)
        {
            rf.seek(ai[0] + j);
            int k1 = rf.readUnsignedShort();
            switch(k1)
            {
            case 0: // '\0'
                cmap10 = readFormat0();
                break;

            case 4: // '\004'
                cmap10 = readFormat4();
                break;

            case 6: // '\006'
                cmap10 = readFormat6();
                break;
            }
        }
        if(k > 0)
        {
            rf.seek(ai[0] + k);
            int l1 = rf.readUnsignedShort();
            if(l1 == 4)
                cmap31 = readFormat4();
        }
        if(l > 0)
        {
            rf.seek(ai[0] + l);
            int i2 = rf.readUnsignedShort();
            if(i2 == 4)
                cmap10 = readFormat4();
        }
        if(i1 > 0)
        {
            rf.seek(ai[0] + i1);
            int j2 = rf.readUnsignedShort();
            switch(j2)
            {
            case 0: // '\0'
                cmapExt = readFormat0();
                break;

            case 4: // '\004'
                cmapExt = readFormat4();
                break;

            case 6: // '\006'
                cmapExt = readFormat6();
                break;

            case 12: // '\f'
                cmapExt = readFormat12();
                break;
            }
        }
    }

    HashMap readFormat12()
        throws IOException
    {
        HashMap hashmap = new HashMap();
        rf.skipBytes(2);
        int i = rf.readInt();
        rf.skipBytes(4);
        int j = rf.readInt();
        for(int k = 0; k < j; k++)
        {
            int l = rf.readInt();
            int i1 = rf.readInt();
            int j1 = rf.readInt();
            for(int k1 = l; k1 <= i1; k1++)
            {
                int ai[] = new int[2];
                ai[0] = j1;
                ai[1] = getGlyphWidth(ai[0]);
                hashmap.put(new Integer(k1), ai);
                j1++;
            }

        }

        return hashmap;
    }

    HashMap readFormat0()
        throws IOException
    {
        HashMap hashmap = new HashMap();
        rf.skipBytes(4);
        for(int i = 0; i < 256; i++)
        {
            int ai[] = new int[2];
            ai[0] = rf.readUnsignedByte();
            ai[1] = getGlyphWidth(ai[0]);
            hashmap.put(new Integer(i), ai);
        }

        return hashmap;
    }

    HashMap readFormat4()
        throws IOException
    {
        HashMap hashmap = new HashMap();
        int i = rf.readUnsignedShort();
        rf.skipBytes(2);
        int j = rf.readUnsignedShort() / 2;
        rf.skipBytes(6);
        int ai[] = new int[j];
        for(int k = 0; k < j; k++)
            ai[k] = rf.readUnsignedShort();

        rf.skipBytes(2);
        int ai1[] = new int[j];
        for(int l = 0; l < j; l++)
            ai1[l] = rf.readUnsignedShort();

        int ai2[] = new int[j];
        for(int i1 = 0; i1 < j; i1++)
            ai2[i1] = rf.readUnsignedShort();

        int ai3[] = new int[j];
        for(int j1 = 0; j1 < j; j1++)
            ai3[j1] = rf.readUnsignedShort();

        int ai4[] = new int[i / 2 - 8 - j * 4];
        for(int k1 = 0; k1 < ai4.length; k1++)
            ai4[k1] = rf.readUnsignedShort();

        for(int l1 = 0; l1 < j; l1++)
        {
            for(int j2 = ai1[l1]; j2 <= ai[l1] && j2 != 65535; j2++)
            {
                int i2;
                if(ai3[l1] == 0)
                {
                    i2 = j2 + ai2[l1] & 0xffff;
                } else
                {
                    int k2 = (((l1 + ai3[l1] / 2) - j) + j2) - ai1[l1];
                    if(k2 >= ai4.length)
                        continue;
                    i2 = ai4[k2] + ai2[l1] & 0xffff;
                }
                int ai5[] = new int[2];
                ai5[0] = i2;
                ai5[1] = getGlyphWidth(ai5[0]);
                hashmap.put(new Integer(fontSpecific ? (j2 & 0xff00) != 61440 ? j2 : j2 & 0xff : j2), ai5);
            }

        }

        return hashmap;
    }

    HashMap readFormat6()
        throws IOException
    {
        HashMap hashmap = new HashMap();
        rf.skipBytes(4);
        int i = rf.readUnsignedShort();
        int j = rf.readUnsignedShort();
        for(int k = 0; k < j; k++)
        {
            int ai[] = new int[2];
            ai[0] = rf.readUnsignedShort();
            ai[1] = getGlyphWidth(ai[0]);
            hashmap.put(new Integer(k + i), ai);
        }

        return hashmap;
    }

    void readKerning()
        throws IOException
    {
        int ai[] = (int[])tables.get("kern");
        if(ai == null)
            return;
        rf.seek(ai[0] + 2);
        int i = rf.readUnsignedShort();
        int j = ai[0] + 4;
        int k = 0;
        for(int l = 0; l < i; l++)
        {
            j += k;
            rf.seek(j);
            rf.skipBytes(2);
            k = rf.readUnsignedShort();
            int i1 = rf.readUnsignedShort();
            if((i1 & 0xfff7) != 1)
                continue;
            int j1 = rf.readUnsignedShort();
            rf.skipBytes(6);
            for(int k1 = 0; k1 < j1; k1++)
            {
                int l1 = rf.readInt();
                int i2 = (rf.readShort() * 1000) / head.unitsPerEm;
                kerning.put(l1, i2);
            }

        }

    }

    public int getKerning(int i, int j)
    {
        int ai[] = getMetricsTT(i);
        if(ai == null)
            return 0;
        int k = ai[0];
        ai = getMetricsTT(j);
        if(ai == null)
        {
            return 0;
        } else
        {
            int l = ai[0];
            return kerning.get((k << 16) + l);
        }
    }

    int getRawWidth(int i, String s)
    {
        int ai[] = getMetricsTT(i);
        if(ai == null)
            return 0;
        else
            return ai[1];
    }

    protected PdfDictionary getFontDescriptor(PdfIndirectReference pdfindirectreference, String s, PdfIndirectReference pdfindirectreference1)
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONTDESCRIPTOR);
        pdfdictionary.put(PdfName.ASCENT, new PdfNumber((os_2.sTypoAscender * 1000) / head.unitsPerEm));
        pdfdictionary.put(PdfName.CAPHEIGHT, new PdfNumber((os_2.sCapHeight * 1000) / head.unitsPerEm));
        pdfdictionary.put(PdfName.DESCENT, new PdfNumber((os_2.sTypoDescender * 1000) / head.unitsPerEm));
        pdfdictionary.put(PdfName.FONTBBOX, new PdfRectangle((head.xMin * 1000) / head.unitsPerEm, (head.yMin * 1000) / head.unitsPerEm, (head.xMax * 1000) / head.unitsPerEm, (head.yMax * 1000) / head.unitsPerEm));
        if(pdfindirectreference1 != null)
            pdfdictionary.put(PdfName.CIDSET, pdfindirectreference1);
        if(cff)
        {
            if(encoding.startsWith("Identity-"))
                pdfdictionary.put(PdfName.FONTNAME, new PdfName(s + fontName + "-" + encoding));
            else
                pdfdictionary.put(PdfName.FONTNAME, new PdfName(s + fontName + style));
        } else
        {
            pdfdictionary.put(PdfName.FONTNAME, new PdfName(s + fontName + style));
        }
        pdfdictionary.put(PdfName.ITALICANGLE, new PdfNumber(italicAngle));
        pdfdictionary.put(PdfName.STEMV, new PdfNumber(80));
        if(pdfindirectreference != null)
            if(cff)
                pdfdictionary.put(PdfName.FONTFILE3, pdfindirectreference);
            else
                pdfdictionary.put(PdfName.FONTFILE2, pdfindirectreference);
        int i = 0;
        if(isFixedPitch)
            i |= 1;
        i |= fontSpecific ? 4 : 32;
        if((head.macStyle & 2) != 0)
            i |= 0x40;
        if((head.macStyle & 1) != 0)
            i |= 0x40000;
        pdfdictionary.put(PdfName.FLAGS, new PdfNumber(i));
        return pdfdictionary;
    }

    protected PdfDictionary getFontBaseType(PdfIndirectReference pdfindirectreference, String s, int i, int j, byte abyte0[])
    {
        PdfDictionary pdfdictionary = new PdfDictionary(PdfName.FONT);
        if(cff)
        {
            pdfdictionary.put(PdfName.SUBTYPE, PdfName.TYPE1);
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(fontName + style));
        } else
        {
            pdfdictionary.put(PdfName.SUBTYPE, PdfName.TRUETYPE);
            pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName + style));
        }
        pdfdictionary.put(PdfName.BASEFONT, new PdfName(s + fontName + style));
        if(!fontSpecific)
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
            if(encoding.equals("Cp1252") || encoding.equals("MacRoman"))
            {
                pdfdictionary.put(PdfName.ENCODING, encoding.equals("Cp1252") ? ((PdfObject) (PdfName.WIN_ANSI_ENCODING)) : ((PdfObject) (PdfName.MAC_ROMAN_ENCODING)));
            } else
            {
                PdfDictionary pdfdictionary1 = new PdfDictionary(PdfName.ENCODING);
                PdfArray pdfarray1 = new PdfArray();
                boolean flag = true;
                for(int i1 = i; i1 <= j; i1++)
                    if(abyte0[i1] != 0)
                    {
                        if(flag)
                        {
                            pdfarray1.add(new PdfNumber(i1));
                            flag = false;
                        }
                        pdfarray1.add(new PdfName(differences[i1]));
                    } else
                    {
                        flag = true;
                    }

                pdfdictionary1.put(PdfName.DIFFERENCES, pdfarray1);
                pdfdictionary.put(PdfName.ENCODING, pdfdictionary1);
            }
        }
        pdfdictionary.put(PdfName.FIRSTCHAR, new PdfNumber(i));
        pdfdictionary.put(PdfName.LASTCHAR, new PdfNumber(j));
        PdfArray pdfarray = new PdfArray();
        for(int l = i; l <= j; l++)
            if(abyte0[l] == 0)
                pdfarray.add(new PdfNumber(0));
            else
                pdfarray.add(new PdfNumber(widths[l]));

        pdfdictionary.put(PdfName.WIDTHS, pdfarray);
        if(pdfindirectreference != null)
            pdfdictionary.put(PdfName.FONTDESCRIPTOR, pdfindirectreference);
        return pdfdictionary;
    }

    protected byte[] getFullFont()
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray = null;
        byte abyte1[];
        try
        {
            randomaccessfileorarray = new RandomAccessFileOrArray(rf);
            randomaccessfileorarray.reOpen();
            byte abyte0[] = new byte[randomaccessfileorarray.length()];
            randomaccessfileorarray.readFully(abyte0);
            abyte1 = abyte0;
        }
        finally
        {
            try
            {
                if(randomaccessfileorarray != null)
                    randomaccessfileorarray.close();
            }
            catch(Exception exception1) { }
        }
        return abyte1;
    }

    protected static int[] compactRanges(ArrayList arraylist)
    {
        ArrayList arraylist1 = new ArrayList();
        for(int i = 0; i < arraylist.size(); i++)
        {
            int ai1[] = (int[])arraylist.get(i);
            for(int i1 = 0; i1 < ai1.length; i1 += 2)
                arraylist1.add(new int[] {
                    Math.max(0, Math.min(ai1[i1], ai1[i1 + 1])), Math.min(65535, Math.max(ai1[i1], ai1[i1 + 1]))
                });

        }

        for(int j = 0; j < arraylist1.size() - 1; j++)
        {
            for(int k = j + 1; k < arraylist1.size(); k++)
            {
                int ai2[] = (int[])arraylist1.get(j);
                int ai4[] = (int[])arraylist1.get(k);
                if(ai2[0] >= ai4[0] && ai2[0] <= ai4[1] || ai2[1] >= ai4[0] && ai2[0] <= ai4[1])
                {
                    ai2[0] = Math.min(ai2[0], ai4[0]);
                    ai2[1] = Math.max(ai2[1], ai4[1]);
                    arraylist1.remove(k);
                    k--;
                }
            }

        }

        int ai[] = new int[arraylist1.size() * 2];
        for(int l = 0; l < arraylist1.size(); l++)
        {
            int ai3[] = (int[])arraylist1.get(l);
            ai[l * 2] = ai3[0];
            ai[l * 2 + 1] = ai3[1];
        }

        return ai;
    }

    protected void addRangeUni(HashMap hashmap, boolean flag, boolean flag1)
    {
        if(!flag1 && (subsetRanges != null || directoryOffset > 0))
        {
            int ai[] = subsetRanges != null || directoryOffset <= 0 ? compactRanges(subsetRanges) : (new int[] {
                0, 65535
            });
            HashMap hashmap1;
            if(!fontSpecific && cmap31 != null)
                hashmap1 = cmap31;
            else
            if(fontSpecific && cmap10 != null)
                hashmap1 = cmap10;
            else
            if(cmap31 != null)
                hashmap1 = cmap31;
            else
                hashmap1 = cmap10;
            Iterator iterator = hashmap1.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                int ai1[] = (int[])entry.getValue();
                Integer integer = new Integer(ai1[0]);
                if(!hashmap.containsKey(integer))
                {
                    int i = ((Integer)entry.getKey()).intValue();
                    boolean flag2 = true;
                    int j = 0;
                    do
                    {
                        if(j >= ai.length)
                            break;
                        if(i >= ai[j] && i <= ai[j + 1])
                        {
                            flag2 = false;
                            break;
                        }
                        j += 2;
                    } while(true);
                    if(!flag2)
                        hashmap.put(integer, flag ? ((Object) (new int[] {
                            ai1[0], ai1[1], i
                        })) : null);
                }
            } while(true);
        }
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
        String s = "";
        if(embedded)
            if(cff)
            {
                obj = new BaseFont.StreamFont(readCffFont(), "Type1C", compressionLevel);
                PdfIndirectObject pdfindirectobject = pdfwriter.addToBody(((PdfObject) (obj)));
                pdfindirectreference1 = pdfindirectobject.getIndirectReference();
            } else
            {
                if(flag)
                    s = createSubsetPrefix();
                HashMap hashmap = new HashMap();
                for(int l = i; l <= j; l++)
                {
                    if(abyte0[l] == 0)
                        continue;
                    int ai[] = null;
                    if(specialMap != null)
                    {
                        int ai2[] = GlyphList.nameToUnicode(differences[l]);
                        if(ai2 != null)
                            ai = getMetricsTT(ai2[0]);
                    } else
                    if(fontSpecific)
                        ai = getMetricsTT(l);
                    else
                        ai = getMetricsTT(unicodeDifferences[l]);
                    if(ai != null)
                        hashmap.put(new Integer(ai[0]), null);
                }

                addRangeUni(hashmap, false, flag);
                byte abyte1[] = null;
                if(flag || directoryOffset != 0 || subsetRanges != null)
                {
                    TrueTypeFontSubSet truetypefontsubset = new TrueTypeFontSubSet(fileName, new RandomAccessFileOrArray(rf), hashmap, directoryOffset, true, !flag);
                    abyte1 = truetypefontsubset.process();
                } else
                {
                    abyte1 = getFullFont();
                }
                int ai1[] = {
                    abyte1.length
                };
                obj = new BaseFont.StreamFont(abyte1, ai1, compressionLevel);
                PdfIndirectObject pdfindirectobject1 = pdfwriter.addToBody(((PdfObject) (obj)));
                pdfindirectreference1 = pdfindirectobject1.getIndirectReference();
            }
        obj = getFontDescriptor(pdfindirectreference1, s, null);
        if(obj != null)
        {
            PdfIndirectObject pdfindirectobject2 = pdfwriter.addToBody(((PdfObject) (obj)));
            pdfindirectreference1 = pdfindirectobject2.getIndirectReference();
        }
        obj = getFontBaseType(pdfindirectreference1, s, i, j, abyte0);
        pdfwriter.addToBody(((PdfObject) (obj)), pdfindirectreference);
    }

    protected byte[] readCffFont()
        throws IOException
    {
        RandomAccessFileOrArray randomaccessfileorarray;
        byte abyte0[];
        randomaccessfileorarray = new RandomAccessFileOrArray(rf);
        abyte0 = new byte[cffLength];
        randomaccessfileorarray.reOpen();
        randomaccessfileorarray.seek(cffOffset);
        randomaccessfileorarray.readFully(abyte0);
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception) { }
        break MISSING_BLOCK_LABEL_61;
        Exception exception1;
        exception1;
        try
        {
            randomaccessfileorarray.close();
        }
        catch(Exception exception2) { }
        throw exception1;
        return abyte0;
    }

    public PdfStream getFullFontStream()
        throws IOException, DocumentException
    {
        if(cff)
        {
            return new BaseFont.StreamFont(readCffFont(), "Type1C", compressionLevel);
        } else
        {
            byte abyte0[] = getFullFont();
            int ai[] = {
                abyte0.length
            };
            return new BaseFont.StreamFont(abyte0, ai, compressionLevel);
        }
    }

    public float getFontDescriptor(int i, float f)
    {
        switch(i)
        {
        case 1: // '\001'
            return ((float)os_2.sTypoAscender * f) / (float)head.unitsPerEm;

        case 2: // '\002'
            return ((float)os_2.sCapHeight * f) / (float)head.unitsPerEm;

        case 3: // '\003'
            return ((float)os_2.sTypoDescender * f) / (float)head.unitsPerEm;

        case 4: // '\004'
            return (float)italicAngle;

        case 5: // '\005'
            return (f * (float)head.xMin) / (float)head.unitsPerEm;

        case 6: // '\006'
            return (f * (float)head.yMin) / (float)head.unitsPerEm;

        case 7: // '\007'
            return (f * (float)head.xMax) / (float)head.unitsPerEm;

        case 8: // '\b'
            return (f * (float)head.yMax) / (float)head.unitsPerEm;

        case 9: // '\t'
            return (f * (float)hhea.Ascender) / (float)head.unitsPerEm;

        case 10: // '\n'
            return (f * (float)hhea.Descender) / (float)head.unitsPerEm;

        case 11: // '\013'
            return (f * (float)hhea.LineGap) / (float)head.unitsPerEm;

        case 12: // '\f'
            return (f * (float)hhea.advanceWidthMax) / (float)head.unitsPerEm;

        case 13: // '\r'
            return ((float)(underlinePosition - underlineThickness / 2) * f) / (float)head.unitsPerEm;

        case 14: // '\016'
            return ((float)underlineThickness * f) / (float)head.unitsPerEm;

        case 15: // '\017'
            return ((float)os_2.yStrikeoutPosition * f) / (float)head.unitsPerEm;

        case 16: // '\020'
            return ((float)os_2.yStrikeoutSize * f) / (float)head.unitsPerEm;

        case 17: // '\021'
            return ((float)os_2.ySubscriptYSize * f) / (float)head.unitsPerEm;

        case 18: // '\022'
            return ((float)(-os_2.ySubscriptYOffset) * f) / (float)head.unitsPerEm;

        case 19: // '\023'
            return ((float)os_2.ySuperscriptYSize * f) / (float)head.unitsPerEm;

        case 20: // '\024'
            return ((float)os_2.ySuperscriptYOffset * f) / (float)head.unitsPerEm;
        }
        return 0.0F;
    }

    public int[] getMetricsTT(int i)
    {
        if(cmapExt != null)
            return (int[])cmapExt.get(new Integer(i));
        if(!fontSpecific && cmap31 != null)
            return (int[])cmap31.get(new Integer(i));
        if(fontSpecific && cmap10 != null)
            return (int[])cmap10.get(new Integer(i));
        if(cmap31 != null)
            return (int[])cmap31.get(new Integer(i));
        if(cmap10 != null)
            return (int[])cmap10.get(new Integer(i));
        else
            return null;
    }

    public String getPostscriptFontName()
    {
        return fontName;
    }

    public String[] getCodePagesSupported()
    {
        long l = ((long)os_2.ulCodePageRange2 << 32) + ((long)os_2.ulCodePageRange1 & 0xffffffffL);
        int i = 0;
        long l1 = 1L;
        for(int j = 0; j < 64; j++)
        {
            if((l & l1) != 0L && codePages[j] != null)
                i++;
            l1 <<= 1;
        }

        String as[] = new String[i];
        i = 0;
        l1 = 1L;
        for(int k = 0; k < 64; k++)
        {
            if((l & l1) != 0L && codePages[k] != null)
                as[i++] = codePages[k];
            l1 <<= 1;
        }

        return as;
    }

    public String[][] getFullFontName()
    {
        return fullName;
    }

    public String[][] getAllNameEntries()
    {
        return allNameEntries;
    }

    public String[][] getFamilyFontName()
    {
        return familyName;
    }

    public boolean hasKernPairs()
    {
        return kerning.size() > 0;
    }

    public void setPostscriptFontName(String s)
    {
        fontName = s;
    }

    public boolean setKerning(int i, int j, int k)
    {
        int ai[] = getMetricsTT(i);
        if(ai == null)
            return false;
        int l = ai[0];
        ai = getMetricsTT(j);
        if(ai == null)
        {
            return false;
        } else
        {
            int i1 = ai[0];
            kerning.put((l << 16) + i1, k);
            return true;
        }
    }

    protected int[] getRawCharBBox(int i, String s)
    {
        HashMap hashmap = null;
        if(s == null || cmap31 == null)
            hashmap = cmap10;
        else
            hashmap = cmap31;
        if(hashmap == null)
            return null;
        int ai[] = (int[])hashmap.get(new Integer(i));
        if(ai == null || bboxes == null)
            return null;
        else
            return bboxes[ai[0]];
    }

    static final String codePages[] = {
        "1252 Latin 1", "1250 Latin 2: Eastern Europe", "1251 Cyrillic", "1253 Greek", "1254 Turkish", "1255 Hebrew", "1256 Arabic", "1257 Windows Baltic", "1258 Vietnamese", null, 
        null, null, null, null, null, null, "874 Thai", "932 JIS/Japan", "936 Chinese: Simplified chars--PRC and Singapore", "949 Korean Wansung", 
        "950 Chinese: Traditional chars--Taiwan and Hong Kong", "1361 Korean Johab", null, null, null, null, null, null, null, "Macintosh Character Set (US Roman)", 
        "OEM Character Set", "Symbol Character Set", null, null, null, null, null, null, null, null, 
        null, null, null, null, null, null, null, null, "869 IBM Greek", "866 MS-DOS Russian", 
        "865 MS-DOS Nordic", "864 Arabic", "863 MS-DOS Canadian French", "862 Hebrew", "861 MS-DOS Icelandic", "860 MS-DOS Portuguese", "857 IBM Turkish", "855 IBM Cyrillic; primarily Russian", "852 Latin 2", "775 MS-DOS Baltic", 
        "737 Greek; former 437 G", "708 Arabic; ASMO 708", "850 WE/Latin 1", "437 US"
    };
    protected boolean justNames;
    protected HashMap tables;
    protected RandomAccessFileOrArray rf;
    protected String fileName;
    protected boolean cff;
    protected int cffOffset;
    protected int cffLength;
    protected int directoryOffset;
    protected String ttcIndex;
    protected String style;
    protected FontHeader head;
    protected HorizontalHeader hhea;
    protected WindowsMetrics os_2;
    protected int GlyphWidths[];
    protected int bboxes[][];
    protected HashMap cmap10;
    protected HashMap cmap31;
    protected HashMap cmapExt;
    protected IntHashtable kerning;
    protected String fontName;
    protected String fullName[][];
    protected String allNameEntries[][];
    protected String familyName[][];
    protected double italicAngle;
    protected boolean isFixedPitch;
    protected int underlinePosition;
    protected int underlineThickness;

}
