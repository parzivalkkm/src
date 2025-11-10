// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Frame.java

package org.objectweb.asm.tree.analysis;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Value, AnalyzerException, Interpreter

public class Frame
{

    public Frame(int numLocals, int maxStack)
    {
        values = new Value[numLocals + (maxStack < 0 ? 4 : maxStack)];
        this.numLocals = numLocals;
        numStack = 0;
        this.maxStack = maxStack < 0 ? 0x10000 : maxStack;
    }

    public Frame(Frame frame)
    {
        this(frame.numLocals, frame.values.length - frame.numLocals);
        init(frame);
    }

    public Frame init(Frame frame)
    {
        returnValue = frame.returnValue;
        if(values.length < frame.values.length)
            values = (Value[])frame.values.clone();
        else
            System.arraycopy(frame.values, 0, values, 0, frame.values.length);
        numLocals = frame.numLocals;
        numStack = frame.numStack;
        maxStack = frame.maxStack;
        return this;
    }

    public void initJumpTarget(int i, LabelNode labelnode)
    {
    }

    public void setReturn(Value v)
    {
        returnValue = v;
    }

    public int getLocals()
    {
        return numLocals;
    }

    public int getMaxStackSize()
    {
        return maxStack;
    }

    public Value getLocal(int index)
    {
        if(index >= numLocals)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Trying to get an inexistant local variable ").append(index).toString());
        else
            return values[index];
    }

    public void setLocal(int index, Value value)
    {
        if(index >= numLocals)
        {
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Trying to set an inexistant local variable ").append(index).toString());
        } else
        {
            values[index] = value;
            return;
        }
    }

    public int getStackSize()
    {
        return numStack;
    }

    public Value getStack(int index)
    {
        return values[numLocals + index];
    }

    public void setStack(int index, Value value)
    {
        values[numLocals + index] = value;
    }

    public void clearStack()
    {
        numStack = 0;
    }

    public Value pop()
    {
        if(numStack == 0)
            throw new IndexOutOfBoundsException("Cannot pop operand off an empty stack.");
        else
            return values[numLocals + --numStack];
    }

    public void push(Value value)
    {
        if(numLocals + numStack >= values.length)
        {
            if(numLocals + numStack >= maxStack)
                throw new IndexOutOfBoundsException("Insufficient maximum stack size.");
            Value oldValues[] = values;
            values = new Value[2 * values.length];
            System.arraycopy(oldValues, 0, values, 0, oldValues.length);
        }
        values[numLocals + numStack++] = value;
    }

    public void execute(AbstractInsnNode insn, Interpreter interpreter)
        throws AnalyzerException
    {
        switch(insn.getOpcode())
        {
        case 0: // '\0'
        case 167: 
        case 169: 
            break;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
        {
            push(interpreter.newOperation(insn));
            break;
        }

        case 21: // '\025'
        case 22: // '\026'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        {
            push(interpreter.copyOperation(insn, getLocal(((VarInsnNode)insn).var)));
            break;
        }

        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        {
            Value value1 = interpreter.copyOperation(insn, pop());
            int varIndex = ((VarInsnNode)insn).var;
            setLocal(varIndex, value1);
            if(value1.getSize() == 2)
                setLocal(varIndex + 1, interpreter.newEmptyValue(varIndex + 1));
            if(varIndex <= 0)
                break;
            Value local = getLocal(varIndex - 1);
            if(local != null && local.getSize() == 2)
                setLocal(varIndex - 1, interpreter.newEmptyValue(varIndex - 1));
            break;
        }

        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        {
            Value value3 = pop();
            Value value2 = pop();
            Value value1 = pop();
            interpreter.ternaryOperation(insn, value1, value2, value3);
            break;
        }

        case 87: // 'W'
        {
            if(pop().getSize() == 2)
                throw new AnalyzerException(insn, "Illegal use of POP");
            break;
        }

        case 88: // 'X'
        {
            if(pop().getSize() == 1 && pop().getSize() != 1)
                throw new AnalyzerException(insn, "Illegal use of POP2");
            break;
        }

        case 89: // 'Y'
        {
            Value value1 = pop();
            if(value1.getSize() != 1)
                throw new AnalyzerException(insn, "Illegal use of DUP");
            push(value1);
            push(interpreter.copyOperation(insn, value1));
            break;
        }

        case 90: // 'Z'
        {
            Value value1 = pop();
            Value value2 = pop();
            if(value1.getSize() != 1 || value2.getSize() != 1)
                throw new AnalyzerException(insn, "Illegal use of DUP_X1");
            push(interpreter.copyOperation(insn, value1));
            push(value2);
            push(value1);
            break;
        }

        case 91: // '['
        {
            Value value1 = pop();
            if(value1.getSize() != 1 || !executeDupX2(insn, value1, interpreter))
                throw new AnalyzerException(insn, "Illegal use of DUP_X2");
            break;
        }

        case 92: // '\\'
        {
            Value value1 = pop();
            if(value1.getSize() == 1)
            {
                Value value2 = pop();
                if(value2.getSize() == 1)
                {
                    push(value2);
                    push(value1);
                    push(interpreter.copyOperation(insn, value2));
                    push(interpreter.copyOperation(insn, value1));
                } else
                {
                    throw new AnalyzerException(insn, "Illegal use of DUP2");
                }
            } else
            {
                push(value1);
                push(interpreter.copyOperation(insn, value1));
            }
            break;
        }

        case 93: // ']'
        {
            Value value1 = pop();
            if(value1.getSize() == 1)
            {
                Value value2 = pop();
                if(value2.getSize() == 1)
                {
                    Value value3 = pop();
                    if(value3.getSize() == 1)
                    {
                        push(interpreter.copyOperation(insn, value2));
                        push(interpreter.copyOperation(insn, value1));
                        push(value3);
                        push(value2);
                        push(value1);
                        break;
                    }
                }
            } else
            {
                Value value2 = pop();
                if(value2.getSize() == 1)
                {
                    push(interpreter.copyOperation(insn, value1));
                    push(value2);
                    push(value1);
                    break;
                }
            }
            throw new AnalyzerException(insn, "Illegal use of DUP2_X1");
        }

        case 94: // '^'
        {
            Value value1 = pop();
            if(value1.getSize() == 1)
            {
                Value value2 = pop();
                if(value2.getSize() == 1)
                {
                    Value value3 = pop();
                    if(value3.getSize() == 1)
                    {
                        Value value4 = pop();
                        if(value4.getSize() == 1)
                        {
                            push(interpreter.copyOperation(insn, value2));
                            push(interpreter.copyOperation(insn, value1));
                            push(value4);
                            push(value3);
                            push(value2);
                            push(value1);
                            break;
                        }
                    } else
                    {
                        push(interpreter.copyOperation(insn, value2));
                        push(interpreter.copyOperation(insn, value1));
                        push(value3);
                        push(value2);
                        push(value1);
                        break;
                    }
                }
            } else
            if(executeDupX2(insn, value1, interpreter))
                break;
            throw new AnalyzerException(insn, "Illegal use of DUP2_X2");
        }

        case 95: // '_'
        {
            Value value2 = pop();
            Value value1 = pop();
            if(value1.getSize() != 1 || value2.getSize() != 1)
                throw new AnalyzerException(insn, "Illegal use of SWAP");
            push(interpreter.copyOperation(insn, value2));
            push(interpreter.copyOperation(insn, value1));
            break;
        }

        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        case 120: // 'x'
        case 121: // 'y'
        case 122: // 'z'
        case 123: // '{'
        case 124: // '|'
        case 125: // '}'
        case 126: // '~'
        case 127: // '\177'
        case 128: 
        case 129: 
        case 130: 
        case 131: 
        case 148: 
        case 149: 
        case 150: 
        case 151: 
        case 152: 
        {
            Value value2 = pop();
            Value value1 = pop();
            push(interpreter.binaryOperation(insn, value1, value2));
            break;
        }

        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        {
            push(interpreter.unaryOperation(insn, pop()));
            break;
        }

        case 132: 
        {
            int varIndex = ((IincInsnNode)insn).var;
            setLocal(varIndex, interpreter.unaryOperation(insn, getLocal(varIndex)));
            break;
        }

        case 133: 
        case 134: 
        case 135: 
        case 136: 
        case 137: 
        case 138: 
        case 139: 
        case 140: 
        case 141: 
        case 142: 
        case 143: 
        case 144: 
        case 145: 
        case 146: 
        case 147: 
        {
            push(interpreter.unaryOperation(insn, pop()));
            break;
        }

        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 181: 
        {
            Value value2 = pop();
            Value value1 = pop();
            interpreter.binaryOperation(insn, value1, value2);
            break;
        }

        case 168: 
        {
            push(interpreter.newOperation(insn));
            break;
        }

        case 170: 
        case 171: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        {
            Value value1 = pop();
            interpreter.unaryOperation(insn, value1);
            interpreter.returnOperation(insn, value1, returnValue);
            break;
        }

        case 177: 
        {
            if(returnValue != null)
                throw new AnalyzerException(insn, "Incompatible return type");
            break;
        }

        case 178: 
        {
            push(interpreter.newOperation(insn));
            break;
        }

        case 179: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

        case 180: 
        {
            push(interpreter.unaryOperation(insn, pop()));
            break;
        }

        case 182: 
        case 183: 
        case 184: 
        case 185: 
        {
            executeInvokeInsn(insn, ((MethodInsnNode)insn).desc, interpreter);
            break;
        }

        case 186: 
        {
            executeInvokeInsn(insn, ((InvokeDynamicInsnNode)insn).desc, interpreter);
            break;
        }

        case 187: 
        {
            push(interpreter.newOperation(insn));
            break;
        }

        case 188: 
        case 189: 
        case 190: 
        {
            push(interpreter.unaryOperation(insn, pop()));
            break;
        }

        case 191: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

        case 192: 
        case 193: 
        {
            push(interpreter.unaryOperation(insn, pop()));
            break;
        }

        case 194: 
        case 195: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

        case 197: 
        {
            List valueList = new ArrayList();
            for(int i = ((MultiANewArrayInsnNode)insn).dims; i > 0; i--)
                valueList.add(0, pop());

            push(interpreter.naryOperation(insn, valueList));
            break;
        }

        case 198: 
        case 199: 
        {
            interpreter.unaryOperation(insn, pop());
            break;
        }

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
        case 196: 
        default:
        {
            throw new AnalyzerException(insn, (new StringBuilder()).append("Illegal opcode ").append(insn.getOpcode()).toString());
        }
        }
    }

    private boolean executeDupX2(AbstractInsnNode insn, Value value1, Interpreter interpreter)
        throws AnalyzerException
    {
        Value value2 = pop();
        if(value2.getSize() == 1)
        {
            Value value3 = pop();
            if(value3.getSize() == 1)
            {
                push(interpreter.copyOperation(insn, value1));
                push(value3);
                push(value2);
                push(value1);
                return true;
            } else
            {
                return false;
            }
        } else
        {
            push(interpreter.copyOperation(insn, value1));
            push(value2);
            push(value1);
            return true;
        }
    }

    private void executeInvokeInsn(AbstractInsnNode insn, String methodDescriptor, Interpreter interpreter)
        throws AnalyzerException
    {
        ArrayList valueList = new ArrayList();
        for(int i = Type.getArgumentTypes(methodDescriptor).length; i > 0; i--)
            valueList.add(0, pop());

        if(insn.getOpcode() != 184 && insn.getOpcode() != 186)
            valueList.add(0, pop());
        if(Type.getReturnType(methodDescriptor) == Type.VOID_TYPE)
            interpreter.naryOperation(insn, valueList);
        else
            push(interpreter.naryOperation(insn, valueList));
    }

    public boolean merge(Frame frame, Interpreter interpreter)
        throws AnalyzerException
    {
        if(numStack != frame.numStack)
            throw new AnalyzerException(null, "Incompatible stack heights");
        boolean changed = false;
        for(int i = 0; i < numLocals + numStack; i++)
        {
            Value v = interpreter.merge(values[i], frame.values[i]);
            if(!v.equals(values[i]))
            {
                values[i] = v;
                changed = true;
            }
        }

        return changed;
    }

    public boolean merge(Frame frame, boolean localsUsed[])
    {
        boolean changed = false;
        for(int i = 0; i < numLocals; i++)
            if(!localsUsed[i] && !values[i].equals(frame.values[i]))
            {
                values[i] = frame.values[i];
                changed = true;
            }

        return changed;
    }

    public String toString()
    {
        StringBuilder stringBuilder = new StringBuilder();
        for(int i = 0; i < getLocals(); i++)
            stringBuilder.append(getLocal(i));

        stringBuilder.append(' ');
        for(int i = 0; i < getStackSize(); i++)
            stringBuilder.append(getStack(i).toString());

        return stringBuilder.toString();
    }

    private static final int MAX_STACK_SIZE = 0x10000;
    private Value returnValue;
    private Value values[];
    private int numLocals;
    private int numStack;
    private int maxStack;
}
