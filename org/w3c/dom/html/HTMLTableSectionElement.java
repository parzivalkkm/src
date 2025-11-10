// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLCollection

public interface HTMLTableSectionElement
    extends HTMLElement
{

    public abstract String getAlign();

    public abstract void setAlign(String s);

    public abstract String getCh();

    public abstract void setCh(String s);

    public abstract String getChOff();

    public abstract void setChOff(String s);

    public abstract String getVAlign();

    public abstract void setVAlign(String s);

    public abstract HTMLCollection getRows();

    public abstract HTMLElement insertRow(int i);

    public abstract void deleteRow(int i);
}
