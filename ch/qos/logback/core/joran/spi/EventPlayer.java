// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventPlayer.java

package ch.qos.logback.core.joran.spi;

import ch.qos.logback.core.joran.event.*;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package ch.qos.logback.core.joran.spi:
//            SaxEventInterpreter

public class EventPlayer
{

    public EventPlayer(SaxEventInterpreter interpreter, List saxEvents)
    {
        this.interpreter = interpreter;
        this.saxEvents = saxEvents;
    }

    public List getCopyOfPlayerEventList()
    {
        return new ArrayList(saxEvents);
    }

    public void play()
    {
        for(currentIndex = 0; currentIndex < saxEvents.size(); currentIndex++)
        {
            SaxEvent se = (SaxEvent)saxEvents.get(currentIndex);
            if(se instanceof StartEvent)
            {
                interpreter.startElement((StartEvent)se);
                continue;
            }
            if(se instanceof BodyEvent)
            {
                interpreter.characters((BodyEvent)se);
                continue;
            }
            if(se instanceof EndEvent)
                interpreter.endElement((EndEvent)se);
        }

    }

    public void addEventsDynamically(List eventList, int offset)
    {
        saxEvents.addAll(currentIndex + offset, eventList);
    }

    final SaxEventInterpreter interpreter;
    final List saxEvents;
    int currentIndex;
}
