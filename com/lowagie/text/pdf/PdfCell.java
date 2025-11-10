// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfLine, PdfChunk, PdfAction

public class PdfCell extends Rectangle
{

    public PdfCell(Cell cell, int i, float f, float f1, float f2, float f3, float f4)
    {
        super(f, f2, f1, f2);
        header = false;
        contentHeight = 0.0F;
        cloneNonPositionParameters(cell);
        cellpadding = f4;
        cellspacing = f3;
        verticalAlignment = cell.getVerticalAlignment();
        useAscender = cell.isUseAscender();
        useDescender = cell.isUseDescender();
        useBorderPadding = cell.isUseBorderPadding();
        lines = new ArrayList();
        images = new ArrayList();
        leading = cell.getLeading();
        int j = cell.getHorizontalAlignment();
        f += f3 + f4;
        f1 -= f3 + f4;
        f += getBorderWidthInside(4);
        f1 -= getBorderWidthInside(8);
        contentHeight = 0.0F;
        rowspan = cell.getRowspan();
        Iterator iterator = cell.getElements();
        do
        {
            if(iterator.hasNext())
            {
                Element element = (Element)iterator.next();
                switch(element.type())
                {
                case 32: // ' '
                case 33: // '!'
                case 34: // '"'
                case 35: // '#'
                case 36: // '$'
                    addImage((Image)element, f, f1, 0.4F * leading, j);
                    break;

                case 14: // '\016'
                    if(line != null && line.size() > 0)
                    {
                        line.resetAlignment();
                        addLine(line);
                    }
                    addList((List)element, f, f1, j);
                    line = new PdfLine(f, f1, j, leading);
                    break;

                default:
                    ArrayList arraylist = new ArrayList();
                    processActions(element, null, arraylist);
                    int k = 0;
                    float f7 = leading;
                    float f8 = f;
                    float f10 = f1;
                    if(element instanceof Phrase)
                        f7 = ((Phrase)element).getLeading();
                    if(element instanceof Paragraph)
                    {
                        Paragraph paragraph = (Paragraph)element;
                        f8 += paragraph.getIndentationLeft();
                        f10 -= paragraph.getIndentationRight();
                    }
                    if(line == null)
                        line = new PdfLine(f8, f10, j, f7);
                    ArrayList arraylist1 = element.getChunks();
                    if(arraylist1.isEmpty())
                    {
                        addLine(line);
                        line = new PdfLine(f8, f10, j, f7);
                    } else
                    {
                        for(Iterator iterator1 = arraylist1.iterator(); iterator1.hasNext();)
                        {
                            Chunk chunk = (Chunk)iterator1.next();
                            PdfChunk pdfchunk = new PdfChunk(chunk, (PdfAction)arraylist.get(k++));
                            PdfChunk pdfchunk1;
                            while((pdfchunk1 = line.add(pdfchunk)) != null) 
                            {
                                addLine(line);
                                line = new PdfLine(f8, f10, j, f7);
                                pdfchunk = pdfchunk1;
                            }
                        }

                    }
                    switch(element.type())
                    {
                    case 12: // '\f'
                    case 13: // '\r'
                    case 16: // '\020'
                        line.resetAlignment();
                        flushCurrentLine();
                        break;
                    }
                    break;
                }
                continue;
            }
            flushCurrentLine();
            if(lines.size() > cell.getMaxLines())
            {
                for(; lines.size() > cell.getMaxLines(); removeLine(lines.size() - 1));
                if(cell.getMaxLines() > 0)
                {
                    String s = cell.getShowTruncation();
                    if(s != null && s.length() > 0)
                    {
                        lastLine = (PdfLine)lines.get(lines.size() - 1);
                        if(lastLine.size() >= 0)
                        {
                            PdfChunk pdfchunk2 = lastLine.getChunk(lastLine.size() - 1);
                            for(float f9 = (new PdfChunk(s, pdfchunk2)).width(); pdfchunk2.toString().length() > 0 && pdfchunk2.width() + f9 > f1 - f; pdfchunk2.setValue(pdfchunk2.toString().substring(0, pdfchunk2.length() - 1)));
                            pdfchunk2.setValue(pdfchunk2.toString() + s);
                        } else
                        {
                            lastLine.add(new PdfChunk(new Chunk(s), null));
                        }
                    }
                }
            }
            if(useDescender && lastLine != null)
                contentHeight -= lastLine.getDescender();
            if(!lines.isEmpty())
            {
                firstLine = (PdfLine)lines.get(0);
                float f5 = firstLineRealHeight();
                contentHeight -= firstLine.height();
                firstLine.height = f5;
                contentHeight += f5;
            }
            float f6 = f2 - contentHeight - 2.0F * cellpadding() - 2.0F * cellspacing();
            f6 -= getBorderWidthInside(1) + getBorderWidthInside(2);
            setBottom(f6);
            rownumber = i;
            break;
        } while(true);
    }

    private void addList(List list, float f, float f1, int i)
    {
        ArrayList arraylist = new ArrayList();
        processActions(list, null, arraylist);
        int j = 0;
        Iterator iterator = list.getItems().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Element element = (Element)iterator.next();
            switch(element.type())
            {
            case 15: // '\017'
                ListItem listitem = (ListItem)element;
                line = new PdfLine(f + listitem.getIndentationLeft(), f1, i, listitem.getLeading());
                line.setListItem(listitem);
                Iterator iterator1 = listitem.getChunks().iterator();
                while(iterator1.hasNext()) 
                {
                    PdfChunk pdfchunk1;
                    for(PdfChunk pdfchunk = new PdfChunk((Chunk)iterator1.next(), (PdfAction)arraylist.get(j++)); (pdfchunk1 = line.add(pdfchunk)) != null; pdfchunk = pdfchunk1)
                    {
                        addLine(line);
                        line = new PdfLine(f + listitem.getIndentationLeft(), f1, i, listitem.getLeading());
                    }

                    line.resetAlignment();
                    addLine(line);
                    line = new PdfLine(f + listitem.getIndentationLeft(), f1, i, leading);
                }
                break;

            case 14: // '\016'
                List list1 = (List)element;
                addList(list1, f + list1.getIndentationLeft(), f1, i);
                break;
            }
        } while(true);
    }

    public void setBottom(float f)
    {
        super.setBottom(f);
        float f1 = firstLineRealHeight();
        float f2 = ury - f;
        float f3 = cellpadding() * 2.0F + cellspacing() * 2.0F;
        f3 += getBorderWidthInside(1) + getBorderWidthInside(2);
        float f4 = f2 - f3;
        float f5 = 0.0F;
        switch(verticalAlignment)
        {
        case 6: // '\006'
            f5 = f4 - contentHeight;
            break;

        case 5: // '\005'
            f5 = (f4 - contentHeight) / 2.0F;
            break;

        default:
            f5 = 0.0F;
            break;
        }
        f5 += cellpadding() + cellspacing();
        f5 += getBorderWidthInside(1);
        if(firstLine != null)
            firstLine.height = f1 + f5;
    }

    public float getLeft()
    {
        return super.getLeft(cellspacing);
    }

    public float getRight()
    {
        return super.getRight(cellspacing);
    }

    public float getTop()
    {
        return super.getTop(cellspacing);
    }

    public float getBottom()
    {
        return super.getBottom(cellspacing);
    }

    private void addLine(PdfLine pdfline)
    {
        lines.add(pdfline);
        contentHeight += pdfline.height();
        lastLine = pdfline;
        line = null;
    }

    private PdfLine removeLine(int i)
    {
        PdfLine pdfline = (PdfLine)lines.remove(i);
        contentHeight -= pdfline.height();
        if(i == 0 && !lines.isEmpty())
        {
            firstLine = (PdfLine)lines.get(0);
            float f = firstLineRealHeight();
            contentHeight -= firstLine.height();
            firstLine.height = f;
            contentHeight += f;
        }
        return pdfline;
    }

    private void flushCurrentLine()
    {
        if(line != null && line.size() > 0)
            addLine(line);
    }

    private float firstLineRealHeight()
    {
        float f = 0.0F;
        if(firstLine != null)
        {
            PdfChunk pdfchunk = firstLine.getChunk(0);
            if(pdfchunk != null)
            {
                Image image = pdfchunk.getImage();
                if(image != null)
                    f = firstLine.getChunk(0).getImage().getScaledHeight();
                else
                    f = useAscender ? firstLine.getAscender() : leading;
            }
        }
        return f;
    }

    private float getBorderWidthInside(int i)
    {
        float f = 0.0F;
        if(useBorderPadding)
        {
            switch(i)
            {
            case 4: // '\004'
                f = getBorderWidthLeft();
                break;

            case 8: // '\b'
                f = getBorderWidthRight();
                break;

            case 1: // '\001'
                f = getBorderWidthTop();
                break;

            default:
                f = getBorderWidthBottom();
                break;
            }
            if(!isUseVariableBorders())
                f /= 2.0F;
        }
        return f;
    }

    private float addImage(Image image, float f, float f1, float f2, int i)
    {
        Image image1 = Image.getInstance(image);
        if(image1.getScaledWidth() > f1 - f)
            image1.scaleToFit(f1 - f, 3.402823E+038F);
        flushCurrentLine();
        if(line == null)
            line = new PdfLine(f, f1, i, leading);
        PdfLine pdfline = line;
        f1 -= f;
        f = 0.0F;
        if((image1.getAlignment() & 2) == 2)
            f = f1 - image1.getScaledWidth();
        else
        if((image1.getAlignment() & 1) == 1)
            f += (f1 - f - image1.getScaledWidth()) / 2.0F;
        Chunk chunk = new Chunk(image1, f, 0.0F);
        pdfline.add(new PdfChunk(chunk, null));
        addLine(pdfline);
        return pdfline.height();
    }

    public ArrayList getLines(float f, float f1)
    {
        float f3 = Math.min(getTop(), f);
        setTop(f3 + cellspacing);
        ArrayList arraylist = new ArrayList();
        if(getTop() < f1)
            return arraylist;
        int i = lines.size();
        boolean flag = true;
        for(int k = 0; k < i && flag; k++)
        {
            line = (PdfLine)lines.get(k);
            float f2 = line.height();
            f3 -= f2;
            if(f3 > f1 + cellpadding + getBorderWidthInside(2))
                arraylist.add(line);
            else
                flag = false;
        }

        float f4 = 0.0F;
        if(!header)
            if(flag)
            {
                lines = new ArrayList();
                contentHeight = 0.0F;
            } else
            {
                int j = arraylist.size();
                for(int l = 0; l < j; l++)
                {
                    line = removeLine(0);
                    f4 += line.height();
                }

            }
        if(f4 > 0.0F)
        {
            Image image;
            for(Iterator iterator = images.iterator(); iterator.hasNext(); image.setAbsolutePosition(image.getAbsoluteX(), image.getAbsoluteY() - f4 - leading))
                image = (Image)iterator.next();

        }
        return arraylist;
    }

    public ArrayList getImages(float f, float f1)
    {
        if(getTop() < f1)
            return new ArrayList();
        f = Math.min(getTop(), f);
        ArrayList arraylist = new ArrayList();
        Iterator iterator = images.iterator();
        do
        {
            if(!iterator.hasNext() || header)
                break;
            Image image = (Image)iterator.next();
            float f2 = image.getAbsoluteY();
            if(f - f2 > f1 + cellpadding)
            {
                image.setAbsolutePosition(image.getAbsoluteX(), f - f2);
                arraylist.add(image);
                iterator.remove();
            }
        } while(true);
        return arraylist;
    }

    boolean isHeader()
    {
        return header;
    }

    void setHeader()
    {
        header = true;
    }

    boolean mayBeRemoved()
    {
        return header || lines.isEmpty() && images.isEmpty();
    }

    public int size()
    {
        return lines.size();
    }

    private float remainingLinesHeight()
    {
        if(lines.isEmpty())
            return 0.0F;
        float f = 0.0F;
        int i = lines.size();
        for(int j = 0; j < i; j++)
        {
            PdfLine pdfline = (PdfLine)lines.get(j);
            f += pdfline.height();
        }

        return f;
    }

    public float remainingHeight()
    {
        float f = 0.0F;
        for(Iterator iterator = images.iterator(); iterator.hasNext();)
        {
            Image image = (Image)iterator.next();
            f += image.getScaledHeight();
        }

        return remainingLinesHeight() + cellspacing + 2.0F * cellpadding + f;
    }

    public float leading()
    {
        return leading;
    }

    public int rownumber()
    {
        return rownumber;
    }

    public int rowspan()
    {
        return rowspan;
    }

    public float cellspacing()
    {
        return cellspacing;
    }

    public float cellpadding()
    {
        return cellpadding;
    }

    protected void processActions(Element element, PdfAction pdfaction, ArrayList arraylist)
    {
        if(element.type() == 17)
        {
            String s = ((Anchor)element).getReference();
            if(s != null)
                pdfaction = new PdfAction(s);
        }
        switch(element.type())
        {
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 15: // '\017'
        case 16: // '\020'
        case 17: // '\021'
            for(Iterator iterator = ((ArrayList)element).iterator(); iterator.hasNext(); processActions((Element)iterator.next(), pdfaction, arraylist));
            break;

        case 10: // '\n'
            arraylist.add(pdfaction);
            break;

        case 14: // '\016'
            for(Iterator iterator1 = ((List)element).getItems().iterator(); iterator1.hasNext(); processActions((Element)iterator1.next(), pdfaction, arraylist));
            break;

        default:
            for(int i = element.getChunks().size(); i-- > 0;)
                arraylist.add(pdfaction);

            break;
        }
    }

    public int getGroupNumber()
    {
        return groupNumber;
    }

    void setGroupNumber(int i)
    {
        groupNumber = i;
    }

    public Rectangle rectangle(float f, float f1)
    {
        Rectangle rectangle1 = new Rectangle(getLeft(), getBottom(), getRight(), getTop());
        rectangle1.cloneNonPositionParameters(this);
        if(getTop() > f)
        {
            rectangle1.setTop(f);
            rectangle1.setBorder(border - (border & 1));
        }
        if(getBottom() < f1)
        {
            rectangle1.setBottom(f1);
            rectangle1.setBorder(border - (border & 2));
        }
        return rectangle1;
    }

    public void setUseAscender(boolean flag)
    {
        useAscender = flag;
    }

    public boolean isUseAscender()
    {
        return useAscender;
    }

    public void setUseDescender(boolean flag)
    {
        useDescender = flag;
    }

    public boolean isUseDescender()
    {
        return useDescender;
    }

    public void setUseBorderPadding(boolean flag)
    {
        useBorderPadding = flag;
    }

    public boolean isUseBorderPadding()
    {
        return useBorderPadding;
    }

    private ArrayList lines;
    private PdfLine line;
    private ArrayList images;
    private float leading;
    private int rownumber;
    private int rowspan;
    private float cellspacing;
    private float cellpadding;
    private boolean header;
    private float contentHeight;
    private boolean useAscender;
    private boolean useDescender;
    private boolean useBorderPadding;
    private int verticalAlignment;
    private PdfLine firstLine;
    private PdfLine lastLine;
    private int groupNumber;
}
