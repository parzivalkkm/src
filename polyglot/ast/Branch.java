// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Branch.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Stmt

public interface Branch
    extends Stmt
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Kind kind();

    public abstract Branch kind(Kind kind1);

    public abstract String label();

    public abstract Branch label(String s);

    public static final Kind BREAK = new Kind("break");
    public static final Kind CONTINUE = new Kind("continue");

}
