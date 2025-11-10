// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedValueUtils.java

package org.jf.dexlib2.util;

import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.jf.dexlib2.iface.AnnotationElement;
import org.jf.dexlib2.iface.value.*;
import org.jf.util.StringUtils;

// Referenced classes of package org.jf.dexlib2.util:
//            ReferenceUtil

public final class EncodedValueUtils
{

    public static boolean isDefaultValue(EncodedValue encodedValue)
    {
        switch(encodedValue.getValueType())
        {
        case 31: // '\037'
            return !((BooleanEncodedValue)encodedValue).getValue();

        case 0: // '\0'
            return ((ByteEncodedValue)encodedValue).getValue() == 0;

        case 3: // '\003'
            return ((CharEncodedValue)encodedValue).getValue() == 0;

        case 17: // '\021'
            return ((DoubleEncodedValue)encodedValue).getValue() == 0.0D;

        case 16: // '\020'
            return ((FloatEncodedValue)encodedValue).getValue() == 0.0F;

        case 4: // '\004'
            return ((IntEncodedValue)encodedValue).getValue() == 0;

        case 6: // '\006'
            return ((LongEncodedValue)encodedValue).getValue() == 0L;

        case 30: // '\036'
            return true;

        case 2: // '\002'
            return ((ShortEncodedValue)encodedValue).getValue() == 0;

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
        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        default:
            return false;
        }
    }

    /**
     * @deprecated Method writeEncodedValue is deprecated
     */

    public static void writeEncodedValue(Writer writer, EncodedValue encodedValue)
        throws IOException
    {
        switch(encodedValue.getValueType())
        {
        case 31: // '\037'
            writer.write(Boolean.toString(((BooleanEncodedValue)encodedValue).getValue()));
            break;

        case 0: // '\0'
            writer.write(Byte.toString(((ByteEncodedValue)encodedValue).getValue()));
            break;

        case 3: // '\003'
            writer.write(Integer.toString(((CharEncodedValue)encodedValue).getValue()));
            break;

        case 2: // '\002'
            writer.write(Short.toString(((ShortEncodedValue)encodedValue).getValue()));
            break;

        case 4: // '\004'
            writer.write(Integer.toString(((IntEncodedValue)encodedValue).getValue()));
            break;

        case 6: // '\006'
            writer.write(Long.toString(((LongEncodedValue)encodedValue).getValue()));
            break;

        case 16: // '\020'
            writer.write(Float.toString(((FloatEncodedValue)encodedValue).getValue()));
            break;

        case 17: // '\021'
            writer.write(Double.toString(((DoubleEncodedValue)encodedValue).getValue()));
            break;

        case 29: // '\035'
            writeAnnotation(writer, (AnnotationEncodedValue)encodedValue);
            break;

        case 28: // '\034'
            writeArray(writer, (ArrayEncodedValue)encodedValue);
            break;

        case 23: // '\027'
            writer.write(34);
            StringUtils.writeEscapedString(writer, ((StringEncodedValue)encodedValue).getValue());
            writer.write(34);
            break;

        case 25: // '\031'
            ReferenceUtil.writeFieldDescriptor(writer, ((FieldEncodedValue)encodedValue).getValue());
            break;

        case 27: // '\033'
            ReferenceUtil.writeFieldDescriptor(writer, ((EnumEncodedValue)encodedValue).getValue());
            break;

        case 26: // '\032'
            ReferenceUtil.writeMethodDescriptor(writer, ((MethodEncodedValue)encodedValue).getValue());
            break;

        case 24: // '\030'
            writer.write(((TypeEncodedValue)encodedValue).getValue());
            break;

        case 21: // '\025'
            ReferenceUtil.writeMethodProtoDescriptor(writer, ((MethodTypeEncodedValue)encodedValue).getValue());
            break;

        case 22: // '\026'
            ReferenceUtil.writeMethodHandle(writer, ((MethodHandleEncodedValue)encodedValue).getValue());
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

    private static void writeAnnotation(Writer writer, AnnotationEncodedValue annotation)
        throws IOException
    {
        writer.write("Annotation[");
        writer.write(annotation.getType());
        Set elements = annotation.getElements();
        AnnotationElement element;
        for(Iterator iterator = elements.iterator(); iterator.hasNext(); writeEncodedValue(writer, element.getValue()))
        {
            element = (AnnotationElement)iterator.next();
            writer.write(", ");
            writer.write(element.getName());
            writer.write(61);
        }

        writer.write(93);
    }

    private static void writeArray(Writer writer, ArrayEncodedValue array)
        throws IOException
    {
        writer.write("Array[");
        boolean first = true;
        EncodedValue element;
        for(Iterator iterator = array.getValue().iterator(); iterator.hasNext(); writeEncodedValue(writer, element))
        {
            element = (EncodedValue)iterator.next();
            if(first)
                first = false;
            else
                writer.write(", ");
        }

        writer.write(93);
    }

    private EncodedValueUtils()
    {
    }
}
