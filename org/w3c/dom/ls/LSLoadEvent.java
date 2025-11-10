// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.w3c.dom.ls;

import org.w3c.dom.Document;
import org.w3c.dom.events.Event;

// Referenced classes of package org.w3c.dom.ls:
//            LSInput

public interface LSLoadEvent
    extends Event
{

    public abstract Document getNewDocument();

    public abstract LSInput getInput();
}
