// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.events.PdfPTableEventForwarder;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfPCell, PdfPRow, PdfContentByte, PdfPTableEvent

public class PdfPTable
    implements LargeElement
{

    protected PdfPTable()
    {
        rows = new ArrayList();
        totalHeight = 0.0F;
        currentRowIdx = 0;
        defaultCell = new PdfPCell((Phrase)null);
        totalWidth = 0.0F;
        widthPercentage = 80F;
        horizontalAlignment = 1;
        skipFirstHeader = false;
        isColspan = false;
        runDirection = 0;
        lockedWidth = false;
        splitRows = true;
        splitLate = true;
        complete = true;
    }

    public PdfPTable(float af[])
    {
        rows = new ArrayList();
        totalHeight = 0.0F;
        currentRowIdx = 0;
        defaultCell = new PdfPCell((Phrase)null);
        totalWidth = 0.0F;
        widthPercentage = 80F;
        horizontalAlignment = 1;
        skipFirstHeader = false;
        isColspan = false;
        runDirection = 0;
        lockedWidth = false;
        splitRows = true;
        splitLate = true;
        complete = true;
        if(af == null)
            throw new NullPointerException("The widths array in PdfPTable constructor can not be null.");
        if(af.length == 0)
        {
            throw new IllegalArgumentException("The widths array in PdfPTable constructor can not have zero length.");
        } else
        {
            relativeWidths = new float[af.length];
            System.arraycopy(af, 0, relativeWidths, 0, af.length);
            absoluteWidths = new float[af.length];
            calculateWidths();
            currentRow = new PdfPCell[absoluteWidths.length];
            keepTogether = false;
            return;
        }
    }

    public PdfPTable(int i)
    {
        rows = new ArrayList();
        totalHeight = 0.0F;
        currentRowIdx = 0;
        defaultCell = new PdfPCell((Phrase)null);
        totalWidth = 0.0F;
        widthPercentage = 80F;
        horizontalAlignment = 1;
        skipFirstHeader = false;
        isColspan = false;
        runDirection = 0;
        lockedWidth = false;
        splitRows = true;
        splitLate = true;
        complete = true;
        if(i <= 0)
            throw new IllegalArgumentException("The number of columns in PdfPTable constructor must be greater than zero.");
        relativeWidths = new float[i];
        for(int j = 0; j < i; j++)
            relativeWidths[j] = 1.0F;

        absoluteWidths = new float[relativeWidths.length];
        calculateWidths();
        currentRow = new PdfPCell[absoluteWidths.length];
        keepTogether = false;
    }

    public PdfPTable(PdfPTable pdfptable)
    {
        rows = new ArrayList();
        totalHeight = 0.0F;
        currentRowIdx = 0;
        defaultCell = new PdfPCell((Phrase)null);
        totalWidth = 0.0F;
        widthPercentage = 80F;
        horizontalAlignment = 1;
        skipFirstHeader = false;
        isColspan = false;
        runDirection = 0;
        lockedWidth = false;
        splitRows = true;
        splitLate = true;
        complete = true;
        copyFormat(pdfptable);
        for(int i = 0; i < currentRow.length && pdfptable.currentRow[i] != null; i++)
            currentRow[i] = new PdfPCell(pdfptable.currentRow[i]);

        for(int j = 0; j < pdfptable.rows.size(); j++)
        {
            PdfPRow pdfprow = (PdfPRow)pdfptable.rows.get(j);
            if(pdfprow != null)
                pdfprow = new PdfPRow(pdfprow);
            rows.add(pdfprow);
        }

    }

    public static PdfPTable shallowCopy(PdfPTable pdfptable)
    {
        PdfPTable pdfptable1 = new PdfPTable();
        pdfptable1.copyFormat(pdfptable);
        return pdfptable1;
    }

    private void copyFormat(PdfPTable pdfptable)
    {
        relativeWidths = new float[pdfptable.getNumberOfColumns()];
        absoluteWidths = new float[pdfptable.getNumberOfColumns()];
        System.arraycopy(pdfptable.relativeWidths, 0, relativeWidths, 0, getNumberOfColumns());
        System.arraycopy(pdfptable.absoluteWidths, 0, absoluteWidths, 0, getNumberOfColumns());
        totalWidth = pdfptable.totalWidth;
        totalHeight = pdfptable.totalHeight;
        currentRowIdx = 0;
        tableEvent = pdfptable.tableEvent;
        runDirection = pdfptable.runDirection;
        defaultCell = new PdfPCell(pdfptable.defaultCell);
        currentRow = new PdfPCell[pdfptable.currentRow.length];
        isColspan = pdfptable.isColspan;
        splitRows = pdfptable.splitRows;
        spacingAfter = pdfptable.spacingAfter;
        spacingBefore = pdfptable.spacingBefore;
        headerRows = pdfptable.headerRows;
        footerRows = pdfptable.footerRows;
        lockedWidth = pdfptable.lockedWidth;
        extendLastRow = pdfptable.extendLastRow;
        headersInEvent = pdfptable.headersInEvent;
        widthPercentage = pdfptable.widthPercentage;
        splitLate = pdfptable.splitLate;
        skipFirstHeader = pdfptable.skipFirstHeader;
        horizontalAlignment = pdfptable.horizontalAlignment;
        keepTogether = pdfptable.keepTogether;
        complete = pdfptable.complete;
    }

    public void setWidths(float af[])
        throws DocumentException
    {
        if(af.length != getNumberOfColumns())
        {
            throw new DocumentException("Wrong number of columns.");
        } else
        {
            relativeWidths = new float[af.length];
            System.arraycopy(af, 0, relativeWidths, 0, af.length);
            absoluteWidths = new float[af.length];
            totalHeight = 0.0F;
            calculateWidths();
            calculateHeights(true);
            return;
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

    private void calculateWidths()
    {
        if(totalWidth <= 0.0F)
            return;
        float f = 0.0F;
        int i = getNumberOfColumns();
        for(int j = 0; j < i; j++)
            f += relativeWidths[j];

        for(int k = 0; k < i; k++)
            absoluteWidths[k] = (totalWidth * relativeWidths[k]) / f;

    }

    public void setTotalWidth(float f)
    {
        if(totalWidth == f)
        {
            return;
        } else
        {
            totalWidth = f;
            totalHeight = 0.0F;
            calculateWidths();
            calculateHeights(true);
            return;
        }
    }

    public void setTotalWidth(float af[])
        throws DocumentException
    {
        if(af.length != getNumberOfColumns())
            throw new DocumentException("Wrong number of columns.");
        totalWidth = 0.0F;
        for(int i = 0; i < af.length; i++)
            totalWidth += af[i];

        setWidths(af);
    }

    public void setWidthPercentage(float af[], Rectangle rectangle)
        throws DocumentException
    {
        if(af.length != getNumberOfColumns())
            throw new IllegalArgumentException("Wrong number of columns.");
        float f = 0.0F;
        for(int i = 0; i < af.length; i++)
            f += af[i];

        widthPercentage = (f / (rectangle.getRight() - rectangle.getLeft())) * 100F;
        setWidths(af);
    }

    public float getTotalWidth()
    {
        return totalWidth;
    }

    public float calculateHeights(boolean flag)
    {
        if(totalWidth <= 0.0F)
            return 0.0F;
        totalHeight = 0.0F;
        for(int i = 0; i < rows.size(); i++)
        {
            PdfPRow pdfprow = (PdfPRow)rows.get(i);
            if(pdfprow == null)
                continue;
            if(flag)
                pdfprow.setWidths(absoluteWidths);
            totalHeight += pdfprow.getMaxHeights();
        }

        return totalHeight;
    }

    public void calculateHeightsFast()
    {
        calculateHeights(false);
    }

    public PdfPCell getDefaultCell()
    {
        return defaultCell;
    }

    public void addCell(PdfPCell pdfpcell)
    {
        PdfPCell pdfpcell1 = new PdfPCell(pdfpcell);
        int i = pdfpcell1.getColspan();
        i = Math.max(i, 1);
        i = Math.min(i, currentRow.length - currentRowIdx);
        pdfpcell1.setColspan(i);
        if(i != 1)
            isColspan = true;
        int j = pdfpcell1.getRunDirection();
        if(j == 0)
            pdfpcell1.setRunDirection(runDirection);
        currentRow[currentRowIdx] = pdfpcell1;
        currentRowIdx += i;
        if(currentRowIdx >= currentRow.length)
        {
            int k = getNumberOfColumns();
            if(runDirection == 3)
            {
                PdfPCell apdfpcell[] = new PdfPCell[k];
                int l = currentRow.length;
                for(int i1 = 0; i1 < currentRow.length; i1++)
                {
                    PdfPCell pdfpcell2 = currentRow[i1];
                    int j1 = pdfpcell2.getColspan();
                    l -= j1;
                    apdfpcell[l] = pdfpcell2;
                    i1 += j1 - 1;
                }

                currentRow = apdfpcell;
            }
            PdfPRow pdfprow = new PdfPRow(currentRow);
            if(totalWidth > 0.0F)
            {
                pdfprow.setWidths(absoluteWidths);
                totalHeight += pdfprow.getMaxHeights();
            }
            rows.add(pdfprow);
            currentRow = new PdfPCell[k];
            currentRowIdx = 0;
        }
    }

    public void addCell(String s)
    {
        addCell(new Phrase(s));
    }

    public void addCell(PdfPTable pdfptable)
    {
        defaultCell.setTable(pdfptable);
        addCell(defaultCell);
        defaultCell.setTable(null);
    }

    public void addCell(Image image)
    {
        defaultCell.setImage(image);
        addCell(defaultCell);
        defaultCell.setImage(null);
    }

    public void addCell(Phrase phrase)
    {
        defaultCell.setPhrase(phrase);
        addCell(defaultCell);
        defaultCell.setPhrase(null);
    }

    public float writeSelectedRows(int i, int j, float f, float f1, PdfContentByte apdfcontentbyte[])
    {
        return writeSelectedRows(0, -1, i, j, f, f1, apdfcontentbyte);
    }

    public float writeSelectedRows(int i, int j, int k, int l, float f, float f1, PdfContentByte apdfcontentbyte[])
    {
        if(totalWidth <= 0.0F)
            throw new RuntimeException("The table width must be greater than zero.");
        int i1 = rows.size();
        if(k < 0)
            k = 0;
        if(l < 0)
            l = i1;
        else
            l = Math.min(l, i1);
        if(k >= l)
            return f1;
        int j1 = getNumberOfColumns();
        if(i < 0)
            i = 0;
        else
            i = Math.min(i, j1);
        if(j < 0)
            j = j1;
        else
            j = Math.min(j, j1);
        float f2 = f1;
        for(int k1 = k; k1 < l; k1++)
        {
            PdfPRow pdfprow = (PdfPRow)rows.get(k1);
            if(pdfprow != null)
            {
                pdfprow.writeCells(i, j, f, f1, apdfcontentbyte);
                f1 -= pdfprow.getMaxHeights();
            }
        }

        if(tableEvent != null && i == 0 && j == j1)
        {
            float af[] = new float[(l - k) + 1];
            af[0] = f2;
            for(int l1 = k; l1 < l; l1++)
            {
                PdfPRow pdfprow1 = (PdfPRow)rows.get(l1);
                float f3 = 0.0F;
                if(pdfprow1 != null)
                    f3 = pdfprow1.getMaxHeights();
                af[(l1 - k) + 1] = af[l1 - k] - f3;
            }

            tableEvent.tableLayout(this, getEventWidths(f, k, l, headersInEvent), af, headersInEvent ? headerRows : 0, k, apdfcontentbyte);
        }
        return f1;
    }

    public float writeSelectedRows(int i, int j, float f, float f1, PdfContentByte pdfcontentbyte)
    {
        return writeSelectedRows(0, -1, i, j, f, f1, pdfcontentbyte);
    }

    public float writeSelectedRows(int i, int j, int k, int l, float f, float f1, PdfContentByte pdfcontentbyte)
    {
        int i1 = getNumberOfColumns();
        if(i < 0)
            i = 0;
        else
            i = Math.min(i, i1);
        if(j < 0)
            j = i1;
        else
            j = Math.min(j, i1);
        boolean flag = i != 0 || j != i1;
        if(flag)
        {
            float f2 = 0.0F;
            for(int j1 = i; j1 < j; j1++)
                f2 += absoluteWidths[j1];

            pdfcontentbyte.saveState();
            float f3 = i != 0 ? 0.0F : 10000F;
            float f5 = j != i1 ? 0.0F : 10000F;
            pdfcontentbyte.rectangle(f - f3, -10000F, f2 + f3 + f5, 20000F);
            pdfcontentbyte.clip();
            pdfcontentbyte.newPath();
        }
        PdfContentByte apdfcontentbyte[] = beginWritingRows(pdfcontentbyte);
        float f4 = writeSelectedRows(i, j, k, l, f, f1, apdfcontentbyte);
        endWritingRows(apdfcontentbyte);
        if(flag)
            pdfcontentbyte.restoreState();
        return f4;
    }

    public static PdfContentByte[] beginWritingRows(PdfContentByte pdfcontentbyte)
    {
        return (new PdfContentByte[] {
            pdfcontentbyte, pdfcontentbyte.getDuplicate(), pdfcontentbyte.getDuplicate(), pdfcontentbyte.getDuplicate()
        });
    }

    public static void endWritingRows(PdfContentByte apdfcontentbyte[])
    {
        PdfContentByte pdfcontentbyte = apdfcontentbyte[0];
        pdfcontentbyte.saveState();
        pdfcontentbyte.add(apdfcontentbyte[1]);
        pdfcontentbyte.restoreState();
        pdfcontentbyte.saveState();
        pdfcontentbyte.setLineCap(2);
        pdfcontentbyte.resetRGBColorStroke();
        pdfcontentbyte.add(apdfcontentbyte[2]);
        pdfcontentbyte.restoreState();
        pdfcontentbyte.add(apdfcontentbyte[3]);
    }

    public int size()
    {
        return rows.size();
    }

    public float getTotalHeight()
    {
        return totalHeight;
    }

    public float getRowHeight(int i)
    {
        if(totalWidth <= 0.0F || i < 0 || i >= rows.size())
            return 0.0F;
        PdfPRow pdfprow = (PdfPRow)rows.get(i);
        if(pdfprow == null)
            return 0.0F;
        else
            return pdfprow.getMaxHeights();
    }

    public float getHeaderHeight()
    {
        float f = 0.0F;
        int i = Math.min(rows.size(), headerRows);
        for(int j = 0; j < i; j++)
        {
            PdfPRow pdfprow = (PdfPRow)rows.get(j);
            if(pdfprow != null)
                f += pdfprow.getMaxHeights();
        }

        return f;
    }

    public float getFooterHeight()
    {
        float f = 0.0F;
        int i = Math.max(0, headerRows - footerRows);
        int j = Math.min(rows.size(), headerRows);
        for(int k = i; k < j; k++)
        {
            PdfPRow pdfprow = (PdfPRow)rows.get(k);
            if(pdfprow != null)
                f += pdfprow.getMaxHeights();
        }

        return f;
    }

    public boolean deleteRow(int i)
    {
        if(i < 0 || i >= rows.size())
            return false;
        if(totalWidth > 0.0F)
        {
            PdfPRow pdfprow = (PdfPRow)rows.get(i);
            if(pdfprow != null)
                totalHeight -= pdfprow.getMaxHeights();
        }
        rows.remove(i);
        if(i < headerRows)
        {
            headerRows--;
            if(i >= headerRows - footerRows)
                footerRows--;
        }
        return true;
    }

    public boolean deleteLastRow()
    {
        return deleteRow(rows.size() - 1);
    }

    public void deleteBodyRows()
    {
        ArrayList arraylist = new ArrayList();
        for(int i = 0; i < headerRows; i++)
            arraylist.add(rows.get(i));

        rows = arraylist;
        totalHeight = 0.0F;
        if(totalWidth > 0.0F)
            totalHeight = getHeaderHeight();
    }

    public int getNumberOfColumns()
    {
        return relativeWidths.length;
    }

    public int getHeaderRows()
    {
        return headerRows;
    }

    public void setHeaderRows(int i)
    {
        if(i < 0)
            i = 0;
        headerRows = i;
    }

    public ArrayList getChunks()
    {
        return new ArrayList();
    }

    public int type()
    {
        return 23;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return true;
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

    public float getWidthPercentage()
    {
        return widthPercentage;
    }

    public void setWidthPercentage(float f)
    {
        widthPercentage = f;
    }

    public int getHorizontalAlignment()
    {
        return horizontalAlignment;
    }

    public void setHorizontalAlignment(int i)
    {
        horizontalAlignment = i;
    }

    public PdfPRow getRow(int i)
    {
        return (PdfPRow)rows.get(i);
    }

    public ArrayList getRows()
    {
        return rows;
    }

    public void setTableEvent(PdfPTableEvent pdfptableevent)
    {
        if(pdfptableevent == null)
            tableEvent = null;
        else
        if(tableEvent == null)
            tableEvent = pdfptableevent;
        else
        if(tableEvent instanceof PdfPTableEventForwarder)
        {
            ((PdfPTableEventForwarder)tableEvent).addTableEvent(pdfptableevent);
        } else
        {
            PdfPTableEventForwarder pdfptableeventforwarder = new PdfPTableEventForwarder();
            pdfptableeventforwarder.addTableEvent(tableEvent);
            pdfptableeventforwarder.addTableEvent(pdfptableevent);
            tableEvent = pdfptableeventforwarder;
        }
    }

    public PdfPTableEvent getTableEvent()
    {
        return tableEvent;
    }

    public float[] getAbsoluteWidths()
    {
        return absoluteWidths;
    }

    float[][] getEventWidths(float f, int i, int j, boolean flag)
    {
        if(flag)
        {
            i = Math.max(i, headerRows);
            j = Math.max(j, headerRows);
        }
        float af[][] = new float[((flag ? headerRows : 0) + j) - i][];
        if(isColspan)
        {
            int k = 0;
            if(flag)
            {
                for(int i1 = 0; i1 < headerRows; i1++)
                {
                    PdfPRow pdfprow1 = (PdfPRow)rows.get(i1);
                    if(pdfprow1 == null)
                        k++;
                    else
                        af[k++] = pdfprow1.getEventWidth(f);
                }

            }
            for(; i < j; i++)
            {
                PdfPRow pdfprow = (PdfPRow)rows.get(i);
                if(pdfprow == null)
                    k++;
                else
                    af[k++] = pdfprow.getEventWidth(f);
            }

        } else
        {
            int l = getNumberOfColumns();
            float af1[] = new float[l + 1];
            af1[0] = f;
            for(int j1 = 0; j1 < l; j1++)
                af1[j1 + 1] = af1[j1] + absoluteWidths[j1];

            for(int k1 = 0; k1 < af.length; k1++)
                af[k1] = af1;

        }
        return af;
    }

    public boolean isSkipFirstHeader()
    {
        return skipFirstHeader;
    }

    public void setSkipFirstHeader(boolean flag)
    {
        skipFirstHeader = flag;
    }

    public void setRunDirection(int i)
    {
        switch(i)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
            runDirection = i;
            break;

        default:
            throw new RuntimeException("Invalid run direction: " + i);
        }
    }

    public int getRunDirection()
    {
        return runDirection;
    }

    public boolean isLockedWidth()
    {
        return lockedWidth;
    }

    public void setLockedWidth(boolean flag)
    {
        lockedWidth = flag;
    }

    public boolean isSplitRows()
    {
        return splitRows;
    }

    public void setSplitRows(boolean flag)
    {
        splitRows = flag;
    }

    public void setSpacingBefore(float f)
    {
        spacingBefore = f;
    }

    public void setSpacingAfter(float f)
    {
        spacingAfter = f;
    }

    public float spacingBefore()
    {
        return spacingBefore;
    }

    public float spacingAfter()
    {
        return spacingAfter;
    }

    public boolean isExtendLastRow()
    {
        return extendLastRow;
    }

    public void setExtendLastRow(boolean flag)
    {
        extendLastRow = flag;
    }

    public boolean isHeadersInEvent()
    {
        return headersInEvent;
    }

    public void setHeadersInEvent(boolean flag)
    {
        headersInEvent = flag;
    }

    public boolean isSplitLate()
    {
        return splitLate;
    }

    public void setSplitLate(boolean flag)
    {
        splitLate = flag;
    }

    public void setKeepTogether(boolean flag)
    {
        keepTogether = flag;
    }

    public boolean getKeepTogether()
    {
        return keepTogether;
    }

    public int getFooterRows()
    {
        return footerRows;
    }

    public void setFooterRows(int i)
    {
        if(i < 0)
            i = 0;
        footerRows = i;
    }

    public void completeRow()
    {
        while(currentRowIdx > 0) 
            addCell(defaultCell);
    }

    public void flushContent()
    {
        deleteBodyRows();
        setSkipFirstHeader(true);
    }

    public boolean isComplete()
    {
        return complete;
    }

    public void setComplete(boolean flag)
    {
        complete = flag;
    }

    public static final int BASECANVAS = 0;
    public static final int BACKGROUNDCANVAS = 1;
    public static final int LINECANVAS = 2;
    public static final int TEXTCANVAS = 3;
    protected ArrayList rows;
    protected float totalHeight;
    protected PdfPCell currentRow[];
    protected int currentRowIdx;
    protected PdfPCell defaultCell;
    protected float totalWidth;
    protected float relativeWidths[];
    protected float absoluteWidths[];
    protected PdfPTableEvent tableEvent;
    protected int headerRows;
    protected float widthPercentage;
    private int horizontalAlignment;
    private boolean skipFirstHeader;
    protected boolean isColspan;
    protected int runDirection;
    private boolean lockedWidth;
    private boolean splitRows;
    protected float spacingBefore;
    protected float spacingAfter;
    private boolean extendLastRow;
    private boolean headersInEvent;
    private boolean splitLate;
    private boolean keepTogether;
    protected boolean complete;
    private int footerRows;
}
