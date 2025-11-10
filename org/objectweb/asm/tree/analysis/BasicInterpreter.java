// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicInterpreter.java

package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Interpreter, BasicValue, AnalyzerException, Value

public class BasicInterpreter extends Interpreter
    implements Opcodes
{

    public BasicInterpreter()
    {
        super(0x90000);
        if(getClass() != org/objectweb/asm/tree/analysis/BasicInterpreter)
            throw new IllegalStateException();
        else
            return;
    }

    protected BasicInterpreter(int api)
    {
        super(api);
    }

    public BasicValue newValue(Type type)
    {
        if(type == null)
            return BasicValue.UNINITIALIZED_VALUE;
        switch(type.getSort())
        {
        case 0: // '\0'
            return null;

        case 1: // '\001'
        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
            return BasicValue.INT_VALUE;

        case 6: // '\006'
            return BasicValue.FLOAT_VALUE;

        case 7: // '\007'
            return BasicValue.LONG_VALUE;

        case 8: // '\b'
            return BasicValue.DOUBLE_VALUE;

        case 9: // '\t'
        case 10: // '\n'
            return BasicValue.REFERENCE_VALUE;
        }
        throw new AssertionError();
    }

    public BasicValue newOperation(AbstractInsnNode insn)
        throws AnalyzerException
    {
        switch(insn.getOpcode())
        {
        case 1: // '\001'
            return newValue(NULL_TYPE);

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return BasicValue.INT_VALUE;

        case 9: // '\t'
        case 10: // '\n'
            return BasicValue.LONG_VALUE;

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
            return BasicValue.FLOAT_VALUE;

        case 14: // '\016'
        case 15: // '\017'
            return BasicValue.DOUBLE_VALUE;

        case 16: // '\020'
        case 17: // '\021'
            return BasicValue.INT_VALUE;

        case 18: // '\022'
            Object value = ((LdcInsnNode)insn).cst;
            if(value instanceof Integer)
                return BasicValue.INT_VALUE;
            if(value instanceof Float)
                return BasicValue.FLOAT_VALUE;
            if(value instanceof Long)
                return BasicValue.LONG_VALUE;
            if(value instanceof Double)
                return BasicValue.DOUBLE_VALUE;
            if(value instanceof String)
                return newValue(Type.getObjectType("java/lang/String"));
            if(value instanceof Type)
            {
                int sort = ((Type)value).getSort();
                if(sort == 10 || sort == 9)
                    return newValue(Type.getObjectType("java/lang/Class"));
                if(sort == 11)
                    return newValue(Type.getObjectType("java/lang/invoke/MethodType"));
                else
                    throw new AnalyzerException(insn, (new StringBuilder()).append("Illegal LDC value ").append(value).toString());
            }
            if(value instanceof Handle)
                return newValue(Type.getObjectType("java/lang/invoke/MethodHandle"));
            if(value instanceof ConstantDynamic)
                return newValue(Type.getType(((ConstantDynamic)value).getDescriptor()));
            else
                throw new AnalyzerException(insn, (new StringBuilder()).append("Illegal LDC value ").append(value).toString());

        case 168: 
            return BasicValue.RETURNADDRESS_VALUE;

        case 178: 
            return newValue(Type.getType(((FieldInsnNode)insn).desc));

        case 187: 
            return newValue(Type.getObjectType(((TypeInsnNode)insn).desc));
        }
        throw new AssertionError();
    }

    public BasicValue copyOperation(AbstractInsnNode insn, BasicValue value)
        throws AnalyzerException
    {
        return value;
    }

    public BasicValue unaryOperation(AbstractInsnNode insn, BasicValue value)
        throws AnalyzerException
    {
        switch(insn.getOpcode())
        {
        case 116: // 't'
        case 132: 
        case 136: 
        case 139: 
        case 142: 
        case 145: 
        case 146: 
        case 147: 
            return BasicValue.INT_VALUE;

        case 118: // 'v'
        case 134: 
        case 137: 
        case 144: 
            return BasicValue.FLOAT_VALUE;

        case 117: // 'u'
        case 133: 
        case 140: 
        case 143: 
            return BasicValue.LONG_VALUE;

        case 119: // 'w'
        case 135: 
        case 138: 
        case 141: 
            return BasicValue.DOUBLE_VALUE;

        case 153: 
        case 154: 
        case 155: 
        case 156: 
        case 157: 
        case 158: 
        case 170: 
        case 171: 
        case 172: 
        case 173: 
        case 174: 
        case 175: 
        case 176: 
        case 179: 
            return null;

        case 180: 
            return newValue(Type.getType(((FieldInsnNode)insn).desc));

        case 188: 
            switch(((IntInsnNode)insn).operand)
            {
            case 4: // '\004'
                return newValue(Type.getType("[Z"));

            case 5: // '\005'
                return newValue(Type.getType("[C"));

            case 8: // '\b'
                return newValue(Type.getType("[B"));

            case 9: // '\t'
                return newValue(Type.getType("[S"));

            case 10: // '\n'
                return newValue(Type.getType("[I"));

            case 6: // '\006'
                return newValue(Type.getType("[F"));

            case 7: // '\007'
                return newValue(Type.getType("[D"));

            case 11: // '\013'
                return newValue(Type.getType("[J"));
            }
            throw new AnalyzerException(insn, "Invalid array type");

        case 189: 
            return newValue(Type.getType((new StringBuilder()).append("[").append(Type.getObjectType(((TypeInsnNode)insn).desc)).toString()));

        case 190: 
            return BasicValue.INT_VALUE;

        case 191: 
            return null;

        case 192: 
            return newValue(Type.getObjectType(((TypeInsnNode)insn).desc));

        case 193: 
            return BasicValue.INT_VALUE;

        case 194: 
        case 195: 
        case 198: 
        case 199: 
            return null;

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
    }

    public BasicValue binaryOperation(AbstractInsnNode insn, BasicValue value1, BasicValue value2)
        throws AnalyzerException
    {
        switch(insn.getOpcode())
        {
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
            return BasicValue.INT_VALUE;

        case 48: // '0'
        case 98: // 'b'
        case 102: // 'f'
        case 106: // 'j'
        case 110: // 'n'
        case 114: // 'r'
            return BasicValue.FLOAT_VALUE;

        case 47: // '/'
        case 97: // 'a'
        case 101: // 'e'
        case 105: // 'i'
        case 109: // 'm'
        case 113: // 'q'
        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
        case 127: // '\177'
        case 129: 
        case 131: 
            return BasicValue.LONG_VALUE;

        case 49: // '1'
        case 99: // 'c'
        case 103: // 'g'
        case 107: // 'k'
        case 111: // 'o'
        case 115: // 's'
            return BasicValue.DOUBLE_VALUE;

        case 50: // '2'
            return BasicValue.REFERENCE_VALUE;

        case 148: 
        case 149: 
        case 150: 
        case 151: 
        case 152: 
            return BasicValue.INT_VALUE;

        case 159: 
        case 160: 
        case 161: 
        case 162: 
        case 163: 
        case 164: 
        case 165: 
        case 166: 
        case 181: 
            return null;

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
    }

    public BasicValue ternaryOperation(AbstractInsnNode insn, BasicValue value1, BasicValue value2, BasicValue basicvalue)
        throws AnalyzerException
    {
        return null;
    }

    public BasicValue naryOperation(AbstractInsnNode insn, List values)
        throws AnalyzerException
    {
        int opcode = insn.getOpcode();
        if(opcode == 197)
            return newValue(Type.getType(((MultiANewArrayInsnNode)insn).desc));
        if(opcode == 186)
            return newValue(Type.getReturnType(((InvokeDynamicInsnNode)insn).desc));
        else
            return newValue(Type.getReturnType(((MethodInsnNode)insn).desc));
    }

    public void returnOperation(AbstractInsnNode abstractinsnnode, BasicValue basicvalue, BasicValue basicvalue1)
        throws AnalyzerException
    {
    }

    public BasicValue merge(BasicValue value1, BasicValue value2)
    {
        if(!value1.equals(value2))
            return BasicValue.UNINITIALIZED_VALUE;
        else
            return value1;
    }

    public volatile Value merge(Value value, Value value1)
    {
        return merge((BasicValue)value, (BasicValue)value1);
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

    public volatile Value newOperation(AbstractInsnNode abstractinsnnode)
        throws AnalyzerException
    {
        return newOperation(abstractinsnnode);
    }

    public volatile Value newValue(Type type)
    {
        return newValue(type);
    }

    public static final Type NULL_TYPE = Type.getObjectType("null");

}
