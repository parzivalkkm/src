// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.DocumentException;
import java.io.IOException;
import java.util.HashMap;

// Referenced classes of package com.lowagie.text.pdf:
//            TrueTypeFont, RandomAccessFileOrArray

class EnumerateTTC extends TrueTypeFont
{

    EnumerateTTC(String s)
        throws DocumentException, IOException
    {
        fileName = s;
        rf = new RandomAccessFileOrArray(s);
        findNames();
    }

    EnumerateTTC(byte abyte0[])
        throws DocumentException, IOException
    {
        fileName = "Byte array TTC";
        rf = new RandomAccessFileOrArray(abyte0);
        findNames();
    }

    void findNames()
        throws DocumentException, IOException
    {
        tables = new HashMap();
        try
        {
            String s = readStandardString(4);
            if(!s.equals("ttcf"))
                throw new DocumentException(fileName + " is not a valid TTC file.");
            rf.skipBytes(4);
            int i = rf.readInt();
            names = new String[i];
            int j = rf.getFilePointer();
            for(int k = 0; k < i; k++)
            {
                tables.clear();
                rf.seek(j);
                rf.skipBytes(k * 4);
                directoryOffset = rf.readInt();
                rf.seek(directoryOffset);
                if(rf.readInt() != 0x10000)
                    throw new DocumentException(fileName + " is not a valid TTF file.");
                int l = rf.readUnsignedShort();
                rf.skipBytes(6);
                for(int i1 = 0; i1 < l; i1++)
                {
                    String s1 = readStandardString(4);
                    rf.skipBytes(4);
                    int ai[] = new int[2];
                    ai[0] = rf.readInt();
                    ai[1] = rf.readInt();
                    tables.put(s1, ai);
                }

                names[k] = getBaseFont();
            }

        }
        finally
        {
            if(rf != null)
                rf.close();
        }
    }

    String[] getNames()
    {
        return names;
    }

    protected String names[];
}
