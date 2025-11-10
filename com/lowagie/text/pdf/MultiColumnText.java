// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import java.util.ArrayList;

// Referenced classes of package com.lowagie.text.pdf:
//            ColumnText, PdfDocument, PdfContentByte

public class MultiColumnText
    implements Element
{
    private class ColumnDef
    {

        float[] resolvePositions(int i)
        {
            if(i == 4)
                return resolvePositions(left);
            else
                return resolvePositions(right);
        }

        private float[] resolvePositions(float af[])
        {
            if(!isSimple())
            {
                af[1] = top;
                return af;
            }
            if(top == -1F)
            {
                throw new RuntimeException("resolvePositions called with top=AUTOMATIC (-1).  Top position must be set befure lines can be resolved");
            } else
            {
                af[1] = top;
                af[3] = getColumnBottom();
                return af;
            }
        }

        private boolean isSimple()
        {
            return left.length == 4 && right.length == 4 && left[0] == left[2] && right[0] == right[2];
        }

        private float left[];
        private float right[];


        ColumnDef(float af[], float af1[])
        {
            super();
            left = af;
            right = af1;
        }

        ColumnDef(float f, float f1)
        {
            super();
            left = new float[4];
            left[0] = f;
            left[1] = top;
            left[2] = f;
            if(desiredHeight == -1F || top == -1F)
                left[3] = -1F;
            else
                left[3] = top - desiredHeight;
            right = new float[4];
            right[0] = f1;
            right[1] = top;
            right[2] = f1;
            if(desiredHeight == -1F || top == -1F)
                right[3] = -1F;
            else
                right[3] = top - desiredHeight;
        }
    }


    public MultiColumnText()
    {
        this(-1F);
    }

    public MultiColumnText(float f)
    {
        simple = true;
        currentColumn = 0;
        nextY = -1F;
        columnsRightToLeft = false;
        columnDefs = new ArrayList();
        desiredHeight = f;
        top = -1F;
        columnText = new ColumnText(null);
        totalHeight = 0.0F;
    }

    public MultiColumnText(float f, float f1)
    {
        simple = true;
        currentColumn = 0;
        nextY = -1F;
        columnsRightToLeft = false;
        columnDefs = new ArrayList();
        desiredHeight = f1;
        top = f;
        nextY = f;
        columnText = new ColumnText(null);
        totalHeight = 0.0F;
    }

    public boolean isOverflow()
    {
        return overflow;
    }

    public void useColumnParams(ColumnText columntext)
    {
        columnText.setSimpleVars(columntext);
    }

    public void addColumn(float af[], float af1[])
    {
        ColumnDef columndef = new ColumnDef(af, af1);
        if(!columndef.isSimple())
            simple = false;
        columnDefs.add(columndef);
    }

    public void addSimpleColumn(float f, float f1)
    {
        ColumnDef columndef = new ColumnDef(f, f1);
        columnDefs.add(columndef);
    }

    public void addRegularColumns(float f, float f1, float f2, int i)
    {
        float f3 = f;
        float f4 = f1 - f;
        float f5 = (f4 - f2 * (float)(i - 1)) / (float)i;
        for(int j = 0; j < i; j++)
        {
            addSimpleColumn(f3, f3 + f5);
            f3 += f5 + f2;
        }

    }

    public void addText(Phrase phrase)
    {
        columnText.addText(phrase);
    }

    public void addText(Chunk chunk)
    {
        columnText.addText(chunk);
    }

    public void addElement(Element element)
        throws DocumentException
    {
        if(simple)
            columnText.addElement(element);
        else
        if(element instanceof Phrase)
            columnText.addText((Phrase)element);
        else
        if(element instanceof Chunk)
            columnText.addText((Chunk)element);
        else
            throw new DocumentException("Can't add " + element.getClass() + " to MultiColumnText with complex columns");
    }

    public float write(PdfContentByte pdfcontentbyte, PdfDocument pdfdocument, float f)
        throws DocumentException
    {
        document = pdfdocument;
        columnText.setCanvas(pdfcontentbyte);
        if(columnDefs.isEmpty())
            throw new DocumentException("MultiColumnText has no columns");
        overflow = false;
        pageBottom = pdfdocument.bottom();
        float f1 = 0.0F;
        boolean flag = false;
        try
        {
            do
            {
                if(flag)
                    break;
                if(top == -1F)
                    top = pdfdocument.getVerticalPosition(true);
                else
                if(nextY == -1F)
                    nextY = pdfdocument.getVerticalPosition(true);
                ColumnDef columndef = (ColumnDef)columnDefs.get(getCurrentColumn());
                columnText.setYLine(top);
                float af[] = columndef.resolvePositions(4);
                float af1[] = columndef.resolvePositions(8);
                if(pdfdocument.isMarginMirroring() && pdfdocument.getPageNumber() % 2 == 0)
                {
                    float f2 = pdfdocument.rightMargin() - pdfdocument.left();
                    af = (float[])af.clone();
                    af1 = (float[])af1.clone();
                    for(int j = 0; j < af.length; j += 2)
                        af[j] -= f2;

                    for(int k = 0; k < af1.length; k += 2)
                        af1[k] -= f2;

                }
                f1 = Math.max(f1, getHeight(af, af1));
                if(columndef.isSimple())
                    columnText.setSimpleColumn(af[2], af[3], af1[0], af1[1]);
                else
                    columnText.setColumns(af, af1);
                int i = columnText.go();
                if((i & 1) != 0)
                {
                    flag = true;
                    top = columnText.getYLine();
                    continue;
                }
                if(shiftCurrentColumn())
                {
                    top = nextY;
                    continue;
                }
                totalHeight += f1;
                if(desiredHeight != -1F && totalHeight >= desiredHeight)
                {
                    overflow = true;
                    break;
                }
                f = nextY;
                newPage();
                f1 = 0.0F;
            } while(true);
        }
        catch(DocumentException documentexception)
        {
            documentexception.printStackTrace();
            throw documentexception;
        }
        if(desiredHeight == -1F && columnDefs.size() == 1)
            f1 = f - columnText.getYLine();
        return f1;
    }

    private void newPage()
        throws DocumentException
    {
        resetCurrentColumn();
        if(desiredHeight == -1F)
            top = nextY = -1F;
        else
            top = nextY;
        totalHeight = 0.0F;
        if(document != null)
            document.newPage();
    }

    private float getHeight(float af[], float af1[])
    {
        float f = 1.401298E-045F;
        float f1 = 3.402823E+038F;
        for(int i = 0; i < af.length; i += 2)
        {
            f1 = Math.min(f1, af[i + 1]);
            f = Math.max(f, af[i + 1]);
        }

        for(int j = 0; j < af1.length; j += 2)
        {
            f1 = Math.min(f1, af1[j + 1]);
            f = Math.max(f, af1[j + 1]);
        }

        return f - f1;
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
        return 40;
    }

    public ArrayList getChunks()
    {
        return null;
    }

    public boolean isContent()
    {
        return true;
    }

    public boolean isNestable()
    {
        return false;
    }

    private float getColumnBottom()
    {
        if(desiredHeight == -1F)
            return pageBottom;
        else
            return Math.max(top - (desiredHeight - totalHeight), pageBottom);
    }

    public void nextColumn()
        throws DocumentException
    {
        currentColumn = (currentColumn + 1) % columnDefs.size();
        top = nextY;
        if(currentColumn == 0)
            newPage();
    }

    public int getCurrentColumn()
    {
        if(columnsRightToLeft)
            return columnDefs.size() - currentColumn - 1;
        else
            return currentColumn;
    }

    public void resetCurrentColumn()
    {
        currentColumn = 0;
    }

    public boolean shiftCurrentColumn()
    {
        if(currentColumn + 1 < columnDefs.size())
        {
            currentColumn++;
            return true;
        } else
        {
            return false;
        }
    }

    public void setColumnsRightToLeft(boolean flag)
    {
        columnsRightToLeft = flag;
    }

    public void setSpaceCharRatio(float f)
    {
        columnText.setSpaceCharRatio(f);
    }

    public void setRunDirection(int i)
    {
        columnText.setRunDirection(i);
    }

    public void setArabicOptions(int i)
    {
        columnText.setArabicOptions(i);
    }

    public void setAlignment(int i)
    {
        columnText.setAlignment(i);
    }

    public static final float AUTOMATIC = -1F;
    private float desiredHeight;
    private float totalHeight;
    private boolean overflow;
    private float top;
    private float pageBottom;
    private ColumnText columnText;
    private ArrayList columnDefs;
    private boolean simple;
    private int currentColumn;
    private float nextY;
    private boolean columnsRightToLeft;
    private PdfDocument document;



}
