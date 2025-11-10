// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraphUtility.java

package soot.util.dot;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DotGraphUtility
{

    public DotGraphUtility()
    {
    }

    public static String replaceQuotes(String original)
    {
        byte ord[];
        int quotes;
        boolean escapeActive;
        byte abyte0[];
        int k;
        int l;
        ord = original.getBytes();
        quotes = 0;
        escapeActive = false;
        abyte0 = ord;
        k = abyte0.length;
        l = 0;
_L3:
        if(l >= k) goto _L2; else goto _L1
_L1:
        byte element = abyte0[l];
        switch(element)
        {
        case 92: // '\\'
            escapeActive = true;
            continue; /* Loop/switch isn't completed */

        case 34: // '"'
            quotes++;
            if(escapeActive)
                quotes++;
            break;
        }
        escapeActive = false;
        l++;
        if(true) goto _L3; else goto _L2
_L2:
        if(quotes == 0)
            return original;
        byte newsrc[] = new byte[ord.length + quotes];
        int i = 0;
        int j = 0;
        for(int n = ord.length; i < n;)
        {
            if(ord[i] == 34)
            {
                if(i > 0 && ord[i - 1] == 92)
                    newsrc[j++] = 92;
                newsrc[j++] = 92;
            }
            newsrc[j] = ord[i];
            i++;
            j++;
        }

        return new String(newsrc);
    }

    public static String replaceReturns(String original)
    {
        byte ord[] = original.getBytes();
        int quotes = 0;
        byte newsrc[] = ord;
        int i = newsrc.length;
        for(int k = 0; k < i; k++)
        {
            byte element = newsrc[k];
            if(element == 10)
                quotes++;
        }

        if(quotes == 0)
            return original;
        newsrc = new byte[ord.length + quotes];
        i = 0;
        int j = 0;
        for(int n = ord.length; i < n;)
        {
            if(ord[i] == 10)
            {
                newsrc[j++] = 92;
                newsrc[j] = 110;
            } else
            {
                newsrc[j] = ord[i];
            }
            i++;
            j++;
        }

        return new String(newsrc);
    }

    public static void renderLine(OutputStream out, String content, int indent)
        throws IOException
    {
        char indentChars[] = new char[indent];
        Arrays.fill(indentChars, ' ');
        StringBuilder sb = new StringBuilder();
        sb.append(indentChars).append(content).append('\n');
        out.write(sb.toString().getBytes());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/dot/DotGraphUtility);

}
