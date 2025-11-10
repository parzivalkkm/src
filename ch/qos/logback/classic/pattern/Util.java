// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package ch.qos.logback.classic.pattern;

import java.util.HashMap;
import java.util.Map;
import org.slf4j.Marker;

public class Util
{

    public Util()
    {
    }

    public static boolean match(Marker marker, Marker markerArray[])
    {
        if(markerArray == null)
            throw new IllegalArgumentException("markerArray should not be null");
        int size = markerArray.length;
        for(int i = 0; i < size; i++)
            if(marker.contains(markerArray[i]))
                return true;

        return false;
    }

    static Map cache = new HashMap();

}
