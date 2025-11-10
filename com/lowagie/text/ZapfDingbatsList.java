// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            List, ListItem, Chunk, Font, 
//            FontFactory

public class ZapfDingbatsList extends List
{

    public ZapfDingbatsList(int i)
    {
        super(true);
        zn = i;
        float f = symbol.getFont().getSize();
        symbol.setFont(FontFactory.getFont("ZapfDingbats", f, 0));
        postSymbol = " ";
    }

    public ZapfDingbatsList(int i, int j)
    {
        super(true, j);
        zn = i;
        float f = symbol.getFont().getSize();
        symbol.setFont(FontFactory.getFont("ZapfDingbats", f, 0));
        postSymbol = " ";
    }

    public void setCharNumber(int i)
    {
        zn = i;
    }

    public int getCharNumber()
    {
        return zn;
    }

    public boolean add(Object obj)
    {
        if(obj instanceof ListItem)
        {
            ListItem listitem = (ListItem)obj;
            Chunk chunk = new Chunk(preSymbol, symbol.getFont());
            chunk.append(String.valueOf((char)zn));
            chunk.append(postSymbol);
            listitem.setListSymbol(chunk);
            listitem.setIndentationLeft(symbolIndent, autoindent);
            listitem.setIndentationRight(0.0F);
            this.list.add(listitem);
        } else
        {
            if(obj instanceof List)
            {
                List list = (List)obj;
                list.setIndentationLeft(list.getIndentationLeft() + symbolIndent);
                first--;
                return this.list.add(list);
            }
            if(obj instanceof String)
                return add(new ListItem((String)obj));
        }
        return false;
    }

    protected int zn;
}
