// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatLit.java

package polyglot.ast;

import polyglot.util.Enum;

// Referenced classes of package polyglot.ast:
//            Lit

public interface FloatLit
    extends Lit
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Kind kind();

    public abstract FloatLit kind(Kind kind1);

    public abstract double value();

    public abstract FloatLit value(double d);

    public static final Kind FLOAT = new Kind("float");
    public static final Kind DOUBLE = new Kind("double");

}
