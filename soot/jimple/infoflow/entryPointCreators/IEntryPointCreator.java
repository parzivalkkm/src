// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IEntryPointCreator.java

package soot.jimple.infoflow.entryPointCreators;

import java.util.Collection;
import java.util.List;
import soot.SootMethod;

public interface IEntryPointCreator
{

    public abstract SootMethod createDummyMain();

    public abstract void setSubstituteCallParams(boolean flag);

    public abstract void setSubstituteClasses(List list);

    public abstract Collection getRequiredClasses();

    public abstract Collection getAdditionalMethods();

    public abstract Collection getAdditionalFields();

    public abstract SootMethod getGeneratedMainMethod();
}
