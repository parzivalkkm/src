// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.parser;

import com.lowagie.text.pdf.CMapAwareDocumentFont;

// Referenced classes of package com.lowagie.text.pdf.parser:
//            PdfContentStreamProcessor, Matrix, GraphicsState

public class SimpleTextExtractingPdfContentStreamProcessor extends PdfContentStreamProcessor
{

    public SimpleTextExtractingPdfContentStreamProcessor()
    {
        lastTextLineMatrix = null;
        lastEndingTextMatrix = null;
        result = null;
    }

    public void reset()
    {
        super.reset();
        lastTextLineMatrix = null;
        lastEndingTextMatrix = null;
        result = new StringBuffer();
    }

    public String getResultantText()
    {
        return result.toString();
    }

    public void displayText(String s, Matrix matrix)
    {
        boolean flag = false;
        if(lastTextLineMatrix != null && lastTextLineMatrix.get(7) != getCurrentTextLineMatrix().get(7))
            flag = true;
        float f = getCurrentTextMatrix().get(6);
        if(flag)
            result.append('\n');
        else
        if(lastEndingTextMatrix != null)
        {
            float f1 = lastEndingTextMatrix.get(6);
            float f2 = (float)gs().font.getWidth(32) / 1000F;
            float f3 = (f2 * gs().fontSize + gs().characterSpacing + gs().wordSpacing) * gs().horizontalScaling;
            Matrix matrix1 = (new Matrix(f3, 0.0F)).multiply(getCurrentTextMatrix());
            float f4 = matrix1.get(6) - getCurrentTextMatrix().get(6);
            if(f - f1 > f4 / 2.0F)
                result.append(' ');
        }
        result.append(s);
        lastTextLineMatrix = getCurrentTextLineMatrix();
        lastEndingTextMatrix = matrix;
    }

    Matrix lastTextLineMatrix;
    Matrix lastEndingTextMatrix;
    StringBuffer result;
}
