// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;
import java.io.IOException;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfContentByte, PageResources, PdfArray, PdfNumber, 
//            PdfFormXObject, PdfWriter, ByteBuffer, PdfIndirectReference, 
//            PdfTransparencyGroup, PdfOCG, PdfName, PdfObject, 
//            PdfStream

public class PdfTemplate extends PdfContentByte
{

    protected PdfTemplate()
    {
        super(null);
        bBox = new Rectangle(0.0F, 0.0F);
        type = 1;
    }

    PdfTemplate(PdfWriter pdfwriter)
    {
        super(pdfwriter);
        bBox = new Rectangle(0.0F, 0.0F);
        type = 1;
        pageResources = new PageResources();
        pageResources.addDefaultColor(pdfwriter.getDefaultColorspace());
        thisReference = writer.getPdfIndirectReference();
    }

    public static PdfTemplate createTemplate(PdfWriter pdfwriter, float f, float f1)
    {
        return createTemplate(pdfwriter, f, f1, null);
    }

    static PdfTemplate createTemplate(PdfWriter pdfwriter, float f, float f1, PdfName pdfname)
    {
        PdfTemplate pdftemplate = new PdfTemplate(pdfwriter);
        pdftemplate.setWidth(f);
        pdftemplate.setHeight(f1);
        pdfwriter.addDirectTemplateSimple(pdftemplate, pdfname);
        return pdftemplate;
    }

    public void setWidth(float f)
    {
        bBox.setLeft(0.0F);
        bBox.setRight(f);
    }

    public void setHeight(float f)
    {
        bBox.setBottom(0.0F);
        bBox.setTop(f);
    }

    public float getWidth()
    {
        return bBox.getWidth();
    }

    public float getHeight()
    {
        return bBox.getHeight();
    }

    public Rectangle getBoundingBox()
    {
        return bBox;
    }

    public void setBoundingBox(Rectangle rectangle)
    {
        bBox = rectangle;
    }

    public void setLayer(PdfOCG pdfocg)
    {
        layer = pdfocg;
    }

    public PdfOCG getLayer()
    {
        return layer;
    }

    public void setMatrix(float f, float f1, float f2, float f3, float f4, float f5)
    {
        matrix = new PdfArray();
        matrix.add(new PdfNumber(f));
        matrix.add(new PdfNumber(f1));
        matrix.add(new PdfNumber(f2));
        matrix.add(new PdfNumber(f3));
        matrix.add(new PdfNumber(f4));
        matrix.add(new PdfNumber(f5));
    }

    PdfArray getMatrix()
    {
        return matrix;
    }

    public PdfIndirectReference getIndirectReference()
    {
        return thisReference;
    }

    public void beginVariableText()
    {
        content.append("/Tx BMC ");
    }

    public void endVariableText()
    {
        content.append("EMC ");
    }

    PdfObject getResources()
    {
        return getPageResources().getResources();
    }

    PdfStream getFormXObject(int i)
        throws IOException
    {
        return new PdfFormXObject(this, i);
    }

    public PdfContentByte getDuplicate()
    {
        PdfTemplate pdftemplate = new PdfTemplate();
        pdftemplate.writer = writer;
        pdftemplate.pdf = pdf;
        pdftemplate.thisReference = thisReference;
        pdftemplate.pageResources = pageResources;
        pdftemplate.bBox = new Rectangle(bBox);
        pdftemplate.group = group;
        pdftemplate.layer = layer;
        if(matrix != null)
            pdftemplate.matrix = new PdfArray(matrix);
        pdftemplate.separator = separator;
        return pdftemplate;
    }

    public int getType()
    {
        return type;
    }

    PageResources getPageResources()
    {
        return pageResources;
    }

    public PdfTransparencyGroup getGroup()
    {
        return group;
    }

    public void setGroup(PdfTransparencyGroup pdftransparencygroup)
    {
        group = pdftransparencygroup;
    }

    public static final int TYPE_TEMPLATE = 1;
    public static final int TYPE_IMPORTED = 2;
    public static final int TYPE_PATTERN = 3;
    protected int type;
    protected PdfIndirectReference thisReference;
    protected PageResources pageResources;
    protected Rectangle bBox;
    protected PdfArray matrix;
    protected PdfTransparencyGroup group;
    protected PdfOCG layer;
}
