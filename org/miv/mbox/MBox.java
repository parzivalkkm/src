// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MBox.java

package org.miv.mbox;


// Referenced classes of package org.miv.mbox:
//            CannotPostException

public interface MBox
{

    public transient abstract void post(String s, Object aobj[])
        throws CannotPostException;
}
