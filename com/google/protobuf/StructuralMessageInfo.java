// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StructuralMessageInfo.java

package com.google.protobuf;

import java.util.*;

// Referenced classes of package com.google.protobuf:
//            MessageLite, MessageInfo, Internal, ProtoSyntax, 
//            FieldInfo

final class StructuralMessageInfo
    implements MessageInfo
{
    public static final class Builder
    {

        public void withDefaultInstance(Object defaultInstance)
        {
            this.defaultInstance = defaultInstance;
        }

        public void withSyntax(ProtoSyntax syntax)
        {
            this.syntax = (ProtoSyntax)Internal.checkNotNull(syntax, "syntax");
        }

        public void withMessageSetWireFormat(boolean messageSetWireFormat)
        {
            this.messageSetWireFormat = messageSetWireFormat;
        }

        public void withCheckInitialized(int checkInitialized[])
        {
            this.checkInitialized = checkInitialized;
        }

        public void withField(FieldInfo field)
        {
            if(wasBuilt)
            {
                throw new IllegalStateException("Builder can only build once");
            } else
            {
                fields.add(field);
                return;
            }
        }

        public StructuralMessageInfo build()
        {
            if(wasBuilt)
                throw new IllegalStateException("Builder can only build once");
            if(syntax == null)
            {
                throw new IllegalStateException("Must specify a proto syntax");
            } else
            {
                wasBuilt = true;
                Collections.sort(fields);
                return new StructuralMessageInfo(syntax, messageSetWireFormat, checkInitialized, (FieldInfo[])fields.toArray(new FieldInfo[0]), defaultInstance);
            }
        }

        private final List fields;
        private ProtoSyntax syntax;
        private boolean wasBuilt;
        private boolean messageSetWireFormat;
        private int checkInitialized[];
        private Object defaultInstance;

        public Builder()
        {
            checkInitialized = null;
            fields = new ArrayList();
        }

        public Builder(int numFields)
        {
            checkInitialized = null;
            fields = new ArrayList(numFields);
        }
    }


    StructuralMessageInfo(ProtoSyntax syntax, boolean messageSetWireFormat, int checkInitialized[], FieldInfo fields[], Object defaultInstance)
    {
        this.syntax = syntax;
        this.messageSetWireFormat = messageSetWireFormat;
        this.checkInitialized = checkInitialized;
        this.fields = fields;
        this.defaultInstance = (MessageLite)Internal.checkNotNull(defaultInstance, "defaultInstance");
    }

    public ProtoSyntax getSyntax()
    {
        return syntax;
    }

    public boolean isMessageSetWireFormat()
    {
        return messageSetWireFormat;
    }

    public int[] getCheckInitialized()
    {
        return checkInitialized;
    }

    public FieldInfo[] getFields()
    {
        return fields;
    }

    public MessageLite getDefaultInstance()
    {
        return defaultInstance;
    }

    public static Builder newBuilder()
    {
        return new Builder();
    }

    public static Builder newBuilder(int numFields)
    {
        return new Builder(numFields);
    }

    private final ProtoSyntax syntax;
    private final boolean messageSetWireFormat;
    private final int checkInitialized[];
    private final FieldInfo fields[];
    private final MessageLite defaultInstance;
}
