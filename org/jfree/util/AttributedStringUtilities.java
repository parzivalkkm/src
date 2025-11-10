// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributedStringUtilities.java

package org.jfree.util;

import java.text.AttributedCharacterIterator;
import java.text.AttributedString;

public class AttributedStringUtilities
{

    private AttributedStringUtilities()
    {
    }

    public static boolean equal(AttributedString s1, AttributedString s2)
    {
        if(s1 == null)
            return s2 == null;
        if(s2 == null)
            return false;
        AttributedCharacterIterator it1 = s1.getIterator();
        AttributedCharacterIterator it2 = s2.getIterator();
        char c1 = it1.first();
        char c2 = it2.first();
        int limit1;
        for(int start = 0; c1 != '\uFFFF'; start = limit1)
        {
            limit1 = it1.getRunLimit();
            int limit2 = it2.getRunLimit();
            if(limit1 != limit2)
                return false;
            java.util.Map m1 = it1.getAttributes();
            java.util.Map m2 = it2.getAttributes();
            if(!m1.equals(m2))
                return false;
            for(int i = start; i < limit1; i++)
            {
                if(c1 != c2)
                    return false;
                c1 = it1.next();
                c2 = it2.next();
            }

        }

        return c2 == '\uFFFF';
    }
}
