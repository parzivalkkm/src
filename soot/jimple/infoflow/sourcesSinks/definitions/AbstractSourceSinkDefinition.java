// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSourceSinkDefinition.java

package soot.jimple.infoflow.sourcesSinks.definitions;


// Referenced classes of package soot.jimple.infoflow.sourcesSinks.definitions:
//            ISourceSinkDefinition, ISourceSinkCategory

public abstract class AbstractSourceSinkDefinition
    implements ISourceSinkDefinition
{

    public AbstractSourceSinkDefinition()
    {
    }

    public AbstractSourceSinkDefinition(ISourceSinkCategory category)
    {
        this.category = category;
    }

    public void setCategory(ISourceSinkCategory category)
    {
        this.category = category;
    }

    public ISourceSinkCategory getCategory()
    {
        return category;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (category != null ? category.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AbstractSourceSinkDefinition other = (AbstractSourceSinkDefinition)obj;
        if(category == null)
        {
            if(other.category != null)
                return false;
        } else
        if(!category.equals(other.category))
            return false;
        return true;
    }

    protected ISourceSinkCategory category;
}
