// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryListBuilder.java

package org.jf.dexlib2.writer.util;

import com.google.common.collect.Lists;
import java.util.*;
import org.jf.dexlib2.base.BaseTryBlock;
import org.jf.dexlib2.iface.ExceptionHandler;
import org.jf.dexlib2.iface.TryBlock;
import org.jf.util.ExceptionWithContext;

public class TryListBuilder
{
    private static class MutableTryBlock extends BaseTryBlock
    {

        public int getStartCodeAddress()
        {
            return startCodeAddress;
        }

        public int getCodeUnitCount()
        {
            return endCodeAddress - startCodeAddress;
        }

        public List getExceptionHandlers()
        {
            return exceptionHandlers;
        }

        public MutableTryBlock split(int splitAddress)
        {
            MutableTryBlock newTryBlock = new MutableTryBlock(splitAddress, endCodeAddress, exceptionHandlers);
            endCodeAddress = splitAddress;
            append(newTryBlock);
            return newTryBlock;
        }

        public void delete()
        {
            next.prev = prev;
            prev.next = next;
        }

        public void mergeNext()
        {
            endCodeAddress = next.endCodeAddress;
            next.delete();
        }

        public void append(MutableTryBlock tryBlock)
        {
            next.prev = tryBlock;
            tryBlock.next = next;
            tryBlock.prev = this;
            next = tryBlock;
        }

        public void prepend(MutableTryBlock tryBlock)
        {
            prev.next = tryBlock;
            tryBlock.prev = prev;
            tryBlock.next = this;
            prev = tryBlock;
        }

        public void addHandler(ExceptionHandler handler)
        {
label0:
            {
                Iterator iterator = exceptionHandlers.iterator();
                String existingType;
                String newType;
label1:
                do
                {
                    ExceptionHandler existingHandler;
                    do
                    {
                        if(!iterator.hasNext())
                            break label0;
                        existingHandler = (ExceptionHandler)iterator.next();
                        existingType = existingHandler.getExceptionType();
                        newType = handler.getExceptionType();
                        if(existingType != null)
                            continue label1;
                    } while(newType != null);
                    if(existingHandler.getHandlerCodeAddress() != handler.getHandlerCodeAddress())
                        throw new InvalidTryException("Multiple overlapping catch all handlers with different handlers", new Object[0]);
                    else
                        return;
                } while(!existingType.equals(newType));
                return;
            }
            exceptionHandlers.add(handler);
        }

        public MutableTryBlock prev;
        public MutableTryBlock next;
        public int startCodeAddress;
        public int endCodeAddress;
        public List exceptionHandlers;

        public MutableTryBlock(int startCodeAddress, int endCodeAddress)
        {
            prev = null;
            next = null;
            exceptionHandlers = Lists.newArrayList();
            this.startCodeAddress = startCodeAddress;
            this.endCodeAddress = endCodeAddress;
        }

        public MutableTryBlock(int startCodeAddress, int endCodeAddress, List exceptionHandlers)
        {
            prev = null;
            next = null;
            this.exceptionHandlers = Lists.newArrayList();
            this.startCodeAddress = startCodeAddress;
            this.endCodeAddress = endCodeAddress;
            this.exceptionHandlers = Lists.newArrayList(exceptionHandlers);
        }
    }

    public static class InvalidTryException extends ExceptionWithContext
    {

        public InvalidTryException(Throwable cause)
        {
            super(cause);
        }

        public transient InvalidTryException(Throwable cause, String message, Object formatArgs[])
        {
            super(cause, message, formatArgs);
        }

        public transient InvalidTryException(String message, Object formatArgs[])
        {
            super(message, formatArgs);
        }
    }

    private static class TryBounds
    {

        public final MutableTryBlock start;
        public final MutableTryBlock end;

        public TryBounds(MutableTryBlock start, MutableTryBlock end)
        {
            this.start = start;
            this.end = end;
        }
    }


    public TryListBuilder()
    {
        listStart.next = listEnd;
        listEnd.prev = listStart;
    }

    public static List massageTryBlocks(List tryBlocks)
    {
        TryListBuilder tlb = new TryListBuilder();
        for(Iterator iterator = tryBlocks.iterator(); iterator.hasNext();)
        {
            TryBlock tryBlock = (TryBlock)iterator.next();
            int startAddress = tryBlock.getStartCodeAddress();
            int endAddress = startAddress + tryBlock.getCodeUnitCount();
            Iterator iterator1 = tryBlock.getExceptionHandlers().iterator();
            while(iterator1.hasNext()) 
            {
                ExceptionHandler exceptionHandler = (ExceptionHandler)iterator1.next();
                tlb.addHandler(startAddress, endAddress, exceptionHandler);
            }
        }

        return tlb.getTryBlocks();
    }

    private TryBounds getBoundingRanges(int startAddress, int endAddress)
    {
        MutableTryBlock startBlock = null;
        MutableTryBlock tryBlock = listStart.next;
        do
        {
            if(tryBlock == listEnd)
                break;
            int currentStartAddress = tryBlock.startCodeAddress;
            int currentEndAddress = tryBlock.endCodeAddress;
            if(startAddress == currentStartAddress)
            {
                startBlock = tryBlock;
                break;
            }
            if(startAddress > currentStartAddress && startAddress < currentEndAddress)
            {
                startBlock = tryBlock.split(startAddress);
                break;
            }
            if(startAddress < currentStartAddress)
            {
                if(endAddress <= currentStartAddress)
                {
                    startBlock = new MutableTryBlock(startAddress, endAddress);
                    tryBlock.prepend(startBlock);
                    return new TryBounds(startBlock, startBlock);
                }
                startBlock = new MutableTryBlock(startAddress, currentStartAddress);
                tryBlock.prepend(startBlock);
                break;
            }
            tryBlock = tryBlock.next;
        } while(true);
        if(startBlock == null)
        {
            startBlock = new MutableTryBlock(startAddress, endAddress);
            listEnd.prepend(startBlock);
            return new TryBounds(startBlock, startBlock);
        }
        for(tryBlock = startBlock; tryBlock != listEnd; tryBlock = tryBlock.next)
        {
            int currentStartAddress = tryBlock.startCodeAddress;
            int currentEndAddress = tryBlock.endCodeAddress;
            if(endAddress == currentEndAddress)
                return new TryBounds(startBlock, tryBlock);
            if(endAddress > currentStartAddress && endAddress < currentEndAddress)
            {
                tryBlock.split(endAddress);
                return new TryBounds(startBlock, tryBlock);
            }
            if(endAddress <= currentStartAddress)
            {
                MutableTryBlock endBlock = new MutableTryBlock(tryBlock.prev.endCodeAddress, endAddress);
                tryBlock.prepend(endBlock);
                return new TryBounds(startBlock, endBlock);
            }
        }

        MutableTryBlock endBlock = new MutableTryBlock(listEnd.prev.endCodeAddress, endAddress);
        listEnd.prepend(endBlock);
        return new TryBounds(startBlock, endBlock);
    }

    public void addHandler(int startAddress, int endAddress, ExceptionHandler handler)
    {
        TryBounds bounds = getBoundingRanges(startAddress, endAddress);
        MutableTryBlock startBlock = bounds.start;
        MutableTryBlock endBlock = bounds.end;
        int previousEnd = startAddress;
        MutableTryBlock tryBlock = startBlock;
        do
        {
            if(tryBlock.startCodeAddress > previousEnd)
            {
                MutableTryBlock newBlock = new MutableTryBlock(previousEnd, tryBlock.startCodeAddress);
                tryBlock.prepend(newBlock);
                tryBlock = newBlock;
            }
            tryBlock.addHandler(handler);
            previousEnd = tryBlock.endCodeAddress;
            tryBlock = tryBlock.next;
        } while(tryBlock.prev != endBlock);
    }

    public List getTryBlocks()
    {
        return Lists.newArrayList(new Iterator() {

            protected MutableTryBlock readNextItem()
            {
                MutableTryBlock ret = next.next;
                if(ret == listEnd)
                    return null;
                for(; ret.next != listEnd && ret.endCodeAddress == ret.next.startCodeAddress && ret.getExceptionHandlers().equals(ret.next.getExceptionHandlers()); ret.mergeNext());
                return ret;
            }

            public boolean hasNext()
            {
                return next != null;
            }

            public TryBlock next()
            {
                if(!hasNext())
                {
                    throw new NoSuchElementException();
                } else
                {
                    TryBlock ret = next;
                    next = readNextItem();
                    return ret;
                }
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            private MutableTryBlock next;
            final TryListBuilder this$0;

            
            {
                this.this$0 = TryListBuilder.this;
                super();
                next = listStart;
                next = readNextItem();
            }
        }
);
    }

    private final MutableTryBlock listStart = new MutableTryBlock(0, 0);
    private final MutableTryBlock listEnd = new MutableTryBlock(0, 0);


}
