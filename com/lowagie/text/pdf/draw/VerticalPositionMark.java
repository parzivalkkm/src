// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.draw;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfContentByte;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf.draw:
//            DrawInterface

public class VerticalPositionMark
    implements DrawInterface, Element
{

    public VerticalPositionMark()
    {
        drawInterface = null;
        offset = 0.0F;
    }

    public VerticalPositionMark(DrawInterface drawinterface, float f)
    {
        drawInterface = null;
        offset = 0.0F;
        drawInterface = drawinterface;
        offset = f;
    }

    public void draw(PdfContentByte pdfcontentbyte, float f, float f1, float f2, float f3, float f4)
    {
        if(drawInterface != null)
            drawInterface.draw(pdfcontentbyte, f, f1, f2, f3, f4 + offset);
    }

    public boolean process(ElementListener elementlistener)
    {
        try
        {
            return elementlistener.add(this);
        }
        catch(DocumentException documentexception)
        {
            return false;
        }
    }

    public int type()
    {
        return 55;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return false;
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        arraylist.add(new Chunk(this, true));
        return arraylist;
    }

    public DrawInterface getDrawInterface()
    {
        return drawInterface;
    }

    public void setDrawInterface(DrawInterface drawinterface)
    {
        drawInterface = drawinterface;
    }

    public float getOffset()
    {
        return offset;
    }

    public void setOffset(float f)
    {
        offset = f;
    }

    protected DrawInterface drawInterface;
    protected float offset;
}
