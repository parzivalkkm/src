// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.*;
import com.lowagie.text.pdf.events.PdfPCellEventForwarder;
import java.util.List;

// Referenced classes of package com.lowagie.text.pdf:
//            ColumnText, PdfPTable, PdfPCellEvent

public class PdfPCell extends Rectangle
{

    public PdfPCell()
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        column = new ColumnText(null);
        verticalAlignment = 4;
        paddingLeft = 2.0F;
        paddingRight = 2.0F;
        paddingTop = 2.0F;
        paddingBottom = 2.0F;
        fixedHeight = 0.0F;
        noWrap = false;
        colspan = 1;
        useBorderPadding = false;
        borderWidth = 0.5F;
        border = 15;
        column.setLeading(0.0F, 1.0F);
    }

    public PdfPCell(Phrase phrase1)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        column = new ColumnText(null);
        verticalAlignment = 4;
        paddingLeft = 2.0F;
        paddingRight = 2.0F;
        paddingTop = 2.0F;
        paddingBottom = 2.0F;
        fixedHeight = 0.0F;
        noWrap = false;
        colspan = 1;
        useBorderPadding = false;
        borderWidth = 0.5F;
        border = 15;
        column.addText(phrase = phrase1);
        column.setLeading(0.0F, 1.0F);
    }

    public PdfPCell(Image image1)
    {
        this(image1, false);
    }

    public PdfPCell(Image image1, boolean flag)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        column = new ColumnText(null);
        verticalAlignment = 4;
        paddingLeft = 2.0F;
        paddingRight = 2.0F;
        paddingTop = 2.0F;
        paddingBottom = 2.0F;
        fixedHeight = 0.0F;
        noWrap = false;
        colspan = 1;
        useBorderPadding = false;
        borderWidth = 0.5F;
        border = 15;
        if(flag)
        {
            image = image1;
            column.setLeading(0.0F, 1.0F);
            setPadding(borderWidth / 2.0F);
        } else
        {
            column.addText(phrase = new Phrase(new Chunk(image1, 0.0F, 0.0F)));
            column.setLeading(0.0F, 1.0F);
            setPadding(0.0F);
        }
    }

    public PdfPCell(PdfPTable pdfptable)
    {
        this(pdfptable, ((PdfPCell) (null)));
    }

    public PdfPCell(PdfPTable pdfptable, PdfPCell pdfpcell)
    {
        super(0.0F, 0.0F, 0.0F, 0.0F);
        column = new ColumnText(null);
        verticalAlignment = 4;
        paddingLeft = 2.0F;
        paddingRight = 2.0F;
        paddingTop = 2.0F;
        paddingBottom = 2.0F;
        fixedHeight = 0.0F;
        noWrap = false;
        colspan = 1;
        useBorderPadding = false;
        borderWidth = 0.5F;
        border = 15;
        column.setLeading(0.0F, 1.0F);
        table = pdfptable;
        pdfptable.setWidthPercentage(100F);
        pdfptable.setExtendLastRow(true);
        column.addElement(pdfptable);
        if(pdfpcell != null)
        {
            cloneNonPositionParameters(pdfpcell);
            verticalAlignment = pdfpcell.verticalAlignment;
            paddingLeft = pdfpcell.paddingLeft;
            paddingRight = pdfpcell.paddingRight;
            paddingTop = pdfpcell.paddingTop;
            paddingBottom = pdfpcell.paddingBottom;
            colspan = pdfpcell.colspan;
            cellEvent = pdfpcell.cellEvent;
            useDescender = pdfpcell.useDescender;
            useBorderPadding = pdfpcell.useBorderPadding;
            rotation = pdfpcell.rotation;
        } else
        {
            setPadding(0.0F);
        }
    }

    public PdfPCell(PdfPCell pdfpcell)
    {
        super(pdfpcell.llx, pdfpcell.lly, pdfpcell.urx, pdfpcell.ury);
        column = new ColumnText(null);
        verticalAlignment = 4;
        paddingLeft = 2.0F;
        paddingRight = 2.0F;
        paddingTop = 2.0F;
        paddingBottom = 2.0F;
        fixedHeight = 0.0F;
        noWrap = false;
        colspan = 1;
        useBorderPadding = false;
        cloneNonPositionParameters(pdfpcell);
        verticalAlignment = pdfpcell.verticalAlignment;
        paddingLeft = pdfpcell.paddingLeft;
        paddingRight = pdfpcell.paddingRight;
        paddingTop = pdfpcell.paddingTop;
        paddingBottom = pdfpcell.paddingBottom;
        phrase = pdfpcell.phrase;
        fixedHeight = pdfpcell.fixedHeight;
        minimumHeight = pdfpcell.minimumHeight;
        noWrap = pdfpcell.noWrap;
        colspan = pdfpcell.colspan;
        if(pdfpcell.table != null)
            table = new PdfPTable(pdfpcell.table);
        image = Image.getInstance(pdfpcell.image);
        cellEvent = pdfpcell.cellEvent;
        useDescender = pdfpcell.useDescender;
        column = ColumnText.duplicate(pdfpcell.column);
        useBorderPadding = pdfpcell.useBorderPadding;
        rotation = pdfpcell.rotation;
    }

    public void addElement(Element element)
    {
        if(table != null)
        {
            table = null;
            column.setText(null);
        }
        column.addElement(element);
    }

    public Phrase getPhrase()
    {
        return phrase;
    }

    public void setPhrase(Phrase phrase1)
    {
        table = null;
        image = null;
        column.setText(phrase = phrase1);
    }

    public int getHorizontalAlignment()
    {
        return column.getAlignment();
    }

    public void setHorizontalAlignment(int i)
    {
        column.setAlignment(i);
    }

    public int getVerticalAlignment()
    {
        return verticalAlignment;
    }

    public void setVerticalAlignment(int i)
    {
        if(table != null)
            table.setExtendLastRow(i == 4);
        verticalAlignment = i;
    }

    public float getEffectivePaddingLeft()
    {
        if(isUseBorderPadding())
        {
            float f = getBorderWidthLeft() / (isUseVariableBorders() ? 1.0F : 2.0F);
            return paddingLeft + f;
        } else
        {
            return paddingLeft;
        }
    }

    public float getPaddingLeft()
    {
        return paddingLeft;
    }

    public void setPaddingLeft(float f)
    {
        paddingLeft = f;
    }

    public float getEffectivePaddingRight()
    {
        if(isUseBorderPadding())
        {
            float f = getBorderWidthRight() / (isUseVariableBorders() ? 1.0F : 2.0F);
            return paddingRight + f;
        } else
        {
            return paddingRight;
        }
    }

    public float getPaddingRight()
    {
        return paddingRight;
    }

    public void setPaddingRight(float f)
    {
        paddingRight = f;
    }

    public float getEffectivePaddingTop()
    {
        if(isUseBorderPadding())
        {
            float f = getBorderWidthTop() / (isUseVariableBorders() ? 1.0F : 2.0F);
            return paddingTop + f;
        } else
        {
            return paddingTop;
        }
    }

    public float getPaddingTop()
    {
        return paddingTop;
    }

    public void setPaddingTop(float f)
    {
        paddingTop = f;
    }

    public float getEffectivePaddingBottom()
    {
        if(isUseBorderPadding())
        {
            float f = getBorderWidthBottom() / (isUseVariableBorders() ? 1.0F : 2.0F);
            return paddingBottom + f;
        } else
        {
            return paddingBottom;
        }
    }

    public float getPaddingBottom()
    {
        return paddingBottom;
    }

    public void setPaddingBottom(float f)
    {
        paddingBottom = f;
    }

    public void setPadding(float f)
    {
        paddingBottom = f;
        paddingTop = f;
        paddingLeft = f;
        paddingRight = f;
    }

    public boolean isUseBorderPadding()
    {
        return useBorderPadding;
    }

    public void setUseBorderPadding(boolean flag)
    {
        useBorderPadding = flag;
    }

    public void setLeading(float f, float f1)
    {
        column.setLeading(f, f1);
    }

    public float getLeading()
    {
        return column.getLeading();
    }

    public float getMultipliedLeading()
    {
        return column.getMultipliedLeading();
    }

    public void setIndent(float f)
    {
        column.setIndent(f);
    }

    public float getIndent()
    {
        return column.getIndent();
    }

    public float getExtraParagraphSpace()
    {
        return column.getExtraParagraphSpace();
    }

    public void setExtraParagraphSpace(float f)
    {
        column.setExtraParagraphSpace(f);
    }

    public void setFixedHeight(float f)
    {
        fixedHeight = f;
        minimumHeight = 0.0F;
    }

    public float getFixedHeight()
    {
        return fixedHeight;
    }

    public boolean hasFixedHeight()
    {
        return getFixedHeight() > 0.0F;
    }

    public void setMinimumHeight(float f)
    {
        minimumHeight = f;
        fixedHeight = 0.0F;
    }

    public float getMinimumHeight()
    {
        return minimumHeight;
    }

    public boolean hasMinimumHeight()
    {
        return getMinimumHeight() > 0.0F;
    }

    public boolean isNoWrap()
    {
        return noWrap;
    }

    public void setNoWrap(boolean flag)
    {
        noWrap = flag;
    }

    public PdfPTable getTable()
    {
        return table;
    }

    void setTable(PdfPTable pdfptable)
    {
        table = pdfptable;
        column.setText(null);
        image = null;
        if(pdfptable != null)
        {
            pdfptable.setExtendLastRow(verticalAlignment == 4);
            column.addElement(pdfptable);
            pdfptable.setWidthPercentage(100F);
        }
    }

    public int getColspan()
    {
        return colspan;
    }

    public void setColspan(int i)
    {
        colspan = i;
    }

    public void setFollowingIndent(float f)
    {
        column.setFollowingIndent(f);
    }

    public float getFollowingIndent()
    {
        return column.getFollowingIndent();
    }

    public void setRightIndent(float f)
    {
        column.setRightIndent(f);
    }

    public float getRightIndent()
    {
        return column.getRightIndent();
    }

    public float getSpaceCharRatio()
    {
        return column.getSpaceCharRatio();
    }

    public void setSpaceCharRatio(float f)
    {
        column.setSpaceCharRatio(f);
    }

    public void setRunDirection(int i)
    {
        column.setRunDirection(i);
    }

    public int getRunDirection()
    {
        return column.getRunDirection();
    }

    public Image getImage()
    {
        return image;
    }

    public void setImage(Image image1)
    {
        column.setText(null);
        table = null;
        image = image1;
    }

    public PdfPCellEvent getCellEvent()
    {
        return cellEvent;
    }

    public void setCellEvent(PdfPCellEvent pdfpcellevent)
    {
        if(pdfpcellevent == null)
            cellEvent = null;
        else
        if(cellEvent == null)
            cellEvent = pdfpcellevent;
        else
        if(cellEvent instanceof PdfPCellEventForwarder)
        {
            ((PdfPCellEventForwarder)cellEvent).addCellEvent(pdfpcellevent);
        } else
        {
            PdfPCellEventForwarder pdfpcelleventforwarder = new PdfPCellEventForwarder();
            pdfpcelleventforwarder.addCellEvent(cellEvent);
            pdfpcelleventforwarder.addCellEvent(pdfpcellevent);
            cellEvent = pdfpcelleventforwarder;
        }
    }

    public int getArabicOptions()
    {
        return column.getArabicOptions();
    }

    public void setArabicOptions(int i)
    {
        column.setArabicOptions(i);
    }

    public boolean isUseAscender()
    {
        return column.isUseAscender();
    }

    public void setUseAscender(boolean flag)
    {
        column.setUseAscender(flag);
    }

    public boolean isUseDescender()
    {
        return useDescender;
    }

    public void setUseDescender(boolean flag)
    {
        useDescender = flag;
    }

    public ColumnText getColumn()
    {
        return column;
    }

    public List getCompositeElements()
    {
        return getColumn().compositeElements;
    }

    public void setColumn(ColumnText columntext)
    {
        column = columntext;
    }

    public int getRotation()
    {
        return rotation;
    }

    public void setRotation(int i)
    {
        if(i < 0)
            i += 360;
        else
            i %= 360;
        if(i % 90 != 0)
        {
            throw new IllegalArgumentException("Rotation must be a multiple of 90.");
        } else
        {
            rotation = i;
            return;
        }
    }

    private ColumnText column;
    private int verticalAlignment;
    private float paddingLeft;
    private float paddingRight;
    private float paddingTop;
    private float paddingBottom;
    private float fixedHeight;
    private float minimumHeight;
    private boolean noWrap;
    private PdfPTable table;
    private int colspan;
    private Image image;
    private PdfPCellEvent cellEvent;
    private boolean useDescender;
    private boolean useBorderPadding;
    protected Phrase phrase;
    private int rotation;
}
