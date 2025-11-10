// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;

import org.w3c.dom.views.AbstractView;

// Referenced classes of package org.w3c.dom.events:
//            Event

public interface UIEvent
    extends Event
{

    public abstract AbstractView getView();

    public abstract int getDetail();

    public abstract void initUIEvent(String s, boolean flag, boolean flag1, AbstractView abstractview, int i);
}
