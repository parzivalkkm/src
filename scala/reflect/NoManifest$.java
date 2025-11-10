// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoManifest.scala

package scala.reflect;


// Referenced classes of package scala.reflect:
//            OptManifest

public final class NoManifest$
    implements OptManifest
{

    public String toString()
    {
        return "<?>";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private NoManifest$()
    {
    }

    public static final NoManifest$ MODULE$ = this;

    static 
    {
        new NoManifest$();
    }
}
