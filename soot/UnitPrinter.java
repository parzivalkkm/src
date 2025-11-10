// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnitPrinter.java

package soot;

import soot.jimple.Constant;
import soot.jimple.IdentityRef;

// Referenced classes of package soot:
//            Unit, UnitBox, ValueBox, Local, 
//            Type, SootMethodRef, SootFieldRef, AttributesUnitPrinter

public interface UnitPrinter
{

    public abstract void startUnit(Unit unit);

    public abstract void endUnit(Unit unit);

    public abstract void startUnitBox(UnitBox unitbox);

    public abstract void endUnitBox(UnitBox unitbox);

    public abstract void startValueBox(ValueBox valuebox);

    public abstract void endValueBox(ValueBox valuebox);

    public abstract void incIndent();

    public abstract void decIndent();

    public abstract void noIndent();

    public abstract void setIndent(String s);

    public abstract String getIndent();

    public abstract void literal(String s);

    public abstract void newline();

    public abstract void local(Local local1);

    public abstract void type(Type type1);

    public abstract void methodRef(SootMethodRef sootmethodref);

    public abstract void constant(Constant constant1);

    public abstract void fieldRef(SootFieldRef sootfieldref);

    public abstract void unitRef(Unit unit, boolean flag);

    public abstract void identityRef(IdentityRef identityref);

    public abstract void setPositionTagger(AttributesUnitPrinter attributesunitprinter);

    public abstract AttributesUnitPrinter getPositionTagger();

    public abstract StringBuffer output();
}
