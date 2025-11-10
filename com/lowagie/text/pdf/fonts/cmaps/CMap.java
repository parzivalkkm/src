// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.fonts.cmaps;

import java.io.IOException;
import java.util.*;

// Referenced classes of package com.lowagie.text.pdf.fonts.cmaps:
//            CodespaceRange

public class CMap
{

    public CMap()
    {
        codeSpaceRanges = new ArrayList();
        singleByteMappings = new HashMap();
        doubleByteMappings = new HashMap();
    }

    public boolean hasOneByteMappings()
    {
        return !singleByteMappings.isEmpty();
    }

    public boolean hasTwoByteMappings()
    {
        return !doubleByteMappings.isEmpty();
    }

    public String lookup(byte abyte0[], int i, int j)
    {
        String s = null;
        Object obj = null;
        if(j == 1)
        {
            Integer integer = new Integer((abyte0[i] + 256) % 256);
            s = (String)singleByteMappings.get(integer);
        } else
        if(j == 2)
        {
            int k = (abyte0[i] + 256) % 256;
            k <<= 8;
            k += (abyte0[i + 1] + 256) % 256;
            Integer integer1 = new Integer(k);
            s = (String)doubleByteMappings.get(integer1);
        }
        return s;
    }

    public void addMapping(byte abyte0[], String s)
        throws IOException
    {
        if(abyte0.length == 1)
            singleByteMappings.put(new Integer(abyte0[0]), s);
        else
        if(abyte0.length == 2)
        {
            int i = abyte0[0] & 0xff;
            i <<= 8;
            i |= abyte0[1] & 0xff;
            doubleByteMappings.put(new Integer(i), s);
        } else
        {
            throw new IOException("Mapping code should be 1 or two bytes and not " + abyte0.length);
        }
    }

    public void addCodespaceRange(CodespaceRange codespacerange)
    {
        codeSpaceRanges.add(codespacerange);
    }

    public List getCodeSpaceRanges()
    {
        return codeSpaceRanges;
    }

    private List codeSpaceRanges;
    private Map singleByteMappings;
    private Map doubleByteMappings;
}
