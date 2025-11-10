// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;


// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ISourceSinkCategory

public interface ISourceSinkDefinition
{

    public abstract void setCategory(ISourceSinkCategory isourcesinkcategory);

    public abstract ISourceSinkCategory getCategory();

    public abstract ISourceSinkDefinition getSourceOnlyDefinition();

    public abstract ISourceSinkDefinition getSinkOnlyDefinition();

    public abstract void merge(ISourceSinkDefinition isourcesinkdefinition);

    public abstract boolean isEmpty();
}
