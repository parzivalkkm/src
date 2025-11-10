// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidEntryPointConstants.java

package soot.jimple.infoflow.android.entryPointCreators;

import java.util.Arrays;
import java.util.List;

public class AndroidEntryPointConstants
{

    public static List getActivityLifecycleMethods()
    {
        return activityMethodList;
    }

    public static List getServiceLifecycleMethods()
    {
        return serviceMethodList;
    }

    public static List getFragmentLifecycleMethods()
    {
        return fragmentMethodList;
    }

    public static List getGCMIntentServiceMethods()
    {
        return gcmIntentServiceMethodList;
    }

    public static List getGCMListenerServiceMethods()
    {
        return gcmListenerServiceMethodList;
    }

    public static List getHostApduServiceMethods()
    {
        return hostApduServiceMethodList;
    }

    public static List getBroadcastLifecycleMethods()
    {
        return broadcastMethodList;
    }

    public static List getContentproviderLifecycleMethods()
    {
        return contentProviderMethodList;
    }

    public static List getApplicationLifecycleMethods()
    {
        return applicationMethodList;
    }

    public static List getActivityLifecycleCallbackMethods()
    {
        return activityLifecycleMethodList;
    }

    public static List getComponentCallbackMethods()
    {
        return componentCallbackMethodList;
    }

    public static List getComponentCallback2Methods()
    {
        return componentCallback2MethodList;
    }

    public static List getServiceConnectionMethods()
    {
        return serviceConnectionMethodList;
    }

    public static boolean isLifecycleClass(String className)
    {
        return className.equals("android.app.Activity") || className.equals("android.app.Service") || className.equals("android.app.Fragment") || className.equals("android.content.BroadcastReceiver") || className.equals("android.content.ContentProvider") || className.equals("android.app.Application") || className.equals("android.support.v4.app.AppCompatActivity") || className.equals("android.support.v7.app.AppCompatActivity") || className.equals("androidx.appcompat.app.AppCompatActivity");
    }

    private AndroidEntryPointConstants()
    {
    }

    public static boolean isLifecycleSubsignature(String subsig)
    {
        return activityMethodList.contains(subsig) || serviceMethodList.contains(subsig) || fragmentMethodList.contains(subsig) || gcmIntentServiceMethodList.contains(subsig) || gcmListenerServiceMethodList.contains(subsig) || hostApduServiceMethodList.contains(subsig) || broadcastMethodList.contains(subsig) || contentProviderMethodList.contains(subsig) || applicationMethodList.contains(subsig) || activityLifecycleMethodList.contains(subsig) || componentCallbackMethodList.contains(subsig) || componentCallback2MethodList.contains(subsig) || serviceConnectionMethodList.contains(subsig);
    }

    public static final String ACTIVITYCLASS = "android.app.Activity";
    public static final String SERVICECLASS = "android.app.Service";
    public static final String GCMBASEINTENTSERVICECLASS = "com.google.android.gcm.GCMBaseIntentService";
    public static final String GCMLISTENERSERVICECLASS = "com.google.android.gms.gcm.GcmListenerService";
    public static final String HOSTAPDUSERVICECLASS = "android.nfc.cardemulation.HostApduService";
    public static final String BROADCASTRECEIVERCLASS = "android.content.BroadcastReceiver";
    public static final String CONTENTPROVIDERCLASS = "android.content.ContentProvider";
    public static final String APPLICATIONCLASS = "android.app.Application";
    public static final String FRAGMENTCLASS = "android.app.Fragment";
    public static final String SUPPORTFRAGMENTCLASS = "android.support.v4.app.Fragment";
    public static final String ANDROIDXFRAGMENTCLASS = "androidx.fragment.app.Fragment";
    public static final String SERVICECONNECTIONINTERFACE = "android.content.ServiceConnection";
    public static final String MAPACTIVITYCLASS = "com.google.android.maps.MapActivity";
    public static final String APPCOMPATACTIVITYCLASS_V4 = "android.support.v4.app.AppCompatActivity";
    public static final String APPCOMPATACTIVITYCLASS_V7 = "android.support.v7.app.AppCompatActivity";
    public static final String APPCOMPATACTIVITYCLASS_X = "androidx.appcompat.app.AppCompatActivity";
    public static final String ACTIVITY_ONCREATE = "void onCreate(android.os.Bundle)";
    public static final String ACTIVITY_ONSTART = "void onStart()";
    public static final String ACTIVITY_ONRESTOREINSTANCESTATE = "void onRestoreInstanceState(android.os.Bundle)";
    public static final String ACTIVITY_ONPOSTCREATE = "void onPostCreate(android.os.Bundle)";
    public static final String ACTIVITY_ONRESUME = "void onResume()";
    public static final String ACTIVITY_ONPOSTRESUME = "void onPostResume()";
    public static final String ACTIVITY_ONCREATEDESCRIPTION = "java.lang.CharSequence onCreateDescription()";
    public static final String ACTIVITY_ONSAVEINSTANCESTATE = "void onSaveInstanceState(android.os.Bundle)";
    public static final String ACTIVITY_ONPAUSE = "void onPause()";
    public static final String ACTIVITY_ONSTOP = "void onStop()";
    public static final String ACTIVITY_ONRESTART = "void onRestart()";
    public static final String ACTIVITY_ONDESTROY = "void onDestroy()";
    public static final String ACTIVITY_ONATTACHFRAGMENT = "void onAttachFragment(android.app.Fragment)";
    public static final String SERVICE_ONCREATE = "void onCreate()";
    public static final String SERVICE_ONSTART1 = "void onStart(android.content.Intent,int)";
    public static final String SERVICE_ONSTART2 = "int onStartCommand(android.content.Intent,int,int)";
    public static final String SERVICE_ONBIND = "android.os.IBinder onBind(android.content.Intent)";
    public static final String SERVICE_ONREBIND = "void onRebind(android.content.Intent)";
    public static final String SERVICE_ONUNBIND = "boolean onUnbind(android.content.Intent)";
    public static final String SERVICE_ONDESTROY = "void onDestroy()";
    public static final String GCMINTENTSERVICE_ONDELETEDMESSAGES = "void onDeletedMessages(android.content.Context,int)";
    public static final String GCMINTENTSERVICE_ONERROR = "void onError(android.content.Context,java.lang.String)";
    public static final String GCMINTENTSERVICE_ONMESSAGE = "void onMessage(android.content.Context,android.content.Intent)";
    public static final String GCMINTENTSERVICE_ONRECOVERABLEERROR = "void onRecoverableError(android.content.Context,java.lang.String)";
    public static final String GCMINTENTSERVICE_ONREGISTERED = "void onRegistered(android.content.Context,java.lang.String)";
    public static final String GCMINTENTSERVICE_ONUNREGISTERED = "void onUnregistered(android.content.Context,java.lang.String)";
    public static final String GCMLISTENERSERVICE_ONDELETEDMESSAGES = "void onDeletedMessages()";
    public static final String GCMLISTENERSERVICE_ONMESSAGERECEIVED = "void onMessageReceived(java.lang.String,android.os.Bundle)";
    public static final String GCMLISTENERSERVICE_ONMESSAGESENT = "void onMessageSent(java.lang.String)";
    public static final String GCMLISTENERSERVICE_ONSENDERROR = "void onSendError(java.lang.String,java.lang.String)";
    public static final String HOSTAPDUSERVICE_PROCESSCOMMANDAPDU = "byte[] processCommandApdu(byte[],android.os.Bundle)";
    public static final String HOSTAPDUSERVICE_ONDEACTIVATED = "void onDeactivated(int)";
    public static final String FRAGMENT_ONCREATE = "void onCreate(android.os.Bundle)";
    public static final String FRAGMENT_ONATTACH = "void onAttach(android.app.Activity)";
    public static final String FRAGMENT_ONCREATEVIEW = "android.view.View onCreateView(android.view.LayoutInflater,android.view.ViewGroup,android.os.Bundle)";
    public static final String FRAGMENT_ONVIEWCREATED = "void onViewCreated(android.view.View,android.os.Bundle)";
    public static final String FRAGMENT_ONSTART = "void onStart()";
    public static final String FRAGMENT_ONACTIVITYCREATED = "void onActivityCreated(android.os.Bundle)";
    public static final String FRAGMENT_ONVIEWSTATERESTORED = "void onViewStateRestored(android.app.Activity)";
    public static final String FRAGMENT_ONRESUME = "void onResume()";
    public static final String FRAGMENT_ONPAUSE = "void onPause()";
    public static final String FRAGMENT_ONSTOP = "void onStop()";
    public static final String FRAGMENT_ONDESTROYVIEW = "void onDestroyView()";
    public static final String FRAGMENT_ONDESTROY = "void onDestroy()";
    public static final String FRAGMENT_ONDETACH = "void onDetach()";
    public static final String FRAGMENT_ONSAVEINSTANCESTATE = "void onSaveInstanceState(android.os.Bundle)";
    public static final String BROADCAST_ONRECEIVE = "void onReceive(android.content.Context,android.content.Intent)";
    public static final String CONTENTPROVIDER_ONCREATE = "boolean onCreate()";
    public static final String CONTENTPROVIDER_INSERT = "android.net.Uri insert(android.net.Uri,android.content.ContentValues)";
    public static final String CONTENTPROVIDER_QUERY = "android.database.Cursor query(android.net.Uri,java.lang.String[],java.lang.String,java.lang.String[],java.lang.String)";
    public static final String CONTENTPROVIDER_UPDATE = "int update(android.net.Uri,android.content.ContentValues,java.lang.String,java.lang.String[])";
    public static final String CONTENTPROVIDER_DELETE = "int delete(android.net.Uri,java.lang.String,java.lang.String[])";
    public static final String CONTENTPROVIDER_GETTYPE = "java.lang.String getType(android.net.Uri)";
    public static final String APPLICATION_ONCREATE = "void onCreate()";
    public static final String APPLICATION_ONTERMINATE = "void onTerminate()";
    public static final String SERVICECONNECTION_ONSERVICECONNECTED = "void onServiceConnected(android.content.ComponentName,android.os.IBinder)";
    public static final String SERVICECONNECTION_ONSERVICEDISCONNECTED = "void onServiceDisconnected(android.content.ComponentName)";
    public static final String ACTIVITYLIFECYCLECALLBACKSINTERFACE = "android.app.Application$ActivityLifecycleCallbacks";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYSTARTED = "void onActivityStarted(android.app.Activity)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYSTOPPED = "void onActivityStopped(android.app.Activity)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYSAVEINSTANCESTATE = "void onActivitySaveInstanceState(android.app.Activity,android.os.Bundle)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYRESUMED = "void onActivityResumed(android.app.Activity)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYPAUSED = "void onActivityPaused(android.app.Activity)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYDESTROYED = "void onActivityDestroyed(android.app.Activity)";
    public static final String ACTIVITYLIFECYCLECALLBACK_ONACTIVITYCREATED = "void onActivityCreated(android.app.Activity,android.os.Bundle)";
    public static final String COMPONENTCALLBACKSINTERFACE = "android.content.ComponentCallbacks";
    public static final String COMPONENTCALLBACKS_ONLOWMEMORY = "void onLowMemory()";
    public static final String COMPONENTCALLBACKS_ONCONFIGURATIONCHANGED = "void onConfigurationChanged(android.content.res.Configuration)";
    public static final String COMPONENTCALLBACKS2INTERFACE = "android.content.ComponentCallbacks2";
    public static final String COMPONENTCALLBACKS2_ONTRIMMEMORY = "void onTrimMemory(int)";
    private static final String activityMethods[] = {
        "void onCreate(android.os.Bundle)", "void onDestroy()", "void onPause()", "void onRestart()", "void onResume()", "void onStart()", "void onStop()", "void onSaveInstanceState(android.os.Bundle)", "void onRestoreInstanceState(android.os.Bundle)", "java.lang.CharSequence onCreateDescription()", 
        "void onPostCreate(android.os.Bundle)", "void onPostResume()", "void onAttachFragment(android.app.Fragment)"
    };
    private static final List activityMethodList = Arrays.asList(activityMethods);
    private static final String serviceMethods[] = {
        "void onCreate()", "void onDestroy()", "void onStart(android.content.Intent,int)", "int onStartCommand(android.content.Intent,int,int)", "android.os.IBinder onBind(android.content.Intent)", "void onRebind(android.content.Intent)", "boolean onUnbind(android.content.Intent)"
    };
    private static final List serviceMethodList = Arrays.asList(serviceMethods);
    private static final String fragmentMethods[] = {
        "void onCreate(android.os.Bundle)", "void onDestroy()", "void onPause()", "void onAttach(android.app.Activity)", "void onDestroyView()", "void onResume()", "void onStart()", "void onStop()", "android.view.View onCreateView(android.view.LayoutInflater,android.view.ViewGroup,android.os.Bundle)", "void onActivityCreated(android.os.Bundle)", 
        "void onViewStateRestored(android.app.Activity)", "void onDetach()", "void onSaveInstanceState(android.os.Bundle)", "void onViewCreated(android.view.View,android.os.Bundle)"
    };
    private static final List fragmentMethodList = Arrays.asList(fragmentMethods);
    private static final String gcmIntentServiceMethods[] = {
        "void onDeletedMessages(android.content.Context,int)", "void onError(android.content.Context,java.lang.String)", "void onMessage(android.content.Context,android.content.Intent)", "void onRecoverableError(android.content.Context,java.lang.String)", "void onRegistered(android.content.Context,java.lang.String)", "void onUnregistered(android.content.Context,java.lang.String)"
    };
    private static final List gcmIntentServiceMethodList = Arrays.asList(gcmIntentServiceMethods);
    private static final String gcmListenerServiceMethods[] = {
        "void onDeletedMessages()", "void onMessageReceived(java.lang.String,android.os.Bundle)", "void onMessageSent(java.lang.String)", "void onSendError(java.lang.String,java.lang.String)"
    };
    private static final List gcmListenerServiceMethodList = Arrays.asList(gcmListenerServiceMethods);
    private static final String hostApduServiceMethods[] = {
        "byte[] processCommandApdu(byte[],android.os.Bundle)", "void onDeactivated(int)"
    };
    private static final List hostApduServiceMethodList = Arrays.asList(hostApduServiceMethods);
    private static final String broadcastMethods[] = {
        "void onReceive(android.content.Context,android.content.Intent)"
    };
    private static final List broadcastMethodList = Arrays.asList(broadcastMethods);
    private static final String contentproviderMethods[] = {
        "boolean onCreate()", "int delete(android.net.Uri,java.lang.String,java.lang.String[])", "java.lang.String getType(android.net.Uri)", "android.net.Uri insert(android.net.Uri,android.content.ContentValues)", "android.database.Cursor query(android.net.Uri,java.lang.String[],java.lang.String,java.lang.String[],java.lang.String)", "int update(android.net.Uri,android.content.ContentValues,java.lang.String,java.lang.String[])"
    };
    private static final List contentProviderMethodList = Arrays.asList(contentproviderMethods);
    private static final String applicationMethods[] = {
        "void onCreate()", "void onTerminate()"
    };
    private static final List applicationMethodList = Arrays.asList(applicationMethods);
    private static final String activityLifecycleMethods[] = {
        "void onActivityStarted(android.app.Activity)", "void onActivityStopped(android.app.Activity)", "void onActivitySaveInstanceState(android.app.Activity,android.os.Bundle)", "void onActivityResumed(android.app.Activity)", "void onActivityPaused(android.app.Activity)", "void onActivityDestroyed(android.app.Activity)", "void onActivityCreated(android.app.Activity,android.os.Bundle)"
    };
    private static final List activityLifecycleMethodList = Arrays.asList(activityLifecycleMethods);
    private static final String componentCallbackMethods[] = {
        "void onConfigurationChanged(android.content.res.Configuration)", "void onLowMemory()"
    };
    private static final List componentCallbackMethodList = Arrays.asList(componentCallbackMethods);
    public static final String componentCallback2Methods[] = {
        "void onTrimMemory(int)"
    };
    public static final List componentCallback2MethodList = Arrays.asList(componentCallback2Methods);
    private static final String serviceConnectionMethods[] = {
        "void onServiceConnected(android.content.ComponentName,android.os.IBinder)", "void onServiceDisconnected(android.content.ComponentName)"
    };
    private static final List serviceConnectionMethodList = Arrays.asList(serviceConnectionMethods);

}
