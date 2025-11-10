// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumbEscapeHandler.java

package com.sun.xml.bind.marshaller;

import java.io.IOException;
import java.io.Writer;

// Referenced classes of package com.sun.xml.bind.marshaller:
//            CharacterEscapeHandler

public class DumbEscapeHandler
    implements CharacterEscapeHandler
{

    private DumbEscapeHandler()
    {
    }

    public void escape(char ch[], int start, int length, boolean isAttVal, Writer out)
        throws IOException
    {
        int limit = start + length;
        for(int i = start; i < limit; i++)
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
                if(isAttVal)
                    out.write("&quot;");
                else
                    out.write(34);
                break;

            default:
                if(ch[i] > '\177')
                {
                    out.write("&#");
                    out.write(Integer.toString(ch[i]));
                    out.write(59);
                } else
                {
                    out.write(ch[i]);
                }
                break;
            }

    }

    public static final CharacterEscapeHandler theInstance = new DumbEscapeHandler();

}
