package hellotest

import scala.collection.mutable.Stack

/** Demonstrates MUnit assertions for stack order and empty-stack behavior. */
class StackSpec extends munit.FunSuite:

  test("a stack pops values in last-in-first-out order"):
    val stack = Stack.empty[Int]
    stack.push(1)
    stack.push(2)
    assertEquals(stack.pop(), 2)
    assertEquals(stack.pop(), 1)

  test("popping an empty stack throws NoSuchElementException"):
    val emptyStack = Stack.empty[Int]
    intercept[NoSuchElementException]:
      emptyStack.pop()

end StackSpec
