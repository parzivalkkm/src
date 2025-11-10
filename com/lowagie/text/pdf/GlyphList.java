// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.pdf.fonts.FontsResourceAnchor;
import java.io.*;
import java.util.HashMap;
import java.util.StringTokenizer;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont, PdfEncodings

public class GlyphList
{

    public GlyphList()
    {
    }

    public static int[] nameToUnicode(String s)
    {
        return (int[])names2unicode.get(s);
    }

    public static String unicodeToName(int i)
    {
        return (String)unicode2names.get(new Integer(i));
    }

    private static HashMap unicode2names;
    private static HashMap names2unicode;

    static 
    {
        unicode2names = new HashMap();
        names2unicode = new HashMap();
        InputStream inputstream = null;
        try
        {
            inputstream = BaseFont.getResourceStream("com/lowagie/text/pdf/fonts/glyphlist.txt", (new FontsResourceAnchor()).getClass().getClassLoader());
            if(inputstream == null)
            {
                String s = "glyphlist.txt not found as resource. (It must exist as resource in the package com.lowagie.text.pdf.fonts)";
                throw new Exception(s);
            }
            byte abyte0[] = new byte[1024];
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            do
            {
                int i = inputstream.read(abyte0);
                if(i < 0)
                    break;
                bytearrayoutputstream.write(abyte0, 0, i);
            } while(true);
            inputstream.close();
            inputstream = null;
            String s1 = PdfEncodings.convertToString(bytearrayoutputstream.toByteArray(), null);
            StringTokenizer stringtokenizer = new StringTokenizer(s1, "\r\n");
            do
            {
                if(!stringtokenizer.hasMoreTokens())
                    break;
                String s2 = stringtokenizer.nextToken();
                if(!s2.startsWith("#"))
                {
                    StringTokenizer stringtokenizer1 = new StringTokenizer(s2, " ;\r\n\t\f");
                    Object obj = null;
                    Object obj1 = null;
                    if(stringtokenizer1.hasMoreTokens())
                    {
                        String s3 = stringtokenizer1.nextToken();
                        if(stringtokenizer1.hasMoreTokens())
                        {
                            String s4 = stringtokenizer1.nextToken();
                            Integer integer = Integer.valueOf(s4, 16);
                            unicode2names.put(integer, s3);
                            names2unicode.put(s3, new int[] {
                                integer.intValue()
                            });
                        }
                    }
                }
            } while(true);
        }
        catch(Exception exception)
        {
            System.err.println("glyphlist.txt loading error: " + exception.getMessage());
        }
        finally
        {
            if(inputstream != null)
                try
                {
                    inputstream.close();
                }
                catch(Exception exception2) { }
        }
    }
}
