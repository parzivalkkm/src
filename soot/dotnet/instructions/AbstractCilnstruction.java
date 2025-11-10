// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCilnstruction.java

package soot.dotnet.instructions;

import soot.dotnet.members.method.DotnetBody;
import soot.dotnet.proto.ProtoIlInstructions;

// Referenced classes of package soot.dotnet.instructions:
//            CilInstruction, CilBlock

public abstract class AbstractCilnstruction
    implements CilInstruction
{

    public AbstractCilnstruction(soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction, DotnetBody dotnetBody, CilBlock cilBlock)
    {
        this.instruction = instruction;
        this.dotnetBody = dotnetBody;
        this.cilBlock = cilBlock;
    }

    protected final soot.dotnet.proto.ProtoIlInstructions.IlInstructionMsg instruction;
    protected final DotnetBody dotnetBody;
    protected final CilBlock cilBlock;
}
