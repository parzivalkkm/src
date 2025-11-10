// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.stylesheets;

import org.w3c.dom.DOMException;

public interface MediaList
{

    public abstract String getMediaText();

    public abstract void setMediaText(String s)
        throws DOMException;

    public abstract int getLength();

    public abstract String item(int i);

    public abstract void deleteMedium(String s)
        throws DOMException;

    public abstract void appendMedium(String s)
        throws DOMException;
}
