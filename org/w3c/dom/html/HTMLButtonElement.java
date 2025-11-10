// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLFormElement

public interface HTMLButtonElement
    extends HTMLElement
{

    public abstract HTMLFormElement getForm();

    public abstract String getAccessKey();

    public abstract void setAccessKey(String s);

    public abstract boolean getDisabled();

    public abstract void setDisabled(boolean flag);

    public abstract String getName();

    public abstract void setName(String s);

    public abstract int getTabIndex();

    public abstract void setTabIndex(int i);

    public abstract String getType();

    public abstract String getValue();

    public abstract void setValue(String s);
}
