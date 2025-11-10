// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CollectionEndEvent.java

package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;

// Referenced classes of package org.yaml.snakeyaml.events:
//            Event

public abstract class CollectionEndEvent extends Event
{

    public CollectionEndEvent(Mark startMark, Mark endMark)
    {
        super(startMark, endMark);
    }
}
