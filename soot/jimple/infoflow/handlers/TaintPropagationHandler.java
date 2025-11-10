// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaintPropagationHandler.java

package soot.jimple.infoflow.handlers;

import java.util.Set;
import soot.Unit;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

public interface TaintPropagationHandler
{
    public static final class FlowFunctionType extends Enum
    {

        public static FlowFunctionType[] values()
        {
            return (FlowFunctionType[])$VALUES.clone();
        }

        public static FlowFunctionType valueOf(String name)
        {
            return (FlowFunctionType)Enum.valueOf(soot/jimple/infoflow/handlers/TaintPropagationHandler$FlowFunctionType, name);
        }

        public static final FlowFunctionType NormalFlowFunction;
        public static final FlowFunctionType CallFlowFunction;
        public static final FlowFunctionType CallToReturnFlowFunction;
        public static final FlowFunctionType ReturnFlowFunction;
        private static final FlowFunctionType $VALUES[];

        static 
        {
            NormalFlowFunction = new FlowFunctionType("NormalFlowFunction", 0);
            CallFlowFunction = new FlowFunctionType("CallFlowFunction", 1);
            CallToReturnFlowFunction = new FlowFunctionType("CallToReturnFlowFunction", 2);
            ReturnFlowFunction = new FlowFunctionType("ReturnFlowFunction", 3);
            $VALUES = (new FlowFunctionType[] {
                NormalFlowFunction, CallFlowFunction, CallToReturnFlowFunction, ReturnFlowFunction
            });
        }

        private FlowFunctionType(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract void notifyFlowIn(Unit unit, Abstraction abstraction, InfoflowManager infoflowmanager, FlowFunctionType flowfunctiontype);

    public abstract Set notifyFlowOut(Unit unit, Abstraction abstraction, Abstraction abstraction1, Set set, InfoflowManager infoflowmanager, FlowFunctionType flowfunctiontype);
}
