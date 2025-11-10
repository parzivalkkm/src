// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OneofInfo.java

package com.google.protobuf;

import java.lang.reflect.Field;

final class OneofInfo
{

    public OneofInfo(int id, Field caseField, Field valueField)
    {
        this.id = id;
        this.caseField = caseField;
        this.valueField = valueField;
    }

    public int getId()
    {
        return id;
    }

    public Field getCaseField()
    {
        return caseField;
    }

    public Field getValueField()
    {
        return valueField;
    }

    private final int id;
    private final Field caseField;
    private final Field valueField;
}
