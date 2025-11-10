// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DebugWriter.java

package org.jf.dexlib2.writer;

import java.io.IOException;
import org.jf.dexlib2.DebugItemType;
import org.jf.util.ExceptionWithContext;

// Referenced classes of package org.jf.dexlib2.writer:
//            DexWriter, StringSection, TypeSection, DexDataWriter

public class DebugWriter
{

    DebugWriter(StringSection stringSection, TypeSection typeSection, DexDataWriter writer)
    {
        this.stringSection = stringSection;
        this.typeSection = typeSection;
        this.writer = writer;
    }

    void reset(int startLine)
    {
        currentAddress = 0;
        currentLine = startLine;
    }

    public void writeStartLocal(int codeAddress, int register, CharSequence name, CharSequence type, CharSequence signature)
        throws IOException
    {
        int nameIndex = stringSection.getNullableItemIndex(name);
        int typeIndex = typeSection.getNullableItemIndex(type);
        int signatureIndex = stringSection.getNullableItemIndex(signature);
        writeAdvancePC(codeAddress);
        if(signatureIndex == -1)
        {
            writer.write(3);
            writer.writeUleb128(register);
            writer.writeUleb128(nameIndex + 1);
            writer.writeUleb128(typeIndex + 1);
        } else
        {
            writer.write(4);
            writer.writeUleb128(register);
            writer.writeUleb128(nameIndex + 1);
            writer.writeUleb128(typeIndex + 1);
            writer.writeUleb128(signatureIndex + 1);
        }
    }

    public void writeEndLocal(int codeAddress, int register)
        throws IOException
    {
        writeAdvancePC(codeAddress);
        writer.write(5);
        writer.writeUleb128(register);
    }

    public void writeRestartLocal(int codeAddress, int register)
        throws IOException
    {
        writeAdvancePC(codeAddress);
        writer.write(6);
        writer.writeUleb128(register);
    }

    public void writePrologueEnd(int codeAddress)
        throws IOException
    {
        writeAdvancePC(codeAddress);
        writer.write(7);
    }

    public void writeEpilogueBegin(int codeAddress)
        throws IOException
    {
        writeAdvancePC(codeAddress);
        writer.write(8);
    }

    public void writeLineNumber(int codeAddress, int lineNumber)
        throws IOException
    {
        int lineDelta = lineNumber - currentLine;
        int addressDelta = codeAddress - currentAddress;
        if(addressDelta < 0)
            throw new ExceptionWithContext("debug info items must have non-decreasing code addresses", new Object[0]);
        if(lineDelta < -4 || lineDelta > 10)
        {
            writeAdvanceLine(lineNumber);
            lineDelta = 0;
        }
        if(lineDelta < 2 && addressDelta > 16 || lineDelta > 1 && addressDelta > 15)
        {
            writeAdvancePC(codeAddress);
            addressDelta = 0;
        }
        writeSpecialOpcode(lineDelta, addressDelta);
    }

    public void writeSetSourceFile(int codeAddress, CharSequence sourceFile)
        throws IOException
    {
        writeAdvancePC(codeAddress);
        writer.write(9);
        writer.writeUleb128(stringSection.getNullableItemIndex(sourceFile) + 1);
    }

    private void writeAdvancePC(int address)
        throws IOException
    {
        int addressDelta = address - currentAddress;
        if(addressDelta > 0)
        {
            writer.write(1);
            writer.writeUleb128(addressDelta);
            currentAddress = address;
        }
    }

    private void writeAdvanceLine(int line)
        throws IOException
    {
        int lineDelta = line - currentLine;
        if(lineDelta != 0)
        {
            writer.write(2);
            writer.writeSleb128(lineDelta);
            currentLine = line;
        }
    }

    private void writeSpecialOpcode(int lineDelta, int addressDelta)
        throws IOException
    {
        writer.write((byte)(10 + addressDelta * 15 + (lineDelta - -4)));
        currentLine += lineDelta;
        currentAddress += addressDelta;
    }

    private final StringSection stringSection;
    private final TypeSection typeSection;
    private final DexDataWriter writer;
    private int currentAddress;
    private int currentLine;
    private static final int LINE_BASE = -4;
    private static final int LINE_RANGE = 15;
    private static final int FIRST_SPECIAL = 10;
}
