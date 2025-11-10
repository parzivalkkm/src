// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstructionRewriter.java

package org.jf.dexlib2.rewriter;

import org.jf.dexlib2.Format;
import org.jf.dexlib2.Opcode;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.instruction.ReferenceInstruction;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.*;

// Referenced classes of package org.jf.dexlib2.rewriter:
//            Rewriter, Rewriters, RewriterUtils

public class InstructionRewriter
    implements Rewriter
{
    protected class RewrittenInstruction3rc extends BaseRewrittenReferenceInstruction
        implements Instruction3rc
    {

        public int getStartRegister()
        {
            return ((Instruction3rc)instruction).getStartRegister();
        }

        public int getRegisterCount()
        {
            return ((Instruction3rc)instruction).getRegisterCount();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction3rc(Instruction3rc instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenInstruction35c extends BaseRewrittenReferenceInstruction
        implements Instruction35c
    {

        public int getRegisterC()
        {
            return ((Instruction35c)instruction).getRegisterC();
        }

        public int getRegisterE()
        {
            return ((Instruction35c)instruction).getRegisterE();
        }

        public int getRegisterG()
        {
            return ((Instruction35c)instruction).getRegisterG();
        }

        public int getRegisterCount()
        {
            return ((Instruction35c)instruction).getRegisterCount();
        }

        public int getRegisterD()
        {
            return ((Instruction35c)instruction).getRegisterD();
        }

        public int getRegisterF()
        {
            return ((Instruction35c)instruction).getRegisterF();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction35c(Instruction35c instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenInstruction31c extends BaseRewrittenReferenceInstruction
        implements Instruction31c
    {

        public int getRegisterA()
        {
            return ((Instruction31c)instruction).getRegisterA();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction31c(Instruction31c instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenInstruction22c extends BaseRewrittenReferenceInstruction
        implements Instruction22c
    {

        public int getRegisterA()
        {
            return ((Instruction22c)instruction).getRegisterA();
        }

        public int getRegisterB()
        {
            return ((Instruction22c)instruction).getRegisterB();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction22c(Instruction22c instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenInstruction21c extends BaseRewrittenReferenceInstruction
        implements Instruction21c
    {

        public int getRegisterA()
        {
            return ((Instruction21c)instruction).getRegisterA();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction21c(Instruction21c instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class RewrittenInstruction20bc extends BaseRewrittenReferenceInstruction
        implements Instruction20bc
    {

        public int getVerificationError()
        {
            return ((Instruction20bc)instruction).getVerificationError();
        }

        final InstructionRewriter this$0;

        public RewrittenInstruction20bc(Instruction20bc instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super(instruction);
        }
    }

    protected class BaseRewrittenReferenceInstruction
        implements ReferenceInstruction
    {

        public Reference getReference()
        {
            switch(instruction.getReferenceType())
            {
            case 1: // '\001'
                return RewriterUtils.rewriteTypeReference(rewriters.getTypeRewriter(), (TypeReference)instruction.getReference());

            case 2: // '\002'
                return (Reference)rewriters.getFieldReferenceRewriter().rewrite((FieldReference)instruction.getReference());

            case 3: // '\003'
                return (Reference)rewriters.getMethodReferenceRewriter().rewrite((MethodReference)instruction.getReference());

            case 0: // '\0'
                return instruction.getReference();
            }
            throw new IllegalArgumentException();
        }

        public int getReferenceType()
        {
            return instruction.getReferenceType();
        }

        public Opcode getOpcode()
        {
            return instruction.getOpcode();
        }

        public int getCodeUnits()
        {
            return instruction.getCodeUnits();
        }

        protected ReferenceInstruction instruction;
        final InstructionRewriter this$0;

        protected BaseRewrittenReferenceInstruction(ReferenceInstruction instruction)
        {
            this.this$0 = InstructionRewriter.this;
            super();
            this.instruction = instruction;
        }
    }


    public InstructionRewriter(Rewriters rewriters)
    {
        this.rewriters = rewriters;
    }

    public Instruction rewrite(Instruction instruction)
    {
        if(instruction instanceof ReferenceInstruction)
        {
            static class _cls1
            {

                static final int $SwitchMap$org$jf$dexlib2$Format[];

                static 
                {
                    $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format20bc.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format21c.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format22c.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format31c.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError nosuchfielderror3) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError nosuchfielderror4) { }
                    try
                    {
                        $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError nosuchfielderror5) { }
                }
            }

            switch(_cls1..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
            {
            case 1: // '\001'
                return new RewrittenInstruction20bc((Instruction20bc)instruction);

            case 2: // '\002'
                return new RewrittenInstruction21c((Instruction21c)instruction);

            case 3: // '\003'
                return new RewrittenInstruction22c((Instruction22c)instruction);

            case 4: // '\004'
                return new RewrittenInstruction31c((Instruction31c)instruction);

            case 5: // '\005'
                return new RewrittenInstruction35c((Instruction35c)instruction);

            case 6: // '\006'
                return new RewrittenInstruction3rc((Instruction3rc)instruction);
            }
            throw new IllegalArgumentException();
        } else
        {
            return instruction;
        }
    }

    public volatile Object rewrite(Object obj)
    {
        return rewrite((Instruction)obj);
    }

    protected final Rewriters rewriters;
}
