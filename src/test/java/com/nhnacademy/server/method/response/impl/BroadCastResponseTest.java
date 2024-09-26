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
import lombok.extern.slf4j.Slf4j;
import org.junit.Assert;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;
@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BroadCastResponseTest {

    Response broadCastResponse;
    @BeforeEach
    void setUp(){
        broadCastResponse = new BroadCastResponse();
    }

    @Test
    @Order(1)
    @DisplayName("instance of response")
    void constructor(){
        Assertions.assertInstanceOf(Response.class,new BroadCastResponse());
    }

    @Test
    @Order(2)
    void getMethod() {
        Assertions.assertEquals("broadcast", broadCastResponse.getMethod());
    }

    @Test
    @Order(3)
    void validate(){
        Assertions.assertAll(
                ()->{
                    Assertions.assertTrue(broadCastResponse.validate("broadcast"));
                },
                ()->{
                    Assertions.assertFalse(broadCastResponse.validate("login"));
                }
        );
    }

    @Test
    @Order(4)
    @DisplayName("broadcast hello to 5 users")
    void execute() throws IOException {
        try(MockedStatic<MessageServer> mockedStatic = mockStatic(MessageServer.class)){
            Socket client = Mockito.mock(Socket.class);
            OutputStream outputStream = Mockito.mock(OutputStream.class);

            mockedStatic.when(()->{
                MessageServer.getClientIds();
            }).thenReturn(List.of("marco1","marco2","marco3","marco4","marco5"));

            mockedStatic.when(()->{
                MessageServer.getClientSocket(anyString());
            }).thenReturn(client);

            Mockito.when(client.isClosed()).thenReturn(false);
            Mockito.when(client.getOutputStream()).thenReturn(outputStream);
            String actual =  broadCastResponse.execute("hello");
            log.debug("actual:{}",actual);
            Assertions.assertTrue(actual.contains("5"));
        }
    }
}