// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UninitializedMessageException.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            InvalidProtocolBufferException, MessageLite

public class UninitializedMessageException extends RuntimeException
{

    public UninitializedMessageException(MessageLite message)
    {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        missingFields = null;
    }

    public UninitializedMessageException(List missingFields)
    {
        super(buildDescription(missingFields));
        this.missingFields = missingFields;
    }

    public List getMissingFields()
    {
        return Collections.unmodifiableList(missingFields);
    }

    public InvalidProtocolBufferException asInvalidProtocolBufferException()
    {
        return new InvalidProtocolBufferException(getMessage());
    }

    private static String buildDescription(List missingFields)
    {
        StringBuilder description = new StringBuilder("Message missing required fields: ");
        boolean first = true;
        String field;
        for(Iterator iterator = missingFields.iterator(); iterator.hasNext(); description.append(field))
        {
            field = (String)iterator.next();
            if(first)
                first = false;
            else
                description.append(", ");
        }

        return description.toString();
    }

    private static final long serialVersionUID = 0x986022c4d65db14dL;
    private final List missingFields;
}
