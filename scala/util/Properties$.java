// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Properties.scala

package scala.util;

import java.util.Properties;
import java.util.jar.Attributes;
import scala.Option;

// Referenced classes of package scala.util:
//            PropertiesTrait

public final class Properties$
    implements PropertiesTrait
{

    public String propFilename()
    {
        return propFilename;
    }

    private Properties scalaProps$lzycompute()
    {
        Properties$ properties$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            scalaProps = PropertiesTrait.class.scalaProps(this);
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return scalaProps;
        properties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Properties scalaProps()
    {
        return bitmap$0 ? scalaProps : scalaProps$lzycompute();
    }

    public Option releaseVersion()
    {
        return releaseVersion;
    }

    public Option developmentVersion()
    {
        return developmentVersion;
    }

    public String versionString()
    {
        return versionString;
    }

    public String copyrightString()
    {
        return copyrightString;
    }

    public void scala$util$PropertiesTrait$_setter_$propFilename_$eq(String x$1)
    {
        propFilename = x$1;
    }

    public void scala$util$PropertiesTrait$_setter_$releaseVersion_$eq(Option x$1)
    {
        releaseVersion = x$1;
    }

    public void scala$util$PropertiesTrait$_setter_$developmentVersion_$eq(Option x$1)
    {
        developmentVersion = x$1;
    }

    public void scala$util$PropertiesTrait$_setter_$versionString_$eq(String x$1)
    {
        versionString = x$1;
    }

    public void scala$util$PropertiesTrait$_setter_$copyrightString_$eq(String x$1)
    {
        copyrightString = x$1;
    }

    public boolean propIsSet(String name)
    {
        return PropertiesTrait.class.propIsSet(this, name);
    }

    public boolean propIsSetTo(String name, String value)
    {
        return PropertiesTrait.class.propIsSetTo(this, name, value);
    }

    public String propOrElse(String name, String alt)
    {
        return PropertiesTrait.class.propOrElse(this, name, alt);
    }

    public String propOrEmpty(String name)
    {
        return PropertiesTrait.class.propOrEmpty(this, name);
    }

    public String propOrNull(String name)
    {
        return PropertiesTrait.class.propOrNull(this, name);
    }

    public Option propOrNone(String name)
    {
        return PropertiesTrait.class.propOrNone(this, name);
    }

    public boolean propOrFalse(String name)
    {
        return PropertiesTrait.class.propOrFalse(this, name);
    }

    public String setProp(String name, String value)
    {
        return PropertiesTrait.class.setProp(this, name, value);
    }

    public String clearProp(String name)
    {
        return PropertiesTrait.class.clearProp(this, name);
    }

    public String envOrElse(String name, String alt)
    {
        return PropertiesTrait.class.envOrElse(this, name, alt);
    }

    public Option envOrNone(String name)
    {
        return PropertiesTrait.class.envOrNone(this, name);
    }

    public String scalaPropOrElse(String name, String alt)
    {
        return PropertiesTrait.class.scalaPropOrElse(this, name, alt);
    }

    public String scalaPropOrEmpty(String name)
    {
        return PropertiesTrait.class.scalaPropOrEmpty(this, name);
    }

    public Option scalaPropOrNone(String name)
    {
        return PropertiesTrait.class.scalaPropOrNone(this, name);
    }

    public String versionNumberString()
    {
        return PropertiesTrait.class.versionNumberString(this);
    }

    public String sourceEncoding()
    {
        return PropertiesTrait.class.sourceEncoding(this);
    }

    public String sourceReader()
    {
        return PropertiesTrait.class.sourceReader(this);
    }

    public String encodingString()
    {
        return PropertiesTrait.class.encodingString(this);
    }

    public String lineSeparator()
    {
        return PropertiesTrait.class.lineSeparator(this);
    }

    public String javaClassPath()
    {
        return PropertiesTrait.class.javaClassPath(this);
    }

    public String javaHome()
    {
        return PropertiesTrait.class.javaHome(this);
    }

    public String javaVendor()
    {
        return PropertiesTrait.class.javaVendor(this);
    }

    public String javaVersion()
    {
        return PropertiesTrait.class.javaVersion(this);
    }

    public String javaVmInfo()
    {
        return PropertiesTrait.class.javaVmInfo(this);
    }

    public String javaVmName()
    {
        return PropertiesTrait.class.javaVmName(this);
    }

    public String javaVmVendor()
    {
        return PropertiesTrait.class.javaVmVendor(this);
    }

    public String javaVmVersion()
    {
        return PropertiesTrait.class.javaVmVersion(this);
    }

    public String osName()
    {
        return PropertiesTrait.class.osName(this);
    }

    public String scalaHome()
    {
        return PropertiesTrait.class.scalaHome(this);
    }

    public String tmpDir()
    {
        return PropertiesTrait.class.tmpDir(this);
    }

    public String userDir()
    {
        return PropertiesTrait.class.userDir(this);
    }

    public String userHome()
    {
        return PropertiesTrait.class.userHome(this);
    }

    public String userName()
    {
        return PropertiesTrait.class.userName(this);
    }

    public boolean isWin()
    {
        return PropertiesTrait.class.isWin(this);
    }

    public boolean isMac()
    {
        return PropertiesTrait.class.isMac(this);
    }

    public String jdkHome()
    {
        return PropertiesTrait.class.jdkHome(this);
    }

    public String versionMsg()
    {
        return PropertiesTrait.class.versionMsg(this);
    }

    public String scalaCmd()
    {
        return PropertiesTrait.class.scalaCmd(this);
    }

    public String scalacCmd()
    {
        return PropertiesTrait.class.scalacCmd(this);
    }

    public boolean isJavaAtLeast(String version)
    {
        return PropertiesTrait.class.isJavaAtLeast(this, version);
    }

    public void main(String args[])
    {
        PropertiesTrait.class.main(this, args);
    }

    public String propCategory()
    {
        return "library";
    }

    public Class pickJarBasedOn()
    {
        return scala/Option;
    }

    public java.util.jar.Attributes.Name ScalaCompilerVersion()
    {
        return ScalaCompilerVersion;
    }

    private Properties$()
    {
        PropertiesTrait.class.$init$(this);
    }

    public static final Properties$ MODULE$ = this;
    private final java.util.jar.Attributes.Name ScalaCompilerVersion = new java.util.jar.Attributes.Name("Scala-Compiler-Version");
    private final String propFilename;
    private final Properties scalaProps;
    private final Option releaseVersion;
    private final Option developmentVersion;
    private final String versionString;
    private final String copyrightString;
    private volatile boolean bitmap$0;

    static 
    {
        new Properties$();
    }
}
