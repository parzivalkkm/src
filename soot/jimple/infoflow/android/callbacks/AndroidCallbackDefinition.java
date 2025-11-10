// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidCallbackDefinition.java

package soot.jimple.infoflow.android.callbacks;

import soot.SootMethod;
import soot.jimple.infoflow.callbacks.CallbackDefinition;

public class AndroidCallbackDefinition extends CallbackDefinition
{
    public static final class CallbackType extends Enum
    {

        public static CallbackType[] values()
        {
            return (CallbackType[])$VALUES.clone();
        }

        public static CallbackType valueOf(String name)
        {
            return (CallbackType)Enum.valueOf(soot/jimple/infoflow/android/callbacks/AndroidCallbackDefinition$CallbackType, name);
        }

        public static final CallbackType Widget;
        public static final CallbackType Default;
        private static final CallbackType $VALUES[];

        static 
        {
            Widget = new CallbackType("Widget", 0);
            Default = new CallbackType("Default", 1);
            $VALUES = (new CallbackType[] {
                Widget, Default
            });
        }

        private CallbackType(String s, int i)
        {
            super(s, i);
        }
    }


    public AndroidCallbackDefinition(SootMethod targetMethod, SootMethod parentMethod, CallbackType callbackType)
    {
        super(targetMethod, parentMethod);
        this.callbackType = callbackType;
    }

    public CallbackType getCallbackType()
    {
        return callbackType;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (callbackType != null ? callbackType.hashCode() : 0);
        result = 31 * result + (targetMethod != null ? targetMethod.hashCode() : 0);
        result = 31 * result + (parentMethod != null ? parentMethod.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AndroidCallbackDefinition other = (AndroidCallbackDefinition)obj;
        if(callbackType != other.callbackType)
            return false;
        if(targetMethod == null)
        {
            if(other.targetMethod != null)
                return false;
        } else
        if(!targetMethod.equals(other.targetMethod))
            return false;
        if(parentMethod == null)
        {
            if(other.parentMethod != null)
                return false;
        } else
        if(!parentMethod.equals(other.parentMethod))
            return false;
        return true;
    }

    public String toString()
    {
        return targetMethod.toString();
    }

    private final CallbackType callbackType;
}
