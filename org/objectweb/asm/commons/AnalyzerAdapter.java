// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalyzerAdapter.java

package org.objectweb.asm.commons;

import java.util.*;
import org.objectweb.asm.*;

public class AnalyzerAdapter extends MethodVisitor
{

    public AnalyzerAdapter(String owner, int access, String name, String descriptor, MethodVisitor methodVisitor)
    {
        this(0x90000, owner, access, name, descriptor, methodVisitor);
        if(getClass() != org/objectweb/asm/commons/AnalyzerAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected AnalyzerAdapter(int api, String owner, int access, String name, String descriptor, MethodVisitor methodVisitor)
    {
        super(api, methodVisitor);
        this.owner = owner;
        locals = new ArrayList();
        stack = new ArrayList();
        uninitializedTypes = new HashMap();
        if((access & 8) == 0)
            if("<init>".equals(name))
                locals.add(Opcodes.UNINITIALIZED_THIS);
            else
                locals.add(owner);
        Type atype[] = Type.getArgumentTypes(descriptor);
        int i = atype.length;
        for(int j = 0; j < i; j++)
        {
            Type argumentType = atype[j];
            switch(argumentType.getSort())
            {
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
                locals.add(Opcodes.INTEGER);
                break;

            case 6: // '\006'
                locals.add(Opcodes.FLOAT);
                break;

            case 7: // '\007'
                locals.add(Opcodes.LONG);
                locals.add(Opcodes.TOP);
                break;

            case 8: // '\b'
                locals.add(Opcodes.DOUBLE);
                locals.add(Opcodes.TOP);
                break;

            case 9: // '\t'
                locals.add(argumentType.getDescriptor());
                break;

            case 10: // '\n'
                locals.add(argumentType.getInternalName());
                break;

            default:
                throw new AssertionError();
            }
        }

        maxLocals = locals.size();
    }

    public void visitFrame(int type, int numLocal, Object local[], int numStack, Object stack[])
    {
        if(type != -1)
            throw new IllegalArgumentException("AnalyzerAdapter only accepts expanded frames (see ClassReader.EXPAND_FRAMES)");
        super.visitFrame(type, numLocal, local, numStack, stack);
        if(locals != null)
        {
            locals.clear();
            this.stack.clear();
        } else
        {
            locals = new ArrayList();
            this.stack = new ArrayList();
        }
        visitFrameTypes(numLocal, local, locals);
        visitFrameTypes(numStack, stack, this.stack);
        maxLocals = Math.max(maxLocals, locals.size());
        maxStack = Math.max(maxStack, this.stack.size());
    }

    private static void visitFrameTypes(int numTypes, Object frameTypes[], List result)
    {
        for(int i = 0; i < numTypes; i++)
        {
            Object frameType = frameTypes[i];
            result.add(frameType);
            if(frameType == Opcodes.LONG || frameType == Opcodes.DOUBLE)
                result.add(Opcodes.TOP);
        }

    }

    public void visitInsn(int opcode)
    {
        super.visitInsn(opcode);
        execute(opcode, 0, null);
        if(opcode >= 172 && opcode <= 177 || opcode == 191)
        {
            locals = null;
            stack = null;
        }
    }

    public void visitIntInsn(int opcode, int operand)
    {
        super.visitIntInsn(opcode, operand);
        execute(opcode, operand, null);
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        super.visitVarInsn(opcode, varIndex);
        boolean isLongOrDouble = opcode == 22 || opcode == 24 || opcode == 55 || opcode == 57;
        maxLocals = Math.max(maxLocals, varIndex + (isLongOrDouble ? 2 : 1));
        execute(opcode, varIndex, null);
    }

    public void visitTypeInsn(int opcode, String type)
    {
        if(opcode == 187)
        {
            if(labels == null)
            {
                Label label = new Label();
                labels = new ArrayList(3);
                labels.add(label);
                if(mv != null)
                    mv.visitLabel(label);
            }
            Label label;
            for(Iterator iterator = labels.iterator(); iterator.hasNext(); uninitializedTypes.put(label, type))
                label = (Label)iterator.next();

        }
        super.visitTypeInsn(opcode, type);
        execute(opcode, 0, type);
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        super.visitFieldInsn(opcode, owner, name, descriptor);
        execute(opcode, 0, descriptor);
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
        int opcode = opcodeAndSource & 0xfffffeff;
        if(locals == null)
        {
            labels = null;
            return;
        }
        pop(descriptor);
        if(opcode != 184)
        {
            Object value = pop();
            if(opcode == 183 && name.equals("<init>"))
            {
                Object initializedValue;
                if(value == Opcodes.UNINITIALIZED_THIS)
                    initializedValue = this.owner;
                else
                    initializedValue = uninitializedTypes.get(value);
                for(int i = 0; i < locals.size(); i++)
                    if(locals.get(i) == value)
                        locals.set(i, initializedValue);

                for(int i = 0; i < stack.size(); i++)
                    if(stack.get(i) == value)
                        stack.set(i, initializedValue);

            }
        }
        pushDescriptor(descriptor);
        labels = null;
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        if(locals == null)
        {
            labels = null;
            return;
        } else
        {
            pop(descriptor);
            pushDescriptor(descriptor);
            labels = null;
            return;
        }
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        super.visitJumpInsn(opcode, label);
        execute(opcode, 0, null);
        if(opcode == 167)
        {
            locals = null;
            stack = null;
        }
    }

    public void visitLabel(Label label)
    {
        super.visitLabel(label);
        if(labels == null)
            labels = new ArrayList(3);
        labels.add(label);
    }

    public void visitLdcInsn(Object value)
    {
        super.visitLdcInsn(value);
        if(locals == null)
        {
            labels = null;
            return;
        }
        if(value instanceof Integer)
            push(Opcodes.INTEGER);
        else
        if(value instanceof Long)
        {
            push(Opcodes.LONG);
            push(Opcodes.TOP);
        } else
        if(value instanceof Float)
            push(Opcodes.FLOAT);
        else
        if(value instanceof Double)
        {
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
        } else
        if(value instanceof String)
            push("java/lang/String");
        else
        if(value instanceof Type)
        {
            int sort = ((Type)value).getSort();
            if(sort == 10 || sort == 9)
                push("java/lang/Class");
            else
            if(sort == 11)
                push("java/lang/invoke/MethodType");
            else
                throw new IllegalArgumentException();
        } else
        if(value instanceof Handle)
            push("java/lang/invoke/MethodHandle");
        else
        if(value instanceof ConstantDynamic)
            pushDescriptor(((ConstantDynamic)value).getDescriptor());
        else
            throw new IllegalArgumentException();
        labels = null;
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        super.visitIincInsn(varIndex, increment);
        maxLocals = Math.max(maxLocals, varIndex + 1);
        execute(132, varIndex, null);
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        super.visitTableSwitchInsn(min, max, dflt, labels);
        execute(170, 0, null);
        locals = null;
        stack = null;
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        super.visitLookupSwitchInsn(dflt, keys, labels);
        execute(171, 0, null);
        locals = null;
        stack = null;
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        super.visitMultiANewArrayInsn(descriptor, numDimensions);
        execute(197, numDimensions, descriptor);
    }

    public void visitLocalVariable(String name, String descriptor, String signature, Label start, Label end, int index)
    {
        char firstDescriptorChar = descriptor.charAt(0);
        maxLocals = Math.max(maxLocals, index + (firstDescriptorChar != 'J' && firstDescriptorChar != 'D' ? 1 : 2));
        super.visitLocalVariable(name, descriptor, signature, start, end, index);
    }

    public void visitMaxs(int maxStack, int maxLocals)
    {
        if(mv != null)
        {
            this.maxStack = Math.max(this.maxStack, maxStack);
            this.maxLocals = Math.max(this.maxLocals, maxLocals);
            mv.visitMaxs(this.maxStack, this.maxLocals);
        }
    }

    private Object get(int local)
    {
        maxLocals = Math.max(maxLocals, local + 1);
        return local >= locals.size() ? Opcodes.TOP : locals.get(local);
    }

    private void set(int local, Object type)
    {
        maxLocals = Math.max(maxLocals, local + 1);
        for(; local >= locals.size(); locals.add(Opcodes.TOP));
        locals.set(local, type);
    }

    private void push(Object type)
    {
        stack.add(type);
        maxStack = Math.max(maxStack, stack.size());
    }

    private void pushDescriptor(String fieldOrMethodDescriptor)
    {
        String descriptor = fieldOrMethodDescriptor.charAt(0) != '(' ? fieldOrMethodDescriptor : Type.getReturnType(fieldOrMethodDescriptor).getDescriptor();
        switch(descriptor.charAt(0))
        {
        case 86: // 'V'
            return;

        case 66: // 'B'
        case 67: // 'C'
        case 73: // 'I'
        case 83: // 'S'
        case 90: // 'Z'
            push(Opcodes.INTEGER);
            return;

        case 70: // 'F'
            push(Opcodes.FLOAT);
            return;

        case 74: // 'J'
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            return;

        case 68: // 'D'
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
            return;

        case 91: // '['
            push(descriptor);
            break;

        case 76: // 'L'
            push(descriptor.substring(1, descriptor.length() - 1));
            break;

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
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new AssertionError();
        }
    }

    private Object pop()
    {
        return stack.remove(stack.size() - 1);
    }

    private void pop(int numSlots)
    {
        int size = stack.size();
        int end = size - numSlots;
        for(int i = size - 1; i >= end; i--)
            stack.remove(i);

    }

    private void pop(String descriptor)
    {
        char firstDescriptorChar = descriptor.charAt(0);
        if(firstDescriptorChar == '(')
        {
            int numSlots = 0;
            Type types[] = Type.getArgumentTypes(descriptor);
            Type atype[] = types;
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type type = atype[j];
                numSlots += type.getSize();
            }

            pop(numSlots);
        } else
        if(firstDescriptorChar == 'J' || firstDescriptorChar == 'D')
            pop(2);
        else
            pop(1);
    }

    private void execute(int opcode, int intArg, String stringArg)
    {
        if(opcode == 168 || opcode == 169)
            throw new IllegalArgumentException("JSR/RET are not supported");
        if(locals == null)
        {
            labels = null;
            return;
        }
        switch(opcode)
        {
        case 0: // '\0'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 145: 
        case 146: 
        case 147: 
        case 167: 
        case 177: 
            break;

        case 1: // '\001'
        {
            push(Opcodes.NULL);
            break;
        }

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 16: // '\020'
        case 17: // '\021'
        {
            push(Opcodes.INTEGER);
            break;
        }

        case 9: // '\t'
        case 10: // '\n'
        {
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            break;
        }

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        {
            push(Opcodes.FLOAT);
            break;
        }

        case 14: // '\016'
        case 15: // '\017'
        {
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
            break;
        }

        case 21: // '\025'
        case 23: // '\027'
        case 25: // '\031'
        {
            push(get(intArg));
            break;
        }

        case 22: // '\026'
        case 24: // '\030'
        {
            push(get(intArg));
            push(Opcodes.TOP);
            break;
        }

        case 47: // '/'
        case 143: 
        {
            pop(2);
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            break;
        }

        case 49: // '1'
        case 138: 
        {
            pop(2);
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
            break;
        }

        case 50: // '2'
        {
            pop(1);
            Object value1 = pop();
            if(value1 instanceof String)
            {
                pushDescriptor(((String)value1).substring(1));
                break;
            }
            if(value1 == Opcodes.NULL)
                push(value1);
            else
                push("java/lang/Object");
            break;
        }

        case 54: // '6'
        case 56: // '8'
        case 58: // ':'
        {
            Object value1 = pop();
            set(intArg, value1);
            if(intArg <= 0)
                break;
            Object value2 = get(intArg - 1);
            if(value2 == Opcodes.LONG || value2 == Opcodes.DOUBLE)
                set(intArg - 1, Opcodes.TOP);
            break;
        }

        case 55: // '7'
        case 57: // '9'
        {
            pop(1);
            Object value1 = pop();
            set(intArg, value1);
            set(intArg + 1, Opcodes.TOP);
            if(intArg <= 0)
                break;
            Object value2 = get(intArg - 1);
            if(value2 == Opcodes.LONG || value2 == Opcodes.DOUBLE)
                set(intArg - 1, Opcodes.TOP);
            break;
        }

        case 79: // 'O'
        case 81: // 'Q'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        {
            pop(3);
            break;
        }

        case 80: // 'P'
        case 82: // 'R'
        {
            pop(4);
            break;
        }

        case 87: // 'W'
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 170: 
        case 171: 
        case 172: 
        case 174: 
        case 176: 
        case 191: 
        case 194: 
        case 195: 
        case 198: 
        case 199: 
        {
            pop(1);
            break;
        }

        case 88: // 'X'
        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 173: 
        case 175: 
        {
            pop(2);
            break;
        }

        case 89: // 'Y'
        {
            Object value1 = pop();
            push(value1);
            push(value1);
            break;
        }

        case 90: // 'Z'
        {
            Object value1 = pop();
            Object value2 = pop();
            push(value1);
            push(value2);
            push(value1);
            break;
        }

        case 91: // '['
        {
            Object value1 = pop();
            Object value2 = pop();
            Object value3 = pop();
            push(value1);
            push(value3);
            push(value2);
            push(value1);
            break;
        }

        case 92: // '\\'
        {
            Object value1 = pop();
            Object value2 = pop();
            push(value2);
            push(value1);
            push(value2);
            push(value1);
            break;
        }

        case 93: // ']'
        {
            Object value1 = pop();
            Object value2 = pop();
            Object value3 = pop();
            push(value2);
            push(value1);
            push(value3);
            push(value2);
            push(value1);
            break;
        }

        case 94: // '^'
        {
            Object value1 = pop();
            Object value2 = pop();
            Object value3 = pop();
            Object t4 = pop();
            push(value2);
            push(value1);
            push(t4);
            push(value3);
            push(value2);
            push(value1);
            break;
        }

        case 95: // '_'
        {
            Object value1 = pop();
            Object value2 = pop();
            push(value1);
            push(value2);
            break;
        }

        case 46: // '.'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 96: // '`'
        case 100: // 'd'
        case 104: // 'h'
        case 108: // 'l'
        case 112: // 'p'
        case 120: // 'x'
        case 122: // 'z'
        case 124: // '|'
        case 126: // '~'
        case 128: 
        case 130: 
        case 136: 
        case 142: 
        case 149: 
        case 150: 
        {
            pop(2);
            push(Opcodes.INTEGER);
            break;
        }

        case 97: // 'a'
        case 101: // 'e'
        case 105: // 'i'
        case 109: // 'm'
        case 113: // 'q'
        case 127: // '\177'
        case 129: 
        case 131: 
        {
            pop(4);
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            break;
        }

        case 48: // '0'
        case 98: // 'b'
        case 102: // 'f'
        case 106: // 'j'
        case 110: // 'n'
        case 114: // 'r'
        case 137: 
        case 144: 
        {
            pop(2);
            push(Opcodes.FLOAT);
            break;
        }

        case 99: // 'c'
        case 103: // 'g'
        case 107: // 'k'
        case 111: // 'o'
        case 115: // 's'
        {
            pop(4);
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
            break;
        }

        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
        {
            pop(3);
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            break;
        }

        case 132: 
        {
            set(intArg, Opcodes.INTEGER);
            break;
        }

        case 133: 
        case 140: 
        {
            pop(1);
            push(Opcodes.LONG);
            push(Opcodes.TOP);
            break;
        }

        case 134: 
        {
            pop(1);
            push(Opcodes.FLOAT);
            break;
        }

        case 135: 
        case 141: 
        {
            pop(1);
            push(Opcodes.DOUBLE);
            push(Opcodes.TOP);
            break;
        }

        case 139: 
        case 190: 
        case 193: 
        {
            pop(1);
            push(Opcodes.INTEGER);
            break;
        }

        case 148: 
        case 151: 
        case 152: 
        {
            pop(4);
            push(Opcodes.INTEGER);
            break;
        }

        case 178: 
        {
            pushDescriptor(stringArg);
            break;
        }

        case 179: 
        {
            pop(stringArg);
            break;
        }

        case 180: 
        {
            pop(1);
            pushDescriptor(stringArg);
            break;
        }

        case 181: 
        {
            pop(stringArg);
            pop();
            break;
        }

        case 187: 
        {
            push(labels.get(0));
            break;
        }

        case 188: 
        {
            pop();
            switch(intArg)
            {
            case 4: // '\004'
                pushDescriptor("[Z");
                break;

            case 5: // '\005'
                pushDescriptor("[C");
                break;

            case 8: // '\b'
                pushDescriptor("[B");
                break;

            case 9: // '\t'
                pushDescriptor("[S");
                break;

            case 10: // '\n'
                pushDescriptor("[I");
                break;

            case 6: // '\006'
                pushDescriptor("[F");
                break;

            case 7: // '\007'
                pushDescriptor("[D");
                break;

            case 11: // '\013'
                pushDescriptor("[J");
                break;

            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid array type ").append(intArg).toString());
            }
            break;
        }

        case 189: 
        {
            pop();
            pushDescriptor((new StringBuilder()).append("[").append(Type.getObjectType(stringArg)).toString());
            break;
        }

        case 192: 
        {
            pop();
            pushDescriptor(Type.getObjectType(stringArg).getDescriptor());
            break;
        }

        case 197: 
        {
            pop(intArg);
            pushDescriptor(stringArg);
            break;
        }

        case 18: // '\022'
        case 19: // '\023'
        case 20: // '\024'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 168: 
        case 169: 
        case 182: 
        case 183: 
        case 184: 
        case 185: 
        case 186: 
        case 196: 
        default:
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode ").append(opcode).toString());
        }
        }
        labels = null;
    }

    public List locals;
    public List stack;
    private List labels;
    public Map uninitializedTypes;
    private int maxStack;
    private int maxLocals;
    private String owner;
}
