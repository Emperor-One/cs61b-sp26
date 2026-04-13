import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth.assertWithMessage;

/** Performs some basic linked list tests. */
public class LinkedListDeque61BTest {

    @Test
    /** In this test, we have three different assert statements that verify that addFirst works correctly. */
    public void addFirstTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addFirst("back"); // after this call we expect: ["back"]
        assertThat(lld1.toList()).containsExactly("back").inOrder();

        lld1.addFirst("middle"); // after this call we expect: ["middle", "back"]
        assertThat(lld1.toList()).containsExactly("middle", "back").inOrder();

        lld1.addFirst("front"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();

        /* Note: The first two assertThat statements aren't really necessary. For example, it's hard
           to imagine a bug in your code that would lead to ["front"] and ["front", "middle"] failing,
           but not ["front", "middle", "back"].
         */
    }

    @Test
    /** In this test, we use only one assertThat statement. IMO this test is just as good as addFirstTestBasic.
     *  In other words, the tedious work of adding the extra assertThat statements isn't worth it. */
    public void addLastTestBasic() {
        Deque61B<String> lld1 = new LinkedListDeque61B<>();

        lld1.addLast("front"); // after this call we expect: ["front"]
        lld1.addLast("middle"); // after this call we expect: ["front", "middle"]
        lld1.addLast("back"); // after this call we expect: ["front", "middle", "back"]
        assertThat(lld1.toList()).containsExactly("front", "middle", "back").inOrder();
    }

    @Test
    /** This test performs interspersed addFirst and addLast calls. */
    public void addFirstAndAddLastTest() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();

        /* I've decided to add in comments the state after each call for the convenience of the
           person reading this test. Some programmers might consider this excessively verbose. */
        lld1.addLast(0);   // [0]
        lld1.addLast(1);   // [0, 1]
        lld1.addFirst(-1); // [-1, 0, 1]
        lld1.addLast(2);   // [-1, 0, 1, 2]
        lld1.addFirst(-2); // [-2, -1, 0, 1, 2]

        assertThat(lld1.toList()).containsExactly(-2, -1, 0, 1, 2).inOrder();
    }

    // Below, you'll write your own tests for LinkedListDeque61B.
    @Test
    /** This test checks the size() method for 0 and 1 elements. */
    public void testSizeZeroandOne() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.size()).isEqualTo(0);
        lld1.addFirst(10);
        assertThat(lld1.size()).isEqualTo(1);
    }

    @Test
    /** This test checks size on empty and after empty lists. */
    public void testSizeEmpty() {
        // Arrange
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        lld1.addFirst(1);
        lld1.addFirst(2);
        lld1.removeFirst();
        lld1.removeFirst();
        
        // Act & Assert
        assertThat(lld1.size()).isEqualTo(0);

        // Arrange
        lld1.removeFirst();
        lld1.removeFirst();
        lld1.removeLast();
        
        // Act & Assert
        assertThat(lld1.size()).isEqualTo(0);

    }

    @Test
    /** This test checks if the list isEmpty() */
    public void testIsEmpty() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        assertThat(lld1.isEmpty()).isTrue();

        lld1.addFirst(1);
        assertThat(lld1.isEmpty()).isFalse();
    }

    @Test
    /** This test checks if get first returns the correct element */
    public void testGetFirst() {
        // Arrange
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        lld1.addFirst(10);
        lld1.addFirst(5);
        lld1.addFirst(0);

        // Act
        int firstElement = lld1.getFirst();

        // Assert
        assertThat(firstElement).isEqualTo(0);

        Deque61B<Integer> lld2 = new LinkedListDeque61B<>();
        assertThat(lld2.getFirst()).isNull();
    }

    @Test
    /** This test checks if get last returns the correct element */
    public void testGetLast() {
        // Arrange
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        lld1.addFirst(10);
        lld1.addFirst(5);
        lld1.addFirst(0);

        // Act
        int lastElement = lld1.getLast();

        // Assert
        assertThat(lastElement).isEqualTo(10);

        Deque61B<Integer> lld2 = new LinkedListDeque61B<>();
        assertThat(lld2.getFirst()).isNull();
    }

    @Test
    /** This test checks iterative get by index */
    public void testGet() {
        // Arrange
        Deque61B<String> lld1 = new LinkedListDeque61B<>(); 
        lld1.addLast("apple");
        lld1.addLast("banana");
        lld1.addLast("orange");

        // Act
        String thirdValue = lld1.get(2);

        // Assert
        assertThat(thirdValue).isEqualTo("orange");


        // Arrange
        Deque61B<String> lld2 = new LinkedListDeque61B<>(); 
        lld1.addLast("apple");
        lld1.addLast("banana");

        // Act
        String tweniethValue = lld2.get(20);

        // Assert
        assertThat(tweniethValue).isNull();


        // Arrange
        Deque61B<String> lld3 = new LinkedListDeque61B<>();
        
        // Act
        String firstValue = lld3.get(0);

        // Assert
        assertThat(firstValue).isNull();

        // Arrange
        Deque61B<String> lld4 = new LinkedListDeque61B<>();
        lld4.addLast("apple");
        lld4.addLast("banana");

        // Act
        String invalidValue = lld4.get(-100);

        // Assert
        assertWithMessage("Test negative indexes")
            .that(invalidValue)
            .isNull();
    }

    @Test
    /** This test checks recursive get by index */
    public void testRecursiveGet() {
        // Arrange
        Deque61B<String> lld1 = new LinkedListDeque61B<>(); 
        lld1.addLast("apple");
        lld1.addLast("banana");
        lld1.addLast("orange");

        // Act
        String thirdValue = lld1.getRecursive(2);

        // Assert
        assertThat(thirdValue).isEqualTo("orange");


        // Arrange
        Deque61B<String> lld2 = new LinkedListDeque61B<>(); 
        lld1.addLast("apple");
        lld1.addLast("banana");

        // Act
        String tweniethValue = lld2.getRecursive(20);

        // Assert
        assertThat(tweniethValue).isNull();


        // Arrange
        Deque61B<String> lld3 = new LinkedListDeque61B<>();
        
        // Act
        String firstValue = lld3.getRecursive(0);

        // Assert
        assertThat(firstValue).isNull();

        // Arrange
        Deque61B<String> lld4 = new LinkedListDeque61B<>();
        lld4.addLast("apple");
        lld4.addLast("banana");

        // Act
        String invalidValue = lld4.get(-100);

        // Assert
        assertWithMessage("Test negative indexes")
            .that(invalidValue)
            .isNull();
    }

    @Test
    /** This test performs multiple removeFirst and removeLast calls
     *  together with addFirst and addLast
     */
    public void testRemoveFirstandRemoveLast() {
        Deque61B<Integer> lld1 = new LinkedListDeque61B<>();
        lld1.addFirst(0);
        lld1.addFirst(1);
        lld1.removeFirst(); // [0]
        assertThat(lld1.toList()).containsExactly(0).inOrder();
        lld1.addLast(2);
        lld1.addLast(3); // 
        lld1.removeLast(); // [0, 2]
        assertThat(lld1.toList()).containsExactly(0, 2).inOrder();
        lld1.removeLast(); // [0]
        assertThat(lld1.toList()).containsExactly(0).inOrder();
        lld1.removeLast(); // []
        assertThat(lld1.toList()).containsExactly().inOrder();
        lld1.removeFirst(); // []
        assertThat(lld1.toList()).containsExactly().inOrder();
        lld1.removeLast(); // []
        assertThat(lld1.toList()).containsExactly().inOrder();
        lld1.addFirst(0);
        lld1.addFirst(1);
        lld1.removeFirst(); // [0]
        assertThat(lld1.toList()).containsExactly(0).inOrder();
        lld1.addLast(2);
        lld1.addLast(3); // 
        lld1.removeFirst(); // [2, 3]
        assertThat(lld1.toList()).containsExactly(2, 3).inOrder();
        lld1.removeLast(); // [2]
        assertThat(lld1.toList()).containsExactly(2).inOrder();
        lld1.removeFirst(); // []
        assertThat(lld1.toList()).containsExactly().inOrder();
        lld1.addLast(1);
        lld1.addLast(2);
        lld1.addLast(3);
        lld1.removeFirst(); // [2, 3]
        assertThat(lld1.toList()).containsExactly(2, 3).inOrder();
    }
}