// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Messages.java

package com.sun.xml.bind.v2.runtime;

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
        return (Messages)Enum.valueOf(com/sun/xml/bind/v2/runtime/Messages, name);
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

    public static final Messages ILLEGAL_PARAMETER;
    public static final Messages UNABLE_TO_FIND_CONVERSION_METHOD;
    public static final Messages MISSING_ID;
    public static final Messages NOT_IMPLEMENTED_IN_2_0;
    public static final Messages UNRECOGNIZED_ELEMENT_NAME;
    public static final Messages TYPE_MISMATCH;
    public static final Messages MISSING_OBJECT;
    public static final Messages NOT_IDENTIFIABLE;
    public static final Messages DANGLING_IDREF;
    public static final Messages NULL_OUTPUT_RESOLVER;
    public static final Messages UNABLE_TO_MARSHAL_NON_ELEMENT;
    public static final Messages UNABLE_TO_MARSHAL_UNBOUND_CLASS;
    public static final Messages UNSUPPORTED_PROPERTY;
    public static final Messages NULL_PROPERTY_NAME;
    public static final Messages MUST_BE_X;
    public static final Messages NOT_MARSHALLABLE;
    public static final Messages UNSUPPORTED_RESULT;
    public static final Messages UNSUPPORTED_ENCODING;
    public static final Messages SUBSTITUTED_BY_ANONYMOUS_TYPE;
    public static final Messages CYCLE_IN_MARSHALLER;
    public static final Messages UNABLE_TO_DISCOVER_EVENTHANDLER;
    public static final Messages ELEMENT_NEEDED_BUT_FOUND_DOCUMENT;
    public static final Messages UNKNOWN_CLASS;
    public static final Messages FAILED_TO_GENERATE_SCHEMA;
    public static final Messages ERROR_PROCESSING_SCHEMA;
    public static final Messages ILLEGAL_CONTENT;
    private static final ResourceBundle rb = ResourceBundle.getBundle(com/sun/xml/bind/v2/runtime/Messages.getName());
    private static final Messages $VALUES[];

    static 
    {
        ILLEGAL_PARAMETER = new Messages("ILLEGAL_PARAMETER", 0);
        UNABLE_TO_FIND_CONVERSION_METHOD = new Messages("UNABLE_TO_FIND_CONVERSION_METHOD", 1);
        MISSING_ID = new Messages("MISSING_ID", 2);
        NOT_IMPLEMENTED_IN_2_0 = new Messages("NOT_IMPLEMENTED_IN_2_0", 3);
        UNRECOGNIZED_ELEMENT_NAME = new Messages("UNRECOGNIZED_ELEMENT_NAME", 4);
        TYPE_MISMATCH = new Messages("TYPE_MISMATCH", 5);
        MISSING_OBJECT = new Messages("MISSING_OBJECT", 6);
        NOT_IDENTIFIABLE = new Messages("NOT_IDENTIFIABLE", 7);
        DANGLING_IDREF = new Messages("DANGLING_IDREF", 8);
        NULL_OUTPUT_RESOLVER = new Messages("NULL_OUTPUT_RESOLVER", 9);
        UNABLE_TO_MARSHAL_NON_ELEMENT = new Messages("UNABLE_TO_MARSHAL_NON_ELEMENT", 10);
        UNABLE_TO_MARSHAL_UNBOUND_CLASS = new Messages("UNABLE_TO_MARSHAL_UNBOUND_CLASS", 11);
        UNSUPPORTED_PROPERTY = new Messages("UNSUPPORTED_PROPERTY", 12);
        NULL_PROPERTY_NAME = new Messages("NULL_PROPERTY_NAME", 13);
        MUST_BE_X = new Messages("MUST_BE_X", 14);
        NOT_MARSHALLABLE = new Messages("NOT_MARSHALLABLE", 15);
        UNSUPPORTED_RESULT = new Messages("UNSUPPORTED_RESULT", 16);
        UNSUPPORTED_ENCODING = new Messages("UNSUPPORTED_ENCODING", 17);
        SUBSTITUTED_BY_ANONYMOUS_TYPE = new Messages("SUBSTITUTED_BY_ANONYMOUS_TYPE", 18);
        CYCLE_IN_MARSHALLER = new Messages("CYCLE_IN_MARSHALLER", 19);
        UNABLE_TO_DISCOVER_EVENTHANDLER = new Messages("UNABLE_TO_DISCOVER_EVENTHANDLER", 20);
        ELEMENT_NEEDED_BUT_FOUND_DOCUMENT = new Messages("ELEMENT_NEEDED_BUT_FOUND_DOCUMENT", 21);
        UNKNOWN_CLASS = new Messages("UNKNOWN_CLASS", 22);
        FAILED_TO_GENERATE_SCHEMA = new Messages("FAILED_TO_GENERATE_SCHEMA", 23);
        ERROR_PROCESSING_SCHEMA = new Messages("ERROR_PROCESSING_SCHEMA", 24);
        ILLEGAL_CONTENT = new Messages("ILLEGAL_CONTENT", 25);
        $VALUES = (new Messages[] {
            ILLEGAL_PARAMETER, UNABLE_TO_FIND_CONVERSION_METHOD, MISSING_ID, NOT_IMPLEMENTED_IN_2_0, UNRECOGNIZED_ELEMENT_NAME, TYPE_MISMATCH, MISSING_OBJECT, NOT_IDENTIFIABLE, DANGLING_IDREF, NULL_OUTPUT_RESOLVER, 
            UNABLE_TO_MARSHAL_NON_ELEMENT, UNABLE_TO_MARSHAL_UNBOUND_CLASS, UNSUPPORTED_PROPERTY, NULL_PROPERTY_NAME, MUST_BE_X, NOT_MARSHALLABLE, UNSUPPORTED_RESULT, UNSUPPORTED_ENCODING, SUBSTITUTED_BY_ANONYMOUS_TYPE, CYCLE_IN_MARSHALLER, 
            UNABLE_TO_DISCOVER_EVENTHANDLER, ELEMENT_NEEDED_BUT_FOUND_DOCUMENT, UNKNOWN_CLASS, FAILED_TO_GENERATE_SCHEMA, ERROR_PROCESSING_SCHEMA, ILLEGAL_CONTENT
        });
    }
}
