// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Action.java

package beaver;


// Referenced classes of package beaver:
//            Symbol

public abstract class Action
{

    public Action()
    {
    }

    public abstract Symbol reduce(Symbol asymbol[], int i);

    public static final Action NONE = new Action() {

        public Symbol reduce(Symbol args[], int offset)
        {
            return new Symbol(null);
        }

    }
;
    public static final Action RETURN = new Action() {

        public Symbol reduce(Symbol args[], int offset)
        {
            return args[offset + 1];
        }

    }
;

}
