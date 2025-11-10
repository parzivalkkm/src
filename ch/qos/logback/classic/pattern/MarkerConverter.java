// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkerConverter.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.ILoggingEvent;
import java.util.List;
import org.slf4j.Marker;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            ClassicConverter

public class MarkerConverter extends ClassicConverter
{

    public MarkerConverter()
    {
    }

    public String convert(ILoggingEvent le)
    {
        List markers = le.getMarkerList();
        if(markers == null || markers.isEmpty())
            return EMPTY;
        int size = markers.size();
        if(size == 1)
            return ((Marker)markers.get(0)).toString();
        StringBuffer buf = new StringBuffer(32);
        for(int i = 0; i < size; i++)
        {
            if(i != 0)
                buf.append(' ');
            Marker m = (Marker)markers.get(i);
            buf.append(m.toString());
        }

        return buf.toString();
    }

    public volatile String convert(Object obj)
    {
        return convert((ILoggingEvent)obj);
    }

    private static String EMPTY = "";

}
