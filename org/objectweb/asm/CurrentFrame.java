// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CurrentFrame.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Frame, Label, Symbol, SymbolTable

final class CurrentFrame extends Frame
{

    CurrentFrame(Label owner)
    {
        super(owner);
    }

    void execute(int opcode, int arg, Symbol symbolArg, SymbolTable symbolTable)
    {
        super.execute(opcode, arg, symbolArg, symbolTable);
        Frame successor = new Frame(null);
        merge(symbolTable, successor, 0);
        copyFrom(successor);
    }
}
