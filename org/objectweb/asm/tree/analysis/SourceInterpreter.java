// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceInterpreter.java

package org.objectweb.asm.tree.analysis;

import java.util.*;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Interpreter, SourceValue, SmallSet, AnalyzerException, 
//            Value

public class SourceInterpreter extends Interpreter
    implements Opcodes
{

    public SourceInterpreter()
    {
        super(0x90000);
        if(getClass() != org/objectweb/asm/tree/analysis/SourceInterpreter)
            throw new IllegalStateException();
        else
            return;
    }

    protected SourceInterpreter(int api)
    {
        super(api);
    }

    public SourceValue newValue(Type type)
    {
        if(type == Type.VOID_TYPE)
            return null;
        else
            return new SourceValue(type != null ? type.getSize() : 1);
    }

    public SourceValue newOperation(AbstractInsnNode insn)
    {
        int size;
        switch(insn.getOpcode())
        {
        case 9: // '\t'
        case 10: // '\n'
        case 14: // '\016'
        case 15: // '\017'
            size = 2;
            break;

        case 18: // '\022'
            Object value = ((LdcInsnNode)insn).cst;
            size = !(value instanceof Long) && !(value instanceof Double) ? 1 : 2;
            break;

        case 178: 
            size = Type.getType(((FieldInsnNode)insn).desc).getSize();
            break;

        default:
            size = 1;
            break;
        }
        return new SourceValue(size, insn);
    }

    public SourceValue copyOperation(AbstractInsnNode insn, SourceValue value)
    {
        return new SourceValue(value.getSize(), insn);
    }

    public SourceValue unaryOperation(AbstractInsnNode insn, SourceValue value)
    {
        int size;
        switch(insn.getOpcode())
        {
        case 117: // 'u'
        case 119: // 'w'
        case 133: 
        case 135: 
        case 138: 
        case 140: 
        case 141: 
        case 143: 
            size = 2;
            break;

        case 180: 
            size = Type.getType(((FieldInsnNode)insn).desc).getSize();
            break;

        default:
            size = 1;
            break;
        }
        return new SourceValue(size, insn);
    }

    public SourceValue binaryOperation(AbstractInsnNode insn, SourceValue value1, SourceValue value2)
    {
        int size;
        switch(insn.getOpcode())
        {
        case 47: // '/'
        case 49: // '1'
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
        case 121: // 'y'
        case 123: // '{'
        case 125: // '}'
        case 127: // '\177'
        case 129: 
        case 131: 
            size = 2;
            break;

        default:
            size = 1;
            break;
        }
        return new SourceValue(size, insn);
    }

    public SourceValue ternaryOperation(AbstractInsnNode insn, SourceValue value1, SourceValue value2, SourceValue value3)
    {
        return new SourceValue(1, insn);
    }

    public SourceValue naryOperation(AbstractInsnNode insn, List values)
    {
        int opcode = insn.getOpcode();
        int size;
        if(opcode == 197)
            size = 1;
        else
        if(opcode == 186)
            size = Type.getReturnType(((InvokeDynamicInsnNode)insn).desc).getSize();
        else
            size = Type.getReturnType(((MethodInsnNode)insn).desc).getSize();
        return new SourceValue(size, insn);
    }

    public void returnOperation(AbstractInsnNode abstractinsnnode, SourceValue sourcevalue, SourceValue sourcevalue1)
    {
    }

    public SourceValue merge(SourceValue value1, SourceValue value2)
    {
        if((value1.insns instanceof SmallSet) && (value2.insns instanceof SmallSet))
        {
            Set setUnion = ((SmallSet)value1.insns).union((SmallSet)value2.insns);
            if(setUnion == value1.insns && value1.size == value2.size)
                return value1;
            else
                return new SourceValue(Math.min(value1.size, value2.size), setUnion);
        }
        if(value1.size != value2.size || !containsAll(value1.insns, value2.insns))
        {
            HashSet setUnion = new HashSet();
            setUnion.addAll(value1.insns);
            setUnion.addAll(value2.insns);
            return new SourceValue(Math.min(value1.size, value2.size), setUnion);
        } else
        {
            return value1;
        }
    }

    private static boolean containsAll(Set self, Set other)
    {
        if(self.size() < other.size())
            return false;
        else
            return self.containsAll(other);
    }

    public volatile Value merge(Value value, Value value1)
    {
        return merge((SourceValue)value, (SourceValue)value1);
    }

    public volatile void returnOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException
    {
        returnOperation(abstractinsnnode, (SourceValue)value, (SourceValue)value1);
    }

    public volatile Value naryOperation(AbstractInsnNode abstractinsnnode, List list)
        throws AnalyzerException
    {
        return naryOperation(abstractinsnnode, list);
    }

    public volatile Value ternaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1, Value value2)
        throws AnalyzerException
    {
        return ternaryOperation(abstractinsnnode, (SourceValue)value, (SourceValue)value1, (SourceValue)value2);
    }

    public volatile Value binaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException
    {
        return binaryOperation(abstractinsnnode, (SourceValue)value, (SourceValue)value1);
    }

    public volatile Value unaryOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException
    {
        return unaryOperation(abstractinsnnode, (SourceValue)value);
    }

    public volatile Value copyOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException
    {
        return copyOperation(abstractinsnnode, (SourceValue)value);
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
}
