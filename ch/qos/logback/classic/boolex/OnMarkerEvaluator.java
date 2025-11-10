// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnMarkerEvaluator.java

package ch.qos.logback.classic.boolex;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.boolex.EvaluationException;
import ch.qos.logback.core.boolex.EventEvaluatorBase;
import java.util.*;
import org.slf4j.Marker;

public class OnMarkerEvaluator extends EventEvaluatorBase
{

    public OnMarkerEvaluator()
    {
        markerList = new ArrayList();
    }

    public void addMarker(String markerStr)
    {
        markerList.add(markerStr);
    }

    public boolean evaluate(ILoggingEvent event)
        throws NullPointerException, EvaluationException
    {
        List markerListInEvent = event.getMarkerList();
        if(markerListInEvent == null || markerListInEvent.isEmpty())
            return false;
        Iterator iterator = markerList.iterator();
label0:
        do
            if(iterator.hasNext())
            {
                String markerStr = (String)iterator.next();
                Iterator iterator1 = markerListInEvent.iterator();
                Marker markerInEvent;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    markerInEvent = (Marker)iterator1.next();
                } while(!markerInEvent.contains(markerStr));
                break;
            } else
            {
                return false;
            }
        while(true);
        return true;
    }

    public volatile boolean evaluate(Object obj)
        throws NullPointerException, EvaluationException
    {
        return evaluate((ILoggingEvent)obj);
    }

    List markerList;
}
