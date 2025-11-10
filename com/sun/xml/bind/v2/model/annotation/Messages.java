// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2.model.annotation;

import java.text.MessageFormat;
import java.util.ResourceBundle;

final class Messages extends Enum
{

    public static Messages[] values()
    {
        return (Messages[])$VALUES.clone();
    }

    public static Messages valueOf(String name)
    {
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/model/annotation/Messages, name);
    }

    private Messages(String s, int i)
    {
        super(s, i);
    }

    public String toString()
    {
        return format(new Object[0]);
    }

    public transient String format(Object args[])
    {
        return MessageFormat.format(rb.getString(name()), args);
    }

    public static final Messages DUPLICATE_ANNOTATIONS;
    public static final Messages CLASS_NOT_FOUND;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/model/annotation/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        DUPLICATE_ANNOTATIONS = new Messages("DUPLICATE_ANNOTATIONS", 0);
        CLASS_NOT_FOUND = new Messages("CLASS_NOT_FOUND", 1);
        $VALUES = (new Messages[] {
            DUPLICATE_ANNOTATIONS, CLASS_NOT_FOUND
        });
    }
}
