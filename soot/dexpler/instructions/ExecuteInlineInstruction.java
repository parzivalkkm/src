// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecuteInlineInstruction.java

package soot.dexpler.instructions;

import java.util.List;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.analysis.*;
import org.jf.dexlib2.dexbacked.DexBackedOdexFile;
import org.jf.dexlib2.iface.DexFile;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.formats.Instruction35mi;
import org.jf.dexlib2.iface.instruction.formats.Instruction3rmi;
import soot.dexpler.DexBody;

// Referenced classes of package soot.dexpler.instructions:
//            MethodInvocationInstruction, OdexInstruction

public class ExecuteInlineInstruction extends MethodInvocationInstruction
    implements OdexInstruction
{

    public ExecuteInlineInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
        targetMethod = null;
    }

    public void deOdex(DexFile parentFile, Method method, ClassPath cp)
    {
        if(!(parentFile instanceof DexBackedOdexFile))
        {
            throw new RuntimeException("ODEX instruction in non-ODEX file");
        } else
        {
            DexBackedOdexFile odexFile = (DexBackedOdexFile)parentFile;
            InlineMethodResolver inlineMethodResolver = InlineMethodResolver.createInlineMethodResolver(odexFile.getOdexVersion());
            MethodAnalyzer analyzer = new MethodAnalyzer(cp, method, inlineMethodResolver, false);
            targetMethod = inlineMethodResolver.resolveExecuteInline(new AnalyzedInstruction(analyzer, instruction, -1, -1));
            return;
        }
    }

    public void jimplify(DexBody body)
    {
        int acccessFlags = targetMethod.getAccessFlags();
        if(AccessFlags.STATIC.isSet(acccessFlags))
            jimplifyStatic(body);
        else
        if(AccessFlags.PRIVATE.isSet(acccessFlags))
            jimplifySpecial(body);
        else
            jimplifyVirtual(body);
    }

    protected List getUsedRegistersNums()
    {
        if(instruction instanceof Instruction35mi)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.FiveRegisterInstruction) ((Instruction35mi)instruction)));
        if(instruction instanceof Instruction3rmi)
            return getUsedRegistersNums(((org.jf.dexlib2.iface.instruction.RegisterRangeInstruction) ((Instruction3rmi)instruction)));
        else
            throw new RuntimeException("Instruction is not an ExecuteInline");
    }

    private Method targetMethod;
}
