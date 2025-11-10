// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedCatchAllExceptionHandler.java

package org.jf.dexlib2.dexbacked;


// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedExceptionHandler, DexReader

public class DexBackedCatchAllExceptionHandler extends DexBackedExceptionHandler
{

    public DexBackedCatchAllExceptionHandler(DexReader reader)
    {
        handlerCodeAddress = reader.readSmallUleb128();
    }

    public String getExceptionType()
    {
        return null;
    }

    public int getHandlerCodeAddress()
    {
        return handlerCodeAddress;
    }

    private final int handlerCodeAddress;
}
