// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.reflect;


// Referenced classes of package scala.reflect:
//            package$, ClassTag, ManifestFactory$, ClassManifestFactory$

public final class package
{

    public static ClassTag classTag(ClassTag classtag)
    {
        return package$.MODULE$.classTag(classtag);
    }

    public static ManifestFactory$ Manifest()
    {
        return package$.MODULE$.Manifest();
    }

    public static ClassManifestFactory$ ClassManifest()
    {
        return package$.MODULE$.ClassManifest();
    }
}
