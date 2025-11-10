// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.reflect;


// Referenced classes of package scala.reflect:
//            ClassManifestFactory$, ManifestFactory$, ClassTag

public final class package$
{

    /**
     * @deprecated Method ClassManifest is deprecated
     */

    public ClassManifestFactory$ ClassManifest()
    {
        return ClassManifest;
    }

    public ManifestFactory$ Manifest()
    {
        return Manifest;
    }

    public ClassTag classTag(ClassTag ctag)
    {
        return ctag;
    }

    private package$()
    {
        ClassManifest = ClassManifestFactory$.MODULE$;
        Manifest = ManifestFactory$.MODULE$;
    }

    public static final package$ MODULE$ = this;
    private final ClassManifestFactory$ ClassManifest;
    private final ManifestFactory$ Manifest;

    static 
    {
        new package$();
    }
}
