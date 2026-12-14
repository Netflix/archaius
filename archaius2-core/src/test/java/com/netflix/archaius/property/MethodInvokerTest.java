/**
 * Copyright 2015 Netflix, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.netflix.archaius.property;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MethodInvokerTest {

    public static class Target {
        String name;
        Integer timeout;

        public void setName(String name) {
            this.name = name;
        }

        public void setTimeout(Integer timeout) {
            this.timeout = timeout;
        }
    }

    @Test
    public void invokesOnlyTheNamedMethod() {
        Target target = new Target();

        new MethodInvoker<Integer>(target, "setTimeout").onChange(42);

        assertEquals(Integer.valueOf(42), target.timeout);
        assertNull(target.name);
    }

    @Test
    public void rejectsAnUnknownMethodName() {
        assertThrows(IllegalArgumentException.class, () -> new MethodInvoker<Integer>(new Target(), "setMissing"));
    }
}
