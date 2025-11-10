// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLinkable.java

package gnu.trove.list;

import java.io.Serializable;

public interface TLinkable
    extends Serializable
{

    public abstract TLinkable getNext();

    public abstract TLinkable getPrevious();

    public abstract void setNext(TLinkable tlinkable);

    public abstract void setPrevious(TLinkable tlinkable);

    public static final long serialVersionUID = 0xdd7fdf132b46342L;
}
