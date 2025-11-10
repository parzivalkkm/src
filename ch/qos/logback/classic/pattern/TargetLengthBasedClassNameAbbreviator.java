// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TargetLengthBasedClassNameAbbreviator.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.core.CoreConstants;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            Abbreviator

public class TargetLengthBasedClassNameAbbreviator
    implements Abbreviator
{

    public TargetLengthBasedClassNameAbbreviator(int targetLength)
    {
        this.targetLength = targetLength;
    }

    public String abbreviate(String fqClassName)
    {
        if(fqClassName == null)
            throw new IllegalArgumentException("Class name may not be null");
        int inLen = fqClassName.length();
        if(inLen < targetLength)
            return fqClassName;
        StringBuilder buf = new StringBuilder(inLen);
        int rightMostDotIndex = fqClassName.lastIndexOf('.');
        if(rightMostDotIndex == -1)
            return fqClassName;
        int lastSegmentLength = inLen - rightMostDotIndex;
        int leftSegments_TargetLen = targetLength - lastSegmentLength;
        if(leftSegments_TargetLen < 0)
            leftSegments_TargetLen = 0;
        int leftSegmentsLen = inLen - lastSegmentLength;
        int maxPossibleTrim = leftSegmentsLen - leftSegments_TargetLen;
        int trimmed = 0;
        boolean inDotState = true;
        int i;
        for(i = 0; i < rightMostDotIndex; i++)
        {
            char c = fqClassName.charAt(i);
            if(c == '.')
            {
                if(trimmed >= maxPossibleTrim)
                    break;
                buf.append(c);
                inDotState = true;
                continue;
            }
            if(inDotState)
            {
                buf.append(c);
                inDotState = false;
            } else
            {
                trimmed++;
            }
        }

        buf.append(fqClassName.substring(i));
        return buf.toString();
    }

    final int targetLength;
}
