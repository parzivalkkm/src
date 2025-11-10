// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableEncodedValueFactory.java

package org.jf.dexlib2.immutable.value;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import org.jf.dexlib2.iface.value.*;
import org.jf.util.ExceptionWithContext;
import org.jf.util.ImmutableConverter;

// Referenced classes of package org.jf.dexlib2.immutable.value:
//            ImmutableByteEncodedValue, ImmutableShortEncodedValue, ImmutableCharEncodedValue, ImmutableIntEncodedValue, 
//            ImmutableLongEncodedValue, ImmutableFloatEncodedValue, ImmutableDoubleEncodedValue, ImmutableStringEncodedValue, 
//            ImmutableTypeEncodedValue, ImmutableFieldEncodedValue, ImmutableMethodEncodedValue, ImmutableEnumEncodedValue, 
//            ImmutableArrayEncodedValue, ImmutableAnnotationEncodedValue, ImmutableNullEncodedValue, ImmutableBooleanEncodedValue, 
//            ImmutableMethodHandleEncodedValue, ImmutableMethodTypeEncodedValue, ImmutableEncodedValue

public class ImmutableEncodedValueFactory
{

    public ImmutableEncodedValueFactory()
    {
    }

    public static ImmutableEncodedValue of(EncodedValue encodedValue)
    {
        switch(encodedValue.getValueType())
        {
        case 0: // '\0'
            return ImmutableByteEncodedValue.of((ByteEncodedValue)encodedValue);

        case 2: // '\002'
            return ImmutableShortEncodedValue.of((ShortEncodedValue)encodedValue);

        case 3: // '\003'
            return ImmutableCharEncodedValue.of((CharEncodedValue)encodedValue);

        case 4: // '\004'
            return ImmutableIntEncodedValue.of((IntEncodedValue)encodedValue);

        case 6: // '\006'
            return ImmutableLongEncodedValue.of((LongEncodedValue)encodedValue);

        case 16: // '\020'
            return ImmutableFloatEncodedValue.of((FloatEncodedValue)encodedValue);

        case 17: // '\021'
            return ImmutableDoubleEncodedValue.of((DoubleEncodedValue)encodedValue);

        case 23: // '\027'
            return ImmutableStringEncodedValue.of((StringEncodedValue)encodedValue);

        case 24: // '\030'
            return ImmutableTypeEncodedValue.of((TypeEncodedValue)encodedValue);

        case 25: // '\031'
            return ImmutableFieldEncodedValue.of((FieldEncodedValue)encodedValue);

        case 26: // '\032'
            return ImmutableMethodEncodedValue.of((MethodEncodedValue)encodedValue);

        case 27: // '\033'
            return ImmutableEnumEncodedValue.of((EnumEncodedValue)encodedValue);

        case 28: // '\034'
            return ImmutableArrayEncodedValue.of((ArrayEncodedValue)encodedValue);

        case 29: // '\035'
            return ImmutableAnnotationEncodedValue.of((AnnotationEncodedValue)encodedValue);

        case 30: // '\036'
            return ImmutableNullEncodedValue.INSTANCE;

        case 31: // '\037'
            return ImmutableBooleanEncodedValue.of((BooleanEncodedValue)encodedValue);

        case 22: // '\026'
            return ImmutableMethodHandleEncodedValue.of((MethodHandleEncodedValue)encodedValue);

        case 21: // '\025'
            return ImmutableMethodTypeEncodedValue.of((MethodTypeEncodedValue)encodedValue);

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
            Preconditions.checkArgument(false);
            break;
        }
        return null;
    }

    public static EncodedValue defaultValueForType(String type)
    {
        switch(type.charAt(0))
        {
        case 90: // 'Z'
            return ImmutableBooleanEncodedValue.FALSE_VALUE;

        case 66: // 'B'
            return new ImmutableByteEncodedValue((byte)0);

        case 83: // 'S'
            return new ImmutableShortEncodedValue((short)0);

        case 67: // 'C'
            return new ImmutableCharEncodedValue('\0');

        case 73: // 'I'
            return new ImmutableIntEncodedValue(0);

        case 74: // 'J'
            return new ImmutableLongEncodedValue(0L);

        case 70: // 'F'
            return new ImmutableFloatEncodedValue(0.0F);

        case 68: // 'D'
            return new ImmutableDoubleEncodedValue(0.0D);

        case 76: // 'L'
        case 91: // '['
            return ImmutableNullEncodedValue.INSTANCE;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new ExceptionWithContext("Unrecognized type: %s", new Object[] {
                type
            });
        }
    }

    public static ImmutableEncodedValue ofNullable(EncodedValue encodedValue)
    {
        if(encodedValue == null)
            return null;
        else
            return of(encodedValue);
    }

    public static ImmutableList immutableListOf(Iterable list)
    {
        return CONVERTER.toList(list);
    }

    private static final ImmutableConverter CONVERTER = new ImmutableConverter() {

        protected boolean isImmutable(EncodedValue item)
        {
            return item instanceof ImmutableEncodedValue;
        }

        protected ImmutableEncodedValue makeImmutable(EncodedValue item)
        {
            return ImmutableEncodedValueFactory.of(item);
        }

        protected volatile Object makeImmutable(Object obj)
        {
            return makeImmutable((EncodedValue)obj);
        }

        protected volatile boolean isImmutable(Object obj)
        {
            return isImmutable((EncodedValue)obj);
        }

    }
;

}
