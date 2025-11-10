// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassBody.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            Term, ClassMember

public interface ClassBody
    extends Term
{

    public abstract List members();

    public abstract ClassBody members(List list);

    public abstract ClassBody addMember(ClassMember classmember);
}
