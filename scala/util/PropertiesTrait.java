// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Properties.scala

package scala.util;

import java.io.InputStream;
import java.util.Properties;
import scala.*;
import scala.runtime.*;

public interface PropertiesTrait
{

    public abstract void scala$util$PropertiesTrait$_setter_$propFilename_$eq(String s);

    public abstract void scala$util$PropertiesTrait$_setter_$releaseVersion_$eq(Option option);

    public abstract void scala$util$PropertiesTrait$_setter_$developmentVersion_$eq(Option option);

    public abstract void scala$util$PropertiesTrait$_setter_$versionString_$eq(String s);

    public abstract void scala$util$PropertiesTrait$_setter_$copyrightString_$eq(String s);

    public abstract String propCategory();

    public abstract Class pickJarBasedOn();

    public abstract String propFilename();

    public abstract Properties scalaProps();

    public abstract boolean propIsSet(String s);

    public abstract boolean propIsSetTo(String s, String s1);

    public abstract String propOrElse(String s, String s1);

    public abstract String propOrEmpty(String s);

    public abstract String propOrNull(String s);

    public abstract Option propOrNone(String s);

    public abstract boolean propOrFalse(String s);

    public abstract String setProp(String s, String s1);

    public abstract String clearProp(String s);

    public abstract String envOrElse(String s, String s1);

    public abstract Option envOrNone(String s);

    public abstract String scalaPropOrElse(String s, String s1);

    public abstract String scalaPropOrEmpty(String s);

    public abstract Option scalaPropOrNone(String s);

    public abstract Option releaseVersion();

    public abstract Option developmentVersion();

    public abstract String versionNumberString();

    public abstract String versionString();

    public abstract String copyrightString();

    public abstract String sourceEncoding();

    public abstract String sourceReader();

    public abstract String encodingString();

    public abstract String lineSeparator();

    public abstract String javaClassPath();

    public abstract String javaHome();

    public abstract String javaVendor();

    public abstract String javaVersion();

    public abstract String javaVmInfo();

    public abstract String javaVmName();

    public abstract String javaVmVendor();

    public abstract String javaVmVersion();

    public abstract String osName();

    public abstract String scalaHome();

    public abstract String tmpDir();

    public abstract String userDir();

    public abstract String userHome();

    public abstract String userName();

    public abstract boolean isWin();

    public abstract boolean isMac();

    public abstract String jdkHome();

    public abstract String versionMsg();

    public abstract String scalaCmd();

    public abstract String scalacCmd();

    public abstract boolean isJavaAtLeast(String s);

    public abstract void main(String args[]);

    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$1

/* anonymous class */
    public class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(String v)
        {
            return !v.endsWith("-SNAPSHOT");
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$2

/* anonymous class */
    public class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String v)
        {
            return v;
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$3

/* anonymous class */
    public class .anonfun._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(String v)
        {
            return v.endsWith("-SNAPSHOT");
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$4

/* anonymous class */
    public class .anonfun._cls4 extends AbstractFunction1
        implements Serializable
    {

        public final Option apply(String v)
        {
            Option option;
            return ((Option) ((option = $outer.scalaPropOrNone("version.number")).isEmpty() ? None$.MODULE$ : new Some((String)option.get())));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final PropertiesTrait $outer;

            public 
            {
                if(PropertiesTrait.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PropertiesTrait.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$scalaProps$1

/* anonymous class */
    public class .anonfun.scalaProps._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            props$1.load(stream$1);
        }

        public void apply$mcV$sp()
        {
            props$1.load(stream$1);
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final Properties props$1;
        public final InputStream stream$1;

            public 
            {
                this.props$1 = props$1;
                this.stream$1 = stream$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$scalaProps$2

/* anonymous class */
    public class .anonfun.scalaProps._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            stream$1.close();
        }

        public void apply$mcV$sp()
        {
            stream$1.close();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final InputStream stream$1;

            public 
            {
                this.stream$1 = stream$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/PropertiesTrait$$anonfun$isJavaAtLeast$1

/* anonymous class */
    public class .anonfun.isJavaAtLeast._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(String x$1)
        {
            return $outer.javaVersion().startsWith(x$1);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((String)v1));
        }

        public static final long serialVersionUID = 0L;
        private final PropertiesTrait $outer;

            public 
            {
                if(PropertiesTrait.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PropertiesTrait.this;
                    super();
                    return;
                }
            }
    }

}
