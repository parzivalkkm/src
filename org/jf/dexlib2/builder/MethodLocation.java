// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodLocation.java

package org.jf.dexlib2.builder;

import java.util.Set;
import org.jf.dexlib2.builder.debug.BuilderEndLocal;
import org.jf.dexlib2.builder.debug.BuilderEpilogueBegin;
import org.jf.dexlib2.builder.debug.BuilderLineNumber;
import org.jf.dexlib2.builder.debug.BuilderPrologueEnd;
import org.jf.dexlib2.builder.debug.BuilderRestartLocal;
import org.jf.dexlib2.builder.debug.BuilderSetSourceFile;
import org.jf.dexlib2.builder.debug.BuilderStartLocal;
import org.jf.dexlib2.iface.instruction.Instruction;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.builder:
//            LocatedDebugItems, LocatedLabels, Label, LocatedItems, 
//            BuilderInstruction

public class MethodLocation
{

    MethodLocation(BuilderInstruction instruction, int codeAddress, int index)
    {
        this.instruction = instruction;
        this.codeAddress = codeAddress;
        this.index = index;
    }

    public Instruction getInstruction()
    {
        return instruction;
    }

    public int getCodeAddress()
    {
        return codeAddress;
    }

    public int getIndex()
    {
        return index;
    }

    void mergeInto(MethodLocation nextLocation)
    {
        labels.mergeItemsIntoNext(nextLocation, nextLocation.labels);
        debugItems.mergeItemsIntoNext(nextLocation, nextLocation.debugItems);
    }

    public Set getLabels()
    {
        return labels.getModifiableItems(this);
    }

    public Label addNewLabel()
    {
        Label newLabel = new Label();
        getLabels().add(newLabel);
        return newLabel;
    }

    public Set getDebugItems()
    {
        return debugItems.getModifiableItems(this);
    }

    public void addLineNumber(int lineNumber)
    {
        getDebugItems().add(new BuilderLineNumber(lineNumber));
    }

    public void addStartLocal(int registerNumber, StringReference name, TypeReference type, StringReference signature)
    {
        getDebugItems().add(new BuilderStartLocal(registerNumber, name, type, signature));
    }

    public void addEndLocal(int registerNumber)
    {
        getDebugItems().add(new BuilderEndLocal(registerNumber));
    }

    public void addRestartLocal(int registerNumber)
    {
        getDebugItems().add(new BuilderRestartLocal(registerNumber));
    }

    public void addPrologue()
    {
        getDebugItems().add(new BuilderPrologueEnd());
    }

    public void addEpilogue()
    {
        getDebugItems().add(new BuilderEpilogueBegin());
    }

    public void addSetSourceFile(StringReference sourceFile)
    {
        getDebugItems().add(new BuilderSetSourceFile(sourceFile));
    }

    BuilderInstruction instruction;
    int codeAddress;
    int index;
    private final LocatedItems labels = new LocatedLabels();
    private final LocatedItems debugItems = new LocatedDebugItems();
}
