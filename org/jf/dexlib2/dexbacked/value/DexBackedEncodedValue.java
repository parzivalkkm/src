// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedEncodedValue.java

package org.jf.dexlib2.dexbacked.value;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexReader;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.value.*;
import org.jf.dexlib2.util.Preconditions;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked.value:
//            DexBackedStringEncodedValue, DexBackedTypeEncodedValue, DexBackedFieldEncodedValue, DexBackedMethodEncodedValue, 
//            DexBackedEnumEncodedValue, DexBackedArrayEncodedValue, DexBackedAnnotationEncodedValue, DexBackedMethodHandleEncodedValue, 
//            DexBackedMethodTypeEncodedValue

public abstract class DexBackedEncodedValue
{

    public DexBackedEncodedValue()
    {
    }

    public static EncodedValue readFrom(DexBackedDexFile dexFile, DexReader reader)
    {
        int startOffset = reader.getOffset();
        int valueType;
        int valueArg;
        int b = reader.readUbyte();
        valueType = b & 0x1f;
        valueArg = b >>> 5;
        valueType;
        JVM INSTR tableswitch 0 31: default 514
    //                   0 164
    //                   1 514
    //                   2 183
    //                   3 206
    //                   4 229
    //                   5 514
    //                   6 251
    //                   7 514
    //                   8 514
    //                   9 514
    //                   10 514
    //                   11 514
    //                   12 514
    //                   13 514
    //                   14 514
    //                   15 514
    //                   16 274
    //                   17 299
    //                   18 514
    //                   19 514
    //                   20 514
    //                   21 496
    //                   22 478
    //                   23 325
    //                   24 343
    //                   25 361
    //                   26 379
    //                   27 397
    //                   28 415
    //                   29 431
    //                   30 447
    //                   31 457;
           goto _L1 _L2 _L1 _L3 _L4 _L5 _L1 _L6 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L1 _L7 _L8 _L1 _L1 _L1 _L9 _L10 _L11 _L12 _L13 _L14 _L15 _L16 _L17 _L18 _L19
_L2:
        Preconditions.checkValueArg(valueArg, 0);
        return new ImmutableByteEncodedValue((byte)reader.readByte());
_L3:
        try
        {
            Preconditions.checkValueArg(valueArg, 1);
            return new ImmutableShortEncodedValue((short)reader.readSizedInt(valueArg + 1));
        }
        catch(Exception ex)
        {
            throw ExceptionWithContext.withContext(ex, "Error while reading encoded value at offset 0x%x", new Object[] {
                Integer.valueOf(startOffset)
            });
        }
_L4:
        Preconditions.checkValueArg(valueArg, 1);
        return new ImmutableCharEncodedValue((char)reader.readSizedSmallUint(valueArg + 1));
_L5:
        Preconditions.checkValueArg(valueArg, 3);
        return new ImmutableIntEncodedValue(reader.readSizedInt(valueArg + 1));
_L6:
        Preconditions.checkValueArg(valueArg, 7);
        return new ImmutableLongEncodedValue(reader.readSizedLong(valueArg + 1));
_L7:
        Preconditions.checkValueArg(valueArg, 3);
        return new ImmutableFloatEncodedValue(Float.intBitsToFloat(reader.readSizedRightExtendedInt(valueArg + 1)));
_L8:
        Preconditions.checkValueArg(valueArg, 7);
        return new ImmutableDoubleEncodedValue(Double.longBitsToDouble(reader.readSizedRightExtendedLong(valueArg + 1)));
_L11:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedStringEncodedValue(dexFile, reader, valueArg);
_L12:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedTypeEncodedValue(dexFile, reader, valueArg);
_L13:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedFieldEncodedValue(dexFile, reader, valueArg);
_L14:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedMethodEncodedValue(dexFile, reader, valueArg);
_L15:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedEnumEncodedValue(dexFile, reader, valueArg);
_L16:
        Preconditions.checkValueArg(valueArg, 0);
        return new DexBackedArrayEncodedValue(dexFile, reader);
_L17:
        Preconditions.checkValueArg(valueArg, 0);
        return new DexBackedAnnotationEncodedValue(dexFile, reader);
_L18:
        Preconditions.checkValueArg(valueArg, 0);
        return ImmutableNullEncodedValue.INSTANCE;
_L19:
        Preconditions.checkValueArg(valueArg, 1);
        return ImmutableBooleanEncodedValue.forBoolean(valueArg == 1);
_L10:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedMethodHandleEncodedValue(dexFile, reader, valueArg);
_L9:
        Preconditions.checkValueArg(valueArg, 3);
        return new DexBackedMethodTypeEncodedValue(dexFile, reader, valueArg);
_L1:
        throw new ExceptionWithContext("Invalid encoded_value type: 0x%x", new Object[] {
            Integer.valueOf(valueType)
        });
    }

    public static void skipFrom(DexReader reader)
    {
        int startOffset = reader.getOffset();
        try
        {
            int b = reader.readUbyte();
            int valueType = b & 0x1f;
            switch(valueType)
            {
            case 0: // '\0'
                reader.skipByte();
                break;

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
                int valueArg = b >>> 5;
                reader.moveRelative(valueArg + 1);
                break;

            case 28: // '\034'
                DexBackedArrayEncodedValue.skipFrom(reader);
                break;

            case 29: // '\035'
                DexBackedAnnotationEncodedValue.skipFrom(reader);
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
                throw new ExceptionWithContext("Invalid encoded_value type: 0x%x", new Object[] {
                    Integer.valueOf(valueType)
                });

            case 30: // '\036'
            case 31: // '\037'
                break;
            }
        }
        catch(Exception ex)
        {
            throw ExceptionWithContext.withContext(ex, "Error while skipping encoded value at offset 0x%x", new Object[] {
                Integer.valueOf(startOffset)
            });
        }
    }
}
