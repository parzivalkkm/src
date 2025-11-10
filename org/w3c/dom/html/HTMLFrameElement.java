// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement

public interface HTMLFrameElement
    extends HTMLElement
{

    public abstract String getFrameBorder();

    public abstract void setFrameBorder(String s);

    public abstract String getLongDesc();

    public abstract void setLongDesc(String s);

    public abstract String getMarginHeight();

    public abstract void setMarginHeight(String s);

    public abstract String getMarginWidth();

    public abstract void setMarginWidth(String s);

    public abstract String getName();

    public abstract void setName(String s);

    public abstract boolean getNoResize();

    public abstract void setNoResize(boolean flag);

    public abstract String getScrolling();

    public abstract void setScrolling(String s);

    public abstract String getSrc();

    public abstract void setSrc(String s);
}
