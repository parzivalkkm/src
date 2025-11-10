// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatePatternToRegexUtil.java

package ch.qos.logback.core.util;

import java.util.*;

// Referenced classes of package ch.qos.logback.core.util:
//            CharSequenceToRegexMapper, CharSequenceState

public class DatePatternToRegexUtil
{

    public DatePatternToRegexUtil(String datePattern)
    {
        this.datePattern = datePattern;
        datePatternLength = datePattern.length();
    }

    public String toRegex()
    {
        List charSequenceList = tokenize();
        StringBuilder sb = new StringBuilder();
        CharSequenceState seq;
        for(Iterator iterator = charSequenceList.iterator(); iterator.hasNext(); sb.append(regexMapper.toRegex(seq)))
            seq = (CharSequenceState)iterator.next();

        return sb.toString();
    }

    private List tokenize()
    {
        List sequenceList = new ArrayList();
        CharSequenceState lastCharSequenceState = null;
        for(int i = 0; i < datePatternLength; i++)
        {
            char t = datePattern.charAt(i);
            if(lastCharSequenceState == null || lastCharSequenceState.c != t)
            {
                lastCharSequenceState = new CharSequenceState(t);
                sequenceList.add(lastCharSequenceState);
            } else
            {
                lastCharSequenceState.incrementOccurrences();
            }
        }

        return sequenceList;
    }

    final String datePattern;
    final int datePatternLength;
    final CharSequenceToRegexMapper regexMapper = new CharSequenceToRegexMapper();
}
