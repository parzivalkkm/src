// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexBackedTypedExceptionHandler.java

package org.jf.dexlib2.dexbacked;


// Referenced classes of package org.jf.dexlib2.dexbacked:
//            DexBackedExceptionHandler, DexReader, DexBackedDexFile

public class DexBackedTypedExceptionHandler extends DexBackedExceptionHandler
{

    public DexBackedTypedExceptionHandler(DexBackedDexFile dexFile, DexReader reader)
    {
        this.dexFile = dexFile;
        typeId = reader.readSmallUleb128();
        handlerCodeAddress = reader.readSmallUleb128();
    }

    public String getExceptionType()
    {
        return (String)dexFile.getTypeSection().get(typeId);
    }

    public int getHandlerCodeAddress()
    {
        return handlerCodeAddress;
    }

    private final DexBackedDexFile dexFile;
    private final int typeId;
    private final int handlerCodeAddress;
}
