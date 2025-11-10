// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Properties.scala

package scala.util;

import java.util.jar.Attributes;
import scala.Option;

// Referenced classes of package scala.util:
//            Properties$

public final class Properties
{

    public static void main(String args[])
    {
        Properties$.MODULE$.main(args);
    }

    public static boolean isJavaAtLeast(String s)
    {
        return Properties$.MODULE$.isJavaAtLeast(s);
    }

    public static String scalacCmd()
    {
        return Properties$.MODULE$.scalacCmd();
    }

    public static String scalaCmd()
    {
        return Properties$.MODULE$.scalaCmd();
    }

    public static String versionMsg()
    {
        return Properties$.MODULE$.versionMsg();
    }

    public static String jdkHome()
    {
        return Properties$.MODULE$.jdkHome();
    }

    public static boolean isMac()
    {
        return Properties$.MODULE$.isMac();
    }

    public static boolean isWin()
    {
        return Properties$.MODULE$.isWin();
    }

    public static String userName()
    {
        return Properties$.MODULE$.userName();
    }

    public static String userHome()
    {
        return Properties$.MODULE$.userHome();
    }

    public static String userDir()
    {
        return Properties$.MODULE$.userDir();
    }

    public static String tmpDir()
    {
        return Properties$.MODULE$.tmpDir();
    }

    public static String scalaHome()
    {
        return Properties$.MODULE$.scalaHome();
    }

    public static String osName()
    {
        return Properties$.MODULE$.osName();
    }

    public static String javaVmVersion()
    {
        return Properties$.MODULE$.javaVmVersion();
    }

    public static String javaVmVendor()
    {
        return Properties$.MODULE$.javaVmVendor();
    }

    public static String javaVmName()
    {
        return Properties$.MODULE$.javaVmName();
    }

    public static String javaVmInfo()
    {
        return Properties$.MODULE$.javaVmInfo();
    }

    public static String javaVersion()
    {
        return Properties$.MODULE$.javaVersion();
    }

    public static String javaVendor()
    {
        return Properties$.MODULE$.javaVendor();
    }

    public static String javaHome()
    {
        return Properties$.MODULE$.javaHome();
    }

    public static String javaClassPath()
    {
        return Properties$.MODULE$.javaClassPath();
    }

    public static String lineSeparator()
    {
        return Properties$.MODULE$.lineSeparator();
    }

    public static String encodingString()
    {
        return Properties$.MODULE$.encodingString();
    }

    public static String sourceReader()
    {
        return Properties$.MODULE$.sourceReader();
    }

    public static String sourceEncoding()
    {
        return Properties$.MODULE$.sourceEncoding();
    }

    public static String versionNumberString()
    {
        return Properties$.MODULE$.versionNumberString();
    }

    public static Option scalaPropOrNone(String s)
    {
        return Properties$.MODULE$.scalaPropOrNone(s);
    }

    public static String scalaPropOrEmpty(String s)
    {
        return Properties$.MODULE$.scalaPropOrEmpty(s);
    }

    public static String scalaPropOrElse(String s, String s1)
    {
        return Properties$.MODULE$.scalaPropOrElse(s, s1);
    }

    public static Option envOrNone(String s)
    {
        return Properties$.MODULE$.envOrNone(s);
    }

    public static String envOrElse(String s, String s1)
    {
        return Properties$.MODULE$.envOrElse(s, s1);
    }

    public static String clearProp(String s)
    {
        return Properties$.MODULE$.clearProp(s);
    }

    public static String setProp(String s, String s1)
    {
        return Properties$.MODULE$.setProp(s, s1);
    }

    public static boolean propOrFalse(String s)
    {
        return Properties$.MODULE$.propOrFalse(s);
    }

    public static Option propOrNone(String s)
    {
        return Properties$.MODULE$.propOrNone(s);
    }

    public static String propOrNull(String s)
    {
        return Properties$.MODULE$.propOrNull(s);
    }

    public static String propOrEmpty(String s)
    {
        return Properties$.MODULE$.propOrEmpty(s);
    }

    public static String propOrElse(String s, String s1)
    {
        return Properties$.MODULE$.propOrElse(s, s1);
    }

    public static boolean propIsSetTo(String s, String s1)
    {
        return Properties$.MODULE$.propIsSetTo(s, s1);
    }

    public static boolean propIsSet(String s)
    {
        return Properties$.MODULE$.propIsSet(s);
    }

    public static void scala$util$PropertiesTrait$_setter_$copyrightString_$eq(String s)
    {
        Properties$.MODULE$.scala$util$PropertiesTrait$_setter_$copyrightString_$eq(s);
    }

    public static void scala$util$PropertiesTrait$_setter_$versionString_$eq(String s)
    {
        Properties$.MODULE$.scala$util$PropertiesTrait$_setter_$versionString_$eq(s);
    }

    public static void scala$util$PropertiesTrait$_setter_$developmentVersion_$eq(Option option)
    {
        Properties$.MODULE$.scala$util$PropertiesTrait$_setter_$developmentVersion_$eq(option);
    }

    public static void scala$util$PropertiesTrait$_setter_$releaseVersion_$eq(Option option)
    {
        Properties$.MODULE$.scala$util$PropertiesTrait$_setter_$releaseVersion_$eq(option);
    }

    public static void scala$util$PropertiesTrait$_setter_$propFilename_$eq(String s)
    {
        Properties$.MODULE$.scala$util$PropertiesTrait$_setter_$propFilename_$eq(s);
    }

    public static String copyrightString()
    {
        return Properties$.MODULE$.copyrightString();
    }

    public static String versionString()
    {
        return Properties$.MODULE$.versionString();
    }

    public static Option developmentVersion()
    {
        return Properties$.MODULE$.developmentVersion();
    }

    public static Option releaseVersion()
    {
        return Properties$.MODULE$.releaseVersion();
    }

    public static java.util.Properties scalaProps()
    {
        return Properties$.MODULE$.scalaProps();
    }

    public static String propFilename()
    {
        return Properties$.MODULE$.propFilename();
    }

    public static java.util.jar.Attributes.Name ScalaCompilerVersion()
    {
        return Properties$.MODULE$.ScalaCompilerVersion();
    }
}
