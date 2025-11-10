// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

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
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/runtime/unmarshaller/Messages, name);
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

    public static final Messages UNRESOLVED_IDREF;
    public static final Messages UNEXPECTED_ELEMENT;
    public static final Messages UNEXPECTED_TEXT;
    public static final Messages NOT_A_QNAME;
    public static final Messages UNRECOGNIZED_TYPE_NAME;
    public static final Messages UNRECOGNIZED_TYPE_NAME_MAYBE;
    public static final Messages UNABLE_TO_CREATE_MAP;
    public static final Messages UNINTERNED_STRINGS;
    public static final Messages ERRORS_LIMIT_EXCEEDED;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/runtime/unmarshaller/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        UNRESOLVED_IDREF = new Messages("UNRESOLVED_IDREF", 0);
        UNEXPECTED_ELEMENT = new Messages("UNEXPECTED_ELEMENT", 1);
        UNEXPECTED_TEXT = new Messages("UNEXPECTED_TEXT", 2);
        NOT_A_QNAME = new Messages("NOT_A_QNAME", 3);
        UNRECOGNIZED_TYPE_NAME = new Messages("UNRECOGNIZED_TYPE_NAME", 4);
        UNRECOGNIZED_TYPE_NAME_MAYBE = new Messages("UNRECOGNIZED_TYPE_NAME_MAYBE", 5);
        UNABLE_TO_CREATE_MAP = new Messages("UNABLE_TO_CREATE_MAP", 6);
        UNINTERNED_STRINGS = new Messages("UNINTERNED_STRINGS", 7);
        ERRORS_LIMIT_EXCEEDED = new Messages("ERRORS_LIMIT_EXCEEDED", 8);
        $VALUES = (new Messages[] {
            UNRESOLVED_IDREF, UNEXPECTED_ELEMENT, UNEXPECTED_TEXT, NOT_A_QNAME, UNRECOGNIZED_TYPE_NAME, UNRECOGNIZED_TYPE_NAME_MAYBE, UNABLE_TO_CREATE_MAP, UNINTERNED_STRINGS, ERRORS_LIMIT_EXCEEDED
        });
    }
}
