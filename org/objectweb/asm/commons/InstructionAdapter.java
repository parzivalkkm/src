// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionAdapter.java

package org.objectweb.asm.commons;

import org.objectweb.asm.*;

public class InstructionAdapter extends MethodVisitor
{

    public InstructionAdapter(MethodVisitor methodVisitor)
    {
        this(0x90000, methodVisitor);
        if(getClass() != org/objectweb/asm/commons/InstructionAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected InstructionAdapter(int api, MethodVisitor methodVisitor)
    {
        super(api, methodVisitor);
    }

    public void visitInsn(int opcode)
    {
        switch(opcode)
        {
        case 0: // '\0'
            nop();
            break;

        case 1: // '\001'
            aconst(null);
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            iconst(opcode - 3);
            break;

        case 9: // '\t'
        case 10: // '\n'
            lconst(opcode - 9);
            break;

        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
            fconst(opcode - 11);
            break;

        case 14: // '\016'
        case 15: // '\017'
            dconst(opcode - 14);
            break;

        case 46: // '.'
            aload(Type.INT_TYPE);
            break;

        case 47: // '/'
            aload(Type.LONG_TYPE);
            break;

        case 48: // '0'
            aload(Type.FLOAT_TYPE);
            break;

        case 49: // '1'
            aload(Type.DOUBLE_TYPE);
            break;

        case 50: // '2'
            aload(OBJECT_TYPE);
            break;

        case 51: // '3'
            aload(Type.BYTE_TYPE);
            break;

        case 52: // '4'
            aload(Type.CHAR_TYPE);
            break;

        case 53: // '5'
            aload(Type.SHORT_TYPE);
            break;

        case 79: // 'O'
            astore(Type.INT_TYPE);
            break;

        case 80: // 'P'
            astore(Type.LONG_TYPE);
            break;

        case 81: // 'Q'
            astore(Type.FLOAT_TYPE);
            break;

        case 82: // 'R'
            astore(Type.DOUBLE_TYPE);
            break;

        case 83: // 'S'
            astore(OBJECT_TYPE);
            break;

        case 84: // 'T'
            astore(Type.BYTE_TYPE);
            break;

        case 85: // 'U'
            astore(Type.CHAR_TYPE);
            break;

        case 86: // 'V'
            astore(Type.SHORT_TYPE);
            break;

        case 87: // 'W'
            pop();
            break;

        case 88: // 'X'
            pop2();
            break;

        case 89: // 'Y'
            dup();
            break;

        case 90: // 'Z'
            dupX1();
            break;

        case 91: // '['
            dupX2();
            break;

        case 92: // '\\'
            dup2();
            break;

        case 93: // ']'
            dup2X1();
            break;

        case 94: // '^'
            dup2X2();
            break;

        case 95: // '_'
            swap();
            break;

        case 96: // '`'
            add(Type.INT_TYPE);
            break;

        case 97: // 'a'
            add(Type.LONG_TYPE);
            break;

        case 98: // 'b'
            add(Type.FLOAT_TYPE);
            break;

        case 99: // 'c'
            add(Type.DOUBLE_TYPE);
            break;

        case 100: // 'd'
            sub(Type.INT_TYPE);
            break;

        case 101: // 'e'
            sub(Type.LONG_TYPE);
            break;

        case 102: // 'f'
            sub(Type.FLOAT_TYPE);
            break;

        case 103: // 'g'
            sub(Type.DOUBLE_TYPE);
            break;

        case 104: // 'h'
            mul(Type.INT_TYPE);
            break;

        case 105: // 'i'
            mul(Type.LONG_TYPE);
            break;

        case 106: // 'j'
            mul(Type.FLOAT_TYPE);
            break;

        case 107: // 'k'
            mul(Type.DOUBLE_TYPE);
            break;

        case 108: // 'l'
            div(Type.INT_TYPE);
            break;

        case 109: // 'm'
            div(Type.LONG_TYPE);
            break;

        case 110: // 'n'
            div(Type.FLOAT_TYPE);
            break;

        case 111: // 'o'
            div(Type.DOUBLE_TYPE);
            break;

        case 112: // 'p'
            rem(Type.INT_TYPE);
            break;

        case 113: // 'q'
            rem(Type.LONG_TYPE);
            break;

        case 114: // 'r'
            rem(Type.FLOAT_TYPE);
            break;

        case 115: // 's'
            rem(Type.DOUBLE_TYPE);
            break;

        case 116: // 't'
            neg(Type.INT_TYPE);
            break;

        case 117: // 'u'
            neg(Type.LONG_TYPE);
            break;

        case 118: // 'v'
            neg(Type.FLOAT_TYPE);
            break;

        case 119: // 'w'
            neg(Type.DOUBLE_TYPE);
            break;

        case 120: // 'x'
            shl(Type.INT_TYPE);
            break;

        case 121: // 'y'
            shl(Type.LONG_TYPE);
            break;

        case 122: // 'z'
            shr(Type.INT_TYPE);
            break;

        case 123: // '{'
            shr(Type.LONG_TYPE);
            break;

        case 124: // '|'
            ushr(Type.INT_TYPE);
            break;

        case 125: // '}'
            ushr(Type.LONG_TYPE);
            break;

        case 126: // '~'
            and(Type.INT_TYPE);
            break;

        case 127: // '\177'
            and(Type.LONG_TYPE);
            break;

        case 128: 
            or(Type.INT_TYPE);
            break;

        case 129: 
            or(Type.LONG_TYPE);
            break;

        case 130: 
            xor(Type.INT_TYPE);
            break;

        case 131: 
            xor(Type.LONG_TYPE);
            break;

        case 133: 
            cast(Type.INT_TYPE, Type.LONG_TYPE);
            break;

        case 134: 
            cast(Type.INT_TYPE, Type.FLOAT_TYPE);
            break;

        case 135: 
            cast(Type.INT_TYPE, Type.DOUBLE_TYPE);
            break;

        case 136: 
            cast(Type.LONG_TYPE, Type.INT_TYPE);
            break;

        case 137: 
            cast(Type.LONG_TYPE, Type.FLOAT_TYPE);
            break;

        case 138: 
            cast(Type.LONG_TYPE, Type.DOUBLE_TYPE);
            break;

        case 139: 
            cast(Type.FLOAT_TYPE, Type.INT_TYPE);
            break;

        case 140: 
            cast(Type.FLOAT_TYPE, Type.LONG_TYPE);
            break;

        case 141: 
            cast(Type.FLOAT_TYPE, Type.DOUBLE_TYPE);
            break;

        case 142: 
            cast(Type.DOUBLE_TYPE, Type.INT_TYPE);
            break;

        case 143: 
            cast(Type.DOUBLE_TYPE, Type.LONG_TYPE);
            break;

        case 144: 
            cast(Type.DOUBLE_TYPE, Type.FLOAT_TYPE);
            break;

        case 145: 
            cast(Type.INT_TYPE, Type.BYTE_TYPE);
            break;

        case 146: 
            cast(Type.INT_TYPE, Type.CHAR_TYPE);
            break;

        case 147: 
            cast(Type.INT_TYPE, Type.SHORT_TYPE);
            break;

        case 148: 
            lcmp();
            break;

        case 149: 
            cmpl(Type.FLOAT_TYPE);
            break;

        case 150: 
            cmpg(Type.FLOAT_TYPE);
            break;

        case 151: 
            cmpl(Type.DOUBLE_TYPE);
            break;

        case 152: 
            cmpg(Type.DOUBLE_TYPE);
            break;

        case 172: 
            areturn(Type.INT_TYPE);
            break;

        case 173: 
            areturn(Type.LONG_TYPE);
            break;

        case 174: 
            areturn(Type.FLOAT_TYPE);
            break;

        case 175: 
            areturn(Type.DOUBLE_TYPE);
            break;

        case 176: 
            areturn(OBJECT_TYPE);
            break;

        case 177: 
            areturn(Type.VOID_TYPE);
            break;

        case 190: 
            arraylength();
            break;

        case 191: 
            athrow();
            break;

        case 194: 
            monitorenter();
            break;

        case 195: 
            monitorexit();
            break;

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
            throw new IllegalArgumentException();
        }
    }

    public void visitIntInsn(int opcode, int operand)
    {
        switch(opcode)
        {
        case 16: // '\020'
            iconst(operand);
            break;

        case 17: // '\021'
            iconst(operand);
            break;

        case 188: 
            switch(operand)
            {
            case 4: // '\004'
                newarray(Type.BOOLEAN_TYPE);
                break;

            case 5: // '\005'
                newarray(Type.CHAR_TYPE);
                break;

            case 8: // '\b'
                newarray(Type.BYTE_TYPE);
                break;

            case 9: // '\t'
                newarray(Type.SHORT_TYPE);
                break;

            case 10: // '\n'
                newarray(Type.INT_TYPE);
                break;

            case 6: // '\006'
                newarray(Type.FLOAT_TYPE);
                break;

            case 11: // '\013'
                newarray(Type.LONG_TYPE);
                break;

            case 7: // '\007'
                newarray(Type.DOUBLE_TYPE);
                break;

            default:
                throw new IllegalArgumentException();
            }
            break;

        default:
            throw new IllegalArgumentException();
        }
    }

    public void visitVarInsn(int opcode, int varIndex)
    {
        switch(opcode)
        {
        case 21: // '\025'
            load(varIndex, Type.INT_TYPE);
            break;

        case 22: // '\026'
            load(varIndex, Type.LONG_TYPE);
            break;

        case 23: // '\027'
            load(varIndex, Type.FLOAT_TYPE);
            break;

        case 24: // '\030'
            load(varIndex, Type.DOUBLE_TYPE);
            break;

        case 25: // '\031'
            load(varIndex, OBJECT_TYPE);
            break;

        case 54: // '6'
            store(varIndex, Type.INT_TYPE);
            break;

        case 55: // '7'
            store(varIndex, Type.LONG_TYPE);
            break;

        case 56: // '8'
            store(varIndex, Type.FLOAT_TYPE);
            break;

        case 57: // '9'
            store(varIndex, Type.DOUBLE_TYPE);
            break;

        case 58: // ':'
            store(varIndex, OBJECT_TYPE);
            break;

        case 169: 
            ret(varIndex);
            break;

        default:
            throw new IllegalArgumentException();
        }
    }

    public void visitTypeInsn(int opcode, String type)
    {
        Type objectType = Type.getObjectType(type);
        switch(opcode)
        {
        case 187: 
            anew(objectType);
            break;

        case 189: 
            newarray(objectType);
            break;

        case 192: 
            checkcast(objectType);
            break;

        case 193: 
            instanceOf(objectType);
            break;

        case 188: 
        case 190: 
        case 191: 
        default:
            throw new IllegalArgumentException();
        }
    }

    public void visitFieldInsn(int opcode, String owner, String name, String descriptor)
    {
        switch(opcode)
        {
        case 178: 
            getstatic(owner, name, descriptor);
            break;

        case 179: 
            putstatic(owner, name, descriptor);
            break;

        case 180: 
            getfield(owner, name, descriptor);
            break;

        case 181: 
            putfield(owner, name, descriptor);
            break;

        default:
            throw new IllegalArgumentException();
        }
    }

    public void visitMethodInsn(int opcodeAndSource, String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000 && (opcodeAndSource & 0x100) == 0)
        {
            super.visitMethodInsn(opcodeAndSource, owner, name, descriptor, isInterface);
            return;
        }
        int opcode = opcodeAndSource & 0xfffffeff;
        switch(opcode)
        {
        case 183: 
            invokespecial(owner, name, descriptor, isInterface);
            break;

        case 182: 
            invokevirtual(owner, name, descriptor, isInterface);
            break;

        case 184: 
            invokestatic(owner, name, descriptor, isInterface);
            break;

        case 185: 
            invokeinterface(owner, name, descriptor);
            break;

        default:
            throw new IllegalArgumentException();
        }
    }

    public transient void visitInvokeDynamicInsn(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        invokedynamic(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }

    public void visitJumpInsn(int opcode, Label label)
    {
        switch(opcode)
        {
        case 153: 
            ifeq(label);
            break;

        case 154: 
            ifne(label);
            break;

        case 155: 
            iflt(label);
            break;

        case 156: 
            ifge(label);
            break;

        case 157: 
            ifgt(label);
            break;

        case 158: 
            ifle(label);
            break;

        case 159: 
            ificmpeq(label);
            break;

        case 160: 
            ificmpne(label);
            break;

        case 161: 
            ificmplt(label);
            break;

        case 162: 
            ificmpge(label);
            break;

        case 163: 
            ificmpgt(label);
            break;

        case 164: 
            ificmple(label);
            break;

        case 165: 
            ifacmpeq(label);
            break;

        case 166: 
            ifacmpne(label);
            break;

        case 167: 
            goTo(label);
            break;

        case 168: 
            jsr(label);
            break;

        case 198: 
            ifnull(label);
            break;

        case 199: 
            ifnonnull(label);
            break;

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
        case 181: 
        case 182: 
        case 183: 
        case 184: 
        case 185: 
        case 186: 
        case 187: 
        case 188: 
        case 189: 
        case 190: 
        case 191: 
        case 192: 
        case 193: 
        case 194: 
        case 195: 
        case 196: 
        case 197: 
        default:
            throw new IllegalArgumentException();
        }
    }

    public void visitLabel(Label label)
    {
        mark(label);
    }

    public void visitLdcInsn(Object value)
    {
        if(api < 0x50000 && ((value instanceof Handle) || (value instanceof Type) && ((Type)value).getSort() == 11))
            throw new UnsupportedOperationException("This feature requires ASM5");
        if(api < 0x70000 && (value instanceof ConstantDynamic))
            throw new UnsupportedOperationException("This feature requires ASM7");
        if(value instanceof Integer)
            iconst(((Integer)value).intValue());
        else
        if(value instanceof Byte)
            iconst(((Byte)value).intValue());
        else
        if(value instanceof Character)
            iconst(((Character)value).charValue());
        else
        if(value instanceof Short)
            iconst(((Short)value).intValue());
        else
        if(value instanceof Boolean)
            iconst(((Boolean)value).booleanValue() ? 1 : 0);
        else
        if(value instanceof Float)
            fconst(((Float)value).floatValue());
        else
        if(value instanceof Long)
            lconst(((Long)value).longValue());
        else
        if(value instanceof Double)
            dconst(((Double)value).doubleValue());
        else
        if(value instanceof String)
            aconst(value);
        else
        if(value instanceof Type)
            tconst((Type)value);
        else
        if(value instanceof Handle)
            hconst((Handle)value);
        else
        if(value instanceof ConstantDynamic)
            cconst((ConstantDynamic)value);
        else
            throw new IllegalArgumentException();
    }

    public void visitIincInsn(int varIndex, int increment)
    {
        iinc(varIndex, increment);
    }

    public transient void visitTableSwitchInsn(int min, int max, Label dflt, Label labels[])
    {
        tableswitch(min, max, dflt, labels);
    }

    public void visitLookupSwitchInsn(Label dflt, int keys[], Label labels[])
    {
        lookupswitch(dflt, keys, labels);
    }

    public void visitMultiANewArrayInsn(String descriptor, int numDimensions)
    {
        multianewarray(descriptor, numDimensions);
    }

    public void nop()
    {
        mv.visitInsn(0);
    }

    public void aconst(Object value)
    {
        if(value == null)
            mv.visitInsn(1);
        else
            mv.visitLdcInsn(value);
    }

    public void iconst(int intValue)
    {
        if(intValue >= -1 && intValue <= 5)
            mv.visitInsn(3 + intValue);
        else
        if(intValue >= -128 && intValue <= 127)
            mv.visitIntInsn(16, intValue);
        else
        if(intValue >= -32768 && intValue <= 32767)
            mv.visitIntInsn(17, intValue);
        else
            mv.visitLdcInsn(Integer.valueOf(intValue));
    }

    public void lconst(long longValue)
    {
        if(longValue == 0L || longValue == 1L)
            mv.visitInsn(9 + (int)longValue);
        else
            mv.visitLdcInsn(Long.valueOf(longValue));
    }

    public void fconst(float floatValue)
    {
        int bits = Float.floatToIntBits(floatValue);
        if((long)bits == 0L || bits == 0x3f800000 || bits == 0x40000000)
            mv.visitInsn(11 + (int)floatValue);
        else
            mv.visitLdcInsn(Float.valueOf(floatValue));
    }

    public void dconst(double doubleValue)
    {
        long bits = Double.doubleToLongBits(doubleValue);
        if(bits == 0L || bits == 0x3ff0000000000000L)
            mv.visitInsn(14 + (int)doubleValue);
        else
            mv.visitLdcInsn(Double.valueOf(doubleValue));
    }

    public void tconst(Type type)
    {
        mv.visitLdcInsn(type);
    }

    public void hconst(Handle handle)
    {
        mv.visitLdcInsn(handle);
    }

    public void cconst(ConstantDynamic constantDynamic)
    {
        mv.visitLdcInsn(constantDynamic);
    }

    public void load(int varIndex, Type type)
    {
        mv.visitVarInsn(type.getOpcode(21), varIndex);
    }

    public void aload(Type type)
    {
        mv.visitInsn(type.getOpcode(46));
    }

    public void store(int varIndex, Type type)
    {
        mv.visitVarInsn(type.getOpcode(54), varIndex);
    }

    public void astore(Type type)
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

    public void add(Type type)
    {
        mv.visitInsn(type.getOpcode(96));
    }

    public void sub(Type type)
    {
        mv.visitInsn(type.getOpcode(100));
    }

    public void mul(Type type)
    {
        mv.visitInsn(type.getOpcode(104));
    }

    public void div(Type type)
    {
        mv.visitInsn(type.getOpcode(108));
    }

    public void rem(Type type)
    {
        mv.visitInsn(type.getOpcode(112));
    }

    public void neg(Type type)
    {
        mv.visitInsn(type.getOpcode(116));
    }

    public void shl(Type type)
    {
        mv.visitInsn(type.getOpcode(120));
    }

    public void shr(Type type)
    {
        mv.visitInsn(type.getOpcode(122));
    }

    public void ushr(Type type)
    {
        mv.visitInsn(type.getOpcode(124));
    }

    public void and(Type type)
    {
        mv.visitInsn(type.getOpcode(126));
    }

    public void or(Type type)
    {
        mv.visitInsn(type.getOpcode(128));
    }

    public void xor(Type type)
    {
        mv.visitInsn(type.getOpcode(130));
    }

    public void iinc(int varIndex, int increment)
    {
        mv.visitIincInsn(varIndex, increment);
    }

    public void cast(Type from, Type to)
    {
        cast(mv, from, to);
    }

    static void cast(MethodVisitor methodVisitor, Type from, Type to)
    {
        if(from != to)
            if(from == Type.DOUBLE_TYPE)
            {
                if(to == Type.FLOAT_TYPE)
                    methodVisitor.visitInsn(144);
                else
                if(to == Type.LONG_TYPE)
                {
                    methodVisitor.visitInsn(143);
                } else
                {
                    methodVisitor.visitInsn(142);
                    cast(methodVisitor, Type.INT_TYPE, to);
                }
            } else
            if(from == Type.FLOAT_TYPE)
            {
                if(to == Type.DOUBLE_TYPE)
                    methodVisitor.visitInsn(141);
                else
                if(to == Type.LONG_TYPE)
                {
                    methodVisitor.visitInsn(140);
                } else
                {
                    methodVisitor.visitInsn(139);
                    cast(methodVisitor, Type.INT_TYPE, to);
                }
            } else
            if(from == Type.LONG_TYPE)
            {
                if(to == Type.DOUBLE_TYPE)
                    methodVisitor.visitInsn(138);
                else
                if(to == Type.FLOAT_TYPE)
                {
                    methodVisitor.visitInsn(137);
                } else
                {
                    methodVisitor.visitInsn(136);
                    cast(methodVisitor, Type.INT_TYPE, to);
                }
            } else
            if(to == Type.BYTE_TYPE)
                methodVisitor.visitInsn(145);
            else
            if(to == Type.CHAR_TYPE)
                methodVisitor.visitInsn(146);
            else
            if(to == Type.DOUBLE_TYPE)
                methodVisitor.visitInsn(135);
            else
            if(to == Type.FLOAT_TYPE)
                methodVisitor.visitInsn(134);
            else
            if(to == Type.LONG_TYPE)
                methodVisitor.visitInsn(133);
            else
            if(to == Type.SHORT_TYPE)
                methodVisitor.visitInsn(147);
    }

    public void lcmp()
    {
        mv.visitInsn(148);
    }

    public void cmpl(Type type)
    {
        mv.visitInsn(type != Type.FLOAT_TYPE ? 151 : 149);
    }

    public void cmpg(Type type)
    {
        mv.visitInsn(type != Type.FLOAT_TYPE ? 152 : 150);
    }

    public void ifeq(Label label)
    {
        mv.visitJumpInsn(153, label);
    }

    public void ifne(Label label)
    {
        mv.visitJumpInsn(154, label);
    }

    public void iflt(Label label)
    {
        mv.visitJumpInsn(155, label);
    }

    public void ifge(Label label)
    {
        mv.visitJumpInsn(156, label);
    }

    public void ifgt(Label label)
    {
        mv.visitJumpInsn(157, label);
    }

    public void ifle(Label label)
    {
        mv.visitJumpInsn(158, label);
    }

    public void ificmpeq(Label label)
    {
        mv.visitJumpInsn(159, label);
    }

    public void ificmpne(Label label)
    {
        mv.visitJumpInsn(160, label);
    }

    public void ificmplt(Label label)
    {
        mv.visitJumpInsn(161, label);
    }

    public void ificmpge(Label label)
    {
        mv.visitJumpInsn(162, label);
    }

    public void ificmpgt(Label label)
    {
        mv.visitJumpInsn(163, label);
    }

    public void ificmple(Label label)
    {
        mv.visitJumpInsn(164, label);
    }

    public void ifacmpeq(Label label)
    {
        mv.visitJumpInsn(165, label);
    }

    public void ifacmpne(Label label)
    {
        mv.visitJumpInsn(166, label);
    }

    public void goTo(Label label)
    {
        mv.visitJumpInsn(167, label);
    }

    public void jsr(Label label)
    {
        mv.visitJumpInsn(168, label);
    }

    public void ret(int varIndex)
    {
        mv.visitVarInsn(169, varIndex);
    }

    public transient void tableswitch(int min, int max, Label dflt, Label labels[])
    {
        mv.visitTableSwitchInsn(min, max, dflt, labels);
    }

    public void lookupswitch(Label dflt, int keys[], Label labels[])
    {
        mv.visitLookupSwitchInsn(dflt, keys, labels);
    }

    public void areturn(Type type)
    {
        mv.visitInsn(type.getOpcode(172));
    }

    public void getstatic(String owner, String name, String descriptor)
    {
        mv.visitFieldInsn(178, owner, name, descriptor);
    }

    public void putstatic(String owner, String name, String descriptor)
    {
        mv.visitFieldInsn(179, owner, name, descriptor);
    }

    public void getfield(String owner, String name, String descriptor)
    {
        mv.visitFieldInsn(180, owner, name, descriptor);
    }

    public void putfield(String owner, String name, String descriptor)
    {
        mv.visitFieldInsn(181, owner, name, descriptor);
    }

    /**
     * @deprecated Method invokevirtual is deprecated
     */

    public void invokevirtual(String owner, String name, String descriptor)
    {
        if(api >= 0x50000)
        {
            invokevirtual(owner, name, descriptor, false);
            return;
        } else
        {
            mv.visitMethodInsn(182, owner, name, descriptor);
            return;
        }
    }

    public void invokevirtual(String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000)
        {
            if(isInterface)
            {
                throw new UnsupportedOperationException("INVOKEVIRTUAL on interfaces require ASM 5");
            } else
            {
                invokevirtual(owner, name, descriptor);
                return;
            }
        } else
        {
            mv.visitMethodInsn(182, owner, name, descriptor, isInterface);
            return;
        }
    }

    /**
     * @deprecated Method invokespecial is deprecated
     */

    public void invokespecial(String owner, String name, String descriptor)
    {
        if(api >= 0x50000)
        {
            invokespecial(owner, name, descriptor, false);
            return;
        } else
        {
            mv.visitMethodInsn(183, owner, name, descriptor, false);
            return;
        }
    }

    public void invokespecial(String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000)
        {
            if(isInterface)
            {
                throw new UnsupportedOperationException("INVOKESPECIAL on interfaces require ASM 5");
            } else
            {
                invokespecial(owner, name, descriptor);
                return;
            }
        } else
        {
            mv.visitMethodInsn(183, owner, name, descriptor, isInterface);
            return;
        }
    }

    /**
     * @deprecated Method invokestatic is deprecated
     */

    public void invokestatic(String owner, String name, String descriptor)
    {
        if(api >= 0x50000)
        {
            invokestatic(owner, name, descriptor, false);
            return;
        } else
        {
            mv.visitMethodInsn(184, owner, name, descriptor, false);
            return;
        }
    }

    public void invokestatic(String owner, String name, String descriptor, boolean isInterface)
    {
        if(api < 0x50000)
        {
            if(isInterface)
            {
                throw new UnsupportedOperationException("INVOKESTATIC on interfaces require ASM 5");
            } else
            {
                invokestatic(owner, name, descriptor);
                return;
            }
        } else
        {
            mv.visitMethodInsn(184, owner, name, descriptor, isInterface);
            return;
        }
    }

    public void invokeinterface(String owner, String name, String descriptor)
    {
        mv.visitMethodInsn(185, owner, name, descriptor, true);
    }

    public void invokedynamic(String name, String descriptor, Handle bootstrapMethodHandle, Object bootstrapMethodArguments[])
    {
        mv.visitInvokeDynamicInsn(name, descriptor, bootstrapMethodHandle, bootstrapMethodArguments);
    }

    public void anew(Type type)
    {
        mv.visitTypeInsn(187, type.getInternalName());
    }

    public void newarray(Type type)
    {
        newarray(mv, type);
    }

    static void newarray(MethodVisitor methodVisitor, Type type)
    {
        int arrayType;
        switch(type.getSort())
        {
        case 1: // '\001'
            arrayType = 4;
            break;

        case 2: // '\002'
            arrayType = 5;
            break;

        case 3: // '\003'
            arrayType = 8;
            break;

        case 4: // '\004'
            arrayType = 9;
            break;

        case 5: // '\005'
            arrayType = 10;
            break;

        case 6: // '\006'
            arrayType = 6;
            break;

        case 7: // '\007'
            arrayType = 11;
            break;

        case 8: // '\b'
            arrayType = 7;
            break;

        default:
            methodVisitor.visitTypeInsn(189, type.getInternalName());
            return;
        }
        methodVisitor.visitIntInsn(188, arrayType);
    }

    public void arraylength()
    {
        mv.visitInsn(190);
    }

    public void athrow()
    {
        mv.visitInsn(191);
    }

    public void checkcast(Type type)
    {
        mv.visitTypeInsn(192, type.getInternalName());
    }

    public void instanceOf(Type type)
    {
        mv.visitTypeInsn(193, type.getInternalName());
    }

    public void monitorenter()
    {
        mv.visitInsn(194);
    }

    public void monitorexit()
    {
        mv.visitInsn(195);
    }

    public void multianewarray(String descriptor, int numDimensions)
    {
        mv.visitMultiANewArrayInsn(descriptor, numDimensions);
    }

    public void ifnull(Label label)
    {
        mv.visitJumpInsn(198, label);
    }

    public void ifnonnull(Label label)
    {
        mv.visitJumpInsn(199, label);
    }

    public void mark(Label label)
    {
        mv.visitLabel(label);
    }

    public static final Type OBJECT_TYPE = Type.getType("Ljava/lang/Object;");

}
