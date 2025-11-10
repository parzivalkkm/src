// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstSwitch.java

package soot.baf;

import soot.util.Switch;

// Referenced classes of package soot.baf:
//            ReturnVoidInst, ReturnInst, NopInst, GotoInst, 
//            JSRInst, PushInst, PopInst, IdentityInst, 
//            StoreInst, LoadInst, ArrayWriteInst, ArrayReadInst, 
//            IfNullInst, IfNonNullInst, IfEqInst, IfNeInst, 
//            IfGtInst, IfGeInst, IfLtInst, IfLeInst, 
//            IfCmpEqInst, IfCmpNeInst, IfCmpGtInst, IfCmpGeInst, 
//            IfCmpLtInst, IfCmpLeInst, StaticGetInst, StaticPutInst, 
//            FieldGetInst, FieldPutInst, InstanceCastInst, InstanceOfInst, 
//            PrimitiveCastInst, DynamicInvokeInst, StaticInvokeInst, VirtualInvokeInst, 
//            InterfaceInvokeInst, SpecialInvokeInst, ThrowInst, AddInst, 
//            AndInst, OrInst, XorInst, ArrayLengthInst, 
//            CmpInst, CmpgInst, CmplInst, DivInst, 
//            IncInst, MulInst, RemInst, SubInst, 
//            ShlInst, ShrInst, UshrInst, NewInst, 
//            NegInst, SwapInst, Dup1Inst, Dup2Inst, 
//            Dup1_x1Inst, Dup1_x2Inst, Dup2_x1Inst, Dup2_x2Inst, 
//            NewArrayInst, NewMultiArrayInst, LookupSwitchInst, TableSwitchInst, 
//            EnterMonitorInst, ExitMonitorInst

public interface InstSwitch
    extends Switch
{

    public abstract void caseReturnVoidInst(ReturnVoidInst returnvoidinst);

    public abstract void caseReturnInst(ReturnInst returninst);

    public abstract void caseNopInst(NopInst nopinst);

    public abstract void caseGotoInst(GotoInst gotoinst);

    public abstract void caseJSRInst(JSRInst jsrinst);

    public abstract void casePushInst(PushInst pushinst);

    public abstract void casePopInst(PopInst popinst);

    public abstract void caseIdentityInst(IdentityInst identityinst);

    public abstract void caseStoreInst(StoreInst storeinst);

    public abstract void caseLoadInst(LoadInst loadinst);

    public abstract void caseArrayWriteInst(ArrayWriteInst arraywriteinst);

    public abstract void caseArrayReadInst(ArrayReadInst arrayreadinst);

    public abstract void caseIfNullInst(IfNullInst ifnullinst);

    public abstract void caseIfNonNullInst(IfNonNullInst ifnonnullinst);

    public abstract void caseIfEqInst(IfEqInst ifeqinst);

    public abstract void caseIfNeInst(IfNeInst ifneinst);

    public abstract void caseIfGtInst(IfGtInst ifgtinst);

    public abstract void caseIfGeInst(IfGeInst ifgeinst);

    public abstract void caseIfLtInst(IfLtInst ifltinst);

    public abstract void caseIfLeInst(IfLeInst ifleinst);

    public abstract void caseIfCmpEqInst(IfCmpEqInst ifcmpeqinst);

    public abstract void caseIfCmpNeInst(IfCmpNeInst ifcmpneinst);

    public abstract void caseIfCmpGtInst(IfCmpGtInst ifcmpgtinst);

    public abstract void caseIfCmpGeInst(IfCmpGeInst ifcmpgeinst);

    public abstract void caseIfCmpLtInst(IfCmpLtInst ifcmpltinst);

    public abstract void caseIfCmpLeInst(IfCmpLeInst ifcmpleinst);

    public abstract void caseStaticGetInst(StaticGetInst staticgetinst);

    public abstract void caseStaticPutInst(StaticPutInst staticputinst);

    public abstract void caseFieldGetInst(FieldGetInst fieldgetinst);

    public abstract void caseFieldPutInst(FieldPutInst fieldputinst);

    public abstract void caseInstanceCastInst(InstanceCastInst instancecastinst);

    public abstract void caseInstanceOfInst(InstanceOfInst instanceofinst);

    public abstract void casePrimitiveCastInst(PrimitiveCastInst primitivecastinst);

    public abstract void caseDynamicInvokeInst(DynamicInvokeInst dynamicinvokeinst);

    public abstract void caseStaticInvokeInst(StaticInvokeInst staticinvokeinst);

    public abstract void caseVirtualInvokeInst(VirtualInvokeInst virtualinvokeinst);

    public abstract void caseInterfaceInvokeInst(InterfaceInvokeInst interfaceinvokeinst);

    public abstract void caseSpecialInvokeInst(SpecialInvokeInst specialinvokeinst);

    public abstract void caseThrowInst(ThrowInst throwinst);

    public abstract void caseAddInst(AddInst addinst);

    public abstract void caseAndInst(AndInst andinst);

    public abstract void caseOrInst(OrInst orinst);

    public abstract void caseXorInst(XorInst xorinst);

    public abstract void caseArrayLengthInst(ArrayLengthInst arraylengthinst);

    public abstract void caseCmpInst(CmpInst cmpinst);

    public abstract void caseCmpgInst(CmpgInst cmpginst);

    public abstract void caseCmplInst(CmplInst cmplinst);

    public abstract void caseDivInst(DivInst divinst);

    public abstract void caseIncInst(IncInst incinst);

    public abstract void caseMulInst(MulInst mulinst);

    public abstract void caseRemInst(RemInst reminst);

    public abstract void caseSubInst(SubInst subinst);

    public abstract void caseShlInst(ShlInst shlinst);

    public abstract void caseShrInst(ShrInst shrinst);

    public abstract void caseUshrInst(UshrInst ushrinst);

    public abstract void caseNewInst(NewInst newinst);

    public abstract void caseNegInst(NegInst neginst);

    public abstract void caseSwapInst(SwapInst swapinst);

    public abstract void caseDup1Inst(Dup1Inst dup1inst);

    public abstract void caseDup2Inst(Dup2Inst dup2inst);

    public abstract void caseDup1_x1Inst(Dup1_x1Inst dup1_x1inst);

    public abstract void caseDup1_x2Inst(Dup1_x2Inst dup1_x2inst);

    public abstract void caseDup2_x1Inst(Dup2_x1Inst dup2_x1inst);

    public abstract void caseDup2_x2Inst(Dup2_x2Inst dup2_x2inst);

    public abstract void caseNewArrayInst(NewArrayInst newarrayinst);

    public abstract void caseNewMultiArrayInst(NewMultiArrayInst newmultiarrayinst);

    public abstract void caseLookupSwitchInst(LookupSwitchInst lookupswitchinst);

    public abstract void caseTableSwitchInst(TableSwitchInst tableswitchinst);

    public abstract void caseEnterMonitorInst(EnterMonitorInst entermonitorinst);

    public abstract void caseExitMonitorInst(ExitMonitorInst exitmonitorinst);
}
