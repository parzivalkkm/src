// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodImplementationBuilder.java

package org.jf.dexlib2.builder;

import java.util.*;
import org.jf.dexlib2.iface.MethodImplementation;
import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.builder:
//            MutableMethodImplementation, MethodLocation, Label, BuilderInstruction

public class MethodImplementationBuilder
{

    public MethodImplementationBuilder(int registerCount)
    {
        impl = new MutableMethodImplementation(registerCount);
        currentLocation = (MethodLocation)impl.instructionList.get(0);
    }

    public MethodImplementation getMethodImplementation()
    {
        return impl;
    }

    public Label addLabel(String name)
    {
        Label label = (Label)labels.get(name);
        if(label != null)
        {
            if(label.isPlaced())
                throw new IllegalArgumentException("There is already a label with that name.");
            currentLocation.getLabels().add(label);
        } else
        {
            label = currentLocation.addNewLabel();
            labels.put(name, label);
        }
        return label;
    }

    public Label getLabel(String name)
    {
        Label label = (Label)labels.get(name);
        if(label == null)
        {
            label = new Label();
            labels.put(name, label);
        }
        return label;
    }

    public void addCatch(TypeReference type, Label from, Label to, Label handler)
    {
        impl.addCatch(type, from, to, handler);
    }

    public void addCatch(String type, Label from, Label to, Label handler)
    {
        impl.addCatch(type, from, to, handler);
    }

    public void addCatch(Label from, Label to, Label handler)
    {
        impl.addCatch(from, to, handler);
    }

    public void addLineNumber(int lineNumber)
    {
        currentLocation.addLineNumber(lineNumber);
    }

    public void addStartLocal(int registerNumber, StringReference name, TypeReference type, StringReference signature)
    {
        currentLocation.addStartLocal(registerNumber, name, type, signature);
    }

    public void addEndLocal(int registerNumber)
    {
        currentLocation.addEndLocal(registerNumber);
    }

    public void addRestartLocal(int registerNumber)
    {
        currentLocation.addRestartLocal(registerNumber);
    }

    public void addPrologue()
    {
        currentLocation.addPrologue();
    }

    public void addEpilogue()
    {
        currentLocation.addEpilogue();
    }

    public void addSetSourceFile(StringReference sourceFile)
    {
        currentLocation.addSetSourceFile(sourceFile);
    }

    public void addInstruction(BuilderInstruction instruction)
    {
        impl.addInstruction(instruction);
        currentLocation = (MethodLocation)impl.instructionList.get(impl.instructionList.size() - 1);
    }

    private final HashMap labels = new HashMap();
    private final MutableMethodImplementation impl;
    private MethodLocation currentLocation;
}
