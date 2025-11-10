// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CodeItem.java

package org.jf.dexlib2.dexbacked.raw;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import java.util.List;
import org.jf.dexlib2.*;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.instruction.DexBackedInstruction;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.formatter.DexFormatter;
import org.jf.dexlib2.iface.instruction.*;
import org.jf.dexlib2.iface.instruction.formats.*;
import org.jf.dexlib2.iface.reference.Reference;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.util.AnnotatedBytes;
import org.jf.util.ExceptionWithContext;
import org.jf.util.NumberUtils;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, TypeIdItem

public class CodeItem
{
    private static class CodeItemAnnotator extends SectionAnnotator
    {
        protected class PreInstructionInfo
        {

            public int triesCount;
            public int instructionSize;
            final CodeItemAnnotator this$0;

            public PreInstructionInfo(int triesCount, int instructionSize)
            {
                this.this$0 = CodeItemAnnotator.this;
                super();
                this.triesCount = triesCount;
                this.instructionSize = instructionSize;
            }
        }


        public String getItemName()
        {
            return "code_item";
        }

        public int getItemAlignment()
        {
            return 4;
        }

        protected PreInstructionInfo annotatePreInstructionFields(AnnotatedBytes out, DexReader reader, String itemIdentity)
        {
            int registers = reader.readUshort();
            out.annotate(2, "registers_size = %d", new Object[] {
                Integer.valueOf(registers)
            });
            int inSize = reader.readUshort();
            out.annotate(2, "ins_size = %d", new Object[] {
                Integer.valueOf(inSize)
            });
            int outSize = reader.readUshort();
            out.annotate(2, "outs_size = %d", new Object[] {
                Integer.valueOf(outSize)
            });
            int triesCount = reader.readUshort();
            out.annotate(2, "tries_size = %d", new Object[] {
                Integer.valueOf(triesCount)
            });
            int debugInfoOffset = reader.readInt();
            out.annotate(4, "debug_info_off = 0x%x", new Object[] {
                Integer.valueOf(debugInfoOffset)
            });
            if(debugInfoOffset > 0)
                addDebugInfoIdentity(debugInfoOffset, itemIdentity);
            int instructionSize = reader.readSmallUint();
            out.annotate(4, "insns_size = 0x%x", new Object[] {
                Integer.valueOf(instructionSize)
            });
            return new PreInstructionInfo(triesCount, instructionSize);
        }

        protected void annotateInstructions(AnnotatedBytes out, DexReader reader, int instructionSize)
        {
            int end;
            out.annotate(0, "instructions:", new Object[0]);
            out.indent();
            out.setLimit(out.getCursor(), out.getCursor() + instructionSize * 2);
            end = reader.getOffset() + instructionSize * 2;
            while(reader.getOffset() < end) 
            {
                Instruction instruction = DexBackedInstruction.readFrom(dexFile, reader);
                static class _cls2
                {

                    static final int $SwitchMap$org$jf$dexlib2$Format[];

                    static 
                    {
                        $SwitchMap$org$jf$dexlib2$Format = new int[Format.values().length];
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format10x.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format35c.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.Format3rc.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError nosuchfielderror2) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.ArrayPayload.ordinal()] = 4;
                        }
                        catch(NoSuchFieldError nosuchfielderror3) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.PackedSwitchPayload.ordinal()] = 5;
                        }
                        catch(NoSuchFieldError nosuchfielderror4) { }
                        try
                        {
                            $SwitchMap$org$jf$dexlib2$Format[Format.SparseSwitchPayload.ordinal()] = 6;
                        }
                        catch(NoSuchFieldError nosuchfielderror5) { }
                    }
                }

                if(reader.getOffset() > end)
                {
                    out.annotateTo(end, "truncated instruction", new Object[0]);
                    reader.setOffset(end);
                } else
                {
                    switch(_cls2..SwitchMap.org.jf.dexlib2.Format[instruction.getOpcode().format.ordinal()])
                    {
                    case 1: // '\001'
                        annotateInstruction10x(out, instruction);
                        break;

                    case 2: // '\002'
                        annotateInstruction35c(out, (Instruction35c)instruction);
                        break;

                    case 3: // '\003'
                        annotateInstruction3rc(out, (Instruction3rc)instruction);
                        break;

                    case 4: // '\004'
                        annotateArrayPayload(out, (ArrayPayload)instruction);
                        break;

                    case 5: // '\005'
                        annotatePackedSwitchPayload(out, (PackedSwitchPayload)instruction);
                        break;

                    case 6: // '\006'
                        annotateSparseSwitchPayload(out, (SparseSwitchPayload)instruction);
                        break;

                    default:
                        annotateDefaultInstruction(out, instruction);
                        break;
                    }
                }
                if(!$assertionsDisabled && reader.getOffset() != out.getCursor())
                    throw new AssertionError();
            }
            out.clearLimit();
            out.deindent();
            break MISSING_BLOCK_LABEL_330;
            ExceptionWithContext ex;
            ex;
            ex.printStackTrace(System.err);
            out.annotate(0, "annotation error: %s", new Object[] {
                ex.getMessage()
            });
            out.moveTo(end);
            reader.setOffset(end);
            out.clearLimit();
            out.deindent();
            break MISSING_BLOCK_LABEL_330;
            Exception exception;
            exception;
            out.clearLimit();
            out.deindent();
            throw exception;
        }

        protected void annotatePostInstructionFields(AnnotatedBytes out, DexReader reader, int triesCount)
        {
            if(triesCount <= 0)
                break MISSING_BLOCK_LABEL_529;
            if(reader.getOffset() % 4 != 0)
            {
                reader.readUshort();
                out.annotate(2, "padding", new Object[0]);
            }
            out.annotate(0, "try_items:", new Object[0]);
            out.indent();
            int i = 0;
_L2:
            if(i >= triesCount)
                break; /* Loop/switch isn't completed */
            out.annotate(0, "try_item[%d]:", new Object[] {
                Integer.valueOf(i)
            });
            out.indent();
            int startAddr = reader.readSmallUint();
            out.annotate(4, "start_addr = 0x%x", new Object[] {
                Integer.valueOf(startAddr)
            });
            int instructionCount = reader.readUshort();
            out.annotate(2, "insn_count = 0x%x", new Object[] {
                Integer.valueOf(instructionCount)
            });
            int handlerOffset = reader.readUshort();
            out.annotate(2, "handler_off = 0x%x", new Object[] {
                Integer.valueOf(handlerOffset)
            });
            Exception exception;
            out.deindent();
            i++;
            continue; /* Loop/switch isn't completed */
            exception;
            out.deindent();
            throw exception;
            if(true) goto _L2; else goto _L1
_L1:
            out.deindent();
            break MISSING_BLOCK_LABEL_189;
            Exception exception1;
            exception1;
            out.deindent();
            throw exception1;
            int handlerListCount;
            handlerListCount = reader.readSmallUleb128();
            out.annotate(0, "encoded_catch_handler_list:", new Object[0]);
            out.annotateTo(reader.getOffset(), "size = %d", new Object[] {
                Integer.valueOf(handlerListCount)
            });
            out.indent();
            int i = 0;
_L6:
            if(i >= handlerListCount)
                break; /* Loop/switch isn't completed */
            out.annotate(0, "encoded_catch_handler[%d]", new Object[] {
                Integer.valueOf(i)
            });
            out.indent();
            int handlerCount;
            boolean hasCatchAll;
            handlerCount = reader.readSleb128();
            out.annotateTo(reader.getOffset(), "size = %d", new Object[] {
                Integer.valueOf(handlerCount)
            });
            hasCatchAll = handlerCount <= 0;
            handlerCount = Math.abs(handlerCount);
            if(handlerCount == 0)
                break MISSING_BLOCK_LABEL_458;
            out.annotate(0, "handlers:", new Object[0]);
            out.indent();
            int j = 0;
_L4:
            if(j >= handlerCount)
                break; /* Loop/switch isn't completed */
            out.annotate(0, "encoded_type_addr_pair[%d]", new Object[] {
                Integer.valueOf(i)
            });
            out.indent();
            int typeIndex = reader.readSmallUleb128();
            out.annotateTo(reader.getOffset(), TypeIdItem.getReferenceAnnotation(dexFile, typeIndex), new Object[0]);
            int handlerAddress = reader.readSmallUleb128();
            out.annotateTo(reader.getOffset(), "addr = 0x%x", new Object[] {
                Integer.valueOf(handlerAddress)
            });
            Exception exception2;
            out.deindent();
            j++;
            continue; /* Loop/switch isn't completed */
            exception2;
            out.deindent();
            throw exception2;
            if(true) goto _L4; else goto _L3
_L3:
            out.deindent();
            break MISSING_BLOCK_LABEL_458;
            Exception exception3;
            exception3;
            out.deindent();
            throw exception3;
            if(hasCatchAll)
            {
                int catchAllAddress = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "catch_all_addr = 0x%x", new Object[] {
                    Integer.valueOf(catchAllAddress)
                });
            }
            Exception exception4;
            out.deindent();
            i++;
            continue; /* Loop/switch isn't completed */
            exception4;
            out.deindent();
            throw exception4;
            if(true) goto _L6; else goto _L5
_L5:
            out.deindent();
            break MISSING_BLOCK_LABEL_529;
            Exception exception5;
            exception5;
            out.deindent();
            throw exception5;
        }

        public void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
        {
            try
            {
                DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                PreInstructionInfo info = annotatePreInstructionFields(out, reader, itemIdentity);
                annotateInstructions(out, reader, info.instructionSize);
                annotatePostInstructionFields(out, reader, info.triesCount);
            }
            catch(ExceptionWithContext ex)
            {
                out.annotate(0, "annotation error: %s", new Object[] {
                    ex.getMessage()
                });
            }
        }

        private String formatRegister(int registerNum)
        {
            return String.format("v%d", new Object[] {
                Integer.valueOf(registerNum)
            });
        }

        private void annotateInstruction10x(AnnotatedBytes out, Instruction instruction)
        {
            out.annotate(2, instruction.getOpcode().name, new Object[0]);
        }

        private void annotateInstruction35c(AnnotatedBytes out, Instruction35c instruction)
        {
            List args = Lists.newArrayList();
            int registerCount = instruction.getRegisterCount();
            if(registerCount == 1)
                args.add(formatRegister(instruction.getRegisterC()));
            else
            if(registerCount == 2)
            {
                args.add(formatRegister(instruction.getRegisterC()));
                args.add(formatRegister(instruction.getRegisterD()));
            } else
            if(registerCount == 3)
            {
                args.add(formatRegister(instruction.getRegisterC()));
                args.add(formatRegister(instruction.getRegisterD()));
                args.add(formatRegister(instruction.getRegisterE()));
            } else
            if(registerCount == 4)
            {
                args.add(formatRegister(instruction.getRegisterC()));
                args.add(formatRegister(instruction.getRegisterD()));
                args.add(formatRegister(instruction.getRegisterE()));
                args.add(formatRegister(instruction.getRegisterF()));
            } else
            if(registerCount == 5)
            {
                args.add(formatRegister(instruction.getRegisterC()));
                args.add(formatRegister(instruction.getRegisterD()));
                args.add(formatRegister(instruction.getRegisterE()));
                args.add(formatRegister(instruction.getRegisterF()));
                args.add(formatRegister(instruction.getRegisterG()));
            }
            out.annotate(6, String.format("%s {%s}, %s", new Object[] {
                instruction.getOpcode().name, Joiner.on(", ").join(args), instruction.getReference()
            }), new Object[0]);
        }

        private void annotateInstruction3rc(AnnotatedBytes out, Instruction3rc instruction)
        {
            int startRegister = instruction.getStartRegister();
            int endRegister = (startRegister + instruction.getRegisterCount()) - 1;
            out.annotate(6, String.format("%s {%s .. %s}, %s", new Object[] {
                instruction.getOpcode().name, formatRegister(startRegister), formatRegister(endRegister), instruction.getReference()
            }), new Object[0]);
        }

        private void annotateDefaultInstruction(AnnotatedBytes out, Instruction instruction)
        {
            List args = Lists.newArrayList();
            if(instruction instanceof OneRegisterInstruction)
            {
                args.add(formatRegister(((OneRegisterInstruction)instruction).getRegisterA()));
                if(instruction instanceof TwoRegisterInstruction)
                {
                    args.add(formatRegister(((TwoRegisterInstruction)instruction).getRegisterB()));
                    if(instruction instanceof ThreeRegisterInstruction)
                        args.add(formatRegister(((ThreeRegisterInstruction)instruction).getRegisterC()));
                }
            } else
            if(instruction instanceof VerificationErrorInstruction)
            {
                String verificationError = VerificationError.getVerificationErrorName(((VerificationErrorInstruction)instruction).getVerificationError());
                if(verificationError != null)
                    args.add(verificationError);
                else
                    args.add("invalid verification error type");
            }
            if(instruction instanceof ReferenceInstruction)
            {
                ReferenceInstruction referenceInstruction = (ReferenceInstruction)instruction;
                Reference reference = ((ReferenceInstruction)instruction).getReference();
                String referenceString;
                if(referenceInstruction.getReferenceType() == 0)
                    referenceString = DexFormatter.INSTANCE.getQuotedString((StringReference)reference);
                else
                    referenceString = referenceInstruction.getReference().toString();
                args.add(referenceString);
            } else
            if(instruction instanceof OffsetInstruction)
            {
                int offset = ((OffsetInstruction)instruction).getCodeOffset();
                String sign = offset < 0 ? "-" : "+";
                args.add(String.format("%s0x%x", new Object[] {
                    sign, Integer.valueOf(Math.abs(offset))
                }));
            } else
            if(instruction instanceof NarrowLiteralInstruction)
            {
                int value = ((NarrowLiteralInstruction)instruction).getNarrowLiteral();
                if(NumberUtils.isLikelyFloat(value))
                    args.add(String.format("%d # %f", new Object[] {
                        Integer.valueOf(value), Float.valueOf(Float.intBitsToFloat(value))
                    }));
                else
                    args.add(String.format("%d", new Object[] {
                        Integer.valueOf(value)
                    }));
            } else
            if(instruction instanceof WideLiteralInstruction)
            {
                long value = ((WideLiteralInstruction)instruction).getWideLiteral();
                if(NumberUtils.isLikelyDouble(value))
                    args.add(String.format("%d # %f", new Object[] {
                        Long.valueOf(value), Double.valueOf(Double.longBitsToDouble(value))
                    }));
                else
                    args.add(String.format("%d", new Object[] {
                        Long.valueOf(value)
                    }));
            } else
            if(instruction instanceof FieldOffsetInstruction)
            {
                int fieldOffset = ((FieldOffsetInstruction)instruction).getFieldOffset();
                args.add(String.format("field@0x%x", new Object[] {
                    Integer.valueOf(fieldOffset)
                }));
            } else
            if(instruction instanceof VtableIndexInstruction)
            {
                int vtableIndex = ((VtableIndexInstruction)instruction).getVtableIndex();
                args.add(String.format("vtable@%d", new Object[] {
                    Integer.valueOf(vtableIndex)
                }));
            } else
            if(instruction instanceof InlineIndexInstruction)
            {
                int inlineIndex = ((InlineIndexInstruction)instruction).getInlineIndex();
                args.add(String.format("inline@%d", new Object[] {
                    Integer.valueOf(inlineIndex)
                }));
            }
            out.annotate(instruction.getCodeUnits() * 2, "%s %s", new Object[] {
                instruction.getOpcode().name, Joiner.on(", ").join(args)
            });
        }

        private void annotateArrayPayload(AnnotatedBytes out, ArrayPayload instruction)
        {
            List elements = instruction.getArrayElements();
            int elementWidth = instruction.getElementWidth();
            out.annotate(2, instruction.getOpcode().name, new Object[0]);
            out.indent();
            out.annotate(2, "element_width = %d", new Object[] {
                Integer.valueOf(elementWidth)
            });
            out.annotate(4, "size = %d", new Object[] {
                Integer.valueOf(elements.size())
            });
            if(elements.size() > 0)
                out.annotate(0, "elements:", new Object[0]);
            out.indent();
            if(elements.size() > 0)
            {
                for(int i = 0; i < elements.size(); i++)
                {
                    int value;
                    if(elementWidth == 8)
                    {
                        value = ((Number)elements.get(i)).longValue();
                        if(NumberUtils.isLikelyDouble(value))
                            out.annotate(elementWidth, "element[%d] = %d # %f", new Object[] {
                                Integer.valueOf(i), Long.valueOf(value), Double.valueOf(Double.longBitsToDouble(value))
                            });
                        else
                            out.annotate(elementWidth, "element[%d] = %d", new Object[] {
                                Integer.valueOf(i), Long.valueOf(value)
                            });
                        continue;
                    }
                    value = ((Number)elements.get(i)).intValue();
                    if(NumberUtils.isLikelyFloat(value))
                        out.annotate(elementWidth, "element[%d] = %d # %f", new Object[] {
                            Integer.valueOf(i), Integer.valueOf(value), Float.valueOf(Float.intBitsToFloat(value))
                        });
                    else
                        out.annotate(elementWidth, "element[%d] = %d", new Object[] {
                            Integer.valueOf(i), Integer.valueOf(value)
                        });
                }

            }
            if(out.getCursor() % 2 != 0)
                out.annotate(1, "padding", new Object[0]);
            out.deindent();
            out.deindent();
        }

        private void annotatePackedSwitchPayload(AnnotatedBytes out, PackedSwitchPayload instruction)
        {
            List elements = instruction.getSwitchElements();
            out.annotate(2, instruction.getOpcode().name, new Object[0]);
            out.indent();
            out.annotate(2, "size = %d", new Object[] {
                Integer.valueOf(elements.size())
            });
            if(elements.size() == 0)
            {
                out.annotate(4, "first_key", new Object[0]);
            } else
            {
                out.annotate(4, "first_key = %d", new Object[] {
                    Integer.valueOf(((SwitchElement)elements.get(0)).getKey())
                });
                out.annotate(0, "targets:", new Object[0]);
                out.indent();
                for(int i = 0; i < elements.size(); i++)
                    out.annotate(4, "target[%d] = %d", new Object[] {
                        Integer.valueOf(i), Integer.valueOf(((SwitchElement)elements.get(i)).getOffset())
                    });

                out.deindent();
            }
            out.deindent();
        }

        private void annotateSparseSwitchPayload(AnnotatedBytes out, SparseSwitchPayload instruction)
        {
            List elements = instruction.getSwitchElements();
            out.annotate(2, instruction.getOpcode().name, new Object[0]);
            out.indent();
            out.annotate(2, "size = %d", new Object[] {
                Integer.valueOf(elements.size())
            });
            if(elements.size() > 0)
            {
                out.annotate(0, "keys:", new Object[0]);
                out.indent();
                for(int i = 0; i < elements.size(); i++)
                    out.annotate(4, "key[%d] = %d", new Object[] {
                        Integer.valueOf(i), Integer.valueOf(((SwitchElement)elements.get(i)).getKey())
                    });

                out.deindent();
                out.annotate(0, "targets:", new Object[0]);
                out.indent();
                for(int i = 0; i < elements.size(); i++)
                    out.annotate(4, "target[%d] = %d", new Object[] {
                        Integer.valueOf(i), Integer.valueOf(((SwitchElement)elements.get(i)).getOffset())
                    });

                out.deindent();
            }
            out.deindent();
        }

        private void addDebugInfoIdentity(int debugInfoOffset, String methodString)
        {
            if(debugInfoAnnotator != null)
                debugInfoAnnotator.setItemIdentity(debugInfoOffset, methodString);
        }

        private SectionAnnotator debugInfoAnnotator;
        static final boolean $assertionsDisabled = !org/jf/dexlib2/dexbacked/raw/CodeItem.desiredAssertionStatus();


        public CodeItemAnnotator(DexAnnotator annotator, MapItem mapItem)
        {
            super(annotator, mapItem);
        }
    }

    public static class TryItem
    {

        public static final int ITEM_SIZE = 8;
        public static final int START_ADDRESS_OFFSET = 0;
        public static final int CODE_UNIT_COUNT_OFFSET = 4;
        public static final int HANDLER_OFFSET = 6;

        public TryItem()
        {
        }
    }


    public CodeItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        if(annotator.dexFile instanceof CDexBackedDexFile)
            return makeAnnotatorForCDex(annotator, mapItem);
        else
            return makeAnnotatorForDex(annotator, mapItem);
    }

    private static SectionAnnotator makeAnnotatorForDex(DexAnnotator annotator, MapItem mapItem)
    {
        return new CodeItemAnnotator(annotator, mapItem);
    }

    private static SectionAnnotator makeAnnotatorForCDex(DexAnnotator annotator, MapItem mapItem)
    {
        return new  Object(annotator, mapItem)     /* anonymous class not found */
    class _anm1 {}

;
    }

    public static final int REGISTERS_OFFSET = 0;
    public static final int INS_OFFSET = 2;
    public static final int OUTS_OFFSET = 4;
    public static final int TRIES_SIZE_OFFSET = 6;
    public static final int DEBUG_INFO_OFFSET = 8;
    public static final int INSTRUCTION_COUNT_OFFSET = 12;
    public static final int INSTRUCTION_START_OFFSET = 16;
    public static int CDEX_TRIES_SIZE_SHIFT = 0;
    public static int CDEX_OUTS_COUNT_SHIFT = 4;
    public static int CDEX_INS_COUNT_SHIFT = 8;
    public static int CDEX_REGISTER_COUNT_SHIFT = 12;
    public static int CDEX_INSTRUCTIONS_SIZE_AND_PREHEADER_FLAGS_OFFSET = 2;
    public static int CDEX_INSTRUCTIONS_SIZE_SHIFT = 5;
    public static int CDEX_PREHEADER_FLAGS_MASK = 31;
    public static int CDEX_PREHEADER_FLAG_REGISTER_COUNT = 1;
    public static int CDEX_PREHEADER_FLAG_INS_COUNT = 2;
    public static int CDEX_PREHEADER_FLAG_OUTS_COUNT = 4;
    public static int CDEX_PREHEADER_FLAG_TRIES_COUNT = 8;
    public static int CDEX_PREHEADER_FLAG_INSTRUCTIONS_SIZE = 16;

}
