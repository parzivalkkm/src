// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.util.ArrayList;

// Referenced classes of package com.lowagie.text:
//            DocumentException, Cell, Element, ElementListener

public class Row
    implements Element
{

    protected Row(int i)
    {
        columns = i;
        reserved = new boolean[i];
        cells = new Object[i];
        currentColumn = 0;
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
        return 21;
    }

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return false;
    }

    void deleteColumn(int i)
    {
        if(i >= columns || i < 0)
            throw new IndexOutOfBoundsException("getCell at illegal index : " + i);
        columns--;
        boolean aflag[] = new boolean[columns];
        Cell acell[] = new Cell[columns];
        for(int j = 0; j < i; j++)
        {
            aflag[j] = reserved[j];
            acell[j] = ((Cell) (cells[j]));
            if(acell[j] != null && j + ((Cell)acell[j]).getColspan() > i)
                ((Cell)acell[j]).setColspan(((Cell)cells[j]).getColspan() - 1);
        }

        for(int k = i; k < columns; k++)
        {
            aflag[k] = reserved[k + 1];
            acell[k] = ((Cell) (cells[k + 1]));
        }

        if(cells[i] != null && ((Cell)cells[i]).getColspan() > 1)
        {
            acell[i] = ((Cell) (cells[i]));
            ((Cell)acell[i]).setColspan(((Cell)acell[i]).getColspan() - 1);
        }
        reserved = aflag;
        cells = acell;
    }

    int addElement(Object obj)
    {
        return addElement(obj, currentColumn);
    }

    int addElement(Object obj, int i)
    {
        if(obj == null)
            throw new NullPointerException("addCell - null argument");
        if(i < 0 || i > columns)
            throw new IndexOutOfBoundsException("addCell - illegal column argument");
        if(getObjectID(obj) != 1 && getObjectID(obj) != 2)
            throw new IllegalArgumentException("addCell - only Cells or Tables allowed");
        int j = (com.lowagie.text.Cell.class).isInstance(obj) ? ((Cell)obj).getColspan() : 1;
        if(!reserve(i, j))
        {
            return -1;
        } else
        {
            cells[i] = obj;
            currentColumn += j - 1;
            return i;
        }
    }

    void setElement(Object obj, int i)
    {
        if(reserved[i])
            throw new IllegalArgumentException("setElement - position already taken");
        cells[i] = obj;
        if(obj != null)
            reserved[i] = true;
    }

    boolean reserve(int i)
    {
        return reserve(i, 1);
    }

    boolean reserve(int i, int j)
    {
        if(i < 0 || i + j > columns)
            throw new IndexOutOfBoundsException("reserve - incorrect column/size");
        for(int k = i; k < i + j; k++)
        {
            if(reserved[k])
            {
                for(int l = k; l >= i; l--)
                    reserved[l] = false;

                return false;
            }
            reserved[k] = true;
        }

        return true;
    }

    boolean isReserved(int i)
    {
        return reserved[i];
    }

    int getElementID(int i)
    {
        if(cells[i] == null)
            return 0;
        if((com.lowagie.text.Cell.class).isInstance(cells[i]))
            return 1;
        return !(com.lowagie.text.Table.class).isInstance(cells[i]) ? -1 : 2;
    }

    int getObjectID(Object obj)
    {
        if(obj == null)
            return 0;
        if((com.lowagie.text.Cell.class).isInstance(obj))
            return 1;
        return !(com.lowagie.text.Table.class).isInstance(obj) ? -1 : 2;
    }

    public Object getCell(int i)
    {
        if(i < 0 || i > columns)
            throw new IndexOutOfBoundsException("getCell at illegal index :" + i + " max is " + columns);
        else
            return cells[i];
    }

    public boolean isEmpty()
    {
        for(int i = 0; i < columns; i++)
            if(cells[i] != null)
                return false;

        return true;
    }

    public int getColumns()
    {
        return columns;
    }

    public void setHorizontalAlignment(int i)
    {
        horizontalAlignment = i;
    }

    public int getHorizontalAlignment()
    {
        return horizontalAlignment;
    }

    public static final int NULL = 0;
    public static final int CELL = 1;
    public static final int TABLE = 2;
    protected int columns;
    protected int currentColumn;
    protected boolean reserved[];
    protected Object cells[];
    protected int horizontalAlignment;
}
