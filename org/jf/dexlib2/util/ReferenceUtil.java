// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceUtil.java

package org.jf.dexlib2.util;

import java.io.*;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.MethodHandleType;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.util.StringUtils;

// Referenced classes of package org.jf.dexlib2.util:
//            EncodedValueUtils

/**
 * @deprecated Class ReferenceUtil is deprecated
 */

public final class ReferenceUtil
{

    public static String getMethodDescriptor(MethodReference methodReference)
    {
        return getMethodDescriptor(methodReference, false);
    }

    public static String getMethodDescriptor(MethodReference methodReference, boolean useImplicitReference)
    {
        StringBuilder sb = new StringBuilder();
        if(!useImplicitReference)
        {
            sb.append(methodReference.getDefiningClass());
            sb.append("->");
        }
        sb.append(methodReference.getName());
        sb.append('(');
        CharSequence paramType;
        for(Iterator iterator = methodReference.getParameterTypes().iterator(); iterator.hasNext(); sb.append(paramType))
            paramType = (CharSequence)iterator.next();

        sb.append(')');
        sb.append(methodReference.getReturnType());
        return sb.toString();
    }

    public static String getMethodProtoDescriptor(MethodProtoReference methodProtoReference)
    {
        StringWriter stringWriter = new StringWriter();
        try
        {
            writeMethodProtoDescriptor(stringWriter, methodProtoReference);
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
        return stringWriter.toString();
    }

    public static void writeMethodProtoDescriptor(Writer writer, MethodProtoReference methodProtoReference)
        throws IOException
    {
        writer.write(40);
        CharSequence paramType;
        for(Iterator iterator = methodProtoReference.getParameterTypes().iterator(); iterator.hasNext(); writer.write(paramType.toString()))
            paramType = (CharSequence)iterator.next();

        writer.write(41);
        writer.write(methodProtoReference.getReturnType());
    }

    public static void writeMethodDescriptor(Writer writer, MethodReference methodReference)
        throws IOException
    {
        writeMethodDescriptor(writer, methodReference, false);
    }

    public static void writeMethodDescriptor(Writer writer, MethodReference methodReference, boolean useImplicitReference)
        throws IOException
    {
        if(!useImplicitReference)
        {
            writer.write(methodReference.getDefiningClass());
            writer.write("->");
        }
        writer.write(methodReference.getName());
        writer.write(40);
        CharSequence paramType;
        for(Iterator iterator = methodReference.getParameterTypes().iterator(); iterator.hasNext(); writer.write(paramType.toString()))
            paramType = (CharSequence)iterator.next();

        writer.write(41);
        writer.write(methodReference.getReturnType());
    }

    public static String getFieldDescriptor(FieldReference fieldReference)
    {
        return getFieldDescriptor(fieldReference, false);
    }

    public static String getFieldDescriptor(FieldReference fieldReference, boolean useImplicitReference)
    {
        StringBuilder sb = new StringBuilder();
        if(!useImplicitReference)
        {
            sb.append(fieldReference.getDefiningClass());
            sb.append("->");
        }
        sb.append(fieldReference.getName());
        sb.append(':');
        sb.append(fieldReference.getType());
        return sb.toString();
    }

    public static String getShortFieldDescriptor(FieldReference fieldReference)
    {
        StringBuilder sb = new StringBuilder();
        sb.append(fieldReference.getName());
        sb.append(':');
        sb.append(fieldReference.getType());
        return sb.toString();
    }

    public static void writeFieldDescriptor(Writer writer, FieldReference fieldReference)
        throws IOException
    {
        writeFieldDescriptor(writer, fieldReference, false);
    }

    public static void writeFieldDescriptor(Writer writer, FieldReference fieldReference, boolean implicitReference)
        throws IOException
    {
        if(!implicitReference)
        {
            writer.write(fieldReference.getDefiningClass());
            writer.write("->");
        }
        writer.write(fieldReference.getName());
        writer.write(58);
        writer.write(fieldReference.getType());
    }

    public static String getMethodHandleString(MethodHandleReference methodHandleReference)
    {
        StringWriter stringWriter = new StringWriter();
        try
        {
            writeMethodHandle(stringWriter, methodHandleReference);
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
        return stringWriter.toString();
    }

    public static void writeMethodHandle(Writer writer, MethodHandleReference methodHandleReference)
        throws IOException
    {
        writer.write(MethodHandleType.toString(methodHandleReference.getMethodHandleType()));
        writer.write(64);
        Reference memberReference = methodHandleReference.getMemberReference();
        if(memberReference instanceof MethodReference)
            writeMethodDescriptor(writer, (MethodReference)memberReference);
        else
            writeFieldDescriptor(writer, (FieldReference)memberReference);
    }

    public static String getCallSiteString(CallSiteReference callSiteReference)
    {
        StringWriter stringWriter = new StringWriter();
        try
        {
            writeCallSite(stringWriter, callSiteReference);
        }
        catch(IOException ex)
        {
            throw new RuntimeException(ex);
        }
        return stringWriter.toString();
    }

    public static void writeCallSite(Writer writer, CallSiteReference callSiteReference)
        throws IOException
    {
        writer.write(callSiteReference.getName());
        writer.write(40);
        writer.write(34);
        StringUtils.writeEscapedString(writer, callSiteReference.getMethodName());
        writer.write(34);
        writer.write(", ");
        writeMethodProtoDescriptor(writer, callSiteReference.getMethodProto());
        EncodedValue encodedValue;
        for(Iterator iterator = callSiteReference.getExtraArguments().iterator(); iterator.hasNext(); EncodedValueUtils.writeEncodedValue(writer, encodedValue))
        {
            encodedValue = (EncodedValue)iterator.next();
            writer.write(", ");
        }

        writer.write(")@");
        MethodHandleReference methodHandle = callSiteReference.getMethodHandle();
        if(methodHandle.getMethodHandleType() != 4)
        {
            throw new IllegalArgumentException("The linker method handle for a call site must be of type invoke-static");
        } else
        {
            writeMethodDescriptor(writer, (MethodReference)callSiteReference.getMethodHandle().getMemberReference());
            return;
        }
    }

    public static String getReferenceString(Reference reference)
    {
        return getReferenceString(reference, null);
    }

    public static String getReferenceString(Reference reference, String containingClass)
    {
        if(reference instanceof StringReference)
            return String.format("\"%s\"", new Object[] {
                StringUtils.escapeString(((StringReference)reference).getString())
            });
        if(reference instanceof TypeReference)
            return ((TypeReference)reference).getType();
        if(reference instanceof FieldReference)
        {
            FieldReference fieldReference = (FieldReference)reference;
            boolean useImplicitReference = fieldReference.getDefiningClass().equals(containingClass);
            return getFieldDescriptor(fieldReference, useImplicitReference);
        }
        if(reference instanceof MethodReference)
        {
            MethodReference methodReference = (MethodReference)reference;
            boolean useImplicitReference = methodReference.getDefiningClass().equals(containingClass);
            return getMethodDescriptor(methodReference, useImplicitReference);
        }
        if(reference instanceof MethodProtoReference)
        {
            MethodProtoReference methodProtoReference = (MethodProtoReference)reference;
            return getMethodProtoDescriptor(methodProtoReference);
        }
        if(reference instanceof MethodHandleReference)
        {
            MethodHandleReference methodHandleReference = (MethodHandleReference)reference;
            return getMethodHandleString(methodHandleReference);
        }
        if(reference instanceof CallSiteReference)
        {
            CallSiteReference callSiteReference = (CallSiteReference)reference;
            return getCallSiteString(callSiteReference);
        } else
        {
            return null;
        }
    }

    private ReferenceUtil()
    {
    }
}
