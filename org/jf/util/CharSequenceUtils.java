// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceUtils.java

package org.jf.util;

import com.google.common.base.Function;
import com.google.common.base.Functions;
import com.google.common.collect.Lists;
import java.util.List;

public class CharSequenceUtils
{

    public CharSequenceUtils()
    {
    }

    public static int listHashCode(List list)
    {
        return Lists.transform(list, TO_STRING).hashCode();
    }

    public static boolean listEquals(List list1, List list2)
    {
        return Lists.transform(list1, TO_STRING).equals(Lists.transform(list2, TO_STRING));
    }

    private static final Function TO_STRING = Functions.toStringFunction();

}
