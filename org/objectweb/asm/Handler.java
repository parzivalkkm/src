// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Handler.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Label, ByteVector

final class Handler
{

    Handler(Label startPc, Label endPc, Label handlerPc, int catchType, String catchTypeDescriptor)
    {
        this.startPc = startPc;
        this.endPc = endPc;
        this.handlerPc = handlerPc;
        this.catchType = catchType;
        this.catchTypeDescriptor = catchTypeDescriptor;
    }

    Handler(Handler handler, Label startPc, Label endPc)
    {
        this(startPc, endPc, handler.handlerPc, handler.catchType, handler.catchTypeDescriptor);
        nextHandler = handler.nextHandler;
    }

    static Handler removeRange(Handler firstHandler, Label start, Label end)
    {
        if(firstHandler == null)
            return null;
        firstHandler.nextHandler = removeRange(firstHandler.nextHandler, start, end);
        int handlerStart = firstHandler.startPc.bytecodeOffset;
        int handlerEnd = firstHandler.endPc.bytecodeOffset;
        int rangeStart = start.bytecodeOffset;
        int rangeEnd = end != null ? end.bytecodeOffset : 0x7fffffff;
        if(rangeStart >= handlerEnd || rangeEnd <= handlerStart)
            return firstHandler;
        if(rangeStart <= handlerStart)
            if(rangeEnd >= handlerEnd)
                return firstHandler.nextHandler;
            else
                return new Handler(firstHandler, end, firstHandler.endPc);
        if(rangeEnd >= handlerEnd)
        {
            return new Handler(firstHandler, firstHandler.startPc, start);
        } else
        {
            firstHandler.nextHandler = new Handler(firstHandler, end, firstHandler.endPc);
            return new Handler(firstHandler, firstHandler.startPc, start);
        }
    }

    static int getExceptionTableLength(Handler firstHandler)
    {
        int length = 0;
        for(Handler handler = firstHandler; handler != null; handler = handler.nextHandler)
            length++;

        return length;
    }

    static int getExceptionTableSize(Handler firstHandler)
    {
        return 2 + 8 * getExceptionTableLength(firstHandler);
    }

    static void putExceptionTable(Handler firstHandler, ByteVector output)
    {
        output.putShort(getExceptionTableLength(firstHandler));
        for(Handler handler = firstHandler; handler != null; handler = handler.nextHandler)
            output.putShort(handler.startPc.bytecodeOffset).putShort(handler.endPc.bytecodeOffset).putShort(handler.handlerPc.bytecodeOffset).putShort(handler.catchType);

    }

    final Label startPc;
    final Label endPc;
    final Label handlerPc;
    final int catchType;
    final String catchTypeDescriptor;
    Handler nextHandler;
}
