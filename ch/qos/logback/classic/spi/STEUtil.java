// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   STEUtil.java

package ch.qos.logback.classic.spi;


// Referenced classes of package ch.qos.logback.classic.spi:
//            StackTraceElementProxy

public class STEUtil
{

    public STEUtil()
    {
    }

    static int UNUSED_findNumberOfCommonFrames(StackTraceElement steArray[], StackTraceElement otherSTEArray[])
    {
        if(otherSTEArray == null)
            return 0;
        int steIndex = steArray.length - 1;
        int parentIndex = otherSTEArray.length - 1;
        int count = 0;
        for(; steIndex >= 0 && parentIndex >= 0 && steArray[steIndex].equals(otherSTEArray[parentIndex]); parentIndex--)
        {
            count++;
            steIndex--;
        }

        return count;
    }

    static int findNumberOfCommonFrames(StackTraceElement steArray[], StackTraceElementProxy otherSTEPArray[])
    {
        if(otherSTEPArray == null)
            return 0;
        int steIndex = steArray.length - 1;
        int parentIndex = otherSTEPArray.length - 1;
        int count = 0;
        for(; steIndex >= 0 && parentIndex >= 0 && steArray[steIndex].equals(otherSTEPArray[parentIndex].ste); parentIndex--)
        {
            count++;
            steIndex--;
        }

        return count;
    }
}
