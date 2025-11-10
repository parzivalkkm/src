// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfCell

public class PdfTable extends Rectangle
{

    PdfTable(Table table1, float f, float f1, float f2)
    {
        super(f, f2, f1, f2);
        table = table1;
        table1.complete();
        cloneNonPositionParameters(table1);
        columns = table1.getColumns();
        positions = table1.getWidths(f, f1 - f);
        setLeft(positions[0]);
        setRight(positions[positions.length - 1]);
        headercells = new ArrayList();
        cells = new ArrayList();
        updateRowAdditionsInternal();
    }

    void updateRowAdditions()
    {
        table.complete();
        updateRowAdditionsInternal();
        table.deleteAllRows();
    }

    private void updateRowAdditionsInternal()
    {
        int i = rows();
        int j = 0;
        int k = 0;
        int l = table.getLastHeaderRow() + 1;
        ArrayList arraylist = new ArrayList();
        int i1 = table.size() + 1;
        float af[] = new float[i1];
        for(int j1 = 0; j1 < i1; j1++)
            af[j1] = getBottom();

        Iterator iterator = table.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            boolean flag = false;
            Row row = (Row)iterator.next();
            if(row.isEmpty())
            {
                if(j < i1 - 1 && af[j + 1] > af[j])
                    af[j + 1] = af[j];
            } else
            {
                for(int l1 = 0; l1 < row.getColumns(); l1++)
                {
                    Cell cell = (Cell)row.getCell(l1);
                    if(cell == null)
                        continue;
                    PdfCell pdfcell = new PdfCell(cell, j + i, positions[l1], positions[l1 + cell.getColspan()], af[j], cellspacing(), cellpadding());
                    if(j < l)
                    {
                        pdfcell.setHeader();
                        headercells.add(pdfcell);
                        if(!table.isNotAddedYet())
                            continue;
                    }
                    try
                    {
                        if(af[j] - pdfcell.getHeight() - cellpadding() < af[j + pdfcell.rowspan()])
                            af[j + pdfcell.rowspan()] = af[j] - pdfcell.getHeight() - cellpadding();
                    }
                    catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception)
                    {
                        if(af[j] - pdfcell.getHeight() < af[i1 - 1])
                            af[i1 - 1] = af[j] - pdfcell.getHeight();
                    }
                    pdfcell.setGroupNumber(k);
                    flag |= cell.getGroupChange();
                    arraylist.add(pdfcell);
                }

            }
            j++;
            if(flag)
                k++;
        } while(true);
        int k1 = arraylist.size();
        for(int i2 = 0; i2 < k1; i2++)
        {
            PdfCell pdfcell1 = (PdfCell)arraylist.get(i2);
            try
            {
                pdfcell1.setBottom(af[(pdfcell1.rownumber() - i) + pdfcell1.rowspan()]);
            }
            catch(ArrayIndexOutOfBoundsException arrayindexoutofboundsexception1)
            {
                pdfcell1.setBottom(af[i1 - 1]);
            }
        }

        cells.addAll(arraylist);
        setBottom(af[i1 - 1]);
    }

    int rows()
    {
        return cells.isEmpty() ? 0 : ((PdfCell)cells.get(cells.size() - 1)).rownumber() + 1;
    }

    public int type()
    {
        return 22;
    }

    ArrayList getHeaderCells()
    {
        return headercells;
    }

    boolean hasHeader()
    {
        return !headercells.isEmpty();
    }

    ArrayList getCells()
    {
        return cells;
    }

    int columns()
    {
        return columns;
    }

    final float cellpadding()
    {
        return table.getPadding();
    }

    final float cellspacing()
    {
        return table.getSpacing();
    }

    public final boolean hasToFitPageTable()
    {
        return table.isTableFitsPage();
    }

    public final boolean hasToFitPageCells()
    {
        return table.isCellsFitPage();
    }

    public float getOffset()
    {
        return table.getOffset();
    }

    private int columns;
    private ArrayList headercells;
    private ArrayList cells;
    protected Table table;
    protected float positions[];
}
