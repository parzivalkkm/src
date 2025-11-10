// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EmptyPass.java

package polyglot.frontend;


// Referenced classes of package polyglot.frontend:
//            AbstractPass, Pass

public class EmptyPass extends AbstractPass
{

    public EmptyPass(Pass.ID id)
    {
        super(id);
    }

    public boolean run()
    {
        return true;
    }
}
