// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLCollection

public interface HTMLTableRowElement
    extends HTMLElement
{

    public abstract int getRowIndex();

    public abstract void setRowIndex(int i);

    public abstract int getSectionRowIndex();

    public abstract void setSectionRowIndex(int i);

    public abstract HTMLCollection getCells();

    public abstract void setCells(HTMLCollection htmlcollection);

    public abstract String getAlign();

    public abstract void setAlign(String s);

    public abstract String getBgColor();

    public abstract void setBgColor(String s);

    public abstract String getCh();

    public abstract void setCh(String s);

    public abstract String getChOff();

    public abstract void setChOff(String s);

    public abstract String getVAlign();

    public abstract void setVAlign(String s);

    public abstract HTMLElement insertCell(int i);

    public abstract void deleteCell(int i);
}
