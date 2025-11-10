// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfPTableEvent;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Rectangle, BadElementException, SimpleCell, Table, 
//            ExceptionConverter, TextElementArray, DocumentException

public class SimpleTable extends Rectangle
    implements PdfPTableEvent, TextElementArray
{

    public SimpleTable()
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        content = new ArrayList();
        width = 0.0F;
        widthpercentage = 0.0F;
        setBorder(15);
        setBorderWidth(2.0F);
    }

    public void addElement(SimpleCell simplecell)
        throws BadElementException
    {
        if(!simplecell.isCellgroup())
        {
            throw new BadElementException("You can't add cells to a table directly, add them to a row first.");
        } else
        {
            content.add(simplecell);
            return;
        }
    }

    public Table createTable()
        throws BadElementException
    {
        if(content.isEmpty())
            throw new BadElementException("Trying to create a table without rows.");
        SimpleCell simplecell = (SimpleCell)content.get(0);
        int i = 0;
        for(Iterator iterator = simplecell.getContent().iterator(); iterator.hasNext();)
        {
            SimpleCell simplecell2 = (SimpleCell)iterator.next();
            i += simplecell2.getColspan();
        }

        float af[] = new float[i];
        float af1[] = new float[i];
        Table table = new Table(i);
        table.setAlignment(alignment);
        table.setSpacing(cellspacing);
        table.setPadding(cellpadding);
        table.cloneNonPositionParameters(this);
        for(Iterator iterator1 = content.iterator(); iterator1.hasNext();)
        {
            SimpleCell simplecell1 = (SimpleCell)iterator1.next();
            int j = 0;
            Iterator iterator2 = simplecell1.getContent().iterator();
            while(iterator2.hasNext()) 
            {
                SimpleCell simplecell3 = (SimpleCell)iterator2.next();
                table.addCell(simplecell3.createCell(simplecell1));
                if(simplecell3.getColspan() == 1)
                {
                    if(simplecell3.getWidth() > 0.0F)
                        af[j] = simplecell3.getWidth();
                    if(simplecell3.getWidthpercentage() > 0.0F)
                        af1[j] = simplecell3.getWidthpercentage();
                }
                j += simplecell3.getColspan();
            }
        }

        float f = 0.0F;
        int k = 0;
        do
        {
            if(k >= i)
                break;
            if(af[k] == 0.0F)
            {
                f = 0.0F;
                break;
            }
            f += af[k];
            k++;
        } while(true);
        if(f > 0.0F)
        {
            table.setWidth(f);
            table.setLocked(true);
            table.setWidths(af);
        } else
        {
            int l = 0;
            do
            {
                if(l >= i)
                    break;
                if(af1[l] == 0.0F)
                {
                    f = 0.0F;
                    break;
                }
                f += af1[l];
                l++;
            } while(true);
            if(f > 0.0F)
                table.setWidths(af1);
        }
        if(width > 0.0F)
        {
            table.setWidth(width);
            table.setLocked(true);
        } else
        if(widthpercentage > 0.0F)
            table.setWidth(widthpercentage);
        return table;
    }

    public PdfPTable createPdfPTable()
        throws DocumentException
    {
        if(content.isEmpty())
            throw new BadElementException("Trying to create a table without rows.");
        SimpleCell simplecell = (SimpleCell)content.get(0);
        int i = 0;
        for(Iterator iterator = simplecell.getContent().iterator(); iterator.hasNext();)
        {
            SimpleCell simplecell2 = (SimpleCell)iterator.next();
            i += simplecell2.getColspan();
        }

        float af[] = new float[i];
        float af1[] = new float[i];
        PdfPTable pdfptable = new PdfPTable(i);
        pdfptable.setTableEvent(this);
        pdfptable.setHorizontalAlignment(alignment);
        for(Iterator iterator1 = content.iterator(); iterator1.hasNext();)
        {
            SimpleCell simplecell1 = (SimpleCell)iterator1.next();
            int j = 0;
            Iterator iterator2 = simplecell1.getContent().iterator();
            while(iterator2.hasNext()) 
            {
                SimpleCell simplecell3 = (SimpleCell)iterator2.next();
                if(Float.isNaN(simplecell3.getSpacing_left()))
                    simplecell3.setSpacing_left(cellspacing / 2.0F);
                if(Float.isNaN(simplecell3.getSpacing_right()))
                    simplecell3.setSpacing_right(cellspacing / 2.0F);
                if(Float.isNaN(simplecell3.getSpacing_top()))
                    simplecell3.setSpacing_top(cellspacing / 2.0F);
                if(Float.isNaN(simplecell3.getSpacing_bottom()))
                    simplecell3.setSpacing_bottom(cellspacing / 2.0F);
                simplecell3.setPadding(cellpadding);
                pdfptable.addCell(simplecell3.createPdfPCell(simplecell1));
                if(simplecell3.getColspan() == 1)
                {
                    if(simplecell3.getWidth() > 0.0F)
                        af[j] = simplecell3.getWidth();
                    if(simplecell3.getWidthpercentage() > 0.0F)
                        af1[j] = simplecell3.getWidthpercentage();
                }
                j += simplecell3.getColspan();
            }
        }

        float f = 0.0F;
        int k = 0;
        do
        {
            if(k >= i)
                break;
            if(af[k] == 0.0F)
            {
                f = 0.0F;
                break;
            }
            f += af[k];
            k++;
        } while(true);
        if(f > 0.0F)
        {
            pdfptable.setTotalWidth(f);
            pdfptable.setWidths(af);
        } else
        {
            int l = 0;
            do
            {
                if(l >= i)
                    break;
                if(af1[l] == 0.0F)
                {
                    f = 0.0F;
                    break;
                }
                f += af1[l];
                l++;
            } while(true);
            if(f > 0.0F)
                pdfptable.setWidths(af1);
        }
        if(width > 0.0F)
            pdfptable.setTotalWidth(width);
        if(widthpercentage > 0.0F)
            pdfptable.setWidthPercentage(widthpercentage);
        return pdfptable;
    }

    public void tableLayout(PdfPTable pdfptable, float af[][], float af1[], int i, int j, PdfContentByte apdfcontentbyte[])
    {
        float af2[] = af[0];
        Rectangle rectangle = new Rectangle(af2[0], af1[af1.length - 1], af2[af2.length - 1], af1[0]);
        rectangle.cloneNonPositionParameters(this);
        int k = rectangle.getBorder();
        rectangle.setBorder(0);
        apdfcontentbyte[1].rectangle(rectangle);
        rectangle.setBorder(k);
        rectangle.setBackgroundColor(null);
        apdfcontentbyte[2].rectangle(rectangle);
    }

    public float getCellpadding()
    {
        return cellpadding;
    }

    public void setCellpadding(float f)
    {
        cellpadding = f;
    }

    public float getCellspacing()
    {
        return cellspacing;
    }

    public void setCellspacing(float f)
    {
        cellspacing = f;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setAlignment(int i)
    {
        alignment = i;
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

    public int type()
    {
        return 22;
    }

    public boolean isNestable()
    {
        return true;
    }

    public boolean add(Object obj)
    {
        try
        {
            addElement((SimpleCell)obj);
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

    private ArrayList content;
    private float width;
    private float widthpercentage;
    private float cellspacing;
    private float cellpadding;
    private int alignment;
}
