// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggerNameUtil.java

package ch.qos.logback.classic.util;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;

public class LoggerNameUtil
{

    public LoggerNameUtil()
    {
    }

    public static int getFirstSeparatorIndexOf(String name)
    {
        return getSeparatorIndexOf(name, 0);
    }

    public static int getSeparatorIndexOf(String name, int fromIndex)
    {
        int dotIndex = name.indexOf('.', fromIndex);
        int dollarIndex = name.indexOf('$', fromIndex);
        if(dotIndex == -1 && dollarIndex == -1)
            return -1;
        if(dotIndex == -1)
            return dollarIndex;
        if(dollarIndex == -1)
            return dotIndex;
        else
            return dotIndex >= dollarIndex ? dollarIndex : dotIndex;
    }

    public static List computeNameParts(String loggerName)
    {
        List partList = new ArrayList();
        int fromIndex = 0;
        do
        {
            int index = getSeparatorIndexOf(loggerName, fromIndex);
            if(index == -1)
            {
                partList.add(loggerName.substring(fromIndex));
                break;
            }
            partList.add(loggerName.substring(fromIndex, index));
            fromIndex = index + 1;
        } while(true);
        return partList;
    }
}
