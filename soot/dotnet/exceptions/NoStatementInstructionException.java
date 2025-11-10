// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoStatementInstructionException.java

package soot.dotnet.exceptions;

import soot.dotnet.proto.ProtoIlInstructions;

public class NoStatementInstructionException extends RuntimeException
{

    public NoStatementInstructionException()
    {
        super("CilInstruction is not a statement instruction!");
    }

    public NoStatementInstructionException(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instructionMsg)
    {
        super((new StringBuilder()).append("CilInstruction ").append(instructionMsg.getOpCode().name()).append(" is not a statement instruction!").toString());
    }
}
