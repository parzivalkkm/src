// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.factories.GreekAlphabetFactory;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            List, ListItem, Chunk, Font, 
//            FontFactory

public class GreekList extends List
{

    public GreekList()
    {
        super(true);
        setGreekFont();
    }

    public GreekList(int i)
    {
        super(true, i);
        setGreekFont();
    }

    public GreekList(boolean flag, int i)
    {
        super(true, i);
        lowercase = flag;
        setGreekFont();
    }

    protected void setGreekFont()
    {
        float f = symbol.getFont().getSize();
        symbol.setFont(FontFactory.getFont("Symbol", f, 0));
    }

    public boolean add(Object obj)
    {
        if(obj instanceof ListItem)
        {
            ListItem listitem = (ListItem)obj;
            Chunk chunk = new Chunk(preSymbol, symbol.getFont());
            chunk.append(GreekAlphabetFactory.getString(first + this.list.size(), lowercase));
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
}
