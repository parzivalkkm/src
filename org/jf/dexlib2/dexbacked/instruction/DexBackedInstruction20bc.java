// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedInstruction20bc.java

package org.jf.dexlib2.dexbacked.instruction;

import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.ReferenceType;
import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.reference.DexBackedReference;
import org.jf.dexlib2.iface.instruction.formats.Instruction20bc;
import org.jf.dexlib2.iface.reference.Reference;

// Referenced classes of package org.jf.dexlib2.dexbacked.instruction:
//            DexBackedInstruction

public class DexBackedInstruction20bc extends DexBackedInstruction
    implements Instruction20bc
{

    public DexBackedInstruction20bc(DexBackedDexFile dexFile, Opcode opcode, int instructionStart)
    {
        super(dexFile, opcode, instructionStart);
    }

    public int getVerificationError()
    {
        return dexFile.getDataBuffer().readUbyte(instructionStart + 1) & 0x3f;
    }

    public Reference getReference()
    {
        final int referenceIndex = dexFile.getDataBuffer().readUshort(instructionStart + 2);
        try
        {
            int referenceType = getReferenceType();
            return DexBackedReference.makeReference(dexFile, referenceType, referenceIndex);
        }
        catch(final org.jf.dexlib2.ReferenceType.InvalidReferenceTypeException ex)
        {
            return new Reference() {

                public void validateReference()
                    throws org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException
                {
                    throw new org.jf.dexlib2.iface.reference.Reference.InvalidReferenceException(String.format("%d@%d", new Object[] {
                        Integer.valueOf(ex.getReferenceType()), Integer.valueOf(referenceIndex)
                    }), ex);
                }

                final org.jf.dexlib2.ReferenceType.InvalidReferenceTypeException val$ex;
                final int val$referenceIndex;
                final DexBackedInstruction20bc this$0;

            
            {
                this.this$0 = DexBackedInstruction20bc.this;
                ex = invalidreferencetypeexception;
                referenceIndex = i;
                super();
            }
            }
;
        }
    }

    public int getReferenceType()
    {
        int referenceType = (dexFile.getDataBuffer().readUbyte(instructionStart + 1) >>> 6) + 1;
        ReferenceType.validateReferenceType(referenceType);
        return referenceType;
    }
}
