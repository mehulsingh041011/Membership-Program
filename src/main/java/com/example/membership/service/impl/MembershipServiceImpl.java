
package com.example.membership.service.impl;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.*;
public class MembershipServiceImpl {
 private final ConcurrentHashMap<String,Object> store=new ConcurrentHashMap<>();
 private final ConcurrentHashMap<String,Lock> locks=new ConcurrentHashMap<>();
}
