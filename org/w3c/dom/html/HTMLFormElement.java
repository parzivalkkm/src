// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.html;


// Referenced classes of package org.w3c.dom.html:
//            HTMLElement, HTMLCollection

public interface HTMLFormElement
    extends HTMLElement
{

    public abstract HTMLCollection getElements();

    public abstract int getLength();

    public abstract String getName();

    public abstract void setName(String s);

    public abstract String getAcceptCharset();

    public abstract void setAcceptCharset(String s);

    public abstract String getAction();

    public abstract void setAction(String s);

    public abstract String getEnctype();

    public abstract void setEnctype(String s);

    public abstract String getMethod();

    public abstract void setMethod(String s);

    public abstract String getTarget();

    public abstract void setTarget(String s);

    public abstract void submit();

    public abstract void reset();
}
