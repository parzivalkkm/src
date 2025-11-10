// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2;

import java.text.MessageFormat;
import java.util.ResourceBundle;

public final class Messages extends Enum
{

    public static Messages[] values()
    {
        return (Messages[])$VALUES.clone();
    }

    public static Messages valueOf(String name)
    {
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/Messages, name);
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

    public static final Messages ILLEGAL_ENTRY;
    public static final Messages ERROR_LOADING_CLASS;
    public static final Messages INVALID_PROPERTY_VALUE;
    public static final Messages UNSUPPORTED_PROPERTY;
    public static final Messages BROKEN_CONTEXTPATH;
    public static final Messages NO_DEFAULT_CONSTRUCTOR_IN_INNER_CLASS;
    public static final Messages INVALID_TYPE_IN_MAP;
    public static final Messages INVALID_JAXP_IMPLEMENTATION;
    public static final Messages JAXP_SUPPORTED_PROPERTY;
    public static final Messages JAXP_UNSUPPORTED_PROPERTY;
    public static final Messages JAXP_XML_SECURITY_DISABLED;
    public static final Messages JAXP_EXTERNAL_ACCESS_CONFIGURED;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        ILLEGAL_ENTRY = new Messages("ILLEGAL_ENTRY", 0);
        ERROR_LOADING_CLASS = new Messages("ERROR_LOADING_CLASS", 1);
        INVALID_PROPERTY_VALUE = new Messages("INVALID_PROPERTY_VALUE", 2);
        UNSUPPORTED_PROPERTY = new Messages("UNSUPPORTED_PROPERTY", 3);
        BROKEN_CONTEXTPATH = new Messages("BROKEN_CONTEXTPATH", 4);
        NO_DEFAULT_CONSTRUCTOR_IN_INNER_CLASS = new Messages("NO_DEFAULT_CONSTRUCTOR_IN_INNER_CLASS", 5);
        INVALID_TYPE_IN_MAP = new Messages("INVALID_TYPE_IN_MAP", 6);
        INVALID_JAXP_IMPLEMENTATION = new Messages("INVALID_JAXP_IMPLEMENTATION", 7);
        JAXP_SUPPORTED_PROPERTY = new Messages("JAXP_SUPPORTED_PROPERTY", 8);
        JAXP_UNSUPPORTED_PROPERTY = new Messages("JAXP_UNSUPPORTED_PROPERTY", 9);
        JAXP_XML_SECURITY_DISABLED = new Messages("JAXP_XML_SECURITY_DISABLED", 10);
        JAXP_EXTERNAL_ACCESS_CONFIGURED = new Messages("JAXP_EXTERNAL_ACCESS_CONFIGURED", 11);
        $VALUES = (new Messages[] {
            ILLEGAL_ENTRY, ERROR_LOADING_CLASS, INVALID_PROPERTY_VALUE, UNSUPPORTED_PROPERTY, BROKEN_CONTEXTPATH, NO_DEFAULT_CONSTRUCTOR_IN_INNER_CLASS, INVALID_TYPE_IN_MAP, INVALID_JAXP_IMPLEMENTATION, JAXP_SUPPORTED_PROPERTY, JAXP_UNSUPPORTED_PROPERTY, 
            JAXP_XML_SECURITY_DISABLED, JAXP_EXTERNAL_ACCESS_CONFIGURED
        });
    }
}
