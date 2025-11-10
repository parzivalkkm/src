// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   App.java

package soot.jimple.infoflow.android.iccta;


// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            Intent, App, LoggingPoint

class EmptyIntent extends Intent
{

    public EmptyIntent(App app, LoggingPoint point)
    {
        super(app, point);
    }

    public String toString()
    {
        return "Not found";
    }
}
