// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderEncodedValues.java

package org.jf.dexlib2.writer.builder;

import java.util.List;
import java.util.Set;
import org.jf.dexlib2.base.value.*;
import org.jf.dexlib2.iface.reference.*;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.value.*;
import org.jf.dexlib2.writer.DexWriter;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer.builder:
//            BuilderMethodHandleReference, BuilderMethodProtoReference, BuilderTypeReference, BuilderStringReference, 
//            BuilderMethodReference, BuilderFieldReference

public abstract class BuilderEncodedValues
{
    public static class BuilderMethodHandleEncodedValue extends BaseMethodHandleEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderMethodHandleReference getValue()
        {
            return methodHandleReference;
        }

        public volatile MethodHandleReference getValue()
        {
            return getValue();
        }

        final BuilderMethodHandleReference methodHandleReference;

        public BuilderMethodHandleEncodedValue(BuilderMethodHandleReference methodHandleReference)
        {
            this.methodHandleReference = methodHandleReference;
        }
    }

    public static class BuilderMethodTypeEncodedValue extends BaseMethodTypeEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderMethodProtoReference getValue()
        {
            return methodProtoReference;
        }

        public volatile MethodProtoReference getValue()
        {
            return getValue();
        }

        final BuilderMethodProtoReference methodProtoReference;

        public BuilderMethodTypeEncodedValue(BuilderMethodProtoReference methodProtoReference)
        {
            this.methodProtoReference = methodProtoReference;
        }
    }

    public static class BuilderTypeEncodedValue extends BaseTypeEncodedValue
        implements BuilderEncodedValue
    {

        public String getValue()
        {
            return typeReference.getType();
        }

        final BuilderTypeReference typeReference;

        BuilderTypeEncodedValue(BuilderTypeReference typeReference)
        {
            this.typeReference = typeReference;
        }
    }

    public static class BuilderStringEncodedValue extends BaseStringEncodedValue
        implements BuilderEncodedValue
    {

        public String getValue()
        {
            return stringReference.getString();
        }

        final BuilderStringReference stringReference;

        BuilderStringEncodedValue(BuilderStringReference stringReference)
        {
            this.stringReference = stringReference;
        }
    }

    public static class BuilderShortEncodedValue extends ImmutableShortEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderShortEncodedValue(short value)
        {
            super(value);
        }
    }

    public static class BuilderNullEncodedValue extends BaseNullEncodedValue
        implements BuilderEncodedValue
    {

        public static final BuilderNullEncodedValue INSTANCE = new BuilderNullEncodedValue();


        private BuilderNullEncodedValue()
        {
        }
    }

    public static class BuilderMethodEncodedValue extends BaseMethodEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderMethodReference getValue()
        {
            return methodReference;
        }

        public volatile MethodReference getValue()
        {
            return getValue();
        }

        final BuilderMethodReference methodReference;

        BuilderMethodEncodedValue(BuilderMethodReference methodReference)
        {
            this.methodReference = methodReference;
        }
    }

    public static class BuilderLongEncodedValue extends ImmutableLongEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderLongEncodedValue(long value)
        {
            super(value);
        }
    }

    public static class BuilderIntEncodedValue extends ImmutableIntEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderIntEncodedValue(int value)
        {
            super(value);
        }
    }

    public static class BuilderFloatEncodedValue extends ImmutableFloatEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderFloatEncodedValue(float value)
        {
            super(value);
        }
    }

    public static class BuilderFieldEncodedValue extends BaseFieldEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderFieldReference getValue()
        {
            return fieldReference;
        }

        public volatile FieldReference getValue()
        {
            return getValue();
        }

        final BuilderFieldReference fieldReference;

        BuilderFieldEncodedValue(BuilderFieldReference fieldReference)
        {
            this.fieldReference = fieldReference;
        }
    }

    public static class BuilderEnumEncodedValue extends BaseEnumEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderFieldReference getValue()
        {
            return enumReference;
        }

        public volatile FieldReference getValue()
        {
            return getValue();
        }

        final BuilderFieldReference enumReference;

        BuilderEnumEncodedValue(BuilderFieldReference enumReference)
        {
            this.enumReference = enumReference;
        }
    }

    public static class BuilderDoubleEncodedValue extends ImmutableDoubleEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderDoubleEncodedValue(double value)
        {
            super(value);
        }
    }

    public static class BuilderCharEncodedValue extends ImmutableCharEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderCharEncodedValue(char value)
        {
            super(value);
        }
    }

    public static class BuilderByteEncodedValue extends ImmutableByteEncodedValue
        implements BuilderEncodedValue
    {

        public BuilderByteEncodedValue(byte value)
        {
            super(value);
        }
    }

    public static class BuilderBooleanEncodedValue extends BaseBooleanEncodedValue
        implements BuilderEncodedValue
    {

        public boolean getValue()
        {
            return value;
        }

        public static final BuilderBooleanEncodedValue TRUE_VALUE = new BuilderBooleanEncodedValue(true);
        public static final BuilderBooleanEncodedValue FALSE_VALUE = new BuilderBooleanEncodedValue(false);
        private final boolean value;


        private BuilderBooleanEncodedValue(boolean value)
        {
            this.value = value;
        }
    }

    public static class BuilderArrayEncodedValue extends BaseArrayEncodedValue
        implements BuilderEncodedValue
    {

        public List getValue()
        {
            return elements;
        }

        final List elements;
        int offset;

        BuilderArrayEncodedValue(List elements)
        {
            offset = 0;
            this.elements = elements;
        }
    }

    public static class BuilderAnnotationEncodedValue extends BaseAnnotationEncodedValue
        implements BuilderEncodedValue
    {

        public String getType()
        {
            return typeReference.getType();
        }

        public Set getElements()
        {
            return elements;
        }

        final BuilderTypeReference typeReference;
        final Set elements;

        BuilderAnnotationEncodedValue(BuilderTypeReference typeReference, Set elements)
        {
            this.typeReference = typeReference;
            this.elements = elements;
        }
    }

    public static interface BuilderEncodedValue
        extends EncodedValue
    {
    }


    public BuilderEncodedValues()
    {
    }

    public static BuilderEncodedValue defaultValueForType(String type)
    {
        switch(type.charAt(0))
        {
        case 90: // 'Z'
            return BuilderBooleanEncodedValue.FALSE_VALUE;

        case 66: // 'B'
            return new BuilderByteEncodedValue((byte)0);

        case 83: // 'S'
            return new BuilderShortEncodedValue((short)0);

        case 67: // 'C'
            return new BuilderCharEncodedValue('\0');

        case 73: // 'I'
            return new BuilderIntEncodedValue(0);

        case 74: // 'J'
            return new BuilderLongEncodedValue(0L);

        case 70: // 'F'
            return new BuilderFloatEncodedValue(0.0F);

        case 68: // 'D'
            return new BuilderDoubleEncodedValue(0.0D);

        case 76: // 'L'
        case 91: // '['
            return BuilderNullEncodedValue.INSTANCE;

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
}
