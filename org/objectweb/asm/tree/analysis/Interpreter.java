// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Interpreter.java

package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            AnalyzerException, Value, Frame

public abstract class Interpreter
{

    protected Interpreter(int api)
    {
        this.api = api;
    }

    public abstract Value newValue(Type type);

    public Value newParameterValue(boolean isInstanceMethod, int local, Type type)
    {
        return newValue(type);
    }

    public Value newReturnTypeValue(Type type)
    {
        return newValue(type);
    }

    public Value newEmptyValue(int local)
    {
        return newValue(null);
    }

    public Value newExceptionValue(TryCatchBlockNode tryCatchBlockNode, Frame handlerFrame, Type exceptionType)
    {
        return newValue(exceptionType);
    }

    public abstract Value newOperation(AbstractInsnNode abstractinsnnode)
        throws AnalyzerException;

    public abstract Value copyOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException;

    public abstract Value unaryOperation(AbstractInsnNode abstractinsnnode, Value value)
        throws AnalyzerException;

    public abstract Value binaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException;

    public abstract Value ternaryOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1, Value value2)
        throws AnalyzerException;

    public abstract Value naryOperation(AbstractInsnNode abstractinsnnode, List list)
        throws AnalyzerException;

    public abstract void returnOperation(AbstractInsnNode abstractinsnnode, Value value, Value value1)
        throws AnalyzerException;

    public abstract Value merge(Value value, Value value1);

    protected final int api;
}
