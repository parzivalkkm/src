// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLFormElement

public interface HTMLOptionElement
    extends HTMLElement
{

    public abstract HTMLFormElement getForm();

    public abstract boolean getDefaultSelected();

    public abstract void setDefaultSelected(boolean flag);

    public abstract String getText();

    public abstract int getIndex();

    public abstract void setIndex(int i);

    public abstract boolean getDisabled();

    public abstract void setDisabled(boolean flag);

    public abstract String getLabel();

    public abstract void setLabel(String s);

    public abstract boolean getSelected();

    public abstract String getValue();

    public abstract void setValue(String s);
}
