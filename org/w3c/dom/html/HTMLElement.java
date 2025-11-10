// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;

import org.w3c.dom.Element;

public interface HTMLElement
    extends Element
{

    public abstract String getId();

    public abstract void setId(String s);

    public abstract String getTitle();

    public abstract void setTitle(String s);

    public abstract String getLang();

    public abstract void setLang(String s);

    public abstract String getDir();

    public abstract void setDir(String s);

    public abstract String getClassName();

    public abstract void setClassName(String s);
}
