// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLFormElement, HTMLCollection

public interface HTMLSelectElement
    extends HTMLElement
{

    public abstract String getType();

    public abstract int getSelectedIndex();

    public abstract void setSelectedIndex(int i);

    public abstract String getValue();

    public abstract void setValue(String s);

    public abstract int getLength();

    public abstract HTMLFormElement getForm();

    public abstract HTMLCollection getOptions();

    public abstract boolean getDisabled();

    public abstract void setDisabled(boolean flag);

    public abstract boolean getMultiple();

    public abstract void setMultiple(boolean flag);

    public abstract String getName();

    public abstract void setName(String s);

    public abstract int getSize();

    public abstract void setSize(int i);

    public abstract int getTabIndex();

    public abstract void setTabIndex(int i);

    public abstract void add(HTMLElement htmlelement, HTMLElement htmlelement1);

    public abstract void remove(int i);

    public abstract void blur();

    public abstract void focus();
}
