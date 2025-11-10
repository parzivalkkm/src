// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLFormElement

public interface HTMLInputElement
    extends HTMLElement
{

    public abstract String getDefaultValue();

    public abstract void setDefaultValue(String s);

    public abstract boolean getDefaultChecked();

    public abstract void setDefaultChecked(boolean flag);

    public abstract HTMLFormElement getForm();

    public abstract String getAccept();

    public abstract void setAccept(String s);

    public abstract String getAccessKey();

    public abstract void setAccessKey(String s);

    public abstract String getAlign();

    public abstract void setAlign(String s);

    public abstract String getAlt();

    public abstract void setAlt(String s);

    public abstract boolean getChecked();

    public abstract void setChecked(boolean flag);

    public abstract boolean getDisabled();

    public abstract void setDisabled(boolean flag);

    public abstract int getMaxLength();

    public abstract void setMaxLength(int i);

    public abstract String getName();

    public abstract void setName(String s);

    public abstract boolean getReadOnly();

    public abstract void setReadOnly(boolean flag);

    public abstract String getSize();

    public abstract void setSize(String s);

    public abstract String getSrc();

    public abstract void setSrc(String s);

    public abstract int getTabIndex();

    public abstract void setTabIndex(int i);

    public abstract String getType();

    public abstract String getUseMap();

    public abstract void setUseMap(String s);

    public abstract String getValue();

    public abstract void setValue(String s);

    public abstract void blur();

    public abstract void focus();

    public abstract void select();

    public abstract void click();
}
