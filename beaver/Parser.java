// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parser.java

package beaver;

import java.io.IOException;
import java.io.PrintStream;

// Referenced classes of package beaver:
//            Symbol, ParsingTables, Scanner

public abstract class Parser
{
    public class Simulator
    {

        public boolean parse(TokenStream in)
            throws IOException
        {
            initStack();
            do
            {
                Symbol token = in.nextToken();
                do
                {
                    short act = tables.findParserAction(states[top], token.id);
                    if(act > 0)
                    {
                        shift(act);
                        break;
                    }
                    if(act == accept_action_id)
                        return true;
                    if(act < 0)
                    {
                        short nt_id = reduce(~act);
                        act = tables.findNextState(states[top], nt_id);
                        if(act > 0)
                            shift(act);
                        else
                            return act == accept_action_id;
                    } else
                    {
                        return false;
                    }
                } while(true);
            } while(!in.isFull());
            return true;
        }

        private void initStack()
            throws IOException
        {
            if(states == null || states.length < Parser.this.states.length)
            {
                states = new short[Parser.this.states.length];
                min_top = 0;
            }
            System.arraycopy(Parser.this.states, min_top, states, min_top, (top = Parser.this.top) + 1);
        }

        private void increaseStackCapacity()
        {
            short new_states[] = new short[states.length * 2];
            System.arraycopy(states, 0, new_states, 0, states.length);
            states = new_states;
        }

        private void shift(short state)
        {
            if(++top == states.length)
                increaseStackCapacity();
            states[top] = state;
        }

        private short reduce(int rule_id)
        {
            int rule_info = tables.rule_infos[rule_id];
            int rhs_size = rule_info & 0xffff;
            top -= rhs_size;
            min_top = Math.min(min_top, top);
            return (short)(rule_info >>> 16);
        }

        private short states[];
        private int top;
        private int min_top;
        final Parser this$0;

        public Simulator()
        {
            this.this$0 = Parser.this;
            super();
        }
    }

    public class TokenStream
    {

        public Symbol nextToken()
            throws IOException
        {
            if(buffer != null)
            {
                if(n_read < n_written)
                    return buffer[n_read++];
                if(n_written < n_marked)
                {
                    n_read++;
                    return buffer[n_written++] = readToken();
                }
                buffer = null;
            }
            return readToken();
        }

        public void alloc(int size)
        {
            buffer = new Symbol[(n_marked = size) + 1];
            n_read = n_written = 0;
        }

        public void rewind()
        {
            n_read = 0;
        }

        public void insert(Symbol t0, Symbol t1)
        {
            if(buffer.length - n_written < 2)
            {
                throw new IllegalStateException("not enough space in the buffer");
            } else
            {
                System.arraycopy(buffer, 0, buffer, 2, n_written);
                buffer[0] = t0;
                buffer[1] = t1;
                n_written += 2;
                return;
            }
        }

        public Symbol remove(int i)
        {
            Symbol token = buffer[i];
            int last;
            for(last = n_written - 1; i < last;)
                buffer[i] = buffer[++i];

            n_written = last;
            return token;
        }

        boolean isFull()
        {
            return n_read == n_marked;
        }

        private Symbol readToken()
            throws IOException
        {
            do
                try
                {
                    return scanner.nextToken();
                }
                catch(Scanner.Exception e)
                {
                    report.scannerError(e);
                }
            while(true);
        }

        private Scanner scanner;
        private Symbol buffer[];
        private int n_marked;
        private int n_read;
        private int n_written;
        final Parser this$0;

        public TokenStream(Scanner scanner)
        {
            this.this$0 = Parser.this;
            super();
            this.scanner = scanner;
        }

        public TokenStream(Scanner scanner, Symbol first_symbol)
        {
            this(scanner);
            alloc(1);
            buffer[0] = first_symbol;
            n_written++;
        }
    }

    public static class Events
    {

        public void scannerError(Scanner.Exception e)
        {
            System.err.print("Scanner Error:");
            if(e.line > 0)
            {
                System.err.print(e.line);
                System.err.print(',');
                System.err.print(e.column);
                System.err.print(':');
            }
            System.err.print(' ');
            System.err.println(e.getMessage());
        }

        public void syntaxError(Symbol token)
        {
            System.err.print(':');
            System.err.print(Symbol.getLine(token.start));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.start));
            System.err.print('-');
            System.err.print(Symbol.getLine(token.end));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.end));
            System.err.print(": Syntax Error: unexpected token ");
            if(token.value != null)
            {
                System.err.print('"');
                System.err.print(token.value);
                System.err.println('"');
            } else
            {
                System.err.print('#');
                System.err.println(token.id);
            }
        }

        public void unexpectedTokenRemoved(Symbol token)
        {
            System.err.print(':');
            System.err.print(Symbol.getLine(token.start));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.start));
            System.err.print('-');
            System.err.print(Symbol.getLine(token.end));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.end));
            System.err.print(": Recovered: removed unexpected token ");
            if(token.value != null)
            {
                System.err.print('"');
                System.err.print(token.value);
                System.err.println('"');
            } else
            {
                System.err.print('#');
                System.err.println(token.id);
            }
        }

        public void missingTokenInserted(Symbol token)
        {
            System.err.print(':');
            System.err.print(Symbol.getLine(token.start));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.start));
            System.err.print('-');
            System.err.print(Symbol.getLine(token.end));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.end));
            System.err.print(": Recovered: inserted missing token ");
            if(token.value != null)
            {
                System.err.print('"');
                System.err.print(token.value);
                System.err.println('"');
            } else
            {
                System.err.print('#');
                System.err.println(token.id);
            }
        }

        public void misspelledTokenReplaced(Symbol token)
        {
            System.err.print(':');
            System.err.print(Symbol.getLine(token.start));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.start));
            System.err.print('-');
            System.err.print(Symbol.getLine(token.end));
            System.err.print(',');
            System.err.print(Symbol.getColumn(token.end));
            System.err.print(": Recovered: replaced unexpected token with ");
            if(token.value != null)
            {
                System.err.print('"');
                System.err.print(token.value);
                System.err.println('"');
            } else
            {
                System.err.print('#');
                System.err.println(token.id);
            }
        }

        public void errorPhraseRemoved(Symbol error)
        {
            System.err.print(':');
            System.err.print(Symbol.getLine(error.start));
            System.err.print(',');
            System.err.print(Symbol.getColumn(error.start));
            System.err.print('-');
            System.err.print(Symbol.getLine(error.end));
            System.err.print(',');
            System.err.print(Symbol.getColumn(error.end));
            System.err.println(": Recovered: removed error phrase");
        }

        public Events()
        {
        }
    }

    public static class Exception extends java.lang.Exception
    {

        Exception(String msg)
        {
            super(msg);
        }
    }


    protected Parser(ParsingTables tables)
    {
        this.tables = tables;
        accept_action_id = (short)(~tables.rule_infos.length);
        states = new short[256];
    }

    public Object parse(Scanner source)
        throws IOException, Exception
    {
        init();
        return parse(new TokenStream(source));
    }

    public Object parse(Scanner source, short alt_goal_marker_id)
        throws IOException, Exception
    {
        init();
        TokenStream in = new TokenStream(source, new Symbol(alt_goal_marker_id));
        return parse(in);
    }

    private Object parse(TokenStream in)
        throws IOException, Exception
    {
label0:
        do
        {
            Symbol token = in.nextToken();
            do
            {
                short act = tables.findParserAction(states[top], token.id);
                if(act > 0)
                {
                    shift(token, act);
                    continue label0;
                }
                if(act == accept_action_id)
                {
                    Symbol goal = _symbols[top];
                    _symbols = null;
                    return goal.value;
                }
                if(act >= 0)
                    break;
                Symbol nt = reduce(~act);
                act = tables.findNextState(states[top], nt.id);
                if(act > 0)
                    shift(nt, act);
                else
                if(act == accept_action_id)
                {
                    _symbols = null;
                    return nt.value;
                } else
                {
                    throw new IllegalStateException("Cannot shift a nonterminal");
                }
            } while(true);
            report.syntaxError(token);
            recoverFromError(token, in);
        } while(true);
    }

    protected abstract Symbol invokeReduceAction(int i, int j);

    private void init()
    {
        if(report == null)
            report = new Events();
        _symbols = new Symbol[states.length];
        top = 0;
        _symbols[top] = new Symbol("none");
        states[top] = 1;
    }

    private void increaseStackCapacity()
    {
        short new_states[] = new short[states.length * 2];
        System.arraycopy(states, 0, new_states, 0, states.length);
        states = new_states;
        Symbol new_stack[] = new Symbol[states.length];
        System.arraycopy(_symbols, 0, new_stack, 0, _symbols.length);
        _symbols = new_stack;
    }

    private void shift(Symbol sym, short goto_state)
    {
        if(++top == states.length)
            increaseStackCapacity();
        _symbols[top] = sym;
        states[top] = goto_state;
    }

    private Symbol reduce(int rule_id)
    {
        int rule_info = tables.rule_infos[rule_id];
        int rhs_size = rule_info & 0xffff;
        top -= rhs_size;
        Symbol lhs_sym = invokeReduceAction(rule_id, top);
        lhs_sym.id = (short)(rule_info >>> 16);
        if(rhs_size == 0)
        {
            lhs_sym.start = lhs_sym.end = _symbols[top].end;
        } else
        {
            lhs_sym.start = _symbols[top + 1].start;
            lhs_sym.end = _symbols[top + rhs_size].end;
        }
        return lhs_sym;
    }

    protected void recoverFromError(Symbol token, TokenStream in)
        throws IOException, Exception
    {
        if(token.id == 0)
            throw new Exception("Cannot recover from the syntax error");
        Simulator sim = new Simulator();
        in.alloc(3);
        short current_state = states[top];
        if(!tables.compressed)
        {
            short first_term_id = tables.findFirstTerminal(current_state);
            if(first_term_id >= 0)
            {
                Symbol term = new Symbol(first_term_id, _symbols[top].end, token.start);
                in.insert(term, token);
                in.rewind();
                if(sim.parse(in))
                {
                    in.rewind();
                    report.missingTokenInserted(term);
                    return;
                }
                int offset = tables.actn_offsets[current_state];
                for(short term_id = (short)(first_term_id + 1); term_id < tables.n_term; term_id++)
                {
                    int index = offset + term_id;
                    if(index >= tables.lookaheads.length)
                        break;
                    if(tables.lookaheads[index] != term_id)
                        continue;
                    term.id = term_id;
                    in.rewind();
                    if(sim.parse(in))
                    {
                        in.rewind();
                        report.missingTokenInserted(term);
                        return;
                    }
                }

                in.remove(1);
                term.start = token.start;
                term.end = token.end;
                for(short term_id = first_term_id; term_id < tables.n_term; term_id++)
                {
                    int index = offset + term_id;
                    if(index >= tables.lookaheads.length)
                        break;
                    if(tables.lookaheads[index] != term_id)
                        continue;
                    term.id = term_id;
                    in.rewind();
                    if(sim.parse(in))
                    {
                        in.rewind();
                        report.misspelledTokenReplaced(term);
                        return;
                    }
                }

                in.remove(0);
            }
        }
        if(sim.parse(in))
        {
            in.rewind();
            report.unexpectedTokenRemoved(token);
            return;
        }
        Symbol first_sym = token;
        Symbol last_sym = token;
        short goto_state;
        while((goto_state = tables.findNextState(states[top], tables.error_symbol_id)) <= 0) 
        {
            first_sym = _symbols[top];
            if(--top < 0)
                throw new Exception("Cannot recover from the syntax error");
        }
        Symbol error = new Symbol(tables.error_symbol_id, first_sym.start, last_sym.end);
        shift(error, goto_state);
        in.rewind();
        for(; !sim.parse(in); in.rewind())
        {
            last_sym = in.remove(0);
            if(last_sym.id == 0)
                throw new Exception("Cannot recover from the syntax error");
        }

        error.end = last_sym.end;
        in.rewind();
        report.errorPhraseRemoved(error);
    }

    protected final ParsingTables tables;
    protected final short accept_action_id;
    protected short states[];
    protected int top;
    protected Symbol _symbols[];
    protected Events report;
}
