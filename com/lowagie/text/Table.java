// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import java.awt.Dimension;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text:
//            Rectangle, Cell, BadElementException, Row, 
//            DocumentException, Phrase, ExceptionConverter, SimpleTable, 
//            Element, SimpleCell, LargeElement, ElementListener

public class Table extends Rectangle
    implements LargeElement
{

    public Table(int i)
        throws BadElementException
    {
        this(i, 1);
    }

    public Table(int i, int j)
        throws BadElementException
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        rows = new ArrayList();
        curPosition = new Point(0, 0);
        defaultCell = new Cell(true);
        lastHeaderRow = -1;
        alignment = 1;
        width = 80F;
        locked = false;
        mTableInserted = false;
        autoFillEmptyCells = false;
        tableFitsPage = false;
        cellsFitPage = false;
        offset = (0.0F / 0.0F);
        convert2pdfptable = false;
        notAddedYet = true;
        complete = true;
        setBorder(15);
        setBorderWidth(1.0F);
        defaultCell.setBorder(15);
        if(i <= 0)
            throw new BadElementException("A table should have at least 1 column.");
        columns = i;
        for(int k = 0; k < j; k++)
            rows.add(new Row(i));

        curPosition = new Point(0, 0);
        widths = new float[i];
        float f = 100F / (float)i;
        for(int l = 0; l < i; l++)
            widths[l] = f;

    }

    public Table(Table table)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        rows = new ArrayList();
        curPosition = new Point(0, 0);
        defaultCell = new Cell(true);
        lastHeaderRow = -1;
        alignment = 1;
        width = 80F;
        locked = false;
        mTableInserted = false;
        autoFillEmptyCells = false;
        tableFitsPage = false;
        cellsFitPage = false;
        offset = (0.0F / 0.0F);
        convert2pdfptable = false;
        notAddedYet = true;
        complete = true;
        cloneNonPositionParameters(table);
        columns = table.columns;
        rows = table.rows;
        curPosition = table.curPosition;
        defaultCell = table.defaultCell;
        lastHeaderRow = table.lastHeaderRow;
        alignment = table.alignment;
        cellpadding = table.cellpadding;
        cellspacing = table.cellspacing;
        width = table.width;
        widths = table.widths;
        autoFillEmptyCells = table.autoFillEmptyCells;
        tableFitsPage = table.tableFitsPage;
        cellsFitPage = table.cellsFitPage;
        offset = table.offset;
        convert2pdfptable = table.convert2pdfptable;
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
        return 22;
    }

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public boolean isNestable()
    {
        return true;
    }

    public int getColumns()
    {
        return columns;
    }

    public int size()
    {
        return rows.size();
    }

    public Dimension getDimension()
    {
        return new Dimension(columns, size());
    }

    public Cell getDefaultCell()
    {
        return defaultCell;
    }

    public void setDefaultCell(Cell cell)
    {
        defaultCell = cell;
    }

    public int getLastHeaderRow()
    {
        return lastHeaderRow;
    }

    public void setLastHeaderRow(int i)
    {
        lastHeaderRow = i;
    }

    public int endHeaders()
    {
        lastHeaderRow = curPosition.x - 1;
        return lastHeaderRow;
    }

    public int getAlignment()
    {
        return alignment;
    }

    public void setAlignment(int i)
    {
        alignment = i;
    }

    public void setAlignment(String s)
    {
        if("Left".equalsIgnoreCase(s))
        {
            alignment = 0;
            return;
        }
        if("right".equalsIgnoreCase(s))
        {
            alignment = 2;
            return;
        } else
        {
            alignment = 1;
            return;
        }
    }

    public float getPadding()
    {
        return cellpadding;
    }

    public void setPadding(float f)
    {
        cellpadding = f;
    }

    public float getSpacing()
    {
        return cellspacing;
    }

    public void setSpacing(float f)
    {
        cellspacing = f;
    }

    public void setAutoFillEmptyCells(boolean flag)
    {
        autoFillEmptyCells = flag;
    }

    public float getWidth()
    {
        return width;
    }

    public void setWidth(float f)
    {
        width = f;
    }

    public boolean isLocked()
    {
        return locked;
    }

    public void setLocked(boolean flag)
    {
        locked = flag;
    }

    public float[] getProportionalWidths()
    {
        return widths;
    }

    public void setWidths(float af[])
        throws BadElementException
    {
        if(af.length != columns)
            throw new BadElementException("Wrong number of columns.");
        float f = 0.0F;
        for(int i = 0; i < columns; i++)
            f += af[i];

        widths[columns - 1] = 100F;
        for(int j = 0; j < columns - 1; j++)
        {
            float f1 = (100F * af[j]) / f;
            widths[j] = f1;
            widths[columns - 1] -= f1;
        }

    }

    public void setWidths(int ai[])
        throws DocumentException
    {
        float af[] = new float[ai.length];
        for(int i = 0; i < ai.length; i++)
            af[i] = ai[i];

        setWidths(af);
    }

    public boolean isTableFitsPage()
    {
        return tableFitsPage;
    }

    public void setTableFitsPage(boolean flag)
    {
        tableFitsPage = flag;
        if(flag)
            setCellsFitPage(true);
    }

    public boolean isCellsFitPage()
    {
        return cellsFitPage;
    }

    public void setCellsFitPage(boolean flag)
    {
        cellsFitPage = flag;
    }

    public void setOffset(float f)
    {
        offset = f;
    }

    public float getOffset()
    {
        return offset;
    }

    public boolean isConvert2pdfptable()
    {
        return convert2pdfptable;
    }

    public void setConvert2pdfptable(boolean flag)
    {
        convert2pdfptable = flag;
    }

    public void addCell(Cell cell, int i, int j)
        throws BadElementException
    {
        addCell(cell, new Point(i, j));
    }

    public void addCell(Cell cell, Point point)
        throws BadElementException
    {
        if(cell == null)
            throw new NullPointerException("addCell - cell has null-value");
        if(point == null)
            throw new NullPointerException("addCell - point has null-value");
        if(cell.isTable())
            insertTable((Table)cell.getElements().next(), point);
        if(point.x < 0)
            throw new BadElementException("row coordinate of location must be >= 0");
        if(point.y <= 0 && point.y > columns)
            throw new BadElementException("column coordinate of location must be >= 0 and < nr of columns");
        if(!isValidLocation(cell, point))
            throw new BadElementException("Adding a cell at the location (" + point.x + "," + point.y + ") with a colspan of " + cell.getColspan() + " and a rowspan of " + cell.getRowspan() + " is illegal (beyond boundaries/overlapping).");
        if(cell.getBorder() == -1)
            cell.setBorder(defaultCell.getBorder());
        cell.fill();
        placeCell(rows, cell, point);
        setCurrentLocationToNextValidPosition(point);
    }

    public void addCell(Cell cell)
    {
        try
        {
            addCell(cell, curPosition);
        }
        catch(BadElementException badelementexception) { }
    }

    public void addCell(Phrase phrase)
        throws BadElementException
    {
        addCell(phrase, curPosition);
    }

    public void addCell(Phrase phrase, Point point)
        throws BadElementException
    {
        Cell cell = new Cell(phrase);
        cell.setBorder(defaultCell.getBorder());
        cell.setBorderWidth(defaultCell.getBorderWidth());
        cell.setBorderColor(defaultCell.getBorderColor());
        cell.setBackgroundColor(defaultCell.getBackgroundColor());
        cell.setHorizontalAlignment(defaultCell.getHorizontalAlignment());
        cell.setVerticalAlignment(defaultCell.getVerticalAlignment());
        cell.setColspan(defaultCell.getColspan());
        cell.setRowspan(defaultCell.getRowspan());
        addCell(cell, point);
    }

    public void addCell(String s)
        throws BadElementException
    {
        addCell(new Phrase(s), curPosition);
    }

    public void addCell(String s, Point point)
        throws BadElementException
    {
        addCell(new Phrase(s), point);
    }

    public void insertTable(Table table)
    {
        if(table == null)
        {
            throw new NullPointerException("insertTable - table has null-value");
        } else
        {
            insertTable(table, curPosition);
            return;
        }
    }

    public void insertTable(Table table, int i, int j)
    {
        if(table == null)
        {
            throw new NullPointerException("insertTable - table has null-value");
        } else
        {
            insertTable(table, new Point(i, j));
            return;
        }
    }

    public void insertTable(Table table, Point point)
    {
        if(table == null)
            throw new NullPointerException("insertTable - table has null-value");
        if(point == null)
            throw new NullPointerException("insertTable - point has null-value");
        mTableInserted = true;
        table.complete();
        if(point.y > columns)
            throw new IllegalArgumentException("insertTable -- wrong columnposition(" + point.y + ") of location; max =" + columns);
        int i = (point.x + 1) - rows.size();
        int j = 0;
        if(i > 0)
            for(; j < i; j++)
                rows.add(new Row(columns));

        ((Row)rows.get(point.x)).setElement(table, point.y);
        setCurrentLocationToNextValidPosition(point);
    }

    public void addColumns(int i)
    {
        ArrayList arraylist = new ArrayList(rows.size());
        int j = columns + i;
        for(int k = 0; k < rows.size(); k++)
        {
            Row row = new Row(j);
            for(int l = 0; l < columns; l++)
                row.setElement(((Row)rows.get(k)).getCell(l), l);

            for(int i1 = columns; i1 < j && k < curPosition.x; i1++)
                row.setElement(null, i1);

            arraylist.add(row);
        }

        float af[] = new float[j];
        System.arraycopy(widths, 0, af, 0, columns);
        for(int j1 = columns; j1 < j; j1++)
            af[j1] = 0.0F;

        columns = j;
        widths = af;
        rows = arraylist;
    }

    public void deleteColumn(int i)
        throws BadElementException
    {
        float af[] = new float[--columns];
        System.arraycopy(widths, 0, af, 0, i);
        System.arraycopy(widths, i + 1, af, i, columns - i);
        setWidths(af);
        System.arraycopy(widths, 0, af, 0, columns);
        widths = af;
        int j = rows.size();
        for(int k = 0; k < j; k++)
        {
            Row row = (Row)rows.get(k);
            row.deleteColumn(i);
            rows.set(k, row);
        }

        if(i == columns)
            curPosition.setLocation(curPosition.x + 1, 0);
    }

    public boolean deleteRow(int i)
    {
        if(i < 0 || i >= rows.size())
        {
            return false;
        } else
        {
            rows.remove(i);
            curPosition.setLocation(curPosition.x - 1, curPosition.y);
            return true;
        }
    }

    public void deleteAllRows()
    {
        rows.clear();
        rows.add(new Row(columns));
        curPosition.setLocation(0, 0);
        lastHeaderRow = -1;
    }

    public boolean deleteLastRow()
    {
        return deleteRow(rows.size() - 1);
    }

    public void complete()
    {
        if(mTableInserted)
        {
            mergeInsertedTables();
            mTableInserted = false;
        }
        if(autoFillEmptyCells)
            fillEmptyMatrixCells();
    }

    public Object getElement(int i, int j)
    {
        return ((Row)rows.get(i)).getCell(j);
    }

    private void mergeInsertedTables()
    {
        boolean flag = false;
        boolean flag1 = false;
        Object obj = null;
        int ai[] = new int[columns];
        float af1[][] = new float[columns][];
        int ai1[] = new int[rows.size()];
        Object obj1 = null;
        boolean flag2 = false;
        int l1 = 0;
        int i2 = 0;
        boolean flag3 = false;
        boolean flag5 = false;
        Object obj2 = null;
        for(int i1 = 0; i1 < columns; i1++)
        {
            int k2 = 1;
            float af2[] = null;
            for(int i = 0; i < rows.size(); i++)
            {
                if(!(com.lowagie.text.Table.class).isInstance(((Row)rows.get(i)).getCell(i1)))
                    continue;
                flag2 = true;
                Table table = (Table)((Row)rows.get(i)).getCell(i1);
                if(af2 == null)
                {
                    af2 = table.widths;
                    k2 = af2.length;
                    continue;
                }
                int i3 = table.getDimension().width;
                float af3[] = new float[i3 * af2.length];
                float f = 0.0F;
                float f1 = 0.0F;
                float f2 = 0.0F;
                int k4 = 0;
                int i5 = 0;
                int k5 = 0;
                f += af2[0];
                f1 += table.widths[0];
                while(k4 < af2.length && i5 < i3) 
                {
                    if(f1 > f)
                    {
                        af3[k5] = f - f2;
                        if(++k4 < af2.length)
                            f += af2[k4];
                    } else
                    {
                        af3[k5] = f1 - f2;
                        i5++;
                        if((double)Math.abs(f1 - f) < 0.0001D && ++k4 < af2.length)
                            f += af2[k4];
                        if(i5 < i3)
                            f1 += table.widths[i5];
                    }
                    f2 += af3[k5];
                    k5++;
                }
                af2 = new float[k5];
                System.arraycopy(af3, 0, af2, 0, k5);
                k2 = k5;
            }

            af1[i1] = af2;
            i2 += k2;
            ai[i1] = k2;
        }

        for(int j = 0; j < rows.size(); j++)
        {
            int j2 = 1;
            for(int j1 = 0; j1 < columns; j1++)
            {
                if(!(com.lowagie.text.Table.class).isInstance(((Row)rows.get(j)).getCell(j1)))
                    continue;
                flag2 = true;
                Table table1 = (Table)((Row)rows.get(j)).getCell(j1);
                if(table1.getDimension().height > j2)
                    j2 = table1.getDimension().height;
            }

            l1 += j2;
            ai1[j] = j2;
        }

        if(i2 != columns || l1 != rows.size() || flag2)
        {
            float af[] = new float[i2];
            int l2 = 0;
            for(int j3 = 0; j3 < widths.length; j3++)
                if(ai[j3] != 1)
                {
                    for(int l3 = 0; l3 < ai[j3]; l3++)
                    {
                        af[l2] = (widths[j3] * af1[j3][l3]) / 100F;
                        l2++;
                    }

                } else
                {
                    af[l2] = widths[j3];
                    l2++;
                }

            ArrayList arraylist = new ArrayList(l1);
            for(int k = 0; k < l1; k++)
                arraylist.add(new Row(i2));

            int k3 = 0;
            boolean flag6 = false;
            Object obj3 = null;
            for(int l = 0; l < rows.size(); l++)
            {
                int i4 = 0;
                boolean flag4 = true;
                for(int k1 = 0; k1 < columns; k1++)
                {
                    if((com.lowagie.text.Table.class).isInstance(((Row)rows.get(l)).getCell(k1)))
                    {
                        Table table2 = (Table)((Row)rows.get(l)).getCell(k1);
                        int ai2[] = new int[table2.widths.length + 1];
                        int j4 = 0;
                        int l4 = 0;
label0:
                        for(; j4 < table2.widths.length; j4++)
                        {
                            ai2[j4] = i4 + l4;
                            float f3 = table2.widths[j4];
                            float f4 = 0.0F;
                            do
                            {
                                if(l4 >= ai[k1])
                                    continue label0;
                                f4 += af1[k1][l4++];
                            } while((double)Math.abs(f3 - f4) >= 0.0001D);
                        }

                        ai2[j4] = i4 + l4;
                        for(int j5 = 0; j5 < table2.getDimension().height; j5++)
                        {
                            for(int l5 = 0; l5 < table2.getDimension().width; l5++)
                            {
                                Object obj4 = table2.getElement(j5, l5);
                                if(obj4 == null)
                                    continue;
                                int i6 = i4 + l5;
                                if((com.lowagie.text.Cell.class).isInstance(obj4))
                                {
                                    Cell cell = (Cell)obj4;
                                    i6 = ai2[l5];
                                    int j6 = ai2[l5 + cell.getColspan()];
                                    cell.setColspan(j6 - i6);
                                }
                                ((Row)arraylist.get(j5 + k3)).addElement(obj4, i6);
                            }

                        }

                    } else
                    {
                        Object obj5 = getElement(l, k1);
                        if((com.lowagie.text.Cell.class).isInstance(obj5))
                        {
                            ((Cell)obj5).setRowspan((((Cell)((Row)rows.get(l)).getCell(k1)).getRowspan() + ai1[l]) - 1);
                            ((Cell)obj5).setColspan((((Cell)((Row)rows.get(l)).getCell(k1)).getColspan() + ai[k1]) - 1);
                            placeCell(arraylist, (Cell)obj5, new Point(k3, i4));
                        }
                    }
                    i4 += ai[k1];
                }

                k3 += ai1[l];
            }

            columns = i2;
            rows = arraylist;
            widths = af;
        }
    }

    private void fillEmptyMatrixCells()
    {
        try
        {
            for(int i = 0; i < rows.size(); i++)
            {
                for(int j = 0; j < columns; j++)
                    if(!((Row)rows.get(i)).isReserved(j))
                        addCell(defaultCell, new Point(i, j));

            }

        }
        catch(BadElementException badelementexception)
        {
            throw new ExceptionConverter(badelementexception);
        }
    }

    private boolean isValidLocation(Cell cell, Point point)
    {
        if(point.x < rows.size())
        {
            if(point.y + cell.getColspan() > columns)
                return false;
            int i = rows.size() - point.x <= cell.getRowspan() ? rows.size() - point.x : cell.getRowspan();
            int j = columns - point.y <= cell.getColspan() ? columns - point.y : cell.getColspan();
            for(int k = point.x; k < point.x + i; k++)
            {
                for(int l = point.y; l < point.y + j; l++)
                    if(((Row)rows.get(k)).isReserved(l))
                        return false;

            }

        } else
        if(point.y + cell.getColspan() > columns)
            return false;
        return true;
    }

    private void assumeTableDefaults(Cell cell)
    {
        if(cell.getBorder() == -1)
            cell.setBorder(defaultCell.getBorder());
        if(cell.getBorderWidth() == -1F)
            cell.setBorderWidth(defaultCell.getBorderWidth());
        if(cell.getBorderColor() == null)
            cell.setBorderColor(defaultCell.getBorderColor());
        if(cell.getBackgroundColor() == null)
            cell.setBackgroundColor(defaultCell.getBackgroundColor());
        if(cell.getHorizontalAlignment() == -1)
            cell.setHorizontalAlignment(defaultCell.getHorizontalAlignment());
        if(cell.getVerticalAlignment() == -1)
            cell.setVerticalAlignment(defaultCell.getVerticalAlignment());
    }

    private void placeCell(ArrayList arraylist, Cell cell, Point point)
    {
        Row row = null;
        int k = (point.x + cell.getRowspan()) - arraylist.size();
        assumeTableDefaults(cell);
        if(point.x + cell.getRowspan() > arraylist.size())
        {
            for(int i = 0; i < k; i++)
            {
                row = new Row(columns);
                arraylist.add(row);
            }

        }
        for(int j = point.x + 1; j < point.x + cell.getRowspan(); j++)
            if(!((Row)arraylist.get(j)).reserve(point.y, cell.getColspan()))
                throw new RuntimeException("addCell - error in reserve");

        row = (Row)arraylist.get(point.x);
        row.addElement(cell, point.y);
    }

    private void setCurrentLocationToNextValidPosition(Point point)
    {
        int i = point.x;
        int j = point.y;
        do
            if(j + 1 == columns)
            {
                i++;
                j = 0;
            } else
            {
                j++;
            }
        while(i < rows.size() && j < columns && ((Row)rows.get(i)).isReserved(j));
        curPosition = new Point(i, j);
    }

    public float[] getWidths(float f, float f1)
    {
        float af[] = new float[columns + 1];
        float f2;
        if(locked)
            f2 = (100F * width) / f1;
        else
            f2 = width;
        switch(alignment)
        {
        case 0: // '\0'
            af[0] = f;
            break;

        case 2: // '\002'
            af[0] = f + (f1 * (100F - f2)) / 100F;
            break;

        case 1: // '\001'
        default:
            af[0] = f + (f1 * (100F - f2)) / 200F;
            break;
        }
        f1 = (f1 * f2) / 100F;
        for(int i = 1; i < columns; i++)
            af[i] = af[i - 1] + (widths[i - 1] * f1) / 100F;

        af[columns] = af[0] + f1;
        return af;
    }

    public Iterator iterator()
    {
        return rows.iterator();
    }

    public PdfPTable createPdfPTable()
        throws BadElementException
    {
        if(!convert2pdfptable)
            throw new BadElementException("No error, just an old style table");
        setAutoFillEmptyCells(true);
        complete();
        PdfPTable pdfptable = new PdfPTable(widths);
        pdfptable.setComplete(complete);
        if(isNotAddedYet())
            pdfptable.setSkipFirstHeader(true);
        SimpleTable simpletable = new SimpleTable();
        simpletable.cloneNonPositionParameters(this);
        simpletable.setCellspacing(cellspacing);
        pdfptable.setTableEvent(simpletable);
        pdfptable.setHeaderRows(lastHeaderRow + 1);
        pdfptable.setSplitLate(cellsFitPage);
        pdfptable.setKeepTogether(tableFitsPage);
        if(!Float.isNaN(offset))
            pdfptable.setSpacingBefore(offset);
        pdfptable.setHorizontalAlignment(alignment);
        if(locked)
        {
            pdfptable.setTotalWidth(width);
            pdfptable.setLockedWidth(true);
        } else
        {
            pdfptable.setWidthPercentage(width);
        }
        for(Iterator iterator1 = iterator(); iterator1.hasNext();)
        {
            Row row = (Row)iterator1.next();
            int i = 0;
            while(i < row.getColumns()) 
            {
                Element element;
                if((element = (Element)row.getCell(i)) != null)
                {
                    PdfPCell pdfpcell;
                    if(element instanceof Table)
                        pdfpcell = new PdfPCell(((Table)element).createPdfPTable());
                    else
                    if(element instanceof Cell)
                    {
                        pdfpcell = ((Cell)element).createPdfPCell();
                        pdfpcell.setPadding(cellpadding + cellspacing / 2.0F);
                        SimpleCell simplecell = new SimpleCell(false);
                        simplecell.cloneNonPositionParameters((Cell)element);
                        simplecell.setSpacing(cellspacing * 2.0F);
                        pdfpcell.setCellEvent(simplecell);
                    } else
                    {
                        pdfpcell = new PdfPCell();
                    }
                    pdfptable.addCell(pdfpcell);
                }
                i++;
            }
        }

        return pdfptable;
    }

    public boolean isNotAddedYet()
    {
        return notAddedYet;
    }

    public void setNotAddedYet(boolean flag)
    {
        notAddedYet = flag;
    }

    public void flushContent()
    {
        setNotAddedYet(false);
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i < getLastHeaderRow() + 1; i++)
            arraylist.add(rows.get(i));

        rows = arraylist;
    }

    public boolean isComplete()
    {
        return complete;
    }

    public void setComplete(boolean flag)
    {
        complete = flag;
    }

    /**
     * @deprecated Method getDefaultLayout is deprecated
     */

    public Cell getDefaultLayout()
    {
        return getDefaultCell();
    }

    /**
     * @deprecated Method setDefaultLayout is deprecated
     */

    public void setDefaultLayout(Cell cell)
    {
        defaultCell = cell;
    }

    private int columns;
    private ArrayList rows;
    private Point curPosition;
    private Cell defaultCell;
    private int lastHeaderRow;
    private int alignment;
    private float cellpadding;
    private float cellspacing;
    private float width;
    private boolean locked;
    private float widths[];
    private boolean mTableInserted;
    protected boolean autoFillEmptyCells;
    boolean tableFitsPage;
    boolean cellsFitPage;
    float offset;
    protected boolean convert2pdfptable;
    protected boolean notAddedYet;
    protected boolean complete;
}
