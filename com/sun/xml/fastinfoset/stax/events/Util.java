// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Util.java

package com.sun.xml.fastinfoset.stax.events;


public class Util
{

    public Util()
    {
    }

    public static boolean isEmptyString(String s)
    {
        return s == null || s.equals("");
    }

    public static final String getEventTypeString(int eventType)
    {
        switch(eventType)
        {
        case 1: // '\001'
            return "START_ELEMENT";

        case 2: // '\002'
            return "END_ELEMENT";

        case 3: // '\003'
            return "PROCESSING_INSTRUCTION";

        case 4: // '\004'
            return "CHARACTERS";

        case 5: // '\005'
            return "COMMENT";

        case 7: // '\007'
            return "START_DOCUMENT";

        case 8: // '\b'
            return "END_DOCUMENT";

        case 9: // '\t'
            return "ENTITY_REFERENCE";

        case 10: // '\n'
            return "ATTRIBUTE";

        case 11: // '\013'
            return "DTD";

        case 12: // '\f'
            return "CDATA";

        case 6: // '\006'
        default:
            return "UNKNOWN_EVENT_TYPE";
        }
    }
}
