// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilledArrayInstruction.java

package soot.dexpler.instructions;

import java.util.HashSet;
import java.util.Set;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.reference.TypeReference;
import soot.dexpler.DexBody;
import soot.dexpler.DexType;

// Referenced classes of package soot.dexpler.instructions:
//            DexlibAbstractInstruction, DanglingInstruction

public abstract class FilledArrayInstruction extends DexlibAbstractInstruction
    implements DanglingInstruction
{

    public FilledArrayInstruction(Instruction instruction, int codeAddress)
    {
        super(instruction, codeAddress);
    }

    public void finalize(DexBody dexbody, DexlibAbstractInstruction dexlibabstractinstruction)
    {
    }

    public Set introducedTypes()
    {
        ReferenceInstruction i = (ReferenceInstruction)instruction;
        Set types = new HashSet();
        types.add(DexType.toSoot((TypeReference)i.getReference()));
        return types;
    }
}
