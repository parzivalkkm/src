// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnalyzerException.java

package org.objectweb.asm.tree.analysis;

import org.objectweb.asm.tree.AbstractInsnNode;

// Referenced classes of package org.objectweb.asm.tree.analysis:
//            Value

public class AnalyzerException extends Exception
{

    public AnalyzerException(AbstractInsnNode insn, String message)
    {
        super(message);
        node = insn;
    }

    public AnalyzerException(AbstractInsnNode insn, String message, Throwable cause)
    {
        super(message, cause);
        node = insn;
    }

    public AnalyzerException(AbstractInsnNode insn, String message, Object expected, Value actual)
    {
        super((new StringBuilder()).append(message != null ? (new StringBuilder()).append(message).append(": expected ").toString() : "Expected ").append(expected).append(", but found ").append(actual).toString());
        node = insn;
    }

    private static final long serialVersionUID = 0x2bc5ef8038196d65L;
    public final transient AbstractInsnNode node;
}
