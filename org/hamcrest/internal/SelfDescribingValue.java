// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SelfDescribingValue.java

package org.hamcrest.internal;

import org.hamcrest.Description;
import org.hamcrest.SelfDescribing;

public class SelfDescribingValue
    implements SelfDescribing
{

    public SelfDescribingValue(Object value)
    {
        this.value = value;
    }

    public void describeTo(Description description)
    {
        description.appendValue(value);
    }

    private Object value;
}
