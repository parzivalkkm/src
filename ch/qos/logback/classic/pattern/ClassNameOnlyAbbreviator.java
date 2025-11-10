// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassNameOnlyAbbreviator.java

package ch.qos.logback.classic.pattern;

import ch.qos.logback.core.CoreConstants;

// Referenced classes of package ch.qos.logback.classic.pattern:
//            Abbreviator

public class ClassNameOnlyAbbreviator
    implements Abbreviator
{

    public ClassNameOnlyAbbreviator()
    {
    }

    public String abbreviate(String fqClassName)
    {
        int lastIndex = fqClassName.lastIndexOf('.');
        if(lastIndex != -1)
            return fqClassName.substring(lastIndex + 1, fqClassName.length());
        else
            return fqClassName;
    }
}
