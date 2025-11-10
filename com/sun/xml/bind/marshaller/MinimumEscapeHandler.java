// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MinimumEscapeHandler.java

package com.sun.xml.bind.marshaller;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            CharacterEscapeHandler

public class MinimumEscapeHandler
    implements CharacterEscapeHandler
{

    private MinimumEscapeHandler()
    {
    }

    public void escape(char ch[], int start, int length, boolean isAttVal, Writer out)
        throws IOException
    {
        int limit = start + length;
        for(int i = start; i < limit; i++)
        {
            char c = ch[i];
            if(c != '&' && c != '<' && c != '>' && c != '\r' && (c != '\n' || !isAttVal) && (c != '"' || !isAttVal))
                continue;
            if(i != start)
                out.write(ch, start, i - start);
            start = i + 1;
            switch(ch[i])
            {
            case 38: // '&'
                out.write("&amp;");
                break;

            case 60: // '<'
                out.write("&lt;");
                break;

            case 62: // '>'
                out.write("&gt;");
                break;

            case 34: // '"'
                out.write("&quot;");
                break;

            case 10: // '\n'
            case 13: // '\r'
                out.write("&#");
                out.write(Integer.toString(c));
                out.write(59);
                break;

            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Cannot escape: '").append(c).append("'").toString());
            }
        }

        if(start != limit)
            out.write(ch, start, limit - start);
    }

    public static final CharacterEscapeHandler theInstance = new MinimumEscapeHandler();

}
