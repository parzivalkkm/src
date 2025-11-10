// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2.runtime.reflect;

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
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/runtime/reflect/Messages, name);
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

    public static final Messages UNABLE_TO_ACCESS_NON_PUBLIC_FIELD;
    public static final Messages UNASSIGNABLE_TYPE;
    public static final Messages NO_SETTER;
    public static final Messages NO_GETTER;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/runtime/reflect/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        UNABLE_TO_ACCESS_NON_PUBLIC_FIELD = new Messages("UNABLE_TO_ACCESS_NON_PUBLIC_FIELD", 0);
        UNASSIGNABLE_TYPE = new Messages("UNASSIGNABLE_TYPE", 1);
        NO_SETTER = new Messages("NO_SETTER", 2);
        NO_GETTER = new Messages("NO_GETTER", 3);
        $VALUES = (new Messages[] {
            UNABLE_TO_ACCESS_NON_PUBLIC_FIELD, UNASSIGNABLE_TYPE, NO_SETTER, NO_GETTER
        });
    }
}
