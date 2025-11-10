// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfPCell;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Rectangle, Paragraph, BadElementException, Phrase, 
//            DocumentException, Element, Chunk, List, 
//            Table, TextElementArray, ElementListener, ElementTags

public class Cell extends Rectangle
    implements TextElementArray
{

    public Cell()
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        arrayList = null;
        horizontalAlignment = -1;
        verticalAlignment = -1;
        percentage = false;
        colspan = 1;
        rowspan = 1;
        leading = (0.0F / 0.0F);
        maxLines = 0x7fffffff;
        useAscender = false;
        useDescender = false;
        groupChange = true;
        setBorder(-1);
        setBorderWidth(0.5F);
        arrayList = new ArrayList();
    }

    public Cell(boolean flag)
    {
        this();
        arrayList.add(new Paragraph(0.0F));
    }

    public Cell(String s)
    {
        this();
        try
        {
            addElement(new Paragraph(s));
        }
        catch(BadElementException badelementexception) { }
    }

    public Cell(Element element)
        throws BadElementException
    {
        this();
        if(element instanceof Phrase)
            setLeading(((Phrase)element).getLeading());
        addElement(element);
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
        return 20;
    }

    public ArrayList getChunks()
    {
        ArrayList arraylist = new ArrayList();
        for(Iterator iterator = arrayList.iterator(); iterator.hasNext(); arraylist.addAll(((Element)iterator.next()).getChunks()));
        return arraylist;
    }

    public int getHorizontalAlignment()
    {
        return horizontalAlignment;
    }

    public void setHorizontalAlignment(int i)
    {
        horizontalAlignment = i;
    }

    public void setHorizontalAlignment(String s)
    {
        setHorizontalAlignment(ElementTags.alignmentValue(s));
    }

    public int getVerticalAlignment()
    {
        return verticalAlignment;
    }

    public void setVerticalAlignment(int i)
    {
        verticalAlignment = i;
    }

    public void setVerticalAlignment(String s)
    {
        setVerticalAlignment(ElementTags.alignmentValue(s));
    }

    public void setWidth(float f)
    {
        width = f;
    }

    public void setWidth(String s)
    {
        if(s.endsWith("%"))
        {
            s = s.substring(0, s.length() - 1);
            percentage = true;
        }
        width = Integer.parseInt(s);
    }

    public float getWidth()
    {
        return width;
    }

    public String getWidthAsString()
    {
        String s = String.valueOf(width);
        if(s.endsWith(".0"))
            s = s.substring(0, s.length() - 2);
        if(percentage)
            s = s + "%";
        return s;
    }

    public void setColspan(int i)
    {
        colspan = i;
    }

    public int getColspan()
    {
        return colspan;
    }

    public void setRowspan(int i)
    {
        rowspan = i;
    }

    public int getRowspan()
    {
        return rowspan;
    }

    public void setLeading(float f)
    {
        leading = f;
    }

    public float getLeading()
    {
        if(Float.isNaN(leading))
            return 16F;
        else
            return leading;
    }

    public void setHeader(boolean flag)
    {
        header = flag;
    }

    public boolean isHeader()
    {
        return header;
    }

    public void setMaxLines(int i)
    {
        maxLines = i;
    }

    public int getMaxLines()
    {
        return maxLines;
    }

    public void setShowTruncation(String s)
    {
        showTruncation = s;
    }

    public String getShowTruncation()
    {
        return showTruncation;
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

    public boolean getGroupChange()
    {
        return groupChange;
    }

    public void setGroupChange(boolean flag)
    {
        groupChange = flag;
    }

    public int size()
    {
        return arrayList.size();
    }

    public Iterator getElements()
    {
        return arrayList.iterator();
    }

    public void clear()
    {
        arrayList.clear();
    }

    public boolean isEmpty()
    {
        switch(size())
        {
        case 0: // '\0'
            return true;

        case 1: // '\001'
            Element element = (Element)arrayList.get(0);
            switch(element.type())
            {
            case 10: // '\n'
                return ((Chunk)element).isEmpty();

            case 11: // '\013'
            case 12: // '\f'
            case 17: // '\021'
                return ((Phrase)element).isEmpty();

            case 14: // '\016'
                return ((List)element).isEmpty();

            case 13: // '\r'
            case 15: // '\017'
            case 16: // '\020'
            default:
                return false;
            }
        }
        return false;
    }

    void fill()
    {
        if(size() == 0)
            arrayList.add(new Paragraph(0.0F));
    }

    public boolean isTable()
    {
        return size() == 1 && ((Element)arrayList.get(0)).type() == 22;
    }

    public void addElement(Element element)
        throws BadElementException
    {
        if(isTable())
        {
            Table table = (Table)arrayList.get(0);
            Cell cell = new Cell(element);
            cell.setBorder(0);
            cell.setColspan(table.getColumns());
            table.addCell(cell);
            return;
        }
        switch(element.type())
        {
        case 15: // '\017'
        case 20: // '\024'
        case 21: // '\025'
            throw new BadElementException("You can't add listitems, rows or cells to a cell.");

        case 14: // '\016'
            List list = (List)element;
            if(Float.isNaN(leading))
                setLeading(list.getTotalLeading());
            if(list.isEmpty())
            {
                return;
            } else
            {
                arrayList.add(element);
                return;
            }

        case 11: // '\013'
        case 12: // '\f'
        case 17: // '\021'
            Phrase phrase = (Phrase)element;
            if(Float.isNaN(leading))
                setLeading(phrase.getLeading());
            if(phrase.isEmpty())
            {
                return;
            } else
            {
                arrayList.add(element);
                return;
            }

        case 10: // '\n'
            if(((Chunk)element).isEmpty())
            {
                return;
            } else
            {
                arrayList.add(element);
                return;
            }

        case 22: // '\026'
            Table table1 = new Table(3);
            float af[] = new float[3];
            af[1] = ((Table)element).getWidth();
            switch(((Table)element).getAlignment())
            {
            case 0: // '\0'
                af[0] = 0.0F;
                af[2] = 100F - af[1];
                break;

            case 1: // '\001'
                af[0] = (100F - af[1]) / 2.0F;
                af[2] = af[0];
                break;

            case 2: // '\002'
                af[0] = 100F - af[1];
                af[2] = 0.0F;
                break;
            }
            table1.setWidths(af);
            if(arrayList.isEmpty())
            {
                table1.addCell(getDummyCell());
            } else
            {
                Cell cell1 = new Cell();
                cell1.setBorder(0);
                cell1.setColspan(3);
                for(Iterator iterator = arrayList.iterator(); iterator.hasNext(); cell1.add(iterator.next()));
                table1.addCell(cell1);
            }
            Cell cell2 = new Cell();
            cell2.setBorder(0);
            table1.addCell(cell2);
            table1.insertTable((Table)element);
            cell2 = new Cell();
            cell2.setBorder(0);
            table1.addCell(cell2);
            table1.addCell(getDummyCell());
            clear();
            arrayList.add(table1);
            return;

        case 13: // '\r'
        case 16: // '\020'
        case 18: // '\022'
        case 19: // '\023'
        default:
            arrayList.add(element);
            return;
        }
    }

    public boolean add(Object obj)
    {
        try
        {
            addElement((Element)obj);
            return true;
        }
        catch(ClassCastException classcastexception)
        {
            throw new ClassCastException("You can only add objects that implement the Element interface.");
        }
        catch(BadElementException badelementexception)
        {
            throw new ClassCastException(badelementexception.getMessage());
        }
    }

    private static Cell getDummyCell()
    {
        Cell cell = new Cell(true);
        cell.setColspan(3);
        cell.setBorder(0);
        return cell;
    }

    public PdfPCell createPdfPCell()
        throws BadElementException
    {
        if(rowspan > 1)
            throw new BadElementException("PdfPCells can't have a rowspan > 1");
        if(isTable())
            return new PdfPCell(((Table)arrayList.get(0)).createPdfPTable());
        PdfPCell pdfpcell = new PdfPCell();
        pdfpcell.setVerticalAlignment(verticalAlignment);
        pdfpcell.setHorizontalAlignment(horizontalAlignment);
        pdfpcell.setColspan(colspan);
        pdfpcell.setUseBorderPadding(useBorderPadding);
        pdfpcell.setUseDescender(useDescender);
        pdfpcell.setLeading(getLeading(), 0.0F);
        pdfpcell.cloneNonPositionParameters(this);
        pdfpcell.setNoWrap(getMaxLines() == 1);
        Object obj;
        for(Iterator iterator = getElements(); iterator.hasNext(); pdfpcell.addElement(((Element) (obj))))
        {
            obj = (Element)iterator.next();
            if(((Element) (obj)).type() == 11 || ((Element) (obj)).type() == 12)
            {
                Paragraph paragraph = new Paragraph((Phrase)obj);
                paragraph.setAlignment(horizontalAlignment);
                obj = paragraph;
            }
        }

        return pdfpcell;
    }

    public float getTop()
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float getBottom()
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float getLeft()
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float getRight()
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float top(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float bottom(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float left(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public float right(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell can't be calculated. See the FAQ.");
    }

    public void setTop(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell are attributed automagically. See the FAQ.");
    }

    public void setBottom(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell are attributed automagically. See the FAQ.");
    }

    public void setLeft(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell are attributed automagically. See the FAQ.");
    }

    public void setRight(int i)
    {
        throw new UnsupportedOperationException("Dimensions of a Cell are attributed automagically. See the FAQ.");
    }

    protected ArrayList arrayList;
    protected int horizontalAlignment;
    protected int verticalAlignment;
    protected float width;
    protected boolean percentage;
    protected int colspan;
    protected int rowspan;
    float leading;
    protected boolean header;
    protected int maxLines;
    String showTruncation;
    protected boolean useAscender;
    protected boolean useDescender;
    protected boolean useBorderPadding;
    protected boolean groupChange;
}
