// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariablesSorter.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

public class LocalVariablesSorter extends MethodVisitor
{

    public LocalVariablesSorter(int access, String descriptor, MethodVisitor methodVisitor)
    {
        this(0x90000, access, descriptor, methodVisitor);
        if(getClass() != org/objectweb/asm/commons/LocalVariablesSorter)
            throw new IllegalStateException();
        else
            return;
    }

    protected LocalVariablesSorter(int api, int access, String descriptor, MethodVisitor methodVisitor)
    {
        super(api, methodVisitor);
        remappedVariableIndices = new int[40];
        remappedLocalTypes = new Object[20];
        nextLocal = (8 & access) != 0 ? 0 : 1;
        Type atype[] = Type.getArgumentTypes(descriptor);
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            nextLocal += argumentType.getSize();
        }

        firstLocal = nextLocal;
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        Type varType;
        switch(opcode)
        {
        case 22: // '\026'
        case 55: // '7'
            varType = Type.LONG_TYPE;
            break;

        case 24: // '\030'
        case 57: // '9'
            varType = Type.DOUBLE_TYPE;
            break;

        case 23: // '\027'
        case 56: // '8'
            varType = Type.FLOAT_TYPE;
            break;

        case 21: // '\025'
        case 54: // '6'
            varType = Type.INT_TYPE;
            break;

        case 25: // '\031'
        case 58: // ':'
        case 169: 
            varType = OBJECT_TYPE;
            break;

        default:
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode ").append(opcode).toString());
        }
        super.visitVarInsn(opcode, remap(varIndex, varType));
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        super.visitIincInsn(remap(varIndex, Type.INT_TYPE), increment);
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        super.visitMaxs(maxStack, nextLocal);
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        int remappedIndex = remap(index, Type.getType(descriptor));
        super.visitLocalVariable(name, descriptor, signature, start, end, remappedIndex);
    }

    public AnnotationVisitor visitLocalVariableAnnotation(int typeRef, TypePath typePath, Label start[], Label end[], int index[], String descriptor, boolean visible)
    {
        Type type = Type.getType(descriptor);
        int remappedIndex[] = new int[index.length];
        for(int i = 0; i < remappedIndex.length; i++)
            remappedIndex[i] = remap(index[i], type);

        return super.visitLocalVariableAnnotation(typeRef, typePath, start, end, remappedIndex, descriptor, visible);
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        if(type != -1)
            throw new IllegalArgumentException("LocalVariablesSorter only accepts expanded frames (see ClassReader.EXPAND_FRAMES)");
        Object oldRemappedLocals[] = new Object[remappedLocalTypes.length];
        System.arraycopy(((Object) (remappedLocalTypes)), 0, ((Object) (oldRemappedLocals)), 0, oldRemappedLocals.length);
        updateNewLocals(remappedLocalTypes);
        int oldVar = 0;
        for(int i = 0; i < numLocal; i++)
        {
            Object localType = local[i];
            if(localType != Opcodes.TOP)
            {
                Type varType = OBJECT_TYPE;
                if(localType == Opcodes.INTEGER)
                    varType = Type.INT_TYPE;
                else
                if(localType == Opcodes.FLOAT)
                    varType = Type.FLOAT_TYPE;
                else
                if(localType == Opcodes.LONG)
                    varType = Type.LONG_TYPE;
                else
                if(localType == Opcodes.DOUBLE)
                    varType = Type.DOUBLE_TYPE;
                else
                if(localType instanceof String)
                    varType = Type.getObjectType((String)localType);
                setFrameLocal(remap(oldVar, varType), localType);
            }
            oldVar += localType != Opcodes.LONG && localType != Opcodes.DOUBLE ? 1 : 2;
        }

        oldVar = 0;
        int newVar = 0;
        int remappedNumLocal = 0;
        while(oldVar < remappedLocalTypes.length) 
        {
            Object localType = remappedLocalTypes[oldVar];
            oldVar += localType != Opcodes.LONG && localType != Opcodes.DOUBLE ? 1 : 2;
            if(localType != null && localType != Opcodes.TOP)
            {
                remappedLocalTypes[newVar++] = localType;
                remappedNumLocal = newVar;
            } else
            {
                remappedLocalTypes[newVar++] = Opcodes.TOP;
            }
        }
        super.visitFrame(type, remappedNumLocal, remappedLocalTypes, numStack, stack);
        remappedLocalTypes = oldRemappedLocals;
    }

    public int newLocal(Type type)
    {
        Object localType;
        switch(type.getSort())
        {
        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            localType = Opcodes.INTEGER;
            break;

        case 6: // '\006'
            localType = Opcodes.FLOAT;
            break;

        case 7: // '\007'
            localType = Opcodes.LONG;
            break;

        case 8: // '\b'
            localType = Opcodes.DOUBLE;
            break;

        case 9: // '\t'
            localType = type.getDescriptor();
            break;

        case 10: // '\n'
            localType = type.getInternalName();
            break;

        default:
            throw new AssertionError();
        }
        int local = newLocalMapping(type);
        setLocalType(local, type);
        setFrameLocal(local, localType);
        return local;
    }

    protected void updateNewLocals(Object aobj[])
    {
    }

    protected void setLocalType(int i, Type type1)
    {
    }

    private void setFrameLocal(int local, Object type)
    {
        int numLocals = remappedLocalTypes.length;
        if(local >= numLocals)
        {
            Object newRemappedLocalTypes[] = new Object[Math.max(2 * numLocals, local + 1)];
            System.arraycopy(((Object) (remappedLocalTypes)), 0, ((Object) (newRemappedLocalTypes)), 0, numLocals);
            remappedLocalTypes = newRemappedLocalTypes;
        }
        remappedLocalTypes[local] = type;
    }

    private int remap(int varIndex, Type type)
    {
        if(varIndex + type.getSize() <= firstLocal)
            return varIndex;
        int key = (2 * varIndex + type.getSize()) - 1;
        int size = remappedVariableIndices.length;
        if(key >= size)
        {
            int newRemappedVariableIndices[] = new int[Math.max(2 * size, key + 1)];
            System.arraycopy(remappedVariableIndices, 0, newRemappedVariableIndices, 0, size);
            remappedVariableIndices = newRemappedVariableIndices;
        }
        int value = remappedVariableIndices[key];
        if(value == 0)
        {
            value = newLocalMapping(type);
            setLocalType(value, type);
            remappedVariableIndices[key] = value + 1;
        } else
        {
            value--;
        }
        return value;
    }

    protected int newLocalMapping(Type type)
    {
        int local = nextLocal;
        nextLocal += type.getSize();
        return local;
    }

    private static final Type OBJECT_TYPE = Type.getObjectType("java/lang/Object");
    private int remappedVariableIndices[];
    private Object remappedLocalTypes[];
    protected final int firstLocal;
    protected int nextLocal;

}
