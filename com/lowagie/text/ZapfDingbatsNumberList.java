// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            List, ListItem, Chunk, Font, 
//            FontFactory

public class ZapfDingbatsNumberList extends List
{

    public ZapfDingbatsNumberList(int i)
    {
        super(true);
        type = i;
        float f = symbol.getFont().getSize();
        symbol.setFont(FontFactory.getFont("ZapfDingbats", f, 0));
        postSymbol = " ";
    }

    public ZapfDingbatsNumberList(int i, int j)
    {
        super(true, j);
        type = i;
        float f = symbol.getFont().getSize();
        symbol.setFont(FontFactory.getFont("ZapfDingbats", f, 0));
        postSymbol = " ";
    }

    public void setType(int i)
    {
        type = i;
    }

    public int getType()
    {
        return type;
    }

    public boolean add(Object obj)
    {
        if(obj instanceof ListItem)
        {
            ListItem listitem = (ListItem)obj;
            Chunk chunk = new Chunk(preSymbol, symbol.getFont());
            switch(type)
            {
            case 0: // '\0'
                chunk.append(String.valueOf((char)(first + this.list.size() + 171)));
                break;

            case 1: // '\001'
                chunk.append(String.valueOf((char)(first + this.list.size() + 181)));
                break;

            case 2: // '\002'
                chunk.append(String.valueOf((char)(first + this.list.size() + 191)));
                break;

            default:
                chunk.append(String.valueOf((char)(first + this.list.size() + 201)));
                break;
            }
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

    protected int type;
}
