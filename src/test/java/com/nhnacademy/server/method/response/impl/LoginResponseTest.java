/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.server.method.response.impl;

import com.nhnacademy.server.method.response.Response;
import com.nhnacademy.server.runable.MessageServer;

import com.nhnacademy.server.thread.channel.Session;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;

@Slf4j
class LoginResponseTest {


    static Response loginResponse;

    @BeforeEach
    void setUp() {
        loginResponse = new LoginResponse();
    }

    @Test
    @Order(0)
    @DisplayName("instance of Response")
    void constructor(){
        Assertions.assertInstanceOf(Response.class,new LoginResponse());
    }

    @Test
    @Order(1)
    @DisplayName("getMethod : login")
    void getMethod() {
        Assertions.assertEquals("login",loginResponse.getMethod());
    }

    @Test
    @Order(2)
    @DisplayName("validate")
    void validate(){
        Assertions.assertTrue(loginResponse.validate("login"));
    }

    @Test
    @Order(3)
    @DisplayName("login list")
    void execute1() {
        List<String> clientIds = List.of("marco","nhnacademy");

        try(MockedStatic<MessageServer> mockedStatic = mockStatic(MessageServer.class)){
            mockedStatic.when(MessageServer::getClientIds).thenReturn(clientIds);
            String actual = loginResponse.execute("list");
            Assertions.assertEquals(String.join(System.lineSeparator(),clientIds), actual);
        }
    }

    @Test
    @Order(4)
    @DisplayName("login marco")
    void execute2() {
        List<String> clientIds = List.of("nhnacademy");

        try(MockedStatic<MessageServer> mockedStatic = mockStatic(MessageServer.class)){
            mockedStatic.when(MessageServer::getClientIds).thenReturn(clientIds);

            mockedStatic.when(()->{
                MessageServer.addClient(anyString(),any());
            }).thenReturn(true);

            String actual = loginResponse.execute("marco");
            log.debug("actual:{}",actual);

            Assertions.assertAll(
                    ()->{
                        Assertions.assertTrue(actual.contains("success"));
                    }
            );
        }
    }

}