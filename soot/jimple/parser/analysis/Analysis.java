// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Analysis.java

package soot.jimple.parser.analysis;

import soot.jimple.parser.node.*;

public interface Analysis
    extends Switch
{

    public abstract Object getIn(Node node);

    public abstract void setIn(Node node, Object obj);

    public abstract Object getOut(Node node);

    public abstract void setOut(Node node, Object obj);

    public abstract void caseStart(Start start);

    public abstract void caseAFile(AFile afile);

    public abstract void caseAAbstractModifier(AAbstractModifier aabstractmodifier);

    public abstract void caseAFinalModifier(AFinalModifier afinalmodifier);

    public abstract void caseANativeModifier(ANativeModifier anativemodifier);

    public abstract void caseAPublicModifier(APublicModifier apublicmodifier);

    public abstract void caseAProtectedModifier(AProtectedModifier aprotectedmodifier);

    public abstract void caseAPrivateModifier(APrivateModifier aprivatemodifier);

    public abstract void caseAStaticModifier(AStaticModifier astaticmodifier);

    public abstract void caseASynchronizedModifier(ASynchronizedModifier asynchronizedmodifier);

    public abstract void caseATransientModifier(ATransientModifier atransientmodifier);

    public abstract void caseAVolatileModifier(AVolatileModifier avolatilemodifier);

    public abstract void caseAStrictfpModifier(AStrictfpModifier astrictfpmodifier);

    public abstract void caseAEnumModifier(AEnumModifier aenummodifier);

    public abstract void caseAAnnotationModifier(AAnnotationModifier aannotationmodifier);

    public abstract void caseAClassFileType(AClassFileType aclassfiletype);

    public abstract void caseAInterfaceFileType(AInterfaceFileType ainterfacefiletype);

    public abstract void caseAExtendsClause(AExtendsClause aextendsclause);

    public abstract void caseAImplementsClause(AImplementsClause aimplementsclause);

    public abstract void caseAFileBody(AFileBody afilebody);

    public abstract void caseASingleNameList(ASingleNameList asinglenamelist);

    public abstract void caseAMultiNameList(AMultiNameList amultinamelist);

    public abstract void caseAClassNameSingleClassNameList(AClassNameSingleClassNameList aclassnamesingleclassnamelist);

    public abstract void caseAClassNameMultiClassNameList(AClassNameMultiClassNameList aclassnamemulticlassnamelist);

    public abstract void caseAFieldMember(AFieldMember afieldmember);

    public abstract void caseAMethodMember(AMethodMember amethodmember);

    public abstract void caseAVoidType(AVoidType avoidtype);

    public abstract void caseANovoidType(ANovoidType anovoidtype);

    public abstract void caseASingleParameterList(ASingleParameterList asingleparameterlist);

    public abstract void caseAMultiParameterList(AMultiParameterList amultiparameterlist);

    public abstract void caseAParameter(AParameter aparameter);

    public abstract void caseAThrowsClause(AThrowsClause athrowsclause);

    public abstract void caseABooleanBaseTypeNoName(ABooleanBaseTypeNoName abooleanbasetypenoname);

    public abstract void caseAByteBaseTypeNoName(AByteBaseTypeNoName abytebasetypenoname);

    public abstract void caseACharBaseTypeNoName(ACharBaseTypeNoName acharbasetypenoname);

    public abstract void caseAShortBaseTypeNoName(AShortBaseTypeNoName ashortbasetypenoname);

    public abstract void caseAIntBaseTypeNoName(AIntBaseTypeNoName aintbasetypenoname);

    public abstract void caseALongBaseTypeNoName(ALongBaseTypeNoName alongbasetypenoname);

    public abstract void caseAFloatBaseTypeNoName(AFloatBaseTypeNoName afloatbasetypenoname);

    public abstract void caseADoubleBaseTypeNoName(ADoubleBaseTypeNoName adoublebasetypenoname);

    public abstract void caseANullBaseTypeNoName(ANullBaseTypeNoName anullbasetypenoname);

    public abstract void caseABooleanBaseType(ABooleanBaseType abooleanbasetype);

    public abstract void caseAByteBaseType(AByteBaseType abytebasetype);

    public abstract void caseACharBaseType(ACharBaseType acharbasetype);

    public abstract void caseAShortBaseType(AShortBaseType ashortbasetype);

    public abstract void caseAIntBaseType(AIntBaseType aintbasetype);

    public abstract void caseALongBaseType(ALongBaseType alongbasetype);

    public abstract void caseAFloatBaseType(AFloatBaseType afloatbasetype);

    public abstract void caseADoubleBaseType(ADoubleBaseType adoublebasetype);

    public abstract void caseANullBaseType(ANullBaseType anullbasetype);

    public abstract void caseAClassNameBaseType(AClassNameBaseType aclassnamebasetype);

    public abstract void caseABaseNonvoidType(ABaseNonvoidType abasenonvoidtype);

    public abstract void caseAQuotedNonvoidType(AQuotedNonvoidType aquotednonvoidtype);

    public abstract void caseAIdentNonvoidType(AIdentNonvoidType aidentnonvoidtype);

    public abstract void caseAFullIdentNonvoidType(AFullIdentNonvoidType afullidentnonvoidtype);

    public abstract void caseAArrayBrackets(AArrayBrackets aarraybrackets);

    public abstract void caseAEmptyMethodBody(AEmptyMethodBody aemptymethodbody);

    public abstract void caseAFullMethodBody(AFullMethodBody afullmethodbody);

    public abstract void caseADeclaration(ADeclaration adeclaration);

    public abstract void caseAUnknownJimpleType(AUnknownJimpleType aunknownjimpletype);

    public abstract void caseANonvoidJimpleType(ANonvoidJimpleType anonvoidjimpletype);

    public abstract void caseALocalName(ALocalName alocalname);

    public abstract void caseASingleLocalNameList(ASingleLocalNameList asinglelocalnamelist);

    public abstract void caseAMultiLocalNameList(AMultiLocalNameList amultilocalnamelist);

    public abstract void caseALabelStatement(ALabelStatement alabelstatement);

    public abstract void caseABreakpointStatement(ABreakpointStatement abreakpointstatement);

    public abstract void caseAEntermonitorStatement(AEntermonitorStatement aentermonitorstatement);

    public abstract void caseAExitmonitorStatement(AExitmonitorStatement aexitmonitorstatement);

    public abstract void caseATableswitchStatement(ATableswitchStatement atableswitchstatement);

    public abstract void caseALookupswitchStatement(ALookupswitchStatement alookupswitchstatement);

    public abstract void caseAIdentityStatement(AIdentityStatement aidentitystatement);

    public abstract void caseAIdentityNoTypeStatement(AIdentityNoTypeStatement aidentitynotypestatement);

    public abstract void caseAAssignStatement(AAssignStatement aassignstatement);

    public abstract void caseAIfStatement(AIfStatement aifstatement);

    public abstract void caseAGotoStatement(AGotoStatement agotostatement);

    public abstract void caseANopStatement(ANopStatement anopstatement);

    public abstract void caseARetStatement(ARetStatement aretstatement);

    public abstract void caseAReturnStatement(AReturnStatement areturnstatement);

    public abstract void caseAThrowStatement(AThrowStatement athrowstatement);

    public abstract void caseAInvokeStatement(AInvokeStatement ainvokestatement);

    public abstract void caseALabelName(ALabelName alabelname);

    public abstract void caseACaseStmt(ACaseStmt acasestmt);

    public abstract void caseAConstantCaseLabel(AConstantCaseLabel aconstantcaselabel);

    public abstract void caseADefaultCaseLabel(ADefaultCaseLabel adefaultcaselabel);

    public abstract void caseAGotoStmt(AGotoStmt agotostmt);

    public abstract void caseACatchClause(ACatchClause acatchclause);

    public abstract void caseANewExpression(ANewExpression anewexpression);

    public abstract void caseACastExpression(ACastExpression acastexpression);

    public abstract void caseAInstanceofExpression(AInstanceofExpression ainstanceofexpression);

    public abstract void caseAInvokeExpression(AInvokeExpression ainvokeexpression);

    public abstract void caseAReferenceExpression(AReferenceExpression areferenceexpression);

    public abstract void caseABinopExpression(ABinopExpression abinopexpression);

    public abstract void caseAUnopExpression(AUnopExpression aunopexpression);

    public abstract void caseAImmediateExpression(AImmediateExpression aimmediateexpression);

    public abstract void caseASimpleNewExpr(ASimpleNewExpr asimplenewexpr);

    public abstract void caseAArrayNewExpr(AArrayNewExpr aarraynewexpr);

    public abstract void caseAMultiNewExpr(AMultiNewExpr amultinewexpr);

    public abstract void caseAArrayDescriptor(AArrayDescriptor aarraydescriptor);

    public abstract void caseAReferenceVariable(AReferenceVariable areferencevariable);

    public abstract void caseALocalVariable(ALocalVariable alocalvariable);

    public abstract void caseABinopBoolExpr(ABinopBoolExpr abinopboolexpr);

    public abstract void caseAUnopBoolExpr(AUnopBoolExpr aunopboolexpr);

    public abstract void caseANonstaticInvokeExpr(ANonstaticInvokeExpr anonstaticinvokeexpr);

    public abstract void caseAStaticInvokeExpr(AStaticInvokeExpr astaticinvokeexpr);

    public abstract void caseADynamicInvokeExpr(ADynamicInvokeExpr adynamicinvokeexpr);

    public abstract void caseABinopExpr(ABinopExpr abinopexpr);

    public abstract void caseAUnopExpr(AUnopExpr aunopexpr);

    public abstract void caseASpecialNonstaticInvoke(ASpecialNonstaticInvoke aspecialnonstaticinvoke);

    public abstract void caseAVirtualNonstaticInvoke(AVirtualNonstaticInvoke avirtualnonstaticinvoke);

    public abstract void caseAInterfaceNonstaticInvoke(AInterfaceNonstaticInvoke ainterfacenonstaticinvoke);

    public abstract void caseAUnnamedMethodSignature(AUnnamedMethodSignature aunnamedmethodsignature);

    public abstract void caseAMethodSignature(AMethodSignature amethodsignature);

    public abstract void caseAArrayReference(AArrayReference aarrayreference);

    public abstract void caseAFieldReference(AFieldReference afieldreference);

    public abstract void caseAIdentArrayRef(AIdentArrayRef aidentarrayref);

    public abstract void caseAQuotedArrayRef(AQuotedArrayRef aquotedarrayref);

    public abstract void caseALocalFieldRef(ALocalFieldRef alocalfieldref);

    public abstract void caseASigFieldRef(ASigFieldRef asigfieldref);

    public abstract void caseAFieldSignature(AFieldSignature afieldsignature);

    public abstract void caseAFixedArrayDescriptor(AFixedArrayDescriptor afixedarraydescriptor);

    public abstract void caseASingleArgList(ASingleArgList asinglearglist);

    public abstract void caseAMultiArgList(AMultiArgList amultiarglist);

    public abstract void caseALocalImmediate(ALocalImmediate alocalimmediate);

    public abstract void caseAConstantImmediate(AConstantImmediate aconstantimmediate);

    public abstract void caseAIntegerConstant(AIntegerConstant aintegerconstant);

    public abstract void caseAFloatConstant(AFloatConstant afloatconstant);

    public abstract void caseAStringConstant(AStringConstant astringconstant);

    public abstract void caseAClzzConstant(AClzzConstant aclzzconstant);

    public abstract void caseANullConstant(ANullConstant anullconstant);

    public abstract void caseAAndBinop(AAndBinop aandbinop);

    public abstract void caseAOrBinop(AOrBinop aorbinop);

    public abstract void caseAXorBinop(AXorBinop axorbinop);

    public abstract void caseAModBinop(AModBinop amodbinop);

    public abstract void caseACmpBinop(ACmpBinop acmpbinop);

    public abstract void caseACmpgBinop(ACmpgBinop acmpgbinop);

    public abstract void caseACmplBinop(ACmplBinop acmplbinop);

    public abstract void caseACmpeqBinop(ACmpeqBinop acmpeqbinop);

    public abstract void caseACmpneBinop(ACmpneBinop acmpnebinop);

    public abstract void caseACmpgtBinop(ACmpgtBinop acmpgtbinop);

    public abstract void caseACmpgeBinop(ACmpgeBinop acmpgebinop);

    public abstract void caseACmpltBinop(ACmpltBinop acmpltbinop);

    public abstract void caseACmpleBinop(ACmpleBinop acmplebinop);

    public abstract void caseAShlBinop(AShlBinop ashlbinop);

    public abstract void caseAShrBinop(AShrBinop ashrbinop);

    public abstract void caseAUshrBinop(AUshrBinop aushrbinop);

    public abstract void caseAPlusBinop(APlusBinop aplusbinop);

    public abstract void caseAMinusBinop(AMinusBinop aminusbinop);

    public abstract void caseAMultBinop(AMultBinop amultbinop);

    public abstract void caseADivBinop(ADivBinop adivbinop);

    public abstract void caseALengthofUnop(ALengthofUnop alengthofunop);

    public abstract void caseANegUnop(ANegUnop anegunop);

    public abstract void caseAQuotedClassName(AQuotedClassName aquotedclassname);

    public abstract void caseAIdentClassName(AIdentClassName aidentclassname);

    public abstract void caseAFullIdentClassName(AFullIdentClassName afullidentclassname);

    public abstract void caseAQuotedName(AQuotedName aquotedname);

    public abstract void caseAIdentName(AIdentName aidentname);

    public abstract void caseTIgnored(TIgnored tignored);

    public abstract void caseTAbstract(TAbstract tabstract);

    public abstract void caseTFinal(TFinal tfinal);

    public abstract void caseTNative(TNative tnative);

    public abstract void caseTPublic(TPublic tpublic);

    public abstract void caseTProtected(TProtected tprotected);

    public abstract void caseTPrivate(TPrivate tprivate);

    public abstract void caseTStatic(TStatic tstatic);

    public abstract void caseTSynchronized(TSynchronized tsynchronized);

    public abstract void caseTTransient(TTransient ttransient);

    public abstract void caseTVolatile(TVolatile tvolatile);

    public abstract void caseTStrictfp(TStrictfp tstrictfp);

    public abstract void caseTEnum(TEnum tenum);

    public abstract void caseTAnnotation(TAnnotation tannotation);

    public abstract void caseTClass(TClass tclass);

    public abstract void caseTInterface(TInterface tinterface);

    public abstract void caseTVoid(TVoid tvoid);

    public abstract void caseTBoolean(TBoolean tboolean);

    public abstract void caseTByte(TByte tbyte);

    public abstract void caseTShort(TShort tshort);

    public abstract void caseTChar(TChar tchar);

    public abstract void caseTInt(TInt tint);

    public abstract void caseTLong(TLong tlong);

    public abstract void caseTFloat(TFloat tfloat);

    public abstract void caseTDouble(TDouble tdouble);

    public abstract void caseTNullType(TNullType tnulltype);

    public abstract void caseTUnknown(TUnknown tunknown);

    public abstract void caseTExtends(TExtends textends);

    public abstract void caseTImplements(TImplements timplements);

    public abstract void caseTBreakpoint(TBreakpoint tbreakpoint);

    public abstract void caseTCase(TCase tcase);

    public abstract void caseTCatch(TCatch tcatch);

    public abstract void caseTCmp(TCmp tcmp);

    public abstract void caseTCmpg(TCmpg tcmpg);

    public abstract void caseTCmpl(TCmpl tcmpl);

    public abstract void caseTDefault(TDefault tdefault);

    public abstract void caseTEntermonitor(TEntermonitor tentermonitor);

    public abstract void caseTExitmonitor(TExitmonitor texitmonitor);

    public abstract void caseTGoto(TGoto tgoto);

    public abstract void caseTIf(TIf tif);

    public abstract void caseTInstanceof(TInstanceof tinstanceof);

    public abstract void caseTInterfaceinvoke(TInterfaceinvoke tinterfaceinvoke);

    public abstract void caseTLengthof(TLengthof tlengthof);

    public abstract void caseTLookupswitch(TLookupswitch tlookupswitch);

    public abstract void caseTNeg(TNeg tneg);

    public abstract void caseTNew(TNew tnew);

    public abstract void caseTNewarray(TNewarray tnewarray);

    public abstract void caseTNewmultiarray(TNewmultiarray tnewmultiarray);

    public abstract void caseTNop(TNop tnop);

    public abstract void caseTRet(TRet tret);

    public abstract void caseTReturn(TReturn treturn);

    public abstract void caseTSpecialinvoke(TSpecialinvoke tspecialinvoke);

    public abstract void caseTStaticinvoke(TStaticinvoke tstaticinvoke);

    public abstract void caseTDynamicinvoke(TDynamicinvoke tdynamicinvoke);

    public abstract void caseTTableswitch(TTableswitch ttableswitch);

    public abstract void caseTThrow(TThrow tthrow);

    public abstract void caseTThrows(TThrows tthrows);

    public abstract void caseTVirtualinvoke(TVirtualinvoke tvirtualinvoke);

    public abstract void caseTNull(TNull tnull);

    public abstract void caseTFrom(TFrom tfrom);

    public abstract void caseTTo(TTo tto);

    public abstract void caseTWith(TWith twith);

    public abstract void caseTCls(TCls tcls);

    public abstract void caseTComma(TComma tcomma);

    public abstract void caseTLBrace(TLBrace tlbrace);

    public abstract void caseTRBrace(TRBrace trbrace);

    public abstract void caseTSemicolon(TSemicolon tsemicolon);

    public abstract void caseTLBracket(TLBracket tlbracket);

    public abstract void caseTRBracket(TRBracket trbracket);

    public abstract void caseTLParen(TLParen tlparen);

    public abstract void caseTRParen(TRParen trparen);

    public abstract void caseTColon(TColon tcolon);

    public abstract void caseTDot(TDot tdot);

    public abstract void caseTQuote(TQuote tquote);

    public abstract void caseTColonEquals(TColonEquals tcolonequals);

    public abstract void caseTEquals(TEquals tequals);

    public abstract void caseTAnd(TAnd tand);

    public abstract void caseTOr(TOr tor);

    public abstract void caseTXor(TXor txor);

    public abstract void caseTMod(TMod tmod);

    public abstract void caseTCmpeq(TCmpeq tcmpeq);

    public abstract void caseTCmpne(TCmpne tcmpne);

    public abstract void caseTCmpgt(TCmpgt tcmpgt);

    public abstract void caseTCmpge(TCmpge tcmpge);

    public abstract void caseTCmplt(TCmplt tcmplt);

    public abstract void caseTCmple(TCmple tcmple);

    public abstract void caseTShl(TShl tshl);

    public abstract void caseTShr(TShr tshr);

    public abstract void caseTUshr(TUshr tushr);

    public abstract void caseTPlus(TPlus tplus);

    public abstract void caseTMinus(TMinus tminus);

    public abstract void caseTMult(TMult tmult);

    public abstract void caseTDiv(TDiv tdiv);

    public abstract void caseTQuotedName(TQuotedName tquotedname);

    public abstract void caseTFullIdentifier(TFullIdentifier tfullidentifier);

    public abstract void caseTIdentifier(TIdentifier tidentifier);

    public abstract void caseTAtIdentifier(TAtIdentifier tatidentifier);

    public abstract void caseTBoolConstant(TBoolConstant tboolconstant);

    public abstract void caseTIntegerConstant(TIntegerConstant tintegerconstant);

    public abstract void caseTFloatConstant(TFloatConstant tfloatconstant);

    public abstract void caseTStringConstant(TStringConstant tstringconstant);

    public abstract void caseEOF(EOF eof);
}
