// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.events;

import org.w3c.dom.views.AbstractView;

// Referenced classes of package org.w3c.dom.events:
//            UIEvent, EventTarget

public interface MouseEvent
    extends UIEvent
{

    public abstract int getScreenX();

    public abstract int getScreenY();

    public abstract int getClientX();

    public abstract int getClientY();

    public abstract boolean getCtrlKey();

    public abstract boolean getShiftKey();

    public abstract boolean getAltKey();

    public abstract boolean getMetaKey();

    public abstract short getButton();

    public abstract EventTarget getRelatedTarget();

    public abstract void initMouseEvent(String s, boolean flag, boolean flag1, AbstractView abstractview, int i, int j, int k, 
            int l, int i1, boolean flag2, boolean flag3, boolean flag4, boolean flag5, short word0, 
            EventTarget eventtarget);
}
