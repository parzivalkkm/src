// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PajekContext.java

package org.graphstream.stream.file.pajek;

import java.util.Locale;
import org.graphstream.util.parser.ParseException;
import org.graphstream.util.parser.Token;

// Referenced classes of package org.graphstream.stream.file.pajek:
//            Graphics

class EdgeGraphics extends Graphics
{

    EdgeGraphics()
    {
    }

    public void addKey(String key, String value, Token tk)
        throws ParseException
    {
        if(key.equals("w"))
            graphics.append(String.format(Locale.US, "size: %fpx;", new Object[] {
                Double.valueOf(getReal(value, tk))
            }));
        else
        if(key.equals("c"))
            graphics.append(String.format("fill-color: %s;", new Object[] {
                value
            }));
        else
        if(key.equals("s"))
        {
            double s = getReal(value, tk);
            graphics.append(String.format("arrow-size: %spx, %spx;", new Object[] {
                Double.valueOf(s * 5D), Double.valueOf(s * 3D)
            }));
        } else
        if(!key.equals("l") && !key.equals("p"))
            if(key.equals("lc"))
                graphics.append(String.format("text-color: %s;", new Object[] {
                    value
                }));
            else
            if(key.equals("fos"))
                graphics.append(String.format("text-size: %d;", new Object[] {
                    Integer.valueOf(getInt(value, tk))
                }));
            else
            if(key.equals("font"))
                graphics.append(String.format("text-font: %s;", new Object[] {
                    value
                }));
    }
}
