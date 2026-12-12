package com.codivora.education.handles.service;

import com.codivora.education.handles.dto.HandleView;
import com.codivora.education.handles.entity.UserModel;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import org.springframework.stereotype.Service;

@Service
public class HandleService {
  public HandleView demonstrate() {
    try {
      UserModel direct = new UserModel();
      direct.setName("direct");
      UserModel reflected = new UserModel();
      Method method = UserModel.class.getMethod("setName", String.class);
      method.invoke(reflected, "reflection");
      MethodHandles.Lookup lookup = MethodHandles.lookup();
      MethodHandle handle =
          lookup.findVirtual(
              UserModel.class, "setName", MethodType.methodType(void.class, String.class));
      UserModel handled = new UserModel();
      handle.invokeExact(handled, "method-handle");
      MethodHandles.Lookup privateLookup = MethodHandles.privateLookupIn(UserModel.class, lookup);
      VarHandle variable = privateLookup.findVarHandle(UserModel.class, "name", String.class);
      variable.set(handled, "var-handle");
      return new HandleView(
          direct.getName(),
          reflected.getName(),
          "method-handle",
          (String) variable.get(handled),
          handle.type().toString(),
          "Method and handles are resolved once; MethodHandle can become JIT-inlinable");
    } catch (Throwable exception) {
      throw new IllegalStateException(exception);
    }
  }
}
