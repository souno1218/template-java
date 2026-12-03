package com.example.projectname;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

  @Test
  void add_returnsSum() {
    assertEquals(3, App.add(1, 2));
  }

  @Test
  void add_handlesNegative() {
    assertEquals(-1, App.add(1, -2));
  }
}
