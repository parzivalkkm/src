// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImportModel.java

package ch.qos.logback.core.model;


// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class ImportModel extends Model
{

    public ImportModel()
    {
    }

    protected ImportModel makeNewInstance()
    {
        return new ImportModel();
    }

    protected void mirror(Model that)
    {
        ImportModel actual = (ImportModel)that;
        super.mirror(actual);
        className = actual.className;
    }

    public String getClassName()
    {
        return className;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    protected volatile Model makeNewInstance()
    {
        return makeNewInstance();
    }

    private static final long serialVersionUID = 1L;
    String className;
}
