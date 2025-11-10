// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AntTask.java

package soot;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.taskdefs.MatchingTask;
import org.apache.tools.ant.types.Path;

// Referenced classes of package soot:
//            Main, G

public class AntTask extends MatchingTask
{
    public class PhaseOptdb_force_recompile
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("db.force-recompile");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptdb_force_recompile()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptdb_deobfuscate
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("db.deobfuscate");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptdb_deobfuscate()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptdb_renamer
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("db.renamer");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptdb_renamer()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptdb_transformations
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("db.transformations");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptdb_transformations()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptdb
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("db");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setsource_is_javac(boolean arg)
        {
            addArg("-p");
            addArg("db");
            addArg((new StringBuilder()).append("source-is-javac:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptdb()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOpttag_fieldrw
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("tag.fieldrw");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOpttag_fieldrw()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOpttag_dep
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("tag.dep");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOpttag_dep()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOpttag_an
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("tag.an");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOpttag_an()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOpttag_ln
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("tag.ln");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOpttag_ln()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOpttag
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("tag");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOpttag()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_ne
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.ne");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_ne()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_lp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.lp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunsplit_original_locals(boolean arg)
        {
            addArg("-p");
            addArg("bb.lp");
            addArg((new StringBuilder()).append("unsplit-original-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_lp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_pho
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.pho");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_pho()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_sco
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.sco");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_sco()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb_lso
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setdebug(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("debug:").append(arg ? "true" : "false").toString());
        }

        public void setinter(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("inter:").append(arg ? "true" : "false").toString());
        }

        public void setsl(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("sl:").append(arg ? "true" : "false").toString());
        }

        public void setsl2(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("sl2:").append(arg ? "true" : "false").toString());
        }

        public void setsll(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("sll:").append(arg ? "true" : "false").toString());
        }

        public void setsll2(boolean arg)
        {
            addArg("-p");
            addArg("bb.lso");
            addArg((new StringBuilder()).append("sll2:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb_lso()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptbb
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("bb");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptbb()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgb_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gb.ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgb_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgb_a2
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gb.a2");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("gb.a2");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgb_a2()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgb_cf
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gb.cf");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgb_cf()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgb_a1
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gb.a1");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("gb.a1");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgb_a1()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptgb
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("gb");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptgb()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_dmt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.dmt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_dmt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_aet
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.aet");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setkind(String arg)
        {
            addArg("-p");
            addArg("jap.aet");
            addArg((new StringBuilder()).append("kind:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptjap_aet()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_lit
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.lit");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_lit()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_umt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.umt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_umt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_che
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.che");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_che()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_rdtagger
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.rdtagger");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_rdtagger()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_lvtagger
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.lvtagger");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_lvtagger()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_pat
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.pat");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_pat()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_parity
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.parity");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_parity()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_cgtagger
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.cgtagger");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_cgtagger()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_fieldrw
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.fieldrw");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setthreshold(String arg)
        {
            addArg("-p");
            addArg("jap.fieldrw");
            addArg((new StringBuilder()).append("threshold:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptjap_fieldrw()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_sea
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.sea");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setnaive(boolean arg)
        {
            addArg("-p");
            addArg("jap.sea");
            addArg((new StringBuilder()).append("naive:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_sea()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_profiling
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.profiling");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setnotmainentry(boolean arg)
        {
            addArg("-p");
            addArg("jap.profiling");
            addArg((new StringBuilder()).append("notmainentry:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_profiling()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_abc
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setwith_all(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-all:").append(arg ? "true" : "false").toString());
        }

        public void setwith_cse(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-cse:").append(arg ? "true" : "false").toString());
        }

        public void setwith_arrayref(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-arrayref:").append(arg ? "true" : "false").toString());
        }

        public void setwith_fieldref(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-fieldref:").append(arg ? "true" : "false").toString());
        }

        public void setwith_classfield(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-classfield:").append(arg ? "true" : "false").toString());
        }

        public void setwith_rectarray(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("with-rectarray:").append(arg ? "true" : "false").toString());
        }

        public void setprofiling(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("profiling:").append(arg ? "true" : "false").toString());
        }

        public void setadd_color_tags(boolean arg)
        {
            addArg("-p");
            addArg("jap.abc");
            addArg((new StringBuilder()).append("add-color-tags:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_abc()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_npcolorer
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.npcolorer");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_npcolorer()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap_npc
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap.npc");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_array_ref(boolean arg)
        {
            addArg("-p");
            addArg("jap.npc");
            addArg((new StringBuilder()).append("only-array-ref:").append(arg ? "true" : "false").toString());
        }

        public void setprofiling(boolean arg)
        {
            addArg("-p");
            addArg("jap.npc");
            addArg((new StringBuilder()).append("profiling:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap_npc()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjap
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jap");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjap()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_ubf2
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.ubf2");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_ubf2()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_uce2
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.uce2");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setremove_unreachable_traps(boolean arg)
        {
            addArg("-p");
            addArg("jop.uce2");
            addArg((new StringBuilder()).append("remove-unreachable-traps:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_uce2()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_ubf1
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.ubf1");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_ubf1()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_uce1
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.uce1");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setremove_unreachable_traps(boolean arg)
        {
            addArg("-p");
            addArg("jop.uce1");
            addArg((new StringBuilder()).append("remove-unreachable-traps:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_uce1()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_nce
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.nce");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_nce()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_dae
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.dae");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_tag(boolean arg)
        {
            addArg("-p");
            addArg("jop.dae");
            addArg((new StringBuilder()).append("only-tag:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jop.dae");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_dae()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_cbf
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.cbf");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_cbf()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_cpf
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.cpf");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_cpf()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_cp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.cp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_regular_locals(boolean arg)
        {
            addArg("-p");
            addArg("jop.cp");
            addArg((new StringBuilder()).append("only-regular-locals:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jop.cp");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_cp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_lcm
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.lcm");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunroll(boolean arg)
        {
            addArg("-p");
            addArg("jop.lcm");
            addArg((new StringBuilder()).append("unroll:").append(arg ? "true" : "false").toString());
        }

        public void setnaive_side_effect(boolean arg)
        {
            addArg("-p");
            addArg("jop.lcm");
            addArg((new StringBuilder()).append("naive-side-effect:").append(arg ? "true" : "false").toString());
        }

        public void setsafety(String arg)
        {
            addArg("-p");
            addArg("jop.lcm");
            addArg((new StringBuilder()).append("safety:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptjop_lcm()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_bcm
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.bcm");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setnaive_side_effect(boolean arg)
        {
            addArg("-p");
            addArg("jop.bcm");
            addArg((new StringBuilder()).append("naive-side-effect:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_bcm()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop_cse
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop.cse");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setnaive_side_effect(boolean arg)
        {
            addArg("-p");
            addArg("jop.cse");
            addArg((new StringBuilder()).append("naive-side-effect:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop_cse()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjtp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jtp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjtp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptsop_cpf
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("sop.cpf");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setprune_cfg(boolean arg)
        {
            addArg("-p");
            addArg("sop.cpf");
            addArg((new StringBuilder()).append("prune-cfg:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptsop_cpf()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptsop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("sop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptsop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptstp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("stp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptstp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptshimple
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("shimple");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setnode_elim_opt(boolean arg)
        {
            addArg("-p");
            addArg("shimple");
            addArg((new StringBuilder()).append("node-elim-opt:").append(arg ? "true" : "false").toString());
        }

        public void setstandard_local_names(boolean arg)
        {
            addArg("-p");
            addArg("shimple");
            addArg((new StringBuilder()).append("standard-local-names:").append(arg ? "true" : "false").toString());
        }

        public void setextended(boolean arg)
        {
            addArg("-p");
            addArg("shimple");
            addArg((new StringBuilder()).append("extended:").append(arg ? "true" : "false").toString());
        }

        public void setdebug(boolean arg)
        {
            addArg("-p");
            addArg("shimple");
            addArg((new StringBuilder()).append("debug:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptshimple()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_purity
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setdump_summaries(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("dump-summaries:").append(arg ? "true" : "false").toString());
        }

        public void setdump_cg(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("dump-cg:").append(arg ? "true" : "false").toString());
        }

        public void setdump_intra(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("dump-intra:").append(arg ? "true" : "false").toString());
        }

        public void setprint(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("print:").append(arg ? "true" : "false").toString());
        }

        public void setannotate(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("annotate:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("wjap.purity");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_purity()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_cgg
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.cgg");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setshow_lib_meths(boolean arg)
        {
            addArg("-p");
            addArg("wjap.cgg");
            addArg((new StringBuilder()).append("show-lib-meths:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_cgg()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_tqt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.tqt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_tqt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_uft
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.uft");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_uft()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_umt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.umt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_umt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap_ra
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap.ra");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap_ra()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjap
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjap");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjap()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjop_si
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setrerun_jb(boolean arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("rerun-jb:").append(arg ? "true" : "false").toString());
        }

        public void setinsert_null_checks(boolean arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("insert-null-checks:").append(arg ? "true" : "false").toString());
        }

        public void setinsert_redundant_casts(boolean arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("insert-redundant-casts:").append(arg ? "true" : "false").toString());
        }

        public void setallowed_modifier_changes(String arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("allowed-modifier-changes:").append(arg).toString());
        }

        public void setexpansion_factor(String arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("expansion-factor:").append(arg).toString());
        }

        public void setmax_container_size(String arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("max-container-size:").append(arg).toString());
        }

        public void setmax_inlinee_size(String arg)
        {
            addArg("-p");
            addArg("wjop.si");
            addArg((new StringBuilder()).append("max-inlinee-size:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptwjop_si()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjop_smb
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjop.smb");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setinsert_null_checks(boolean arg)
        {
            addArg("-p");
            addArg("wjop.smb");
            addArg((new StringBuilder()).append("insert-null-checks:").append(arg ? "true" : "false").toString());
        }

        public void setinsert_redundant_casts(boolean arg)
        {
            addArg("-p");
            addArg("wjop.smb");
            addArg((new StringBuilder()).append("insert-redundant-casts:").append(arg ? "true" : "false").toString());
        }

        public void setallowed_modifier_changes(String arg)
        {
            addArg("-p");
            addArg("wjop.smb");
            addArg((new StringBuilder()).append("allowed-modifier-changes:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptwjop_smb()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjtp_rdc
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.rdc");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setfixed_class_names(String arg)
        {
            addArg("-p");
            addArg("wjtp.rdc");
            addArg((new StringBuilder()).append("fixed-class-names:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptwjtp_rdc()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjtp_tn
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setavoid_deadlock(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("avoid-deadlock:").append(arg ? "true" : "false").toString());
        }

        public void setopen_nesting(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("open-nesting:").append(arg ? "true" : "false").toString());
        }

        public void setdo_mhp(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("do-mhp:").append(arg ? "true" : "false").toString());
        }

        public void setdo_tlo(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("do-tlo:").append(arg ? "true" : "false").toString());
        }

        public void setprint_graph(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("print-graph:").append(arg ? "true" : "false").toString());
        }

        public void setprint_table(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("print-table:").append(arg ? "true" : "false").toString());
        }

        public void setprint_debug(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("print-debug:").append(arg ? "true" : "false").toString());
        }

        public void setlocking_scheme(String arg)
        {
            addArg("-p");
            addArg("wjtp.tn");
            addArg((new StringBuilder()).append("locking-scheme:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptwjtp_tn()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjtp_mhp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjtp.mhp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjtp_mhp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjtp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjtp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjtp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwsop
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wsop");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwsop()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwstp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wstp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwstp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptcg_paddle
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        public void setbdd(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("bdd:").append(arg ? "true" : "false").toString());
        }

        public void setdynamic_order(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("dynamic-order:").append(arg ? "true" : "false").toString());
        }

        public void setprofile(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("profile:").append(arg ? "true" : "false").toString());
        }

        public void setverbosegc(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("verbosegc:").append(arg ? "true" : "false").toString());
        }

        public void setignore_types(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("ignore-types:").append(arg ? "true" : "false").toString());
        }

        public void setpre_jimplify(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("pre-jimplify:").append(arg ? "true" : "false").toString());
        }

        public void setcontext_heap(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("context-heap:").append(arg ? "true" : "false").toString());
        }

        public void setrta(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("rta:").append(arg ? "true" : "false").toString());
        }

        public void setfield_based(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("field-based:").append(arg ? "true" : "false").toString());
        }

        public void settypes_for_sites(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("types-for-sites:").append(arg ? "true" : "false").toString());
        }

        public void setmerge_stringbuffer(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("merge-stringbuffer:").append(arg ? "true" : "false").toString());
        }

        public void setstring_constants(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("string-constants:").append(arg ? "true" : "false").toString());
        }

        public void setsimulate_natives(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("simulate-natives:").append(arg ? "true" : "false").toString());
        }

        public void setglobal_nodes_in_natives(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("global-nodes-in-natives:").append(arg ? "true" : "false").toString());
        }

        public void setsimple_edges_bidirectional(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("simple-edges-bidirectional:").append(arg ? "true" : "false").toString());
        }

        public void setthis_edges(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("this-edges:").append(arg ? "true" : "false").toString());
        }

        public void setprecise_newinstance(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("precise-newinstance:").append(arg ? "true" : "false").toString());
        }

        public void setcontext_counts(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("context-counts:").append(arg ? "true" : "false").toString());
        }

        public void settotal_context_counts(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("total-context-counts:").append(arg ? "true" : "false").toString());
        }

        public void setmethod_context_counts(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("method-context-counts:").append(arg ? "true" : "false").toString());
        }

        public void setset_mass(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("set-mass:").append(arg ? "true" : "false").toString());
        }

        public void setnumber_nodes(boolean arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("number-nodes:").append(arg ? "true" : "false").toString());
        }

        public void setconf(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("conf:").append(arg).toString());
        }

        public void setorder(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("order:").append(arg).toString());
        }

        public void setq(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("q:").append(arg).toString());
        }

        public void setbackend(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("backend:").append(arg).toString());
        }

        public void setbdd_nodes(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("bdd-nodes:").append(arg).toString());
        }

        public void setcontext(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("context:").append(arg).toString());
        }

        public void setk(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("k:").append(arg).toString());
        }

        public void setpropagator(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("propagator:").append(arg).toString());
        }

        public void setset_impl(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("set-impl:").append(arg).toString());
        }

        public void setdouble_set_old(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("double-set-old:").append(arg).toString());
        }

        public void setdouble_set_new(String arg)
        {
            addArg("-p");
            addArg("cg.paddle");
            addArg((new StringBuilder()).append("double-set-new:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptcg_paddle()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptcg_spark
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        public void setignore_types(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("ignore-types:").append(arg ? "true" : "false").toString());
        }

        public void setforce_gc(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("force-gc:").append(arg ? "true" : "false").toString());
        }

        public void setpre_jimplify(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("pre-jimplify:").append(arg ? "true" : "false").toString());
        }

        public void setapponly(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("apponly:").append(arg ? "true" : "false").toString());
        }

        public void setvta(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("vta:").append(arg ? "true" : "false").toString());
        }

        public void setrta(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("rta:").append(arg ? "true" : "false").toString());
        }

        public void setfield_based(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("field-based:").append(arg ? "true" : "false").toString());
        }

        public void settypes_for_sites(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("types-for-sites:").append(arg ? "true" : "false").toString());
        }

        public void setmerge_stringbuffer(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("merge-stringbuffer:").append(arg ? "true" : "false").toString());
        }

        public void setstring_constants(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("string-constants:").append(arg ? "true" : "false").toString());
        }

        public void setsimulate_natives(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("simulate-natives:").append(arg ? "true" : "false").toString());
        }

        public void setempties_as_allocs(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("empties-as-allocs:").append(arg ? "true" : "false").toString());
        }

        public void setsimple_edges_bidirectional(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("simple-edges-bidirectional:").append(arg ? "true" : "false").toString());
        }

        public void seton_fly_cg(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("on-fly-cg:").append(arg ? "true" : "false").toString());
        }

        public void setsimplify_offline(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("simplify-offline:").append(arg ? "true" : "false").toString());
        }

        public void setsimplify_sccs(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("simplify-sccs:").append(arg ? "true" : "false").toString());
        }

        public void setignore_types_for_sccs(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("ignore-types-for-sccs:").append(arg ? "true" : "false").toString());
        }

        public void setdump_html(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("dump-html:").append(arg ? "true" : "false").toString());
        }

        public void setdump_pag(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("dump-pag:").append(arg ? "true" : "false").toString());
        }

        public void setdump_solution(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("dump-solution:").append(arg ? "true" : "false").toString());
        }

        public void settopo_sort(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("topo-sort:").append(arg ? "true" : "false").toString());
        }

        public void setdump_types(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("dump-types:").append(arg ? "true" : "false").toString());
        }

        public void setclass_method_var(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("class-method-var:").append(arg ? "true" : "false").toString());
        }

        public void setdump_answer(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("dump-answer:").append(arg ? "true" : "false").toString());
        }

        public void setadd_tags(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("add-tags:").append(arg ? "true" : "false").toString());
        }

        public void setset_mass(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("set-mass:").append(arg ? "true" : "false").toString());
        }

        public void setcs_demand(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("cs-demand:").append(arg ? "true" : "false").toString());
        }

        public void setlazy_pts(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("lazy-pts:").append(arg ? "true" : "false").toString());
        }

        public void setgeom_pta(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-pta:").append(arg ? "true" : "false").toString());
        }

        public void setgeom_trans(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-trans:").append(arg ? "true" : "false").toString());
        }

        public void setgeom_blocking(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-blocking:").append(arg ? "true" : "false").toString());
        }

        public void setgeom_app_only(boolean arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-app-only:").append(arg ? "true" : "false").toString());
        }

        public void setpropagator(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("propagator:").append(arg).toString());
        }

        public void setset_impl(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("set-impl:").append(arg).toString());
        }

        public void setdouble_set_old(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("double-set-old:").append(arg).toString());
        }

        public void setdouble_set_new(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("double-set-new:").append(arg).toString());
        }

        public void settraversal(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("traversal:").append(arg).toString());
        }

        public void setpasses(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("passes:").append(arg).toString());
        }

        public void setgeom_encoding(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-encoding:").append(arg).toString());
        }

        public void setgeom_worklist(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-worklist:").append(arg).toString());
        }

        public void setgeom_dump_verbose(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-dump-verbose:").append(arg).toString());
        }

        public void setgeom_verify_name(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-verify-name:").append(arg).toString());
        }

        public void setgeom_eval(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-eval:").append(arg).toString());
        }

        public void setgeom_frac_base(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-frac-base:").append(arg).toString());
        }

        public void setgeom_runs(String arg)
        {
            addArg("-p");
            addArg("cg.spark");
            addArg((new StringBuilder()).append("geom-runs:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptcg_spark()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptcg_cha
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("cg.cha");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("cg.cha");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        public void setapponly(boolean arg)
        {
            addArg("-p");
            addArg("cg.cha");
            addArg((new StringBuilder()).append("apponly:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptcg_cha()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptcg
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setsafe_forname(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("safe-forname:").append(arg ? "true" : "false").toString());
        }

        public void setsafe_newinstance(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("safe-newinstance:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        public void setall_reachable(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("all-reachable:").append(arg ? "true" : "false").toString());
        }

        public void setimplicit_entry(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("implicit-entry:").append(arg ? "true" : "false").toString());
        }

        public void settrim_clinit(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("trim-clinit:").append(arg ? "true" : "false").toString());
        }

        public void settypes_for_invoke(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("types-for-invoke:").append(arg ? "true" : "false").toString());
        }

        public void setresolve_all_abstract_invokes(boolean arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("resolve-all-abstract-invokes:").append(arg ? "true" : "false").toString());
        }

        public void setlibrary(String arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("library:").append(arg).toString());
        }

        public void setjdkver(String arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("jdkver:").append(arg).toString());
        }

        public void setreflection_log(String arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("reflection-log:").append(arg).toString());
        }

        public void setguards(String arg)
        {
            addArg("-p");
            addArg("cg");
            addArg((new StringBuilder()).append("guards:").append(arg).toString());
        }

        final AntTask this$0;

        public PhaseOptcg()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwspp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wspp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwspp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjpp_cimbt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjpp.cimbt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setverbose(boolean arg)
        {
            addArg("-p");
            addArg("wjpp.cimbt");
            addArg((new StringBuilder()).append("verbose:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjpp_cimbt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptwjpp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("wjpp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptwjpp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_uce
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.uce");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_uce()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_ne
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.ne");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_ne()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_lp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.lp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunsplit_original_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.lp");
            addArg((new StringBuilder()).append("unsplit-original-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_lp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_cp_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.cp-ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_cp_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_dae
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.dae");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.dae");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_dae()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_cp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.cp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_regular_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.cp");
            addArg((new StringBuilder()).append("only-regular-locals:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.cp");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_cp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_lns
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.lns");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.lns");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_lns()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_ulp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.ulp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunsplit_original_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.ulp");
            addArg((new StringBuilder()).append("unsplit-original-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_ulp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_tr
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.tr");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_tr()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_a
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.a");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jj.a");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_a()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_sils
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.sils");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_sils()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj_ls
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj.ls");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj_ls()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjj
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jj");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setuse_original_names(boolean arg)
        {
            addArg("-p");
            addArg("jj");
            addArg((new StringBuilder()).append("use-original-names:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjj()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_cbf
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.cbf");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_cbf()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_tt
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.tt");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_tt()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_uce
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.uce");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setremove_unreachable_traps(boolean arg)
        {
            addArg("-p");
            addArg("jb.uce");
            addArg((new StringBuilder()).append("remove-unreachable-traps:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_uce()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_ne
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.ne");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_ne()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_lp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.lp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunsplit_original_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.lp");
            addArg((new StringBuilder()).append("unsplit-original-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_lp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_cp_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.cp-ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_cp_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_dae
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.dae");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.dae");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_dae()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_cp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.cp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_regular_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.cp");
            addArg((new StringBuilder()).append("only-regular-locals:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.cp");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_cp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_lns
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.lns");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.lns");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        public void setsort_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.lns");
            addArg((new StringBuilder()).append("sort-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_lns()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_ulp
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.ulp");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setunsplit_original_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.ulp");
            addArg((new StringBuilder()).append("unsplit-original-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_ulp()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_tr
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.tr");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setuse_older_type_assigner(boolean arg)
        {
            addArg("-p");
            addArg("jb.tr");
            addArg((new StringBuilder()).append("use-older-type-assigner:").append(arg ? "true" : "false").toString());
        }

        public void setcompare_type_assigners(boolean arg)
        {
            addArg("-p");
            addArg("jb.tr");
            addArg((new StringBuilder()).append("compare-type-assigners:").append(arg ? "true" : "false").toString());
        }

        public void setignore_nullpointer_dereferences(boolean arg)
        {
            addArg("-p");
            addArg("jb.tr");
            addArg((new StringBuilder()).append("ignore-nullpointer-dereferences:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_tr()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_ule
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.ule");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_ule()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_a
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.a");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setonly_stack_locals(boolean arg)
        {
            addArg("-p");
            addArg("jb.a");
            addArg((new StringBuilder()).append("only-stack-locals:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_a()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_sils
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.sils");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_sils()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_ls
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.ls");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_ls()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_ese
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.ese");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_ese()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb_dtr
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb.dtr");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb_dtr()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }

    public class PhaseOptjb
    {

        public void setenabled(boolean arg)
        {
            addArg("-p");
            addArg("jb");
            addArg((new StringBuilder()).append("enabled:").append(arg ? "true" : "false").toString());
        }

        public void setuse_original_names(boolean arg)
        {
            addArg("-p");
            addArg("jb");
            addArg((new StringBuilder()).append("use-original-names:").append(arg ? "true" : "false").toString());
        }

        public void setpreserve_source_annotations(boolean arg)
        {
            addArg("-p");
            addArg("jb");
            addArg((new StringBuilder()).append("preserve-source-annotations:").append(arg ? "true" : "false").toString());
        }

        public void setstabilize_local_names(boolean arg)
        {
            addArg("-p");
            addArg("jb");
            addArg((new StringBuilder()).append("stabilize-local-names:").append(arg ? "true" : "false").toString());
        }

        public void setmodel_lambdametafactory(boolean arg)
        {
            addArg("-p");
            addArg("jb");
            addArg((new StringBuilder()).append("model-lambdametafactory:").append(arg ? "true" : "false").toString());
        }

        final AntTask this$0;

        public PhaseOptjb()
        {
            this.this$0 = AntTask.this;
            super();
        }
    }


    public AntTask()
    {
        args = new ArrayList();
        phaseopts = new ArrayList();
        phase_help = null;
        process_dir = null;
        process_jar_dir = null;
        dump_body = null;
        dump_cfg = null;
        plugin = null;
        include = null;
        exclude = null;
        dynamic_class = null;
        dynamic_dir = null;
        dynamic_package = null;
    }

    private void debug(String s)
    {
        System.err.println(s);
    }

    public List args()
    {
        return args;
    }

    private void addArg(String s)
    {
        args.add(s);
    }

    private void addArg(String s, String s2)
    {
        args.add(s);
        args.add(s2);
    }

    private Path appendToPath(Path old, Path newPath)
    {
        if(old == null)
        {
            return newPath;
        } else
        {
            old.append(newPath);
            return old;
        }
    }

    private void addPath(String option, Path path)
    {
        if(path.size() == 0)
        {
            return;
        } else
        {
            addArg(option);
            addArg(path.toString());
            return;
        }
    }

    public void execute()
        throws BuildException
    {
        if(phase_help != null)
            addPath("-phase-help", phase_help);
        if(process_dir != null)
            addPath("-process-dir", process_dir);
        if(process_jar_dir != null)
            addPath("-process-jar-dir", process_jar_dir);
        if(dump_body != null)
            addPath("-dump-body", dump_body);
        if(dump_cfg != null)
            addPath("-dump-cfg", dump_cfg);
        if(plugin != null)
            addPath("-plugin", plugin);
        if(include != null)
            addPath("-include", include);
        if(exclude != null)
            addPath("-exclude", exclude);
        if(dynamic_class != null)
            addPath("-dynamic-class", dynamic_class);
        if(dynamic_dir != null)
            addPath("-dynamic-dir", dynamic_dir);
        if(dynamic_package != null)
            addPath("-dynamic-package", dynamic_package);
        System.out.println(args);
        try
        {
            Main.main((String[])(String[])args.toArray(new String[0]));
            G.v();
            G.reset();
        }
        catch(Exception e)
        {
            e.printStackTrace();
            throw new BuildException(e);
        }
    }

    public void setcoffi(boolean arg)
    {
        if(arg)
            addArg("-coffi");
    }

    public void setjasmin_backend(boolean arg)
    {
        if(arg)
            addArg("-jasmin-backend");
    }

    public void sethelp(boolean arg)
    {
        if(arg)
            addArg("-help");
    }

    public void setphase_list(boolean arg)
    {
        if(arg)
            addArg("-phase-list");
    }

    public void setphase_help(Path arg)
    {
        if(phase_help == null)
            phase_help = new Path(getProject());
        phase_help = appendToPath(phase_help, arg);
    }

    public Path createphase_help()
    {
        if(phase_help == null)
            phase_help = new Path(getProject());
        return phase_help.createPath();
    }

    public void setversion(boolean arg)
    {
        if(arg)
            addArg("-version");
    }

    public void setverbose(boolean arg)
    {
        if(arg)
            addArg("-verbose");
    }

    public void setinteractive_mode(boolean arg)
    {
        if(arg)
            addArg("-interactive-mode");
    }

    public void setunfriendly_mode(boolean arg)
    {
        if(arg)
            addArg("-unfriendly-mode");
    }

    public void setapp(boolean arg)
    {
        if(arg)
            addArg("-app");
    }

    public void setwhole_program(boolean arg)
    {
        if(arg)
            addArg("-whole-program");
    }

    public void setwhole_shimple(boolean arg)
    {
        if(arg)
            addArg("-whole-shimple");
    }

    public void seton_the_fly(boolean arg)
    {
        if(arg)
            addArg("-on-the-fly");
    }

    public void setvalidate(boolean arg)
    {
        if(arg)
            addArg("-validate");
    }

    public void setdebug(boolean arg)
    {
        if(arg)
            addArg("-debug");
    }

    public void setdebug_resolver(boolean arg)
    {
        if(arg)
            addArg("-debug-resolver");
    }

    public void setignore_resolving_levels(boolean arg)
    {
        if(arg)
            addArg("-ignore-resolving-levels");
    }

    public void setweak_map_structures(boolean arg)
    {
        if(arg)
            addArg("-weak-map-structures");
    }

    public void setsoot_classpath(String arg)
    {
        addArg("-soot-classpath");
        addArg(arg);
    }

    public void setsoot_modulepath(String arg)
    {
        addArg("-soot-modulepath");
        addArg(arg);
    }

    public void setdotnet_nativehost_path(String arg)
    {
        addArg("-dotnet-nativehost-path");
        addArg(arg);
    }

    public void setprepend_classpath(boolean arg)
    {
        if(arg)
            addArg("-prepend-classpath");
    }

    public void setignore_classpath_errors(boolean arg)
    {
        if(arg)
            addArg("-ignore-classpath-errors");
    }

    public void setprocess_multiple_dex(boolean arg)
    {
        if(arg)
            addArg("-process-multiple-dex");
    }

    public void setsearch_dex_in_archives(boolean arg)
    {
        if(arg)
            addArg("-search-dex-in-archives");
    }

    public void setprocess_dir(Path arg)
    {
        if(process_dir == null)
            process_dir = new Path(getProject());
        process_dir = appendToPath(process_dir, arg);
    }

    public Path createprocess_dir()
    {
        if(process_dir == null)
            process_dir = new Path(getProject());
        return process_dir.createPath();
    }

    public void setprocess_jar_dir(Path arg)
    {
        if(process_jar_dir == null)
            process_jar_dir = new Path(getProject());
        process_jar_dir = appendToPath(process_jar_dir, arg);
    }

    public Path createprocess_jar_dir()
    {
        if(process_jar_dir == null)
            process_jar_dir = new Path(getProject());
        return process_jar_dir.createPath();
    }

    public void setderive_java_version(boolean arg)
    {
        if(arg)
            addArg("-derive-java-version");
    }

    public void setoaat(boolean arg)
    {
        if(arg)
            addArg("-oaat");
    }

    public void setandroid_jars(String arg)
    {
        addArg("-android-jars");
        addArg(arg);
    }

    public void setforce_android_jar(String arg)
    {
        addArg("-force-android-jar");
        addArg(arg);
    }

    public void setast_metrics(boolean arg)
    {
        if(arg)
            addArg("-ast-metrics");
    }

    public void setsrc_prec(String arg)
    {
        if(arg.equals("c") || arg.equals("class") || arg.equals("only-class") || arg.equals("J") || arg.equals("jimple") || arg.equals("java") || arg.equals("apk") || arg.equals("apk-class-jimple") || arg.equals("apk-c-j") || arg.equals("dotnet"))
        {
            addArg("-src-prec");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option src_prec").toString());
        }
    }

    public void setfull_resolver(boolean arg)
    {
        if(arg)
            addArg("-full-resolver");
    }

    public void setignore_methodsource_error(boolean arg)
    {
        if(arg)
            addArg("-ignore-methodsource-error");
    }

    public void setresolve_all_dotnet_methods(boolean arg)
    {
        if(arg)
            addArg("-resolve-all-dotnet-methods");
    }

    public void setallow_phantom_refs(boolean arg)
    {
        if(arg)
            addArg("-allow-phantom-refs");
    }

    public void setallow_phantom_elms(boolean arg)
    {
        if(arg)
            addArg("-allow-phantom-elms");
    }

    public void setallow_cg_errors(boolean arg)
    {
        if(arg)
            addArg("-allow-cg-errors");
    }

    public void setno_bodies_for_excluded(boolean arg)
    {
        if(arg)
            addArg("-no-bodies-for-excluded");
    }

    public void setj2me(boolean arg)
    {
        if(arg)
            addArg("-j2me");
    }

    public void setmain_class(String arg)
    {
        addArg("-main-class");
        addArg(arg);
    }

    public void setpolyglot(boolean arg)
    {
        if(arg)
            addArg("-polyglot");
    }

    public void setpermissive_resolving(boolean arg)
    {
        if(arg)
            addArg("-permissive-resolving");
    }

    public void setdrop_bodies_after_load(boolean arg)
    {
        if(arg)
            addArg("-drop-bodies-after-load");
    }

    public void setoutput_dir(String arg)
    {
        addArg("-output-dir");
        addArg(arg);
    }

    public void setoutput_format(String arg)
    {
        if(arg.equals("J") || arg.equals("jimple") || arg.equals("j") || arg.equals("jimp") || arg.equals("S") || arg.equals("shimple") || arg.equals("s") || arg.equals("shimp") || arg.equals("B") || arg.equals("baf") || arg.equals("b") || arg.equals("G") || arg.equals("grimple") || arg.equals("g") || arg.equals("grimp") || arg.equals("X") || arg.equals("xml") || arg.equals("dex") || arg.equals("force-dex") || arg.equals("n") || arg.equals("none") || arg.equals("jasmin") || arg.equals("c") || arg.equals("class") || arg.equals("d") || arg.equals("dava") || arg.equals("t") || arg.equals("template") || arg.equals("a") || arg.equals("asm"))
        {
            addArg("-output-format");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option output_format").toString());
        }
    }

    public void setjava_version(String arg)
    {
        if(arg.equals("default") || arg.equals("1.1") || arg.equals("1") || arg.equals("1.2") || arg.equals("2") || arg.equals("1.3") || arg.equals("3") || arg.equals("1.4") || arg.equals("4") || arg.equals("1.5") || arg.equals("5") || arg.equals("1.6") || arg.equals("6") || arg.equals("1.7") || arg.equals("7") || arg.equals("1.8") || arg.equals("8") || arg.equals("1.9") || arg.equals("9") || arg.equals("1.10") || arg.equals("10") || arg.equals("1.11") || arg.equals("11") || arg.equals("1.12") || arg.equals("12"))
        {
            addArg("-java-version");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option java_version").toString());
        }
    }

    public void setoutput_jar(boolean arg)
    {
        if(arg)
            addArg("-output-jar");
    }

    public void sethierarchy_dirs(boolean arg)
    {
        if(arg)
            addArg("-hierarchy-dirs");
    }

    public void setxml_attributes(boolean arg)
    {
        if(arg)
            addArg("-xml-attributes");
    }

    public void setprint_tags_in_output(boolean arg)
    {
        if(arg)
            addArg("-print-tags-in-output");
    }

    public void setno_output_source_file_attribute(boolean arg)
    {
        if(arg)
            addArg("-no-output-source-file-attribute");
    }

    public void setno_output_inner_classes_attribute(boolean arg)
    {
        if(arg)
            addArg("-no-output-inner-classes-attribute");
    }

    public void setdump_body(Path arg)
    {
        if(dump_body == null)
            dump_body = new Path(getProject());
        dump_body = appendToPath(dump_body, arg);
    }

    public Path createdump_body()
    {
        if(dump_body == null)
            dump_body = new Path(getProject());
        return dump_body.createPath();
    }

    public void setdump_cfg(Path arg)
    {
        if(dump_cfg == null)
            dump_cfg = new Path(getProject());
        dump_cfg = appendToPath(dump_cfg, arg);
    }

    public Path createdump_cfg()
    {
        if(dump_cfg == null)
            dump_cfg = new Path(getProject());
        return dump_cfg.createPath();
    }

    public void setshow_exception_dests(boolean arg)
    {
        if(arg)
            addArg("-show-exception-dests");
    }

    public void setgzip(boolean arg)
    {
        if(arg)
            addArg("-gzip");
    }

    public void setforce_overwrite(boolean arg)
    {
        if(arg)
            addArg("-force-overwrite");
    }

    public void setplugin(Path arg)
    {
        if(plugin == null)
            plugin = new Path(getProject());
        plugin = appendToPath(plugin, arg);
    }

    public Path createplugin()
    {
        if(plugin == null)
            plugin = new Path(getProject());
        return plugin.createPath();
    }

    public void setwrong_staticness(String arg)
    {
        if(arg.equals("fail") || arg.equals("ignore") || arg.equals("fix") || arg.equals("fixstrict"))
        {
            addArg("-wrong-staticness");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option wrong_staticness").toString());
        }
    }

    public void setfield_type_mismatches(String arg)
    {
        if(arg.equals("fail") || arg.equals("ignore") || arg.equals("null"))
        {
            addArg("-field-type-mismatches");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option field_type_mismatches").toString());
        }
    }

    public void setoptimize(boolean arg)
    {
        if(arg)
            addArg("-optimize");
    }

    public void setwhole_optimize(boolean arg)
    {
        if(arg)
            addArg("-whole-optimize");
    }

    public void setvia_grimp(boolean arg)
    {
        if(arg)
            addArg("-via-grimp");
    }

    public void setvia_shimple(boolean arg)
    {
        if(arg)
            addArg("-via-shimple");
    }

    public void setthrow_analysis(String arg)
    {
        if(arg.equals("pedantic") || arg.equals("unit") || arg.equals("dalvik") || arg.equals("dotnet") || arg.equals("auto-select"))
        {
            addArg("-throw-analysis");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option throw_analysis").toString());
        }
    }

    public void setcheck_init_throw_analysis(String arg)
    {
        if(arg.equals("auto") || arg.equals("pedantic") || arg.equals("unit") || arg.equals("dalvik") || arg.equals("dotnet"))
        {
            addArg("-check-init-throw-analysis");
            addArg(arg);
        } else
        {
            throw new BuildException((new StringBuilder()).append("Bad value ").append(arg).append(" for option check_init_throw_analysis").toString());
        }
    }

    public void setomit_excepting_unit_edges(boolean arg)
    {
        if(arg)
            addArg("-omit-excepting-unit-edges");
    }

    public void settrim_cfgs(boolean arg)
    {
        if(arg)
            addArg("-trim-cfgs");
    }

    public void setignore_resolution_errors(boolean arg)
    {
        if(arg)
            addArg("-ignore-resolution-errors");
    }

    public void setinclude(Path arg)
    {
        if(include == null)
            include = new Path(getProject());
        include = appendToPath(include, arg);
    }

    public Path createinclude()
    {
        if(include == null)
            include = new Path(getProject());
        return include.createPath();
    }

    public void setexclude(Path arg)
    {
        if(exclude == null)
            exclude = new Path(getProject());
        exclude = appendToPath(exclude, arg);
    }

    public Path createexclude()
    {
        if(exclude == null)
            exclude = new Path(getProject());
        return exclude.createPath();
    }

    public void setinclude_all(boolean arg)
    {
        if(arg)
            addArg("-include-all");
    }

    public void setdynamic_class(Path arg)
    {
        if(dynamic_class == null)
            dynamic_class = new Path(getProject());
        dynamic_class = appendToPath(dynamic_class, arg);
    }

    public Path createdynamic_class()
    {
        if(dynamic_class == null)
            dynamic_class = new Path(getProject());
        return dynamic_class.createPath();
    }

    public void setdynamic_dir(Path arg)
    {
        if(dynamic_dir == null)
            dynamic_dir = new Path(getProject());
        dynamic_dir = appendToPath(dynamic_dir, arg);
    }

    public Path createdynamic_dir()
    {
        if(dynamic_dir == null)
            dynamic_dir = new Path(getProject());
        return dynamic_dir.createPath();
    }

    public void setdynamic_package(Path arg)
    {
        if(dynamic_package == null)
            dynamic_package = new Path(getProject());
        dynamic_package = appendToPath(dynamic_package, arg);
    }

    public Path createdynamic_package()
    {
        if(dynamic_package == null)
            dynamic_package = new Path(getProject());
        return dynamic_package.createPath();
    }

    public void setkeep_line_number(boolean arg)
    {
        if(arg)
            addArg("-keep-line-number");
    }

    public void setkeep_offset(boolean arg)
    {
        if(arg)
            addArg("-keep-offset");
    }

    public void setwrite_local_annotations(boolean arg)
    {
        if(arg)
            addArg("-write-local-annotations");
    }

    public void setannot_purity(boolean arg)
    {
        if(arg)
            addArg("-annot-purity");
    }

    public void setannot_nullpointer(boolean arg)
    {
        if(arg)
            addArg("-annot-nullpointer");
    }

    public void setannot_arraybounds(boolean arg)
    {
        if(arg)
            addArg("-annot-arraybounds");
    }

    public void setannot_side_effect(boolean arg)
    {
        if(arg)
            addArg("-annot-side-effect");
    }

    public void setannot_fieldrw(boolean arg)
    {
        if(arg)
            addArg("-annot-fieldrw");
    }

    public void settime(boolean arg)
    {
        if(arg)
            addArg("-time");
    }

    public void setsubtract_gc(boolean arg)
    {
        if(arg)
            addArg("-subtract-gc");
    }

    public void setno_writeout_body_releasing(boolean arg)
    {
        if(arg)
            addArg("-no-writeout-body-releasing");
    }

    public Object createp_jb()
    {
        Object ret = new PhaseOptjb();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_dtr()
    {
        Object ret = new PhaseOptjb_dtr();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_ese()
    {
        Object ret = new PhaseOptjb_ese();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_ls()
    {
        Object ret = new PhaseOptjb_ls();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_sils()
    {
        Object ret = new PhaseOptjb_sils();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_a()
    {
        Object ret = new PhaseOptjb_a();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_ule()
    {
        Object ret = new PhaseOptjb_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_tr()
    {
        Object ret = new PhaseOptjb_tr();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_ulp()
    {
        Object ret = new PhaseOptjb_ulp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_lns()
    {
        Object ret = new PhaseOptjb_lns();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_cp()
    {
        Object ret = new PhaseOptjb_cp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_dae()
    {
        Object ret = new PhaseOptjb_dae();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_cp_ule()
    {
        Object ret = new PhaseOptjb_cp_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_lp()
    {
        Object ret = new PhaseOptjb_lp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_ne()
    {
        Object ret = new PhaseOptjb_ne();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_uce()
    {
        Object ret = new PhaseOptjb_uce();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_tt()
    {
        Object ret = new PhaseOptjb_tt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jb_cbf()
    {
        Object ret = new PhaseOptjb_cbf();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj()
    {
        Object ret = new PhaseOptjj();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_ls()
    {
        Object ret = new PhaseOptjj_ls();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_sils()
    {
        Object ret = new PhaseOptjj_sils();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_a()
    {
        Object ret = new PhaseOptjj_a();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_ule()
    {
        Object ret = new PhaseOptjj_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_tr()
    {
        Object ret = new PhaseOptjj_tr();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_ulp()
    {
        Object ret = new PhaseOptjj_ulp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_lns()
    {
        Object ret = new PhaseOptjj_lns();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_cp()
    {
        Object ret = new PhaseOptjj_cp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_dae()
    {
        Object ret = new PhaseOptjj_dae();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_cp_ule()
    {
        Object ret = new PhaseOptjj_cp_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_lp()
    {
        Object ret = new PhaseOptjj_lp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_ne()
    {
        Object ret = new PhaseOptjj_ne();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jj_uce()
    {
        Object ret = new PhaseOptjj_uce();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjpp()
    {
        Object ret = new PhaseOptwjpp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjpp_cimbt()
    {
        Object ret = new PhaseOptwjpp_cimbt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wspp()
    {
        Object ret = new PhaseOptwspp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_cg()
    {
        Object ret = new PhaseOptcg();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_cg_cha()
    {
        Object ret = new PhaseOptcg_cha();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_cg_spark()
    {
        Object ret = new PhaseOptcg_spark();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_cg_paddle()
    {
        Object ret = new PhaseOptcg_paddle();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wstp()
    {
        Object ret = new PhaseOptwstp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wsop()
    {
        Object ret = new PhaseOptwsop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjtp()
    {
        Object ret = new PhaseOptwjtp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjtp_mhp()
    {
        Object ret = new PhaseOptwjtp_mhp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjtp_tn()
    {
        Object ret = new PhaseOptwjtp_tn();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjtp_rdc()
    {
        Object ret = new PhaseOptwjtp_rdc();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjop()
    {
        Object ret = new PhaseOptwjop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjop_smb()
    {
        Object ret = new PhaseOptwjop_smb();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjop_si()
    {
        Object ret = new PhaseOptwjop_si();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap()
    {
        Object ret = new PhaseOptwjap();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_ra()
    {
        Object ret = new PhaseOptwjap_ra();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_umt()
    {
        Object ret = new PhaseOptwjap_umt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_uft()
    {
        Object ret = new PhaseOptwjap_uft();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_tqt()
    {
        Object ret = new PhaseOptwjap_tqt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_cgg()
    {
        Object ret = new PhaseOptwjap_cgg();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_wjap_purity()
    {
        Object ret = new PhaseOptwjap_purity();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_shimple()
    {
        Object ret = new PhaseOptshimple();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_stp()
    {
        Object ret = new PhaseOptstp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_sop()
    {
        Object ret = new PhaseOptsop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_sop_cpf()
    {
        Object ret = new PhaseOptsop_cpf();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jtp()
    {
        Object ret = new PhaseOptjtp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop()
    {
        Object ret = new PhaseOptjop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_cse()
    {
        Object ret = new PhaseOptjop_cse();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_bcm()
    {
        Object ret = new PhaseOptjop_bcm();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_lcm()
    {
        Object ret = new PhaseOptjop_lcm();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_cp()
    {
        Object ret = new PhaseOptjop_cp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_cpf()
    {
        Object ret = new PhaseOptjop_cpf();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_cbf()
    {
        Object ret = new PhaseOptjop_cbf();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_dae()
    {
        Object ret = new PhaseOptjop_dae();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_nce()
    {
        Object ret = new PhaseOptjop_nce();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_uce1()
    {
        Object ret = new PhaseOptjop_uce1();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_ubf1()
    {
        Object ret = new PhaseOptjop_ubf1();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_uce2()
    {
        Object ret = new PhaseOptjop_uce2();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_ubf2()
    {
        Object ret = new PhaseOptjop_ubf2();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jop_ule()
    {
        Object ret = new PhaseOptjop_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap()
    {
        Object ret = new PhaseOptjap();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_npc()
    {
        Object ret = new PhaseOptjap_npc();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_npcolorer()
    {
        Object ret = new PhaseOptjap_npcolorer();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_abc()
    {
        Object ret = new PhaseOptjap_abc();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_profiling()
    {
        Object ret = new PhaseOptjap_profiling();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_sea()
    {
        Object ret = new PhaseOptjap_sea();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_fieldrw()
    {
        Object ret = new PhaseOptjap_fieldrw();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_cgtagger()
    {
        Object ret = new PhaseOptjap_cgtagger();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_parity()
    {
        Object ret = new PhaseOptjap_parity();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_pat()
    {
        Object ret = new PhaseOptjap_pat();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_lvtagger()
    {
        Object ret = new PhaseOptjap_lvtagger();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_rdtagger()
    {
        Object ret = new PhaseOptjap_rdtagger();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_che()
    {
        Object ret = new PhaseOptjap_che();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_umt()
    {
        Object ret = new PhaseOptjap_umt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_lit()
    {
        Object ret = new PhaseOptjap_lit();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_aet()
    {
        Object ret = new PhaseOptjap_aet();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_jap_dmt()
    {
        Object ret = new PhaseOptjap_dmt();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gb()
    {
        Object ret = new PhaseOptgb();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gb_a1()
    {
        Object ret = new PhaseOptgb_a1();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gb_cf()
    {
        Object ret = new PhaseOptgb_cf();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gb_a2()
    {
        Object ret = new PhaseOptgb_a2();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gb_ule()
    {
        Object ret = new PhaseOptgb_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_gop()
    {
        Object ret = new PhaseOptgop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb()
    {
        Object ret = new PhaseOptbb();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_lso()
    {
        Object ret = new PhaseOptbb_lso();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_sco()
    {
        Object ret = new PhaseOptbb_sco();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_pho()
    {
        Object ret = new PhaseOptbb_pho();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_ule()
    {
        Object ret = new PhaseOptbb_ule();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_lp()
    {
        Object ret = new PhaseOptbb_lp();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bb_ne()
    {
        Object ret = new PhaseOptbb_ne();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_bop()
    {
        Object ret = new PhaseOptbop();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_tag()
    {
        Object ret = new PhaseOpttag();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_tag_ln()
    {
        Object ret = new PhaseOpttag_ln();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_tag_an()
    {
        Object ret = new PhaseOpttag_an();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_tag_dep()
    {
        Object ret = new PhaseOpttag_dep();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_tag_fieldrw()
    {
        Object ret = new PhaseOpttag_fieldrw();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_db()
    {
        Object ret = new PhaseOptdb();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_db_transformations()
    {
        Object ret = new PhaseOptdb_transformations();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_db_renamer()
    {
        Object ret = new PhaseOptdb_renamer();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_db_deobfuscate()
    {
        Object ret = new PhaseOptdb_deobfuscate();
        phaseopts.add(ret);
        return ret;
    }

    public Object createp_db_force_recompile()
    {
        Object ret = new PhaseOptdb_force_recompile();
        phaseopts.add(ret);
        return ret;
    }

    public static final boolean DEBUG = true;
    private ArrayList args;
    private List phaseopts;
    private Path phase_help;
    private Path process_dir;
    private Path process_jar_dir;
    private Path dump_body;
    private Path dump_cfg;
    private Path plugin;
    private Path include;
    private Path exclude;
    private Path dynamic_class;
    private Path dynamic_dir;
    private Path dynamic_package;

}
