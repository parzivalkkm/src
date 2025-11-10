// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;


// Referenced classes of package com.lowagie.text:
//            ElementListener, Rectangle, HeaderFooter

public interface DocListener
    extends ElementListener
{

    public abstract void open();

    public abstract void close();

    public abstract boolean newPage();

    public abstract boolean setPageSize(Rectangle rectangle);

    public abstract boolean setMargins(float f, float f1, float f2, float f3);

    public abstract boolean setMarginMirroring(boolean flag);

    public abstract void setPageCount(int i);

    public abstract void resetPageCount();

    public abstract void setHeader(HeaderFooter headerfooter);

    public abstract void resetHeader();

    public abstract void setFooter(HeaderFooter headerfooter);

    public abstract void resetFooter();
}
