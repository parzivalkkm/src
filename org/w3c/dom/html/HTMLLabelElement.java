// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLFormElement

public interface HTMLLabelElement
    extends HTMLElement
{

    public abstract HTMLFormElement getForm();

    public abstract String getAccessKey();

    public abstract void setAccessKey(String s);

    public abstract String getHtmlFor();

    public abstract void setHtmlFor(String s);
}
