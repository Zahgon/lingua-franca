/**
 * **********
 *  Copyright (c) 2021, The University of California at Berkeley.
 *
 *  Redistribution and use in source and binary forms, with or without modification,
 *  are permitted provided that the following conditions are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice,
 *  this list of conditions and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice,
 *  this list of conditions and the following disclaimer in the documentation
 *  and/or other materials provided with the distribution.
 *
 *  THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND ANY
 *  EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF
 *  MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL
 *  THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 *  SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 *  PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 *  INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT,
 *  STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF
 *  THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 * *************
 */
package org.lflang.analyses.uclid;

import org.lflang.TimeUnit;
import org.lflang.TimeValue;
import org.lflang.analyses.uclid.UclidGenerator.Tactic;
import org.lflang.dsl.MTLParser;
import org.lflang.dsl.MTLParserBaseVisitor;
import org.lflang.generator.CodeBuilder;

/**
 * (EXPERIMENTAL) Transpiler from an MTL specification to a Uclid axiom.
 */
public class MTLVisitor extends MTLParserBaseVisitor<String> {

    ////////////////////////////////////////////
    //// Protected fields
    /**
     * The main place to put generated code.
     */
    protected CodeBuilder code = new CodeBuilder();

    /**
     * Tactic to be used to prove the property.
     */
    protected Tactic tactic;

    /**
     * Time horizon (in nanoseconds) of the property
     */
    protected long horizon = 0;

    // Constructor
    public MTLVisitor(Tactic tactic) {
        this.tactic = tactic;
    }

    ////////////////////////////////////////////
    //// Public methods
    public String visitMtl(MTLParser.MtlContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitEquivalence(MTLParser.EquivalenceContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitImplication(MTLParser.ImplicationContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitDisjunction(MTLParser.DisjunctionContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitConjunction(MTLParser.ConjunctionContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // A custom dispatch function
    public String _visitUnaryOp(MTLParser.UnaryOpContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitUntil(MTLParser.UntilContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitNoUnaryOp(MTLParser.NoUnaryOpContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitNegation(MTLParser.NegationContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitNext(MTLParser.NextContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitGlobally(MTLParser.GloballyContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitFinally(MTLParser.FinallyContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitPrimary(MTLParser.PrimaryContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitAtomicProp(MTLParser.AtomicPropContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitExpr(MTLParser.ExprContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitSum(MTLParser.SumContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitDifference(MTLParser.DifferenceContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitProduct(MTLParser.ProductContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String visitQuotient(MTLParser.QuotientContext ctx, String prefixIdx, int QFIdx, String prevPrefixIdx, long horizon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ///////////////////////////////////////
    //// Private methods
    /**
     * Return a time value in nanoseconds from an IntervalContext.
     *
     * @param ctx
     * @param getUpper
     * @return
     */
    private long getNanoSecFromIntervalContext(MTLParser.IntervalContext ctx, boolean getUpper) {
        // If we have a singleton, the return value is the same regardless of getUpper.
        if (ctx instanceof MTLParser.SingletonContext) {
            MTLParser.SingletonContext singletonCtx = (MTLParser.SingletonContext) ctx;
            String timeInstantValue = singletonCtx.instant.value.getText();
            String timeInstantUnit = "";
            long timeInstantNanoSec = 0;
            if (!timeInstantValue.equals("0")) {
                timeInstantUnit = singletonCtx.instant.unit.getText();
                TimeValue timeValue = new TimeValue(Integer.valueOf(timeInstantValue), TimeUnit.fromName(timeInstantUnit));
                timeInstantNanoSec = timeValue.toNanoSeconds();
            }
            return timeInstantNanoSec;
        }
        MTLParser.RangeContext rangeCtx = (MTLParser.RangeContext) ctx;
        if (!getUpper) {
            String lowerBoundTimeValue = rangeCtx.lowerbound.value.getText();
            String lowerBoundTimeUnit = "";
            long lowerBoundNanoSec = 0;
            if (!lowerBoundTimeValue.equals("0")) {
                lowerBoundTimeUnit = rangeCtx.lowerbound.unit.getText();
                TimeValue lowerTimeValue = new TimeValue(Integer.valueOf(lowerBoundTimeValue), TimeUnit.fromName(lowerBoundTimeUnit));
                lowerBoundNanoSec = lowerTimeValue.toNanoSeconds();
            }
            return lowerBoundNanoSec;
        } else {
            String upperBoundTimeValue = rangeCtx.upperbound.value.getText();
            String upperBoundTimeUnit = "";
            long upperBoundNanoSec = 0;
            if (!upperBoundTimeValue.equals("0")) {
                upperBoundTimeUnit = rangeCtx.upperbound.unit.getText();
                TimeValue upperTimeValue = new TimeValue(Integer.valueOf(upperBoundTimeValue), TimeUnit.fromName(upperBoundTimeUnit));
                upperBoundNanoSec = upperTimeValue.toNanoSeconds();
            }
            return upperBoundNanoSec;
        }
    }

    /**
     * Generate a time predicate from a range.
     *
     * @param ctx
     * @param lowerBoundNanoSec The lowerbound of the time interval (in nanoseconds) in an MTL formula
     * @param upperBoundNanoSec The upperbound of the time interval (in nanoseconds) in an MTL formula
     * @return
     */
    private String generateTimePredicate(MTLParser.IntervalContext ctx, long lowerBoundNanoSec, long upperBoundNanoSec, String prefixIdx, String prevPrefixIdx) {
        String timePredicate = "";
        if (ctx instanceof MTLParser.SingletonContext) {
            MTLParser.SingletonContext singletonCtx = (MTLParser.SingletonContext) ctx;
            timePredicate += "tag_same(g(" + prefixIdx + "), " + "tag_delay(g(" + prevPrefixIdx + "), " + upperBoundNanoSec + "))";
        } else {
            // Since MTL doesn't include microsteps, we only compare timestamps here.
            MTLParser.RangeContext rangeCtx = (MTLParser.RangeContext) ctx;
            timePredicate += "(";
            if (rangeCtx.LBRACKET() != null) {
                timePredicate += "pi1(g(" + prefixIdx + "))" + " >= " + "(" + "pi1(g(" + prevPrefixIdx + "))" + " + " + lowerBoundNanoSec + ")";
            } else {
                timePredicate += "pi1(g(" + prefixIdx + "))" + " > " + "(" + "pi1(g(" + prevPrefixIdx + "))" + " + " + lowerBoundNanoSec + ")";
            }
            timePredicate += ") && (";
            if (rangeCtx.RBRACKET() != null) {
                timePredicate += "pi1(g(" + prefixIdx + "))" + " <= " + "(" + "pi1(g(" + prevPrefixIdx + "))" + " + " + upperBoundNanoSec + ")";
            } else {
                timePredicate += "pi1(g(" + prefixIdx + "))" + " < " + "(" + "pi1(g(" + prevPrefixIdx + "))" + " + " + upperBoundNanoSec + ")";
            }
            timePredicate += ")";
        }
        return timePredicate;
    }

    public long getHorizon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
