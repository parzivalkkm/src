// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntLit.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            NumLit

public interface IntLit
    extends NumLit
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract long value();

    public abstract IntLit value(long l);

    public abstract Kind kind();

    public abstract IntLit kind(Kind kind1);

    public abstract boolean boundary();

    public abstract String positiveToString();

    public static final Kind INT = new Kind("int");
    public static final Kind LONG = new Kind("long");

}
