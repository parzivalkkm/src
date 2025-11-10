// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfPCell, ColumnText, PdfContentByte, ByteBuffer, 
//            PdfPCellEvent

public class PdfPRow
{

    public PdfPRow(PdfPCell apdfpcell[])
    {
        maxHeight = 0.0F;
        calculated = false;
        cells = apdfpcell;
        widths = new float[apdfpcell.length];
    }

    public PdfPRow(PdfPRow pdfprow)
    {
        maxHeight = 0.0F;
        calculated = false;
        maxHeight = pdfprow.maxHeight;
        calculated = pdfprow.calculated;
        cells = new PdfPCell[pdfprow.cells.length];
        for(int i = 0; i < cells.length; i++)
            if(pdfprow.cells[i] != null)
                cells[i] = new PdfPCell(pdfprow.cells[i]);

        widths = new float[cells.length];
        System.arraycopy(pdfprow.widths, 0, widths, 0, cells.length);
    }

    public boolean setWidths(float af[])
    {
        if(af.length != cells.length)
            return false;
        System.arraycopy(af, 0, widths, 0, cells.length);
        float f = 0.0F;
        calculated = false;
        for(int i = 0; i < af.length; i++)
        {
            PdfPCell pdfpcell = cells[i];
            pdfpcell.setLeft(f);
            for(int j = i + pdfpcell.getColspan(); i < j; i++)
                f += af[i];

            i--;
            pdfpcell.setRight(f);
            pdfpcell.setTop(0.0F);
        }

        return true;
    }

    public float calculateHeights()
    {
        maxHeight = 0.0F;
        for(int i = 0; i < cells.length; i++)
        {
            PdfPCell pdfpcell = cells[i];
            if(pdfpcell == null)
                continue;
            boolean flag = pdfpcell.getRotation() == 90 || pdfpcell.getRotation() == 270;
            Image image = pdfpcell.getImage();
            if(image != null)
            {
                image.scalePercent(100F);
                float f = flag ? image.getScaledHeight() : image.getScaledWidth();
                float f2 = (pdfpcell.getRight() - pdfpcell.getEffectivePaddingRight() - pdfpcell.getEffectivePaddingLeft() - pdfpcell.getLeft()) / f;
                image.scalePercent(f2 * 100F);
                float f4 = flag ? image.getScaledWidth() : image.getScaledHeight();
                pdfpcell.setBottom(pdfpcell.getTop() - pdfpcell.getEffectivePaddingTop() - pdfpcell.getEffectivePaddingBottom() - f4);
            } else
            if(flag && pdfpcell.hasFixedHeight())
            {
                pdfpcell.setBottom(pdfpcell.getTop() - pdfpcell.getFixedHeight());
            } else
            {
                ColumnText columntext = ColumnText.duplicate(pdfpcell.getColumn());
                float f3;
                float f5;
                float f6;
                float f7;
                if(flag)
                {
                    f3 = 20000F;
                    f5 = pdfpcell.getRight() - pdfpcell.getEffectivePaddingRight();
                    f6 = 0.0F;
                    f7 = pdfpcell.getLeft() + pdfpcell.getEffectivePaddingLeft();
                } else
                {
                    f3 = pdfpcell.isNoWrap() ? 20000F : pdfpcell.getRight() - pdfpcell.getEffectivePaddingRight();
                    f5 = pdfpcell.getTop() - pdfpcell.getEffectivePaddingTop();
                    f6 = pdfpcell.getLeft() + pdfpcell.getEffectivePaddingLeft();
                    f7 = pdfpcell.hasFixedHeight() ? (f5 + pdfpcell.getEffectivePaddingBottom()) - pdfpcell.getFixedHeight() : -1.073742E+009F;
                }
                setColumn(columntext, f6, f7, f3, f5);
                try
                {
                    columntext.go(true);
                }
                catch(DocumentException documentexception)
                {
                    throw new ExceptionConverter(documentexception);
                }
                if(flag)
                {
                    pdfpcell.setBottom(pdfpcell.getTop() - pdfpcell.getEffectivePaddingTop() - pdfpcell.getEffectivePaddingBottom() - columntext.getFilledWidth());
                } else
                {
                    float f8 = columntext.getYLine();
                    if(pdfpcell.isUseDescender())
                        f8 += columntext.getDescender();
                    pdfpcell.setBottom(f8 - pdfpcell.getEffectivePaddingBottom());
                }
            }
            float f1 = pdfpcell.getFixedHeight();
            if(f1 <= 0.0F)
                f1 = pdfpcell.getHeight();
            if(f1 < pdfpcell.getFixedHeight())
                f1 = pdfpcell.getFixedHeight();
            else
            if(f1 < pdfpcell.getMinimumHeight())
                f1 = pdfpcell.getMinimumHeight();
            if(f1 > maxHeight)
                maxHeight = f1;
        }

        calculated = true;
        return maxHeight;
    }

    public void writeBorderAndBackground(float f, float f1, PdfPCell pdfpcell, PdfContentByte apdfcontentbyte[])
    {
        java.awt.Color color = pdfpcell.getBackgroundColor();
        if(color != null || pdfpcell.hasBorders())
        {
            float f2 = pdfpcell.getRight() + f;
            float f3 = pdfpcell.getTop() + f1;
            float f4 = pdfpcell.getLeft() + f;
            float f5 = f3 - maxHeight;
            if(color != null)
            {
                PdfContentByte pdfcontentbyte = apdfcontentbyte[1];
                pdfcontentbyte.setColorFill(color);
                pdfcontentbyte.rectangle(f4, f5, f2 - f4, f3 - f5);
                pdfcontentbyte.fill();
            }
            if(pdfpcell.hasBorders())
            {
                Rectangle rectangle = new Rectangle(f4, f5, f2, f3);
                rectangle.cloneNonPositionParameters(pdfpcell);
                rectangle.setBackgroundColor(null);
                PdfContentByte pdfcontentbyte1 = apdfcontentbyte[2];
                pdfcontentbyte1.rectangle(rectangle);
            }
        }
    }

    private void saveAndRotateCanvases(PdfContentByte apdfcontentbyte[], float f, float f1, float f2, float f3, float f4, float f5)
    {
        byte byte0 = 4;
        if(canvasesPos == null)
            canvasesPos = new int[byte0 * 2];
        for(int i = 0; i < byte0; i++)
        {
            ByteBuffer bytebuffer = apdfcontentbyte[i].getInternalBuffer();
            canvasesPos[i * 2] = bytebuffer.size();
            apdfcontentbyte[i].saveState();
            apdfcontentbyte[i].concatCTM(f, f1, f2, f3, f4, f5);
            canvasesPos[i * 2 + 1] = bytebuffer.size();
        }

    }

    private void restoreCanvases(PdfContentByte apdfcontentbyte[])
    {
        byte byte0 = 4;
        for(int i = 0; i < byte0; i++)
        {
            ByteBuffer bytebuffer = apdfcontentbyte[i].getInternalBuffer();
            int j = bytebuffer.size();
            apdfcontentbyte[i].restoreState();
            if(j == canvasesPos[i * 2 + 1])
                bytebuffer.setSize(canvasesPos[i * 2]);
        }

    }

    private float setColumn(ColumnText columntext, float f, float f1, float f2, float f3)
    {
        if(f > f2)
            f2 = f;
        if(f1 > f3)
            f3 = f1;
        columntext.setSimpleColumn(f, f1, f2, f3);
        return f3;
    }

    public void writeCells(int i, int j, float f, float f1, PdfContentByte apdfcontentbyte[])
    {
        int l;
        if(!calculated)
            calculateHeights();
        if(j < 0)
            j = cells.length;
        else
            j = Math.min(j, cells.length);
        if(i < 0)
            i = 0;
        if(i >= j)
            return;
        int k;
        for(k = i; k >= 0 && cells[k] == null; k--)
            f -= widths[k - 1];

        f -= cells[k].getLeft();
        l = k;
_L3:
        if(l >= j) goto _L2; else goto _L1
_L1:
        PdfPCell pdfpcell;
        float f2;
        ColumnText columntext;
        pdfpcell = cells[l];
        if(pdfpcell == null)
            continue; /* Loop/switch isn't completed */
        writeBorderAndBackground(f, f1, pdfpcell, apdfcontentbyte);
        Image image = pdfpcell.getImage();
        f2 = 0.0F;
        switch(pdfpcell.getVerticalAlignment())
        {
        case 6: // '\006'
            f2 = (((pdfpcell.getTop() + f1) - maxHeight) + pdfpcell.getHeight()) - pdfpcell.getEffectivePaddingTop();
            break;

        case 5: // '\005'
            f2 = (pdfpcell.getTop() + f1 + (pdfpcell.getHeight() - maxHeight) / 2.0F) - pdfpcell.getEffectivePaddingTop();
            break;

        default:
            f2 = (pdfpcell.getTop() + f1) - pdfpcell.getEffectivePaddingTop();
            break;
        }
        if(image != null)
        {
            if(pdfpcell.getRotation() != 0)
            {
                image = Image.getInstance(image);
                image.setRotation(image.getImageRotation() + (float)(((double)pdfpcell.getRotation() * 3.1415926535897931D) / 180D));
            }
            boolean flag = false;
            if(pdfpcell.getHeight() > maxHeight)
            {
                image.scalePercent(100F);
                float f5 = (maxHeight - pdfpcell.getEffectivePaddingTop() - pdfpcell.getEffectivePaddingBottom()) / image.getScaledHeight();
                image.scalePercent(f5 * 100F);
                flag = true;
            }
            float f6 = pdfpcell.getLeft() + f + pdfpcell.getEffectivePaddingLeft();
            if(flag)
            {
                switch(pdfpcell.getHorizontalAlignment())
                {
                case 1: // '\001'
                    f6 = f + ((pdfpcell.getLeft() + pdfpcell.getEffectivePaddingLeft() + pdfpcell.getRight()) - pdfpcell.getEffectivePaddingRight() - image.getScaledWidth()) / 2.0F;
                    break;

                case 2: // '\002'
                    f6 = (f + pdfpcell.getRight()) - pdfpcell.getEffectivePaddingRight() - image.getScaledWidth();
                    break;
                }
                f2 = (pdfpcell.getTop() + f1) - pdfpcell.getEffectivePaddingTop();
            }
            image.setAbsolutePosition(f6, f2 - image.getScaledHeight());
            try
            {
                apdfcontentbyte[3].addImage(image);
            }
            catch(DocumentException documentexception)
            {
                throw new ExceptionConverter(documentexception);
            }
            break MISSING_BLOCK_LABEL_1469;
        }
        if(pdfpcell.getRotation() != 90 && pdfpcell.getRotation() != 270)
            break MISSING_BLOCK_LABEL_1062;
        float f3 = maxHeight - pdfpcell.getEffectivePaddingTop() - pdfpcell.getEffectivePaddingBottom();
        float f7 = pdfpcell.getWidth() - pdfpcell.getEffectivePaddingLeft() - pdfpcell.getEffectivePaddingRight();
        columntext = ColumnText.duplicate(pdfpcell.getColumn());
        columntext.setCanvases(apdfcontentbyte);
        columntext.setSimpleColumn(0.0F, 0.0F, f3 + 0.001F, -f7);
        try
        {
            columntext.go(true);
        }
        catch(DocumentException documentexception1)
        {
            throw new ExceptionConverter(documentexception1);
        }
        float f10 = -columntext.getYLine();
        if(f3 <= 0.0F || f7 <= 0.0F)
            f10 = 0.0F;
        if(f10 <= 0.0F)
            break MISSING_BLOCK_LABEL_1469;
        if(pdfpcell.isUseDescender())
            f10 -= columntext.getDescender();
        columntext = ColumnText.duplicate(pdfpcell.getColumn());
        columntext.setCanvases(apdfcontentbyte);
        columntext.setSimpleColumn(0.0F, -0.001F, f3 + 0.001F, f10);
        if(pdfpcell.getRotation() == 90)
        {
            float f14 = ((pdfpcell.getTop() + f1) - maxHeight) + pdfpcell.getEffectivePaddingBottom();
            float f11;
            switch(pdfpcell.getVerticalAlignment())
            {
            case 6: // '\006'
                f11 = (pdfpcell.getLeft() + f + pdfpcell.getWidth()) - pdfpcell.getEffectivePaddingRight();
                break;

            case 5: // '\005'
                f11 = pdfpcell.getLeft() + f + (((pdfpcell.getWidth() + pdfpcell.getEffectivePaddingLeft()) - pdfpcell.getEffectivePaddingRight()) + f10) / 2.0F;
                break;

            default:
                f11 = pdfpcell.getLeft() + f + pdfpcell.getEffectivePaddingLeft() + f10;
                break;
            }
            saveAndRotateCanvases(apdfcontentbyte, 0.0F, 1.0F, -1F, 0.0F, f11, f14);
        } else
        {
            float f15 = (pdfpcell.getTop() + f1) - pdfpcell.getEffectivePaddingTop();
            float f12;
            switch(pdfpcell.getVerticalAlignment())
            {
            case 6: // '\006'
                f12 = pdfpcell.getLeft() + f + pdfpcell.getEffectivePaddingLeft();
                break;

            case 5: // '\005'
                f12 = pdfpcell.getLeft() + f + ((pdfpcell.getWidth() + pdfpcell.getEffectivePaddingLeft()) - pdfpcell.getEffectivePaddingRight() - f10) / 2.0F;
                break;

            default:
                f12 = (pdfpcell.getLeft() + f + pdfpcell.getWidth()) - pdfpcell.getEffectivePaddingRight() - f10;
                break;
            }
            saveAndRotateCanvases(apdfcontentbyte, 0.0F, -1F, 1.0F, 0.0F, f12, f15);
        }
        try
        {
            columntext.go();
        }
        catch(DocumentException documentexception3)
        {
            throw new ExceptionConverter(documentexception3);
        }
        restoreCanvases(apdfcontentbyte);
        break MISSING_BLOCK_LABEL_1469;
        Exception exception;
        exception;
        restoreCanvases(apdfcontentbyte);
        throw exception;
        ColumnText columntext1;
        float f4 = pdfpcell.getFixedHeight();
        float f8 = (pdfpcell.getRight() + f) - pdfpcell.getEffectivePaddingRight();
        float f9 = pdfpcell.getLeft() + f + pdfpcell.getEffectivePaddingLeft();
        if(pdfpcell.isNoWrap())
            switch(pdfpcell.getHorizontalAlignment())
            {
            case 1: // '\001'
                f8 += 10000F;
                f9 -= 10000F;
                break;

            case 2: // '\002'
                if(pdfpcell.getRotation() == 180)
                    f8 += 20000F;
                else
                    f9 -= 20000F;
                break;

            default:
                if(pdfpcell.getRotation() == 180)
                    f9 -= 20000F;
                else
                    f8 += 20000F;
                break;
            }
        columntext1 = ColumnText.duplicate(pdfpcell.getColumn());
        columntext1.setCanvases(apdfcontentbyte);
        float f13 = f2 - (maxHeight - pdfpcell.getEffectivePaddingTop() - pdfpcell.getEffectivePaddingBottom());
        if(f4 > 0.0F && pdfpcell.getHeight() > maxHeight)
        {
            f2 = (pdfpcell.getTop() + f1) - pdfpcell.getEffectivePaddingTop();
            f13 = ((pdfpcell.getTop() + f1) - maxHeight) + pdfpcell.getEffectivePaddingBottom();
        }
        if(f2 <= f13 && !columntext1.zeroHeightElement() || f9 >= f8)
            break MISSING_BLOCK_LABEL_1469;
        columntext1.setSimpleColumn(f9, f13 - 0.001F, f8, f2);
        if(pdfpcell.getRotation() == 180)
        {
            float f16 = f9 + f8;
            float f17 = (((f1 + f1) - maxHeight) + pdfpcell.getEffectivePaddingBottom()) - pdfpcell.getEffectivePaddingTop();
            saveAndRotateCanvases(apdfcontentbyte, -1F, 0.0F, 0.0F, -1F, f16, f17);
        }
        try
        {
            columntext1.go();
        }
        catch(DocumentException documentexception2)
        {
            throw new ExceptionConverter(documentexception2);
        }
        if(pdfpcell.getRotation() == 180)
            restoreCanvases(apdfcontentbyte);
        break MISSING_BLOCK_LABEL_1469;
        Exception exception1;
        exception1;
        if(pdfpcell.getRotation() == 180)
            restoreCanvases(apdfcontentbyte);
        throw exception1;
        PdfPCellEvent pdfpcellevent = pdfpcell.getCellEvent();
        if(pdfpcellevent != null)
        {
            Rectangle rectangle = new Rectangle(pdfpcell.getLeft() + f, (pdfpcell.getTop() + f1) - maxHeight, pdfpcell.getRight() + f, pdfpcell.getTop() + f1);
            pdfpcellevent.cellLayout(pdfpcell, rectangle, apdfcontentbyte);
        }
        l++;
          goto _L3
_L2:
    }

    public boolean isCalculated()
    {
        return calculated;
    }

    public float getMaxHeights()
    {
        if(calculated)
            return maxHeight;
        else
            return calculateHeights();
    }

    public void setMaxHeights(float f)
    {
        maxHeight = f;
    }

    float[] getEventWidth(float f)
    {
        int i = 0;
        for(int j = 0; j < cells.length; j++)
            if(cells[j] != null)
                i++;

        float af[] = new float[i + 1];
        i = 0;
        af[i++] = f;
        for(int k = 0; k < cells.length; k++)
            if(cells[k] != null)
            {
                af[i] = af[i - 1] + cells[k].getWidth();
                i++;
            }

        return af;
    }

    public PdfPRow splitRow(float f)
    {
        PdfPCell apdfpcell[] = new PdfPCell[cells.length];
        float af[] = new float[cells.length];
        float af1[] = new float[cells.length];
        boolean flag = true;
        for(int i = 0; i < cells.length; i++)
        {
            PdfPCell pdfpcell = cells[i];
            if(pdfpcell == null)
                continue;
            af[i] = pdfpcell.getFixedHeight();
            af1[i] = pdfpcell.getMinimumHeight();
            Image image = pdfpcell.getImage();
            PdfPCell pdfpcell2 = new PdfPCell(pdfpcell);
            if(image != null)
            {
                if(f > pdfpcell.getEffectivePaddingBottom() + pdfpcell.getEffectivePaddingTop() + 2.0F)
                {
                    pdfpcell2.setPhrase(null);
                    flag = false;
                }
            } else
            {
                ColumnText columntext = ColumnText.duplicate(pdfpcell.getColumn());
                float f2 = pdfpcell.getLeft() + pdfpcell.getEffectivePaddingLeft();
                float f3 = (pdfpcell.getTop() + pdfpcell.getEffectivePaddingBottom()) - f;
                float f4 = pdfpcell.getRight() - pdfpcell.getEffectivePaddingRight();
                float f5 = pdfpcell.getTop() - pdfpcell.getEffectivePaddingTop();
                float f1;
                switch(pdfpcell.getRotation())
                {
                case 90: // 'Z'
                case 270: 
                    f1 = setColumn(columntext, f3, f2, f5, f4);
                    break;

                default:
                    f1 = setColumn(columntext, f2, f3, pdfpcell.isNoWrap() ? 20000F : f4, f5);
                    break;
                }
                int k;
                try
                {
                    k = columntext.go(true);
                }
                catch(DocumentException documentexception)
                {
                    throw new ExceptionConverter(documentexception);
                }
                boolean flag1 = columntext.getYLine() == f1;
                if(flag1)
                {
                    pdfpcell2.setColumn(ColumnText.duplicate(pdfpcell.getColumn()));
                    columntext.setFilledWidth(0.0F);
                } else
                if((k & 1) == 0)
                {
                    pdfpcell2.setColumn(columntext);
                    columntext.setFilledWidth(0.0F);
                } else
                {
                    pdfpcell2.setPhrase(null);
                }
                flag = flag && flag1;
            }
            apdfpcell[i] = pdfpcell2;
            pdfpcell.setFixedHeight(f);
        }

        if(flag)
        {
            for(int j = 0; j < cells.length; j++)
            {
                PdfPCell pdfpcell1 = cells[j];
                if(pdfpcell1 == null)
                    continue;
                if(af[j] > 0.0F)
                    pdfpcell1.setFixedHeight(af[j]);
                else
                    pdfpcell1.setMinimumHeight(af1[j]);
            }

            return null;
        } else
        {
            calculateHeights();
            PdfPRow pdfprow = new PdfPRow(apdfpcell);
            pdfprow.widths = (float[])widths.clone();
            pdfprow.calculateHeights();
            return pdfprow;
        }
    }

    public PdfPCell[] getCells()
    {
        return cells;
    }

    public static final float BOTTOM_LIMIT = -1.073742E+009F;
    public static final float RIGHT_LIMIT = 20000F;
    protected PdfPCell cells[];
    protected float widths[];
    protected float maxHeight;
    protected boolean calculated;
    private int canvasesPos[];
}
