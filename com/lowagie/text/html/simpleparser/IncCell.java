// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import com.lowagie.text.*;
import com.lowagie.text.html.Markup;
import com.lowagie.text.pdf.PdfPCell;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.html.simpleparser:
//            ChainedProperties

public class IncCell
    implements TextElementArray
{

    public IncCell(String s, ChainedProperties chainedproperties)
    {
        chunks = new ArrayList();
        cell = new PdfPCell((Phrase)null);
        String s1 = chainedproperties.getProperty("colspan");
        if(s1 != null)
            cell.setColspan(Integer.parseInt(s1));
        s1 = chainedproperties.getProperty("align");
        if(s.equals("th"))
            cell.setHorizontalAlignment(1);
        if(s1 != null)
            if("center".equalsIgnoreCase(s1))
                cell.setHorizontalAlignment(1);
            else
            if("right".equalsIgnoreCase(s1))
                cell.setHorizontalAlignment(2);
            else
            if("left".equalsIgnoreCase(s1))
                cell.setHorizontalAlignment(0);
            else
            if("justify".equalsIgnoreCase(s1))
                cell.setHorizontalAlignment(3);
        s1 = chainedproperties.getProperty("valign");
        cell.setVerticalAlignment(5);
        if(s1 != null)
            if("top".equalsIgnoreCase(s1))
                cell.setVerticalAlignment(4);
            else
            if("bottom".equalsIgnoreCase(s1))
                cell.setVerticalAlignment(6);
        s1 = chainedproperties.getProperty("border");
        float f = 0.0F;
        if(s1 != null)
            f = Float.parseFloat(s1);
        cell.setBorderWidth(f);
        s1 = chainedproperties.getProperty("cellpadding");
        if(s1 != null)
            cell.setPadding(Float.parseFloat(s1));
        cell.setUseDescender(true);
        s1 = chainedproperties.getProperty("bgcolor");
        cell.setBackgroundColor(Markup.decodeColor(s1));
    }

    public boolean add(Object obj)
    {
        if(!(obj instanceof Element))
        {
            return false;
        } else
        {
            cell.addElement((Element)obj);
            return true;
        }
    }

    public ArrayList getChunks()
    {
        return chunks;
    }

    public boolean process(ElementListener elementlistener)
    {
        return true;
    }

    public int type()
    {
        return 30;
    }

    public PdfPCell getCell()
    {
        return cell;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
    }

    private ArrayList chunks;
    private PdfPCell cell;
}
