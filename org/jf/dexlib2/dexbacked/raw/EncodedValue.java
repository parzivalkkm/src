// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncodedValue.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.ValueType;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.dexbacked.value.DexBackedEncodedValue;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            TypeIdItem, StringIdItem, ProtoIdItem, FieldIdItem, 
//            MethodIdItem

public class EncodedValue
{

    public EncodedValue()
    {
    }

    public static void annotateEncodedValue(DexBackedDexFile dexFile, AnnotatedBytes out, DexReader reader)
    {
        int valueArgType = reader.readUbyte();
        int valueArg = valueArgType >>> 5;
        int valueType = valueArgType & 0x1f;
        switch(valueType)
        {
        case 0: // '\0'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 6: // '\006'
        case 16: // '\020'
        case 17: // '\021'
        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
            out.annotate(1, "valueArg = %d, valueType = 0x%x: %s", new Object[] {
                Integer.valueOf(valueArg), Integer.valueOf(valueType), ValueType.getValueTypeName(valueType)
            });
            reader.setOffset(reader.getOffset() - 1);
            out.annotate(valueArg + 1, "value = %s", new Object[] {
                asString(dexFile, reader)
            });
            break;

        case 28: // '\034'
            out.annotate(1, "valueArg = %d, valueType = 0x%x: array", new Object[] {
                Integer.valueOf(valueArg), Integer.valueOf(valueType)
            });
            annotateEncodedArray(dexFile, out, reader);
            break;

        case 29: // '\035'
            out.annotate(1, "valueArg = %d, valueType = 0x%x: annotation", new Object[] {
                Integer.valueOf(valueArg), Integer.valueOf(valueType)
            });
            annotateEncodedAnnotation(dexFile, out, reader);
            break;

        case 30: // '\036'
            out.annotate(1, "valueArg = %d, valueType = 0x%x: null", new Object[] {
                Integer.valueOf(valueArg), Integer.valueOf(valueType)
            });
            break;

        case 31: // '\037'
            out.annotate(1, "valueArg = %d, valueType = 0x%x: boolean, value=%s", new Object[] {
                Integer.valueOf(valueArg), Integer.valueOf(valueType), Boolean.valueOf(valueArg == 1)
            });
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
            throw new IllegalArgumentException(String.format("Invalid encoded value type 0x%x at offset 0x%x", new Object[] {
                Integer.valueOf(valueType), Integer.valueOf(reader.getOffset())
            }));
        }
    }

    public static void annotateEncodedAnnotation(DexBackedDexFile dexFile, AnnotatedBytes out, DexReader reader)
    {
        if(!$assertionsDisabled && out.getCursor() != reader.getOffset())
            throw new AssertionError();
        int typeIndex = reader.readSmallUleb128();
        out.annotateTo(reader.getOffset(), TypeIdItem.getReferenceAnnotation(dexFile, typeIndex), new Object[0]);
        int size = reader.readSmallUleb128();
        out.annotateTo(reader.getOffset(), "size: %d", new Object[] {
            Integer.valueOf(size)
        });
        for(int i = 0; i < size; i++)
        {
            out.annotate(0, "element[%d]", new Object[] {
                Integer.valueOf(i)
            });
            out.indent();
            int nameIndex = reader.readSmallUleb128();
            out.annotateTo(reader.getOffset(), "name = %s", new Object[] {
                StringIdItem.getReferenceAnnotation(dexFile, nameIndex)
            });
            annotateEncodedValue(dexFile, out, reader);
            out.deindent();
        }

    }

    public static void annotateEncodedArray(DexBackedDexFile dexFile, AnnotatedBytes out, DexReader reader)
    {
        if(!$assertionsDisabled && out.getCursor() != reader.getOffset())
            throw new AssertionError();
        int size = reader.readSmallUleb128();
        out.annotateTo(reader.getOffset(), "size: %d", new Object[] {
            Integer.valueOf(size)
        });
        for(int i = 0; i < size; i++)
        {
            out.annotate(0, "element[%d]", new Object[] {
                Integer.valueOf(i)
            });
            out.indent();
            annotateEncodedValue(dexFile, out, reader);
            out.deindent();
        }

    }

    public static String asString(DexBackedDexFile dexFile, DexReader reader)
    {
        int valueArgType = reader.readUbyte();
        int valueArg = valueArgType >>> 5;
        int valueType = valueArgType & 0x1f;
        switch(valueType)
        {
        case 0: // '\0'
        {
            int intValue = reader.readByte();
            return String.format("0x%x", new Object[] {
                Integer.valueOf(intValue)
            });
        }

        case 2: // '\002'
        {
            int intValue = reader.readSizedInt(valueArg + 1);
            return String.format("0x%x", new Object[] {
                Integer.valueOf(intValue)
            });
        }

        case 3: // '\003'
        {
            int intValue = reader.readSizedSmallUint(valueArg + 1);
            return String.format("0x%x", new Object[] {
                Integer.valueOf(intValue)
            });
        }

        case 4: // '\004'
        {
            int intValue = reader.readSizedInt(valueArg + 1);
            return String.format("0x%x", new Object[] {
                Integer.valueOf(intValue)
            });
        }

        case 6: // '\006'
        {
            long longValue = reader.readSizedLong(valueArg + 1);
            return String.format("0x%x", new Object[] {
                Long.valueOf(longValue)
            });
        }

        case 16: // '\020'
        {
            float floatValue = Float.intBitsToFloat(reader.readSizedRightExtendedInt(valueArg + 1));
            return String.format("%f", new Object[] {
                Float.valueOf(floatValue)
            });
        }

        case 17: // '\021'
        {
            double doubleValue = Double.longBitsToDouble(reader.readSizedRightExtendedLong(valueArg + 1));
            return String.format("%f", new Object[] {
                Double.valueOf(doubleValue)
            });
        }

        case 21: // '\025'
        {
            int protoIndex = reader.readSizedSmallUint(valueArg + 1);
            return ProtoIdItem.getReferenceAnnotation(dexFile, protoIndex);
        }

        case 23: // '\027'
        {
            int stringIndex = reader.readSizedSmallUint(valueArg + 1);
            return StringIdItem.getReferenceAnnotation(dexFile, stringIndex, true);
        }

        case 24: // '\030'
        {
            int typeIndex = reader.readSizedSmallUint(valueArg + 1);
            return TypeIdItem.getReferenceAnnotation(dexFile, typeIndex);
        }

        case 25: // '\031'
        {
            int fieldIndex = reader.readSizedSmallUint(valueArg + 1);
            return FieldIdItem.getReferenceAnnotation(dexFile, fieldIndex);
        }

        case 26: // '\032'
        {
            int methodIndex = reader.readSizedSmallUint(valueArg + 1);
            return MethodIdItem.getReferenceAnnotation(dexFile, methodIndex);
        }

        case 27: // '\033'
        {
            int fieldIndex = reader.readSizedSmallUint(valueArg + 1);
            return FieldIdItem.getReferenceAnnotation(dexFile, fieldIndex);
        }

        case 22: // '\026'
        case 28: // '\034'
        case 29: // '\035'
        {
            reader.setOffset(reader.getOffset() - 1);
            return DexBackedEncodedValue.readFrom(dexFile, reader).toString();
        }

        case 30: // '\036'
        {
            return "null";
        }

        case 31: // '\037'
        {
            return Boolean.toString(valueArg == 1);
        }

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
        {
            throw new IllegalArgumentException(String.format("Invalid encoded value type 0x%x at offset 0x%x", new Object[] {
                Integer.valueOf(valueType), Integer.valueOf(reader.getOffset())
            }));
        }
        }
    }

    static final boolean $assertionsDisabled = !org/jf/dexlib2/dexbacked/raw/EncodedValue.desiredAssertionStatus();

}
