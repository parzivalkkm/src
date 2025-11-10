// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import com.lowagie.text.Rectangle;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfArray, PdfNumber, PdfObject

public class PdfRectangle extends PdfArray
{

    public PdfRectangle(float f, float f1, float f2, float f3, int i)
    {
        llx = 0.0F;
        lly = 0.0F;
        urx = 0.0F;
        ury = 0.0F;
        if(i == 90 || i == 270)
        {
            llx = f1;
            lly = f;
            urx = f3;
            ury = f2;
        } else
        {
            llx = f;
            lly = f1;
            urx = f2;
            ury = f3;
        }
        super.add(new PdfNumber(llx));
        super.add(new PdfNumber(lly));
        super.add(new PdfNumber(urx));
        super.add(new PdfNumber(ury));
    }

    public PdfRectangle(float f, float f1, float f2, float f3)
    {
        this(f, f1, f2, f3, 0);
    }

    public PdfRectangle(float f, float f1, int i)
    {
        this(0.0F, 0.0F, f, f1, i);
    }

    public PdfRectangle(float f, float f1)
    {
        this(0.0F, 0.0F, f, f1, 0);
    }

    public PdfRectangle(Rectangle rectangle, int i)
    {
        this(rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), i);
    }

    public PdfRectangle(Rectangle rectangle)
    {
        this(rectangle.getLeft(), rectangle.getBottom(), rectangle.getRight(), rectangle.getTop(), 0);
    }

    public Rectangle getRectangle()
    {
        return new Rectangle(left(), bottom(), right(), top());
    }

    public boolean add(PdfObject pdfobject)
    {
        return false;
    }

    public boolean add(float af[])
    {
        return false;
    }

    public boolean add(int ai[])
    {
        return false;
    }

    public void addFirst(PdfObject pdfobject)
    {
    }

    public float left()
    {
        return llx;
    }

    public float right()
    {
        return urx;
    }

    public float top()
    {
        return ury;
    }

    public float bottom()
    {
        return lly;
    }

    public float left(int i)
    {
        return llx + (float)i;
    }

    public float right(int i)
    {
        return urx - (float)i;
    }

    public float top(int i)
    {
        return ury - (float)i;
    }

    public float bottom(int i)
    {
        return lly + (float)i;
    }

    public float width()
    {
        return urx - llx;
    }

    public float height()
    {
        return ury - lly;
    }

    public PdfRectangle rotate()
    {
        return new PdfRectangle(lly, llx, ury, urx, 0);
    }

    private float llx;
    private float lly;
    private float urx;
    private float ury;
}
