// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidEntryPointUtils.java

package soot.jimple.infoflow.android.entryPointCreators;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.infoflow.util.SystemClassHandler;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators:
//            AndroidEntryPointConstants

public class AndroidEntryPointUtils
{
    public static final class ComponentType extends Enum
    {

        public static ComponentType[] values()
        {
            return (ComponentType[])$VALUES.clone();
        }

        public static ComponentType valueOf(String name)
        {
            return (ComponentType)Enum.valueOf(soot/jimple/infoflow/android/entryPointCreators/AndroidEntryPointUtils$ComponentType, name);
        }

        public static final ComponentType Application;
        public static final ComponentType Activity;
        public static final ComponentType Service;
        public static final ComponentType Fragment;
        public static final ComponentType BroadcastReceiver;
        public static final ComponentType ContentProvider;
        public static final ComponentType GCMBaseIntentService;
        public static final ComponentType GCMListenerService;
        public static final ComponentType HostApduService;
        public static final ComponentType ServiceConnection;
        public static final ComponentType Plain;
        private static final ComponentType $VALUES[];

        static 
        {
            Application = new ComponentType("Application", 0);
            Activity = new ComponentType("Activity", 1);
            Service = new ComponentType("Service", 2);
            Fragment = new ComponentType("Fragment", 3);
            BroadcastReceiver = new ComponentType("BroadcastReceiver", 4);
            ContentProvider = new ComponentType("ContentProvider", 5);
            GCMBaseIntentService = new ComponentType("GCMBaseIntentService", 6);
            GCMListenerService = new ComponentType("GCMListenerService", 7);
            HostApduService = new ComponentType("HostApduService", 8);
            ServiceConnection = new ComponentType("ServiceConnection", 9);
            Plain = new ComponentType("Plain", 10);
            $VALUES = (new ComponentType[] {
                Application, Activity, Service, Fragment, BroadcastReceiver, ContentProvider, GCMBaseIntentService, GCMListenerService, HostApduService, ServiceConnection, 
                Plain
            });
        }

        private ComponentType(String s, int i)
        {
            super(s, i);
        }
    }


    public AndroidEntryPointUtils()
    {
        componentTypeCache = new HashMap();
        osClassApplication = Scene.v().getSootClassUnsafe("android.app.Application");
        osClassActivity = Scene.v().getSootClassUnsafe("android.app.Activity");
        osClassService = Scene.v().getSootClassUnsafe("android.app.Service");
        osClassFragment = Scene.v().getSootClassUnsafe("android.app.Fragment");
        osClassSupportFragment = Scene.v().getSootClassUnsafe("android.support.v4.app.Fragment");
        osClassAndroidXFragment = Scene.v().getSootClassUnsafe("androidx.fragment.app.Fragment");
        osClassBroadcastReceiver = Scene.v().getSootClassUnsafe("android.content.BroadcastReceiver");
        osClassContentProvider = Scene.v().getSootClassUnsafe("android.content.ContentProvider");
        osClassGCMBaseIntentService = Scene.v().getSootClassUnsafe("com.google.android.gcm.GCMBaseIntentService");
        osClassGCMListenerService = Scene.v().getSootClassUnsafe("com.google.android.gms.gcm.GcmListenerService");
        osClassHostApduService = Scene.v().getSootClassUnsafe("android.nfc.cardemulation.HostApduService");
        osInterfaceServiceConnection = Scene.v().getSootClassUnsafe("android.content.ServiceConnection");
        osClassMapActivity = Scene.v().getSootClassUnsafe("com.google.android.maps.MapActivity");
    }

    public ComponentType getComponentType(SootClass currentClass)
    {
        if(componentTypeCache.containsKey(currentClass))
            return (ComponentType)componentTypeCache.get(currentClass);
        ComponentType ctype = ComponentType.Plain;
        FastHierarchy fh = Scene.v().getOrMakeFastHierarchy();
        if(fh != null)
        {
            if(osClassFragment != null && Scene.v().getOrMakeFastHierarchy().canStoreType(currentClass.getType(), osClassFragment.getType()))
                ctype = ComponentType.Fragment;
            else
            if(osClassSupportFragment != null && fh.canStoreType(currentClass.getType(), osClassSupportFragment.getType()))
                ctype = ComponentType.Fragment;
            else
            if(osClassAndroidXFragment != null && fh.canStoreType(currentClass.getType(), osClassAndroidXFragment.getType()))
                ctype = ComponentType.Fragment;
            else
            if(osClassGCMBaseIntentService != null && fh.canStoreType(currentClass.getType(), osClassGCMBaseIntentService.getType()))
                ctype = ComponentType.GCMBaseIntentService;
            else
            if(osClassGCMListenerService != null && fh.canStoreType(currentClass.getType(), osClassGCMListenerService.getType()))
                ctype = ComponentType.GCMListenerService;
            else
            if(osClassHostApduService != null && fh.canStoreType(currentClass.getType(), osClassHostApduService.getType()))
                ctype = ComponentType.HostApduService;
            else
            if(osInterfaceServiceConnection != null && fh.canStoreType(currentClass.getType(), osInterfaceServiceConnection.getType()))
                ctype = ComponentType.ServiceConnection;
            else
            if(osClassMapActivity != null && fh.canStoreType(currentClass.getType(), osClassMapActivity.getType()))
                ctype = ComponentType.Activity;
            else
            if(osClassApplication != null && fh.canStoreType(currentClass.getType(), osClassApplication.getType()))
                ctype = ComponentType.Application;
            else
            if(osClassService != null && fh.canStoreType(currentClass.getType(), osClassService.getType()))
                ctype = ComponentType.Service;
            else
            if(osClassActivity != null && fh.canStoreType(currentClass.getType(), osClassActivity.getType()))
                ctype = ComponentType.Activity;
            else
            if(osClassBroadcastReceiver != null && fh.canStoreType(currentClass.getType(), osClassBroadcastReceiver.getType()))
                ctype = ComponentType.BroadcastReceiver;
            else
            if(osClassContentProvider != null && fh.canStoreType(currentClass.getType(), osClassContentProvider.getType()))
                ctype = ComponentType.ContentProvider;
        } else
        {
            logger.warn(String.format("No FastHierarchy, assuming %s is a plain class", new Object[] {
                currentClass.getName()
            }));
        }
        componentTypeCache.put(currentClass, ctype);
        return ctype;
    }

    public boolean isApplicationClass(SootClass clazz)
    {
        return osClassApplication != null && Scene.v().getOrMakeFastHierarchy().canStoreType(clazz.getType(), osClassApplication.getType());
    }

    public boolean isEntryPointMethod(SootMethod method)
    {
        if(method == null)
            throw new IllegalArgumentException("Given method is null");
        ComponentType componentType = getComponentType(method.getDeclaringClass());
        String subsignature = method.getSubSignature();
        if(componentType == ComponentType.Activity && AndroidEntryPointConstants.getActivityLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.Service && AndroidEntryPointConstants.getServiceLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.Application && AndroidEntryPointConstants.getApplicationLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.Fragment && AndroidEntryPointConstants.getFragmentLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.BroadcastReceiver && AndroidEntryPointConstants.getBroadcastLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.ContentProvider && AndroidEntryPointConstants.getContentproviderLifecycleMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.GCMBaseIntentService && AndroidEntryPointConstants.getGCMIntentServiceMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.GCMListenerService && AndroidEntryPointConstants.getGCMListenerServiceMethods().contains(subsignature))
            return true;
        if(componentType == ComponentType.ServiceConnection && AndroidEntryPointConstants.getServiceConnectionMethods().contains(subsignature))
            return true;
        return componentType == ComponentType.HostApduService && AndroidEntryPointConstants.getHostApduServiceMethods().contains(subsignature);
    }

    public Collection getLifecycleMethods(SootClass sc)
    {
        return getLifecycleMethods(getComponentType(sc), sc);
    }

    public static Collection getLifecycleMethods(ComponentType componentType, SootClass sc)
    {
        static class _cls1
        {

            static final int $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[];

            static 
            {
                $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType = new int[ComponentType.values().length];
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.Activity.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.Service.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.Application.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.BroadcastReceiver.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.Fragment.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.ContentProvider.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.GCMBaseIntentService.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.GCMListenerService.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.ServiceConnection.ordinal()] = 9;
                }
                catch(NoSuchFieldError nosuchfielderror8) { }
                try
                {
                    $SwitchMap$soot$jimple$infoflow$android$entryPointCreators$AndroidEntryPointUtils$ComponentType[ComponentType.Plain.ordinal()] = 10;
                }
                catch(NoSuchFieldError nosuchfielderror9) { }
            }
        }

        switch(_cls1..SwitchMap.soot.jimple.infoflow.android.entryPointCreators.AndroidEntryPointUtils.ComponentType[componentType.ordinal()])
        {
        case 1: // '\001'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getActivityLifecycleMethods());

        case 2: // '\002'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getServiceLifecycleMethods());

        case 3: // '\003'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getApplicationLifecycleMethods());

        case 4: // '\004'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getBroadcastLifecycleMethods());

        case 5: // '\005'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getFragmentLifecycleMethods());

        case 6: // '\006'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getContentproviderLifecycleMethods());

        case 7: // '\007'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getGCMIntentServiceMethods());

        case 8: // '\b'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getGCMListenerServiceMethods());

        case 9: // '\t'
            return getLifecycleMethods(sc, AndroidEntryPointConstants.getServiceConnectionMethods());

        case 10: // '\n'
            return Collections.emptySet();
        }
        return Collections.emptySet();
    }

    private static Collection getLifecycleMethods(SootClass sc, List methods)
    {
        Set lifecycleMethods = new HashSet();
label0:
        for(SootClass currentClass = sc; currentClass != null; currentClass = currentClass.hasSuperclass() ? currentClass.getSuperclass() : null)
        {
            Iterator iterator = methods.iterator();
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                String sig = (String)iterator.next();
                SootMethod sm = currentClass.getMethodUnsafe(sig);
                if(sm != null && !SystemClassHandler.v().isClassInSystemPackage(sm.getDeclaringClass().getName()))
                    lifecycleMethods.add(sm);
            } while(true);
        }

        return lifecycleMethods;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/android/entryPointCreators/AndroidEntryPointUtils);
    private Map componentTypeCache;
    private SootClass osClassApplication;
    private SootClass osClassActivity;
    private SootClass osClassMapActivity;
    private SootClass osClassService;
    private SootClass osClassFragment;
    private SootClass osClassSupportFragment;
    private SootClass osClassAndroidXFragment;
    private SootClass osClassBroadcastReceiver;
    private SootClass osClassContentProvider;
    private SootClass osClassGCMBaseIntentService;
    private SootClass osClassGCMListenerService;
    private SootClass osClassHostApduService;
    private SootClass osInterfaceServiceConnection;

}
