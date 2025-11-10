// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalRegisterAssignmentInformation.java

package soot.toDex;

import soot.Local;

// Referenced classes of package soot.toDex:
//            Register

public class LocalRegisterAssignmentInformation
{

    public LocalRegisterAssignmentInformation(Register register, Local local)
    {
        this.register = register;
        this.local = local;
    }

    public static LocalRegisterAssignmentInformation v(Register register, Local l)
    {
        return new LocalRegisterAssignmentInformation(register, l);
    }

    public Local getLocal()
    {
        return local;
    }

    public Register getRegister()
    {
        return register;
    }

    private Local local;
    private Register register;
}
