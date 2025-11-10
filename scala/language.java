// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   language.scala

package scala;


// Referenced classes of package scala:
//            language$, languageFeature

public final class language
{
    public static class experimental.
    {

        private languageFeature.experimental.macros macros$lzycompute()
        {
            experimental. 1 = this;
            JVM INSTR monitorenter ;
            if(!bitmap$0)
            {
                macros = languageFeature.experimental.macros..MODULE$;
                bitmap$0 = true;
            }
            this;
            JVM INSTR monitorexit ;
            return macros;
            1;
            JVM INSTR monitorexit ;
            throw ;
        }

        public languageFeature.experimental.macros macros()
        {
            return bitmap$0 ? macros : macros$lzycompute();
        }

        public static final experimental. MODULE$ = this;
        private languageFeature.experimental.macros macros;
        private volatile boolean bitmap$0;

        static 
        {
            new experimental.();
        }

        public experimental.()
        {
        }
    }


    public static languageFeature.existentials existentials()
    {
        return language$.MODULE$.existentials();
    }

    public static languageFeature.higherKinds higherKinds()
    {
        return language$.MODULE$.higherKinds();
    }

    public static languageFeature.implicitConversions implicitConversions()
    {
        return language$.MODULE$.implicitConversions();
    }

    public static languageFeature.reflectiveCalls reflectiveCalls()
    {
        return language$.MODULE$.reflectiveCalls();
    }

    public static languageFeature.postfixOps postfixOps()
    {
        return language$.MODULE$.postfixOps();
    }

    public static languageFeature.dynamics dynamics()
    {
        return language$.MODULE$.dynamics();
    }
}
