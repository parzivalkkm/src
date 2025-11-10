// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   lr_parser.java

package java_cup.runtime;

import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.*;

// Referenced classes of package java_cup.runtime:
//            DefaultSymbolFactory, Scanner, SymbolFactory, Symbol, 
//            virtual_parse_stack, ComplexSymbolFactory

public abstract class lr_parser
{

    /**
     * @deprecated Method lr_parser is deprecated
     */

    public lr_parser()
    {
        this(((SymbolFactory) (new DefaultSymbolFactory())));
    }

    public lr_parser(SymbolFactory fac)
    {
        _done_parsing = false;
        stack = new Stack();
        symbolFactory = fac;
    }

    /**
     * @deprecated Method lr_parser is deprecated
     */

    public lr_parser(Scanner s)
    {
        this(s, ((SymbolFactory) (new DefaultSymbolFactory())));
    }

    public lr_parser(Scanner s, SymbolFactory symfac)
    {
        this();
        symbolFactory = symfac;
        setScanner(s);
    }

    public SymbolFactory getSymbolFactory()
    {
        return symbolFactory;
    }

    protected int error_sync_size()
    {
        return 3;
    }

    public abstract short[][] production_table();

    public abstract short[][] action_table();

    public abstract short[][] reduce_table();

    public abstract int start_state();

    public abstract int start_production();

    public abstract int EOF_sym();

    public abstract int error_sym();

    public void done_parsing()
    {
        _done_parsing = true;
    }

    public void setScanner(Scanner s)
    {
        _scanner = s;
    }

    public Scanner getScanner()
    {
        return _scanner;
    }

    public abstract Symbol do_action(int i, lr_parser lr_parser1, Stack stack1, int j)
        throws Exception;

    public void user_init()
        throws Exception
    {
    }

    protected abstract void init_actions()
        throws Exception;

    public Symbol scan()
        throws Exception
    {
        Symbol sym = getScanner().next_token();
        return sym == null ? getSymbolFactory().newSymbol("END_OF_FILE", EOF_sym()) : sym;
    }

    public void report_fatal_error(String message, Object info)
        throws Exception
    {
        done_parsing();
        report_error(message, info);
        throw new Exception("Can't recover from previous error(s)");
    }

    public void report_error(String message, Object info)
    {
        if(info instanceof ComplexSymbolFactory.ComplexSymbol)
        {
            ComplexSymbolFactory.ComplexSymbol cs = (ComplexSymbolFactory.ComplexSymbol)info;
            System.err.println((new StringBuilder(String.valueOf(message))).append(" for input symbol \"").append(cs.getName()).append("\" spanning from ").append(cs.getLeft()).append(" to ").append(cs.getRight()).toString());
            return;
        }
        System.err.print(message);
        System.err.flush();
        if(info instanceof Symbol)
            if(((Symbol)info).left != -1)
                System.err.println((new StringBuilder(" at character ")).append(((Symbol)info).left).append(" of input").toString());
            else
                System.err.println("");
    }

    public void syntax_error(Symbol cur_token)
    {
        report_error("Syntax error", cur_token);
        report_expected_token_ids();
    }

    public Class getSymbolContainer()
    {
        return null;
    }

    protected void report_expected_token_ids()
    {
        List ids = expected_token_ids();
        LinkedList list = new LinkedList();
        Integer expected;
        for(Iterator iterator = ids.iterator(); iterator.hasNext(); list.add(symbl_name_from_id(expected.intValue())))
            expected = (Integer)iterator.next();

        System.out.println((new StringBuilder("instead expected token classes are ")).append(list).toString());
    }

    public String symbl_name_from_id(int id)
    {
        Field fields[] = getSymbolContainer().getFields();
        Field afield[];
        int j = (afield = fields).length;
        for(int i = 0; i < j; i++)
        {
            Field f = afield[i];
            try
            {
                if(f.getInt(null) == id)
                    return f.getName();
            }
            catch(IllegalArgumentException illegalargumentexception) { }
            catch(IllegalAccessException illegalaccessexception) { }
        }

        return "invalid symbol id";
    }

    public List expected_token_ids()
    {
        List ret = new LinkedList();
        int parse_state = ((Symbol)stack.peek()).parse_state;
        short row[] = action_tab[parse_state];
        for(int i = 0; i < row.length; i += 2)
            if(row[i] != -1 && validate_expected_symbol(row[i]))
                ret.add(new Integer(row[i]));

        return ret;
    }

    private boolean validate_expected_symbol(int id)
    {
        virtual_parse_stack vstack = new virtual_parse_stack(stack);
_L2:
        int act = get_action(vstack.top(), id);
        if(act == 0)
            return false;
        if(act <= 0)
            break MISSING_BLOCK_LABEL_55;
        vstack.push(act - 1);
        if(advance_lookahead()) goto _L2; else goto _L1
_L1:
        return true;
        if(-act - 1 == start_production())
            return true;
        try
        {
            short lhs = production_tab[-act - 1][0];
            short rhs_size = production_tab[-act - 1][1];
            for(int i = 0; i < rhs_size; i++)
                vstack.pop();

            vstack.push(get_reduce(vstack.top(), lhs));
        }
        catch(Exception e)
        {
            e.printStackTrace();
            return true;
        }
          goto _L2
    }

    public void unrecovered_syntax_error(Symbol cur_token)
        throws Exception
    {
        report_fatal_error("Couldn't repair and continue parse", cur_token);
    }

    protected final short get_action(int state, int sym)
    {
        short row[] = action_tab[state];
        if(row.length < 20)
        {
            for(int probe = 0; probe < row.length; probe++)
            {
                short tag = row[probe++];
                if(tag == sym || tag == -1)
                    return row[probe];
            }

        } else
        {
            int first = 0;
            for(int last = (row.length - 1) / 2 - 1; first <= last;)
            {
                int probe = (first + last) / 2;
                if(sym == row[probe * 2])
                    return row[probe * 2 + 1];
                if(sym > row[probe * 2])
                    first = probe + 1;
                else
                    last = probe - 1;
            }

            return row[row.length - 1];
        }
        return 0;
    }

    protected final short get_reduce(int state, int sym)
    {
        short row[] = reduce_tab[state];
        if(row == null)
            return -1;
        for(int probe = 0; probe < row.length; probe++)
        {
            short tag = row[probe++];
            if(tag == sym || tag == -1)
                return row[probe];
        }

        return -1;
    }

    public Symbol parse()
        throws Exception
    {
        Symbol lhs_sym = null;
        production_tab = production_table();
        action_tab = action_table();
        reduce_tab = reduce_table();
        init_actions();
        user_init();
        cur_token = scan();
        stack.removeAllElements();
        stack.push(getSymbolFactory().startSymbol("START", 0, start_state()));
        tos = 0;
        for(_done_parsing = false; !_done_parsing;)
        {
            if(cur_token.used_by_parser)
                throw new Error("Symbol recycling detected (fix your scanner).");
            int act = get_action(((Symbol)stack.peek()).parse_state, cur_token.sym);
            if(act > 0)
            {
                cur_token.parse_state = act - 1;
                cur_token.used_by_parser = true;
                stack.push(cur_token);
                tos++;
                cur_token = scan();
            } else
            if(act < 0)
            {
                lhs_sym = do_action(-act - 1, this, stack, tos);
                short lhs_sym_num = production_tab[-act - 1][0];
                short handle_size = production_tab[-act - 1][1];
                for(int i = 0; i < handle_size; i++)
                {
                    stack.pop();
                    tos--;
                }

                act = get_reduce(((Symbol)stack.peek()).parse_state, lhs_sym_num);
                lhs_sym.parse_state = act;
                lhs_sym.used_by_parser = true;
                stack.push(lhs_sym);
                tos++;
            } else
            if(act == 0)
            {
                syntax_error(cur_token);
                if(!error_recovery(false))
                {
                    unrecovered_syntax_error(cur_token);
                    done_parsing();
                } else
                {
                    lhs_sym = (Symbol)stack.peek();
                }
            }
        }

        return lhs_sym;
    }

    public void debug_message(String mess)
    {
        System.err.println(mess);
    }

    public void dump_stack()
    {
        if(stack == null)
        {
            debug_message("# Stack dump requested, but stack is null");
            return;
        }
        debug_message("============ Parse Stack Dump ============");
        for(int i = 0; i < stack.size(); i++)
            debug_message((new StringBuilder("Symbol: ")).append(((Symbol)stack.elementAt(i)).sym).append(" State: ").append(((Symbol)stack.elementAt(i)).parse_state).toString());

        debug_message("==========================================");
    }

    public void debug_reduce(int prod_num, int nt_num, int rhs_size)
    {
        debug_message((new StringBuilder("# Reduce with prod #")).append(prod_num).append(" [NT=").append(nt_num).append(", ").append("SZ=").append(rhs_size).append("]").toString());
    }

    public void debug_shift(Symbol shift_tkn)
    {
        debug_message((new StringBuilder("# Shift under term #")).append(shift_tkn.sym).append(" to state #").append(shift_tkn.parse_state).toString());
    }

    public void debug_stack()
    {
        StringBuffer sb = new StringBuffer("## STACK:");
        for(int i = 0; i < stack.size(); i++)
        {
            Symbol s = (Symbol)stack.elementAt(i);
            sb.append((new StringBuilder(" <state ")).append(s.parse_state).append(", sym ").append(s.sym).append(">").toString());
            if(i % 3 == 2 || i == stack.size() - 1)
            {
                debug_message(sb.toString());
                sb = new StringBuffer("         ");
            }
        }

    }

    public Symbol debug_parse()
        throws Exception
    {
        Symbol lhs_sym = null;
        production_tab = production_table();
        action_tab = action_table();
        reduce_tab = reduce_table();
        debug_message("# Initializing parser");
        init_actions();
        user_init();
        cur_token = scan();
        debug_message((new StringBuilder("# Current Symbol is #")).append(cur_token.sym).toString());
        stack.removeAllElements();
        stack.push(getSymbolFactory().startSymbol("START", 0, start_state()));
        tos = 0;
        for(_done_parsing = false; !_done_parsing;)
        {
            if(cur_token.used_by_parser)
                throw new Error("Symbol recycling detected (fix your scanner).");
            int act = get_action(((Symbol)stack.peek()).parse_state, cur_token.sym);
            if(act > 0)
            {
                cur_token.parse_state = act - 1;
                cur_token.used_by_parser = true;
                debug_shift(cur_token);
                stack.push(cur_token);
                tos++;
                cur_token = scan();
                debug_message((new StringBuilder("# Current token is ")).append(cur_token).toString());
            } else
            if(act < 0)
            {
                lhs_sym = do_action(-act - 1, this, stack, tos);
                short lhs_sym_num = production_tab[-act - 1][0];
                short handle_size = production_tab[-act - 1][1];
                debug_reduce(-act - 1, lhs_sym_num, handle_size);
                for(int i = 0; i < handle_size; i++)
                {
                    stack.pop();
                    tos--;
                }

                act = get_reduce(((Symbol)stack.peek()).parse_state, lhs_sym_num);
                debug_message((new StringBuilder("# Reduce rule: top state ")).append(((Symbol)stack.peek()).parse_state).append(", lhs sym ").append(lhs_sym_num).append(" -> state ").append(act).toString());
                lhs_sym.parse_state = act;
                lhs_sym.used_by_parser = true;
                stack.push(lhs_sym);
                tos++;
                debug_message((new StringBuilder("# Goto state #")).append(act).toString());
            } else
            if(act == 0)
            {
                syntax_error(cur_token);
                if(!error_recovery(true))
                {
                    unrecovered_syntax_error(cur_token);
                    done_parsing();
                } else
                {
                    lhs_sym = (Symbol)stack.peek();
                }
            }
        }

        return lhs_sym;
    }

    protected boolean error_recovery(boolean debug)
        throws Exception
    {
        if(debug)
            debug_message("# Attempting error recovery");
        if(!find_recovery_config(debug))
        {
            if(debug)
                debug_message("# Error recovery fails");
            return false;
        }
        read_lookahead();
        do
        {
            if(debug)
                debug_message("# Trying to parse ahead");
            if(try_parse_ahead(debug))
                break;
            if(lookahead[0].sym == EOF_sym())
            {
                if(debug)
                    debug_message("# Error recovery fails at EOF");
                return false;
            }
            if(debug)
                debug_message((new StringBuilder("# Consuming Symbol #")).append(lookahead[0].sym).toString());
            restart_lookahead();
        } while(true);
        if(debug)
            debug_message("# Parse-ahead ok, going back to normal parse");
        parse_lookahead(debug);
        return true;
    }

    protected boolean shift_under_error()
    {
        return get_action(((Symbol)stack.peek()).parse_state, error_sym()) > 0;
    }

    protected boolean find_recovery_config(boolean debug)
    {
        if(debug)
            debug_message("# Finding recovery state on stack");
        Symbol right = (Symbol)stack.peek();
        Symbol left = right;
        while(!shift_under_error()) 
        {
            if(debug)
                debug_message((new StringBuilder("# Pop stack by one, state was # ")).append(((Symbol)stack.peek()).parse_state).toString());
            left = (Symbol)stack.pop();
            tos--;
            if(stack.empty())
            {
                if(debug)
                    debug_message("# No recovery state found on stack");
                return false;
            }
        }
        int act = get_action(((Symbol)stack.peek()).parse_state, error_sym());
        if(debug)
        {
            debug_message((new StringBuilder("# Recover state found (#")).append(((Symbol)stack.peek()).parse_state).append(")").toString());
            debug_message((new StringBuilder("# Shifting on error to state #")).append(act - 1).toString());
        }
        Symbol error_token = getSymbolFactory().newSymbol("ERROR", error_sym(), left, right);
        error_token.parse_state = act - 1;
        error_token.used_by_parser = true;
        stack.push(error_token);
        tos++;
        return true;
    }

    protected void read_lookahead()
        throws Exception
    {
        lookahead = new Symbol[error_sync_size()];
        for(int i = 0; i < error_sync_size(); i++)
        {
            lookahead[i] = cur_token;
            cur_token = scan();
        }

        lookahead_pos = 0;
    }

    protected Symbol cur_err_token()
    {
        return lookahead[lookahead_pos];
    }

    protected boolean advance_lookahead()
    {
        lookahead_pos++;
        return lookahead_pos < error_sync_size();
    }

    protected void restart_lookahead()
        throws Exception
    {
        for(int i = 1; i < error_sync_size(); i++)
            lookahead[i - 1] = lookahead[i];

        lookahead[error_sync_size() - 1] = cur_token;
        cur_token = scan();
        lookahead_pos = 0;
    }

    protected boolean try_parse_ahead(boolean debug)
        throws Exception
    {
        virtual_parse_stack vstack = new virtual_parse_stack(stack);
        do
        {
            int act = get_action(vstack.top(), cur_err_token().sym);
            if(act == 0)
                return false;
            if(act > 0)
            {
                vstack.push(act - 1);
                if(debug)
                    debug_message((new StringBuilder("# Parse-ahead shifts Symbol #")).append(cur_err_token().sym).append(" into state #").append(act - 1).toString());
                if(!advance_lookahead())
                    return true;
            } else
            {
                if(-act - 1 == start_production())
                {
                    if(debug)
                        debug_message("# Parse-ahead accepts");
                    return true;
                }
                short lhs = production_tab[-act - 1][0];
                short rhs_size = production_tab[-act - 1][1];
                for(int i = 0; i < rhs_size; i++)
                    vstack.pop();

                if(debug)
                    debug_message((new StringBuilder("# Parse-ahead reduces: handle size = ")).append(rhs_size).append(" lhs = #").append(lhs).append(" from state #").append(vstack.top()).toString());
                vstack.push(get_reduce(vstack.top(), lhs));
                if(debug)
                    debug_message((new StringBuilder("# Goto state #")).append(vstack.top()).toString());
            }
        } while(true);
    }

    protected void parse_lookahead(boolean debug)
        throws Exception
    {
        Symbol lhs_sym = null;
        lookahead_pos = 0;
        if(debug)
        {
            debug_message("# Reparsing saved input with actions");
            debug_message((new StringBuilder("# Current Symbol is #")).append(cur_err_token().sym).toString());
            debug_message((new StringBuilder("# Current state is #")).append(((Symbol)stack.peek()).parse_state).toString());
        }
        while(!_done_parsing) 
        {
            int act = get_action(((Symbol)stack.peek()).parse_state, cur_err_token().sym);
            if(act > 0)
            {
                cur_err_token().parse_state = act - 1;
                cur_err_token().used_by_parser = true;
                if(debug)
                    debug_shift(cur_err_token());
                stack.push(cur_err_token());
                tos++;
                if(!advance_lookahead())
                {
                    if(debug)
                        debug_message("# Completed reparse");
                    return;
                }
                if(debug)
                    debug_message((new StringBuilder("# Current Symbol is #")).append(cur_err_token().sym).toString());
            } else
            if(act < 0)
            {
                lhs_sym = do_action(-act - 1, this, stack, tos);
                short lhs_sym_num = production_tab[-act - 1][0];
                short handle_size = production_tab[-act - 1][1];
                if(debug)
                    debug_reduce(-act - 1, lhs_sym_num, handle_size);
                for(int i = 0; i < handle_size; i++)
                {
                    stack.pop();
                    tos--;
                }

                act = get_reduce(((Symbol)stack.peek()).parse_state, lhs_sym_num);
                lhs_sym.parse_state = act;
                lhs_sym.used_by_parser = true;
                stack.push(lhs_sym);
                tos++;
                if(debug)
                    debug_message((new StringBuilder("# Goto state #")).append(act).toString());
            } else
            if(act == 0)
            {
                report_fatal_error("Syntax error", lhs_sym);
                return;
            }
        }
    }

    protected static short[][] unpackFromStrings(String sa[])
    {
        StringBuffer sb = new StringBuffer(sa[0]);
        for(int i = 1; i < sa.length; i++)
            sb.append(sa[i]);

        int n = 0;
        int size1 = sb.charAt(n) << 16 | sb.charAt(n + 1);
        n += 2;
        short result[][] = new short[size1][];
        for(int i = 0; i < size1; i++)
        {
            int size2 = sb.charAt(n) << 16 | sb.charAt(n + 1);
            n += 2;
            result[i] = new short[size2];
            for(int j = 0; j < size2; j++)
                result[i][j] = (short)(sb.charAt(n++) - 2);

        }

        return result;
    }

    public SymbolFactory symbolFactory;
    protected static final int _error_sync_size = 3;
    protected boolean _done_parsing;
    protected int tos;
    protected Symbol cur_token;
    protected Stack stack;
    protected short production_tab[][];
    protected short action_tab[][];
    protected short reduce_tab[][];
    private Scanner _scanner;
    protected Symbol lookahead[];
    protected int lookahead_pos;
}
