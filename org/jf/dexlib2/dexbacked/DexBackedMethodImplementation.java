// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedMethodImplementation.java

package org.jf.dexlib2.dexbacked;

import com.google.common.collect.ImmutableList;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import org.jf.dexlib2.dexbacked.instruction.DexBackedInstruction;
import org.jf.dexlib2.dexbacked.raw.CodeItem;
import org.jf.dexlib2.dexbacked.util.DebugInfo;
import org.jf.dexlib2.dexbacked.util.FixedSizeList;
import org.jf.dexlib2.dexbacked.util.VariableSizeListIterator;
import org.jf.dexlib2.dexbacked.util.VariableSizeLookaheadIterator;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.util.AlignmentUtils;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedTryBlock, DexBackedDexFile, DexBuffer, DexBackedMethod, 
//            DexReader

public class DexBackedMethodImplementation
    implements MethodImplementation
{

    protected DexBackedMethodImplementation(DexBackedDexFile dexFile, DexBackedMethod method, int codeOffset)
    {
        this.dexFile = dexFile;
        this.method = method;
        this.codeOffset = codeOffset;
    }

    public int getRegisterCount()
    {
        return dexFile.getDataBuffer().readUshort(codeOffset);
    }

    protected int getInstructionsSize()
    {
        return dexFile.getDataBuffer().readSmallUint(codeOffset + 12);
    }

    protected int getInstructionsStartOffset()
    {
        return codeOffset + 16;
    }

    public Iterable getInstructions()
    {
        int instructionsSize = getInstructionsSize();
        final int instructionsStartOffset = getInstructionsStartOffset();
        final int endOffset = instructionsStartOffset + instructionsSize * 2;
        return new Iterable() {

            public Iterator iterator()
            {
                return new VariableSizeLookaheadIterator(dexFile.getDataBuffer(), instructionsStartOffset) {

                    protected Instruction readNextItem(DexReader reader)
                    {
                        if(reader.getOffset() >= endOffset)
                            return (Instruction)endOfData();
                        Instruction instruction = DexBackedInstruction.readFrom(dexFile, reader);
                        int offset = reader.getOffset();
                        if(offset > endOffset || offset < 0)
                            throw new ExceptionWithContext("The last instruction in method %s is truncated", new Object[] {
                                method
                            });
                        else
                            return instruction;
                    }

                    protected volatile Object readNextItem(DexReader dexreader)
                    {
                        return readNextItem(dexreader);
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super(buffer, offset);
                    }
                }
;
            }

            final int val$instructionsStartOffset;
            final int val$endOffset;
            final DexBackedMethodImplementation this$0;

            
            {
                this.this$0 = DexBackedMethodImplementation.this;
                instructionsStartOffset = i;
                endOffset = j;
                super();
            }
        }
;
    }

    protected int getTriesSize()
    {
        return dexFile.getDataBuffer().readUshort(codeOffset + 6);
    }

    public List getTryBlocks()
    {
        final int triesSize = getTriesSize();
        if(triesSize > 0)
        {
            int instructionsSize = getInstructionsSize();
            final int triesStartOffset = AlignmentUtils.alignOffset(getInstructionsStartOffset() + instructionsSize * 2, 4);
            final int handlersStartOffset = triesStartOffset + triesSize * 8;
            return new FixedSizeList() {

                public DexBackedTryBlock readItem(int index)
                {
                    return new DexBackedTryBlock(dexFile, triesStartOffset + index * 8, handlersStartOffset);
                }

                public int size()
                {
                    return triesSize;
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final int val$triesStartOffset;
                final int val$handlersStartOffset;
                final int val$triesSize;
                final DexBackedMethodImplementation this$0;

            
            {
                this.this$0 = DexBackedMethodImplementation.this;
                triesStartOffset = i;
                handlersStartOffset = j;
                triesSize = k;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    protected int getDebugOffset()
    {
        return dexFile.getDataBuffer().readInt(codeOffset + 8);
    }

    private DebugInfo getDebugInfo()
    {
        int debugOffset = getDebugOffset();
        if(debugOffset == -1 || debugOffset == 0)
            return DebugInfo.newOrEmpty(dexFile, 0, this);
        if(debugOffset < 0)
        {
            System.err.println(String.format("%s: Invalid debug offset", new Object[] {
                method
            }));
            return DebugInfo.newOrEmpty(dexFile, 0, this);
        }
        if(debugOffset + dexFile.getBaseDataOffset() >= dexFile.getBuffer().buf.length)
        {
            System.err.println(String.format("%s: Invalid debug offset", new Object[] {
                method
            }));
            return DebugInfo.newOrEmpty(dexFile, 0, this);
        } else
        {
            return DebugInfo.newOrEmpty(dexFile, debugOffset, this);
        }
    }

    public Iterable getDebugItems()
    {
        return getDebugInfo();
    }

    public Iterator getParameterNames(DexReader dexReader)
    {
        return getDebugInfo().getParameterNames(dexReader);
    }

    public int getSize()
    {
        int debugSize = getDebugInfo().getSize();
        int lastOffset = getInstructionsStartOffset();
        lastOffset += getInstructionsSize() * 2;
        for(Iterator iterator = getTryBlocks().iterator(); iterator.hasNext();)
        {
            DexBackedTryBlock tryBlock = (DexBackedTryBlock)iterator.next();
            Iterator tryHandlerIter;
            for(tryHandlerIter = tryBlock.getExceptionHandlers().iterator(); tryHandlerIter.hasNext(); tryHandlerIter.next());
            lastOffset = ((VariableSizeListIterator)tryHandlerIter).getReaderOffset();
        }

        return debugSize + (lastOffset - codeOffset);
    }

    public final DexBackedDexFile dexFile;
    public final DexBackedMethod method;
    protected final int codeOffset;
}
