// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MuPClass_c.java

package polyglot.ext.param.types;

import java.util.LinkedList;
import java.util.List;
import polyglot.types.ClassType;
import polyglot.types.TypeSystem;
import polyglot.util.Position;
import polyglot.util.TypedList;

// Referenced classes of package polyglot.ext.param.types:
//            PClass_c, MuPClass, Param

public class MuPClass_c extends PClass_c
    implements MuPClass
{

    protected MuPClass_c()
    {
    }

    public MuPClass_c(TypeSystem ts)
    {
        this(ts, null);
    }

    public MuPClass_c(TypeSystem ts, Position pos)
    {
        super(ts, pos);
        formals = new TypedList(new LinkedList(), polyglot.ext.param.types.Param.class, false);
    }

    public List formals()
    {
        return formals;
    }

    public ClassType clazz()
    {
        return clazz;
    }

    public void formals(List formals)
    {
        this.formals = formals;
    }

    public void addFormal(Param param)
    {
        formals().add(param);
    }

    public void clazz(ClassType clazz)
    {
        this.clazz = clazz;
    }

    protected List formals;
    protected ClassType clazz;
}
