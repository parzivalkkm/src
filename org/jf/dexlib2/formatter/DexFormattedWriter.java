// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexFormattedWriter.java

package org.jf.dexlib2.formatter;

import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.jf.dexlib2.MethodHandleType;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.*;

public class DexFormattedWriter extends Writer
{

    public DexFormattedWriter(Writer writer)
    {
        this.writer = writer;
    }

    public void writeMethodDescriptor(MethodReference methodReference)
        throws IOException
    {
        writeType(methodReference.getDefiningClass());
        writer.write("->");
        writeSimpleName(methodReference.getName());
        writer.write(40);
        CharSequence paramType;
        for(Iterator iterator = methodReference.getParameterTypes().iterator(); iterator.hasNext(); writeType(paramType))
            paramType = (CharSequence)iterator.next();

        writer.write(41);
        writeType(methodReference.getReturnType());
    }

    public void writeShortMethodDescriptor(MethodReference methodReference)
        throws IOException
    {
        writeSimpleName(methodReference.getName());
        writer.write(40);
        CharSequence paramType;
        for(Iterator iterator = methodReference.getParameterTypes().iterator(); iterator.hasNext(); writeType(paramType))
            paramType = (CharSequence)iterator.next();

        writer.write(41);
        writeType(methodReference.getReturnType());
    }

    public void writeMethodProtoDescriptor(MethodProtoReference protoReference)
        throws IOException
    {
        writer.write(40);
        CharSequence paramType;
        for(Iterator iterator = protoReference.getParameterTypes().iterator(); iterator.hasNext(); writeType(paramType))
            paramType = (CharSequence)iterator.next();

        writer.write(41);
        writeType(protoReference.getReturnType());
    }

    public void writeFieldDescriptor(FieldReference fieldReference)
        throws IOException
    {
        writeType(fieldReference.getDefiningClass());
        writer.write("->");
        writeSimpleName(fieldReference.getName());
        writer.write(58);
        writeType(fieldReference.getType());
    }

    public void writeShortFieldDescriptor(FieldReference fieldReference)
        throws IOException
    {
        writeSimpleName(fieldReference.getName());
        writer.write(58);
        writeType(fieldReference.getType());
    }

    public void writeMethodHandle(MethodHandleReference methodHandleReference)
        throws IOException
    {
        writer.write(MethodHandleType.toString(methodHandleReference.getMethodHandleType()));
        writer.write(64);
        Reference memberReference = methodHandleReference.getMemberReference();
        if(memberReference instanceof MethodReference)
            writeMethodDescriptor((MethodReference)memberReference);
        else
            writeFieldDescriptor((FieldReference)memberReference);
    }

    public void writeCallSite(CallSiteReference callSiteReference)
        throws IOException
    {
        writeSimpleName(callSiteReference.getName());
        writer.write(40);
        writeQuotedString(callSiteReference.getMethodName());
        writer.write(", ");
        writeMethodProtoDescriptor(callSiteReference.getMethodProto());
        EncodedValue encodedValue;
        for(Iterator iterator = callSiteReference.getExtraArguments().iterator(); iterator.hasNext(); writeEncodedValue(encodedValue))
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
            writeMethodDescriptor((MethodReference)callSiteReference.getMethodHandle().getMemberReference());
            return;
        }
    }

    public void writeType(CharSequence type)
        throws IOException
    {
        for(int i = 0; i < type.length(); i++)
        {
            char c = type.charAt(i);
            if(c == 'L')
            {
                writeClass(type.subSequence(i, type.length()));
                return;
            }
            if(c == '[')
                writer.write(c);
            else
            if(c == 'Z' || c == 'B' || c == 'S' || c == 'C' || c == 'I' || c == 'J' || c == 'F' || c == 'D' || c == 'V')
            {
                writer.write(c);
                if(i != type.length() - 1)
                    throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
                        type
                    }));
                else
                    return;
            } else
            {
                throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
                    type
                }));
            }
        }

        throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
            type
        }));
    }

    protected void writeClass(CharSequence type)
        throws IOException
    {
        if(!$assertionsDisabled && type.charAt(0) != 'L')
            throw new AssertionError();
        writer.write(type.charAt(0));
        int startIndex = 1;
        int i;
        for(i = startIndex; i < type.length(); i++)
        {
            char c = type.charAt(i);
            if(c == '/')
            {
                if(i == startIndex)
                    throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
                        type
                    }));
                writeSimpleName(type.subSequence(startIndex, i));
                writer.write(type.charAt(i));
                startIndex = i + 1;
                continue;
            }
            if(c != ';')
                continue;
            if(i == startIndex)
                throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
                    type
                }));
            writeSimpleName(type.subSequence(startIndex, i));
            writer.write(type.charAt(i));
            break;
        }

        if(i != type.length() - 1 || type.charAt(i) != ';')
            throw new IllegalArgumentException(String.format("Invalid type string: %s", new Object[] {
                type
            }));
        else
            return;
    }

    protected void writeSimpleName(CharSequence simpleName)
        throws IOException
    {
        writer.append(simpleName);
    }

    public void writeQuotedString(CharSequence charSequence)
        throws IOException
    {
        String string;
        int i;
        writer.write(34);
        string = charSequence.toString();
        i = 0;
_L3:
        if(i >= string.length()) goto _L2; else goto _L1
_L1:
        char c = string.charAt(i);
        if(c >= ' ' && c < '\177')
        {
            if(c == '\'' || c == '"' || c == '\\')
                writer.write(92);
            writer.write(c);
            continue; /* Loop/switch isn't completed */
        }
        if(c <= '\177')
            switch(c)
            {
            case 10: // '\n'
                writer.write("\\n");
                continue; /* Loop/switch isn't completed */

            case 13: // '\r'
                writer.write("\\r");
                continue; /* Loop/switch isn't completed */

            case 9: // '\t'
                writer.write("\\t");
                continue; /* Loop/switch isn't completed */
            }
        writer.write("\\u");
        writer.write(Character.forDigit(c >> 12, 16));
        writer.write(Character.forDigit(c >> 8 & 0xf, 16));
        writer.write(Character.forDigit(c >> 4 & 0xf, 16));
        writer.write(Character.forDigit(c & 0xf, 16));
        i++;
        if(true) goto _L3; else goto _L2
_L2:
        writer.write(34);
        return;
    }

    public void writeEncodedValue(EncodedValue encodedValue)
        throws IOException
    {
        switch(encodedValue.getValueType())
        {
        case 31: // '\037'
            writer.write(Boolean.toString(((BooleanEncodedValue)encodedValue).getValue()));
            break;

        case 0: // '\0'
            writer.write(String.format("0x%x", new Object[] {
                Byte.valueOf(((ByteEncodedValue)encodedValue).getValue())
            }));
            break;

        case 3: // '\003'
            writer.write(String.format("0x%x", new Object[] {
                Integer.valueOf(((CharEncodedValue)encodedValue).getValue())
            }));
            break;

        case 2: // '\002'
            writer.write(String.format("0x%x", new Object[] {
                Short.valueOf(((ShortEncodedValue)encodedValue).getValue())
            }));
            break;

        case 4: // '\004'
            writer.write(String.format("0x%x", new Object[] {
                Integer.valueOf(((IntEncodedValue)encodedValue).getValue())
            }));
            break;

        case 6: // '\006'
            writer.write(String.format("0x%x", new Object[] {
                Long.valueOf(((LongEncodedValue)encodedValue).getValue())
            }));
            break;

        case 16: // '\020'
            writer.write(Float.toString(((FloatEncodedValue)encodedValue).getValue()));
            break;

        case 17: // '\021'
            writer.write(Double.toString(((DoubleEncodedValue)encodedValue).getValue()));
            break;

        case 29: // '\035'
            writeAnnotation((AnnotationEncodedValue)encodedValue);
            break;

        case 28: // '\034'
            writeArray((ArrayEncodedValue)encodedValue);
            break;

        case 23: // '\027'
            writeQuotedString(((StringEncodedValue)encodedValue).getValue());
            break;

        case 25: // '\031'
            writeFieldDescriptor(((FieldEncodedValue)encodedValue).getValue());
            break;

        case 27: // '\033'
            writeFieldDescriptor(((EnumEncodedValue)encodedValue).getValue());
            break;

        case 26: // '\032'
            writeMethodDescriptor(((MethodEncodedValue)encodedValue).getValue());
            break;

        case 24: // '\030'
            writeType(((TypeEncodedValue)encodedValue).getValue());
            break;

        case 21: // '\025'
            writeMethodProtoDescriptor(((MethodTypeEncodedValue)encodedValue).getValue());
            break;

        case 22: // '\026'
            writeMethodHandle(((MethodHandleEncodedValue)encodedValue).getValue());
            break;

        case 30: // '\036'
            writer.write("null");
            break;

        case 1: // '\001'
        case 5: // '\005'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        default:
            throw new IllegalArgumentException("Unknown encoded value type");
        }
    }

    protected void writeAnnotation(AnnotationEncodedValue annotation)
        throws IOException
    {
        writer.write("Annotation[");
        writeType(annotation.getType());
        Set elements = annotation.getElements();
        AnnotationElement element;
        for(Iterator iterator = elements.iterator(); iterator.hasNext(); writeEncodedValue(element.getValue()))
        {
            element = (AnnotationElement)iterator.next();
            writer.write(", ");
            writeSimpleName(element.getName());
            writer.write(61);
        }

        writer.write(93);
    }

    protected void writeArray(ArrayEncodedValue array)
        throws IOException
    {
        writer.write("Array[");
        boolean first = true;
        EncodedValue element;
        for(Iterator iterator = array.getValue().iterator(); iterator.hasNext(); writeEncodedValue(element))
        {
            element = (EncodedValue)iterator.next();
            if(first)
                first = false;
            else
                writer.write(", ");
        }

        writer.write(93);
    }

    public void writeReference(Reference reference)
        throws IOException
    {
        if(reference instanceof StringReference)
            writeQuotedString((StringReference)reference);
        else
        if(reference instanceof TypeReference)
            writeType((TypeReference)reference);
        else
        if(reference instanceof FieldReference)
            writeFieldDescriptor((FieldReference)reference);
        else
        if(reference instanceof MethodReference)
            writeMethodDescriptor((MethodReference)reference);
        else
        if(reference instanceof MethodProtoReference)
            writeMethodProtoDescriptor((MethodProtoReference)reference);
        else
        if(reference instanceof MethodHandleReference)
            writeMethodHandle((MethodHandleReference)reference);
        else
        if(reference instanceof CallSiteReference)
            writeCallSite((CallSiteReference)reference);
        else
            throw new IllegalArgumentException(String.format("Not a known reference type: %s", new Object[] {
                reference.getClass()
            }));
    }

    public void write(int c)
        throws IOException
    {
        writer.write(c);
    }

    public void write(char cbuf[])
        throws IOException
    {
        writer.write(cbuf);
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        writer.write(cbuf, off, len);
    }

    public void write(String str)
        throws IOException
    {
        writer.write(str);
    }

    public void write(String str, int off, int len)
        throws IOException
    {
        writer.write(str, off, len);
    }

    public Writer append(CharSequence csq)
        throws IOException
    {
        return writer.append(csq);
    }

    public Writer append(CharSequence csq, int start, int end)
        throws IOException
    {
        return writer.append(csq, start, end);
    }

    public Writer append(char c)
        throws IOException
    {
        return writer.append(c);
    }

    public void flush()
        throws IOException
    {
        writer.flush();
    }

    public void close()
        throws IOException
    {
        writer.close();
    }

    public volatile Appendable append(char c)
        throws IOException
    {
        return append(c);
    }

    public volatile Appendable append(CharSequence charsequence, int i, int j)
        throws IOException
    {
        return append(charsequence, i, j);
    }

    public volatile Appendable append(CharSequence charsequence)
        throws IOException
    {
        return append(charsequence);
    }

    protected final Writer writer;
    static final boolean $assertionsDisabled = !org/jf/dexlib2/formatter/DexFormattedWriter.desiredAssertionStatus();

}
