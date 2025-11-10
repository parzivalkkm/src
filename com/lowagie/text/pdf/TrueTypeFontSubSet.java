// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            RandomAccessFileOrArray, PdfEncodings

class TrueTypeFontSubSet
{

    TrueTypeFontSubSet(String s, RandomAccessFileOrArray randomaccessfileorarray, HashMap hashmap, int i, boolean flag, boolean flag1)
    {
        fileName = s;
        rf = randomaccessfileorarray;
        glyphsUsed = hashmap;
        includeCmap = flag;
        includeExtras = flag1;
        directoryOffset = i;
        glyphsInList = new ArrayList(hashmap.keySet());
    }

    byte[] process()
        throws IOException, DocumentException
    {
        byte abyte0[];
        rf.reOpen();
        createTableDirectory();
        readLoca();
        flatGlyphs();
        createNewGlyphTables();
        locaTobytes();
        assembleFont();
        abyte0 = outFont;
        try
        {
            rf.close();
        }
        catch(Exception exception) { }
        return abyte0;
        Exception exception1;
        exception1;
        try
        {
            rf.close();
        }
        catch(Exception exception2) { }
        throw exception1;
    }

    protected void assembleFont()
        throws IOException
    {
        int i = 0;
        String as[];
        if(includeExtras)
            as = tableNamesExtra;
        else
        if(includeCmap)
            as = tableNamesCmap;
        else
            as = tableNamesSimple;
        int j = 2;
        boolean flag = false;
        for(int l = 0; l < as.length; l++)
        {
            String s = as[l];
            if(s.equals("glyf") || s.equals("loca"))
                continue;
            int ai[] = (int[])tableDirectory.get(s);
            if(ai != null)
            {
                j++;
                i += ai[2] + 3 & -4;
            }
        }

        i += newLocaTableOut.length;
        i += newGlyfTable.length;
        int i1 = 16 * j + 12;
        i += i1;
        outFont = new byte[i];
        fontPtr = 0;
        writeFontInt(0x10000);
        writeFontShort(j);
        int j1 = entrySelectors[j];
        writeFontShort((1 << j1) * 16);
        writeFontShort(j1);
        writeFontShort((j - (1 << j1)) * 16);
        for(int k1 = 0; k1 < as.length; k1++)
        {
            String s1 = as[k1];
            int ai1[] = (int[])tableDirectory.get(s1);
            if(ai1 == null)
                continue;
            writeFontString(s1);
            int k;
            if(s1.equals("glyf"))
            {
                writeFontInt(calculateChecksum(newGlyfTable));
                k = glyfTableRealSize;
            } else
            if(s1.equals("loca"))
            {
                writeFontInt(calculateChecksum(newLocaTableOut));
                k = locaTableRealSize;
            } else
            {
                writeFontInt(ai1[0]);
                k = ai1[2];
            }
            writeFontInt(i1);
            writeFontInt(k);
            i1 += k + 3 & -4;
        }

        for(int l1 = 0; l1 < as.length; l1++)
        {
            String s2 = as[l1];
            int ai2[] = (int[])tableDirectory.get(s2);
            if(ai2 == null)
                continue;
            if(s2.equals("glyf"))
            {
                System.arraycopy(newGlyfTable, 0, outFont, fontPtr, newGlyfTable.length);
                fontPtr += newGlyfTable.length;
                newGlyfTable = null;
                continue;
            }
            if(s2.equals("loca"))
            {
                System.arraycopy(newLocaTableOut, 0, outFont, fontPtr, newLocaTableOut.length);
                fontPtr += newLocaTableOut.length;
                newLocaTableOut = null;
            } else
            {
                rf.seek(ai2[1]);
                rf.readFully(outFont, fontPtr, ai2[2]);
                fontPtr += ai2[2] + 3 & -4;
            }
        }

    }

    protected void createTableDirectory()
        throws IOException, DocumentException
    {
        tableDirectory = new HashMap();
        rf.seek(directoryOffset);
        int i = rf.readInt();
        if(i != 0x10000)
            throw new DocumentException(fileName + " is not a true type file.");
        int j = rf.readUnsignedShort();
        rf.skipBytes(6);
        for(int k = 0; k < j; k++)
        {
            String s = readStandardString(4);
            int ai[] = new int[3];
            ai[0] = rf.readInt();
            ai[1] = rf.readInt();
            ai[2] = rf.readInt();
            tableDirectory.put(s, ai);
        }

    }

    protected void readLoca()
        throws IOException, DocumentException
    {
        int ai[] = (int[])tableDirectory.get("head");
        if(ai == null)
            throw new DocumentException("Table 'head' does not exist in " + fileName);
        rf.seek(ai[1] + 51);
        locaShortTable = rf.readUnsignedShort() == 0;
        ai = (int[])tableDirectory.get("loca");
        if(ai == null)
            throw new DocumentException("Table 'loca' does not exist in " + fileName);
        rf.seek(ai[1]);
        if(locaShortTable)
        {
            int i = ai[2] / 2;
            locaTable = new int[i];
            for(int k = 0; k < i; k++)
                locaTable[k] = rf.readUnsignedShort() * 2;

        } else
        {
            int j = ai[2] / 4;
            locaTable = new int[j];
            for(int l = 0; l < j; l++)
                locaTable[l] = rf.readInt();

        }
    }

    protected void createNewGlyphTables()
        throws IOException
    {
        newLocaTable = new int[locaTable.length];
        int ai[] = new int[glyphsInList.size()];
        for(int i = 0; i < ai.length; i++)
            ai[i] = ((Integer)glyphsInList.get(i)).intValue();

        Arrays.sort(ai);
        int j = 0;
        for(int k = 0; k < ai.length; k++)
        {
            int i1 = ai[k];
            j += locaTable[i1 + 1] - locaTable[i1];
        }

        glyfTableRealSize = j;
        j = j + 3 & -4;
        newGlyfTable = new byte[j];
        int l = 0;
        int j1 = 0;
        for(int k1 = 0; k1 < newLocaTable.length; k1++)
        {
            newLocaTable[k1] = l;
            if(j1 >= ai.length || ai[j1] != k1)
                continue;
            j1++;
            newLocaTable[k1] = l;
            int l1 = locaTable[k1];
            int i2 = locaTable[k1 + 1] - l1;
            if(i2 > 0)
            {
                rf.seek(tableGlyphOffset + l1);
                rf.readFully(newGlyfTable, l, i2);
                l += i2;
            }
        }

    }

    protected void locaTobytes()
    {
        if(locaShortTable)
            locaTableRealSize = newLocaTable.length * 2;
        else
            locaTableRealSize = newLocaTable.length * 4;
        newLocaTableOut = new byte[locaTableRealSize + 3 & -4];
        outFont = newLocaTableOut;
        fontPtr = 0;
        for(int i = 0; i < newLocaTable.length; i++)
            if(locaShortTable)
                writeFontShort(newLocaTable[i] / 2);
            else
                writeFontInt(newLocaTable[i]);

    }

    protected void flatGlyphs()
        throws IOException, DocumentException
    {
        int ai[] = (int[])tableDirectory.get("glyf");
        if(ai == null)
            throw new DocumentException("Table 'glyf' does not exist in " + fileName);
        Integer integer = new Integer(0);
        if(!glyphsUsed.containsKey(integer))
        {
            glyphsUsed.put(integer, null);
            glyphsInList.add(integer);
        }
        tableGlyphOffset = ai[1];
        for(int i = 0; i < glyphsInList.size(); i++)
        {
            int j = ((Integer)glyphsInList.get(i)).intValue();
            checkGlyphComposite(j);
        }

    }

    protected void checkGlyphComposite(int i)
        throws IOException
    {
        int j = locaTable[i];
        if(j == locaTable[i + 1])
            return;
        rf.seek(tableGlyphOffset + j);
        short word0 = rf.readShort();
        if(word0 >= 0)
            return;
        rf.skipBytes(8);
        do
        {
            int k = rf.readUnsignedShort();
            Integer integer = new Integer(rf.readUnsignedShort());
            if(!glyphsUsed.containsKey(integer))
            {
                glyphsUsed.put(integer, null);
                glyphsInList.add(integer);
            }
            if((k & 0x20) == 0)
                return;
            int l;
            if((k & 1) != 0)
                l = 4;
            else
                l = 2;
            if((k & 8) != 0)
                l += 2;
            else
            if((k & 0x40) != 0)
                l += 4;
            if((k & 0x80) != 0)
                l += 8;
            rf.skipBytes(l);
        } while(true);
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

    protected void writeFontShort(int i)
    {
        outFont[fontPtr++] = (byte)(i >> 8);
        outFont[fontPtr++] = (byte)i;
    }

    protected void writeFontInt(int i)
    {
        outFont[fontPtr++] = (byte)(i >> 24);
        outFont[fontPtr++] = (byte)(i >> 16);
        outFont[fontPtr++] = (byte)(i >> 8);
        outFont[fontPtr++] = (byte)i;
    }

    protected void writeFontString(String s)
    {
        byte abyte0[] = PdfEncodings.convertToBytes(s, "Cp1252");
        System.arraycopy(abyte0, 0, outFont, fontPtr, abyte0.length);
        fontPtr += abyte0.length;
    }

    protected int calculateChecksum(byte abyte0[])
    {
        int i = abyte0.length / 4;
        int j = 0;
        int k = 0;
        int l = 0;
        int i1 = 0;
        int j1 = 0;
        for(int k1 = 0; k1 < i; k1++)
        {
            i1 += abyte0[j1++] & 0xff;
            l += abyte0[j1++] & 0xff;
            k += abyte0[j1++] & 0xff;
            j += abyte0[j1++] & 0xff;
        }

        return j + (k << 8) + (l << 16) + (i1 << 24);
    }

    static final String tableNamesSimple[] = {
        "cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", "prep"
    };
    static final String tableNamesCmap[] = {
        "cmap", "cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", "prep"
    };
    static final String tableNamesExtra[] = {
        "OS/2", "cmap", "cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", 
        "name, prep"
    };
    static final int entrySelectors[] = {
        0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 
        3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 
        4
    };
    static final int TABLE_CHECKSUM = 0;
    static final int TABLE_OFFSET = 1;
    static final int TABLE_LENGTH = 2;
    static final int HEAD_LOCA_FORMAT_OFFSET = 51;
    static final int ARG_1_AND_2_ARE_WORDS = 1;
    static final int WE_HAVE_A_SCALE = 8;
    static final int MORE_COMPONENTS = 32;
    static final int WE_HAVE_AN_X_AND_Y_SCALE = 64;
    static final int WE_HAVE_A_TWO_BY_TWO = 128;
    protected HashMap tableDirectory;
    protected RandomAccessFileOrArray rf;
    protected String fileName;
    protected boolean includeCmap;
    protected boolean includeExtras;
    protected boolean locaShortTable;
    protected int locaTable[];
    protected HashMap glyphsUsed;
    protected ArrayList glyphsInList;
    protected int tableGlyphOffset;
    protected int newLocaTable[];
    protected byte newLocaTableOut[];
    protected byte newGlyfTable[];
    protected int glyfTableRealSize;
    protected int locaTableRealSize;
    protected byte outFont[];
    protected int fontPtr;
    protected int directoryOffset;

}
