// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Bool.java

package fj.test;

import fj.P1;

// Referenced classes of package fj.test:
//            Property

public final class Bool
{

    private Bool(boolean b)
    {
        this.b = b;
    }

    public boolean is()
    {
        return b;
    }

    public boolean isNot()
    {
        return !b;
    }

    public Property implies(P1 p)
    {
        return Property.implies(b, p);
    }

    public Property implies(final Property p)
    {
        return Property.implies(b, new P1() {

            public Property _1()
            {
                return p;
            }

            public volatile Object _1()
            {
                return _1();
            }

            final Property val$p;
            final Bool this$0;

            
            {
                this.this$0 = Bool.this;
                p = property;
                super();
            }
        }
);
    }

    public Property implies(Bool c)
    {
        return implies(Property.prop(c.b));
    }

    public Property implies(final boolean c)
    {
        return Property.implies(b, new P1() {

            public Property _1()
            {
                return Property.prop(c);
            }

            public volatile Object _1()
            {
                return _1();
            }

            final boolean val$c;
            final Bool this$0;

            
            {
                this.this$0 = Bool.this;
                c = flag;
                super();
            }
        }
);
    }

    public static Bool bool(boolean b)
    {
        return b ? t : f;
    }

    private final boolean b;
    private static final Bool t = new Bool(true);
    private static final Bool f = new Bool(false);

}
