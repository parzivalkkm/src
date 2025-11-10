// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NativeMethodDriver.java

package soot.jimple.toolkits.pointer.util;

import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.toolkits.pointer.nativemethods.*;
import soot.jimple.toolkits.pointer.representations.ReferenceVariable;

// Referenced classes of package soot.jimple.toolkits.pointer.util:
//            NativeHelper

public class NativeMethodDriver
{

    public NativeMethodDriver(NativeHelper helper)
    {
        cnameToSim.put("java.lang.Object", new JavaLangObjectNative(helper));
        cnameToSim.put("java.lang.System", new JavaLangSystemNative(helper));
        cnameToSim.put("java.lang.Runtime", new JavaLangRuntimeNative(helper));
        cnameToSim.put("java.lang.Shutdown", new JavaLangShutdownNative(helper));
        cnameToSim.put("java.lang.String", new JavaLangStringNative(helper));
        cnameToSim.put("java.lang.Float", new JavaLangFloatNative(helper));
        cnameToSim.put("java.lang.Double", new JavaLangDoubleNative(helper));
        cnameToSim.put("java.lang.StrictMath", new JavaLangStrictMathNative(helper));
        cnameToSim.put("java.lang.Throwable", new JavaLangThrowableNative(helper));
        cnameToSim.put("java.lang.Class", new JavaLangClassNative(helper));
        cnameToSim.put("java.lang.Package", new JavaLangPackageNative(helper));
        cnameToSim.put("java.lang.Thread", new JavaLangThreadNative(helper));
        cnameToSim.put("java.lang.ClassLoader", new JavaLangClassLoaderNative(helper));
        cnameToSim.put("java.lang.ClassLoader$NativeLibrary", new JavaLangClassLoaderNativeLibraryNative(helper));
        cnameToSim.put("java.lang.SecurityManager", new JavaLangSecurityManagerNative(helper));
        cnameToSim.put("java.lang.reflect.Field", new JavaLangReflectFieldNative(helper));
        cnameToSim.put("java.lang.reflect.Array", new JavaLangReflectArrayNative(helper));
        cnameToSim.put("java.lang.reflect.Method", new JavaLangReflectMethodNative(helper));
        cnameToSim.put("java.lang.reflect.Constructor", new JavaLangReflectConstructorNative(helper));
        cnameToSim.put("java.lang.reflect.Proxy", new JavaLangReflectProxyNative(helper));
        cnameToSim.put("java.io.FileInputStream", new JavaIoFileInputStreamNative(helper));
        cnameToSim.put("java.io.FileOutputStream", new JavaIoFileOutputStreamNative(helper));
        cnameToSim.put("java.io.ObjectInputStream", new JavaIoObjectInputStreamNative(helper));
        cnameToSim.put("java.io.ObjectOutputStream", new JavaIoObjectOutputStreamNative(helper));
        cnameToSim.put("java.io.ObjectStreamClass", new JavaIoObjectStreamClassNative(helper));
        cnameToSim.put("java.io.FileSystem", new JavaIoFileSystemNative(helper));
        cnameToSim.put("java.io.FileDescriptor", new JavaIoFileDescriptorNative(helper));
        cnameToSim.put("java.util.ResourceBundle", new JavaUtilResourceBundleNative(helper));
        cnameToSim.put("java.util.TimeZone", new JavaUtilTimeZoneNative(helper));
        cnameToSim.put("java.util.jar.JarFile", new JavaUtilJarJarFileNative(helper));
        cnameToSim.put("java.util.zip.CRC32", new JavaUtilZipCRC32Native(helper));
        cnameToSim.put("java.util.zip.Inflater", new JavaUtilZipInflaterNative(helper));
        cnameToSim.put("java.util.zip.ZipFile", new JavaUtilZipZipFileNative(helper));
        cnameToSim.put("java.util.zip.ZipEntry", new JavaUtilZipZipEntryNative(helper));
        cnameToSim.put("java.security.AccessController", new JavaSecurityAccessControllerNative(helper));
        cnameToSim.put("java.net.InetAddress", new JavaNetInetAddressNative(helper));
        cnameToSim.put("java.net.InetAddressImpl", new JavaNetInetAddressImplNative(helper));
        cnameToSim.put("sun.misc.Signal", new SunMiscSignalNative(helper));
        cnameToSim.put("sun.misc.NativeSignalHandler", new SunMiscSignalHandlerNative(helper));
        cnameToSim.put("sun.misc.Unsafe", new SunMiscUnsafeNative(helper));
    }

    public boolean process(SootMethod method, ReferenceVariable thisVar, ReferenceVariable returnVar, ReferenceVariable params[])
    {
        String cname = method.getDeclaringClass().getName();
        NativeMethodClass clsSim = (NativeMethodClass)cnameToSim.get(cname);
        if(clsSim == null)
            return false;
        try
        {
            clsSim.simulateMethod(method, thisVar, returnVar, params);
            return true;
        }
        catch(NativeMethodNotSupportedException nativemethodnotsupportedexception)
        {
            return false;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/pointer/util/NativeMethodDriver);
    protected final HashMap cnameToSim = new HashMap(100);
    private final boolean DEBUG = false;

}
