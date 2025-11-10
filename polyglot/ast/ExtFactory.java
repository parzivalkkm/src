// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtFactory.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Ext

public interface ExtFactory
{

    public abstract ExtFactory nextExtFactory();

    public abstract Ext extAmbAssign();

    public abstract Ext extAmbExpr();

    public abstract Ext extAmbPrefix();

    public abstract Ext extAmbQualifierNode();

    public abstract Ext extAmbReceiver();

    public abstract Ext extAmbTypeNode();

    public abstract Ext extArrayAccess();

    public abstract Ext extArrayInit();

    public abstract Ext extArrayTypeNode();

    public abstract Ext extAssert();

    public abstract Ext extAssign();

    public abstract Ext extLocalAssign();

    public abstract Ext extFieldAssign();

    public abstract Ext extArrayAccessAssign();

    public abstract Ext extBinary();

    public abstract Ext extBlock();

    public abstract Ext extBooleanLit();

    public abstract Ext extBranch();

    public abstract Ext extCall();

    public abstract Ext extCanonicalTypeNode();

    public abstract Ext extCase();

    public abstract Ext extCast();

    public abstract Ext extCatch();

    public abstract Ext extCharLit();

    public abstract Ext extClassBody();

    public abstract Ext extClassDecl();

    public abstract Ext extClassLit();

    public abstract Ext extClassMember();

    public abstract Ext extCodeDecl();

    public abstract Ext extConditional();

    public abstract Ext extConstructorCall();

    public abstract Ext extConstructorDecl();

    public abstract Ext extDo();

    public abstract Ext extEmpty();

    public abstract Ext extEval();

    public abstract Ext extExpr();

    public abstract Ext extField();

    public abstract Ext extFieldDecl();

    public abstract Ext extFloatLit();

    public abstract Ext extFor();

    public abstract Ext extFormal();

    public abstract Ext extIf();

    public abstract Ext extImport();

    public abstract Ext extInitializer();

    public abstract Ext extInstanceof();

    public abstract Ext extIntLit();

    public abstract Ext extLabeled();

    public abstract Ext extLit();

    public abstract Ext extLocal();

    public abstract Ext extLocalClassDecl();

    public abstract Ext extLocalDecl();

    public abstract Ext extLoop();

    public abstract Ext extMethodDecl();

    public abstract Ext extNewArray();

    public abstract Ext extNode();

    public abstract Ext extNew();

    public abstract Ext extNullLit();

    public abstract Ext extNumLit();

    public abstract Ext extPackageNode();

    public abstract Ext extProcedureDecl();

    public abstract Ext extReturn();

    public abstract Ext extSourceCollection();

    public abstract Ext extSourceFile();

    public abstract Ext extSpecial();

    public abstract Ext extStmt();

    public abstract Ext extStringLit();

    public abstract Ext extSwitchBlock();

    public abstract Ext extSwitchElement();

    public abstract Ext extSwitch();

    public abstract Ext extSynchronized();

    public abstract Ext extTerm();

    public abstract Ext extThrow();

    public abstract Ext extTry();

    public abstract Ext extTypeNode();

    public abstract Ext extUnary();

    public abstract Ext extWhile();
}
