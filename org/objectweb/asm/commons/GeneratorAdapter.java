// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeneratorAdapter.java

package org.objectweb.asm.commons;

import java.util.*;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.commons:
//            LocalVariablesSorter, Method, InstructionAdapter, TableSwitchGenerator

public class GeneratorAdapter extends LocalVariablesSorter
{

    public GeneratorAdapter(MethodVisitor methodVisitor, int access, String name, String descriptor)
    {
        this(0x90000, methodVisitor, access, name, descriptor);
        if(getClass() != org/objectweb/asm/commons/GeneratorAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected GeneratorAdapter(int api, MethodVisitor methodVisitor, int access, String name, String descriptor)
    {
        super(api, access, descriptor, methodVisitor);
        localTypes = new ArrayList();
        this.access = access;
        this.name = name;
        returnType = Type.getReturnType(descriptor);
        argumentTypes = Type.getArgumentTypes(descriptor);
    }

    public GeneratorAdapter(int access, Method method, MethodVisitor methodVisitor)
    {
        this(methodVisitor, access, method.getName(), method.getDescriptor());
    }

    public GeneratorAdapter(int access, Method method, String signature, Type exceptions[], ClassVisitor classVisitor)
    {
        this(access, method, classVisitor.visitMethod(access, method.getName(), method.getDescriptor(), signature, exceptions != null ? getInternalNames(exceptions) : null));
    }

    private static String[] getInternalNames(Type types[])
    {
        String names[] = new String[types.length];
        for(int i = 0; i < names.length; i++)
            names[i] = types[i].getInternalName();

        return names;
    }

    public int getAccess()
    {
        return access;
    }

    public String getName()
    {
        return name;
    }

    public Type getReturnType()
    {
        return returnType;
    }

    public Type[] getArgumentTypes()
    {
        return (Type[])argumentTypes.clone();
    }

    public void push(boolean value)
    {
        push(value ? 1 : 0);
    }

    public void push(int value)
    {
        if(value >= -1 && value <= 5)
            mv.visitInsn(3 + value);
        else
        if(value >= -128 && value <= 127)
            mv.visitIntInsn(16, value);
        else
        if(value >= -32768 && value <= 32767)
            mv.visitIntInsn(17, value);
        else
            mv.visitLdcInsn(Integer.valueOf(value));
    }

    public void push(long value)
    {
        if(value == 0L || value == 1L)
            mv.visitInsn(9 + (int)value);
        else
            mv.visitLdcInsn(Long.valueOf(value));
    }

    public void push(float value)
    {
        int bits = Float.floatToIntBits(value);
        if((long)bits == 0L || bits == 0x3f800000 || bits == 0x40000000)
            mv.visitInsn(11 + (int)value);
        else
            mv.visitLdcInsn(Float.valueOf(value));
    }

    public void push(double value)
    {
        long bits = Double.doubleToLongBits(value);
        if(bits == 0L || bits == 0x3ff0000000000000L)
            mv.visitInsn(14 + (int)value);
        else
            mv.visitLdcInsn(Double.valueOf(value));
    }

    public void push(String value)
    {
        if(value == null)
            mv.visitInsn(1);
        else
            mv.visitLdcInsn(value);
    }

    public void push(Type value)
    {
        if(value == null)
            mv.visitInsn(1);
        else
            switch(value.getSort())
            {
            case 1: // '\001'
                mv.visitFieldInsn(178, "java/lang/Boolean", "TYPE", "Ljava/lang/Class;");
                break;

            case 2: // '\002'
                mv.visitFieldInsn(178, "java/lang/Character", "TYPE", "Ljava/lang/Class;");
                break;

            case 3: // '\003'
                mv.visitFieldInsn(178, "java/lang/Byte", "TYPE", "Ljava/lang/Class;");
                break;

            case 4: // '\004'
                mv.visitFieldInsn(178, "java/lang/Short", "TYPE", "Ljava/lang/Class;");
                break;

            case 5: // '\005'
                mv.visitFieldInsn(178, "java/lang/Integer", "TYPE", "Ljava/lang/Class;");
                break;

            case 6: // '\006'
                mv.visitFieldInsn(178, "java/lang/Float", "TYPE", "Ljava/lang/Class;");
                break;

            case 7: // '\007'
                mv.visitFieldInsn(178, "java/lang/Long", "TYPE", "Ljava/lang/Class;");
                break;

            case 8: // '\b'
                mv.visitFieldInsn(178, "java/lang/Double", "TYPE", "Ljava/lang/Class;");
                break;

            default:
                mv.visitLdcInsn(value);
                break;
            }
    }

    public void push(Handle handle)
    {
        if(handle == null)
            mv.visitInsn(1);
        else
            mv.visitLdcInsn(handle);
    }

    public void push(ConstantDynamic constantDynamic)
    {
        if(constantDynamic == null)
            mv.visitInsn(1);
        else
            mv.visitLdcInsn(constantDynamic);
    }

    private int getArgIndex(int arg)
    {
        int index = (access & 8) != 0 ? 0 : 1;
        for(int i = 0; i < arg; i++)
            index += argumentTypes[i].getSize();

        return index;
    }

    private void loadInsn(Type type, int index)
    {
        mv.visitVarInsn(type.getOpcode(21), index);
    }

    private void storeInsn(Type type, int index)
    {
        mv.visitVarInsn(type.getOpcode(54), index);
    }

    public void loadThis()
    {
        if((access & 8) != 0)
        {
            throw new IllegalStateException("no 'this' pointer within static method");
        } else
        {
            mv.visitVarInsn(25, 0);
            return;
        }
    }

    public void loadArg(int arg)
    {
        loadInsn(argumentTypes[arg], getArgIndex(arg));
    }

    public void loadArgs(int arg, int count)
    {
        int index = getArgIndex(arg);
        for(int i = 0; i < count; i++)
        {
            Type argumentType = argumentTypes[arg + i];
            loadInsn(argumentType, index);
            index += argumentType.getSize();
        }

    }

    public void loadArgs()
    {
        loadArgs(0, argumentTypes.length);
    }

    public void loadArgArray()
    {
        push(argumentTypes.length);
        newArray(OBJECT_TYPE);
        for(int i = 0; i < argumentTypes.length; i++)
        {
            dup();
            push(i);
            loadArg(i);
            box(argumentTypes[i]);
            arrayStore(OBJECT_TYPE);
        }

    }

    public void storeArg(int arg)
    {
        storeInsn(argumentTypes[arg], getArgIndex(arg));
    }

    public Type getLocalType(int local)
    {
        return (Type)localTypes.get(local - firstLocal);
    }

    protected void setLocalType(int local, Type type)
    {
        int index;
        for(index = local - firstLocal; localTypes.size() < index + 1; localTypes.add(null));
        localTypes.set(index, type);
    }

    public void loadLocal(int local)
    {
        loadInsn(getLocalType(local), local);
    }

    public void loadLocal(int local, Type type)
    {
        setLocalType(local, type);
        loadInsn(type, local);
    }

    public void storeLocal(int local)
    {
        storeInsn(getLocalType(local), local);
    }

    public void storeLocal(int local, Type type)
    {
        setLocalType(local, type);
        storeInsn(type, local);
    }

    public void arrayLoad(Type type)
    {
        mv.visitInsn(type.getOpcode(46));
    }

    public void arrayStore(Type type)
    {
        mv.visitInsn(type.getOpcode(79));
    }

    public void pop()
    {
        mv.visitInsn(87);
    }

    public void pop2()
    {
        mv.visitInsn(88);
    }

    public void dup()
    {
        mv.visitInsn(89);
    }

    public void dup2()
    {
        mv.visitInsn(92);
    }

    public void dupX1()
    {
        mv.visitInsn(90);
    }

    public void dupX2()
    {
        mv.visitInsn(91);
    }

    public void dup2X1()
    {
        mv.visitInsn(93);
    }

    public void dup2X2()
    {
        mv.visitInsn(94);
    }

    public void swap()
    {
        mv.visitInsn(95);
    }

    public void swap(Type prev, Type type)
    {
        if(type.getSize() == 1)
        {
            if(prev.getSize() == 1)
            {
                swap();
            } else
            {
                dupX2();
                pop();
            }
        } else
        if(prev.getSize() == 1)
        {
            dup2X1();
            pop2();
        } else
        {
            dup2X2();
            pop2();
        }
    }

    public void math(int op, Type type)
    {
        mv.visitInsn(type.getOpcode(op));
    }

    public void not()
    {
        mv.visitInsn(4);
        mv.visitInsn(130);
    }

    public void iinc(int local, int amount)
    {
        mv.visitIincInsn(local, amount);
    }

    public void cast(Type from, Type to)
    {
        if(from != to)
        {
            if(from.getSort() < 1 || from.getSort() > 8 || to.getSort() < 1 || to.getSort() > 8)
                throw new IllegalArgumentException((new StringBuilder()).append("Cannot cast from ").append(from).append(" to ").append(to).toString());
            InstructionAdapter.cast(mv, from, to);
        }
    }

    private static Type getBoxedType(Type type)
    {
        switch(type.getSort())
        {
        case 3: // '\003'
            return BYTE_TYPE;

        case 1: // '\001'
            return BOOLEAN_TYPE;

        case 4: // '\004'
            return SHORT_TYPE;

        case 2: // '\002'
            return CHARACTER_TYPE;

        case 5: // '\005'
            return INTEGER_TYPE;

        case 6: // '\006'
            return FLOAT_TYPE;

        case 7: // '\007'
            return LONG_TYPE;

        case 8: // '\b'
            return DOUBLE_TYPE;
        }
        return type;
    }

    public void box(Type type)
    {
        if(type.getSort() == 10 || type.getSort() == 9)
            return;
        if(type == Type.VOID_TYPE)
        {
            push((String)null);
        } else
        {
            Type boxedType = getBoxedType(type);
            newInstance(boxedType);
            if(type.getSize() == 2)
            {
                dupX2();
                dupX2();
                pop();
            } else
            {
                dupX1();
                swap();
            }
            invokeConstructor(boxedType, new Method("<init>", Type.VOID_TYPE, new Type[] {
                type
            }));
        }
    }

    public void valueOf(Type type)
    {
        if(type.getSort() == 10 || type.getSort() == 9)
            return;
        if(type == Type.VOID_TYPE)
        {
            push((String)null);
        } else
        {
            Type boxedType = getBoxedType(type);
            invokeStatic(boxedType, new Method("valueOf", boxedType, new Type[] {
                type
            }));
        }
    }

    public void unbox(Type type)
    {
        Type boxedType = NUMBER_TYPE;
        Method unboxMethod;
        switch(type.getSort())
        {
        case 0: // '\0'
            return;

        case 2: // '\002'
            boxedType = CHARACTER_TYPE;
            unboxMethod = CHAR_VALUE;
            break;

        case 1: // '\001'
            boxedType = BOOLEAN_TYPE;
            unboxMethod = BOOLEAN_VALUE;
            break;

        case 8: // '\b'
            unboxMethod = DOUBLE_VALUE;
            break;

        case 6: // '\006'
            unboxMethod = FLOAT_VALUE;
            break;

        case 7: // '\007'
            unboxMethod = LONG_VALUE;
            break;

        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            unboxMethod = INT_VALUE;
            break;

        default:
            unboxMethod = null;
            break;
        }
        if(unboxMethod == null)
        {
            checkCast(type);
        } else
        {
            checkCast(boxedType);
            invokeVirtual(boxedType, unboxMethod);
        }
    }

    public Label newLabel()
    {
        return new Label();
    }

    public void mark(Label label)
    {
        mv.visitLabel(label);
    }

    public Label mark()
    {
        Label label = new Label();
        mv.visitLabel(label);
        return label;
    }

    public void ifCmp(Type type, int mode, Label label)
    {
        switch(type.getSort())
        {
        case 7: // '\007'
            mv.visitInsn(148);
            break;

        case 8: // '\b'
            mv.visitInsn(mode != 156 && mode != 157 ? 152 : 151);
            break;

        case 6: // '\006'
            mv.visitInsn(mode != 156 && mode != 157 ? 150 : 149);
            break;

        case 9: // '\t'
        case 10: // '\n'
            if(mode == 153)
            {
                mv.visitJumpInsn(165, label);
                return;
            }
            if(mode == 154)
            {
                mv.visitJumpInsn(166, label);
                return;
            } else
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Bad comparison for type ").append(type).toString());
            }

        default:
            int intOp = -1;
            switch(mode)
            {
            case 153: 
                intOp = 159;
                break;

            case 154: 
                intOp = 160;
                break;

            case 156: 
                intOp = 162;
                break;

            case 155: 
                intOp = 161;
                break;

            case 158: 
                intOp = 164;
                break;

            case 157: 
                intOp = 163;
                break;

            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Bad comparison mode ").append(mode).toString());
            }
            mv.visitJumpInsn(intOp, label);
            return;
        }
        mv.visitJumpInsn(mode, label);
    }

    public void ifICmp(int mode, Label label)
    {
        ifCmp(Type.INT_TYPE, mode, label);
    }

    public void ifZCmp(int mode, Label label)
    {
        mv.visitJumpInsn(mode, label);
    }

    public void ifNull(Label label)
    {
        mv.visitJumpInsn(198, label);
    }

    public void ifNonNull(Label label)
    {
        mv.visitJumpInsn(199, label);
    }

    public void goTo(Label label)
    {
        mv.visitJumpInsn(167, label);
    }

    public void ret(int local)
    {
        mv.visitVarInsn(169, local);
    }

    public void tableSwitch(int keys[], TableSwitchGenerator generator)
    {
        float density;
        if(keys.length == 0)
            density = 0.0F;
        else
            density = (float)keys.length / (float)((keys[keys.length - 1] - keys[0]) + 1);
        tableSwitch(keys, generator, density >= 0.5F);
    }

    public void tableSwitch(int keys[], TableSwitchGenerator generator, boolean useTable)
    {
        for(int i = 1; i < keys.length; i++)
            if(keys[i] < keys[i - 1])
                throw new IllegalArgumentException("keys must be sorted in ascending order");

        Label defaultLabel = newLabel();
        Label endLabel = newLabel();
        if(keys.length > 0)
        {
            int numKeys = keys.length;
            if(useTable)
            {
                int min = keys[0];
                int max = keys[numKeys - 1];
                int range = (max - min) + 1;
                Label labels[] = new Label[range];
                Arrays.fill(labels, defaultLabel);
                for(int i = 0; i < numKeys; i++)
                    labels[keys[i] - min] = newLabel();

                mv.visitTableSwitchInsn(min, max, defaultLabel, labels);
                for(int i = 0; i < range; i++)
                {
                    Label label = labels[i];
                    if(label != defaultLabel)
                    {
                        mark(label);
                        generator.generateCase(i + min, endLabel);
                    }
                }

            } else
            {
                Label labels[] = new Label[numKeys];
                for(int i = 0; i < numKeys; i++)
                    labels[i] = newLabel();

                mv.visitLookupSwitchInsn(defaultLabel, keys, labels);
                for(int i = 0; i < numKeys; i++)
                {
                    mark(labels[i]);
                    generator.generateCase(keys[i], endLabel);
                }

            }
        }
        mark(defaultLabel);
        generator.generateDefault();
        mark(endLabel);
    }

    public void returnValue()
    {
        mv.visitInsn(returnType.getOpcode(172));
    }

    private void fieldInsn(int opcode, Type ownerType, String name, Type fieldType)
    {
        mv.visitFieldInsn(opcode, ownerType.getInternalName(), name, fieldType.getDescriptor());
    }

    public void getStatic(Type owner, String name, Type type)
    {
        fieldInsn(178, owner, name, type);
    }

    public void putStatic(Type owner, String name, Type type)
    {
        fieldInsn(179, owner, name, type);
    }

    public void getField(Type owner, String name, Type type)
    {
        fieldInsn(180, owner, name, type);
    }

    public void putField(Type owner, String name, Type type)
    {
        fieldInsn(181, owner, name, type);
    }

    private void invokeInsn(int opcode, Type type, Method method, boolean isInterface)
    {
        String owner = type.getSort() != 9 ? type.getInternalName() : type.getDescriptor();
        mv.visitMethodInsn(opcode, owner, method.getName(), method.getDescriptor(), isInterface);
    }

    public void invokeVirtual(Type owner, Method method)
    {
        invokeInsn(182, owner, method, false);
    }

    public void invokeConstructor(Type type, Method method)
    {
        invokeInsn(183, type, method, false);
    }

    public void invokeStatic(Type owner, Method method)
    {
        invokeInsn(184, owner, method, false);
    }

    public void invokeInterface(Type owner, Method method)
    {
        invokeInsn(185, owner, method, true);
    }

    public transient void invokeDynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        mv.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }

    private void typeInsn(int opcode, Type type)
    {
        mv.visitTypeInsn(opcode, type.getInternalName());
    }

    public void newInstance(Type type)
    {
        typeInsn(187, type);
    }

    public void newArray(Type type)
    {
        InstructionAdapter.newarray(mv, type);
    }

    public void arrayLength()
    {
        mv.visitInsn(190);
    }

    public void throwException()
    {
        mv.visitInsn(191);
    }

    public void throwException(Type type, String message)
    {
        newInstance(type);
        dup();
        push(message);
        invokeConstructor(type, Method.getMethod("void <init> (String)"));
        throwException();
    }

    public void checkCast(Type type)
    {
        if(!type.equals(OBJECT_TYPE))
            typeInsn(192, type);
    }

    public void instanceOf(Type type)
    {
        typeInsn(193, type);
    }

    public void monitorEnter()
    {
        mv.visitInsn(194);
    }

    public void monitorExit()
    {
        mv.visitInsn(195);
    }

    public void endMethod()
    {
        if((access & 0x400) == 0)
            mv.visitMaxs(0, 0);
        mv.visitEnd();
    }

    public void catchException(Label start, Label end, Type exception)
    {
        Label catchLabel = new Label();
        if(exception == null)
            mv.visitTryCatchBlock(start, end, catchLabel, null);
        else
            mv.visitTryCatchBlock(start, end, catchLabel, exception.getInternalName());
        mark(catchLabel);
    }

    private static final String CLASS_DESCRIPTOR = "Ljava/lang/Class;";
    private static final Type BYTE_TYPE = Type.getObjectType("java/lang/Byte");
    private static final Type BOOLEAN_TYPE = Type.getObjectType("java/lang/Boolean");
    private static final Type SHORT_TYPE = Type.getObjectType("java/lang/Short");
    private static final Type CHARACTER_TYPE = Type.getObjectType("java/lang/Character");
    private static final Type INTEGER_TYPE = Type.getObjectType("java/lang/Integer");
    private static final Type FLOAT_TYPE = Type.getObjectType("java/lang/Float");
    private static final Type LONG_TYPE = Type.getObjectType("java/lang/Long");
    private static final Type DOUBLE_TYPE = Type.getObjectType("java/lang/Double");
    private static final Type NUMBER_TYPE = Type.getObjectType("java/lang/Number");
    private static final Type OBJECT_TYPE = Type.getObjectType("java/lang/Object");
    private static final Method BOOLEAN_VALUE = Method.getMethod("boolean booleanValue()");
    private static final Method CHAR_VALUE = Method.getMethod("char charValue()");
    private static final Method INT_VALUE = Method.getMethod("int intValue()");
    private static final Method FLOAT_VALUE = Method.getMethod("float floatValue()");
    private static final Method LONG_VALUE = Method.getMethod("long longValue()");
    private static final Method DOUBLE_VALUE = Method.getMethod("double doubleValue()");
    public static final int ADD = 96;
    public static final int SUB = 100;
    public static final int MUL = 104;
    public static final int DIV = 108;
    public static final int REM = 112;
    public static final int NEG = 116;
    public static final int SHL = 120;
    public static final int SHR = 122;
    public static final int USHR = 124;
    public static final int AND = 126;
    public static final int OR = 128;
    public static final int XOR = 130;
    public static final int EQ = 153;
    public static final int NE = 154;
    public static final int LT = 155;
    public static final int GE = 156;
    public static final int GT = 157;
    public static final int LE = 158;
    private final int access;
    private final String name;
    private final Type returnType;
    private final Type argumentTypes[];
    private final List localTypes;

}
