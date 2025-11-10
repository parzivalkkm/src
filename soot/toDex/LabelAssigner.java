// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabelAssigner.java

package soot.toDex;

import java.util.*;
import org.jf.dexlib2.builder.Label;
import org.jf.dexlib2.builder.MethodImplementationBuilder;
import soot.jimple.Stmt;
import soot.toDex.instructions.AbstractPayload;
import soot.toDex.instructions.SwitchPayload;

public class LabelAssigner
{

    public LabelAssigner(MethodImplementationBuilder builder)
    {
        lastLabelId = 0;
        stmtToLabel = new HashMap();
        stmtToLabelName = new HashMap();
        payloadToLabel = new HashMap();
        payloadToLabelName = new HashMap();
        this.builder = builder;
    }

    public Label getOrCreateLabel(Stmt stmt)
    {
        if(stmt == null)
            throw new RuntimeException("Cannot create label for NULL statement");
        Label lbl = (Label)stmtToLabel.get(stmt);
        if(lbl == null)
        {
            String labelName = (new StringBuilder()).append("l").append(lastLabelId++).toString();
            lbl = builder.getLabel(labelName);
            stmtToLabel.put(stmt, lbl);
            stmtToLabelName.put(stmt, labelName);
        }
        return lbl;
    }

    public Label getOrCreateLabel(AbstractPayload payload)
    {
        if(payload == null)
            throw new RuntimeException("Cannot create label for NULL payload");
        Label lbl = (Label)payloadToLabel.get(payload);
        if(lbl == null)
        {
            String labelName = (new StringBuilder()).append("l").append(lastLabelId++).toString();
            lbl = builder.getLabel(labelName);
            payloadToLabel.put(payload, lbl);
            payloadToLabelName.put(payload, labelName);
        }
        return lbl;
    }

    public Label getLabel(Stmt stmt)
    {
        Label lbl = getLabelUnsafe(stmt);
        if(lbl == null)
            throw new RuntimeException((new StringBuilder()).append("Statement has no label: ").append(stmt).toString());
        else
            return lbl;
    }

    public Label getLabelUnsafe(Stmt stmt)
    {
        return (Label)stmtToLabel.get(stmt);
    }

    public Label getLabel(SwitchPayload payload)
    {
        Label lbl = (Label)payloadToLabel.get(payload);
        if(lbl == null)
            throw new RuntimeException((new StringBuilder()).append("Switch payload has no label: ").append(payload).toString());
        else
            return lbl;
    }

    public String getLabelName(Stmt stmt)
    {
        return (String)stmtToLabelName.get(stmt);
    }

    public String getLabelName(AbstractPayload payload)
    {
        return (String)payloadToLabelName.get(payload);
    }

    public Label getLabelAtAddress(int address)
    {
        for(Iterator iterator = stmtToLabel.values().iterator(); iterator.hasNext();)
        {
            Label lb = (Label)iterator.next();
            if(lb.isPlaced() && lb.getCodeAddress() == address)
                return lb;
        }

        return null;
    }

    public Collection getAllLabels()
    {
        return stmtToLabel.values();
    }

    private final MethodImplementationBuilder builder;
    private int lastLabelId;
    private Map stmtToLabel;
    private Map stmtToLabelName;
    private Map payloadToLabel;
    private Map payloadToLabelName;
}
