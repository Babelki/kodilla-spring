package com.kodilla.bytecode.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectiontestPrivate {

   public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException,
      NoSuchMethodException, InvocationTargetException {

      Book book = new Book("tytul", "Ala", 2003);
      Field titleField =Book.class.getDeclaredField("title");
      titleField.setAccessible(true);
      String title = (String)titleField.get(book);
      System.out.println("title: " + title);
      //
      Field signatureField = Book.class.getDeclaredField("signature");
      signatureField.setAccessible(true);
      String value = (String)signatureField.get(book);
      System.out.println("Signature: " + value);

      Method rentBookMethod = Book.class.getDeclaredMethod("rentBook");
      rentBookMethod.setAccessible(true);

      boolean result = (boolean)rentBookMethod.invoke(book);
      System.out.println("result: " + result);
      //
      Method setDetailsMethod = Book.class.getDeclaredMethod("setDetails", new Class[]{String.class, int.class});
      setDetailsMethod.setAccessible(true);
      setDetailsMethod.invoke(book, "new Signature", 1990);
      
      System.out.println(book.getSignature());
      System.out.println(book.getYear());
   }

}