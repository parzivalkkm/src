// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;

import org.w3c.dom.DOMException;

// Referenced classes of package org.w3c.dom.events:
//            Event

public interface DocumentEvent
{

    public abstract Event createEvent(String s)
        throws DOMException;
}
