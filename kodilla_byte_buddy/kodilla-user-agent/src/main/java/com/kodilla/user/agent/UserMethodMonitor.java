package com.kodilla.user.agent;

import net.bytebuddy.asm.Advice;

public class UserMethodMonitor {
	
	@Advice.OnMethodEnter
	public static void enter(@Advice.Origin("#m") String methodName) {
		System.out.println("Entering method: " + methodName);
	}

}
