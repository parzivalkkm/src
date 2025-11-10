// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicVerifier.java

package org.objectweb.asm.tree.analysis;

import java.util.Iterator;
import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            BasicInterpreter, AnalyzerException, BasicValue, Value

public class BasicVerifier extends BasicInterpreter
{

    public BasicVerifier()
    {
        super(0x90000);
        if(getClass() != org/objectweb/asm/tree/analysis/BasicVerifier)
            throw new IllegalStateException();
        else
            return;
    }

    protected BasicVerifier(int api)
    {
        super(api);
    }

    public BasicValue copyOperation(AbstractInsnNode insn, BasicValue value)
        throws AnalyzerException
    {
        Value expected;
        switch(insn.getOpcode())
        {
        case 21: // '\025'
        case 54: // '6'
            expected = BasicValue.INT_VALUE;
            break;

        case 23: // '\027'
        case 56: // '8'
            expected = BasicValue.FLOAT_VALUE;
            break;

        case 22: // '\026'
        case 55: // '7'
            expected = BasicValue.LONG_VALUE;
            break;

        case 24: // '\030'
        case 57: // '9'
            expected = BasicValue.DOUBLE_VALUE;
            break;

        case 25: // '\031'
            if(!value.isReference())
                throw new AnalyzerException(insn, null, "an object reference", value);
            else
                return value;

        case 58: // ':'
            if(!value.isReference() && !BasicValue.RETURNADDRESS_VALUE.equals(value))
                throw new AnalyzerException(insn, null, "an object reference or a return address", value);
            else
                return value;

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
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        default:
            return value;
        }
        if(!expected.equals(value))
            throw new AnalyzerException(insn, null, expected, value);
        else
            return value;
    }

    public BasicValue unaryOperation(AbstractInsnNode insn, BasicValue value)
        throws AnalyzerException
    {
        BasicValue expected;
        switch(insn.getOpcode())
        {
        case 116: // 't'
        case 132: 
        case 133: 
        case 134: 
        case 135: 
        case 145: 
        case 146: 
        case 147: 
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 170: 
        case 171: 
        case 172: 
        case 188: 
        case 189: 
            expected = BasicValue.INT_VALUE;
            break;

        case 118: // 'v'
        case 139: 
        case 140: 
        case 141: 
        case 174: 
            expected = BasicValue.FLOAT_VALUE;
            break;

        case 117: // 'u'
        case 136: 
        case 137: 
        case 138: 
        case 173: 
            expected = BasicValue.LONG_VALUE;
            break;

        case 119: // 'w'
        case 142: 
        case 143: 
        case 144: 
        case 175: 
            expected = BasicValue.DOUBLE_VALUE;
            break;

        case 180: 
            expected = newValue(Type.getObjectType(((FieldInsnNode)insn).owner));
            break;

        case 190: 
            if(!isArrayValue(value))
                throw new AnalyzerException(insn, null, "an array reference", value);
            else
                return super.unaryOperation(insn, value);

        case 176: 
        case 191: 
        case 192: 
        case 193: 
        case 194: 
        case 195: 
        case 198: 
        case 199: 
            if(!value.isReference())
                throw new AnalyzerException(insn, null, "an object reference", value);
            else
                return super.unaryOperation(insn, value);

        case 179: 
            expected = newValue(Type.getType(((FieldInsnNode)insn).desc));
            break;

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
        case 177: 
        case 178: 
        case 181: 
        case 182: 
        case 183: 
        case 184: 
        case 185: 
        case 186: 
        case 187: 
        case 196: 
        case 197: 
        default:
            throw new AssertionError();
        }
        if(!isSubTypeOf(value, expected))
            throw new AnalyzerException(insn, null, expected, value);
        else
            return super.unaryOperation(insn, value);
    }

    public BasicValue binaryOperation(AbstractInsnNode insn, BasicValue value1, BasicValue value2)
        throws AnalyzerException
    {
        BasicValue expected1;
        BasicValue expected2;
        switch(insn.getOpcode())
        {
        case 46: // '.'
            expected1 = newValue(Type.getType("[I"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 51: // '3'
            if(isSubTypeOf(value1, newValue(Type.getType("[Z"))))
                expected1 = newValue(Type.getType("[Z"));
            else
                expected1 = newValue(Type.getType("[B"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 52: // '4'
            expected1 = newValue(Type.getType("[C"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 53: // '5'
            expected1 = newValue(Type.getType("[S"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 47: // '/'
            expected1 = newValue(Type.getType("[J"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 48: // '0'
            expected1 = newValue(Type.getType("[F"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 49: // '1'
            expected1 = newValue(Type.getType("[D"));
            expected2 = BasicValue.INT_VALUE;
            break;

        case 50: // '2'
            expected1 = newValue(Type.getType("[Ljava/lang/Object;"));
            expected2 = BasicValue.INT_VALUE;
            break;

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
        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
            expected1 = BasicValue.INT_VALUE;
            expected2 = BasicValue.INT_VALUE;
            break;

        case 98: // 'b'
        case 102: // 'f'
        case 106: // 'j'
        case 110: // 'n'
        case 114: // 'r'
        case 149: 
        case 150: 
            expected1 = BasicValue.FLOAT_VALUE;
            expected2 = BasicValue.FLOAT_VALUE;
            break;

        case 97: // 'a'
        case 101: // 'e'
        case 105: // 'i'
        case 109: // 'm'
        case 113: // 'q'
        case 127: // '\177'
        case 129: 
        case 131: 
        case 148: 
            expected1 = BasicValue.LONG_VALUE;
            expected2 = BasicValue.LONG_VALUE;
            break;

        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
            expected1 = BasicValue.LONG_VALUE;
            expected2 = BasicValue.INT_VALUE;
            break;

        case 99: // 'c'
        case 103: // 'g'
        case 107: // 'k'
        case 111: // 'o'
        case 115: // 's'
        case 151: 
        case 152: 
            expected1 = BasicValue.DOUBLE_VALUE;
            expected2 = BasicValue.DOUBLE_VALUE;
            break;

        case 165: 
        case 166: 
            expected1 = BasicValue.REFERENCE_VALUE;
            expected2 = BasicValue.REFERENCE_VALUE;
            break;

        case 181: 
            FieldInsnNode fieldInsn = (FieldInsnNode)insn;
            expected1 = newValue(Type.getObjectType(fieldInsn.owner));
            expected2 = newValue(Type.getType(fieldInsn.desc));
            break;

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
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 132: 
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
        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 167: 
        case 168: 
        case 169: 
        case 170: 
        case 171: 
        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        case 177: 
        case 178: 
        case 179: 
        case 180: 
        default:
            throw new AssertionError();
        }
        if(!isSubTypeOf(value1, expected1))
            throw new AnalyzerException(insn, "First argument", expected1, value1);
        if(!isSubTypeOf(value2, expected2))
            throw new AnalyzerException(insn, "Second argument", expected2, value2);
        if(insn.getOpcode() == 50)
            return getElementValue(value1);
        else
            return super.binaryOperation(insn, value1, value2);
    }

    public BasicValue ternaryOperation(AbstractInsnNode insn, BasicValue value1, BasicValue value2, BasicValue value3)
        throws AnalyzerException
    {
        BasicValue expected1;
        BasicValue expected3;
        switch(insn.getOpcode())
        {
        case 79: // 'O'
            expected1 = newValue(Type.getType("[I"));
            expected3 = BasicValue.INT_VALUE;
            break;

        case 84: // 'T'
            if(isSubTypeOf(value1, newValue(Type.getType("[Z"))))
                expected1 = newValue(Type.getType("[Z"));
            else
                expected1 = newValue(Type.getType("[B"));
            expected3 = BasicValue.INT_VALUE;
            break;

        case 85: // 'U'
            expected1 = newValue(Type.getType("[C"));
            expected3 = BasicValue.INT_VALUE;
            break;

        case 86: // 'V'
            expected1 = newValue(Type.getType("[S"));
            expected3 = BasicValue.INT_VALUE;
            break;

        case 80: // 'P'
            expected1 = newValue(Type.getType("[J"));
            expected3 = BasicValue.LONG_VALUE;
            break;

        case 81: // 'Q'
            expected1 = newValue(Type.getType("[F"));
            expected3 = BasicValue.FLOAT_VALUE;
            break;

        case 82: // 'R'
            expected1 = newValue(Type.getType("[D"));
            expected3 = BasicValue.DOUBLE_VALUE;
            break;

        case 83: // 'S'
            expected1 = value1;
            expected3 = BasicValue.REFERENCE_VALUE;
            break;

        default:
            throw new AssertionError();
        }
        if(!isSubTypeOf(value1, expected1))
            throw new AnalyzerException(insn, "First argument", (new StringBuilder()).append("a ").append(expected1).append(" array reference").toString(), value1);
        if(!BasicValue.INT_VALUE.equals(value2))
            throw new AnalyzerException(insn, "Second argument", BasicValue.INT_VALUE, value2);
        if(!isSubTypeOf(value3, expected3))
            throw new AnalyzerException(insn, "Third argument", expected3, value3);
        else
            return null;
    }

    public BasicValue naryOperation(AbstractInsnNode insn, List values)
        throws AnalyzerException
    {
label0:
        {
            int opcode = insn.getOpcode();
            if(opcode == 197)
            {
                Iterator iterator = values.iterator();
                BasicValue value;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    value = (BasicValue)iterator.next();
                } while(BasicValue.INT_VALUE.equals(value));
                throw new AnalyzerException(insn, null, BasicValue.INT_VALUE, value);
            }
            int i = 0;
            int j = 0;
            if(opcode != 184 && opcode != 186)
            {
                Type owner = Type.getObjectType(((MethodInsnNode)insn).owner);
                if(!isSubTypeOf((BasicValue)values.get(i++), newValue(owner)))
                    throw new AnalyzerException(insn, "Method owner", newValue(owner), (Value)values.get(0));
            }
            String methodDescriptor = opcode != 186 ? ((MethodInsnNode)insn).desc : ((InvokeDynamicInsnNode)insn).desc;
            Type args[] = Type.getArgumentTypes(methodDescriptor);
            BasicValue expected;
            BasicValue actual;
            do
            {
                if(i >= values.size())
                    break label0;
                expected = newValue(args[j++]);
                actual = (BasicValue)values.get(i++);
            } while(isSubTypeOf(actual, expected));
            throw new AnalyzerException(insn, (new StringBuilder()).append("Argument ").append(j).toString(), expected, actual);
        }
        return super.naryOperation(insn, values);
    }

    public void returnOperation(AbstractInsnNode insn, BasicValue value, BasicValue expected)
        throws AnalyzerException
    {
        if(!isSubTypeOf(value, expected))
            throw new AnalyzerException(insn, "Incompatible return type", expected, value);
        else
            return;
    }

    protected boolean isArrayValue(BasicValue value)
    {
        return value.isReference();
    }

    protected BasicValue getElementValue(BasicValue objectArrayValue)
        throws AnalyzerException
    {
        return BasicValue.REFERENCE_VALUE;
    }

    protected boolean isSubTypeOf(BasicValue value, BasicValue expected)
    {
        return value.equals(expected);
    }

    public volatile void returnOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException
    {
        returnOperation(abstractinsnnode, (BasicValue)value, (BasicValue)value1);
    }

    public volatile Value naryOperation(AbstractInsnNode abstractinsnnode, List list)
        throws AnalyzerException
    {
        return naryOperation(abstractinsnnode, list);
    }

    public volatile Value ternaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1, Value value2)
        throws AnalyzerException
    {
        return ternaryOperation(abstractinsnnode, (BasicValue)value, (BasicValue)value1, (BasicValue)value2);
    }

    public volatile Value binaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException
    {
        return binaryOperation(abstractinsnnode, (BasicValue)value, (BasicValue)value1);
    }

    public volatile Value unaryOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException
    {
        return unaryOperation(abstractinsnnode, (BasicValue)value);
    }

    public volatile Value copyOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException
    {
        return copyOperation(abstractinsnnode, (BasicValue)value);
    }
}
