// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AdviceAdapter.java

package org.objectweb.asm.commons;

import java.util.*;
import org.objectweb.asm.*;

// Referenced classes of package org.objectweb.asm.commons:
//            GeneratorAdapter

public abstract class AdviceAdapter extends GeneratorAdapter
    implements Opcodes
{

    protected AdviceAdapter(int api, MethodVisitor methodVisitor, int access, String name, String descriptor)
    {
        super(api, methodVisitor, access, name, descriptor);
        methodAccess = access;
        methodDesc = descriptor;
        isConstructor = "<init>".equals(name);
    }

    public void visitCode()
    {
        super.visitCode();
        if(isConstructor)
        {
            stackFrame = new ArrayList();
            forwardJumpStackFrames = new HashMap();
        } else
        {
            onMethodEnter();
        }
    }

    public void visitLabel(Label label)
    {
        super.visitLabel(label);
        if(isConstructor && forwardJumpStackFrames != null)
        {
            List labelStackFrame = (List)forwardJumpStackFrames.get(label);
            if(labelStackFrame != null)
            {
                stackFrame = labelStackFrame;
                superClassConstructorCalled = false;
                forwardJumpStackFrames.remove(label);
            }
        }
    }

    public void visitInsn(int opcode)
    {
        if(isConstructor && !superClassConstructorCalled)
            switch(opcode)
            {
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            {
                throw new IllegalArgumentException("Invalid return in constructor");
            }

            case 177: 
            {
                onMethodExit(opcode);
                endConstructorBasicBlockWithoutSuccessor();
                break;
            }

            case 191: 
            {
                popValue();
                onMethodExit(opcode);
                endConstructorBasicBlockWithoutSuccessor();
                break;
            }

            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 133: 
            case 135: 
            case 140: 
            case 141: 
            {
                pushValue(OTHER);
                break;
            }

            case 9: // '\t'
            case 10: // '\n'
            case 14: // '\016'
            case 15: // '\017'
            {
                pushValue(OTHER);
                pushValue(OTHER);
                break;
            }

            case 46: // '.'
            case 48: // '0'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 87: // 'W'
            case 96: // '`'
            case 98: // 'b'
            case 100: // 'd'
            case 102: // 'f'
            case 104: // 'h'
            case 106: // 'j'
            case 108: // 'l'
            case 110: // 'n'
            case 112: // 'p'
            case 114: // 'r'
            case 120: // 'x'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 128: 
            case 130: 
            case 136: 
            case 137: 
            case 142: 
            case 144: 
            case 149: 
            case 150: 
            case 194: 
            case 195: 
            {
                popValue();
                break;
            }

            case 88: // 'X'
            case 97: // 'a'
            case 99: // 'c'
            case 101: // 'e'
            case 103: // 'g'
            case 105: // 'i'
            case 107: // 'k'
            case 109: // 'm'
            case 111: // 'o'
            case 113: // 'q'
            case 115: // 's'
            case 127: // '\177'
            case 129: 
            case 131: 
            {
                popValue();
                popValue();
                break;
            }

            case 79: // 'O'
            case 81: // 'Q'
            case 83: // 'S'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 148: 
            case 151: 
            case 152: 
            {
                popValue();
                popValue();
                popValue();
                break;
            }

            case 80: // 'P'
            case 82: // 'R'
            {
                popValue();
                popValue();
                popValue();
                popValue();
                break;
            }

            case 89: // 'Y'
            {
                pushValue(peekValue());
                break;
            }

            case 90: // 'Z'
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 2, stackFrame.get(stackSize - 1));
                break;
            }

            case 91: // '['
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 3, stackFrame.get(stackSize - 1));
                break;
            }

            case 92: // '\\'
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 2, stackFrame.get(stackSize - 1));
                stackFrame.add(stackSize - 2, stackFrame.get(stackSize - 1));
                break;
            }

            case 93: // ']'
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 3, stackFrame.get(stackSize - 1));
                stackFrame.add(stackSize - 3, stackFrame.get(stackSize - 1));
                break;
            }

            case 94: // '^'
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 4, stackFrame.get(stackSize - 1));
                stackFrame.add(stackSize - 4, stackFrame.get(stackSize - 1));
                break;
            }

            case 95: // '_'
            {
                int stackSize = stackFrame.size();
                stackFrame.add(stackSize - 2, stackFrame.get(stackSize - 1));
                stackFrame.remove(stackSize);
                break;
            }

            case 16: // '\020'
            case 17: // '\021'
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
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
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
            case 132: 
            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
            case 167: 
            case 168: 
            case 169: 
            case 170: 
            case 171: 
            case 178: 
            case 179: 
            case 180: 
            case 181: 
            case 182: 
            case 183: 
            case 184: 
            case 185: 
            case 186: 
            case 187: 
            case 188: 
            case 189: 
            case 192: 
            case 193: 
            default:
            {
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode ").append(opcode).toString());
            }

            case 0: // '\0'
            case 47: // '/'
            case 49: // '1'
            case 116: // 't'
            case 117: // 'u'
            case 118: // 'v'
            case 119: // 'w'
            case 134: 
            case 138: 
            case 139: 
            case 143: 
            case 145: 
            case 146: 
            case 147: 
            case 190: 
                break;
            }
        else
            switch(opcode)
            {
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            case 177: 
            case 191: 
                onMethodExit(opcode);
                break;
            }
        super.visitInsn(opcode);
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        super.visitVarInsn(opcode, varIndex);
        if(isConstructor && !superClassConstructorCalled)
            switch(opcode)
            {
            case 21: // '\025'
            case 23: // '\027'
                pushValue(OTHER);
                break;

            case 22: // '\026'
            case 24: // '\030'
                pushValue(OTHER);
                pushValue(OTHER);
                break;

            case 25: // '\031'
                pushValue(varIndex != 0 ? OTHER : UNINITIALIZED_THIS);
                break;

            case 54: // '6'
            case 56: // '8'
            case 58: // ':'
                popValue();
                break;

            case 55: // '7'
            case 57: // '9'
                popValue();
                popValue();
                break;

            case 169: 
                endConstructorBasicBlockWithoutSuccessor();
                break;

            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode ").append(opcode).toString());
            }
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        super.visitFieldInsn(opcode, owner, name, descriptor);
        if(isConstructor && !superClassConstructorCalled)
        {
            char firstDescriptorChar = descriptor.charAt(0);
            boolean longOrDouble = firstDescriptorChar == 'J' || firstDescriptorChar == 'D';
            switch(opcode)
            {
            case 178: 
                pushValue(OTHER);
                if(longOrDouble)
                    pushValue(OTHER);
                break;

            case 179: 
                popValue();
                if(longOrDouble)
                    popValue();
                break;

            case 181: 
                popValue();
                popValue();
                if(longOrDouble)
                    popValue();
                break;

            case 180: 
                if(longOrDouble)
                    pushValue(OTHER);
                break;

            default:
                throw new IllegalArgumentException((new StringBuilder()).append("Invalid opcode ").append(opcode).toString());
            }
        }
    }

    public void visitIntInsn(int opcode, int operand)
    {
        super.visitIntInsn(opcode, operand);
        if(isConstructor && !superClassConstructorCalled && opcode != 188)
            pushValue(OTHER);
    }

    public void visitLdcInsn(Object value)
    {
        super.visitLdcInsn(value);
        if(isConstructor && !superClassConstructorCalled)
        {
            pushValue(OTHER);
            if((value instanceof Double) || (value instanceof Long) || (value instanceof ConstantDynamic) && ((ConstantDynamic)value).getSize() == 2)
                pushValue(OTHER);
        }
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        super.visitMultiANewArrayInsn(descriptor, numDimensions);
        if(isConstructor && !superClassConstructorCalled)
        {
            for(int i = 0; i < numDimensions; i++)
                popValue();

            pushValue(OTHER);
        }
    }

    public void visitTypeInsn(int opcode, String type)
    {
        super.visitTypeInsn(opcode, type);
        if(isConstructor && !superClassConstructorCalled && opcode == 187)
            pushValue(OTHER);
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        } else
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            int opcode = opcodeAndSource & 0xfffffeff;
            doVisitMethodInsn(opcode, name, descriptor);
            return;
        }
    }

    private void doVisitMethodInsn(int opcode, String name, String descriptor)
    {
        if(isConstructor && !superClassConstructorCalled)
        {
            Type atype[] = Type.getArgumentTypes(descriptor);
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type argumentType = atype[j];
                popValue();
                if(argumentType.getSize() == 2)
                    popValue();
            }

            switch(opcode)
            {
            case 184: 
            default:
                break;

            case 182: 
            case 185: 
                popValue();
                break;

            case 183: 
                Object value = popValue();
                if(value == UNINITIALIZED_THIS && !superClassConstructorCalled && name.equals("<init>"))
                {
                    superClassConstructorCalled = true;
                    onMethodEnter();
                }
                break;
            }
            Type returnType = Type.getReturnType(descriptor);
            if(returnType != Type.VOID_TYPE)
            {
                pushValue(OTHER);
                if(returnType.getSize() == 2)
                    pushValue(OTHER);
            }
        }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        super.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
        doVisitMethodInsn(186, name, descriptor);
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        super.visitJumpInsn(opcode, label);
        if(isConstructor && !superClassConstructorCalled)
        {
            switch(opcode)
            {
            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 198: 
            case 199: 
                popValue();
                break;

            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
                popValue();
                popValue();
                break;

            case 168: 
                pushValue(OTHER);
                break;

            case 167: 
                endConstructorBasicBlockWithoutSuccessor();
                break;
            }
            addForwardJump(label);
        }
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        super.visitLookupSwitchInsn(dflt, keys, labels);
        if(isConstructor && !superClassConstructorCalled)
        {
            popValue();
            addForwardJumps(dflt, labels);
            endConstructorBasicBlockWithoutSuccessor();
        }
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        super.visitTableSwitchInsn(min, max, dflt, labels);
        if(isConstructor && !superClassConstructorCalled)
        {
            popValue();
            addForwardJumps(dflt, labels);
            endConstructorBasicBlockWithoutSuccessor();
        }
    }

    public void visitTryCatchBlock(Label start, Label end, Label handler, String type)
    {
        super.visitTryCatchBlock(start, end, handler, type);
        if(isConstructor && !forwardJumpStackFrames.containsKey(handler))
        {
            List handlerStackFrame = new ArrayList();
            handlerStackFrame.add(OTHER);
            forwardJumpStackFrames.put(handler, handlerStackFrame);
        }
    }

    private void addForwardJumps(Label dflt, Label labels[])
    {
        addForwardJump(dflt);
        Label alabel[] = labels;
        int i = alabel.length;
        for(int j = 0; j < i; j++)
        {
            Label label = alabel[j];
            addForwardJump(label);
        }

    }

    private void addForwardJump(Label label)
    {
        if(forwardJumpStackFrames.containsKey(label))
        {
            return;
        } else
        {
            forwardJumpStackFrames.put(label, new ArrayList(stackFrame));
            return;
        }
    }

    private void endConstructorBasicBlockWithoutSuccessor()
    {
        superClassConstructorCalled = true;
    }

    private Object popValue()
    {
        return stackFrame.remove(stackFrame.size() - 1);
    }

    private Object peekValue()
    {
        return stackFrame.get(stackFrame.size() - 1);
    }

    private void pushValue(Object value)
    {
        stackFrame.add(value);
    }

    protected void onMethodEnter()
    {
    }

    protected void onMethodExit(int i)
    {
    }

    private static final Object UNINITIALIZED_THIS = new Object();
    private static final Object OTHER = new Object();
    private static final String INVALID_OPCODE = "Invalid opcode ";
    protected int methodAccess;
    protected String methodDesc;
    private final boolean isConstructor;
    private boolean superClassConstructorCalled;
    private List stackFrame;
    private Map forwardJumpStackFrames;

}
