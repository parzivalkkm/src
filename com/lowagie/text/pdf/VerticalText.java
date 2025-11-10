// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Chunk;
import com.lowagie.text.Phrase;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfChunk, PdfLine, PdfContentByte, PdfFont

public class VerticalText
{

    public VerticalText(PdfContentByte pdfcontentbyte)
    {
        chunks = new ArrayList();
        alignment = 0;
        currentChunkMarker = -1;
        text = pdfcontentbyte;
    }

    public void addText(Phrase phrase)
    {
        for(Iterator iterator = phrase.getChunks().iterator(); iterator.hasNext(); chunks.add(new PdfChunk((Chunk)iterator.next(), null)));
    }

    public void addText(Chunk chunk)
    {
        chunks.add(new PdfChunk(chunk, null));
    }

    public void setVerticalLayout(float f, float f1, float f2, int i, float f3)
    {
        startX = f;
        startY = f1;
        height = f2;
        maxLines = i;
        setLeading(f3);
    }

    public void setLeading(float f)
    {
        leading = f;
    }

    public float getLeading()
    {
        return leading;
    }

    protected PdfLine createLine(float f)
    {
        if(chunks.isEmpty())
            return null;
        splittedChunkText = null;
        currentStandbyChunk = null;
        PdfLine pdfline = new PdfLine(0.0F, f, alignment, 0.0F);
        for(currentChunkMarker = 0; currentChunkMarker < chunks.size(); currentChunkMarker++)
        {
            PdfChunk pdfchunk = (PdfChunk)chunks.get(currentChunkMarker);
            String s = pdfchunk.toString();
            currentStandbyChunk = pdfline.add(pdfchunk);
            if(currentStandbyChunk != null)
            {
                splittedChunkText = pdfchunk.toString();
                pdfchunk.setValue(s);
                return pdfline;
            }
        }

        return pdfline;
    }

    protected void shortenChunkArray()
    {
        if(currentChunkMarker < 0)
            return;
        if(currentChunkMarker >= chunks.size())
        {
            chunks.clear();
            return;
        }
        PdfChunk pdfchunk = (PdfChunk)chunks.get(currentChunkMarker);
        pdfchunk.setValue(splittedChunkText);
        chunks.set(currentChunkMarker, currentStandbyChunk);
        for(int i = currentChunkMarker - 1; i >= 0; i--)
            chunks.remove(i);

    }

    public int go()
    {
        return go(false);
    }

    public int go(boolean flag)
    {
        boolean flag1 = false;
        PdfContentByte pdfcontentbyte = null;
        if(text != null)
            pdfcontentbyte = text.getDuplicate();
        else
        if(!flag)
            throw new NullPointerException("VerticalText.go with simulate==false and text==null.");
        int i = 0;
        do
        {
            if(maxLines <= 0)
            {
                i = 2;
                if(chunks.isEmpty())
                    i |= 1;
                break;
            }
            if(chunks.isEmpty())
            {
                i = 1;
                break;
            }
            PdfLine pdfline = createLine(height);
            if(!flag && !flag1)
            {
                text.beginText();
                flag1 = true;
            }
            shortenChunkArray();
            if(!flag)
            {
                text.setTextMatrix(startX, startY - pdfline.indentLeft());
                writeLine(pdfline, text, pdfcontentbyte);
            }
            maxLines--;
            startX -= leading;
        } while(true);
        if(flag1)
        {
            text.endText();
            text.add(pdfcontentbyte);
        }
        return i;
    }

    void writeLine(PdfLine pdfline, PdfContentByte pdfcontentbyte, PdfContentByte pdfcontentbyte1)
    {
        PdfFont pdffont = null;
        Iterator iterator = pdfline.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PdfChunk pdfchunk = (PdfChunk)iterator.next();
            if(pdfchunk.font().compareTo(pdffont) != 0)
            {
                pdffont = pdfchunk.font();
                pdfcontentbyte.setFontAndSize(pdffont.getFont(), pdffont.size());
            }
            java.awt.Color color = pdfchunk.color();
            if(color != null)
                pdfcontentbyte.setColorFill(color);
            pdfcontentbyte.showText(pdfchunk.toString());
            if(color != null)
                pdfcontentbyte.resetRGBColorFill();
        } while(true);
    }

    public void setOrigin(float f, float f1)
    {
        startX = f;
        startY = f1;
    }

    public float getOriginX()
    {
        return startX;
    }

    public float getOriginY()
    {
        return startY;
    }

    public int getMaxLines()
    {
        return maxLines;
    }

    public void setMaxLines(int i)
    {
        maxLines = i;
    }

    public float getHeight()
    {
        return height;
    }

    public void setHeight(float f)
    {
        height = f;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public static final int NO_MORE_TEXT = 1;
    public static final int NO_MORE_COLUMN = 2;
    protected ArrayList chunks;
    protected PdfContentByte text;
    protected int alignment;
    protected int currentChunkMarker;
    protected PdfChunk currentStandbyChunk;
    protected String splittedChunkText;
    protected float leading;
    protected float startX;
    protected float startY;
    protected int maxLines;
    protected float height;
}
