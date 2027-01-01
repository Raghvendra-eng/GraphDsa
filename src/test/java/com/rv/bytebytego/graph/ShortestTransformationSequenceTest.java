package com.rv.bytebytego.graph;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShortestTransformationSequenceTest {

    ShortestTransformationSequence obj = new ShortestTransformationSequence();

    @Test
    public void test() {
        assertEquals(5, obj.solve("red", "hit", new String[]{"red", "bed", "hat", "rod", "rad", "rat", "hit", "bad", "bat"}));

        assertEquals(0, obj.solve("hit", "cog", new String[]{"hot", "dot", "dog", "lot", "log"}));

        // 3. Disconnected graph (end word exists, but no valid 1-letter bridge from "hit")
        assertEquals(0, obj.solve("hit", "cog", new String[]{"dot", "dog", "lot", "log", "cog", "xyz"}));

//         4. Start word not initially in the dictionary, but can still transform into it
        assertEquals(5, obj.solve("hit", "cog", new String[]{"hot", "dot", "dog", "lot", "log", "cog"}));

        // 5. Direct 1-step transformation
        assertEquals(2, obj.solve("cat", "bat", new String[]{"cat", "bat", "rat"}));

        // 6. Start and end words are identical (and present in dictionary)
        assertEquals(1, obj.solve("dog", "dog", new String[]{"dog", "log", "cog"}));
    }

}