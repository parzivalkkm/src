// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLTableCaptionElement, HTMLTableSectionElement, HTMLCollection

public interface HTMLTableElement
    extends HTMLElement
{

    public abstract HTMLTableCaptionElement getCaption();

    public abstract void setCaption(HTMLTableCaptionElement htmltablecaptionelement);

    public abstract HTMLTableSectionElement getTHead();

    public abstract void setTHead(HTMLTableSectionElement htmltablesectionelement);

    public abstract HTMLTableSectionElement getTFoot();

    public abstract void setTFoot(HTMLTableSectionElement htmltablesectionelement);

    public abstract HTMLCollection getRows();

    public abstract HTMLCollection getTBodies();

    public abstract String getAlign();

    public abstract void setAlign(String s);

    public abstract String getBgColor();

    public abstract void setBgColor(String s);

    public abstract String getBorder();

    public abstract void setBorder(String s);

    public abstract String getCellPadding();

    public abstract void setCellPadding(String s);

    public abstract String getCellSpacing();

    public abstract void setCellSpacing(String s);

    public abstract String getFrame();

    public abstract void setFrame(String s);

    public abstract String getRules();

    public abstract void setRules(String s);

    public abstract String getSummary();

    public abstract void setSummary(String s);

    public abstract String getWidth();

    public abstract void setWidth(String s);

    public abstract HTMLElement createTHead();

    public abstract void deleteTHead();

    public abstract HTMLElement createTFoot();

    public abstract void deleteTFoot();

    public abstract HTMLElement createCaption();

    public abstract void deleteCaption();

    public abstract HTMLElement insertRow(int i);

    public abstract void deleteRow(int i);
}
