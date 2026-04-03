///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle: Checks Java source code and other text files for adherence to a set of rules.
// Copyright (C) 2001-2026 the original author or authors.
//
// This library is free software; you can redistribute it and/or
// modify it under the terms of the GNU Lesser General Public
// License as published by the Free Software Foundation; either
// version 2.1 of the License, or (at your option) any later version.
//
// This library is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
// Lesser General Public License for more details.
//
// You should have received a copy of the GNU Lesser General Public
// License along with this library; if not, write to the Free Software
// Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
///////////////////////////////////////////////////////////////////////////////////////////////

package com.puppycrawl.tools.checkstyle.checks.sizes;

import static com.puppycrawl.tools.checkstyle.checks.sizes.LineLengthCheck.MSG_KEY;

import java.nio.charset.CodingErrorAction;

import org.junit.jupiter.api.Test;

import com.puppycrawl.tools.checkstyle.AbstractModuleTestSupport;
import com.puppycrawl.tools.checkstyle.DefaultConfiguration;
import de.thetaphi.forbiddenapis.SuppressForbidden;

public class LineLengthTabsCheckTest extends AbstractModuleTestSupport {

    @Override
    public String getPackageLocation() {
        return "com/puppycrawl/tools/checkstyle/checks/sizes/linelength";
    }

    // Format Tests with tab width = 8
    @Test
    public void testSimpleFour()
            throws Exception {
        final String[] expected = {
            "25: " + getCheckMessage(MSG_KEY, 80, 124),
            "27: " + getCheckMessage(MSG_KEY, 80, 157),
            "28: " + getCheckMessage(MSG_KEY, 80, 114),
        };
        verifyWithInlineConfigParser(
                getPath("InputLineLengthSimpleFour.java"), expected);
    }

    // Format Tests with tab width = 4
    @Test
    public void testSimpleFive()
            throws Exception {
        final String[] expected = {
            "25: " + getCheckMessage(MSG_KEY, 80, 122),
        };
        verifyWithInlineConfigParser(
                getPath("InputLineLengthSimpleFive.java"), expected);
    }

    // Actual Tests with tab width = 8
    @Test
    public void shouldLogActualTabLineLengthFour()
        throws Exception {
        final String[] expected = {
            "25: 80,85",
            "27: 80,133",
            "28: 80,81",
        };
        verifyWithInlineConfigParser(
                getPath("InputLineLengthSimple1Four.java"), expected);
    }

    // Actual Tests with tab width = 4
    @Test
    public void shouldLogActualTabLineLengthFive()
            throws Exception {
        final String[] expected = {
                "26: 80,81",
        };
        verifyWithInlineConfigParser(
                getPath("InputLineLengthSimple1Five.java"), expected);
    }

//    @Test
//    public void testTabLineWithinMaxLength()
//            throws Exception {
//        final String[] expected = {
//                "22: " + getCheckMessage(MSG_KEY, 80, 131),
//        };
//        verifyWithInlineConfigParser(
//                getPath("InputLineLengthSimpleOne.java"), expected);
//    }
//
//    @Test
//    public void testTabLineWithinMaxLength_customWidth()
//            throws Exception {
//        final String[] expected = {
//                "22: " + getCheckMessage(MSG_KEY, 80, 131),
//        };
//        verifyWithInlineConfigParser(
//                getPath("InputLineLengthSimpleOne.java"), expected);
//    }
//
//    @Test
//    public void testMultipleTabsExceedMaxLength()
//            throws Exception {
//        final String[] expected = {
//                "22: " + getCheckMessage(MSG_KEY, 80, 131),
//        };
//        verifyWithInlineConfigParser(
//                getPath("InputLineLengthSimpleOne.java"), expected);
//    }
//
//    @Test
//    public void testMixedTabsAndSpaces()
//            throws Exception {
//        final String[] expected = {
//                "22: " + getCheckMessage(MSG_KEY, 80, 131),
//        };
//        verifyWithInlineConfigParser(
//                getPath("InputLineLengthSimpleOne.java"), expected);
//    }
//
//    @Test
//    public void testAtLineLengthLimit()
//            throws Exception {
//        final String[] expected = {
//                "22: " + getCheckMessage(MSG_KEY, 80, 131),
//        };
//        verifyWithInlineConfigParser(
//                getPath("InputLineLengthSimpleOne.java"), expected);
//    }
}
