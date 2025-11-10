// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DelFactory.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            JL

public interface DelFactory
{

    public abstract JL delAmbAssign();

    public abstract JL delAmbExpr();

    public abstract JL delAmbPrefix();

    public abstract JL delAmbQualifierNode();

    public abstract JL delAmbReceiver();

    public abstract JL delAmbTypeNode();

    public abstract JL delArrayAccess();

    public abstract JL delArrayInit();

    public abstract JL delArrayTypeNode();

    public abstract JL delAssert();

    public abstract JL delAssign();

    public abstract JL delLocalAssign();

    public abstract JL delFieldAssign();

    public abstract JL delArrayAccessAssign();

    public abstract JL delBinary();

    public abstract JL delBlock();

    public abstract JL delBooleanLit();

    public abstract JL delBranch();

    public abstract JL delCall();

    public abstract JL delCanonicalTypeNode();

    public abstract JL delCase();

    public abstract JL delCast();

    public abstract JL delCatch();

    public abstract JL delCharLit();

    public abstract JL delClassBody();

    public abstract JL delClassDecl();

    public abstract JL delClassLit();

    public abstract JL delClassMember();

    public abstract JL delCodeDecl();

    public abstract JL delConditional();

    public abstract JL delConstructorCall();

    public abstract JL delConstructorDecl();

    public abstract JL delDo();

    public abstract JL delEmpty();

    public abstract JL delEval();

    public abstract JL delExpr();

    public abstract JL delField();

    public abstract JL delFieldDecl();

    public abstract JL delFloatLit();

    public abstract JL delFor();

    public abstract JL delFormal();

    public abstract JL delIf();

    public abstract JL delImport();

    public abstract JL delInitializer();

    public abstract JL delInstanceof();

    public abstract JL delIntLit();

    public abstract JL delLabeled();

    public abstract JL delLit();

    public abstract JL delLocal();

    public abstract JL delLocalClassDecl();

    public abstract JL delLocalDecl();

    public abstract JL delLoop();

    public abstract JL delMethodDecl();

    public abstract JL delNewArray();

    public abstract JL delNode();

    public abstract JL delNew();

    public abstract JL delNullLit();

    public abstract JL delNumLit();

    public abstract JL delPackageNode();

    public abstract JL delProcedureDecl();

    public abstract JL delReturn();

    public abstract JL delSourceCollection();

    public abstract JL delSourceFile();

    public abstract JL delSpecial();

    public abstract JL delStmt();

    public abstract JL delStringLit();

    public abstract JL delSwitchBlock();

    public abstract JL delSwitchElement();

    public abstract JL delSwitch();

    public abstract JL delSynchronized();

    public abstract JL delTerm();

    public abstract JL delThrow();

    public abstract JL delTry();

    public abstract JL delTypeNode();

    public abstract JL delUnary();

    public abstract JL delWhile();
}
