// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            BaseFont

public class FontSelector
{

    public FontSelector()
    {
        fonts = new ArrayList();
    }

    public void addFont(Font font)
    {
        if(font.getBaseFont() != null)
        {
            fonts.add(font);
            return;
        } else
        {
            BaseFont basefont = font.getCalculatedBaseFont(true);
            Font font1 = new Font(basefont, font.getSize(), font.getCalculatedStyle(), font.getColor());
            fonts.add(font1);
            return;
        }
    }

    public Phrase process(String s)
    {
        int i = fonts.size();
        if(i == 0)
            throw new IndexOutOfBoundsException("No font is defined.");
        char ac[] = s.toCharArray();
        int j = ac.length;
        StringBuffer stringbuffer = new StringBuffer();
        Object obj = null;
        int k = -1;
        Phrase phrase = new Phrase();
label0:
        for(int l = 0; l < j; l++)
        {
            char c = ac[l];
            if(c == '\n' || c == '\r')
            {
                stringbuffer.append(c);
                continue;
            }
            if(Utilities.isSurrogatePair(ac, l))
            {
                int i1 = Utilities.convertToUtf32(ac, l);
                int k1 = 0;
                do
                {
                    if(k1 >= i)
                        continue label0;
                    Font font = (Font)fonts.get(k1);
                    if(font.getBaseFont().charExists(i1))
                    {
                        if(k != k1)
                        {
                            if(stringbuffer.length() > 0 && k != -1)
                            {
                                Chunk chunk2 = new Chunk(stringbuffer.toString(), (Font)fonts.get(k));
                                phrase.add(chunk2);
                                stringbuffer.setLength(0);
                            }
                            k = k1;
                        }
                        stringbuffer.append(c);
                        stringbuffer.append(ac[++l]);
                        continue label0;
                    }
                    k1++;
                } while(true);
            }
            int j1 = 0;
            do
            {
                if(j1 >= i)
                    continue label0;
                Font font1 = (Font)fonts.get(j1);
                if(font1.getBaseFont().charExists(c))
                {
                    if(k != j1)
                    {
                        if(stringbuffer.length() > 0 && k != -1)
                        {
                            Chunk chunk1 = new Chunk(stringbuffer.toString(), (Font)fonts.get(k));
                            phrase.add(chunk1);
                            stringbuffer.setLength(0);
                        }
                        k = j1;
                    }
                    stringbuffer.append(c);
                    continue label0;
                }
                j1++;
            } while(true);
        }

        if(stringbuffer.length() > 0)
        {
            Chunk chunk = new Chunk(stringbuffer.toString(), (Font)fonts.get(k != -1 ? k : 0));
            phrase.add(chunk);
        }
        return phrase;
    }

    protected ArrayList fonts;
}
