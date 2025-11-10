// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoExpressionInstructionException.java

package soot.dotnet.exceptions;

import soot.dotnet.proto.ProtoIlInstructions;

public class NoExpressionInstructionException extends RuntimeException
{

    public NoExpressionInstructionException()
    {
        super("This instruction does not have expressions!");
    }

    public NoExpressionInstructionException(String className, String methodName, String instructionName)
    {
        super((new StringBuilder()).append("In class ").append(className).append(" at method ").append(methodName).append(": The instruction ").append(instructionName).append(" does not have expressions!").toString());
    }

    public NoExpressionInstructionException(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instructionMsg)
    {
        super((new StringBuilder()).append("CilInstruction ").append(instructionMsg.getOpCode().name()).append(" does not have expressions!").toString());
    }
}
