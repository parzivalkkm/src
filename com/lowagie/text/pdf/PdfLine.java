// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfChunk, PdfFont, BaseFont

public class PdfLine
{

    PdfLine(float f, float f1, int i, float f2)
    {
        listSymbol = null;
        newlineSplit = false;
        isRTL = false;
        left = f;
        width = f1 - f;
        originalWidth = width;
        alignment = i;
        height = f2;
        line = new ArrayList();
    }

    PdfLine(float f, float f1, float f2, int i, boolean flag, ArrayList arraylist, boolean flag1)
    {
        listSymbol = null;
        newlineSplit = false;
        isRTL = false;
        left = f;
        originalWidth = f1;
        width = f2;
        alignment = i;
        line = arraylist;
        newlineSplit = flag;
        isRTL = flag1;
    }

    PdfChunk add(PdfChunk pdfchunk)
    {
        if(pdfchunk == null || pdfchunk.toString().equals(""))
            return null;
        PdfChunk pdfchunk1 = pdfchunk.split(width);
        newlineSplit = pdfchunk.isNewlineSplit() || pdfchunk1 == null;
        if(pdfchunk.isTab())
        {
            Object aobj[] = (Object[])pdfchunk.getAttribute("TAB");
            float f = ((Float)aobj[1]).floatValue();
            boolean flag = ((Boolean)aobj[2]).booleanValue();
            if(flag && f < originalWidth - width)
                return pdfchunk;
            width = originalWidth - f;
            pdfchunk.adjustLeft(left);
            addToLine(pdfchunk);
        } else
        if(pdfchunk.length() > 0 || pdfchunk.isImage())
        {
            if(pdfchunk1 != null)
                pdfchunk.trimLastSpace();
            width -= pdfchunk.width();
            addToLine(pdfchunk);
        } else
        {
            if(line.size() < 1)
            {
                pdfchunk = pdfchunk1;
                pdfchunk1 = pdfchunk.truncate(width);
                width -= pdfchunk.width();
                if(pdfchunk.length() > 0)
                {
                    addToLine(pdfchunk);
                    return pdfchunk1;
                }
                if(pdfchunk1 != null)
                    addToLine(pdfchunk1);
                return null;
            }
            width += ((PdfChunk)line.get(line.size() - 1)).trimLastSpace();
        }
        return pdfchunk1;
    }

    private void addToLine(PdfChunk pdfchunk)
    {
        if(pdfchunk.changeLeading && pdfchunk.isImage())
        {
            float f = pdfchunk.getImage().getScaledHeight() + pdfchunk.getImageOffsetY();
            if(f > height)
                height = f;
        }
        line.add(pdfchunk);
    }

    public int size()
    {
        return line.size();
    }

    public Iterator iterator()
    {
        return line.iterator();
    }

    float height()
    {
        return height;
    }

    float indentLeft()
    {
        if(isRTL)
        {
            switch(alignment)
            {
            case 0: // '\0'
                return left + width;

            case 1: // '\001'
                return left + width / 2.0F;
            }
            return left;
        }
        switch(alignment)
        {
        case 2: // '\002'
            return left + width;

        case 1: // '\001'
            return left + width / 2.0F;
        }
        return left;
    }

    public boolean hasToBeJustified()
    {
        return (alignment == 3 || alignment == 8) && width != 0.0F;
    }

    public void resetAlignment()
    {
        if(alignment == 3)
            alignment = 0;
    }

    void setExtraIndent(float f)
    {
        left += f;
        width -= f;
    }

    float widthLeft()
    {
        return width;
    }

    int numberOfSpaces()
    {
        String s = toString();
        int i = s.length();
        int j = 0;
        for(int k = 0; k < i; k++)
            if(s.charAt(k) == ' ')
                j++;

        return j;
    }

    public void setListItem(ListItem listitem)
    {
        listSymbol = listitem.getListSymbol();
        symbolIndent = listitem.getIndentationLeft();
    }

    public Chunk listSymbol()
    {
        return listSymbol;
    }

    public float listIndent()
    {
        return symbolIndent;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        for(Iterator iterator1 = line.iterator(); iterator1.hasNext(); stringbuffer.append(((PdfChunk)iterator1.next()).toString()));
        return stringbuffer.toString();
    }

    public int GetLineLengthUtf32()
    {
        int i = 0;
        for(Iterator iterator1 = line.iterator(); iterator1.hasNext();)
            i += ((PdfChunk)iterator1.next()).lengthUtf32();

        return i;
    }

    public boolean isNewlineSplit()
    {
        return newlineSplit && alignment != 8;
    }

    public int getLastStrokeChunk()
    {
        int i = line.size() - 1;
        do
        {
            if(i < 0)
                break;
            PdfChunk pdfchunk = (PdfChunk)line.get(i);
            if(pdfchunk.isStroked())
                break;
            i--;
        } while(true);
        return i;
    }

    public PdfChunk getChunk(int i)
    {
        if(i < 0 || i >= line.size())
            return null;
        else
            return (PdfChunk)line.get(i);
    }

    public float getOriginalWidth()
    {
        return originalWidth;
    }

    float[] getMaxSize()
    {
        float f = 0.0F;
        float f1 = -10000F;
        for(int i = 0; i < line.size(); i++)
        {
            PdfChunk pdfchunk = (PdfChunk)line.get(i);
            if(!pdfchunk.isImage())
                f = Math.max(pdfchunk.font().size(), f);
            else
                f1 = Math.max(pdfchunk.getImage().getScaledHeight() + pdfchunk.getImageOffsetY(), f1);
        }

        return (new float[] {
            f, f1
        });
    }

    boolean isRTL()
    {
        return isRTL;
    }

    int getSeparatorCount()
    {
        int i = 0;
        Iterator iterator1 = line.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            PdfChunk pdfchunk = (PdfChunk)iterator1.next();
            if(pdfchunk.isTab())
                return 0;
            if(pdfchunk.isHorizontalSeparator())
                i++;
        } while(true);
        return i;
    }

    public float getWidthCorrected(float f, float f1)
    {
        float f2 = 0.0F;
        for(int i = 0; i < line.size(); i++)
        {
            PdfChunk pdfchunk = (PdfChunk)line.get(i);
            f2 += pdfchunk.getWidthCorrected(f, f1);
        }

        return f2;
    }

    public float getAscender()
    {
        float f = 0.0F;
        for(int i = 0; i < line.size(); i++)
        {
            PdfChunk pdfchunk = (PdfChunk)line.get(i);
            if(pdfchunk.isImage())
            {
                f = Math.max(f, pdfchunk.getImage().getScaledHeight() + pdfchunk.getImageOffsetY());
            } else
            {
                PdfFont pdffont = pdfchunk.font();
                f = Math.max(f, pdffont.getFont().getFontDescriptor(1, pdffont.size()));
            }
        }

        return f;
    }

    public float getDescender()
    {
        float f = 0.0F;
        for(int i = 0; i < line.size(); i++)
        {
            PdfChunk pdfchunk = (PdfChunk)line.get(i);
            if(pdfchunk.isImage())
            {
                f = Math.min(f, pdfchunk.getImageOffsetY());
            } else
            {
                PdfFont pdffont = pdfchunk.font();
                f = Math.min(f, pdffont.getFont().getFontDescriptor(3, pdffont.size()));
            }
        }

        return f;
    }

    protected ArrayList line;
    protected float left;
    protected float width;
    protected int alignment;
    protected float height;
    protected Chunk listSymbol;
    protected float symbolIndent;
    protected boolean newlineSplit;
    protected float originalWidth;
    protected boolean isRTL;
}
