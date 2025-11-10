// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement

public interface HTMLScriptElement
    extends HTMLElement
{

    public abstract String getText();

    public abstract void setText(String s);

    public abstract String getHtmlFor();

    public abstract void setHtmlFor(String s);

    public abstract String getEvent();

    public abstract void setEvent(String s);

    public abstract String getCharset();

    public abstract void setCharset(String s);

    public abstract boolean getDefer();

    public abstract void setDefer(boolean flag);

    public abstract String getSrc();

    public abstract void setSrc(String s);

    public abstract String getType();

    public abstract void setType(String s);
}
