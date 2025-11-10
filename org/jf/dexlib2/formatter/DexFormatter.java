// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFormatter.java

package org.jf.dexlib2.formatter;

import java.io.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.EncodedValue;

// Referenced classes of package org.jf.dexlib2.formatter:
//            DexFormattedWriter

public class DexFormatter
{

    public DexFormatter()
    {
    }

    public DexFormattedWriter getWriter(Writer writer)
    {
        return new DexFormattedWriter(writer);
    }

    public String getMethodDescriptor(MethodReference methodReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeMethodDescriptor(methodReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getShortMethodDescriptor(MethodReference methodReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeShortMethodDescriptor(methodReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getMethodProtoDescriptor(MethodProtoReference protoReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeMethodProtoDescriptor(protoReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getFieldDescriptor(FieldReference fieldReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeFieldDescriptor(fieldReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getShortFieldDescriptor(FieldReference fieldReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeShortFieldDescriptor(fieldReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getMethodHandle(MethodHandleReference methodHandleReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeMethodHandle(methodHandleReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getCallSite(CallSiteReference callSiteReference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeCallSite(callSiteReference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getType(CharSequence type)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeType(type);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getQuotedString(CharSequence string)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeQuotedString(string);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getEncodedValue(EncodedValue encodedValue)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeEncodedValue(encodedValue);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public String getReference(Reference reference)
    {
        StringWriter writer = new StringWriter();
        try
        {
            getWriter(writer).writeReference(reference);
        }
        catch(IOException e)
        {
            throw new AssertionError("Unexpected IOException");
        }
        return writer.toString();
    }

    public static final DexFormatter INSTANCE = new DexFormatter();

}
