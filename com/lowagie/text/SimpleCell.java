// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPCellEvent;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Rectangle, BadElementException, Cell, Element, 
//            ExceptionConverter, TextElementArray

public class SimpleCell extends Rectangle
    implements PdfPCellEvent, TextElementArray
{

    public SimpleCell(boolean flag)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        content = new ArrayList();
        width = 0.0F;
        widthpercentage = 0.0F;
        spacing_left = (0.0F / 0.0F);
        spacing_right = (0.0F / 0.0F);
        spacing_top = (0.0F / 0.0F);
        spacing_bottom = (0.0F / 0.0F);
        padding_left = (0.0F / 0.0F);
        padding_right = (0.0F / 0.0F);
        padding_top = (0.0F / 0.0F);
        padding_bottom = (0.0F / 0.0F);
        colspan = 1;
        horizontalAlignment = -1;
        verticalAlignment = -1;
        cellgroup = false;
        useAscender = false;
        useDescender = false;
        cellgroup = flag;
        setBorder(15);
    }

    public void addElement(Element element)
        throws BadElementException
    {
        if(cellgroup)
            if(element instanceof SimpleCell)
            {
                if(((SimpleCell)element).isCellgroup())
                {
                    throw new BadElementException("You can't add one row to another row.");
                } else
                {
                    content.add(element);
                    return;
                }
            } else
            {
                throw new BadElementException("You can only add cells to rows, no objects of type " + element.getClass().getName());
            }
        if(element.type() == 12 || element.type() == 11 || element.type() == 17 || element.type() == 10 || element.type() == 14 || element.type() == 50 || element.type() == 32 || element.type() == 33 || element.type() == 36 || element.type() == 34 || element.type() == 35)
            content.add(element);
        else
            throw new BadElementException("You can't add an element of type " + element.getClass().getName() + " to a SimpleCell.");
    }

    public Cell createCell(SimpleCell simplecell)
        throws BadElementException
    {
        Cell cell = new Cell();
        cell.cloneNonPositionParameters(simplecell);
        cell.softCloneNonPositionParameters(this);
        cell.setColspan(colspan);
        cell.setHorizontalAlignment(horizontalAlignment);
        cell.setVerticalAlignment(verticalAlignment);
        cell.setUseAscender(useAscender);
        cell.setUseBorderPadding(useBorderPadding);
        cell.setUseDescender(useDescender);
        Element element;
        for(Iterator iterator = content.iterator(); iterator.hasNext(); cell.addElement(element))
            element = (Element)iterator.next();

        return cell;
    }

    public PdfPCell createPdfPCell(SimpleCell simplecell)
    {
        PdfPCell pdfpcell = new PdfPCell();
        pdfpcell.setBorder(0);
        SimpleCell simplecell1 = new SimpleCell(false);
        simplecell1.setSpacing_left(spacing_left);
        simplecell1.setSpacing_right(spacing_right);
        simplecell1.setSpacing_top(spacing_top);
        simplecell1.setSpacing_bottom(spacing_bottom);
        simplecell1.cloneNonPositionParameters(simplecell);
        simplecell1.softCloneNonPositionParameters(this);
        pdfpcell.setCellEvent(simplecell1);
        pdfpcell.setHorizontalAlignment(simplecell.horizontalAlignment);
        pdfpcell.setVerticalAlignment(simplecell.verticalAlignment);
        pdfpcell.setUseAscender(simplecell.useAscender);
        pdfpcell.setUseBorderPadding(simplecell.useBorderPadding);
        pdfpcell.setUseDescender(simplecell.useDescender);
        pdfpcell.setColspan(colspan);
        if(horizontalAlignment != -1)
            pdfpcell.setHorizontalAlignment(horizontalAlignment);
        if(verticalAlignment != -1)
            pdfpcell.setVerticalAlignment(verticalAlignment);
        if(useAscender)
            pdfpcell.setUseAscender(useAscender);
        if(useBorderPadding)
            pdfpcell.setUseBorderPadding(useBorderPadding);
        if(useDescender)
            pdfpcell.setUseDescender(useDescender);
        float f1 = spacing_left;
        if(Float.isNaN(f1))
            f1 = 0.0F;
        float f2 = spacing_right;
        if(Float.isNaN(f2))
            f2 = 0.0F;
        float f3 = spacing_top;
        if(Float.isNaN(f3))
            f3 = 0.0F;
        float f4 = spacing_bottom;
        if(Float.isNaN(f4))
            f4 = 0.0F;
        float f = padding_left;
        if(Float.isNaN(f))
            f = 0.0F;
        pdfpcell.setPaddingLeft(f + f1);
        f = padding_right;
        if(Float.isNaN(f))
            f = 0.0F;
        pdfpcell.setPaddingRight(f + f2);
        f = padding_top;
        if(Float.isNaN(f))
            f = 0.0F;
        pdfpcell.setPaddingTop(f + f3);
        f = padding_bottom;
        if(Float.isNaN(f))
            f = 0.0F;
        pdfpcell.setPaddingBottom(f + f4);
        Element element;
        for(Iterator iterator = content.iterator(); iterator.hasNext(); pdfpcell.addElement(element))
            element = (Element)iterator.next();

        return pdfpcell;
    }

    public void cellLayout(PdfPCell pdfpcell, Rectangle rectangle, PdfContentByte apdfcontentbyte[])
    {
        float f = spacing_left;
        if(Float.isNaN(f))
            f = 0.0F;
        float f1 = spacing_right;
        if(Float.isNaN(f1))
            f1 = 0.0F;
        float f2 = spacing_top;
        if(Float.isNaN(f2))
            f2 = 0.0F;
        float f3 = spacing_bottom;
        if(Float.isNaN(f3))
            f3 = 0.0F;
        Rectangle rectangle1 = new Rectangle(rectangle.getLeft(f), rectangle.getBottom(f3), rectangle.getRight(f1), rectangle.getTop(f2));
        rectangle1.cloneNonPositionParameters(this);
        apdfcontentbyte[1].rectangle(rectangle1);
        rectangle1.setBackgroundColor(null);
        apdfcontentbyte[2].rectangle(rectangle1);
    }

    public void setPadding(float f)
    {
        if(Float.isNaN(padding_right))
            setPadding_right(f);
        if(Float.isNaN(padding_left))
            setPadding_left(f);
        if(Float.isNaN(padding_top))
            setPadding_top(f);
        if(Float.isNaN(padding_bottom))
            setPadding_bottom(f);
    }

    public int getColspan()
    {
        return colspan;
    }

    public void setColspan(int i)
    {
        if(i > 0)
            colspan = i;
    }

    public float getPadding_bottom()
    {
        return padding_bottom;
    }

    public void setPadding_bottom(float f)
    {
        padding_bottom = f;
    }

    public float getPadding_left()
    {
        return padding_left;
    }

    public void setPadding_left(float f)
    {
        padding_left = f;
    }

    public float getPadding_right()
    {
        return padding_right;
    }

    public void setPadding_right(float f)
    {
        padding_right = f;
    }

    public float getPadding_top()
    {
        return padding_top;
    }

    public void setPadding_top(float f)
    {
        padding_top = f;
    }

    public float getSpacing_left()
    {
        return spacing_left;
    }

    public float getSpacing_right()
    {
        return spacing_right;
    }

    public float getSpacing_top()
    {
        return spacing_top;
    }

    public float getSpacing_bottom()
    {
        return spacing_bottom;
    }

    public void setSpacing(float f)
    {
        spacing_left = f;
        spacing_right = f;
        spacing_top = f;
        spacing_bottom = f;
    }

    public void setSpacing_left(float f)
    {
        spacing_left = f;
    }

    public void setSpacing_right(float f)
    {
        spacing_right = f;
    }

    public void setSpacing_top(float f)
    {
        spacing_top = f;
    }

    public void setSpacing_bottom(float f)
    {
        spacing_bottom = f;
    }

    public boolean isCellgroup()
    {
        return cellgroup;
    }

    public void setCellgroup(boolean flag)
    {
        cellgroup = flag;
    }

    public int getHorizontalAlignment()
    {
        return horizontalAlignment;
    }

    public void setHorizontalAlignment(int i)
    {
        horizontalAlignment = i;
    }

    public int getVerticalAlignment()
    {
        return verticalAlignment;
    }

    public void setVerticalAlignment(int i)
    {
        verticalAlignment = i;
    }

    public float getWidth()
    {
        return width;
    }

    public void setWidth(float f)
    {
        width = f;
    }

    public float getWidthpercentage()
    {
        return widthpercentage;
    }

    public void setWidthpercentage(float f)
    {
        widthpercentage = f;
    }

    public boolean isUseAscender()
    {
        return useAscender;
    }

    public void setUseAscender(boolean flag)
    {
        useAscender = flag;
    }

    public boolean isUseBorderPadding()
    {
        return useBorderPadding;
    }

    public void setUseBorderPadding(boolean flag)
    {
        useBorderPadding = flag;
    }

    public boolean isUseDescender()
    {
        return useDescender;
    }

    public void setUseDescender(boolean flag)
    {
        useDescender = flag;
    }

    ArrayList getContent()
    {
        return content;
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
            return false;
        }
        catch(BadElementException badelementexception)
        {
            throw new ExceptionConverter(badelementexception);
        }
    }

    public int type()
    {
        return 20;
    }

    public static final boolean ROW = true;
    public static final boolean CELL = false;
    private ArrayList content;
    private float width;
    private float widthpercentage;
    private float spacing_left;
    private float spacing_right;
    private float spacing_top;
    private float spacing_bottom;
    private float padding_left;
    private float padding_right;
    private float padding_top;
    private float padding_bottom;
    private int colspan;
    private int horizontalAlignment;
    private int verticalAlignment;
    private boolean cellgroup;
    protected boolean useAscender;
    protected boolean useDescender;
    protected boolean useBorderPadding;
}
